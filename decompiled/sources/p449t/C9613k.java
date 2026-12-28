package p449t;

import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Iterator;
import p083d4.C3909s0;
import p083d4.InterfaceC3911t0;

/* JADX INFO: renamed from: t.k */
/* JADX INFO: loaded from: classes.dex */
public final class C9613k {

    /* JADX INFO: renamed from: c */
    public Interpolator f39735c;

    /* JADX INFO: renamed from: d */
    public InterfaceC3911t0 f39736d;

    /* JADX INFO: renamed from: e */
    public boolean f39737e;

    /* JADX INFO: renamed from: b */
    public long f39734b = -1;

    /* JADX INFO: renamed from: f */
    public final C9612j f39738f = new C9612j(this);

    /* JADX INFO: renamed from: a */
    public final ArrayList f39733a = new ArrayList();

    /* JADX INFO: renamed from: a */
    public final void m18731a() {
        if (this.f39737e) {
            Iterator it = this.f39733a.iterator();
            while (it.hasNext()) {
                ((C3909s0) it.next()).m11331b();
            }
            this.f39737e = false;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m18732b() {
        View view;
        if (this.f39737e) {
            return;
        }
        for (C3909s0 c3909s0 : this.f39733a) {
            long j11 = this.f39734b;
            if (j11 >= 0) {
                c3909s0.m11332c(j11);
            }
            Interpolator interpolator = this.f39735c;
            if (interpolator != null && (view = (View) c3909s0.f20487a.get()) != null) {
                view.animate().setInterpolator(interpolator);
            }
            if (this.f39736d != null) {
                c3909s0.m11333d(this.f39738f);
            }
            View view2 = (View) c3909s0.f20487a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.f39737e = true;
    }
}
