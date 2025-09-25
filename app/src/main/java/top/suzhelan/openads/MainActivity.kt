package top.suzhelan.openads

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import top.suzhelan.ads.OpenAds
import top.suzhelan.ads.config.OpenAdsScheduling
import top.suzhelan.openads.ui.theme.OpenadsTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OpenadsTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainContent(modifier = Modifier.padding(innerPadding))
                }
            }
        }
        waitAdSplash()
    }

    fun waitAdSplash() {
        Toast.makeText(this@MainActivity, "开始等待开屏广告", Toast.LENGTH_SHORT).show()
        // wait ad
        lifecycleScope.launch(Dispatchers.IO) {
            while (OpenAdsScheduling.isOpenAdLoading) {
                Thread.sleep(100)
                Log.d("MainAct", "waitAdSplash: 等待中")
            }
            withContext(Dispatchers.Main) {
                OpenAds.showOpenAds(this@MainActivity)
                Toast.makeText(this@MainActivity, "开屏广告已展示", Toast.LENGTH_SHORT).show()
            }
        }
    }
}

@Composable
fun MainContent(
    modifier: Modifier = Modifier,
) {
    Box(modifier = modifier.fillMaxSize()){
        Text(
            text = "Waiting for the splash screen ad, the waiting time depends on Google's response",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.align(Alignment.Center)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    OpenadsTheme {
        MainContent()
    }
}