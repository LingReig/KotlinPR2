package com.example.module2tasks

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var selectedTask by rememberSaveable { mutableIntStateOf(intent.getIntExtra("task", 0)) }
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = Color.White) {
                    Box(Modifier.fillMaxSize().safeDrawingPadding()) {
                        when (selectedTask) {
                            0 -> TaskMenu(onSelect = { selectedTask = it })
                            1 -> Hello("Илья")
                            11 -> Hello(null)
                            2 -> Box(Modifier.fillMaxSize().background(Color.Yellow)) { Hello("Илья") }
                            3 -> TextVariants()
                            4 -> Task4Button()
                            5 -> Task5Initials()
                            6 -> Task6Images()
                            7 -> Task7Contacts()
                            71 -> Task7ContactColumn()
                            72 -> Task7ContactList()
                            73 -> Task7ContactRow()
                            8 -> WaterTracker()
                            9 -> WaterTracker()
                            10 -> ShoppingCartScreen()
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun TaskMenu(onSelect: (Int) -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("Практические задания модуля 2", style = MaterialTheme.typography.headlineSmall)
        listOf(
            1 to "Задание 1 — имя",
            11 to "Задание 1 — null",
            2 to "Задание 2 — Preview",
            3 to "Задание 3 — текст",
            4 to "Задание 4 — кнопка",
            5 to "Задание 5 — инициалы",
            6 to "Задание 6 — изображение",
            7 to "Задание 7 — контакты",
            8 to "Задание 8 — трекер воды",
            9 to "Задание 9 — UI тесты трекера",
            10 to "Задание 10 — корзина"
        ).forEach { (number, label) ->
            Button(onClick = { onSelect(number) }, modifier = Modifier.fillMaxWidth()) {
                Text(label)
            }
        }
    }
}

// Задание 1: nullable-параметр.
@Composable
fun Hello(name: String?) {
    Text(
        text = if (name == null) "Имя не задано" else "Привет, $name!",
        modifier = Modifier.padding(16.dp)
    )
}

@Preview(name = "Задание 1 — имя", showBackground = true)
@Composable
private fun HelloNamePreview() = Hello("Илья")

@Preview(name = "Задание 1 — null", showBackground = true)
@Composable
private fun HelloNullPreview() = Hello(null)

// Задание 2: три варианта одной функции предпросмотра.
@Preview(name = "portrait", showSystemUi = true)
@Preview(name = "landscape", showSystemUi = true, device = "spec:width=800dp,height=400dp,dpi=420")
@Preview(
    name = "round",
    showSystemUi = true,
    showBackground = true,
    backgroundColor = 0xFFFFFF00,
    device = "spec:width=200dp,height=200dp,dpi=320,isRound=true"
)
@Composable
private fun HelloPreview() {
    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize(), color = Color.Yellow) {
            Hello("Илья")
        }
    }
}

// Задание 3: одна строка из strings.xml в трёх вариантах.
@Composable
fun TextVariants() {
    val description = stringResource(R.string.compose_description)
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text(
            text = description,
            color = Color.Green,
            fontSize = 16.sp,
            fontStyle = FontStyle.Italic,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
        Text(
            text = description,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            text = description,
            modifier = Modifier.fillMaxWidth().background(Color.Green),
            style = TextStyle(textIndent = androidx.compose.ui.text.style.TextIndent(firstLine = 48.sp)),
            fontSize = 24.sp,
            color = Color.Black,
            textDecoration = TextDecoration.Underline
        )
    }
}

@Preview(name = "Задание 3", showSystemUi = true)
@Composable
private fun TextVariantsPreview() = MaterialTheme { TextVariants() }

// Задание 4: кнопка по образцу из методички.
@Composable
fun Task4Button() {
    Button(
        onClick = {},
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 8.dp)
            .shadow(4.dp, RoundedCornerShape(16.dp)),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(2.dp, Color.Gray),
        colors = ButtonDefaults.buttonColors(containerColor = Color.LightGray)
    ) {
        Text(text = "Нажми на меня", color = Color.Black, fontSize = 18.sp)
    }
}

