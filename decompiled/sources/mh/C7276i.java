package mh;

import android.view.View;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.LiveScrollWindow;
import fj.RunnableC4750h;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$BooleanRef;
import p144fa.C4700g;

/* JADX INFO: renamed from: mh.i */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C7276i implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Ref$BooleanRef f30777a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ LiveScrollWindow f30778b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f30779c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Function0 f30780d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ long f30781e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ View f30782f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C4700g f30783s;

    public /* synthetic */ C7276i(Ref$BooleanRef ref$BooleanRef, LiveScrollWindow liveScrollWindow, int i11, Function0 function0, long j11, View view, C4700g c4700g) {
        this.f30777a = ref$BooleanRef;
        this.f30778b = liveScrollWindow;
        this.f30779c = i11;
        this.f30780d = function0;
        this.f30781e = j11;
        this.f30782f = view;
        this.f30783s = c4700g;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i11 = LiveScrollWindow.f11408V;
        Ref$BooleanRef ref$BooleanRef = this.f30777a;
        if (!ref$BooleanRef.f28135a) {
            LiveScrollWindow liveScrollWindow = this.f30778b;
            if (liveScrollWindow.f11410B && liveScrollWindow.f11455z == this.f30779c && !liveScrollWindow.m5843m() && !liveScrollWindow.f11430a.isDestroyed()) {
                ref$BooleanRef.f28135a = true;
                Function0 function0 = this.f30780d;
                if (function0 != null) {
                    function0.invoke();
                }
                long j11 = this.f30781e;
                C4700g c4700g = this.f30783s;
                if (j11 > 0) {
                    this.f30782f.postDelayed(new RunnableC4750h(28, c4700g), j11);
                } else {
                    c4700g.invoke();
                }
            }
        }
        return Unit.f28134a;
    }
}
