package p163g0;

import android.view.View;
import android.view.WindowInsetsAnimation;
import java.util.List;
import p004a3.C0080h;
import p083d4.AbstractC3915v0;
import p083d4.C3890k1;
import p083d4.C3896m1;
import p083d4.C3919x0;
import p083d4.InterfaceC3894m;
import p522w9.AbstractC11309t0;

/* JADX INFO: renamed from: g0.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC4944b0 extends AbstractC3915v0 implements Runnable, InterfaceC3894m, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: b */
    public final C4942a1 f23454b;

    /* JADX INFO: renamed from: c */
    public boolean f23455c;

    /* JADX INFO: renamed from: d */
    public boolean f23456d;

    /* JADX INFO: renamed from: e */
    public C3896m1 f23457e;

    public RunnableC4944b0(C4942a1 c4942a1) {
        super(!c4942a1.f23450r ? 1 : 0);
        this.f23454b = c4942a1;
    }

    @Override // p083d4.AbstractC3915v0
    /* JADX INFO: renamed from: j */
    public final void mo11342j(C3919x0 c3919x0) {
        this.f23455c = false;
        this.f23456d = false;
        C3896m1 c3896m1 = this.f23457e;
        if (((WindowInsetsAnimation) c3919x0.f20507a.f36396b).getDurationMillis() != 0 && c3896m1 != null) {
            C3890k1 c3890k1 = c3896m1.f20458a;
            C4942a1 c4942a1 = this.f23454b;
            c4942a1.f23449q.m12413f(AbstractC11309t0.m20564a(c3890k1.mo11294f(8)));
            c4942a1.f23448p.m12413f(AbstractC11309t0.m20564a(c3890k1.mo11294f(8)));
            C4942a1.m12380a(c4942a1, c3896m1);
        }
        this.f23457e = null;
    }

    @Override // p083d4.AbstractC3915v0
    /* JADX INFO: renamed from: l */
    public final void mo11343l(C3919x0 c3919x0) {
        this.f23455c = true;
        this.f23456d = true;
    }

    @Override // p083d4.AbstractC3915v0
    /* JADX INFO: renamed from: m */
    public final C3896m1 mo11344m(C3896m1 c3896m1, List list) {
        C4942a1 c4942a1 = this.f23454b;
        C4942a1.m12380a(c4942a1, c3896m1);
        return c4942a1.f23450r ? C3896m1.f20457b : c3896m1;
    }

    @Override // p083d4.AbstractC3915v0
    /* JADX INFO: renamed from: n */
    public final C0080h mo11345n(C3919x0 c3919x0, C0080h c0080h) {
        this.f23455c = false;
        return c0080h;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.requestApplyInsets();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f23455c) {
            this.f23455c = false;
            this.f23456d = false;
            C3896m1 c3896m1 = this.f23457e;
            if (c3896m1 != null) {
                C4942a1 c4942a1 = this.f23454b;
                c4942a1.f23449q.m12413f(AbstractC11309t0.m20564a(c3896m1.f20458a.mo11294f(8)));
                C4942a1.m12380a(c4942a1, c3896m1);
                this.f23457e = null;
            }
        }
    }

    @Override // p083d4.InterfaceC3894m
    /* JADX INFO: renamed from: s */
    public final C3896m1 mo49s(View view, C3896m1 c3896m1) {
        this.f23457e = c3896m1;
        C4942a1 c4942a1 = this.f23454b;
        C4994y0 c4994y0 = c4942a1.f23448p;
        C3890k1 c3890k1 = c3896m1.f20458a;
        c4994y0.m12413f(AbstractC11309t0.m20564a(c3890k1.mo11294f(8)));
        if (!this.f23455c && !this.f23456d) {
            c4942a1.f23449q.m12413f(AbstractC11309t0.m20564a(c3890k1.mo11294f(8)));
            C4942a1.m12380a(c4942a1, c3896m1);
        }
        return c4942a1.f23450r ? C3896m1.f20457b : c3896m1;
    }
}
