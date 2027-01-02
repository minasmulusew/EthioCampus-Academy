package com.ethiocampus.academy.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ethiocampus.academy.ui.theme.*

data class UniversityInfo(
    val name: String,
    val location: String,
    val type: String
)

@Composable
fun UniversitiesAndProfileScreen(
    onOpenWebPage: (String, String) -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    var showPaymentDialog by remember { mutableStateOf(false) }

    val universities = listOf(
        UniversityInfo("Addis Ababa University (AAU)", "Addis Ababa", "Research University"),
        UniversityInfo("Debre Markos University (DMU)", "Debre Markos, Amhara", "Comprehensive University"),
        UniversityInfo("Bahir Dar University (BDU)", "Bahir Dar, Amhara", "Research University"),
        UniversityInfo("Jimma University (JU)", "Jimma, Oromia", "Research University"),
        UniversityInfo("Hawassa University (HU)", "Hawassa, Sidama", "Research University"),
        UniversityInfo("Adama Science & Technology (ASTU)", "Adama, Oromia", "Science & Technology"),
        UniversityInfo("Addis Ababa Science & Tech (AASTU)", "Addis Ababa", "Science & Technology"),
        UniversityInfo("University of Gondar (UoG)", "Gondar, Amhara", "Research University"),
        UniversityInfo("Mekelle University (MU)", "Mekelle, Tigray", "Research University"),
        UniversityInfo("Haramaya University", "Haramaya, Oromia", "Research University"),
        UniversityInfo("Arba Minch University (AMU)", "Arba Minch, South", "Research University"),
        UniversityInfo("Wollo University", "Dessie / Kombolcha", "Applied Sciences"),
        UniversityInfo("Debre Berhan University (DBU)", "Debre Berhan, Amhara", "Applied Sciences"),
        UniversityInfo("Wolaita Sodo University", "Wolaita Sodo, South", "Applied Sciences"),
        UniversityInfo("Ambo University", "Ambo, Oromia", "Applied Sciences")
    )

    val filtered = universities.filter {
        it.name.contains(searchQuery, ignoreCase = true) ||
                it.location.contains(searchQuery, ignoreCase = true)
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Account & VIP Upgrade Card
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = CardSurface),
                border = BorderStroke(1.dp, GoldAccent)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text("EthioCampus Student Portal", color = TextPrimary, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                            Text("Login, Dashboard & VIP Access", color = TextSecondary, fontSize = 12.sp)
                        }
                        Icon(Icons.Default.WorkspacePremium, contentDescription = null, tint = GoldAccent, modifier = Modifier.size(30.dp))
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            onClick = { onOpenWebPage("Student Login", "file:///android_asset/login.html") },
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(containerColor = TealAccent, contentColor = DarkNavyBg)
                        ) {
                            Text("Login / Register", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        }
                        OutlinedButton(
                            onClick = { showPaymentDialog = true },
                            modifier = Modifier.weight(1f),
                            border = BorderStroke(1.dp, GoldAccent)
                        ) {
                            Text("VIP (Telebirr/CBE)", color = GoldAccent, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        }
                    }
                }
            }
        }

        // Universities Section Header
        item {
            Text(
                "Ethiopian Public Universities",
                color = GoldAccent,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
            Spacer(modifier = Modifier.height(6.dp))
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = { Text("Search university or city...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = GoldAccent) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = RoundedCornerShape(12.dp)
            )
        }

        items(filtered) { uni ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onOpenWebPage(uni.name, "file:///android_asset/dashboard.html") },
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = CardSurface)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(uni.name, color = TextPrimary, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        Text("${uni.location} • ${uni.type}", color = TextSecondary, fontSize = 12.sp)
                    }
                    Icon(Icons.Default.ChevronRight, contentDescription = null, tint = TealAccent)
                }
            }
        }
    }

    if (showPaymentDialog) {
        AlertDialog(
            onDismissRequest = { showPaymentDialog = false },
            containerColor = CardSurface,
            title = { Text("VIP Package Payment", color = GoldAccent, fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("ሁሉንም ሞጁሎች፣ ፈተናዎች እና AI Tutor ለመክፈት ከታች ባሉት አማራጮች ይክፈሉ፦", color = TextPrimary, fontSize = 13.sp)
                    Text("• Telebirr: 09XXXXXXXX (Minas Mulusew)", color = TealAccent, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    Text("• CBE Account: 1000XXXXXXXXX", color = GoldAccent, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    Text("ከከፈሉ በኋላ ደረሰኙን በ Telegram @lifesoftechnology ይላኩ።", color = TextSecondary, fontSize = 12.sp)
                }
            },
            confirmButton = {
                TextButton(onClick = { showPaymentDialog = false }) {
                    Text("Close", color = TealAccent)
                }
            }
        )
    }
}
