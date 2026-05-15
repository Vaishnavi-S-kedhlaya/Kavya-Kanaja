package com.kavyakanaja.app

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.LibraryBooks
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import kotlinx.coroutines.delay

private val PrimaryMaroon = Color(0xFF8B1538)
private val DarkMaroon = Color(0xFF5D0E29)
private val Gold = Color(0xFFD4AF37)
private val Cream = Color(0xFFF5F5DC)
private val LightYellow = Color(0xFFFFFEF0)

data class Poem(
    val id: String,
    val poetId: String,
    val poet: String,
    val poetEnglish: String,
    val era: String,
    val verseKannada: String,
    val verseRoman: String,
    val meanings: Map<String, String>,
    val themeTags: List<String>
)

data class Poet(
    val id: String,
    val nameKannada: String,
    val nameEnglish: String,
    val lifespan: String,
    val biography: String,
    val legacy: String
)

class KavyaViewModel : ViewModel() {
    var searchQuery by mutableStateOf("")
        private set
    var selectedTheme by mutableStateOf("All")
        private set
    private val favorites = mutableStateListOf<String>()

    val poems = listOf(
        Poem(
            id = "kv_001",
            poetId = "poet_kuvempu",
            poet = "ಕುವೆಂಪು",
            poetEnglish = "Kuvempu",
            era = "Modern Era",
            verseKannada = "ಕಾಡು ಬೆಟ್ಟ ಕಲ್ಲು ಗಿಡ ಮರಗಳೆಲ್ಲವೂ\nನಮ್ಮ ಬಂಧುಗಳು ನಮ್ಮ ಮಕ್ಕಳು\nನಮ್ಮ ಬಾಳಿನ ಅರ್ಥವನ್ನು ನಮಗೆ\nಅವು ತಿಳಿಸುತ್ತವೆ ಅಲ್ಲವೆ?",
            verseRoman = "Kaadu betta kallu gida maragalellavoo\nNamma bandhugalu namma makkalu\nNamma baalina arthavannu namage\nAvu tilisuttave allave?",
            meanings = mapOf(
                "ಕಾಡು" to "Forest",
                "ಬೆಟ್ಟ" to "Mountain",
                "ಬಂಧುಗಳು" to "Relatives or kin",
                "ಅರ್ಥವನ್ನು" to "Meaning or purpose"
            ),
            themeTags = listOf("Nature", "Philosophy", "Ecology")
        ),
        Poem(
            id = "br_001",
            poetId = "poet_bendre",
            poet = "ಡಿ.ಆರ್. ಬೇೇಂದ್ರೆ",
            poetEnglish = "D. R. Bendre",
            era = "Navodaya Period",
            verseKannada = "ನಾಕು ತಂತಿ ನಾದದಲಿ\nಬಾಳು ಹಾಡುತಿದೆ ಮಧುರವಾಗಿ\nಮನದಾಳದ ಬೆಳಕಿನಲ್ಲಿ\nಕವಿತೆ ಮೂಡಿದೆ ನವವಾಗಿ",
            verseRoman = "Naaku tanti naadadali\nBaalu haadutide madhuravaagi\nManadaalada belakinalli\nKavite moodide navavaagi",
            meanings = mapOf(
                "ನಾದದಲಿ" to "In resonance or sound",
                "ಬಾಳು" to "Life",
                "ಮನದಾಳದ" to "From the depth of the heart",
                "ಕವಿತೆ" to "Poetry"
            ),
            themeTags = listOf("Devotion", "Music", "Life")
        ),
        Poem(
            id = "ak_001",
            poetId = "poet_akkamahadevi",
            poet = "ಅಕ್ಕ ಮಹಾದೇವಿ",
            poetEnglish = "Akka Mahadevi",
            era = "Vachana Period",
            verseKannada = "ಬೆಟ್ಟದ ಮೇಲೊಂದು ಮನೆಯ ಮಾಡಿ\nಮೃಗಗಳಿಗೆ ಅಂಜಿದೊಡೆಂತಯ್ಯ\nಸಮುದ್ರದ ತಡಿಯಲೊಂದು ಮನೆಯ ಮಾಡಿ\nನೊರೆತೆರೆಗಳಿಗೆ ಅಂಜಿದೊಡೆಂತಯ್ಯ",
            verseRoman = "Bettada melondu maneya maadi\nMrigagalige anjidodentayya\nSamudrada tadiyalondu maneya maadi\nNoreteregalige anjidodentayya",
            meanings = mapOf(
                "ಬೆಟ್ಟದ" to "Of the mountain",
                "ಮೃಗಗಳಿಗೆ" to "To wild animals",
                "ಸಮುದ್ರದ" to "Of the sea",
                "ನೊರೆತೆರೆಗಳಿಗೆ" to "To foaming waves"
            ),
            themeTags = listOf("Devotion", "Philosophy", "Courage")
        )
    )

