@file:OptIn(ExperimentalMaterial3Api::class)

package com.kuwwat.yazmuhammedow

import android.Manifest
import android.content.ActivityNotFoundException
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FormatSize
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.NorthWest
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.outlined.BugReport
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.PrivacyTip
import androidx.compose.material.icons.outlined.Psychology
import androidx.compose.material.icons.outlined.StarOutline
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableIntState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import kotlin.math.roundToInt

const val EXTRA_POEM = "poem"

private val Serif = FontFamily.Serif
private val Tan = Color(0xFFB5924F)

private val LightColors = lightColorScheme(
    primary = Color(0xFF5B2C12), onPrimary = Color.White,
    secondary = Color(0xFFC9A227), onSecondary = Color.White,
    secondaryContainer = Color(0xFFEFE3C0), onSecondaryContainer = Color(0xFF5B2C12),
    background = Color(0xFFF4F1E7), onBackground = Color(0xFF2B2B2B),
    surface = Color(0xFFF4F1E7), onSurface = Color(0xFF2B2B2B),
    surfaceVariant = Color(0xFFFAF8F3), onSurfaceVariant = Color(0xFF857B70),
    surfaceContainer = Color(0xFFF4F1E7), surfaceContainerLow = Color(0xFFFAF8F3), surfaceContainerHigh = Color(0xFFFAF8F3),
    outlineVariant = Color(0xFFE5DFD3),
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFFE8C9A0), onPrimary = Color(0xFF2B1A0E),
    secondary = Color(0xFFD4B24C), onSecondary = Color(0xFF2B1A0E),
    secondaryContainer = Color(0xFF4A3B1A), onSecondaryContainer = Color(0xFFF1E2B8),
    background = Color(0xFF17130F), onBackground = Color(0xFFEDE6DA),
    surface = Color(0xFF17130F), onSurface = Color(0xFFEDE6DA),
    surfaceVariant = Color(0xFF241F19), onSurfaceVariant = Color(0xFFA89F92),
    surfaceContainer = Color(0xFF17130F), surfaceContainerLow = Color(0xFF241F19), surfaceContainerHigh = Color(0xFF2A241D),
    outlineVariant = Color(0xFF3A332A),
)

class MainActivity : ComponentActivity() {
    /** Poem to open, set by the daily notification. */
    private val openPoem = mutableIntStateOf(-1)

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        if (savedInstanceState == null) openPoem.intValue = intent.getIntExtra(EXTRA_POEM, -1)
        val store = Store(this)
        val poems = Book.poems(this)
        setContent {
            val dark = when (store.theme) { 0 -> false; 1 -> true; else -> isSystemInDarkTheme() }
            LaunchedEffect(dark) {
                val t = android.graphics.Color.TRANSPARENT
                val bars = if (dark) SystemBarStyle.dark(t) else SystemBarStyle.light(t, t)
                enableEdgeToEdge(bars, bars)
            }
            MaterialTheme(colorScheme = if (dark) DarkColors else LightColors) {
                Surface(color = MaterialTheme.colorScheme.background) { App(store, poems, openPoem) }
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        openPoem.intValue = intent.getIntExtra(EXTRA_POEM, -1)
    }
}

@Composable
fun App(store: Store, poems: List<Poem>, openPoem: MutableIntState) {
    val s = strings(store.lang)
    val all = remember(poems) { poems.map { it.id } }
    var tab by rememberSaveable { mutableIntStateOf(0) }
    var searching by rememberSaveable { mutableStateOf(false) }
    var reader by rememberSaveable { mutableStateOf<List<Int>?>(null) } // poem ids the reader pages through
    var start by rememberSaveable { mutableIntStateOf(0) }
    // Hoisted so the lists keep their scroll position while a poem is open.
    val homeList = rememberLazyListState()
    val favList = rememberLazyListState()
    val read = { ids: List<Int>, id: Int -> reader = ArrayList(ids); start = ids.indexOf(id) }

    LaunchedEffect(openPoem.intValue) {
        if (openPoem.intValue in poems.indices) {
            searching = false
            read(all, openPoem.intValue)
            openPoem.intValue = -1
        }
    }

    val ids = reader
    when {
        ids != null -> {
            BackHandler { reader = null }
            Reader(store, s, poems, ids, start) { reader = null }
        }
        searching -> {
            BackHandler { searching = false }
            Search(store, s, poems, onBack = { searching = false }) { store.addHistory(it); read(all, it) }
        }
        else -> Tabs(store, s, poems, tab, { tab = it }, homeList, favList, { searching = true }, read)
    }
}

@Composable
fun Tabs(
    store: Store, s: S, poems: List<Poem>, tab: Int, onTab: (Int) -> Unit,
    homeList: LazyListState, favList: LazyListState, onSearch: () -> Unit, onRead: (List<Int>, Int) -> Unit,
) {
    var about by remember { mutableStateOf(false) }
    val c = MaterialTheme.colorScheme
    BackHandler(tab != 0) { onTab(0) }
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(BOOK_TITLE, fontFamily = Serif, fontWeight = FontWeight.Bold, fontSize = 20.sp, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                navigationIcon = { IconButton({ about = true }) { Icon(Icons.Outlined.Info, s.about) } },
                actions = { IconButton(onSearch) { Icon(Icons.Filled.Search, s.searchHint) } },
                colors = barColors(),
            )
        },
        bottomBar = {
            NavigationBar(containerColor = c.background) {
                listOf(
                    s.home to Icons.Filled.Home, s.book to Icons.AutoMirrored.Filled.MenuBook,
                    s.favorites to Icons.Filled.Favorite, s.profile to Icons.Filled.Person,
                ).forEachIndexed { i, (label, icon) ->
                    NavigationBarItem(tab == i, { onTab(i) }, { Icon(icon, null) }, label = { Text(label, maxLines = 1) })
                }
            }
        },
        containerColor = c.background,
    ) { pad ->
        Box(Modifier.padding(pad)) {
            when (tab) {
                0 -> PoemList(store, s, poems, homeList) { onRead(poems.map { it.id }, it) }
                1 -> BookTab(s, poems.size) { onRead(poems.map { it.id }, 0) }
                2 -> {
                    val f = store.favorites
                    val favs = poems.filter { it.id in f }
                    if (favs.isEmpty()) Empty(s.favoritesEmpty)
                    else PoemList(store, s, favs, favList) { id -> onRead(favs.map { it.id }, id) }
                }
                else -> SettingsTab(store, s)
            }
        }
    }
    if (about) AlertDialog(
        onDismissRequest = { about = false },
        confirmButton = { TextButton({ about = false }) { Text(s.close) } },
        title = { Text(BOOK_TITLE, fontFamily = Serif) },
        text = { Text("$AUTHOR\n$BOOK_INFO\n${s.poems.format(poems.size)}\n\n$BOOK_DESC") },
    )
}

