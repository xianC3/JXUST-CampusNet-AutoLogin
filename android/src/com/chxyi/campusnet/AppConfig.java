package com.chxyi.campusnet;

final class AppConfig {
    static final String PACKAGE = "com.chxyi.campusnet.generic";
    static final String PORTAL_HOST = "172.26.3.60";
    static final int PORTAL_PORT = 801;
    static final String SELF_SERVICE_BASE = "http://10.16.11.11:60001/Self";
    static final String ACCOUNT = "";
    static final String PASSWORD = "";
    static final String DEFAULT_PROVIDER_SUFFIX = "";
    static final String DEFAULT_SSID = "";
    // 通用版固定关闭受信任设备模式：不记录、不读取用户 MAC 名单
    static final boolean PERSONAL_MODE = false;

    static final String PREFS = "campusnet_prefs";
    static final String KEY_AUTO_ENABLED = "auto_enabled";
    static final String KEY_SSIDS = "campus_ssids";
    static final String KEY_LAST_STATUS = "last_status";
    static final String KEY_LAST_TIME = "last_time";
    static final String KEY_BATTERY_PROMPTED = "battery_prompted";
    static final String KEY_ACCOUNT = "account";
    static final String KEY_PASSWORD = "password";
    static final String KEY_PROVIDER_SUFFIX = "provider_suffix";

    static final String ACTION_STATUS = "com.chxyi.campusnet.STATUS_UPDATED";

    private AppConfig() {
    }
}
