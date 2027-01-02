package com.ethiocampus.academy.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ethiocampus.academy.ui.theme.*

data class CourseGrade(
    val name: String,
    val creditHour: Int,
    val grade: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GpaCalculatorScreen() {
    var courses by remember {
        mutableStateOf(
            listOf(
                CourseGrade("Communicative English", 3, "A"),
                CourseGrade("General Physics", 3, "A-"),
                CourseGrade("Applied Maths I", 4, "B+"),
                CourseGrade("Logic & Critical Thinking", 3, "A")
            )
        )
    }

    var newCourseName by remember { mutableStateOf("") }
    var selectedCredit by remember { mutableIntStateOf(3) }
    var selectedGrade by remember { mutableStateOf("A") }
    var gradeMenuExpanded by remember { mutableStateOf(false) }

    val gradePoints = mapOf(
        "A+" to 4.0, "A" to 4.0, "A-" to 3.75,
        "B+" to 3.5, "B" to 3.0, "B-" to 2.75,
        "C+" to 2.5, "C" to 2.0, "C-" to 1.75,
        "D" to 1.0, "F" to 0.0
    )

    val totalCredits = courses.sumOf { it.creditHour }
    val totalPoints = courses.sumOf { (gradePoints[it.grade] ?: 0.0) * it.creditHour }
    val gpa = if (totalCredits > 0) totalPoints / totalCredits else 0.0

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // GPA Result Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = CardSurface),
            border = BorderStroke(1.dp, GoldAccent)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("Semester GPA", color = TextSecondary, fontSize = 13.sp)
                    Text(
                        String.format("%.2f", gpa),
                        color = GoldAccent,
                        fontSize = 36.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text("Total Credit Hours", color = TextSecondary, fontSize = 12.sp)
                    Text(
                        "$totalCredits Cr.Hr",
                        color = TealAccent,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Add Course Input Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = CardSurface)
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                OutlinedTextField(
                    value = newCourseName,
                    onValueChange = { newCourseName = it },
                    label = { Text("Course Name (e.g. Psychology)") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Credit Hour Selector
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("Cr:", color = TextSecondary, fontSize = 13.sp)
                        listOf(2, 3, 4, 5).forEach { cr ->
                            FilterChip(
                                selected = selectedCredit == cr,
                                onClick = { selectedCredit = cr },
                                label = { Text("$cr") },
                                modifier = Modifier.padding(horizontal = 2.dp)
                            )
                        }
                    }

                    // Grade Dropdown
                    ExposedDropdownMenuBox(
                        expanded = gradeMenuExpanded,
                        onExpandedChange = { gradeMenuExpanded = !gradeMenuExpanded },
                        modifier = Modifier.weight(1f)
                    ) {
                        OutlinedTextField(
                            value = selectedGrade,
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Grade") },
                            modifier = Modifier.menuAnchor()
                        )
                        ExposedDropdownMenu(
                            expanded = gradeMenuExpanded,
                            onDismissRequest = { gradeMenuExpanded = false }
                        ) {
                            gradePoints.keys.forEach { grade ->
                                DropdownMenuItem(
                                    text = { Text(grade) },
                                    onClick = {
                                        selectedGrade = grade
                                        gradeMenuExpanded = false
                                    }
                                )
                            }
                        }
                    }

                    IconButton(
                        onClick = {
                            if (newCourseName.isNotBlank()) {
                                courses = courses + CourseGrade(newCourseName, selectedCredit, selectedGrade)
                                newCourseName = ""
                            }
                        }
                    ) {
                        Icon(Icons.Default.Add, contentDescription = "Add", tint = TealAccent)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Course List
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            itemsIndexed(courses) { index, course ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(containerColor = CardSurface)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(course.name, color = TextPrimary, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                            Text("${course.creditHour} Credit Hours", color = TextSecondary, fontSize = 12.sp)
                        }
                        Text(
                            course.grade,
                            color = GoldAccent,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            modifier = Modifier.padding(horizontal = 12.dp)
                        )
                        IconButton(onClick = {
                            courses = courses.filterIndexed { i, _ -> i != index }
                        }) {
                            Icon(Icons.Default.Delete, contentDescription = "Remove", tint = TextSecondary)
                        }
                    }
                }
            }
        }
    }
}
