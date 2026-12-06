package com.streamgurd.browser

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF10151B)
private val Panel = Color(0xFF1B242D)
private val Raised = Color(0xFF26333E)
private val Mint = Color(0xFF9CE9C8)
private val Muted = Color(0xFFB4C2CD)
private val White = Color(0xFFF2F6F8)

private enum class MainTab(val label: String, val symbol: String) {
    HOME("Home", "⌂"), MUSIC("Music", "♫"), SAVED("Saved", "☆"),
    CATALOGUE("Sites", "▦"), MORE("More", "•••")
}

@Composable
fun MaterialExpressiveHome(
    protectionEnabled: Boolean,
    browserVisible: Boolean,
    savedSites: List<String>,
    animeSites: List<Pair<String, String>>,
    mangaSites: List<Pair<String, String>>,
    onOpenWebsite: (String) -> Unit,
    onBrowse: () -> Unit,
    onCatalogue: () -> Unit,
    onMusic: () -> Unit,
    onSaved: () -> Unit,
    onMenu: () -> Unit,
    onToggleProtection: () -> Unit,
    onHideControls: () -> Unit
) {
    var tab by remember { mutableStateOf(MainTab.HOME) }
    var protected by remember(protectionEnabled) { mutableStateOf(protectionEnabled) }
    var address by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Anime") }

    BackHandler(enabled = !browserVisible && tab != MainTab.HOME) {
        tab = MainTab.HOME
    }

    MaterialTheme(colorScheme = darkColorScheme(
        background = Ink, surface = Panel, surfaceVariant = Raised,
        primary = Mint, onPrimary = Ink, onBackground = White,
        onSurface = White, onSurfaceVariant = Muted,
        secondary = Color(0xFFB9C8FF)
    )) {
        Scaffold(
            containerColor = Ink,
            bottomBar = {
                NavigationBar(containerColor = Panel, contentColor = White) {
                    MainTab.values().forEach { item ->
                        NavigationBarItem(
                            selected = tab == item,
                            onClick = { tab = item },
                            icon = { Text(item.symbol, fontSize = 21.sp) },
                            label = { Text(item.label, fontSize = 11.sp) }
                        )
                    }
                }
            }
        ) { padding ->
            when (tab) {
                MainTab.HOME -> HomePage(
                    protected, address,
                    onAddress = { address = it },
                    onOpen = { onOpenWebsite(address); address = "" },
                    onBrowse = onBrowse,
                    onMusic = { tab = MainTab.MUSIC },
                    onSaved = { tab = MainTab.SAVED },
                    onCatalogue = { tab = MainTab.CATALOGUE },
                    onProtection = { tab = MainTab.MORE }
                , padding = padding)
                MainTab.MUSIC -> MusicPage(padding, onMusic)
                MainTab.SAVED -> SavedPage(savedSites, padding, onOpenWebsite, onSaved)
                MainTab.CATALOGUE -> CataloguePage(
                    if (category == "Anime") animeSites else mangaSites,
                    category, { category = it }, padding, onOpenWebsite, onCatalogue
                )
                MainTab.MORE -> MorePage(
                    protected, padding,
                    onToggle = { protected = !protected; onToggleProtection() },
                    onMenu = onMenu,
                    onHideControls = onHideControls
                )
            }
        }
    }
}

