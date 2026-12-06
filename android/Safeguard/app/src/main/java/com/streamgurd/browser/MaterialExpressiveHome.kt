package com.streamgurd.browser

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF101318)
private val Panel = Color(0xFF1C222B)
private val PanelRaised = Color(0xFF252D38)
private val Mint = Color(0xFFB6F2D5)
private val SoftText = Color(0xFFB8C2CE)

@Composable
fun MaterialExpressiveHome(
    protectionEnabled: Boolean,
    onAddWebsite: () -> Unit,
    onCatalogue: () -> Unit,
    onMusic: () -> Unit,
    onSaved: () -> Unit,
    onMenu: () -> Unit,
    onToggleProtection: () -> Unit,
    onHideControls: () -> Unit
) {
    var isProtected by remember(protectionEnabled) { mutableStateOf(protectionEnabled) }
    val toggleProtection = { isProtected = !isProtected; onToggleProtection() }
    MaterialTheme(
        colorScheme = darkColorScheme(
            background = Ink,
            surface = Panel,
            surfaceVariant = PanelRaised,
            primary = Mint,
            onPrimary = Ink,
            onBackground = Color(0xFFF4F6F8),
            onSurface = Color(0xFFF4F6F8),
            onSurfaceVariant = SoftText,
            secondary = Color(0xFFB8C8FF)
        )
    ) {
        Surface(modifier = Modifier.fillMaxSize(), color = Ink) {
            Column(
                modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 18.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Surface(shape = RoundedCornerShape(18.dp), color = PanelRaised, modifier = Modifier.size(48.dp)) {
                        androidx.compose.foundation.layout.Box(contentAlignment = Alignment.Center) {
                            Text("☠", fontSize = 25.sp, color = Mint)
                        }
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Strawhat Pirate", fontSize = 20.sp, fontWeight = FontWeight.Bold, letterSpacing = (-0.4).sp)
                        Text("THE GRAND LINE BROWSER", fontSize = 10.sp, color = SoftText, letterSpacing = 1.5.sp)
                    }
                    AssistChip(
                        onClick = toggleProtection,
                        label = { Text(if (isProtected) "Protected" else "Paused", fontSize = 11.sp) },
                        leadingIcon = { Text(if (isProtected) "●" else "○", color = if (isProtected) Mint else SoftText) }
                    )
                }

                Card(
                    modifier = Modifier.fillMaxWidth().animateContentSize(),
                    shape = RoundedCornerShape(topStart = 34.dp, topEnd = 34.dp, bottomStart = 24.dp, bottomEnd = 34.dp),
                    colors = CardDefaults.cardColors(containerColor = Panel)
                ) {
                    Column(modifier = Modifier.fillMaxWidth().padding(22.dp), verticalArrangement = Arrangement.spacedBy(13.dp)) {
                        Surface(shape = CircleShape, color = PanelRaised, modifier = Modifier.size(58.dp)) {
                            androidx.compose.foundation.layout.Box(contentAlignment = Alignment.Center) {
                                Text("⌁", fontSize = 35.sp, color = Mint)
                            }
                        }
                        Text("A calmer way to explore.", fontSize = 27.sp, lineHeight = 32.sp, fontWeight = FontWeight.Bold)
                        Text(
                            "Browse your favourite sites with a built-in tracker filter, saved links and an anime & manga catalogue.",
                            color = SoftText, fontSize = 14.sp, lineHeight = 21.sp
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            AssistChip(onClick = toggleProtection, label = { Text("Tracker filter") })
                            AssistChip(onClick = onCatalogue, label = { Text("Site catalogue") })
                        }
                        Button(
                            onClick = onAddWebsite,
                            modifier = Modifier.fillMaxWidth().height(54.dp),
                            shape = RoundedCornerShape(20.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Mint, contentColor = Ink)
                        ) {
                            Text("＋  Add a website", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                        }
                        OutlinedButton(
                            onClick = onCatalogue,
                            modifier = Modifier.fillMaxWidth().height(50.dp),
                            shape = RoundedCornerShape(18.dp)
                        ) {
                            Text("Explore anime & manga sites")
                        }
                    }
                }

                Text("QUICK ACCESS", fontSize = 11.sp, color = SoftText, fontWeight = FontWeight.Bold, letterSpacing = 1.7.sp)
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    QuickAction("♫", "Music", Modifier.weight(1f), onMusic)
                    QuickAction("☆", "Saved", Modifier.weight(1f), onSaved)
                    QuickAction("•••", "More", Modifier.weight(1f), onMenu)
                }
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = PanelRaised)
                ) {
                    Row(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Surface(shape = CircleShape, color = if (isProtected) Color(0xFF24483B) else Color(0xFF41434A), modifier = Modifier.size(10.dp)) {}
                        Column(modifier = Modifier.weight(1f).padding(start = 12.dp)) {
                            Text(if (isProtected) "Protection is on" else "Protection is paused", fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                            Text("Domain-based filtering · Best effort", color = SoftText, fontSize = 11.sp)
                        }
                        Text("›", color = Mint, fontSize = 25.sp)
                    }
                }
                Text("Filtering cannot guarantee removal of every ad or tracker.", color = SoftText, fontSize = 11.sp, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp))
            }
        }
    }
}

@Composable
private fun QuickAction(symbol: String, label: String, modifier: Modifier, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = modifier.height(104.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Panel)
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(12.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(symbol, fontSize = 25.sp, color = Mint, fontWeight = FontWeight.Medium)
            Spacer(Modifier.height(6.dp))
            Text(label, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
        }
    }
}
