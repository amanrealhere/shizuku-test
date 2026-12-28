package com.samsung.android.sdk.globalpostprocmgr;

import android.content.Context;
import android.database.Cursor;
import com.samsung.android.sdk.globalpostprocmgr.util.Log;
import gd.C5130a;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import p610zc.C13107k;

/* JADX INFO: loaded from: classes2.dex */
class GPPServiceDBUtil {
    private static final String TAG = "GPPServiceDBUtil";
    private static final Map<String, Integer> FEATURE_NAME_TO_ID_MAP = new HashMap<String, Integer>() { // from class: com.samsung.android.sdk.globalpostprocmgr.GPPServiceDBUtil.1
        {
            put("FEATURE_TASK_WATERMARK", 1);
            put("FEATURE_TASK_STARTRAIL", 2);
            put("FEATURE_TASK_VIDEOCLIPPER", 3);
        }
    };
    private static final HashMap<Integer, Boolean> mFeatureCache = new HashMap<>();
    private static final HashMap<Integer, Set<String>> mFeatureParamCache = new HashMap<>();
    private static final HashMap<Integer, Set<String>> mFeatureLibListCache = new HashMap<>();

    public static Set<String> queryDBForFeatureParamList(Context context, int i11) {
        HashMap<Integer, Set<String>> map = mFeatureParamCache;
        if (map.containsKey(Integer.valueOf(i11))) {
            return map.get(Integer.valueOf(i11));
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            Cursor cursorQuery = context.getContentResolver().query(IGPPDBInterface.FEATURE_SUPPORT_TABLE_URI, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0 && cursorQuery.moveToFirst()) {
                        do {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(IGPPDBInterface.IFeatureSupportColumns.FIELD_FEATURE_NAME));
                            String string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(IGPPDBInterface.IFeatureSupportColumns.FIELD_FEATURE_PARAM_LIST));
                            Set<String> set = (Set) new C13107k().m22572e(string2, new C5130a<Set<String>>() { // from class: com.samsung.android.sdk.globalpostprocmgr.GPPServiceDBUtil.2
                            }.getType());
                            Log.m8545d(TAG, string + ": " + string2, new Object[0]);
                            Map<String, Integer> map2 = FEATURE_NAME_TO_ID_MAP;
                            if (map2.containsKey(string)) {
                                mFeatureParamCache.put(map2.get(string), set);
                            }
                        } while (cursorQuery.moveToNext());
                        Log.m8545d(TAG, "queryDBForFeatureParamList: Loaded DB in " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms", new Object[0]);
                        cursorQuery.close();
                        return mFeatureParamCache.get(Integer.valueOf(i11));
                    }
                } catch (Throwable th2) {
                    if (cursorQuery == null) {
                        throw th2;
                    }
                    try {
                        cursorQuery.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                    return mFeatureParamCache.get(Integer.valueOf(i11));
                }
            }
            Log.m8546e(TAG, "Cursor is Empty", new Object[0]);
            Set<String> set2 = Collections.EMPTY_SET;
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return set2;
        } catch (Exception e2) {
            Log.m8546e(TAG, "queryDBForFeatureParamList Exception: " + e2.getLocalizedMessage(), new Object[0]);
        }
    }

    public static boolean queryDBForFeatureSupport(Context context, int i11) {
        HashMap<Integer, Boolean> map = mFeatureCache;
        if (map.size() > 0) {
            return Boolean.TRUE.equals(map.get(Integer.valueOf(i11)));
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            Cursor cursorQuery = context.getContentResolver().query(IGPPDBInterface.FEATURE_SUPPORT_TABLE_URI, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0 && cursorQuery.moveToFirst()) {
                        do {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(IGPPDBInterface.IFeatureSupportColumns.FIELD_FEATURE_NAME));
                            boolean z9 = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow(IGPPDBInterface.IFeatureSupportColumns.FIELD_FEATURE_SUPPORTED)) != 0;
                            Log.m8545d(TAG, string + ": " + z9, new Object[0]);
                            Map<String, Integer> map2 = FEATURE_NAME_TO_ID_MAP;
                            if (map2.containsKey(string)) {
                                mFeatureCache.put(map2.get(string), Boolean.valueOf(z9));
                            }
                        } while (cursorQuery.moveToNext());
                        Log.m8545d(TAG, "queryDBForFeatureSupport: Loaded DB in " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms", new Object[0]);
                        cursorQuery.close();
                        return Boolean.TRUE.equals(mFeatureCache.get(Integer.valueOf(i11)));
                    }
                } catch (Throwable th2) {
                    if (cursorQuery == null) {
                        throw th2;
                    }
                    try {
                        cursorQuery.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                    return Boolean.TRUE.equals(mFeatureCache.get(Integer.valueOf(i11)));
                }
            }
            Log.m8546e(TAG, "Cursor is Empty", new Object[0]);
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return false;
        } catch (Exception e2) {
            Log.m8546e(TAG, "queryDBForFeatureSupport Exception: " + e2.getLocalizedMessage(), new Object[0]);
        }
    }

    public static Set<String> queryDBForSolutionLibList(Context context, int i11) {
        HashMap<Integer, Set<String>> map = mFeatureLibListCache;
        if (map.containsKey(Integer.valueOf(i11))) {
            return map.get(Integer.valueOf(i11));
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            Cursor cursorQuery = context.getContentResolver().query(IGPPDBInterface.FEATURE_SUPPORT_TABLE_URI, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0 && cursorQuery.moveToFirst()) {
                        do {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(IGPPDBInterface.IFeatureSupportColumns.FIELD_FEATURE_NAME));
                            String string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(IGPPDBInterface.IFeatureSupportColumns.FIELD_FEATURE_SOLUTION_LIB_LIST));
                            Set<String> set = (Set) new C13107k().m22572e(string2, new C5130a<Set<String>>() { // from class: com.samsung.android.sdk.globalpostprocmgr.GPPServiceDBUtil.3
                            }.getType());
                            Log.m8545d(TAG, string + ": " + string2, new Object[0]);
                            Map<String, Integer> map2 = FEATURE_NAME_TO_ID_MAP;
                            if (map2.containsKey(string)) {
                                mFeatureLibListCache.put(map2.get(string), set);
                            }
                        } while (cursorQuery.moveToNext());
                        Log.m8545d(TAG, "queryDBForFeatureParamList: Loaded DB in " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms", new Object[0]);
                        cursorQuery.close();
                        return mFeatureLibListCache.get(Integer.valueOf(i11));
                    }
                } catch (Throwable th2) {
                    if (cursorQuery == null) {
                        throw th2;
                    }
                    try {
                        cursorQuery.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                    return mFeatureLibListCache.get(Integer.valueOf(i11));
                }
            }
            Log.m8546e(TAG, "Cursor is Empty", new Object[0]);
            Set<String> set2 = Collections.EMPTY_SET;
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return set2;
        } catch (Exception e2) {
            Log.m8546e(TAG, "queryDBForFeatureParamList Exception: " + e2.getLocalizedMessage(), new Object[0]);
        }
    }
}
