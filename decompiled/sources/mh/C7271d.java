package mh;

import android.view.View;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.LiveScrollWindow;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$BooleanRef;
import p144fa.C4700g;

/* JADX INFO: renamed from: mh.d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C7271d implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ LiveScrollWindow f30764a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f30765b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ View f30766c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Function0 f30767d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ long f30768e;

    public /* synthetic */ C7271d(LiveScrollWindow liveScrollWindow, int i11, View view, Function0 function0, long j11) {
        this.f30764a = liveScrollWindow;
        this.f30765b = i11;
        this.f30766c = view;
        this.f30767d = function0;
        this.f30768e = j11;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        LiveScrollWindow liveScrollWindow = this.f30764a;
        int i11 = this.f30765b;
        View view = this.f30766c;
        Function0 function0 = this.f30767d;
        long j11 = this.f30768e;
        if (liveScrollWindow.f11452w && liveScrollWindow.f11455z == i11 && !liveScrollWindow.m5843m() && !liveScrollWindow.f11430a.isDestroyed()) {
            liveScrollWindow.f11452w = false;
            liveScrollWindow.m5855z();
            liveScrollWindow.m5846p();
            liveScrollWindow.f11409A = !view.hasWindowFocus();
            liveScrollWindow.m5853x(true);
            liveScrollWindow.f11410B = true;
            C7276i c7276i = new C7276i(new Ref$BooleanRef(), liveScrollWindow, i11, function0, j11, view, new C4700g(liveScrollWindow, i11, view, 2));
            if (function0 == null || !view.isHardwareAccelerated()) {
                c7276i.invoke();
            } else {
                view.getViewTreeObserver().registerFrameCommitCallback(new RunnableC7270c(view, c7276i, 1));
                view.invalidate();
                view.postDelayed(new RunnableC7268a(c7276i, 0), 1500L);
            }
        }
        return Unit.f28134a;
    }
}
