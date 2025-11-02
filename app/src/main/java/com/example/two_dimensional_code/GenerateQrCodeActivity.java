package com.example.two_dimensional_code;

import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.journeyapps.barcodescanner.BarcodeEncoder;

public class GenerateQrCodeActivity extends AppCompatActivity {

    private EditText etInputText;
    private Button btnGenerate;
    private ImageView ivQrCode;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_generate_qr_code);

        // 初始化控件
        etInputText = findViewById(R.id.et_input_text);
        btnGenerate = findViewById(R.id.btn_generate);
        ivQrCode = findViewById(R.id.iv_qr_code);

        // 生成二维码按钮点击事件
        btnGenerate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String inputText = etInputText.getText().toString().trim();
                if (inputText.isEmpty()) {
                    Toast.makeText(GenerateQrCodeActivity.this, "请输入要生成二维码的内容", Toast.LENGTH_SHORT).show();
                    return;
                }

                // 生成二维码
                generateQrCode(inputText);
            }
        });
    }

    /**
     * 生成二维码
     * @param content 二维码内容
     */
    private void generateQrCode(String content) {
        try {
            // 使用ZXing库生成二维码
            MultiFormatWriter multiFormatWriter = new MultiFormatWriter();
            BitMatrix bitMatrix = multiFormatWriter.encode(content, BarcodeFormat.QR_CODE, 400, 400);
            BarcodeEncoder barcodeEncoder = new BarcodeEncoder();
            Bitmap bitmap = barcodeEncoder.createBitmap(bitMatrix);

            // 显示二维码
            ivQrCode.setImageBitmap(bitmap);
            Toast.makeText(this, "二维码生成成功", Toast.LENGTH_SHORT).show();

        } catch (WriterException e) {
            e.printStackTrace();
            Toast.makeText(this, "二维码生成失败", Toast.LENGTH_SHORT).show();
        }
    }
}