@Preview(name = "Задание 4", showSystemUi = true)
@Composable
private fun Task4ButtonPreview() = MaterialTheme { Task4Button() }

// Задание 5: круг заполняет доступную высоту после вертикальных отступов.
@Composable
fun Task5Initials() {
    Box(
        modifier = Modifier.fillMaxWidth().height(100.dp).background(Color.LightGray),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .padding(vertical = 16.dp)
                .clip(CircleShape)
                .background(Color(0xFFFF5722))
                .size(68.dp),
            contentAlignment = Alignment.Center
        ) {
            Text("ИШ", color = Color.Black)
        }
    }
}

@Preview(name = "Задание 5", showSystemUi = true)
@Composable
private fun Task5InitialsPreview() = MaterialTheme { Task5Initials() }

// Задание 6: исходный размер вверху справа и фиолетовый овал внутри синего блока.
@Composable
fun Task6TopRight() {
    Box(modifier = Modifier.width(240.dp).height(120.dp).background(Color.Black)) {
        Image(
            painter = painterResource(R.drawable.circle),
            contentDescription = "Оранжевый круг",
            modifier = Modifier.size(48.dp).align(Alignment.TopEnd)
        )
    }
}

@Composable
fun Task6PurpleOval() {
    Box(
        modifier = Modifier.width(240.dp).height(120.dp).background(Color.Blue),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(R.drawable.circle),
            contentDescription = "Фиолетовый овал",
            modifier = Modifier.fillMaxSize().padding(8.dp),
            contentScale = ContentScale.FillBounds,
            colorFilter = ColorFilter.tint(Color(0xFF800080))
        )
    }
}

@Composable
fun Task6Images() {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Task6TopRight()
        Task6PurpleOval()
    }
}

@Preview(name = "Задание 6 — верхний правый угол", showSystemUi = true)
@Composable
private fun Task6TopRightPreview() = MaterialTheme { Task6TopRight() }

@Preview(name = "Задание 6 — синий фон", showSystemUi = true)
@Composable
private fun Task6PurpleOvalPreview() = MaterialTheme { Task6PurpleOval() }

// Задание 7: три экрана по изображениям из методички.
private data class Contact(
    val name: String,
    val patronymic: String,
    val surname: String,
    val phone: String,
    val address: String
)

private val contacts = listOf(
    Contact("Евгений", "Андреевич", "Лукашин", "+7 900 123 45 67", "г. Москва, ул. Примерная, д. 18, кв. 42"),
    Contact("Василий", "Егорович", "Кузякин", "+7 901 246 80 35", "Ивановская область, дер. Крутово, д. 4"),
    Contact("Людмила", "Прокофьевна", "Калугина", "+7 495 788 78 78", "Москва, Большая Никитская, д. 43, кв. 290")
)

@Composable
private fun ContactLines(contact: Contact, modifier: Modifier = Modifier, align: TextAlign = TextAlign.Start) {
    Column(modifier = modifier) {
        Text("Имя: ${contact.name}", textAlign = align, modifier = Modifier.fillMaxWidth())
        Text("Отчество: ${contact.patronymic}", textAlign = align, modifier = Modifier.fillMaxWidth())
        Text("Фамилия: ${contact.surname}", textAlign = align, modifier = Modifier.fillMaxWidth())
        Text("Мобильный телефон: ${contact.phone}", textAlign = align, modifier = Modifier.fillMaxWidth())
        Text("Адрес: ${contact.address}", textAlign = align, modifier = Modifier.fillMaxWidth())
    }
}

@Composable
fun Task7ContactColumn() {
    ContactLines(contacts[0])
}

