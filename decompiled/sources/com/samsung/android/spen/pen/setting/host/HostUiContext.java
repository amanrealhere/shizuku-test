package com.samsung.android.spen.pen.setting.host;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.util.Log;
import com.samsung.android.visual.p074ai.sdkcommon.image.ImageEditorConst;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p449t.C9606d;
import p566xx.AbstractC12165o;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/host/HostUiContext;", "", "<init>", "()V", "TAG", "", "wrap", "Landroid/content/Context;", "context", "settingsThemeName", "settingsThemeResId", "", "resolveActivityOrSelf", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class HostUiContext {
    public static final HostUiContext INSTANCE = new HostUiContext();
    private static final String TAG = "HostUiContext";

    private HostUiContext() {
    }

    private final Context resolveActivityOrSelf(Context context) {
        Context context2 = context;
        while (context2 instanceof ContextWrapper) {
            if (context2 instanceof Activity) {
                return context2;
            }
            Context baseContext = ((ContextWrapper) context2).getBaseContext();
            if (baseContext == null || baseContext == context2) {
                break;
            }
            context2 = baseContext;
        }
        return context2 == null ? context : context2;
    }

    public static /* synthetic */ Context wrap$default(HostUiContext hostUiContext, Context context, String str, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        return hostUiContext.wrap(context, str);
    }

    public final Context wrap(Context context, String settingsThemeName) {
        AbstractC6405j.m14278f(context, "context");
        if (settingsThemeName == null || AbstractC12165o.m21648C(settingsThemeName)) {
            return context;
        }
        Context contextResolveActivityOrSelf = resolveActivityOrSelf(context);
        int identifier = contextResolveActivityOrSelf.getResources().getIdentifier(settingsThemeName, ImageEditorConst.KEY_PARAM_STYLE, contextResolveActivityOrSelf.getPackageName());
        if (identifier != 0) {
            return new C9606d(contextResolveActivityOrSelf, identifier);
        }
        Log.w(TAG, "Settings theme not found: " + settingsThemeName);
        return context;
    }

    public final Context wrap(Context context, int settingsThemeResId) {
        AbstractC6405j.m14278f(context, "context");
        return settingsThemeResId == 0 ? context : new C9606d(resolveActivityOrSelf(context), settingsThemeResId);
    }
}
