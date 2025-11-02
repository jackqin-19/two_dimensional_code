package com.example.two_dimensional_code;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

public class ScanResultActivity extends AppCompatActivity {

    private TextView tvScanResult;
    private TextView tvDeviceToken;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scan_result);

        // 初始化控件
        tvScanResult = findViewById(R.id.tv_scan_result);
        tvDeviceToken = findViewById(R.id.tv_device_token);

        // 获取从上一个Activity传递过来的数据
        Intent intent = getIntent();
        if (intent != null) {
            String scanResult = intent.getStringExtra("scan_result");
            String deviceToken = intent.getStringExtra("device_token");

            // 显示扫描结果
            if (scanResult != null) {
                tvScanResult.setText("扫描结果: " + scanResult);
            }

            // 显示设备唯一标识
            if (deviceToken != null) {
                tvDeviceToken.setText("设备唯一标识: " + deviceToken);
            }
        }
    }
}