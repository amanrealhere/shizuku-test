package com.samsung.android.aidrawing.settings;

import android.content.Context;
import android.content.SharedPreferences;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.common.rune.AiDrawingRune;
import com.samsung.android.app.smartcapture.R;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/settings/AiDrawingSettingsProvider;", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AiDrawingSettingsProvider {

    /* JADX INFO: renamed from: a */
    public final Context f9480a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f9481b;

    /* JADX INFO: renamed from: c */
    public final SharedPreferences f9482c;

    public AiDrawingSettingsProvider(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.f9480a = context;
        Logger.f8663a.getClass();
        this.f9481b = Logger.Companion.m4849a("AiDrawingSettingsProvider");
        this.f9482c = context.getSharedPreferences("ai_drawing", 0);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m5035a() {
        return this.f9482c.getBoolean("PREF_KEY_AI_DRAWING_ENABLED", false);
    }

    /* JADX INFO: renamed from: b */
    public final int m5036b() {
        Context context = this.f9480a;
        String[] stringArray = context.getResources().getStringArray(R.array.image_style_array);
        AbstractC6405j.m14277e(stringArray, "getStringArray(...)");
        return AbstractC7329l.m15667A(context.getResources().getString(R.string.watercolor_painting), stringArray);
    }

    /* JADX INFO: renamed from: c */
    public final int m5037c() {
        int i11 = this.f9482c.getInt("PREF_KEY_IMAGE_STYLE", 0);
        AiDrawingRune.f8676a.getClass();
        boolean z9 = AiDrawingRune.f8678c;
        Context context = this.f9480a;
        if (i11 < (z9 ? context.getResources().getStringArray(R.array.default_style_string_array_cn).length : context.getResources().getStringArray(R.array.default_style_string_array).length)) {
            return i11;
        }
        this.f9481b.m4853d("Current Style Index is over the count. reset to Initial value. 0", new Object[0]);
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public final void m5038d(boolean z9) {
        this.f9482c.edit().putBoolean("PREF_KEY_AI_DRAWING_ENABLED", z9).apply();
    }
}
