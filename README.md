# 二维码扫描应用

这是一个基于Android平台的二维码扫描应用，使用ZXing库实现二维码的扫描和生成功能，并能够显示设备唯一标识。

## 功能特点

- 二维码扫描：支持竖屏模式下扫描二维码
- 结果显示：扫描成功后显示二维码内容和设备唯一标识
- 二维码生成：支持生成自定义内容的二维码
- 权限管理：正确处理相机权限请求

## 技术栈

- **开发语言**：Java
- **开发工具**：Android Studio
- **二维码库**：ZXing (Zebra Crossing)
- **最小SDK**：Android API 21 (Android 5.0 Lollipop)

## 项目结构

```
app/src/main/
├── java/com/example/two_dimensional_code/
│   ├── MainActivity.java           # 主界面
│   ├── CustomCaptureActivity.java  # 自定义扫描界面
│   ├── ScanActivity.java           # 扫描活动
│   ├── ScanResultActivity.java     # 扫描结果显示界面
│   ├── GenerateQrCodeActivity.java # 二维码生成界面
│   └── DeviceTokenManager.java     # 设备唯一标识管理类
├── res/
│   ├── layout/                     # 布局文件
│   ├── drawable/                   # 图像资源
│   └── values/                     # 字符串、颜色等资源
└── AndroidManifest.xml             # 应用配置文件
```

## 安装和运行

### 前提条件

- Android Studio 4.0 或更高版本
- JDK 11 或更高版本
- Android SDK 21 或更高版本

### 安装步骤

1. 克隆或下载项目代码到本地
2. 在Android Studio中打开项目
3. 等待Gradle同步完成
4. 连接Android设备或启动模拟器
5. 点击运行按钮或使用快捷键 `Shift + F10` 编译并运行应用

## 使用方法

### 扫描二维码

1. 在主界面点击"扫描二维码"按钮
2. 如果首次运行，系统会请求相机权限，点击"允许"
3. 将二维码对准扫描框
4. 扫描成功后，系统会自动跳转至结果页面，显示二维码内容和设备唯一标识

### 生成二维码

1. 在主界面点击"生成二维码"按钮
2. 输入要生成二维码的文本内容
3. 点击"生成"按钮
4. 系统会显示生成的二维码图像

## 权限说明

应用需要以下权限：

- `android.permission.CAMERA`：用于扫描二维码
- `android.permission.INTERNET`：可选，用于网络交互（如果需要）

## 注意事项

- 扫描二维码时需要保证光线充足
- 确保设备摄像头正常工作
- 应用已设置为竖屏模式运行

## 许可证

本项目采用MIT许可证。详情请参阅LICENSE文件。