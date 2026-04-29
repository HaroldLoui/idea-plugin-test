package com.hw.plugin1

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.intellij.openapi.project.Project
import com.intellij.openapi.wm.ToolWindow
import com.intellij.openapi.wm.ToolWindowFactory
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.jetbrains.jewel.bridge.addComposeTab
import org.jetbrains.jewel.ui.component.Text

class MyToolWindowFactory : ToolWindowFactory {
    override fun shouldBeAvailable(project: Project) = true

    override fun createToolWindowContent(project: Project, toolWindow: ToolWindow) {
        toolWindow.addComposeTab("Apifox", focusOnClickInside = true) {
            MyToolWindowContent()
        }
    }
}

@Preview
@Composable
private fun MyToolWindowContent() {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("接口", "前置URL", "请求历史", "全局参数")

    Column(modifier = Modifier.fillMaxSize().background(Color(0xFF1E1E1E))) {
        // 顶部标签栏
        Row(modifier = Modifier.fillMaxWidth().height(36.dp)) {
            tabs.forEachIndexed { index, title ->
                val isSelected = index == selectedTab
                Box(
                    modifier = Modifier
                        .clickable { selectedTab = index }
                        .padding(start = 16.dp, end = 16.dp)
                        .height(36.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = title,
                        color = if (isSelected) Color(0xFF4A9EFF) else Color(0xFFBBBBBB),
                        fontSize = 13.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                    )
                }
            }
        }

        // 分割线
        Box(modifier = Modifier.fillMaxWidth().height(1.dp).background(Color(0xFF3C3C3C)))

        // 内容区域
        when (selectedTab) {
            0 -> InterfaceTab()
            1 -> PlaceholderTab("前置URL", "暂无前置URL配置")
            2 -> PlaceholderTab("请求历史", "暂无请求历史记录")
            3 -> PlaceholderTab("全局参数", "暂无全局参数")
        }
    }
}

@Composable
private fun InterfaceTab() {
    Column(modifier = Modifier.fillMaxSize().padding(20.dp)) {
        Text(
            text = "接口列表",
            color = Color(0xFFE8E8E8),
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "GET /order/list",
            color = Color(0xFF6A9955),
            fontSize = 13.sp,
            modifier = Modifier.padding(top = 8.dp)
        )
        Text(
            text = "POST /order/update/delivery",
            color = Color(0xFFCE9178),
            fontSize = 13.sp,
            modifier = Modifier.padding(top = 4.dp)
        )
        Text(
            text = "POST /order/delete",
            color = Color(0xFFCE9178),
            fontSize = 13.sp,
            modifier = Modifier.padding(top = 4.dp)
        )
        Text(
            text = "GET /order/{id}",
            color = Color(0xFF6A9955),
            fontSize = 13.sp,
            modifier = Modifier.padding(top = 4.dp)
        )
    }
}

@Composable
private fun PlaceholderTab(title: String, message: String) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = message,
            color = Color(0xFF888888),
            fontSize = 13.sp
        )
    }
}
