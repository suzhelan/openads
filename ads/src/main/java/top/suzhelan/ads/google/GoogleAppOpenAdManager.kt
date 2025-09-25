package top.suzhelan.ads.google

import android.app.Activity
import android.content.Context
import android.util.Log
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.appopen.AppOpenAd
import java.util.Date

/**
 * 谷歌开屏广告管理器
 */
class GoogleAppOpenAdManager {

    private val TAG = "AppOpenAdManager"
    private var appOpenAd: AppOpenAd? = null
    var isLoadingAd = true
    var isShowingAd = false

    /** Keep track of the time an app open ad is loaded to ensure you don't show an expired ad. */
    private var loadTime: Long = 0

    fun loadAd(context: Context, adId: String) {
        AppOpenAd.load(
            context,
            adId,
            AdRequest.Builder().build(),
            object : AppOpenAd.AppOpenAdLoadCallback() {
                override fun onAdLoaded(ad: AppOpenAd) {
                    // Called when an app open ad has loaded.
                    Log.d(TAG, "App open ad loaded.")
                    appOpenAd = ad
                    isLoadingAd = false
                    loadTime = Date().time
                }

                override fun onAdFailedToLoad(loadAdError: LoadAdError) {
                    // Called when an app open ad has failed to load.
                    Log.d(TAG, "App open ad failed to load with error: " + loadAdError.message)

                    isLoadingAd = false
                }
            },
        )
    }

    fun showAdIfAvailable(activity: Activity) {
        Log.d(TAG, "showAdIfAvailable: start show")
        // If the app open ad is already showing, do not show the ad again.
        if (isShowingAd) {
            Log.d(TAG, "The app open ad is already showing.")
            return
        }

        // If the app open ad is not available yet, invoke the callback then load the ad.
        if (appOpenAd == null) {
            Log.d(TAG, "The app open ad is not ready yet.")
            // Load an ad.
            return
        }
        Log.d(TAG, "start show google ads")
        isShowingAd = true
        appOpenAd?.show(activity)
    }

}