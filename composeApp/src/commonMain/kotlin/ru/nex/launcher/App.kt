package ru.nex.launcher

import ru.nex.launcher.storage.LocalProfileStorage

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private enum class LauncherSection(val label: String, val symbol: String) {
    HOME("Главная", "⌂"),
    VERSIONS("Версии", "▣"),
    MODS("Моды", "✳"),
    PROFILES("Профили", "◉"),
    SETTINGS("Настройки", "⚙")
}

@Composable
fun App() {
    var section by remember { mutableStateOf(LauncherSection.HOME) }
    var selectedProfile by remember { mutableStateOf(LocalProfileStorage.loadSelectedProfile() ?: "Выживание") }
    var notice by remember { mutableStateOf("Добро пожаловать в NexLauncher Preview") }
    var nicknameInput by remember { mutableStateOf(LocalProfileStorage.loadNickname().orEmpty()) }
    var localNickname by remember { mutableStateOf(LocalProfileStorage.loadNickname()) }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Color(0xFFB7F36B),
            secondary = Color(0xFF92D6C8),
            background = Color(0xFF090D12),
            surface = Color(0xFF151D27)
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.linearGradient(
                        listOf(Color(0xFF0A1118), Color(0xFF101D27), Color(0xFF10131D))
                    )
                )
                .padding(18.dp)
        ) {
            if (localNickname == null) {
                LocalAccountScreen(
                    nickname = nicknameInput,
                    onNicknameChange = { nicknameInput = it.filter { ch -> ch in 'a'..'z' || ch in 'A'..'Z' || ch in '0'..'9' || ch == 95.toChar() }.take(16) },
                    onContinue = {
                        LocalProfileStorage.saveNickname(nicknameInput)
                        localNickname = nicknameInput
                    }
                )
            } else Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Header(localNickname.orEmpty(), onChangeAccount = { localNickname = null })
                NavigationBar(section = section, onSelect = { section = it })
                when (section) {
                    LauncherSection.HOME -> HomeScreen(
                        selectedProfile = selectedProfile,
                        onProfileChange = {
                            selectedProfile = it
                            LocalProfileStorage.saveSelectedProfile(it)
                        },
                        onLaunch = {
                            notice = "Игровой запуск пока не подключён. Это Preview-интерфейс, а не готовый игровой клиент."
                        },
                        onOpenVersions = { section = LauncherSection.VERSIONS }
                    )
                    LauncherSection.VERSIONS -> FeatureScreen(
                        title = "Версии Minecraft",
                        subtitle = "Управление игровыми версиями",
                        detail = "Каталог версий, загрузка компонентов и проверка целостности будут подключены к игровому ядру."
                    )
                    LauncherSection.MODS -> FeatureScreen(
                        title = "Моды и дополнения",
                        subtitle = "Сборки, моды, ресурс-паки и шейдеры",
                        detail = "Здесь появится управление Fabric, Forge, NeoForge и Quilt с проверкой совместимости."
                    )
                    LauncherSection.PROFILES -> FeatureScreen(
                        title = "Игровые профили",
                        subtitle = "Отдельные настройки для разных сборок",
                        detail = "Профили будут хранить версию игры, загрузчик, параметры Java и выбранный набор модификаций."
                    )
                    LauncherSection.SETTINGS -> FeatureScreen(
                        title = "Настройки",
                        subtitle = "Персонализация и параметры запуска",
                        detail = "Настройки Java runtime, памяти, языка, темы и каталога игры появятся после подключения платформенных адаптеров."
                    )
                }
                Surface(
                    color = Color.White.copy(alpha = 0.055f),
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.08f))
                ) {
                    Text(
                        text = notice,
                        color = Color(0xFFB8C6D3),
                        fontSize = 12.sp,
                        modifier = Modifier.fillMaxWidth().padding(12.dp)
                    )
                }
                Spacer(Modifier.height(2.dp))
                Text(
                    text = "NEX • Независимый проект. Неофициальный лаунчер Minecraft.",
                    color = Color(0xFF718092),
                    fontSize = 11.sp
                )
            }
        }
    }
}

