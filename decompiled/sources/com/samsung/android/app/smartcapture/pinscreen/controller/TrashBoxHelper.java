package com.samsung.android.app.smartcapture.pinscreen.controller;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.Window;
import com.samsung.android.app.smartcapture.pinscreen.model.PinData;
import com.samsung.android.app.smartcapture.pinscreen.util.PinLogger;
import com.samsung.android.app.smartcapture.pinscreen.util.PinLoggerImpl;
import com.samsung.android.app.smartcapture.pinscreen.view.TrashBoxLayout;
import com.samsung.android.sesl.token.SeslTokenTypography;
import fj.RunnableC4750h;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/controller/TrashBoxHelper;", "Lcom/samsung/android/app/smartcapture/pinscreen/view/TrashBoxLayout$TrashBoxAnimationListener;", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TrashBoxHelper implements TrashBoxLayout.TrashBoxAnimationListener {

    /* JADX INFO: renamed from: a */
    public final Context f13660a;

    /* JADX INFO: renamed from: b */
    public final Window f13661b;

    /* JADX INFO: renamed from: c */
    public final PinData f13662c;

    /* JADX INFO: renamed from: d */
    public final PinLoggerImpl f13663d;

    /* JADX INFO: renamed from: e */
    public TrashBoxLayout f13664e;

    /* JADX INFO: renamed from: f */
    public Rect f13665f;

    /* JADX INFO: renamed from: g */
    public boolean f13666g;

    public TrashBoxHelper(Context context, Window window, PinData pinData) {
        AbstractC6405j.m14278f(context, "context");
        this.f13660a = context;
        this.f13661b = window;
        this.f13662c = pinData;
        PinLogger.f13827a.getClass();
        this.f13663d = PinLogger.Companion.m6994a("TrashBoxHelper");
    }

    /* JADX INFO: renamed from: a */
    public final void m6978a(boolean z9) {
        PinLoggerImpl pinLoggerImpl = this.f13663d;
        if (!z9) {
            pinLoggerImpl.m6514d("TrashBox - disappear", new Object[0]);
            TrashBoxLayout trashBoxLayout = this.f13664e;
            if (trashBoxLayout != null) {
                trashBoxLayout.m7005a(false);
                return;
            } else {
                AbstractC6405j.m14283k("trashBoxLayout");
                throw null;
            }
        }
        pinLoggerImpl.m6514d("TrashBox - putTrash", new Object[0]);
        TrashBoxLayout trashBoxLayout2 = this.f13664e;
        if (trashBoxLayout2 == null) {
            AbstractC6405j.m14283k("trashBoxLayout");
            throw null;
        }
        View view = trashBoxLayout2.f13864a;
        view.animate().cancel();
        view.animate().scaleX(0.8f).setInterpolator(trashBoxLayout2.f13870s).scaleY(0.8f).alpha(0.0f).setDuration(SeslTokenTypography.FontWeight.basic_token_sys_font_weight_400_regular).withLayer().withEndAction(new RunnableC4750h(15, trashBoxLayout2)).start();
    }

    /* JADX INFO: renamed from: b */
    public final void m6979b(boolean z9) {
        TrashBoxLayout trashBoxLayout = new TrashBoxLayout(this.f13660a);
        this.f13664e = trashBoxLayout;
        trashBoxLayout.setAnimationListener(this);
        this.f13665f = new Rect();
        this.f13661b.getDecorView().postDelayed(new RunnableC4750h(2, this), z9 ? 100 : 0);
    }
}
