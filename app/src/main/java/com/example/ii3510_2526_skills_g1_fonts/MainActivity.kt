package com.example.ii3510_2526_skills_g1_fonts

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ii3510_2526_skills_g1_fonts.ui.theme.II3510_2526_Skills_G1_FontsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            II3510_2526_Skills_G1_FontsTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ShowcasePage(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun ShowcasePage(modifier: Modifier = Modifier) {
    val scroll = rememberScrollState()
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(scroll)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Display Large", style = MaterialTheme.typography.displayLarge)
        Text("Display Medium", style = MaterialTheme.typography.displayMedium)
        Text("Display Small", style = MaterialTheme.typography.displaySmall)

        Text("Headline Large", style = MaterialTheme.typography.headlineLarge)
        Text("Headline Medium", style = MaterialTheme.typography.headlineMedium)
        Text("Headline Small", style = MaterialTheme.typography.headlineSmall)

        Text("Title Large", style = MaterialTheme.typography.titleLarge)
        Text("Title Medium", style = MaterialTheme.typography.titleMedium)
        Text("Title Small", style = MaterialTheme.typography.titleSmall)

    Text("Body Large — Lorem ipsum dolor sit amet, consectetur adipiscing elit. Proin vitae arcu vitae urna aliquet consequat. Integer sit amet ligula non justo dictum iaculis.", style = MaterialTheme.typography.bodyLarge)

    Text("Body Medium — Pellentesque habitant morbi tristique senectus et netus et malesuada fames ac turpis egestas. Sed euismod, nunc non facilisis volutpat, justo urna laoreet massa, in luctus orci nibh at lorem.", style = MaterialTheme.typography.bodyMedium)

    Text("Body Small — The quick brown fox jumps over the lazy dog. 0123456789", style = MaterialTheme.typography.bodySmall)

        Text("Label Large", style = MaterialTheme.typography.labelLarge)
        Text("Label Medium", style = MaterialTheme.typography.labelMedium)
        Text("Label Small", style = MaterialTheme.typography.labelSmall)

        // Add a longer repeated paragraph to make the effect clear
        repeat(3) {
            Text(
                "Long paragraph example — Lorem ipsum dolor sit amet, consectetur adipiscing elit. " +
                    "Suspendisse potenti. Curabitur non risus id lacus posuere tincidunt. Vivamus nec aliquet sem, sed volutpat nibh.",
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ShowcasePreview() {
    II3510_2526_Skills_G1_FontsTheme {
        ShowcasePage()
    }
}