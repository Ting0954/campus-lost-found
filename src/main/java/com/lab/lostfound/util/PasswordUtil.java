package com.lab.lostfound.util;

import java.security.MessageDigest;
import java.security.SecureRandom;
import java.security.NoSuchAlgorithmException;

/**
 * 口令散列工具（JavaEE8 / JDK8，仅使用 JDK 自带 API，无第三方依赖）。
 *
 * 存储格式：{@code saltHex:hashHex}，其中：
 * <ul>
 *   <li>salt：SecureRandom 生成的 16 字节随机盐，十六进制编码；</li>
 *   <li>hash：SHA-256( salt + ":" + 原始口令 ) 的十六进制编码。</li>
 * </ul>
 * 数据库中不再保存明文口令；登录时用库内盐重算散列后常量时间比对。
 */
public final class PasswordUtil {

    private static final String ALGORITHM = "SHA-256";
    private static final int SALT_BYTES = 16;
    private static final String SEPARATOR = ":";

    private PasswordUtil() {
    }

    /**
     * 生成口令的盐散列串，可直接写入数据库。
     *
     * @param rawPassword 原始明文口令
     * @return {@code saltHex:hashHex} 形式的散列串
     */
    public static String hash(String rawPassword) {
        String raw = rawPassword == null ? "" : rawPassword;
        byte[] salt = new byte[SALT_BYTES];
        new SecureRandom().nextBytes(salt);
        String saltHex = toHex(salt);
        String hashHex = sha256Hex(saltHex + SEPARATOR + raw);
        return saltHex + SEPARATOR + hashHex;
    }

    /**
     * 校验原始口令是否与库内散列匹配。
     * 兼容历史明文存储：若库内值不含分隔符（旧数据），退回明文等值比对，便于平滑过渡。
     *
     * @param rawPassword 前端提交的原始口令
     * @param stored      数据库保存的散列串（或历史明文）
     * @return 匹配返回 true，否则 false
     */
    public static boolean matches(String rawPassword, String stored) {
        if (rawPassword == null || stored == null) {
            return false;
        }
        int idx = stored.indexOf(SEPARATOR);
        if (idx < 0) {
            // 历史明文数据过渡兼容
            return rawPassword.equals(stored);
        }
        String saltHex = stored.substring(0, idx);
        String expected = stored.substring(idx + 1);
        String actual = sha256Hex(saltHex + SEPARATOR + rawPassword);
        return MessageDigest.isEqual(hexBytes(expected), hexBytes(actual));
    }

    private static String sha256Hex(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance(ALGORITHM);
            return toHex(md.digest(input.getBytes("UTF-8")));
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("当前 JDK 不支持 SHA-256 算法", e);
        } catch (java.io.UnsupportedEncodingException e) {
            throw new IllegalStateException("当前 JDK 不支持 UTF-8 编码", e);
        }
    }

    private static String toHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder(bytes.length * 2);
        for (byte b : bytes) {
            sb.append(String.format("%02x", b & 0xff));
        }
        return sb.toString();
    }

    private static byte[] hexBytes(String hex) {
        int len = hex.length();
        byte[] out = new byte[len / 2];
        for (int i = 0; i < len; i += 2) {
            out[i / 2] = (byte) Integer.parseInt(hex.substring(i, i + 2), 16);
        }
        return out;
    }

    /**
     * 命令行工具：输出给定口令的散列串，便于初始化脚本预置演示账号口令。
     * 用法：java PasswordUtil 123456
     */
    public static void main(String[] args) {
        String raw = args.length > 0 ? args[0] : "123456";
        System.out.println(hash(raw));
    }
}
