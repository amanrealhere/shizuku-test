package com.samsung.android.app.smartcapture.pinscreen.observer;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import android.provider.Settings;
import com.samsung.android.app.smartcapture.pinscreen.util.PinLogger;
import com.samsung.android.app.smartcapture.pinscreen.util.PinLoggerImpl;
import com.samsung.android.app.smartcapture.pinscreen.util.ToastHelper;
import com.samsung.android.app.smartcapture.pinscreen.util.ToastReason;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/observer/FontChangeObserver;", "Landroid/database/ContentObserver;", "", "Companion", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class FontChangeObserver extends ContentObserver {

    /* JADX INFO: renamed from: a */
    public final Context f13787a;

    /* JADX INFO: renamed from: b */
    public final Function0 f13788b;

    /* JADX INFO: renamed from: c */
    public final PinLoggerImpl f13789c;

    /* JADX INFO: renamed from: d */
    public int f13790d;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/observer/FontChangeObserver$Companion;", "", "<init>", "()V", "SETTINGS_FONT_STYLE_URI", "", "SETTINGS_FONT_STYLE_KEY", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FontChangeObserver(Context context, Function0 stopServiceCallback, Handler handler) {
        super(handler);
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(stopServiceCallback, "stopServiceCallback");
        this.f13787a = context;
        this.f13788b = stopServiceCallback;
        PinLogger.f13827a.getClass();
        this.f13789c = PinLogger.Companion.m6994a("FontChangeObserver");
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z9) {
        Context context = this.f13787a;
        int i11 = Settings.Global.getInt(context.getContentResolver(), "flip_font_style", 0);
        if (i11 < 0 || i11 == this.f13790d) {
            return;
        }
        this.f13789c.mo6511c(AbstractC8471a.m17545f(i11, "onChange fontStyleIndex: "), new Object[0]);
        ToastHelper toastHelper = ToastHelper.f13831a;
        ToastReason toastReason = ToastReason.PIN_CLOSED;
        toastHelper.getClass();
        ToastHelper.m7000a(context, toastReason);
        this.f13788b.invoke();
    }
}
