package com.ethiocampus.academy.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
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
    val icon: ImageVector,
    val targetUrl: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    studentName: String = "ተማሪ",
    onOpenPage: (title: String, url: String) -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(0) }

    val categories = listOf(
        CategoryItem("FRESHMAN", "University Courses", Icons.Default.School, "file:///android_asset/dashboard.html"),
        CategoryItem("ENGINEERING", "ECE & Tech", Icons.Default.Memory, "file:///android_asset/dashboard.html"),
        CategoryItem("GRADE 9", "Secondary School", Icons.Default.MenuBook, "file:///android_asset/index.html"),
        CategoryItem("GRADE 10", "Secondary School", Icons.Default.MenuBook, "file:///android_asset/index.html"),
        CategoryItem("GRADE 11", "Preparatory", Icons.Default.AutoStories, "file:///android_asset/index.html"),
        CategoryItem("GRADE 12", "Preparatory", Icons.Default.AutoStories, "file:///android_asset/index.html"),
        CategoryItem("EUEE QUESTIONS", "National Exam", Icons.Default.Quiz, "file:///android_asset/quiz.html"),
        CategoryItem("REMEDIAL", "Remedial Program", Icons.Default.HistoryEdu, "file:///android_asset/quiz.html"),
        CategoryItem("EXIT EXAM", "University Exit", Icons.Default.Verified, "file:///android_asset/competition_exam.html"),
        CategoryItem("GAT", "Graduate Admission", Icons.Default.Psychology, "file:///android_asset/quiz.html")
    )

    val practiceTools = listOf(
        CategoryItem("Flashcards", "Tap to Flip", Icons.Default.Style, "file:///android_asset/flashcards.html"),
        CategoryItem("Quiz Arena", "Practice Exam", Icons.Default.CheckCircle, "file:///android_asset/quiz.html"),
        CategoryItem("AI Tutor", "Ask Questions", Icons.Default.SmartToy, "file:///android_asset/tutor.html"),
        CategoryItem("Study Game", "Learn & Play", Icons.Default.SportsEsports, "file:///android_asset/game_question.html"),
        CategoryItem("Competition", "Live Challenge", Icons.Default.EmojiEvents, "file:///android_asset/competition.html")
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
                    IconButton(onClick = { onOpenPage("Student Login", "file:///android_asset/login.html") }) {
                        Icon(Icons.Default.AccountCircle, contentDescription = "Login", tint = GoldAccent)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = DarkNavyBg)
            )
        },
        bottomBar = {
            NavigationBar(containerColor = CardSurface) {
                val navItems = listOf(
                    Pair("Home", Icons.Default.Home),
                    Pair("Practice", Icons.Default.SportsEsports),
                    Pair("GPA Calc", Icons.Default.Calculate),
                    Pair("Universities", Icons.Default.AccountBalance)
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
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when (selectedTab) {
                0 -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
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

                        Text(
                            "Interactive Study Studio",
                            color = GoldAccent,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            modifier = Modifier.padding(vertical = 6.dp)
                        )

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            practiceTools.forEach { tool ->
                                AssistChip(
                                    onClick = { onOpenPage(tool.title, tool.targetUrl) },
                                    label = { Text(tool.title, color = TextPrimary, fontSize = 12.sp) },
                                    leadingIcon = {
                                        Icon(tool.icon, contentDescription = null, tint = TealAccent, modifier = Modifier.size(18.dp))
                                    },
                                    colors = AssistChipDefaults.assistChipColors(containerColor = CardSurface),
                                    border = BorderStroke(1.dp, TealAccent.copy(alpha = 0.5f))
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        LazyVerticalGrid(
                            columns = GridCells.Fixed(2),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                            contentPadding = PaddingValues(bottom = 16.dp)
                        ) {
                            items(categories) { category ->
                                CategoryCard(
                                    item = category,
                                    onClick = { onOpenPage(category.title, category.targetUrl) }
                                )
                            }
                        }
                    }
                }
                1 -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
 verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text("Practice & Games Studio", color = GoldAccent, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        practiceTools.forEach { tool ->
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { onOpenPage(tool.title, tool.targetUrl) },
                                shape = RoundedCornerShape(14.dp),
                                colors = CardDefaults.cardColors(containerColor = CardSurface),
                                border = BorderStroke(1.dp, TealAccent.copy(alpha = 0.5f))
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(16.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(tool.icon, contentDescription = null, tint = GoldAccent, modifier = Modifier.size(28.dp))
                                        Spacer(modifier = Modifier.width(12.dp))
                                        Column {
                                            Text(tool.title, color = TextPrimary, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                                            Text(tool.subtitle, color = TextSecondary, fontSize = 12.sp)
                                        }
                                    }
                                    Icon(Icons.Default.PlayArrow, contentDescription = null, tint = TealAccent)
                                }
                            }
                        }
                    }
                }
                2 -> GpaCalculatorScreen()
                3 -> UniversitiesAndProfileScreen(onOpenWebPage = onOpenPage)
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
