package com.ethiocampus.academy.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ethiocampus.academy.ui.theme.*

data class CategoryItem(
    val title: String,
    val subtitle: String,
    val icon: ImageVector
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    studentName: String = "ተማሪ",
    onCategoryClick: (String) -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(0) }

    val categories = listOf(
        CategoryItem("FRESHMAN", "University Courses", Icons.Default.School),
        CategoryItem("ENGINEERING", "ECE & Tech", Icons.Default.Memory),
        CategoryItem("GRADE 9", "Secondary School", Icons.Default.MenuBook),
        CategoryItem("GRADE 10", "Secondary School", Icons.Default.MenuBook),
        CategoryItem("GRADE 11", "Preparatory", Icons.Default.AutoStories),
        CategoryItem("GRADE 12", "Preparatory", Icons.Default.AutoStories),
        CategoryItem("EUEE QUESTIONS", "National Exam", Icons.Default.Quiz),
        CategoryItem("REMEDIAL", "Remedial Program", Icons.Default.HistoryEdu),
        CategoryItem("EXIT EXAM", "University Exit", Icons.Default.Verified),
        CategoryItem("GAT", "Graduate Admission", Icons.Default.Psychology)
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "EthioCampus Academy",
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary,
                        fontSize = 18.sp
                    )
                },
                actions = {
                    IconButton(onClick = { /* Notifications */ }) {
                        Icon(Icons.Default.Notifications, contentDescription = "Alerts", tint = GoldAccent)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = DarkNavyBg)
            )
        },
        bottomBar = {
            NavigationBar(containerColor = CardSurface) {
                val navItems = listOf(
                    Pair("Home", Icons.Default.Home),
                    Pair("Courses", Icons.Default.Book),
                    Pair("GPA Calc", Icons.Default.Calculate),
                    Pair("Profile", Icons.Default.Person)
                )
                navItems.forEachIndexed { index, item ->
                    NavigationBarItem(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        icon = { Icon(item.second, contentDescription = item.first) },
                        label = { Text(item.first, fontSize = 11.sp) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = TealAccent,
                            selectedTextColor = TealAccent,
                            unselectedIconColor = TextSecondary,
                            unselectedTextColor = TextSecondary,
                            indicatorColor = DarkNavyBg
                        )
                    )
                }
            }
        },
        containerColor = DarkNavyBg
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp)
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = CardSurface),
                border = BorderStroke(1.dp, GoldAccent.copy(alpha = 0.4f))
            ) {
                Box(
                    modifier = Modifier
                        .background(
                            Brush.horizontalGradient(
                                listOf(Color(0xFF1E293B), Color(0xFF0F172A))
                            )
                        )
                        .padding(16.dp)
                ) {
                    Column {
                        Text("Welcome back,", color = TextSecondary, fontSize = 13.sp)
                        Text(
                            studentName,
                            color = TealAccent,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            "ሁሉንም የትምህርት ኖቶች፣ ፍላሽ ካርዶች እና ፈተናዎች በአንድ ቦታ ያግኙ።",
                            color = TextPrimary.copy(alpha = 0.8f),
                            fontSize = 12.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                items(categories) { category ->
                    CategoryCard(
                        item = category,
                        onClick = { onCategoryClick(category.title) }
                    )
                }
            }
        }
    }
}

@Composable
fun CategoryCard(item: CategoryItem, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(145.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = CardSurface),
        border = BorderStroke(1.dp, GoldAccent.copy(alpha = 0.5f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = item.title,
                    color = TextPrimary,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 14.sp,
                    modifier = Modifier.weight(1f)
                )
                Icon(
                    imageVector = item.icon,
                    contentDescription = null,
                    tint = GoldAccent,
                    modifier = Modifier.size(24.dp)
                )
            }

            Text(
                text = item.subtitle,
                color = TextSecondary,
                fontSize = 11.sp
            )

            Button(
                onClick = onClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(34.dp),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = TealAccent.copy(alpha = 0.2f),
                    contentColor = TealAccent
                ),
                contentPadding = PaddingValues(0.dp)
            ) {
                Text("Open", fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}
