package com.samsung.android.p064ia.support;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.SemSystemProperties;
import android.util.Log;
import com.arcsoft.libarccommon.utils.ArcCommonLog;

/* JADX INFO: loaded from: classes.dex */
public class IssueTrackerChecker {
    private static final String AUTHORITY = "issuetracker_provider";
    private static final String RO_BUILD_TYPE = "ro.build.type";
    private static final String TAG = "IA_HELPER";
    private static final String URI_PATH = "ai_subject";

    public static boolean isUtMode(Context context) {
        if (!SemSystemProperties.get(RO_BUILD_TYPE, "").equalsIgnoreCase("user")) {
            return true;
        }
        try {
            Cursor cursorQuery = context.getContentResolver().query(new Uri.Builder().scheme("content").authority(AUTHORITY).appendEncodedPath(URI_PATH).build(), null, null, null, null);
            if (cursorQuery != null) {
                cursorQuery.moveToFirst();
                try {
                    String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("useMode"));
                    int i11 = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("aiSubject"));
                    Log.d(TAG, "isUtMode: " + string + ArcCommonLog.TAG_COMMA + i11);
                    return "UT".equals(string) && i11 == 1;
                } catch (IllegalArgumentException e2) {
                    Log.e(TAG, "isUtMode:", e2);
                    cursorQuery.close();
                }
            }
        } catch (Exception e11) {
            Log.e(TAG, "isUtMode:", e11);
        }
        return false;
    }
}
