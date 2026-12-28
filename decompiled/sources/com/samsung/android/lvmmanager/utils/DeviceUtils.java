package com.samsung.android.lvmmanager.utils;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.samsung.android.lib.episode.EternalContract;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class DeviceUtils {
    public static final String HEADER_MOBILE_COUNTRY_CODE_KEY = "mcc";
    public static final String HEADER_MOBILE_NETWORK_COUNTRY_CODE_KEY = "network-country-code";
    private static final String TAG = "DeviceUtils";

    public static String getDeviceId() {
        try {
            LogFilter.m8460i(TAG, "Device ID is " + Build.getSerial());
            return Build.getSerial();
        } catch (Exception e2) {
            LogFilter.m8460i(TAG, e2.getMessage());
            return "";
        }
    }

    public static boolean isShopDemo(Context context) {
        return Settings.Secure.getInt(context.getContentResolver(), "shopdemo", 0) == 1;
    }

    public static Map<String, String> setMcc(Context context, Map<String, String> header) {
        if (header == null) {
            header = new HashMap<>();
        }
        if (context != null) {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(EternalContract.DEVICE_TYPE_PHONE);
            if (telephonyManager == null || telephonyManager.getSimState() != 5) {
                LogFilter.m8460i(TAG, "@setMcc, failed to get sim info. remove mcc if possible");
                header.remove(HEADER_MOBILE_COUNTRY_CODE_KEY);
                return header;
            }
            String simOperator = telephonyManager.getSimOperator();
            LogFilter.m8460i(TAG, "@setMcc, sim operator: " + simOperator);
            if (!TextUtils.isEmpty(simOperator) && simOperator.length() >= 3) {
                header.put(HEADER_MOBILE_COUNTRY_CODE_KEY, simOperator.substring(0, 3));
            }
        }
        return header;
    }

    public static Map<String, String> setNetworkCountryCode(Context context, Map<String, String> header) {
        if (header == null) {
            header = new HashMap<>();
        }
        if (context == null) {
            return header;
        }
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(EternalContract.DEVICE_TYPE_PHONE);
        if (telephonyManager == null || TextUtils.isEmpty(telephonyManager.getNetworkCountryIso())) {
            LogFilter.m8460i(TAG, "@setCountryCode, failed to get getNetworkCountryIso info.");
            return header;
        }
        LogFilter.m8460i(TAG, "@setCountryCode, network countryISO : " + telephonyManager.getNetworkCountryIso());
        header.put(HEADER_MOBILE_NETWORK_COUNTRY_CODE_KEY, telephonyManager.getNetworkCountryIso());
        return header;
    }
}