    val poets = listOf(
        Poet(
            id = "poet_kuvempu",
            nameKannada = "ಕುವೆಂಪು",
            nameEnglish = "Kuvempu",
            lifespan = "1904-1994",
            biography = "Kuppali Venkatappa Puttappa was a major modern Kannada poet, playwright, novelist, and thinker. He was the first Kannada writer to receive the Jnanpith Award.",
            legacy = "His idea of Vishwa Manava, the universal human, remains one of Kannada literature's most influential cultural visions."
        ),
        Poet(
            id = "poet_bendre",
            nameKannada = "ಡಿ.ಆರ್. ಬೇೇಂದ್ರೆ",
            nameEnglish = "D. R. Bendre",
            lifespan = "1896-1981",
            biography = "Dattatreya Ramachandra Bendre, known as Varakavi, shaped modern Kannada lyric poetry with musical language and philosophical range.",
            legacy = "Bendre's poems are cherished for making everyday speech feel luminous, rhythmic, and deeply reflective."
        ),
        Poet(
            id = "poet_akkamahadevi",
            nameKannada = "ಅಕ್ಕ ಮಹಾದೇವಿ",
            nameEnglish = "Akka Mahadevi",
            lifespan = "c. 12th century",
            biography = "Akka Mahadevi was a revered Kannada vachana poet and mystic of the Veerashaiva Bhakti movement.",
            legacy = "Her vachanas are remembered for spiritual intensity, fearless selfhood, and striking poetic images."
        )
    )

    val themes = listOf("All", "Nature", "Devotion", "Philosophy", "Jnanpith")

    val dailyPoem: Poem
        get() = poems.first()

    val filteredPoems: List<Poem>
        get() = poems.filter { poem ->
            val queryMatch = searchQuery.isBlank() ||
                poem.poet.contains(searchQuery, ignoreCase = true) ||
                poem.poetEnglish.contains(searchQuery, ignoreCase = true) ||
                poem.verseKannada.contains(searchQuery, ignoreCase = true) ||
                poem.themeTags.any { it.contains(searchQuery, ignoreCase = true) }
            val themeMatch = selectedTheme == "All" ||
                (selectedTheme == "Jnanpith" && poem.poetEnglish in listOf("Kuvempu", "D. R. Bendre")) ||
                poem.themeTags.any { it.equals(selectedTheme, ignoreCase = true) }
            queryMatch && themeMatch
        }

    val favoritePoems: List<Poem>
        get() = poems.filter { it.id in favorites }

    fun updateSearchQuery(value: String) {
        searchQuery = value
    }

    fun updateTheme(value: String) {
        selectedTheme = value
    }

    fun toggleFavorite(poemId: String) {
        if (poemId in favorites) favorites.remove(poemId) else favorites.add(poemId)
    }

    fun isFavorite(poemId: String): Boolean = poemId in favorites
    fun poemById(poemId: String): Poem? = poems.firstOrNull { it.id == poemId }
    fun poetById(poetId: String): Poet? = poets.firstOrNull { it.id == poetId }
    fun poemsByPoet(poetId: String): List<Poem> = poems.filter { it.poetId == poetId }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            KavyaKanajaTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    AppNavigation()
                }
            }
        }
    }
}

@Composable
fun KavyaKanajaTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = androidx.compose.material3.lightColorScheme(
            primary = PrimaryMaroon,
            secondary = Gold,
            background = Cream,
            surface = Color.White,
            onPrimary = Color.White,
            onSurface = Color(0xFF1D1B20)
        ),
        typography = MaterialTheme.typography,
        content = content
    )
}

