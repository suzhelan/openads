
## Aggregated advertising sample model


Aggregated advertising SDK is usually inherited from the following three levels

1. Ad external API tools, such as initialization, preloading, etc., and tools that actually load ads on the interface
2. Configuration center, manage configuration reading, configuration update, etc. of various advertisements
3. Scheduling center, used to select the most suitable advertisement and task execution



Usage example: You need to initialize first. If necessary, you can also preload the splash screen ad immediately after the initialization is successful.
```kotlin
class FixApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        //onCreate Time Init
        OpenAds.init(this, "Your App Id") {
            //init open screen ad
            OpenAds.loadOpenAds(this)
        }
    }
}
```


In the Activity that needs to display the splash screen ad, we can do this
In SplashActivity or OtherActivity
```kotlin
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
        // wait ad
        lifecycleScope.launch( Dispatchers.IO) {
            while (OpenAdsScheduling.isOpenAdLoading) {
                Thread.sleep(100)
                Log.d("MainActivity", "waitAdSplash: Waiting for ad to load...")
            }
            withContext(Dispatchers.Main) {
                OpenAds.showOpenAds(this@MainActivity)
            }
        }
    }
}
```

### The code implementation can be viewed [ads](./ads/src/main/java/top/suzhelan/ads)