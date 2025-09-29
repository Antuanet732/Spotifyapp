package com.C_antuanet.spotifyapp.presentation.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LibraryMusic
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Shuffle
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.decode.SvgDecoder
import coil.request.ImageRequest
import com.C_antuanet.spotifyapp.data.model.CountryModel
import com.C_antuanet.spotifyapp.data.model.SpotifyModel

// ────────────────────────────────────────────────────────────────────────────────
// DATA
// ────────────────────────────────────────────────────────────────────────────────

val spotu = SpotifyModel(
    name = "Spotify",
    imageUrl = "https://cdn.brandfetch.io/id20mQyGeY/theme/dark/symbol.svg?c=1bxid64Mup7aczewSAYMX&t=1737597212873"
)

private const val headerImageUrl =
    "https://cdn.brandfetch.io/idpaWik1hF/w/400/h/400/theme/dark/icon.jpeg?c=1bxid64Mup7aczewSAYMX&t=1758485368472"

val mockCountries = listOf(
    CountryModel(
        "Busy Woman", "Sabrina Carpenter",
        "https://cdn.brandfetch.io/idB5tz9n0r/w/400/h/400/theme/dark/icon.jpeg?c=1bxid64Mup7aczewSAYMX&t=1755829089481"
    ),
    CountryModel(
        "Die With A Smile", "Lady Gaga, Bruno Mars",
        "https://cdn.brandfetch.io/idvvVuMtBo/w/400/h/400/theme/dark/icon.jpeg?c=1bxid64Mup7aczewSAYMX&t=1758660419942"
    ),
    CountryModel(
        "BLACKPINK", "BLACKPINKOFFICIAL",
        "https://cdn.brandfetch.io/idYbP7Fddw/w/400/h/400/theme/dark/icon.jpeg?c=1bxid64Mup7aczewSAYMX&t=1752009735326"
    ),
    CountryModel(
        "Messy", "Lola Young",
        "https://cdn.brandfetch.io/id9NfY7C8T/w/960/h/959/theme/dark/icon.jpeg?c=1bxid64Mup7aczewSAYMX&t=1722899008280"
    ),
)

// ────────────────────────────────────────────────────────────────────────────────
// UI
// ────────────────────────────────────────────────────────────────────────────────