@Composable
private fun Header(nickname: String, onChangeAccount: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Surface(modifier = Modifier.size(42.dp), shape = RoundedCornerShape(14.dp), color = Color(0xFFB7F36B)) {
                Box(contentAlignment = Alignment.Center) {
                    Text("N", color = Color(0xFF101710), fontSize = 23.sp, fontWeight = FontWeight.Black)
                }
            }
            Spacer(Modifier.width(11.dp))
            Column {
                Text("NEX", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Black, letterSpacing = 2.sp)
                Text("LAUNCHER", color = Color(0xFF91A0AE), fontSize = 9.sp, letterSpacing = 2.5.sp)
                Text("Игрок: $nickname", color = Color(0xFFB7F36B), fontSize = 10.sp)
                Surface(onClick = onChangeAccount, color = Color.White.copy(alpha = 0.06f), shape = RoundedCornerShape(8.dp)) {
                    Text("СМЕНИТЬ ПРОФИЛЬ", color = Color(0xFF9EADBC), fontSize = 8.sp, modifier = Modifier.padding(horizontal = 7.dp, vertical = 4.dp))
                }
            }
        }
        Surface(
            color = Color(0xFFB7F36B).copy(alpha = 0.12f),
            shape = CircleShape,
            border = BorderStroke(1.dp, Color(0xFFB7F36B).copy(alpha = 0.3f))
        ) {
            Text("PREVIEW 0.1", color = Color(0xFFCCF69C), fontSize = 10.sp, modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp))
        }
    }
}

@Composable
private fun NavigationBar(section: LauncherSection, onSelect: (LauncherSection) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        LauncherSection.values().forEach { item ->
            val active = item == section
            Surface(
                onClick = { onSelect(item) },
                color = if (active) Color(0xFFB7F36B).copy(alpha = 0.16f) else Color.White.copy(alpha = 0.045f),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, if (active) Color(0xFFB7F36B).copy(alpha = 0.38f) else Color.White.copy(alpha = 0.07f))
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 13.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(7.dp)
                ) {
                    Text(item.symbol, color = if (active) Color(0xFFCCF69C) else Color(0xFF9BA9B7), fontSize = 14.sp)
                    Text(item.label, color = if (active) Color.White else Color(0xFF9BA9B7), fontSize = 12.sp, fontWeight = if (active) FontWeight.SemiBold else FontWeight.Normal)
                }
            }
        }
    }
}

@Composable
private fun HomeScreen(
    selectedProfile: String,
    onProfileChange: (String) -> Unit,
    onLaunch: () -> Unit,
    onOpenVersions: () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        GlassCard {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("ТВОЯ ИГРА. ТВОИ ПРАВИЛА.", color = Color(0xFFB7F36B), fontSize = 10.sp, letterSpacing = 2.sp, fontWeight = FontWeight.Bold)
                Text("Время создавать.", color = Color.White, fontSize = 30.sp, fontWeight = FontWeight.Bold)
                Text("Minecraft Launcher в экосистеме NEX", color = Color(0xFF9EADBC), fontSize = 13.sp)
                Spacer(Modifier.height(3.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Tag("JAVA EDITION")
                    Tag("ANDROID + DESKTOP")
                }
                Spacer(Modifier.height(2.dp))
                Text("Выбранный профиль", color = Color(0xFF8F9EAC), fontSize = 11.sp)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    ProfileButton("Выживание", selectedProfile == "Выживание") { onProfileChange("Выживание") }
                    ProfileButton("Творчество", selectedProfile == "Творчество") { onProfileChange("Творчество") }
                }
                Button(
                    onClick = onLaunch,
                    modifier = Modifier.fillMaxWidth().height(52.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFB7F36B), contentColor = Color(0xFF11170D)),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text("▶   ИГРОВОЙ ЗАПУСК — СКОРО", fontWeight = FontWeight.Black, letterSpacing = 0.5.sp)
                }
                Text("Кнопка пока демонстрационная: запуск игры ещё не реализован.", color = Color(0xFF82909E), fontSize = 10.sp)
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            InfoTile("СТАТУС", "Preview", Modifier.weight(1f))
            InfoTile("ПРОФИЛЬ", selectedProfile, Modifier.weight(1f))
        }
        GlassCard {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                    Text("Библиотека версий", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                    Text("Управление версиями и загрузчиками", color = Color(0xFF91A0AE), fontSize = 11.sp)
                }
                Button(
                    onClick = onOpenVersions,
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White.copy(alpha = 0.1f), contentColor = Color.White),
                    shape = RoundedCornerShape(12.dp)
                ) { Text("Открыть") }
            }
        }
    }
}

