package p522w9;

import android.content.Context;
import android.graphics.Typeface;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import p545x9.AbstractC11782k8;

/* JADX INFO: renamed from: w9.bd */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10982bd {
    /* JADX INFO: renamed from: a */
    public static Typeface m20342a(Context context) {
        String string = Settings.System.getString(context.getContentResolver(), "theme_font_clock");
        if (string != null) {
            try {
                if (!TextUtils.isEmpty(string) && AbstractC11782k8.m21089a(context)) {
                    return Typeface.createFromFile(string);
                }
            } catch (Exception unused) {
                Log.e("SeslPickerBasicUtils", "Open Theme Font not found");
            }
        }
        return null;
    }
}
