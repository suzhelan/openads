package top.suzhelan.ads.config

import android.app.Activity
import android.content.Context
import top.suzhelan.ads.google.GoogleAppOpenAdManager

/**
 * 广告类型
 */
enum class AdType {
    Google
}
/**
 * 调度中心,用于选择本次最合适的广告投放
 */
object OpenAdsScheduling {

    private val googleAppOpenAdManager = GoogleAppOpenAdManager()


    val isOpenAdLoading: Boolean get() = when (getOpenAdType()) {
        AdType.Google -> {
            googleAppOpenAdManager.isLoadingAd
        }
    }


    /**
     * 获取本次最合适的广告类型
     */
    fun getOpenAdType(): AdType {
        //我这里只有谷歌就不调度别的了
        return AdType.Google
    }

    fun loadOpenAd(context: Context) {
        when (getOpenAdType()) {
            AdType.Google -> {
                googleAppOpenAdManager.loadAd(context, ConfigManager.Google.getOpenAdId())
            }
        }
    }

    fun showOpenAd(activity: Activity) {
        when (getOpenAdType()) {
            AdType.Google -> {
                googleAppOpenAdManager.showAdIfAvailable(activity)
            }
        }
    }
}