@Composable
fun AppNavigation(appState: KavyaViewModel = viewModel()) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "splash") {
        composable("splash") { SplashScreen(navController) }
        composable("home") { HomeScreen(navController, appState) }
        composable("library") { LibraryScreen(navController, appState) }
        composable("poets") { PoetsScreen(navController, appState) }
        composable("favorites") { FavoritesScreen(navController, appState) }
        composable(
            "poem/{poemId}",
            arguments = listOf(navArgument("poemId") { type = NavType.StringType })
        ) { backStackEntry ->
            PoemDetailScreen(
                poemId = backStackEntry.arguments?.getString("poemId").orEmpty(),
                navController = navController,
                viewModel = appState
            )
        }
        composable(
            "poet/{poetId}",
            arguments = listOf(navArgument("poetId") { type = NavType.StringType })
        ) { backStackEntry ->
            PoetDetailScreen(
                poetId = backStackEntry.arguments?.getString("poetId").orEmpty(),
                navController = navController,
                viewModel = appState
            )
        }
        composable(
            "explain/{poemId}",
            arguments = listOf(navArgument("poemId") { type = NavType.StringType })
        ) { backStackEntry ->
            ExplanationScreen(
                poemId = backStackEntry.arguments?.getString("poemId").orEmpty(),
                navController = navController,
                viewModel = appState
            )
        }
    }
}

