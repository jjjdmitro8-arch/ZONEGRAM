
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
private val Secondary = Color(0xFF8494A4)
private val White = Color(0xFFF5F7FA)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = android.graphics.Color.rgb(23, 33, 43)
        window.navigationBarColor = android.graphics.Color.rgb(23, 33, 43)

        setContent {
            ZonegramApp()
        }
    }
}

data class Chat(
    val name: String,
    val message: String,
    val time: String,
    val unread: Int,
    val avatar: String
)

@Composable
fun ZonegramApp() {
    var selectedTab by remember { mutableIntStateOf(0) }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Blue,
            background = Bg,
            surface = Panel,
            onBackground = White,
            onSurface = White
        )
    ) {
        Scaffold(
            containerColor = Bg,
            bottomBar = {
                NavigationBar(
                    containerColor = Panel,
                    contentColor = White
                ) {
                    NavigationBarItem(
                        selected = selectedTab == 0,
                        onClick = { selectedTab = 0 },
                        icon = {
                            Icon(Icons.Default.Chat, null)
                        },
                        label = { Text("Чаты") },
                        colors = navColors()
                    )

                    NavigationBarItem(
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1 },
                        icon = {
                            Icon(Icons.Default.Contacts, null)
                        },
                        label = { Text("Контакты") },
                        colors = navColors()
                    )

                    NavigationBarItem(
                        selected = selectedTab == 2,
                        onClick = { selectedTab = 2 },
                        icon = {
                            Icon(Icons.Default.Settings, null)
                        },
                        label = { Text("Настройки") },
                        colors = navColors()
                    )

                    NavigationBarItem(
                        selected = selectedTab == 3,
                        onClick = { selectedTab = 3 },
                        icon = {
                            Icon(Icons.Default.Person, null)
                        },
                        label = { Text("Профиль") },
                        colors = navColors()
                    )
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
fun navColors() = NavigationBarItemDefaults.colors(
    selectedIconColor = Blue,
    selectedTextColor = Blue,
    indicatorColor = Color(0xFF263D52),
    unselectedIconColor = Secondary,
    unselectedTextColor = Secondary
)

@Composable
fun Header(title: String, search: Boolean = true) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 18.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            title,
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold,
            color = White,
            modifier = Modifier.weight(1f)
        )

        if (search) {
            IconButton(onClick = {}) {
                Icon(Icons.Default.Search, "Поиск", tint = White)
            }
        }

        IconButton(onClick = {}) {
            Icon(Icons.Default.MoreVert, "Меню", tint = White)
        }
    }
}

@Composable
fun ChatsScreen() {
    val chats = listOf(
        Chat("Александр", "Привет! Как дела?", "18:30", 2, "А"),
        Chat("Друзья", "Максим: Всем привет!", "18:15", 5, "Д"),
        Chat("Новости", "Последние новости", "17:42", 0, "Н"),
        Chat("Иван", "Отправил фотографию", "16:20", 1, "И"),
        Chat("ZONEGRAM", "Добро пожаловать!", "15:10", 0, "Z")
    )

    Column(modifier = Modifier.fillMaxSize()) {
        Header("ZONEGRAM")

        OutlinedTextField(
            value = "",
            onValueChange = {},
            readOnly = true,
            placeholder = {
                Text("Поиск", color = Secondary)
            },
            leadingIcon = {
                Icon(Icons.Default.Search, null, tint = Secondary)
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .height(56.dp),
            shape = RoundedCornerShape(18.dp),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = Panel,
                focusedBorderColor = Blue
            )
        )

        Text(
            "Все чаты",
            color = Blue,
            fontSize = 15.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(18.dp)
        )

        LazyColumn {
            items(chats) { chat ->
                ChatItem(chat)
            }
        }
    }
}

@Composable
fun ChatItem(chat: Chat) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { }
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(CircleShape)
                .background(
                    listOf(
                        Color(0xFF3478A8),
                        Color(0xFF5B7790),
                        Color(0xFF477B70),
                        Color(0xFF8B6A91)
                    )[chat.name.length % 4]
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                chat.avatar,
                color = White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(Modifier.width(13.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                chat.name,
                fontSize = 17.sp,
                fontWeight = FontWeight.SemiBold,
                color = White
            )

            Spacer(Modifier.height(5.dp))

            Text(
                chat.message,
                fontSize = 14.sp,
                color = Secondary,
                maxLines = 1
            )
        }

        Column(horizontalAlignment = Alignment.End) {
            Text(chat.time, fontSize = 12.sp, color = Secondary)

            if (chat.unread > 0) {
                Spacer(Modifier.height(6.dp))
                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(Blue)
                        .padding(horizontal = 7.dp, vertical = 3.dp)
                ) {
                    Text(
                        chat.unread.toString(),
                        color = White,
                        fontSize = 11.sp
                    )
                }
            }
        }
    }
}