@Composable
private fun FeatureScreen(title: String, subtitle: String, detail: String) {
    GlassCard {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(title, color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Text(subtitle, color = Color(0xFFB7F36B), fontSize = 12.sp)
            Text(detail, color = Color(0xFF9EADBC), fontSize = 13.sp)
            Tag("РАЗДЕЛ В РАЗРАБОТКЕ")
        }
    }
}

@Composable
private fun GlassCard(content: @Composable () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.065f)),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.12f))
    ) {
        Box(Modifier.padding(18.dp)) { content() }
    }
}

@Composable
private fun Tag(text: String) {
    Surface(
        color = Color.White.copy(alpha = 0.07f),
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.08f))
    ) {
        Text(text, color = Color(0xFFB6C2CD), fontSize = 9.sp, letterSpacing = 0.7.sp, modifier = Modifier.padding(horizontal = 9.dp, vertical = 6.dp))
    }
}

@Composable
private fun ProfileButton(text: String, active: Boolean, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        color = if (active) Color(0xFFB7F36B).copy(alpha = 0.17f) else Color.White.copy(alpha = 0.045f),
        shape = RoundedCornerShape(10.dp),
        border = BorderStroke(1.dp, if (active) Color(0xFFB7F36B).copy(alpha = 0.35f) else Color.White.copy(alpha = 0.08f))
    ) {
        Text(text, color = if (active) Color(0xFFD8FFAD) else Color(0xFF9EADBC), fontSize = 11.sp, modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp))
    }
}

@Composable
private fun InfoTile(label: String, value: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        color = Color.White.copy(alpha = 0.05f),
        shape = RoundedCornerShape(15.dp),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.08f))
    ) {
        Column(Modifier.padding(13.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
            Text(label, color = Color(0xFF82909E), fontSize = 9.sp, letterSpacing = 1.sp)
            Text(value, color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
        }
    }
}


@Composable
private fun LocalAccountScreen(
    nickname: String,
    onNicknameChange: (String) -> Unit,
    onContinue: () -> Unit
) {
    val validNickname = nickname.length in 3..16 && nickname.all { it in 'a'..'z' || it in 'A'..'Z' || it in '0'..'9' || it == 95.toChar() }
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        GlassCard {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text("NEX ACCOUNT", color = Color(0xFFB7F36B), fontSize = 10.sp, letterSpacing = 2.sp, fontWeight = FontWeight.Bold)
                Text("Добро пожаловать!", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                Text(
                    "Выбери способ входа в NexLauncher. Сейчас доступен локальный профиль; аккаунт NEX появится после запуска нашего сайта.",
                    color = Color(0xFF9EADBC),
                    fontSize = 13.sp
                )
                Text("ЛОКАЛЬНЫЙ АККАУНТ", color = Color(0xFFB7F36B), fontSize = 11.sp, fontWeight = FontWeight.Bold)
                OutlinedTextField(
                    value = nickname,
                    onValueChange = onNicknameChange,
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    label = { Text("Игровой ник") },
                    placeholder = { Text("Например, NexPlayer") }
                )
                Text(
                    "От 3 до 16 символов: латинские буквы, цифры и _. Ник хранится как локальный профиль на этом устройстве.",
                    color = Color(0xFF82909E),
                    fontSize = 10.sp
                )
                Button(
                    onClick = onContinue,
                    enabled = validNickname,
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFB7F36B), contentColor = Color(0xFF11170D)),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text("ПРОДОЛЖИТЬ КАК $nickname", fontWeight = FontWeight.Black)
                }
                Surface(
                    color = Color.White.copy(alpha = 0.035f),
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.08f))
                ) {
                    Column(Modifier.fillMaxWidth().padding(13.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                        Text("АККАУНТ NEX", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        Text("Регистрация и вход через сайт NEX появятся позже. Microsoft-вход в NexLauncher не используется.", color = Color(0xFF91A0AE), fontSize = 11.sp)
                        Tag("СКОРО")
                    }
                }
            }
        }
        Spacer(Modifier.height(14.dp))
        Text(
            "Локальный профиль не подтверждает владение Minecraft и не обеспечивает вход на серверы с обязательной лицензионной проверкой.",
            color = Color(0xFF718092),
            fontSize = 10.sp
        )
    }
}
