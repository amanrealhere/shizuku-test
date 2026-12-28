package com.samsung.android.app.smartcapture.baseutil.captureplugin;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.util.Log;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/captureplugin/CapturePluginProvider;", "Landroid/content/ContentProvider;", "<init>", "()V", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CapturePluginProvider extends ContentProvider {

    /* JADX INFO: renamed from: a */
    public final String f12887a = "CapturePluginProvider";

    @Override // android.content.ContentProvider
    public final int delete(Uri p3, String str, String[] strArr) {
        AbstractC6405j.m14278f(p3, "p0");
        return 0;
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri p3) {
        AbstractC6405j.m14278f(p3, "p0");
        return null;
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri p3, ContentValues contentValues) {
        AbstractC6405j.m14278f(p3, "p0");
        return null;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        String string;
        AbstractC6405j.m14278f(uri, "uri");
        MatrixCursor matrixCursor = new MatrixCursor(new String[]{"key", "type", "value"});
        if (strArr2 != null) {
            for (String str3 : strArr2) {
                if (AbstractC6405j.m14274b(str3, "request_all_data")) {
                    Context context = getContext();
                    SharedPreferences sharedPreferences = context != null ? context.getSharedPreferences("preferences_capture_plugin", 0) : null;
                    CapturePluginConstants.f12883a.getClass();
                    for (Map.Entry entry : CapturePluginConstants.f12884b.entrySet()) {
                        String str4 = (String) entry.getKey();
                        Pair pair = (Pair) entry.getValue();
                        Object obj = pair.f28131a;
                        Object obj2 = pair.f28132b;
                        String str5 = (String) obj;
                        int iHashCode = str5.hashCode();
                        if (iHashCode != -1808118735) {
                            if (iHashCode != 73679) {
                                if (iHashCode == 1729365000 && str5.equals("Boolean")) {
                                    matrixCursor.addRow(new String[]{str4, "Boolean", String.valueOf(sharedPreferences != null ? Boolean.valueOf(sharedPreferences.getBoolean(str4, Boolean.parseBoolean((String) obj2))) : null)});
                                }
                            } else if (str5.equals("Int")) {
                                matrixCursor.addRow(new String[]{str4, "Int", String.valueOf(sharedPreferences != null ? Integer.valueOf(sharedPreferences.getInt(str4, Integer.parseInt((String) obj2))) : null)});
                            }
                        } else if (str5.equals("String") && sharedPreferences != null && (string = sharedPreferences.getString(str4, (String) obj2)) != null) {
                            matrixCursor.addRow(new String[]{str4, "String", string});
                        }
                    }
                }
            }
        }
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        String string;
        Set<String> setKeySet;
        AbstractC6405j.m14278f(uri, "uri");
        if (strArr != null) {
            string = Arrays.toString(strArr);
            AbstractC6405j.m14277e(string, "toString(...)");
        } else {
            string = null;
        }
        String str2 = "update: " + uri + ArcCommonLog.TAG_COMMA + contentValues + ArcCommonLog.TAG_COMMA + str + ArcCommonLog.TAG_COMMA + string;
        String str3 = this.f12887a;
        Log.i(str3, str2);
        Context context = getContext();
        SharedPreferences sharedPreferences = context != null ? context.getSharedPreferences("preferences_capture_plugin", 0) : null;
        SharedPreferences.Editor editorEdit = sharedPreferences != null ? sharedPreferences.edit() : null;
        if (contentValues != null && (setKeySet = contentValues.keySet()) != null) {
            for (String str4 : setKeySet) {
                CapturePluginConstants.f12883a.getClass();
                if (CapturePluginConstants.f12884b.containsKey(str4)) {
                    Object obj = contentValues.get(str4);
                    if (obj instanceof Boolean) {
                        if (editorEdit != null) {
                            editorEdit.putBoolean(str4, ((Boolean) obj).booleanValue());
                        }
                    } else if (obj instanceof Integer) {
                        if (editorEdit != null) {
                            editorEdit.putInt(str4, ((Number) obj).intValue());
                        }
                    } else if (!(obj instanceof String)) {
                        Log.e(str3, "Wrong type. key : " + str4 + ArcCommonLog.TAG_COMMA + obj);
                    } else if (editorEdit != null) {
                        editorEdit.putString(str4, (String) obj);
                    }
                } else {
                    Log.e(str3, "Wrong key : " + str4);
                }
            }
        }
        if (editorEdit == null) {
            return 1;
        }
        editorEdit.apply();
        return 1;
    }
}
