package top.suzhelan.ads

import android.app.Activity
import android.content.Context
import android.util.Log
import com.google.android.gms.ads.MobileAds
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import top.suzhelan.ads.config.OpenAdsScheduling

/**
 * 配置统一初始化,公共API调用
 */
object OpenAds {

    /**
     * 初始化
     */
    fun init(context: Context, appId: String,onInitializer: () -> Unit = {}) {
        CoroutineScope(Dispatchers.IO).launch {
            // Initialize the Google Mobile Ads SDK on a background thread.
            MobileAds.initialize(context) {
                Log.d("Ads", "Google Mobile Ads SDK initialized: ${it.adapterStatusMap}")
                onInitializer()
            }
        }
    }


    /**
     * 预加载开屏广告
     */
    fun loadOpenAds(context: Context) {
        OpenAdsScheduling.loadOpenAd(context)
    }

    /**
     * 显示开屏广告
     */
    fun showOpenAds(activity: Activity) {
        OpenAdsScheduling.showOpenAd(activity)
    }
}