我来为你详细描述这个API文档管理工具的UI界面：

## Apifox API管理面板详细UI描述

### 顶部导航栏
- **应用名称**：Apifox（左上角）
- **主菜单标签**（从左到右）：
    - 接口
    - 前置URL
    - 请求历史
    - 全局参数

- **工具栏图标**：刷新、搜索、排序、关闭、标签管理、全屏等操作按钮

### 左侧边栏 - API接口树
- **根节点**：接口数：245（可折叠）
    - **主分类**：mail-admin（可展开）
        - **二级分类**：com.macro.mall.controller（展开状态）
            - CmsPreferenceAreaController
            - CmsSubjectController
            - MinioController
            - OmsCompanyAddressContr
            - **OmsOrderController**（当前展开）
                - 查询订单（GET请求，路径：/order/list）- 当前选中（高亮蓝色）
                - 批量发货（POST请求，路径：/order/update/delivery）
                - 批量关闭订单（POST请求，路径：/order/update/close）
                - 批量删除订单（POST请求，路径：/order/delete）
                - 获取订单详情（GET请求，路径：/order/{id}）
                - 修改收货人信息（POST请求，路径：/order/update/receiverInfo）
                - 修改订单费用信息（POST请求，路径：/order/update/moneyInfo）

### 中央主区域 - 请求配置面板

**请求方法和URL栏**：
- 请求方法：GET（下拉选择）
- 请求URL：http://127.0.0.1:8080/order/list
- 发送按钮（右侧，绿色勾号）

**标签页切换**（下方）：
- Query（当前激活）
- Body
- Path
- Header
- Cookie

**Query参数表格**（当前激活标签）：
- 表格列：参数名 | 参数值 | 参数类型 | 说明 | 操作
- 四个已勾选的参数行：
    1. **orderSn**（string类型）- 说明：订单编号
    2. **receiverKey**（string类型）- 说明：收货人姓名
    3. **status**（integer类型）- 说明：订单状态
    4. **orderType**（integer类型）- 说明：订单类型
- 每行右侧有删除按钮和参数链接按钮

### 下方面板 - 响应/请求体区域

**子标签页**（下方）：
- Body（当前激活）
- Cookie
- Header

**格式选择器**：
- 下拉菜单显示"JSON"格式
- 左侧有响应体查看、格式化、下载等工具按钮

**响应内容区**：
- 纯文本编辑区域（当前为空，仅显示行号"1"）

---

## 总体布局特点
- **深色主题**：深灰色背景，白色文字
- **三栏式布局**：左侧API导航树 | 中央请求配置 | 下方响应显示
- **树形结构**：可折叠/展开的API分类组织
- **色彩编码**：
    - 绿色标签：GET请求
    - 橙色标签：POST请求
    - 蓝色高亮：当前选中的API
- **完整的REST API测试工具**：支持多种HTTP方法、参数类型、请求头等配置