package com.kuwwat.yazmuhammedow

/** Interface languages, in the order the language dialog lists them. */
val LANGS = linkedMapOf(
    "en" to "English",
    "ru" to "Русский",
    "tr" to "Türkçe",
    "tk" to "Türkmençe",
    "uz" to "O'zbekcha",
)

fun strings(lang: String) = when (lang) {
    "en" -> EN
    "ru" -> RU
    "tr" -> TR
    "uz" -> UZ
    else -> TK
}

class S(
    val home: String, val book: String, val favorites: String, val profile: String,
    val settings: String, val appearance: String, val language: String, val theme: String,
    val textSize: String, val dailyPoem: String, val support: String, val reportBug: String,
    val shareApp: String, val rateApp: String, val chooseLanguage: String, val chooseTheme: String,
    val light: String, val dark: String, val system: String, val cancel: String,
    val fontSize: String, val fontSample: String, val apply: String, val favoritesEmpty: String,
    val searchHint: String, val noResults: String, val review: String, val meaning: String,
    val copy: String, val share: String, val copied: String, val meaningPrompt: String,
    val poems: String, val startReading: String, val aboutAuthor: String, val about: String,
    val close: String, val noApp: String, val privacy: String,
)

private val TK = S(
    home = "Baş sahypa", book = "Kitap", favorites = "Saýlananlar", profile = "Profil",
    settings = "Sazlamalar", appearance = "Daşky görnüş we dil", language = "Dili üýtget", theme = "Temany üýtget",
    textSize = "Ýazgynyň ölçegi", dailyPoem = "Günüň goşgusy", support = "Goldaw we habarlaşmak", reportBug = "Ýalňyşlyk barada habar ber",
    shareApp = "Programmany paýlaş", rateApp = "Programma baha ber", chooseLanguage = "Dili saýlaň", chooseTheme = "Temany saýlaň",
    light = "Ýagty tema", dark = "Garaňky tema", system = "Ulgamyň temasy", cancel = "Ýatyr",
    fontSize = "Şriftiň ölçegi", fontSample = "Okamak üçin ýazgynyň ölçeginiň mysaly", apply = "Ulan", favoritesEmpty = "Saýlananlarda entek hiç zat ýok.",
    searchHint = "Goşgy gözle...", noResults = "Hiç zat tapylmady", review = "Syn", meaning = "Manysy",
    copy = "Göçür", share = "Paýlaş", copied = "Göçürildi", meaningPrompt = "Şu goşgynyň manysyny düşündir:",
    poems = "%d goşgy", startReading = "Okap başla", aboutAuthor = "Awtor barada", about = "Kitap hakynda",
    close = "Ýap", noApp = "Laýyk programma tapylmady",
    privacy = "Gizlinlik syýasaty",
)

private val RU = S(
    home = "Главная", book = "Книга", favorites = "Избранное", profile = "Профиль",
    settings = "Настройки", appearance = "Внешний вид и язык", language = "Сменить язык", theme = "Сменить тему",
    textSize = "Размер текста", dailyPoem = "Стихотворение дня", support = "Поддержка и контакты", reportBug = "Сообщить об ошибке",
    shareApp = "Поделиться приложением", rateApp = "Оценить приложение", chooseLanguage = "Выберите язык", chooseTheme = "Выберите тему",
    light = "Светлая тема", dark = "Тёмная тема", system = "Системная тема", cancel = "Отмена",
    fontSize = "Размер шрифта", fontSample = "Пример размера текста для чтения", apply = "Применить", favoritesEmpty = "В избранном пока ничего нет.",
    searchHint = "Поиск стихов...", noResults = "Ничего не найдено", review = "Обзор", meaning = "Значение",
    copy = "Копировать", share = "Поделиться", copied = "Скопировано", meaningPrompt = "Объясни смысл этого стихотворения:",
    poems = "Стихотворений: %d", startReading = "Начать чтение", aboutAuthor = "Об авторе", about = "О книге",
    close = "Закрыть", noApp = "Нет подходящего приложения",
    privacy = "Политика конфиденциальности",
)

