
package com.zonegram.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Bg = Color(0xFF17212B)
private val Panel = Color(0xFF202B36)
private val Blue = Color(0xFF3390EC)
private val Muted = Color(0xFF8795A3)
private val White = Color(0xFFF5F7FA)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ZonegramApp()
        }
    }
}

@Composable
fun ZonegramApp() {
    var selectedTab by remember { mutableIntStateOf(0) }

    MaterialTheme(
        colorScheme = darkColorScheme(
            background = Bg,
            surface = Panel,
            primary = Blue,
            onBackground = White,
            onSurface = White
        )
    ) {
        Scaffold(
            containerColor = Bg,
            bottomBar = {
                NavigationBar(
                    containerColor = Color(0xFF202D3A),
                    contentColor = White
                ) {
                    val tabs = listOf(
                        "Чаты",
                        "Контакты",
                        "Настройки",
                        "Профиль"
                    )
                    val icons = listOf(
                        Icons.Default.ChatBubbleOutline,
                        Icons.Default.AccountCircle,
                        Icons.Default.Settings,
                        Icons.Default.Person
                    )

                    tabs.forEachIndexed { index, title ->
                        NavigationBarItem(
                            selected = selectedTab == index,
                            onClick = { selectedTab = index },
                            icon = {
                                Icon(
                                    icons[index],
                                    contentDescription = title
                                )
                            },
                            label = { Text(title, fontSize = 11.sp) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Blue,
                                selectedTextColor = Blue,
                                indicatorColor = Color(0xFF263B50),
                                unselectedIconColor = White,
                                unselectedTextColor = White
                            )
                        )
                    }
                }
            }
        ) { padding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
            ) {
                when (selectedTab) {
                    0 -> ChatsScreen()
                    1 -> ContactsScreen()
                    2 -> SettingsScreen()
                    3 -> ProfileScreen()
                }
            }
        }
    }
}

@Composable
fun TopTitle(title: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 18.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            title,
            color = White,
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold
        )
        Row {
            IconButton(onClick = {}) {
                Icon(Icons.Default.Search, null, tint = White)
            }
            IconButton(onClick = {}) {
                Icon(Icons.Default.MoreVert, null, tint = White)
            }
        }
    }
}

data class ChatItem(
    val name: String,
    val message: String,
    val time: String,
    val unread: String = "",
    val avatar: String
)

@Composable
fun ChatsScreen() {
    val chats = listOf(
        ChatItem("Лиза", "Видео", "18:30", avatar = "Л"),
        ChatItem("Домик Сантиаго", "🎧 Музыка", "18:20", avatar = "Д"),
        ChatItem("9-А класс", "🎁 Стикос", "18:10", "1", "9"),
        ChatItem("Украинский Джокер", "Новое сообщение", "18:05", "3", "У"),
        ChatItem("Україна 24/7 - новини", "Новости", "17:55", "5", "У"),
        ChatItem("Ответы", "Пересланное сообщение", "17:40", "1", "↩"),
        ChatItem("в IT и выйти", "Новое сообщение", "17:20", "2", "I"),
        ChatItem("Адвокат Права", "Видео", "17:00", avatar = "А"),
        ChatItem("Тризуб 🇺🇦", "Сообщение", "16:45", avatar = "Т")
    )

    Column(Modifier.fillMaxSize()) {
        TopTitle("ZONEGRAM")

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 12.dp)
        ) {
            items(chats) { chat ->
                ChatRow(chat)
            }
        }
    }
}

