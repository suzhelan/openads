package top.suzhelan.ads.config

/**
 * 配置管理,统一管理广告appId,广告单元配置
 * 可以做拉取配置,缓存,更新
 */
object ConfigManager {

    object Google {
        /**
         * 例如谷歌配置
         */
        fun getOpenAdId(): String {
            return "ca-app-pub-3940256099942544/9257395921"
        }
    }
}