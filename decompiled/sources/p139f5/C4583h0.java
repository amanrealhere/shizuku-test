package p139f5;

import ac.AbstractC0220f;
import ac.C0231q;
import android.os.Looper;
import android.view.View;
import android.view.ViewParent;
import ca.AbstractC1611i;
import ca.C1612j;
import ca.C1615m;
import ca.ExecutorC1614l;
import ca.InterfaceC1605c;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.samsung.android.app.smartcapture.solution.solutionadapter.barcode.MlKitBarcodeExtractor;
import com.sec.spac.core.data.local.p075db.dao.C3361v;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import p004a3.AbstractC0073a;
import p084d5.AbstractC3927a;
import p111e4.InterfaceC4189o;
import p156fu.C4887a;
import p191hb.C5374f;
import p234j5.C6099a;
import p393qd.C8570b;
import p477ud.C10373a;
import p545x9.AbstractC11852q6;
import td.C9788c;

/* JADX INFO: renamed from: f5.h0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4583h0 implements InterfaceC4589k0, InterfaceC4189o {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f22567a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f22568b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f22569c;

    public /* synthetic */ C4583h0(int i11, int i12, Object obj) {
        this.f22567a = i12;
        this.f22569c = obj;
        this.f22568b = i11;
    }

    /* JADX INFO: renamed from: a */
    public void m12022a(C4887a c4887a) {
        C10373a c10373a = (C10373a) this.f22569c;
        int i11 = MlKitBarcodeExtractor.f16973b;
        C9788c c9788cM21169a = AbstractC11852q6.m21169a(new C8570b());
        C1615m c1615mM20082d = c9788cM21169a.m20082d(c10373a);
        C5374f c5374f = new C5374f(c9788cM21169a, c10373a.f41545b, c10373a.f41546c);
        c1615mM20082d.getClass();
        ExecutorC1614l executorC1614l = AbstractC1611i.f6536a;
        C1615m c1615m = new C1615m();
        c1615mM20082d.f6546b.m13933m(new C1612j(executorC1614l, c5374f, c1615m));
        c1615mM20082d.m3467l();
        c1615m.m3457b(executorC1614l, new C6099a(25, new C3361v(this.f22568b, c4887a)));
        c1615m.m3456a(executorC1614l, new C6099a(26, c4887a));
        c1615m.f6546b.m13933m(new C1612j((Executor) executorC1614l, (InterfaceC1605c) new C6099a(27, c9788cM21169a)));
        c1615m.m3467l();
    }

    @Override // p139f5.InterfaceC4589k0
    /* JADX INFO: renamed from: d */
    public void mo573d(C4610v c4610v) {
        switch (this.f22567a) {
            case 0:
                AbstractC0220f abstractC0220f = (AbstractC0220f) this.f22569c;
                if (c4610v.mo12064a()) {
                    C0231q c0231q = c4610v.f22710q;
                    c4610v.f22709p = AbstractC0220f.m522s(abstractC0220f);
                    C0231q c0231qM12063i = C4610v.m12063i(abstractC0220f, c4610v.f22708o, c4610v.f22711r, c4610v.f22714u);
                    c4610v.f22710q = c0231qM12063i;
                    Objects.equals(c0231qM12063i, c0231q);
                    C4604s c4604s = c4610v.f22718y;
                    c4604s.getClass();
                    AbstractC3927a.m11354e(Looper.myLooper() == c4604s.f22676d.getLooper());
                    c4604s.f22675c.getClass();
                    c4610v.m12069j(this.f22568b, InterfaceC4600q.m12051b());
                    break;
                }
                break;
            default:
                List list = (List) this.f22569c;
                if (c4610v.mo12064a()) {
                    C0231q c0231q2 = c4610v.f22710q;
                    c4610v.f22708o = AbstractC0220f.m522s(list);
                    C0231q c0231qM12063i2 = C4610v.m12063i(c4610v.f22709p, list, c4610v.f22711r, c4610v.f22714u);
                    c4610v.f22710q = c0231qM12063i2;
                    Objects.equals(c0231qM12063i2, c0231q2);
                    C4604s c4604s2 = c4610v.f22718y;
                    c4604s2.getClass();
                    AbstractC3927a.m11354e(Looper.myLooper() == c4604s2.f22676d.getLooper());
                    c4604s2.f22675c.getClass();
                    c4610v.m12069j(this.f22568b, InterfaceC4600q.m12051b());
                    break;
                }
                break;
        }
    }

    @Override // p111e4.InterfaceC4189o
    /* JADX INFO: renamed from: h */
    public boolean mo312h(View view) {
        SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f22569c;
        int i11 = this.f22568b;
        if (i11 == 1 || i11 == 2) {
            throw new IllegalArgumentException(AbstractC0073a.m167s(new StringBuilder("STATE_"), i11 == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
        }
        WeakReference weakReference = sideSheetBehavior.f7159h2;
        if (weakReference == null || weakReference.get() == null) {
            sideSheetBehavior.m3724t(i11);
            return true;
        }
        View view2 = (View) sideSheetBehavior.f7159h2.get();
        RunnableC4570b0 runnableC4570b0 = new RunnableC4570b0(i11, 4, sideSheetBehavior);
        ViewParent parent = view2.getParent();
        if (parent != null && parent.isLayoutRequested() && view2.isAttachedToWindow()) {
            view2.post(runnableC4570b0);
            return true;
        }
        runnableC4570b0.run();
        return true;
    }

    public /* synthetic */ C4583h0(int i11, C0231q c0231q, int i12) {
        this.f22567a = i12;
        this.f22568b = i11;
        this.f22569c = c0231q;
    }
}
