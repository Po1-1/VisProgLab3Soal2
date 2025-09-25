package com.hendra.labweek3soal2.ui.view

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.DecimalFormat
import com.hendra.labweek3soal2.R


@Composable
fun Soal2View(modifier: Modifier=Modifier) {
    var totalCoins by remember { mutableStateOf(0.0) }
    var coinsPerTap by remember { mutableStateOf(1.0) }
    var upgradeCost by remember { mutableStateOf(10.0) }
    var isCatPressed by remember { mutableStateOf(false) }

    val decimalFormat = DecimalFormat("#.##")

    Image(
        painter = painterResource(id = R.drawable.soal2f3),
        contentDescription = "Game Background",
        modifier = Modifier.fillMaxSize(),
        contentScale = ContentScale.Crop
    )

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            CoinDisplay(
                totalCoins = decimalFormat.format(totalCoins),
                coinsPerTap = decimalFormat.format(coinsPerTap)
            )

            CatSection(
                isCatPressed = isCatPressed,
                onCatPress = { pressed ->
                    if (pressed) {
                        totalCoins += coinsPerTap
                    }
                    isCatPressed = pressed
                }
            )

            UpgradePanel(
                currentCoins = totalCoins,
                cost = upgradeCost,
                nextValue = coinsPerTap * 1.5,
                onUpgradeClick = {
                    totalCoins -= upgradeCost
                    coinsPerTap *= 1.5
                    upgradeCost *= 2
                }
            )
        }
    }
}

@Composable
fun CoinDisplay(totalCoins: String, coinsPerTap: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Black.copy(alpha = 0.5f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Your Coins",
                color = Color.White,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = totalCoins,
                color = Color(0xFF4CAF50),
                fontSize = 40.sp,
                fontWeight = FontWeight.ExtraBold
            )
            Text(
                text = "$coinsPerTap coins per tap",
                color = Color.White.copy(alpha = 0.8f),
                fontSize = 16.sp
            )
        }
    }
}

@Composable
fun CatSection(isCatPressed: Boolean, onCatPress: (Boolean) -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = "Tap the Cat!",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
        Spacer(modifier = Modifier.height(16.dp))

        val catImage = if (isCatPressed) R.drawable.soal2f2 else R.drawable.soal2f1
        val catText = if (isCatPressed) "Meow!" else "Purr~"

        Image(
            painter = painterResource(id = catImage),
            contentDescription = "Clickable Cat",
            modifier = Modifier
                .size(250.dp)
                .pointerInput(Unit) {
                    detectTapGestures(
                        onPress = {
                            onCatPress(true)
                            tryAwaitRelease()
                            onCatPress(false)
                        }
                    )
                }
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = catText,
            fontSize = 22.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color.White
        )
    }
}

@Composable
fun UpgradePanel(currentCoins: Double, cost: Double, nextValue: Double, onUpgradeClick: () -> Unit) {
    val canAffordUpgrade = currentCoins >= cost
    val neededCoins = cost - currentCoins
    val decimalFormat = DecimalFormat("#.##")

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Give Me Your Coin",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Next upgrade: ${decimalFormat.format(nextValue)} coins per tap",
                fontSize = 16.sp,
                color = Color.Gray
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = onUpgradeClick,
                enabled = canAffordUpgrade,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (canAffordUpgrade) Color(0xFF4CAF50) else Color.LightGray,
                    disabledContainerColor = Color.LightGray
                )
            ) {
                Text(
                    text = if (canAffordUpgrade) "Pay for ${cost.toInt()} coins" else "Find ${decimalFormat.format(neededCoins)} more coins",
                    modifier = Modifier.padding(vertical = 8.dp),
                    fontSize = 18.sp,
                    color = Color.White
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Soal2Preview() {
    Soal2View()
}