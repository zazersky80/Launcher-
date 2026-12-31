package com.crmp.launcher

/**
 * Все настройки лаунчера в одном месте.
 * Поменял здесь -> запушил в GitHub -> Actions собрал новый APK.
 */
object Config {
    // Адрес твоего сервера
    const val SERVER_IP = "127.0.0.1"
    const val SERVER_PORT = 8904

    // Репозиторий GitHub, в релизе с тегом "cache" лежат cache.zip и version.txt
    const val GITHUB_REPO = "zazersky80/Launcher-"
    const val CACHE_TAG = "cache"

    val CACHE_VERSION_URL = "https://github.com/$GITHUB_REPO/releases/download/$CACHE_TAG/version.txt"
    val CACHE_ZIP_URL = "https://github.com/$GITHUB_REPO/releases/download/$CACHE_TAG/cache.zip"

    /**
     * Package name клиента игры (APK с GTA SA + SAMP/CRMP mobile), который запускает лаунчер.
     * Впиши сюда applicationId своей сборки клиента.
     */
const val GAME_PACKAGE = "com.crmpmobile.launcher"
    /**
     * Папка в памяти телефона (/sdcard/<CACHE_FOLDER>), куда распаковывается кэш
     * и пишется SAMP/settings.ini (ник + адрес сервера). Клиент должен читать файлы отсюда.
     */
const val CACHE_FOLDER = "/sdcard/Android/data/com.crmp.sampmobile/files"

    /**
     * Ссылка, откуда скачать клиент, если он не установлен (откроется в браузере).
     * По умолчанию — client.apk в том же релизе "cache". Пустая строка = не показывать.
     */
    val CLIENT_APK_URL = "https://github.com/$GITHUB_REPO/releases/download/$CACHE_TAG/client.apk"

    const val SERVER_ADDRESS = "$SERVER_IP:$SERVER_PORT"
}
