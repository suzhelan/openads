package top.suzhelan.openads.app

import android.app.Application
import android.util.Log
import top.suzhelan.ads.OpenAds

class FixApplication : Application() {
    private val TAG = "FixApplication"

    override fun onCreate() {
        super.onCreate()
        //onCreate Time Init
        OpenAds.init(this, "Your App Id") {
            //init open screen ad
            Log.d(TAG, "onCreate: Init Open Ads ")
        }
        OpenAds.loadOpenAds(this)
    }
}