@Composable
fun HomeScreen() {
    var selectedIndex by rememberSaveable { mutableStateOf(0) }

    Scaffold(
        containerColor = Color.Black,
        bottomBar = {
            BottomNavBar(
                selectedIndex = selectedIndex,
                onSelected = { selectedIndex = it }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black)
                .padding(innerPadding)
        ) {
            TopHitsHeader(
                title = "Today's Top Hits",
                subtitle = "The hottest EQ. Cover: Sabrina Carpenter",
                spotu = spotu,
                backgroundUrl = headerImageUrl
            )

            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "35,212,210 saves · 2h50m",
                color = Color.White,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            // ← NUEVA FILA DE ICONOS "ARRIBA JUNTO A LAS CANCIONES"
            TopActionsRow(
                onPlay = { /* TODO: reproducir playlist */ },
                onShuffle = { /* TODO: activar aleatorio */ },
                onDownload = { /* TODO: descargar */ },
                onFavorite = { /* TODO: marcar favorito */ },
                onMore = { /* TODO: más opciones */ }
            )

            Spacer(modifier = Modifier.height(8.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(horizontal = 16.dp)
            ) {
                items(mockCountries) { country ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFF121212),
                            contentColor = Color.White
                        )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            AsyncImage(
                                model = country.imageUrl,
                                contentDescription = country.name,
                                modifier = Modifier.size(64.dp),
                                contentScale = ContentScale.Crop
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.padding(vertical = 4.dp)) {
                                Text(
                                    text = country.name,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = Color.White
                                )
                                Text(text = country.ranking, color = Color.White)
                            }
                            Spacer(modifier = Modifier.weight(1f))
                            // Tres puntos horizontales por canción
                            IconButton(onClick = { /* TODO: menú por canción */ }) {
                                Icon(
                                    imageVector = Icons.Filled.MoreHoriz,
                                    contentDescription = "Más opciones",
                                    tint = Color.White
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

// Header con imagen de fondo
@Composable
private fun TopHitsHeader(
    title: String,
    subtitle: String,
    spotu: SpotifyModel,
    backgroundUrl: String
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(260.dp)
    ) {
        AsyncImage(
            model = backgroundUrl,
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color.Transparent, Color(0xCC000000)),
                        startY = 0f,
                        endY = Float.POSITIVE_INFINITY
                    )
                )
        )
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(16.dp)
        ) {
            Text(
                text = title,
                fontSize = 36.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color.White,
                lineHeight = 40.sp
            )
            Spacer(modifier = Modifier.height(6.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                val ctx = LocalContext.current
                AsyncImage(
                    model = ImageRequest.Builder(ctx)
                        .data(spotu.imageUrl)
                        .decoderFactory(SvgDecoder.Factory())
                        .build(),
                    contentDescription = "Spotify",
                    modifier = Modifier.size(18.dp),
                    contentScale = ContentScale.Fit
                )
                Spacer(Modifier.width(8.dp))
                Text(text = "Spotify", color = Color.White)
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = subtitle, color = Color.White)
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

// FILA DE ACCIONES (Play grande + Shuffle + Download + Favorite + More)
@Composable
private fun TopActionsRow(
    onPlay: () -> Unit,
    onShuffle: () -> Unit,
    onDownload: () -> Unit,
    onFavorite: () -> Unit,
    onMore: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Botón Play grande estilo Spotify (verde)
        Surface(
            color = Color(0xFF1DB954),
            shape = MaterialTheme.shapes.extraLarge,
            modifier = Modifier
                .size(54.dp)
                .clip(MaterialTheme.shapes.extraLarge)
                .clickable { onPlay() }
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = Icons.Filled.PlayArrow,
                    contentDescription = "Reproducir",
                    tint = Color.Black
                )
            }
        }

        Spacer(Modifier.width(16.dp))

        // Shuffle
        IconButton(onClick = onShuffle) {
            Icon(
                imageVector = Icons.Filled.Shuffle,
                contentDescription = "Aleatorio",
                tint = Color.White
            )
        }

        // Download
        IconButton(onClick = onDownload) {
            Icon(
                imageVector = Icons.Filled.Download,
                contentDescription = "Descargar",
                tint = Color.White
            )
        }

        // Favorite (contorno)
        IconButton(onClick = onFavorite) {
            Icon(
                imageVector = Icons.Outlined.FavoriteBorder,
                contentDescription = "Favorito",
                tint = Color.White
            )
        }

        Spacer(Modifier.weight(1f))

        // Más opciones (tres puntos horizontales)
        IconButton(onClick = onMore) {
            Icon(
                imageVector = Icons.Filled.MoreHoriz,
                contentDescription = "Más opciones",
                tint = Color.White
            )
        }
    }
}

// Bottom Navigation Bar
@Composable
private fun BottomNavBar(
    selectedIndex: Int,
    onSelected: (Int) -> Unit
) {
    NavigationBar(
        containerColor = Color(0xFF121212),
        contentColor = Color.White
    ) {
        NavigationBarItem(
            selected = selectedIndex == 0,
            onClick = { onSelected(0) },
            icon = { Icon(Icons.Filled.Home, contentDescription = "Inicio") },
            label = { Text("Inicio") },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = Color.White,
                selectedTextColor = Color.White,
                unselectedIconColor = Color(0xFFBDBDBD),
                unselectedTextColor = Color(0xFFBDBDBD),
                indicatorColor = Color(0xFF1DB954)
            )
        )
        NavigationBarItem(
            selected = selectedIndex == 1,
            onClick = { onSelected(1) },
            icon = { Icon(Icons.Filled.Search, contentDescription = "Buscar") },
            label = { Text("Buscar") },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = Color.White,
                selectedTextColor = Color.White,
                unselectedIconColor = Color(0xFFBDBDBD),
                unselectedTextColor = Color(0xFFBDBDBD),
                indicatorColor = Color(0xFF1DB954)
            )
        )
        NavigationBarItem(
            selected = selectedIndex == 2,
            onClick = { onSelected(2) },
            icon = { Icon(Icons.Filled.LibraryMusic, contentDescription = "Tu Biblioteca") },
            label = { Text("Tu Biblioteca") },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = Color.White,
                selectedTextColor = Color.White,
                unselectedIconColor = Color(0xFFBDBDBD),
                unselectedTextColor = Color(0xFFBDBDBD),
                indicatorColor = Color(0xFF1DB954)
            )
        )
    }
}