@Composable
fun SplashScreen(navController: NavHostController) {
    val scale = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        scale.animateTo(1f, tween(900))
        delay(1400)
        navController.navigate("home") {
            popUpTo("splash") { inclusive = true }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(PrimaryMaroon, DarkMaroon))),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.scale(scale.value)
        ) {
            Icon(Icons.Filled.Book, contentDescription = null, tint = Gold, modifier = Modifier.size(112.dp))
            Spacer(Modifier.height(24.dp))
            Text("ಕಾವ್ಯ-ಕಣಜ", color = Gold, fontSize = 34.sp, fontWeight = FontWeight.Bold)
            Text("Poetry Granary", color = Color.White, fontSize = 14.sp, modifier = Modifier.padding(top = 8.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavHostController, viewModel: KavyaViewModel) {
    Scaffold(
        topBar = { KavyaTopBar(title = "ಕಾವ್ಯ-ಕಣಜ") },
        bottomBar = { BottomNavigationBar(navController, "home") }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Cream)
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            Text("Poem of the Day", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = PrimaryMaroon)
            Spacer(Modifier.height(12.dp))
            PoemCard(
                poem = viewModel.dailyPoem,
                isFavorite = viewModel.isFavorite(viewModel.dailyPoem.id),
                onFavorite = { viewModel.toggleFavorite(viewModel.dailyPoem.id) },
                onOpen = { navController.navigate("poem/${viewModel.dailyPoem.id}") },
                onExplain = { navController.navigate("explain/${viewModel.dailyPoem.id}") }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LibraryScreen(navController: NavHostController, viewModel: KavyaViewModel) {
    Scaffold(
        topBar = { KavyaTopBar(title = "Library") },
        bottomBar = { BottomNavigationBar(navController, "library") },
        floatingActionButton = {
            FloatingActionButton(onClick = { viewModel.updateTheme("All") }, containerColor = PrimaryMaroon) {
                Icon(Icons.Filled.FilterList, contentDescription = "Reset filters", tint = Color.White)
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Cream)
                .padding(padding)
                .padding(horizontal = 16.dp)
        ) {
            OutlinedTextField(
                value = viewModel.searchQuery,
                onValueChange = viewModel::updateSearchQuery,
                leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                placeholder = { Text("Search poems, poets...") },
                shape = RoundedCornerShape(24.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp)
            )
            ThemeChips(viewModel)
            if (viewModel.filteredPoems.isEmpty()) {
                EmptyState("No poems found", "Try a different search term or theme.")
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(vertical = 12.dp)
                ) {
                    items(viewModel.filteredPoems) { poem ->
                        CompactPoemRow(
                            poem = poem,
                            isFavorite = viewModel.isFavorite(poem.id),
                            onFavorite = { viewModel.toggleFavorite(poem.id) },
                            onOpen = { navController.navigate("poem/${poem.id}") }
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ThemeChips(viewModel: KavyaViewModel) {
    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
        modifier = Modifier.padding(top = 12.dp)
    ) {
        viewModel.themes.forEach { theme ->
            FilterChip(
                selected = viewModel.selectedTheme == theme,
                onClick = { viewModel.updateTheme(theme) },
                label = { Text(theme) }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PoetsScreen(navController: NavHostController, viewModel: KavyaViewModel) {
    Scaffold(
        topBar = { KavyaTopBar(title = "Poets") },
        bottomBar = { BottomNavigationBar(navController, "poets") }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(Cream)
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(viewModel.poets) { poet ->
                ElevatedCard(
                    onClick = { navController.navigate("poet/${poet.id}") },
                    colors = CardDefaults.elevatedCardColors(containerColor = Color.White),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Text(poet.nameKannada, fontSize = 22.sp, fontWeight = FontWeight.Bold, color = PrimaryMaroon)
                        Text("${poet.nameEnglish} • ${poet.lifespan}", color = Color.Gray)
                        Spacer(Modifier.height(8.dp))
                        Text(poet.biography, maxLines = 3, overflow = TextOverflow.Ellipsis)
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoritesScreen(navController: NavHostController, viewModel: KavyaViewModel) {
    Scaffold(
        topBar = { KavyaTopBar(title = "Favorites") },
        bottomBar = { BottomNavigationBar(navController, "favorites") }
    ) { padding ->
        if (viewModel.favoritePoems.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Cream)
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                EmptyState("No favorites yet", "Tap the heart on a poem to save it here.")
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Cream)
                    .padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(viewModel.favoritePoems) { poem ->
                    CompactPoemRow(
                        poem = poem,
                        isFavorite = true,
                        onFavorite = { viewModel.toggleFavorite(poem.id) },
                        onOpen = { navController.navigate("poem/${poem.id}") }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PoemDetailScreen(poemId: String, navController: NavHostController, viewModel: KavyaViewModel) {
    val poem = viewModel.poemById(poemId)
    Scaffold(topBar = { DetailTopBar("Poem", navController) }) { padding ->
        if (poem == null) {
            EmptyState("Poem not found", "Return to the library and try again.")
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Cream)
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp)
            ) {
                PoemCard(
                    poem = poem,
                    isFavorite = viewModel.isFavorite(poem.id),
                    onFavorite = { viewModel.toggleFavorite(poem.id) },
                    onOpen = {},
                    onExplain = { navController.navigate("explain/${poem.id}") }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PoetDetailScreen(poetId: String, navController: NavHostController, viewModel: KavyaViewModel) {
    val poet = viewModel.poetById(poetId)
    Scaffold(topBar = { DetailTopBar("Poet", navController) }) { padding ->
        if (poet == null) {
            EmptyState("Poet not found", "Return to the poets list and try again.")
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Cream)
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp)
            ) {
                Text(poet.nameKannada, fontSize = 30.sp, fontWeight = FontWeight.Bold, color = PrimaryMaroon)
                Text("${poet.nameEnglish} • ${poet.lifespan}", color = Color.Gray)
                Spacer(Modifier.height(16.dp))
                Text("About", fontWeight = FontWeight.Bold, color = PrimaryMaroon)
                Text(poet.biography, modifier = Modifier.padding(top = 6.dp))
                Spacer(Modifier.height(16.dp))
                Text("Legacy", fontWeight = FontWeight.Bold, color = PrimaryMaroon)
                Text(poet.legacy, modifier = Modifier.padding(top = 6.dp))
                Spacer(Modifier.height(20.dp))
                Text("Poems", fontWeight = FontWeight.Bold, color = PrimaryMaroon)
                viewModel.poemsByPoet(poet.id).forEach { poem ->
                    CompactPoemRow(
                        poem = poem,
                        isFavorite = viewModel.isFavorite(poem.id),
                        onFavorite = { viewModel.toggleFavorite(poem.id) },
                        onOpen = { navController.navigate("poem/${poem.id}") },
                        modifier = Modifier.padding(top = 10.dp)
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExplanationScreen(poemId: String, navController: NavHostController, viewModel: KavyaViewModel) {
    val poem = viewModel.poemById(poemId)
    Scaffold(topBar = { DetailTopBar("Explanation", navController) }) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Cream)
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            if (poem == null) {
                EmptyState("Poem not found", "Return to the library and try again.")
            } else {
                Text(poem.poet, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = PrimaryMaroon)
                Text(poem.poetEnglish, color = Color.Gray)
                Spacer(Modifier.height(16.dp))
                ExplanationBlock(
                    title = "Simple Meaning",
                    body = "This poem invites readers to see nature, sound, and inner life as close companions rather than distant subjects. Its emotional center is reverence: the world around us teaches us how to live with attention."
                )
                ExplanationBlock(
                    title = "Themes",
                    body = poem.themeTags.joinToString(", ")
                )
                ExplanationBlock(
                    title = "Study Note",
                    body = "The AI explanation feature can later be connected to Gemini. For the MVP, this screen uses a curated explanation so the navigation and learning flow are already usable offline."
                )
            }
        }
    }
}

@Composable
fun ExplanationBlock(title: String, body: String) {
    ElevatedCard(
        colors = CardDefaults.elevatedCardColors(containerColor = Color.White),
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(title, fontWeight = FontWeight.Bold, color = PrimaryMaroon)
            Spacer(Modifier.height(6.dp))
            Text(body)
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PoemCard(
    poem: Poem,
    isFavorite: Boolean,
    onFavorite: () -> Unit,
    onOpen: () -> Unit,
    onExplain: () -> Unit
) {
    val context = LocalContext.current
    var showRomanized by remember { mutableStateOf(false) }
    var selectedWord by remember { mutableStateOf<Pair<String, String>?>(null) }

    ElevatedCard(
        colors = CardDefaults.elevatedCardColors(containerColor = Color.White),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(Modifier.padding(18.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(poem.poet, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = PrimaryMaroon)
                    Text(poem.poetEnglish, color = Color.Gray)
                    Text(poem.era, fontSize = 12.sp, color = Gold, modifier = Modifier.padding(top = 4.dp))
                }
                IconButton(onClick = onFavorite) {
                    Icon(
                        if (isFavorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                        contentDescription = "Favorite",
                        tint = PrimaryMaroon
                    )
                }
            }
            Spacer(Modifier.height(16.dp))
            Surface(
                color = LightYellow,
                border = BorderStroke(1.dp, PrimaryMaroon.copy(alpha = 0.25f)),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                FlowRow(
                    modifier = Modifier.padding(14.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    poem.verseKannada.split(Regex("\\s+")).forEach { word ->
                        val cleanWord = word.trim()
                        val meaning = poem.meanings[cleanWord]
                        Text(
                            text = cleanWord,
                            fontSize = 20.sp,
                            lineHeight = 32.sp,
                            textDecoration = if (meaning != null) TextDecoration.Underline else null,
                            color = if (meaning != null) PrimaryMaroon else Color.Black,
                            modifier = Modifier.clickable(enabled = meaning != null) {
                                selectedWord = cleanWord to meaning.orEmpty()
                            }
                        )
                    }
                }
            }
            TextButton(onClick = { showRomanized = !showRomanized }) {
                Text(if (showRomanized) "Hide Romanized" else "Show Romanized")
            }
            AnimatedVisibility(showRomanized) {
                Text(poem.verseRoman, color = Color.Gray, fontStyle = FontStyle.Italic, modifier = Modifier.padding(bottom = 8.dp))
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                Button(
                    onClick = onOpen,
                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryMaroon),
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(Icons.Filled.PlayArrow, contentDescription = null)
                    Spacer(Modifier.width(4.dp))
                    Text("Open")
                }
                OutlinedButton(onClick = onExplain, modifier = Modifier.weight(1f)) {
                    Icon(Icons.Filled.Lightbulb, contentDescription = null, tint = PrimaryMaroon)
                    Spacer(Modifier.width(4.dp))
                    Text("Explain", color = PrimaryMaroon)
                }
                IconButton(onClick = {
                    val sendIntent = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(Intent.EXTRA_TEXT, "${poem.poetEnglish}\n\n${poem.verseKannada}")
                    }
                    context.startActivity(Intent.createChooser(sendIntent, "Share poem"))
                }) {
                    Icon(Icons.Filled.Share, contentDescription = "Share", tint = PrimaryMaroon)
                }
            }
        }
    }

    selectedWord?.let { (word, meaning) ->
        AlertDialog(
            onDismissRequest = { selectedWord = null },
            title = { Text(word, color = PrimaryMaroon, fontSize = 24.sp) },
            text = { Text(meaning) },
            confirmButton = {
                TextButton(onClick = { selectedWord = null }) {
                    Text("Got it", color = PrimaryMaroon)
                }
            }
        )
    }
}

@Composable
fun CompactPoemRow(
    poem: Poem,
    isFavorite: Boolean,
    onFavorite: () -> Unit,
    onOpen: () -> Unit,
    modifier: Modifier = Modifier
) {
    ElevatedCard(
        onClick = onOpen,
        colors = CardDefaults.elevatedCardColors(containerColor = Color.White),
        modifier = modifier.fillMaxWidth()
    ) {
        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .height(86.dp)
                    .background(PrimaryMaroon, RoundedCornerShape(8.dp))
            )
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(poem.poetEnglish, fontWeight = FontWeight.Bold, color = PrimaryMaroon)
                Text(poem.verseKannada, maxLines = 2, overflow = TextOverflow.Ellipsis, fontSize = 16.sp)
                Text(poem.themeTags.joinToString(" • "), fontSize = 12.sp, color = Color.Gray, modifier = Modifier.padding(top = 6.dp))
            }
            IconButton(onClick = onFavorite) {
                Icon(
                    if (isFavorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                    contentDescription = "Favorite",
                    tint = PrimaryMaroon
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KavyaTopBar(title: String) {
    TopAppBar(
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.Book, contentDescription = null, tint = PrimaryMaroon)
                Spacer(Modifier.width(8.dp))
                Text(title, fontWeight = FontWeight.Bold)
            }
        },
        actions = {
            IconButton(onClick = {}) {
                Icon(Icons.Filled.Menu, contentDescription = "Menu")
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailTopBar(title: String, navController: NavHostController) {
    TopAppBar(
        title = { Text(title, fontWeight = FontWeight.Bold) },
        navigationIcon = {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
    )
}

@Composable
fun BottomNavigationBar(navController: NavHostController, selectedRoute: String) {
    NavigationBar(containerColor = Color.White) {
        val colors = NavigationBarItemDefaults.colors(
            selectedIconColor = PrimaryMaroon,
            selectedTextColor = PrimaryMaroon,
            indicatorColor = PrimaryMaroon.copy(alpha = 0.12f)
        )
        NavigationBarItem(
            selected = selectedRoute == "home",
            onClick = { navController.navigate("home") },
            icon = { Icon(Icons.Filled.Home, contentDescription = null) },
            label = { Text("Home") },
            colors = colors
        )
        NavigationBarItem(
            selected = selectedRoute == "library",
            onClick = { navController.navigate("library") },
            icon = { Icon(Icons.AutoMirrored.Filled.LibraryBooks, contentDescription = null) },
            label = { Text("Library") },
            colors = colors
        )
        NavigationBarItem(
            selected = selectedRoute == "poets",
            onClick = { navController.navigate("poets") },
            icon = { Icon(Icons.Filled.Person, contentDescription = null) },
            label = { Text("Poets") },
            colors = colors
        )
        NavigationBarItem(
            selected = selectedRoute == "favorites",
            onClick = { navController.navigate("favorites") },
            icon = { Icon(Icons.Filled.Favorite, contentDescription = null) },
            label = { Text("Favorites") },
            colors = colors
        )
    }
}

@Composable
fun EmptyState(title: String, subtitle: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(Icons.Filled.Book, contentDescription = null, tint = Gold, modifier = Modifier.size(64.dp))
        Spacer(Modifier.height(12.dp))
        Text(title, fontWeight = FontWeight.Bold, color = PrimaryMaroon)
        Text(subtitle, color = Color.Gray, modifier = Modifier.padding(top = 4.dp))
    }
}