@Composable
fun ContactsScreen() {
    Column(Modifier.fillMaxSize()) {
        Header("Контакты")

        Text(
            "Пригласить друзей",
            color = Blue,
            fontSize = 16.sp,
            modifier = Modifier
                .fillMaxWidth()
                .clickable { }
                .padding(18.dp)
        )

        val contacts = listOf(
            "Александр",
            "Максим",
            "Иван",
            "Дмитрий",
            "Андрей",
            "Екатерина"
        )

        LazyColumn {
            items(contacts) { name ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { }
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(50.dp)
                            .clip(CircleShape)
                            .background(Blue),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            name.take(1),
                            fontSize = 21.sp,
                            color = White
                        )
                    }

                    Spacer(Modifier.width(14.dp))

                    Column {
                        Text(name, color = White, fontSize = 17.sp)
                        Text("В сети", color = Blue, fontSize = 13.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun SettingsScreen() {
    val settings = listOf(
        Triple("Аккаунт", "Номер, имя пользователя, о себе", Icons.Default.Person),
        Triple("Настройки чатов", "Обои, ночной режим, анимации", Icons.Default.Chat),
        Triple("Конфиденциальность", "Время захода и настройки доступа", Icons.Default.Lock),
        Triple("Уведомления", "Звуки и уведомления", Icons.Default.Notifications),
        Triple("Данные и память", "Настройки загрузки медиафайлов", Icons.Default.Storage),
        Triple("Устройства", "Активные сеансы", Icons.Default.Devices),
        Triple("Папки с чатами", "Сортировка чатов", Icons.Default.Folder),
        Triple("О приложении", "ZONEGRAM 1.0", Icons.Default.Info)
    )

    Column(Modifier.fillMaxSize()) {
        Header("Настройки", search = false)

        LazyColumn {
            items(settings) { item ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { }
                        .padding(horizontal = 20.dp, vertical = 17.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        item.third,
                        null,
                        tint = Blue,
                        modifier = Modifier.size(28.dp)
                    )

                    Spacer(Modifier.width(20.dp))

                    Column {
                        Text(item.first, color = White, fontSize = 17.sp)
                        Spacer(Modifier.height(4.dp))
                        Text(item.second, color = Secondary, fontSize = 13.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun ProfileScreen() {
    var name by remember { mutableStateOf("ZONEGRAM User") }
    var username by remember { mutableStateOf("@zonegram_user") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Header("Профиль", search = false)

        Spacer(Modifier.height(25.dp))

        Box(
            modifier = Modifier
                .size(112.dp)
                .clip(CircleShape)
                .background(Blue),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                Icons.Default.Person,
                null,
                tint = White,
                modifier = Modifier.size(70.dp)
            )
        }

        Spacer(Modifier.height(18.dp))

        Text(
            name,
            color = White,
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold
        )

        Text(username, color = Secondary, fontSize = 16.sp)

        Spacer(Modifier.height(30.dp))

        Card(
            colors = CardDefaults.cardColors(containerColor = Panel),
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(Modifier.padding(18.dp)) {
                Text("Имя", color = Secondary, fontSize = 13.sp)
                Text(name, color = White, fontSize = 17.sp)

                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 14.dp),
                    color = Bg
                )

                Text("Имя пользователя", color = Secondary, fontSize = 13.sp)
                Text(username, color = White, fontSize = 17.sp)

                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 14.dp),
                    color = Bg
                )

                Text("О себе", color = Secondary, fontSize = 13.sp)
                Text("Пользователь ZONEGRAM", color = White, fontSize = 17.sp)
            }
        }

        Spacer(Modifier.height(20.dp))

        Button(
            onClick = {
                name = "ZONEGRAM User"
                username = "@zonegram_user"
            },
            colors = ButtonDefaults.buttonColors(containerColor = Blue)
        ) {
            Text("Редактировать профиль")
        }
    }
}