private val EN = S(
    home = "Home", book = "Book", favorites = "Favorites", profile = "Profile",
    settings = "Settings", appearance = "Appearance & language", language = "Change language", theme = "Change theme",
    textSize = "Text size", dailyPoem = "Poem of the day", support = "Support & contact", reportBug = "Report a bug",
    shareApp = "Share the app", rateApp = "Rate the app", chooseLanguage = "Choose language", chooseTheme = "Choose theme",
    light = "Light theme", dark = "Dark theme", system = "System theme", cancel = "Cancel",
    fontSize = "Font size", fontSample = "Sample of the reading text size", apply = "Apply", favoritesEmpty = "Nothing in favorites yet.",
    searchHint = "Search poems...", noResults = "Nothing found", review = "Overview", meaning = "Meaning",
    copy = "Copy", share = "Share", copied = "Copied", meaningPrompt = "Explain the meaning of this poem:",
    poems = "%d poems", startReading = "Start reading", aboutAuthor = "About the author", about = "About the book",
    close = "Close", noApp = "No app can open this",
    privacy = "Privacy policy",
)

private val TR = S(
    home = "Ana sayfa", book = "Kitap", favorites = "Favoriler", profile = "Profil",
    settings = "Ayarlar", appearance = "Görünüm ve dil", language = "Dili değiştir", theme = "Temayı değiştir",
    textSize = "Yazı boyutu", dailyPoem = "Günün şiiri", support = "Destek ve iletişim", reportBug = "Hata bildir",
    shareApp = "Uygulamayı paylaş", rateApp = "Uygulamayı değerlendir", chooseLanguage = "Dil seçin", chooseTheme = "Tema seçin",
    light = "Açık tema", dark = "Koyu tema", system = "Sistem teması", cancel = "İptal",
    fontSize = "Yazı tipi boyutu", fontSample = "Okuma metni boyutu örneği", apply = "Uygula", favoritesEmpty = "Favorilerde henüz bir şey yok.",
    searchHint = "Şiir ara...", noResults = "Hiçbir şey bulunamadı", review = "İnceleme", meaning = "Anlamı",
    copy = "Kopyala", share = "Paylaş", copied = "Kopyalandı", meaningPrompt = "Bu şiirin anlamını açıkla:",
    poems = "%d şiir", startReading = "Okumaya başla", aboutAuthor = "Yazar hakkında", about = "Kitap hakkında",
    close = "Kapat", noApp = "Bunu açacak uygulama yok",
    privacy = "Gizlilik politikası",
)

private val UZ = S(
    home = "Bosh sahifa", book = "Kitob", favorites = "Saralanganlar", profile = "Profil",
    settings = "Sozlamalar", appearance = "Ko'rinish va til", language = "Tilni o'zgartirish", theme = "Mavzuni o'zgartirish",
    textSize = "Matn o'lchami", dailyPoem = "Kun she'ri", support = "Yordam va aloqa", reportBug = "Xato haqida xabar berish",
    shareApp = "Ilovani ulashish", rateApp = "Ilovani baholash", chooseLanguage = "Tilni tanlang", chooseTheme = "Mavzuni tanlang",
    light = "Yorug' mavzu", dark = "Qorong'i mavzu", system = "Tizim mavzusi", cancel = "Bekor qilish",
    fontSize = "Shrift o'lchami", fontSample = "O'qish matni o'lchami namunasi", apply = "Qo'llash", favoritesEmpty = "Saralanganlarda hozircha hech narsa yo'q.",
    searchHint = "She'rlarni qidirish...", noResults = "Hech narsa topilmadi", review = "Sharh", meaning = "Ma'nosi",
    copy = "Nusxa olish", share = "Ulashish", copied = "Nusxa olindi", meaningPrompt = "Ushbu she'rning ma'nosini tushuntirib ber:",
    poems = "%d ta she'r", startReading = "O'qishni boshlash", aboutAuthor = "Muallif haqida", about = "Kitob haqida",
    close = "Yopish", noApp = "Buni ochadigan ilova yo'q",
    privacy = "Maxfiylik siyosati",
)
