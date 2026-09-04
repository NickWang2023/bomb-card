# 💣 炸弹卡片 (Bomb Card)

一个基于"心灵点滴"内容的正能量卡片应用，每天固定一张心灵炸弹，引爆你的正能量！

## ✨ 功能特性

- 🎴 **每日一卡**：以本地日期确定今日卡，同一天内保持不变，次日自动更换（App 常驻跨天也会自动切换）
- 🔄 **换一张**：想换就换，随时浏览其他心灵炸弹
- 🏷️ **智能标签**：每张卡片配有1-2个分类标签
- 📅 **日期展示**：显示公历和农历日期
- 🔐 **隐私合规**：首次启动隐私同意弹窗、应用内隐私政策与关于页、不申请任何敏感权限
- 🎨 **深橘色主题**：愉悦色调，正向轻松

> 底部推广入口为配置化功能，默认关闭；待接入真实落地页后再启用（见 `ConfigManager`）。

## 🛠️ 技术栈

### Android App
- Kotlin
- Jetpack Compose
- Material Design 3

### Backend
- FastAPI (Python)
- Docker

## 🚀 快速开始

### 构建 APK
```bash
./gradlew assembleRelease
```

### 启动后端
```bash
cd backend
pip install -r requirements.txt
python main.py
```

## 📁 项目结构

```
炸弹卡片-app/
├── app/                    # Android 应用
│   ├── src/main/java/      # 源代码
│   └── src/main/res/       # 资源文件
├── backend/                # 后端服务
│   ├── main.py            # FastAPI 主程序
│   └── requirements.txt   # Python 依赖
└── .github/workflows/      # CI/CD 配置
```

## 📝 更新日志

### v1.0.2
- 修复隐私政策正文乱码与占位联系方式
- 底部推广栏默认关闭（去除死链外链）
- 新增确定性“每日一卡”：同日不变、次日自动更换
- 补齐 API 24/25 机型所需的启动图标 PNG
- 清理未使用的天气/网络依赖；新增 .gitignore

### v1.0.1
- 商业化改造：隐私弹窗、隐私政策页、关于页、备案号占位

### v1.0.0
- 初始版本发布
- 基础卡片展示功能
- 农历日期显示
- 天气占位组件

## 👨‍💻 开发者

- GitHub: [NickWang2023](https://github.com/NickWang2023)

## 📄 许可证

MIT License