@Composable
private fun barColors() = MaterialTheme.colorScheme.let {
    TopAppBarDefaults.topAppBarColors(
        containerColor = it.background, scrolledContainerColor = it.background, titleContentColor = it.primary,
        navigationIconContentColor = it.primary, actionIconContentColor = it.primary,
    )
}

@Composable
private fun cardColors() = CardDefaults.cardColors(MaterialTheme.colorScheme.surfaceVariant, MaterialTheme.colorScheme.onSurface)

@Composable
fun PoemList(store: Store, s: S, items: List<Poem>, state: LazyListState, onOpen: (Int) -> Unit) {
    val favs = store.favorites
    val gold = MaterialTheme.colorScheme.secondary
    LazyColumn(state = state, contentPadding = PaddingValues(16.dp, 8.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        items(items, key = { it.id }) { p ->
            Card({ onOpen(p.id) }, shape = RoundedCornerShape(16.dp), colors = cardColors(), elevation = CardDefaults.cardElevation(1.dp)) {
                Row(Modifier.padding(8.dp, 10.dp), verticalAlignment = Alignment.CenterVertically) {
                    IconButton({ store.toggleFavorite(p.id) }) {
                        Icon(if (p.id in favs) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder, s.favorites, tint = gold)
                    }
                    Text(p.title, Modifier.weight(1f).padding(horizontal = 8.dp), fontFamily = Serif, fontSize = 20.sp)
                    Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}

@Composable
fun Empty(text: String) = Box(Modifier.fillMaxSize().padding(32.dp), contentAlignment = Alignment.Center) {
    Text(text, fontFamily = Serif, fontSize = 28.sp, color = MaterialTheme.colorScheme.secondary)
}

@Composable
fun Header(text: String) =
    Text(text, Modifier.padding(top = 24.dp, bottom = 16.dp), fontFamily = Serif, fontWeight = FontWeight.Bold, fontSize = 34.sp)

@Composable
private fun tanButton() = ButtonDefaults.buttonColors(containerColor = Tan, contentColor = Color.White)

@Composable
fun BookTab(s: S, count: Int, onStart: () -> Unit) {
    val c = MaterialTheme.colorScheme
    Column(Modifier.verticalScroll(rememberScrollState()).padding(horizontal = 16.dp)) {
        Header(s.book)
        Card(shape = RoundedCornerShape(20.dp), colors = cardColors(), elevation = CardDefaults.cardElevation(1.dp)) {
            Image(
                painterResource(R.drawable.author), AUTHOR, Modifier.fillMaxWidth().height(380.dp),
                alignment = Alignment.TopCenter, contentScale = ContentScale.Crop,
            )
            Column(Modifier.padding(20.dp)) {
                Text(BOOK_TITLE, fontFamily = Serif, fontWeight = FontWeight.Bold, fontSize = 26.sp, lineHeight = 34.sp)
                Text(AUTHOR, Modifier.padding(top = 4.dp), color = c.secondary, fontSize = 18.sp)
                Text(BOOK_DESC, Modifier.padding(top = 8.dp), fontFamily = Serif, color = c.onSurfaceVariant)
                Text("$BOOK_INFO · ${s.poems.format(count)}", Modifier.padding(top = 8.dp), color = c.onSurfaceVariant, fontSize = 14.sp)
                Button(onStart, Modifier.fillMaxWidth().padding(top = 16.dp).height(52.dp), colors = tanButton()) {
                    Text(s.startReading, fontSize = 17.sp)
                }
            }
        }
        SectionTitle(s.aboutAuthor)
        Text(AUTHOR_BIO, Modifier.padding(bottom = 24.dp), fontFamily = Serif, fontSize = 17.sp, lineHeight = 26.sp)
    }
}

@Composable
fun SectionTitle(text: String) = Text(
    text, Modifier.padding(start = 8.dp, top = 20.dp, bottom = 8.dp),
    color = MaterialTheme.colorScheme.secondary, fontWeight = FontWeight.Bold, fontSize = 18.sp,
)

@Composable
fun Section(title: String, content: @Composable ColumnScope.() -> Unit) {
    SectionTitle(title)
    Card(shape = RoundedCornerShape(24.dp), colors = cardColors(), elevation = CardDefaults.cardElevation(1.dp), content = content)
}

@Composable
fun SettingRow(
    icon: ImageVector,
    text: String,
    trailing: @Composable () -> Unit = {
        Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
    },
    onClick: () -> Unit,
) = Row(Modifier.fillMaxWidth().clickable(onClick = onClick).padding(20.dp, 18.dp), verticalAlignment = Alignment.CenterVertically) {
    Icon(icon, null, tint = MaterialTheme.colorScheme.secondary)
    Text(text, Modifier.weight(1f).padding(horizontal = 16.dp), fontFamily = Serif, fontSize = 19.sp)
    trailing()
}

@Composable
fun SettingsTab(store: Store, s: S) {
    val ctx = LocalContext.current
    var dialog by remember { mutableStateOf("") }
    val askNotifications = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        DailyPoemWorker.set(ctx, store, granted)
    }
    Column(Modifier.verticalScroll(rememberScrollState()).padding(horizontal = 16.dp)) {
        Header(s.settings)
        Section(s.appearance) {
            SettingRow(Icons.Filled.Language, s.language) { dialog = "lang" }
            SettingRow(Icons.Outlined.DarkMode, s.theme) { dialog = "theme" }
            SettingRow(Icons.Filled.FormatSize, s.textSize) { dialog = "size" }
            SettingRow(Icons.Outlined.Notifications, s.dailyPoem, trailing = { Switch(store.daily, null) }) {
                val on = !store.daily
                if (on && Build.VERSION.SDK_INT >= 33 &&
                    ContextCompat.checkSelfPermission(ctx, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
                ) askNotifications.launch(Manifest.permission.POST_NOTIFICATIONS)
                else DailyPoemWorker.set(ctx, store, on)
            }
        }
        Section(s.support) {
            SettingRow(Icons.Outlined.BugReport, s.reportBug) {
                ctx.open(Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:$CONTACT_EMAIL")).putExtra(Intent.EXTRA_SUBJECT, "$BOOK_TITLE — ${s.reportBug}"), s)
            }
            SettingRow(Icons.Filled.Share, s.shareApp) {
                ctx.shareText("$BOOK_TITLE — $AUTHOR\nhttps://play.google.com/store/apps/details?id=${ctx.packageName}")
            }
            SettingRow(Icons.Outlined.StarOutline, s.rateApp) {
                ctx.open(Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=${ctx.packageName}")), s)
            }
            SettingRow(Icons.Outlined.PrivacyTip, s.privacy) { ctx.open(Intent(Intent.ACTION_VIEW, Uri.parse(PRIVACY_URL)), s) }
        }
        Spacer(Modifier.height(24.dp))
    }
    val close = { dialog = "" }
    when (dialog) {
        "lang" -> ChoiceDialog(s.chooseLanguage, LANGS.values.toList(), LANGS.keys.indexOf(store.lang), s.cancel, close) {
            store.lang = LANGS.keys.elementAt(it)
        }
        "theme" -> ChoiceDialog(s.chooseTheme, listOf(s.light, s.dark, s.system), store.theme, s.cancel, close) { store.theme = it }
        "size" -> FontSizeSheet(store, s, close)
    }
}

@Composable
fun ChoiceDialog(title: String, options: List<String>, selected: Int, cancel: String, onDismiss: () -> Unit, onPick: (Int) -> Unit) =
    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = { TextButton(onDismiss) { Text(cancel) } },
        title = { Text(title) },
        text = {
            Column(Modifier.selectableGroup()) {
                options.forEachIndexed { i, option ->
                    Row(
                        Modifier.fillMaxWidth().selectable(i == selected, role = Role.RadioButton) { onPick(i); onDismiss() }.padding(vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        RadioButton(i == selected, null)
                        Text(option, Modifier.padding(start = 16.dp), fontSize = 18.sp)
                    }
                }
            }
        },
    )

@Composable
fun FontSizeSheet(store: Store, s: S, onDismiss: () -> Unit) {
    var size by remember { mutableFloatStateOf(store.fontSize.toFloat()) }
    val c = MaterialTheme.colorScheme
    ModalBottomSheet(onDismiss) {
        Column(Modifier.padding(start = 24.dp, end = 24.dp, bottom = 32.dp)) {
            Text(s.fontSize, fontFamily = Serif, fontWeight = FontWeight.Bold, fontSize = 26.sp)
            Box(
                Modifier.fillMaxWidth().padding(vertical = 16.dp).heightIn(min = 140.dp).background(c.surfaceVariant).padding(16.dp),
                contentAlignment = Alignment.Center,
            ) {
                Text(s.fontSample, fontFamily = Serif, fontSize = size.sp, lineHeight = (size * 1.4f).sp, textAlign = TextAlign.Center)
            }
            Slider(
                size, { size = it }, valueRange = 14f..32f, steps = 8,
                colors = SliderDefaults.colors(thumbColor = c.secondary, activeTrackColor = c.secondary),
            )
            Button({ store.fontSize = size.roundToInt(); onDismiss() }, Modifier.fillMaxWidth().padding(top = 16.dp).height(56.dp), colors = tanButton()) {
                Text(s.apply, fontSize = 18.sp)
            }
        }
    }
}

@Composable
fun Reader(store: Store, s: S, poems: List<Poem>, ids: List<Int>, start: Int, onBack: () -> Unit) {
    val pager = rememberPagerState(initialPage = start) { ids.size }
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(BOOK_TITLE, fontFamily = Serif, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                navigationIcon = { IconButton(onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) } },
                colors = barColors(),
            )
        },
        containerColor = MaterialTheme.colorScheme.background,
    ) { pad ->
        HorizontalPager(pager, Modifier.padding(pad).fillMaxSize(), key = { ids[it] }) { PoemPage(store, s, poems[ids[it]]) }
    }
}

private fun shareBody(p: Poem) = "${p.title}\n\n${p.text}\n\n— $AUTHOR, «$BOOK_TITLE»"

@Composable
fun PoemPage(store: Store, s: S, p: Poem) {
    val ctx = LocalContext.current
    val c = MaterialTheme.colorScheme
    val size = store.fontSize
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Text(p.title, Modifier.padding(vertical = 20.dp), fontFamily = Serif, fontWeight = FontWeight.Bold, fontSize = (size + 4).sp, textAlign = TextAlign.Center)
        Text(
            p.text,
            Modifier.fillMaxWidth().border(1.dp, c.secondary, RoundedCornerShape(32.dp))
                .background(c.surfaceVariant, RoundedCornerShape(32.dp)).padding(20.dp, 24.dp),
            fontFamily = Serif, fontSize = size.sp, lineHeight = (size * 1.5f).sp, textAlign = TextAlign.Center,
        )
        Row(Modifier.fillMaxWidth().padding(top = 8.dp), horizontalArrangement = Arrangement.End) {
            IconButton({ store.toggleFavorite(p.id) }) {
                Icon(if (p.id in store.favorites) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder, s.favorites, tint = c.secondary)
            }
            IconButton({
                ctx.getSystemService(ClipboardManager::class.java).setPrimaryClip(ClipData.newPlainText(p.title, shareBody(p)))
                if (Build.VERSION.SDK_INT < 33) Toast.makeText(ctx, s.copied, Toast.LENGTH_SHORT).show() // 13+ shows its own
            }) { Icon(Icons.Outlined.ContentCopy, s.copy, tint = c.secondary) }
            IconButton({ ctx.shareText(shareBody(p)) }) { Icon(Icons.Filled.Share, s.share, tint = c.secondary) }
        }
        HorizontalDivider(Modifier.padding(vertical = 12.dp), color = c.outlineVariant)
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            FilledTonalButton({ ctx.open(web("https://www.google.com/search?q=", "${p.title}\n${p.text}"), s) }, Modifier.weight(1f).height(52.dp)) {
                Icon(Icons.Filled.Search, null, tint = c.secondary)
                Spacer(Modifier.width(8.dp))
                Text(s.review, fontSize = 17.sp)
            }
            FilledTonalButton(
                { ctx.open(web("https://gemini.google.com/app?q=", "${s.meaningPrompt}\n\n${p.title} ($AUTHOR)\n${p.text}"), s) },
                Modifier.weight(1f).height(52.dp),
            ) {
                Icon(Icons.Outlined.Psychology, null, tint = c.secondary)
                Spacer(Modifier.width(8.dp))
                Text(s.meaning, fontSize = 17.sp)
            }
        }
        Text("❖", Modifier.padding(vertical = 24.dp), color = c.secondary.copy(alpha = 0.6f), fontSize = 28.sp)
    }
}

// shortcut: query cut to 1800 chars so very long poems stay under URL limits.
private fun web(base: String, query: String) = Intent(Intent.ACTION_VIEW, Uri.parse(base + Uri.encode(query.take(1800))))

private fun Context.open(intent: Intent, s: S) = try {
    startActivity(intent)
} catch (_: ActivityNotFoundException) {
    Toast.makeText(this, s.noApp, Toast.LENGTH_SHORT).show()
}

private fun Context.shareText(text: String) =
    startActivity(Intent.createChooser(Intent(Intent.ACTION_SEND).setType("text/plain").putExtra(Intent.EXTRA_TEXT, text), null))

@Composable
fun Search(store: Store, s: S, poems: List<Poem>, onBack: () -> Unit, onOpen: (Int) -> Unit) {
    var query by rememberSaveable { mutableStateOf("") }
    val focus = remember { FocusRequester() }
    LaunchedEffect(Unit) { focus.requestFocus() }
    val key = fold(query.trim())
    val history = store.history
    val results = remember(key, history) {
        if (key.isEmpty()) history.mapNotNull { poems.getOrNull(it) } else poems.filter { key in it.key }
    }
    Scaffold(
        topBar = {
            TopAppBar(
                navigationIcon = { IconButton(onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) } },
                title = {
                    TextField(
                        query, { query = it }, Modifier.fillMaxWidth().focusRequester(focus),
                        placeholder = { Text(s.searchHint) }, singleLine = true,
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.Transparent, unfocusedContainerColor = Color.Transparent,
                            focusedIndicatorColor = Color.Transparent, unfocusedIndicatorColor = Color.Transparent,
                        ),
                    )
                },
                actions = { if (query.isNotEmpty()) IconButton({ query = "" }) { Icon(Icons.Filled.Close, s.cancel) } },
                colors = barColors(),
            )
        },
        containerColor = MaterialTheme.colorScheme.background,
    ) { pad ->
        LazyColumn(Modifier.padding(pad).consumeWindowInsets(pad).imePadding().fillMaxSize()) {
            if (key.isNotEmpty() && results.isEmpty()) item { Empty(s.noResults) }
            items(results, key = { it.id }) { p ->
                // Show the line that matched, not always the first one.
                val line = if (key.isEmpty()) p.firstLine else p.text.lineSequence().firstOrNull { key in fold(it) } ?: p.firstLine
                ListItem(
                    headlineContent = { Text(p.title, fontFamily = Serif, fontWeight = FontWeight.Bold, fontSize = 18.sp) },
                    supportingContent = { Text(line, fontFamily = Serif, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                    leadingContent = { Icon(if (key.isEmpty()) Icons.Filled.History else Icons.Outlined.Description, null) },
                    trailingContent = { IconButton({ query = p.title }) { Icon(Icons.Filled.NorthWest, null) } },
                    colors = ListItemDefaults.colors(containerColor = Color.Transparent),
                    modifier = Modifier.clickable { onOpen(p.id) },
                )
            }
        }
    }
}
