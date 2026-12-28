package p081d2;

import androidx.lifecycle.AbstractC0557q;
import androidx.lifecycle.EnumC0553o;
import androidx.lifecycle.InterfaceC0567v;
import androidx.lifecycle.LifecycleOwner;
import com.samsung.android.app.smartcapture.R;
import kotlin.jvm.functions.Function2;
import p077ct.C3542c;
import p450t0.C9675s;
import p450t0.InterfaceC9666p;

/* JADX INFO: renamed from: d2.s2 */
/* JADX INFO: loaded from: classes.dex */
public final class C3797s2 implements InterfaceC9666p, InterfaceC0567v {

    /* JADX INFO: renamed from: a */
    public final C3790r f20260a;

    /* JADX INFO: renamed from: b */
    public final C9675s f20261b;

    /* JADX INFO: renamed from: c */
    public boolean f20262c;

    /* JADX INFO: renamed from: d */
    public AbstractC0557q f20263d;

    /* JADX INFO: renamed from: e */
    public Function2 f20264e = AbstractC3732c1.f19932a;

    public C3797s2(C3790r c3790r, C9675s c9675s) {
        this.f20260a = c3790r;
        this.f20261b = c9675s;
    }

    /* JADX INFO: renamed from: a */
    public final void m11150a() {
        if (!this.f20262c) {
            this.f20262c = true;
            this.f20260a.getView().setTag(R.id.wrapped_composition_tag, null);
            AbstractC0557q abstractC0557q = this.f20263d;
            if (abstractC0557q != null) {
                abstractC0557q.mo1513b(this);
            }
        }
        this.f20261b.m18951l();
    }

    /* JADX INFO: renamed from: b */
    public final void m11151b(Function2 function2) {
        this.f20260a.setOnViewTreeOwnersAvailable(new C3542c(9, this, function2));
    }

    @Override // androidx.lifecycle.InterfaceC0567v
    /* JADX INFO: renamed from: e */
    public final void mo1258e(LifecycleOwner lifecycleOwner, EnumC0553o enumC0553o) {
        if (enumC0553o == EnumC0553o.ON_DESTROY) {
            m11150a();
        } else {
            if (enumC0553o != EnumC0553o.ON_CREATE || this.f20262c) {
                return;
            }
            m11151b(this.f20264e);
        }
    }
}
