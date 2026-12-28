package com.samsung.android.app.sdk.deepsky.textextraction.capsule.viewtable;

import android.content.Context;
import android.content.res.Configuration;
import android.view.ContextThemeWrapper;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¨\u0006\u0003"}, m14256d2 = {"forcedNightContext", "Landroid/content/Context;", "base", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 2, m14258mv = {2, 1, 0}, m14260xi = 48)
public abstract class ViewTableResultViewDialogKt {
    public static final Context forcedNightContext(Context base) {
        AbstractC6405j.m14278f(base, "base");
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(base, 0);
        Configuration configuration = new Configuration();
        configuration.uiMode = 32;
        contextThemeWrapper.applyOverrideConfiguration(configuration);
        contextThemeWrapper.getTheme().setTo(base.getTheme());
        return contextThemeWrapper;
    }
}
