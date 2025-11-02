package com.example.two_dimensional_code;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import com.google.zxing.integration.android.IntentIntegrator;
import com.google.zxing.integration.android.IntentResult;

public class MainActivity extends AppCompatActivity {

    private static final int CAMERA_PERMISSION_CODE = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 扫描二维码按钮
        Button btnScan = findViewById(R.id.btn_scan_qr);
        btnScan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 检查相机权限
                if (ContextCompat.checkSelfPermission(MainActivity.this, Manifest.permission.CAMERA)
                        == PackageManager.PERMISSION_GRANTED) {
                    // 启动扫描功能
                    startScanActivity();
                } else {
                    // 请求相机权限
                    ActivityCompat.requestPermissions(MainActivity.this,
                            new String[]{Manifest.permission.CAMERA}, CAMERA_PERMISSION_CODE);
                }
            }
        });

        // 生成二维码按钮
        Button btnGenerate = findViewById(R.id.btn_generate_qr);
        btnGenerate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, GenerateQrCodeActivity.class));
            }
        });
    }

    private void startScanActivity() {
        // 使用IntentIntegrator启动扫描
        IntentIntegrator integrator = new IntentIntegrator(this);
        // 设置为竖屏方向锁定
        integrator.setOrientationLocked(true);
        integrator.setBeepEnabled(true);
        integrator.setPrompt("扫描二维码");
        integrator.initiateScan();
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == CAMERA_PERMISSION_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // 权限被授予，启动扫描
                startScanActivity();
            } else {
                Toast.makeText(this, "需要相机权限才能扫描二维码", Toast.LENGTH_SHORT).show();
            }
        }
    }
    
    // 处理扫描结果
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        
        // 处理ZXing扫描结果
        IntentResult result = IntentIntegrator.parseActivityResult(requestCode, resultCode, data);
        
        if (result != null) {
            if (result.getContents() == null) {
                // 用户取消扫描
                // 不需要特殊处理，自动返回主页面
            } else {
                // 获取扫描结果
                String scanResult = result.getContents();
                // 生成设备唯一标识
                String deviceToken = DeviceTokenManager.getDeviceToken(this);
                
                // 跳转到结果页面
                Intent intent = new Intent(this, ScanResultActivity.class);
                intent.putExtra("scan_result", scanResult);
                intent.putExtra("device_token", deviceToken);
                startActivity(intent);
            }
        }
    }
}