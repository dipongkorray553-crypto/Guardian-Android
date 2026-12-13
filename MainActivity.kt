package com.dipongkor.guardian

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF090B10)
private val Panel = Color(0xFF151922)
private val Yellow = Color(0xFFFFD21A)
private val Teal = Color(0xFF087F79)
private val Muted = Color(0xFFAAB2C0)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { GuardianApp() }
    }
}

@Composable
fun GuardianApp() {
    var hostEnabled by remember { mutableStateOf(false) }
    var onlineMode by remember { mutableStateOf(false) }
    var showInfo by remember { mutableStateOf(false) }

    MaterialTheme(colorScheme = darkColorScheme(
        background = Ink, surface = Panel, primary = Yellow,
        secondary = Teal, onBackground = Color.White, onSurface = Color.White
    )) {
        Surface(Modifier.fillMaxSize(), color = Ink) {
            Column(
                Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("GUARDIAN", color = Muted, fontSize = 12.sp, letterSpacing = 3.sp)
                        Text("হোম", fontSize = 30.sp, fontWeight = FontWeight.Bold)
                    }
                    Surface(color = Yellow, shape = RoundedCornerShape(50)) {
                        Text("G", Modifier.padding(horizontal = 18.dp, vertical = 12.dp),
                            color = Ink, fontWeight = FontWeight.Black, fontSize = 20.sp)
                    }
                }

                CardBlock(Modifier.fillMaxWidth(), Ink) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text("● ডিভাইস স্ট্যাটাস", color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.Bold)
                            Text(if (hostEnabled) "Guardian পরিষেবা চালু" else "Guardian পরিষেবা বন্ধ",
                                color = Muted, fontSize = 13.sp)
                        }
                        Icon(Icons.Default.PhoneAndroid, null, tint = Yellow, modifier = Modifier.size(42.dp))
                    }
                }

                CardBlock(Modifier.fillMaxWidth(), Yellow) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text("সংযোগ", color = Ink, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                            Text("অনলাইন রিমোট ফিচার ব্যবহারের জন্য সংযোগ চালু করুন",
                                color = Color(0xFF4A3B00), fontSize = 13.sp)
                            Spacer(Modifier.height(10.dp))
                            Text(if (hostEnabled) "ON" else "OFF", color = Ink, fontWeight = FontWeight.Bold)
                        }
                        Switch(checked = hostEnabled, onCheckedChange = { hostEnabled = it },
                            colors = SwitchDefaults.colors(checkedThumbColor = Color.White,
                                checkedTrackColor = Teal, uncheckedThumbColor = Color.White))
                    }
                }

                CardBlock(Modifier.fillMaxWidth(), Teal) {
                    Text("কন্ট্রোল প্যানেল", color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.Bold)
                    Text("অনুমোদিত ডিভাইস তথ্য ও নিরাপদ পারিবারিক ফিচার এক জায়গায়",
                        color = Color(0xFFD4F4F0), fontSize = 14.sp)
                    Spacer(Modifier.height(8.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("অনলাইন মোড", Modifier.weight(1f), color = Color.White)
                        Switch(checked = onlineMode, onCheckedChange = { onlineMode = it && hostEnabled })
                    }
                    Text(if (!hostEnabled && onlineMode) "সংযোগ চালু না থাকায় অনলাইন মোড বন্ধ" else
                        if (onlineMode) "অনলাইন সংযোগ নির্বাচিত" else "অফলাইন মোড",
                        color = Color(0xFFD4F4F0), fontSize = 12.sp)
                }

                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    FeatureCard("ডিভাইস তথ্য", "ব্যাটারি ও স্টোরেজ", Icons.Default.PhoneAndroid, Modifier.weight(1f))
                    FeatureCard("অ্যাপ ব্যবহার", "ব্যবহারকারীর অনুমতিতে", Icons.Default.QueryStats, Modifier.weight(1f))
                }
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    FeatureCard("লোকেশন শেয়ার", "স্পষ্ট অনুমতি প্রয়োজন", Icons.Default.LocationOn, Modifier.weight(1f))
                    FeatureCard("স্ক্রিন শেয়ার", "প্রতি সেশনে সম্মতি প্রয়োজন", Icons.Default.ScreenShare, Modifier.weight(1f))
                }
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    FeatureCard("My Personal", "PIN-সুরক্ষিত ব্যক্তিগত ফাইল", Icons.Default.Lock, Modifier.weight(1f))
                    FeatureCard("সেটিংস", "ভাষা, নিরাপত্তা, অ্যাকাউন্ট", Icons.Default.Settings, Modifier.weight(1f))
                }

                OutlinedButton(onClick = { showInfo = true }, modifier = Modifier.fillMaxWidth()) {
                    Icon(Icons.Default.Info, null)
                    Spacer(Modifier.width(8.dp))
                    Text("নিরাপত্তা ও অনুমতি সম্পর্কে")
                }
                Text("Guardian v1.0.0 • Hybrid-ready starter", color = Muted, fontSize = 11.sp,
                    modifier = Modifier.align(Alignment.CenterHorizontally))
            }
        }
    }

    if (showInfo) {
        AlertDialog(
            onDismissRequest = { showInfo = false },
            title = { Text("স্বচ্ছতা ও অনুমতি") },
            text = { Text("Guardian কেবল দৃশ্যমান ও ব্যবহারকারীর অনুমোদিত ফিচার ব্যবহার করবে। লোকেশন, স্ক্রিন শেয়ার, ক্যামেরা বা মাইক্রোফোনের মতো সংবেদনশীল সুবিধা চালুর আগে Android-এর অনুমতি ও স্পষ্ট সম্মতি প্রয়োজন।") },
            confirmButton = { TextButton(onClick = { showInfo = false }) { Text("ঠিক আছে") } }
        )
    }
}

@Composable
private fun CardBlock(modifier: Modifier = Modifier, color: Color, content: @Composable ColumnScope.() -> Unit) {
    Card(modifier, shape = RoundedCornerShape(25.dp), colors = CardDefaults.cardColors(containerColor = color),
        elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)) {
        Column(Modifier.padding(18.dp), content = content)
    }
}

@Composable
private fun FeatureCard(title: String, subtitle: String, icon: androidx.compose.ui.graphics.vector.ImageVector, modifier: Modifier = Modifier) {
    Card(modifier.height(132.dp), shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = Panel)) {
        Column(Modifier.fillMaxSize().padding(14.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
            Icon(icon, null, tint = Yellow, modifier = Modifier.size(25.dp))
            Text(title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 15.sp)
            Text(subtitle, color = Muted, fontSize = 11.sp)
        }
    }
}