@Composable
fun Task7ContactList() {
    Column(modifier = Modifier.fillMaxWidth().padding(8.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        contacts.forEach { contact ->
            ContactLines(
                contact,
                modifier = Modifier.fillMaxWidth().background(Color.LightGray).padding(10.dp),
                align = TextAlign.Center
            )
        }
    }
}

@Composable
fun Task7ContactRow() {
    Row(
        modifier = Modifier.fillMaxWidth().padding(8.dp).background(Color.LightGray).padding(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        ContactLines(contacts[0], modifier = Modifier.weight(1f), align = TextAlign.Center)
        Spacer(Modifier.width(8.dp))
        Image(
            painter = painterResource(R.drawable.star),
            contentDescription = "Звезда",
            modifier = Modifier.size(24.dp)
        )
    }
}

@Composable
fun Task7Contacts() {
    Task7ContactList()
}

// Задание 8: состояние сохраняется при повороте экрана.
@Composable
fun WaterTracker() {
    var waterCount by rememberSaveable { mutableIntStateOf(0) }
    var successfulDays by rememberSaveable { mutableIntStateOf(0) }
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Трекер воды", fontSize = 32.sp, color = Color(0xFF415F91))
        Spacer(Modifier.height(48.dp))
        Text("$waterCount мл", fontSize = 44.sp, color = Color(0xFF565F71))
        Spacer(Modifier.height(24.dp))
        Button(onClick = { waterCount += 250 }) { Text("+250 мл") }
        Spacer(Modifier.height(12.dp))
        Button(onClick = {
            successfulDays = if (waterCount >= 1500) successfulDays + 1 else 0
            waterCount = 0
        }) { Text("Завершить день") }
        Spacer(Modifier.height(24.dp))
        Text("Дней подряд с 1500 мл и больше: $successfulDays")
    }
}

@Preview(name = "Задание 8", showSystemUi = true)
@Composable
private fun WaterTrackerPreview() = MaterialTheme { WaterTracker() }

// Задание 10: сумма и число товаров вычисляются из актуального списка.
data class Product(val id: Int, val name: String, val price: Int)
data class Cart(val products: List<Product>)

@Composable
fun ShoppingCartScreen() {
    var products by remember {
        mutableStateOf(
            listOf(
                Product(0, "Товар #1", 100),
                Product(1, "Товар #2", 150),
                Product(2, "Товар #3", 56)
            )
        )
    }
    val totalSum = products.sumOf { it.price }
    val context = LocalContext.current
    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text("Корзина", style = MaterialTheme.typography.headlineSmall)
        products.forEach { product ->
            Text("${product.name} — ${product.price} рублей")
        }
        Text("Товаров на сумму: $totalSum рублей")
        Button(onClick = {
            val nextId = (products.maxOfOrNull { it.id } ?: -1) + 1
            val newProduct = Product(nextId, "Товар #${nextId + 1}", Random.nextInt(0, 100))
            val newProducts = products + newProduct
            products = newProducts
            if (newProducts.sumOf { it.price } > 500) {
                Toast.makeText(context, "Доставка бесплатная!", Toast.LENGTH_SHORT).show()
            }
        }) { Text("Добавить товар") }
        if (products.isNotEmpty()) {
            Button(onClick = { products = products.dropLast(1) }) {
                Text("Удалить товар")
            }
        }
    }
}

@Preview(name = "Задание 10", showSystemUi = true)
@Composable
private fun ShoppingCartPreview() = MaterialTheme { ShoppingCartScreen() }

@Preview(name = "Задание 7 — Column", showSystemUi = true)
@Composable
private fun Task7ColumnPreview() = MaterialTheme { Task7ContactColumn() }

@Preview(name = "Задание 7 — список Column", showSystemUi = true)
@Composable
private fun Task7ListPreview() = MaterialTheme { Task7ContactList() }

@Preview(name = "Задание 7 — Row", showSystemUi = true)
@Composable
private fun Task7RowPreview() = MaterialTheme { Task7ContactRow() }
