package com.example.two_dimensional_code;

import android.content.Context;
import android.content.SharedPreferences;
import android.provider.Settings;
import android.util.Base64;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.UUID;

public class DeviceTokenManager {

    private static final String PREFS_NAME = "device_token_prefs";
    private static final String DEVICE_TOKEN_KEY = "device_token";

    /**
     * 获取设备唯一标识token
     * @param context 上下文
     * @return 设备唯一标识
     */
    public static String getDeviceToken(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        String token = prefs.getString(DEVICE_TOKEN_KEY, null);

        if (token == null) {
            // 如果没有存储的token，则生成新的
            token = generateDeviceToken(context);
            // 保存token
            prefs.edit().putString(DEVICE_TOKEN_KEY, token).apply();
        }

        return token;
    }

    /**
     * 生成设备唯一标识
     * @param context 上下文
     * @return 生成的唯一标识
     */
    private static String generateDeviceToken(Context context) {
        try {
            // 获取Android ID（在Android 10及以上版本可能为空或重置）
            String androidId = Settings.Secure.getString(context.getContentResolver(), Settings.Secure.ANDROID_ID);
            
            // 生成UUID
            String uuid = UUID.randomUUID().toString();
            
            // 结合多种信息生成更稳定的标识
            String combinedInfo = androidId + uuid + System.currentTimeMillis();
            
            // 使用SHA-256进行哈希处理
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(combinedInfo.getBytes());
            
            // 转换为Base64字符串
            return Base64.encodeToString(hashBytes, Base64.NO_WRAP);
            
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            // 备用方案：直接返回UUID
            return UUID.randomUUID().toString();
        }
    }
}