---
name: conversation-context
description: 对话上下文和决策记录
type: project
---

## 对话记录 (2026-04-29)

### 模型限制
- 当前模型 deepseek-v4-pro 不支持多模态（无法识别图片）
- 备用方案：用户用其他大模型将 UI 截图转为文字描述

### 开发决策
1. 使用 Jewel Text 组件 + 原生 Compose Row/Column/Box 布局，不使用 Material 组件
2. 标签页用自定义实现（Row + clickable），而非 Jewel TabStrip（不确定其 API 可用性）
3. 颜色方案：GET 请求 #6A9955(绿)、POST 请求 #CE9178(橙)、深色背景 #1E1E1E

### 工具窗口
- Tab 标题: "Apifox"
- 图标: AllIcons.Toolwindows.ToolWindowPalette（调色板图标）