@Composable
fun ChatRow(chat: ChatItem) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { }
            .padding(horizontal = 14.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Avatar(chat.avatar, 58)

        Spacer(Modifier.width(14.dp))

        Column(Modifier.weight(1f)) {
            Text(
                chat.name,
                color = White,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(Modifier.height(5.dp))
            Text(
                chat.message,
                color = Muted,
                fontSize = 15.sp,
                maxLines = 1
            )
        }

        Column(horizontalAlignment = Alignment.End) {
            Text(chat.time, color = Muted, fontSize = 12.sp)
            if (chat.unread.isNotEmpty()) {
                Spacer(Modifier.height(7.dp))
                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(Blue)
                        .padding(horizontal = 8.dp, vertical = 3.dp)
                ) {
                    Text(chat.unread, color = White, fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
fun ContactsScreen() {
    val contacts = listOf(
        "aMn" to "Торчит тут",
        "Анетта" to "Торчит тут",
        "Ліза" to "была недавно",
        "Иван" to "был недавно",
        "Enigma" to "был недавно",
        "Lor17Zz" to "был недавно",
        "....ml" to "был недавно"
    )

    Column(Modifier.fillMaxSize()) {
        TopTitle("Мои абобусы")

        Column(
            modifier = Modifier
                .padding(horizontal = 14.dp)
                .clip(RoundedCornerShape(22.dp))
                .background(Panel)
                .padding(vertical = 10.dp)
        ) {
            SimpleSetting(Icons.Default.PersonAdd, "Пригласить друзей")
            SimpleSetting(Icons.Default.Call, "Недавние звонки")
        }

        Spacer(Modifier.height(18.dp))

        Column(
            modifier = Modifier
                .padding(horizontal = 14.dp)
                .fillMaxSize()
                .clip(RoundedCornerShape(22.dp))
                .background(Panel)
                .padding(16.dp)
        ) {
            Text(
                "По времени захода",
                color = Color(0xFF79BDF5),
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(12.dp))

            contacts.forEach { contact ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 9.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Avatar(contact.first.first().toString(), 50)
                    Spacer(Modifier.width(14.dp))
                    Column {
                        Text(
                            contact.first,
                            color = White,
                            fontSize = 17.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            contact.second,
                            color = Muted,
                            fontSize = 14.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SettingsScreen() {
    Column(Modifier.fillMaxSize()) {
        TopTitle("Настройки")

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 14.dp)
                .clip(RoundedCornerShape(22.dp))
                .background(Panel)
                .padding(vertical = 8.dp)
        ) {
            SimpleSetting(
                Icons.Default.AccountCircle,
                "Аккаунт",
                "Номер, имя пользователя, «О себе»",
                Color(0xFF299EDB)
            )
            SimpleSetting(
                Icons.Default.ChatBubble,
                "Настройки чатов",
                "Обои, ночной режим, анимации",
                Color(0xFFE6A126)
            )
            SimpleSetting(
                Icons.Default.VpnKey,
                "Конфиденциальность",
                "Время захода, устройства, ключи доступа",
                Color(0xFF43BB65)
            )
            SimpleSetting(
                Icons.Default.Notifications,
                "Уведомления",
                "Звуки, звонки, счётчик сообщений",
                Color(0xFFE65367)
            )
            SimpleSetting(
                Icons.Default.PieChart,
                "Данные и память",
                "Настройки загрузки медиафайлов",
                Color(0xFF477FE5)
            )
            SimpleSetting(
                Icons.Default.Folder,
                "Папки с чатами",
                "Сортировка чатов по папкам",
                Color(0xFF269EDB)
            )
            SimpleSetting(
                Icons.Default.Devices,
                "Устройства",
                "Управление активными сеансами",
                Color(0xFF25B6BD)
            )
            SimpleSetting(
                Icons.Default.BatteryChargingFull,
                "Энергосбережение",
                "Настройки энергопотребления",
                Color(0xFFE98A32)
            )
            SimpleSetting(
                Icons.Default.Info,
                "О приложении",
                "Версия ZONEGRAM",
                Color(0xFF8C6DDB)
            )
        }
    }
}

@Composable
fun ProfileScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 14.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(onClick = {}) {
                Icon(Icons.Default.QrCode, null, tint = White)
            }
            IconButton(onClick = {}) {
                Icon(Icons.Default.MoreVert, null, tint = White)
            }
        }

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Avatar("Z", 116)
            Spacer(Modifier.height(15.dp))
            Text(
                "ZONEGRAM USER",
                color = White,
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold
            )
            Text("В сети", color = Muted, fontSize = 16.sp)
        }

        Spacer(Modifier.height(30.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            ProfileButton(Icons.Default.CameraAlt, "Выбрать фото")
            ProfileButton(Icons.Default.Edit, "Изменить")
            ProfileButton(Icons.Default.Settings, "Настройки")
        }

        Spacer(Modifier.height(18.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(22.dp))
                .background(Panel)
                .padding(18.dp)
        ) {
            ProfileInfo("@zonegram_user", "Имя пользователя")
            ProfileInfo("Привет! Я использую ZONEGRAM.", "О себе")
            ProfileInfo("Не указан", "День рождения")
        }

        Spacer(Modifier.height(18.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(22.dp))
                .background(Panel)
                .padding(18.dp)
        ) {
            Text(
                "Публикации",
                color = Blue,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(10.dp))
            Text(
                "Здесь будут публикации профиля",
                color = Muted,
                fontSize = 14.sp
            )
        }
    }
}

@Composable
fun Avatar(letter: String, size: Int) {
    Box(
        modifier = Modifier
            .size(size.dp)
            .clip(CircleShape)
            .background(
                BrushColor
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            letter.take(1).uppercase(),
            color = White,
            fontSize = (size / 2).sp,
            fontWeight = FontWeight.Bold
        )
    }
}

private val BrushColor = Color(0xFF315D83)

@Composable
fun SimpleSetting(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String = "",
    color: Color = Blue
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { }
            .padding(horizontal = 18.dp, vertical = 13.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(46.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(color),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, null, tint = White)
        }

        Spacer(Modifier.width(16.dp))

        Column {
            Text(title, color = White, fontSize = 18.sp)
            if (subtitle.isNotEmpty()) {
                Spacer(Modifier.height(4.dp))
                Text(subtitle, color = Muted, fontSize = 13.sp)
            }
        }
    }
}

@Composable
fun ProfileButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String
) {
    Column(
        modifier = Modifier
            .weight(1f)
            .clip(RoundedCornerShape(20.dp))
            .background(Color(0xFF263746))
            .clickable { }
            .padding(vertical = 15.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(icon, null, tint = White, modifier = Modifier.size(27.dp))
        Spacer(Modifier.height(8.dp))
        Text(
            title,
            color = White,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
fun ProfileInfo(value: String, label: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 9.dp)
    ) {
        Text(value, color = White, fontSize = 18.sp)
        Spacer(Modifier.height(4.dp))
        Text(label, color = Muted, fontSize = 14.sp)
    }
}
