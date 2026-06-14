package com.example.a211722_maizatulasyikien_drrimaniza_lab3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.rounded.AccessTime
import androidx.compose.material.icons.rounded.LocalOffer
import androidx.compose.material.icons.rounded.Place
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.isSystemInDarkTheme
import com.example.a211722_maizatulasyikien_drrimaniza_lab3.ui.theme.AppTheme

val OpenSans = FontFamily(
    Font(R.font.open_sans_regular, FontWeight.Normal),
    Font(R.font.open_sans_bold, FontWeight.Bold)
)

val AppTypography = Typography(
    titleLarge = TextStyle(
        fontFamily = OpenSans,
        fontWeight = FontWeight.Bold,
        fontSize = 22.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = OpenSans,
        fontSize = 16.sp
    ),
    bodySmall = TextStyle(
        fontFamily = OpenSans,
        fontSize = 14.sp
    ),
    labelSmall = TextStyle(
        fontFamily = OpenSans,
        fontSize = 12.sp
    )
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            AppTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = { BottomNavBar() },
                ) { innerPadding ->
                    HomeScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {

    var nameInput by remember { mutableStateOf("") }
    var displayName by remember { mutableStateOf("Guest") }
    var isEditing by remember { mutableStateOf(false) }
    var searchText by remember { mutableStateOf("") }

    val customGreen = MaterialTheme.colorScheme.primary

    val textColor = MaterialTheme.colorScheme.onBackground

    data class Store(
        val name: String,
        val address: String,
        val image: Int
    )

    val stores = listOf(
        Store("Cafe Chef Wan", "IOI City Mall", R.drawable.store1),
        Store("Sunset Terrace", "Sunway Resort", R.drawable.store2),
        Store("Miss Shortcakes", "Ampang", R.drawable.store3),
        Store("EM'S Cookies", "Kajang", R.drawable.store4),
        Store("Bread & Butter", "Bandar Sunway", R.drawable.store5),
        Store("Sweet Tooth", "Bangi", R.drawable.store6)
    )

    val filteredStores = stores.filter {
        it.name.contains(searchText, ignoreCase = true) ||
                it.address.contains(searchText, ignoreCase = true)
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(12.dp)
            .verticalScroll(rememberScrollState())
    ) {

        Row(verticalAlignment = Alignment.CenterVertically) {

            Text("Welcome, ", fontWeight = FontWeight.Bold, fontSize = 28.sp, color = textColor)

            if (isEditing) {
                OutlinedTextField(
                    value = nameInput,
                    onValueChange = { nameInput = it },
                    singleLine = true,
                    modifier = Modifier.width(150.dp)
                )

                Spacer(modifier = Modifier.width(8.dp))

                Button(
                    onClick = {
                        if (nameInput.isNotEmpty()) displayName = nameInput
                        isEditing = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = customGreen)
                ) {
                    Text("OK")
                }

            } else {
                Text(
                    displayName,
                    fontWeight = FontWeight.Bold,
                    fontSize = 28.sp,
                    color = customGreen,
                    modifier = Modifier.clickable {
                        nameInput = displayName
                        isEditing = true
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = searchText,
            onValueChange = { searchText = it },
            placeholder = { Text("Search stores...") },
            leadingIcon = { Icon(Icons.Default.Search, null, tint = customGreen) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("All Stores", style = MaterialTheme.typography.titleLarge, color = textColor)

        Spacer(modifier = Modifier.height(12.dp))

        filteredStores.chunked(2).forEach { rowItems ->
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                rowItems.forEach { store ->
                    StoreCard(store.name, store.address, store.image)
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
fun StoreCard(
    name: String,
    address: String,
    imageRes: Int,
    openingHours: String = "9:00 AM - 10:00 PM",
    sales: String = "20% off today",
    locationRange: String = "1.2 km away"
) {

    val lightGreen = MaterialTheme.colorScheme.secondaryContainer
    val textColor = MaterialTheme.colorScheme.onSecondaryContainer
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .width(180.dp)
            .padding(2.dp)
            .animateContentSize(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = lightGreen)
    ) {

        Column(modifier = Modifier.padding(8.dp)) {

            Image(
                painter = painterResource(id = imageRes),
                contentDescription = name,
                modifier = Modifier
                    .height(90.dp)
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .border(2.dp, Color.White, RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(6.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp,
                    color = textColor,
                    modifier = Modifier.weight(1f)
                )

                IconButton(onClick = { expanded = !expanded }) {
                    Icon(
                        imageVector = if (expanded) Icons.Default.ExpandLess
                        else Icons.Default.ExpandMore,
                        contentDescription = null,
                        tint = textColor
                    )
                }
            }

            Text(address, color = textColor, fontSize = 12.sp)

            if (expanded) {
                Column(modifier = Modifier.padding(top = 6.dp)) {

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.AccessTime, null, tint = textColor, modifier = Modifier.size(12.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(openingHours, fontSize = 10.sp, color = textColor)
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.LocalOffer, null, tint = textColor, modifier = Modifier.size(12.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(sales, fontSize = 10.sp, color = textColor)
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.Place, null, tint = textColor, modifier = Modifier.size(12.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(locationRange, fontSize = 10.sp, color = textColor)
                    }
                }
            }
        }
    }
}

@Composable
fun BottomNavBar() {
    val green = Color(0xFF4CAF50)

    NavigationBar {
        NavigationBarItem(
            selected = true,
            onClick = { },
            icon = { Icon(Icons.Default.Home, contentDescription = null) },
            label = { Text("Home") }
        )

        NavigationBarItem(
            selected = false,
            onClick = { },
            icon = { Icon(Icons.Default.ShoppingCart, contentDescription = null) },
            label = { Text("Parcels") }
        )

        NavigationBarItem(
            selected = false,
            onClick = { },
            icon = { Icon(Icons.AutoMirrored.Filled.List, contentDescription = null) },
            label = { Text("Orders") }
        )

        NavigationBarItem(
            selected = false,
            onClick = { },
            icon = { Icon(Icons.Default.Person, contentDescription = null) },
            label = { Text("Account") }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewLight() {
    AppTheme {
        Scaffold(bottomBar = { BottomNavBar() }) {
            HomeScreen(Modifier.padding(it))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewDark() {
    AppTheme(darkTheme = true) {
        Scaffold(bottomBar = { BottomNavBar() }) {
            HomeScreen(Modifier.padding(it))
        }
    }
}