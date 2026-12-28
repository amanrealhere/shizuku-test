package p143f9;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import fj.RunnableC4750h;
import java.lang.ref.WeakReference;
import p012ab.RunnableC0209u;
import p088d9.C3973c;
import p172g9.AbstractC5116s;

/* JADX INFO: renamed from: f9.k */
/* JADX INFO: loaded from: classes.dex */
public final class C4678k {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f22891a;

    /* JADX INFO: renamed from: b */
    public Object f22892b;

    /* JADX INFO: renamed from: c */
    public boolean f22893c;

    /* JADX INFO: renamed from: d */
    public int f22894d;

    /* JADX INFO: renamed from: e */
    public Object f22895e;

    public /* synthetic */ C4678k(int i11) {
        this.f22891a = i11;
    }

    /* JADX INFO: renamed from: a */
    public C4678k m12126a() {
        AbstractC5116s.m12591a("execute parameter required", ((InterfaceC4677j) this.f22895e) != null);
        return new C4678k(this, (C3973c[]) this.f22892b, this.f22893c, this.f22894d);
    }

    /* JADX INFO: renamed from: b */
    public void m12127b(int i11) {
        switch (this.f22891a) {
            case 2:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f22892b;
                WeakReference weakReference = sideSheetBehavior.f7159h2;
                if (weakReference != null && weakReference.get() != null) {
                    this.f22894d = i11;
                    if (!this.f22893c) {
                        ((View) sideSheetBehavior.f7159h2.get()).postOnAnimation((RunnableC4750h) this.f22895e);
                        this.f22893c = true;
                    }
                    break;
                }
                break;
            default:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f22892b;
                WeakReference weakReference2 = bottomSheetBehavior.f7045O2;
                if (weakReference2 != null && weakReference2.get() != null) {
                    this.f22894d = i11;
                    if (!this.f22893c) {
                        ((View) bottomSheetBehavior.f7045O2.get()).postOnAnimation((RunnableC0209u) this.f22895e);
                        this.f22893c = true;
                    }
                    break;
                }
                break;
        }
    }

    public C4678k(C4678k c4678k, C3973c[] c3973cArr, boolean z9, int i11) {
        this.f22891a = 1;
        this.f22895e = c4678k;
        this.f22892b = c3973cArr;
        boolean z11 = false;
        if (c3973cArr != null && z9) {
            z11 = true;
        }
        this.f22893c = z11;
        this.f22894d = i11;
    }

    public C4678k(SideSheetBehavior sideSheetBehavior) {
        this.f22891a = 2;
        this.f22892b = sideSheetBehavior;
        this.f22895e = new RunnableC4750h(5, this);
    }

    public C4678k(BottomSheetBehavior bottomSheetBehavior) {
        this.f22891a = 3;
        this.f22892b = bottomSheetBehavior;
        this.f22895e = new RunnableC0209u(17, this);
    }
}