@Composable
private fun HomePage(
    protected: Boolean,
    address: String,
    onAddress: (String) -> Unit,
    onOpen: () -> Unit,
    onBrowse: () -> Unit,
    onMusic: () -> Unit,
    onSaved: () -> Unit,
    onCatalogue: () -> Unit,
    onProtection: () -> Unit,
    padding: PaddingValues
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(padding),
        contentPadding = PaddingValues(start = 18.dp, end = 18.dp, top = 18.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(shape = RoundedCornerShape(17.dp), color = Raised, modifier = Modifier.size(48.dp)) {
                    Box(contentAlignment = Alignment.Center) { Text("S", color = Mint, fontSize = 25.sp, fontWeight = FontWeight.Bold) }
                }
                Column(Modifier.weight(1f).padding(start = 12.dp)) {
                    Text("Safeguard", color = White, fontSize = 21.sp, fontWeight = FontWeight.Bold)
                    Text("BROWSE WITH MORE CONTROL", color = Muted, fontSize = 9.sp, letterSpacing = 1.4.sp)
                }
                AssistChip(onClick = onProtection, label = { Text(if (protected) "Protected" else "Paused") })
            }
        }
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("Your web, your space.", color = White, fontSize = 29.sp, lineHeight = 34.sp, fontWeight = FontWeight.Bold)
                Text("A focused browser with saved sites, content discovery and built-in domain filtering.", color = Muted, fontSize = 14.sp, lineHeight = 21.sp)
            }
        }
        item {
            Card(shape = RoundedCornerShape(25.dp), colors = CardDefaults.cardColors(containerColor = Panel)) {
                Column(Modifier.fillMaxWidth().padding(15.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("SEARCH OR ENTER A WEBSITE", color = Muted, fontSize = 10.sp, letterSpacing = 1.2.sp, fontWeight = FontWeight.Bold)
                    Row(
                        Modifier.fillMaxWidth().clip(RoundedCornerShape(18.dp)).background(Raised).padding(horizontal = 14.dp, vertical = 15.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("⌕", color = Mint, fontSize = 22.sp)
                        Spacer(Modifier.width(10.dp))
                        Box(Modifier.weight(1f)) {
                            if (address.isBlank()) Text("Search or enter URL", color = Muted, fontSize = 14.sp)
                            BasicTextField(value = address, onValueChange = onAddress, singleLine = true, textStyle = androidx.compose.ui.text.TextStyle(color = White, fontSize = 14.sp), modifier = Modifier.fillMaxWidth())
                        }
                    }
                    Button(onClick = onOpen, modifier = Modifier.fillMaxWidth().height(48.dp), shape = RoundedCornerShape(16.dp), colors = ButtonDefaults.buttonColors(containerColor = Mint, contentColor = Ink)) {
                        Text("Open website", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
        item { Text("QUICK ACCESS", color = Muted, fontSize = 11.sp, letterSpacing = 1.5.sp, fontWeight = FontWeight.Bold) }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                QuickCard("◎", "Browse", Modifier.weight(1f), onBrowse)
                QuickCard("♫", "Music", Modifier.weight(1f), onMusic)
                QuickCard("☆", "Saved", Modifier.weight(1f), onSaved)
                QuickCard("▦", "Sites", Modifier.weight(1f), onCatalogue)
            }
        }
        item {
            Card(shape = RoundedCornerShape(25.dp), colors = CardDefaults.cardColors(containerColor = Raised), onClick = onProtection) {
                Row(Modifier.fillMaxWidth().padding(17.dp), verticalAlignment = Alignment.CenterVertically) {
                    Surface(shape = CircleShape, color = if (protected) Color(0xFF285341) else Color(0xFF48413B), modifier = Modifier.size(42.dp)) {
                        Box(contentAlignment = Alignment.Center) { Text("✓", color = Mint, fontSize = 20.sp) }
                    }
                    Column(Modifier.weight(1f).padding(start = 12.dp)) {
                        Text(if (protected) "Protection is active" else "Protection is paused", color = White, fontWeight = FontWeight.SemiBold)
                        Text("Domain-based filtering · Best effort", color = Muted, fontSize = 11.sp)
                    }
                    Text("›", color = Mint, fontSize = 28.sp)
                }
            }
        }
        item {
            Card(shape = RoundedCornerShape(25.dp), colors = CardDefaults.cardColors(containerColor = Panel), onClick = onCatalogue) {
                Column(Modifier.padding(18.dp)) {
                    Text("DISCOVER", color = Mint, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.3.sp)
                    Text("Anime & manga websites", color = White, fontSize = 19.sp, fontWeight = FontWeight.Bold)
                    Text("Browse the saved catalogue and open a site in the browser.", color = Muted, fontSize = 12.sp)
                }
            }
        }
        item { Text("Filtering is best-effort and cannot guarantee removal of every ad or tracker.", color = Muted, fontSize = 10.sp, modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)) }
    }
}

@Composable
private fun QuickCard(symbol: String, title: String, modifier: Modifier, onClick: () -> Unit) {
    Card(onClick = onClick, modifier = modifier.height(94.dp), shape = RoundedCornerShape(21.dp), colors = CardDefaults.cardColors(containerColor = Panel)) {
        Column(Modifier.fillMaxSize().padding(8.dp), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
            Text(symbol, color = Mint, fontSize = 24.sp)
            Text(title, color = White, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
private fun PageHeader(title: String, subtitle: String, padding: PaddingValues) {
    Column(Modifier.fillMaxWidth().padding(padding).padding(start = 18.dp, end = 18.dp, top = 20.dp, bottom = 12.dp)) {
        Text(title, color = White, fontSize = 27.sp, fontWeight = FontWeight.Bold)
        Text(subtitle, color = Muted, fontSize = 13.sp)
    }
}

@Composable
private fun MusicPage(padding: PaddingValues, onOpenMusic: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(padding).padding(18.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        PageHeader("Music", "Find tracks and control playback", PaddingValues(0.dp))
        Card(shape = RoundedCornerShape(28.dp), colors = CardDefaults.cardColors(containerColor = Raised)) {
            Column(Modifier.fillMaxWidth().padding(22.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("♫", color = Mint, fontSize = 42.sp)
                Text("Your soundtrack.", color = White, fontSize = 25.sp, fontWeight = FontWeight.Bold)
                Text("Search the connected JioSaavn catalogue and play available streams.", color = Muted, fontSize = 13.sp)
                Button(onClick = onOpenMusic, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = Mint, contentColor = Ink)) { Text("Open music player") }
            }
        }
        InfoCard("Playback", "Uses the existing ExoPlayer engine. Playback state and stream errors are reported by the player.")
        InfoCard("Search", "Search songs, artists and albums through the configured music service.")
    }
}

@Composable
private fun SavedPage(sites: List<String>, padding: PaddingValues, onOpen: (String) -> Unit, onAdd: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(padding)) {
        PageHeader("Saved websites", "Your bookmarks stored on this device", PaddingValues(0.dp))
        if (sites.isEmpty()) {
            EmptyCard("Nothing saved yet", "Save a website from the browser menu and it will appear here.", Modifier.padding(horizontal = 18.dp))
        } else {
            LazyColumn(contentPadding = PaddingValues(horizontal = 18.dp, vertical = 8.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
                items(sites) { site ->
                    Card(onClick = { onOpen(site) }, shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = Panel)) {
                        Row(Modifier.fillMaxWidth().padding(15.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text("↗", color = Mint, fontSize = 20.sp)
                            Text(site, color = White, fontSize = 13.sp, maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.weight(1f).padding(start = 12.dp))
                            Text("›", color = Muted, fontSize = 22.sp)
                        }
                    }
                }
            }
        }
        OutlinedButton(onClick = onAdd, modifier = Modifier.fillMaxWidth().padding(horizontal = 18.dp)) { Text("Open saved manager") }
    }
}

@Composable
private fun CataloguePage(
    sites: List<Pair<String, String>>,
    category: String,
    onCategory: (String) -> Unit,
    padding: PaddingValues,
    onOpen: (String) -> Unit,
    onRefresh: () -> Unit
) {
    Column(Modifier.fillMaxSize().padding(padding)) {
        PageHeader("Site catalogue", "Anime and manga destinations", PaddingValues(0.dp))
        Row(Modifier.padding(horizontal = 18.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("Anime", "Manga").forEach { item ->
                if (category == item) Button(onClick = { onCategory(item) }, modifier = Modifier.weight(1f), colors = ButtonDefaults.buttonColors(containerColor = Mint, contentColor = Ink)) { Text(item) }
                else OutlinedButton(onClick = { onCategory(item) }, modifier = Modifier.weight(1f)) { Text(item) }
            }
        }
        if (sites.isEmpty()) EmptyCard("Catalogue not available", "Cached entries will appear here after the catalogue has loaded.", Modifier.padding(18.dp))
        else LazyColumn(contentPadding = PaddingValues(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(sites, key = { it.second }) { site ->
                Card(onClick = { onOpen(site.second) }, shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = Panel)) {
                    Column(Modifier.fillMaxWidth().padding(15.dp)) {
                        Text(site.first, color = White, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                        Text(site.second, color = Muted, fontSize = 11.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    }
                }
            }
        }
        OutlinedButton(onClick = onRefresh, modifier = Modifier.fillMaxWidth().padding(horizontal = 18.dp)) { Text("Refresh catalogue") }
    }
}

@Composable
private fun MorePage(
    enabled: Boolean,
    padding: PaddingValues,
    onToggle: () -> Unit,
    onMenu: () -> Unit,
    onHideControls: () -> Unit
) {
    LazyColumn(Modifier.fillMaxSize().padding(padding), contentPadding = PaddingValues(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { PageHeader("More", "Protection, browser tools and app settings", PaddingValues(0.dp)) }
        item {
            Card(shape = RoundedCornerShape(23.dp), colors = CardDefaults.cardColors(containerColor = Raised)) {
                Row(Modifier.fillMaxWidth().padding(17.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("Domain protection", color = White, fontWeight = FontWeight.Bold)
                        Text(if (enabled) "Filtering is enabled" else "Filtering is paused", color = Muted, fontSize = 12.sp)
                    }
                    Switch(checked = enabled, onCheckedChange = { onToggle() })
                }
            }
        }
        item { InfoCard("Browser settings", "Cookies, cache, privacy information and browser controls are managed by the existing browser settings.") }
        item { ActionCard("Browser menu", "History, clear data, policies and app information", onMenu) }
        item { ActionCard("Hide browser controls", "Toggle the compact browsing interface", onHideControls) }
        item { InfoCard("About Safeguard", "Local bookmarks and browsing history are stored on this device. Domain filtering is best-effort.") }
    }
}

@Composable
private fun InfoCard(title: String, description: String) {
    Card(shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = Panel)) {
        Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
            Text(title, color = White, fontWeight = FontWeight.SemiBold)
            Text(description, color = Muted, fontSize = 12.sp, lineHeight = 18.sp)
        }
    }
}

@Composable
private fun ActionCard(title: String, description: String, onClick: () -> Unit) {
    Card(onClick = onClick, shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = Panel)) {
        Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
            Text(title, color = White, fontWeight = FontWeight.SemiBold)
            Text(description, color = Muted, fontSize = 12.sp)
        }
    }
}

@Composable
private fun EmptyCard(title: String, description: String, modifier: Modifier = Modifier) {
    Card(modifier.fillMaxWidth(), shape = RoundedCornerShape(22.dp), colors = CardDefaults.cardColors(containerColor = Panel)) {
        Column(Modifier.fillMaxWidth().padding(22.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
            Text("◌", color = Mint, fontSize = 30.sp)
            Text(title, color = White, fontWeight = FontWeight.Bold)
            Text(description, color = Muted, fontSize = 12.sp)
        }
    }
}
