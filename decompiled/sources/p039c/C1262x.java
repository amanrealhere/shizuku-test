package p039c;

import androidx.lifecycle.AbstractC0557q;
import androidx.lifecycle.EnumC0553o;
import androidx.lifecycle.InterfaceC0567v;
import androidx.lifecycle.LifecycleOwner;
import androidx.room.C0648i0;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: c.x */
/* JADX INFO: loaded from: classes.dex */
public final class C1262x implements InterfaceC0567v, InterfaceC1237b {

    /* JADX INFO: renamed from: a */
    public final AbstractC0557q f5241a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1258t f5242b;

    /* JADX INFO: renamed from: c */
    public C1263y f5243c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C1264z f5244d;

    public C1262x(C1264z c1264z, AbstractC0557q abstractC0557q, AbstractC1258t onBackPressedCallback) {
        AbstractC6405j.m14278f(onBackPressedCallback, "onBackPressedCallback");
        this.f5244d = c1264z;
        this.f5241a = abstractC0557q;
        this.f5242b = onBackPressedCallback;
        abstractC0557q.mo1512a(this);
    }

    @Override // p039c.InterfaceC1237b
    public final void cancel() {
        this.f5241a.mo1513b(this);
        this.f5242b.f5231b.remove(this);
        C1263y c1263y = this.f5243c;
        if (c1263y != null) {
            c1263y.cancel();
        }
        this.f5243c = null;
    }

    @Override // androidx.lifecycle.InterfaceC0567v
    /* JADX INFO: renamed from: e */
    public final void mo1258e(LifecycleOwner lifecycleOwner, EnumC0553o enumC0553o) {
        if (enumC0553o == EnumC0553o.ON_START) {
            AbstractC1258t onBackPressedCallback = this.f5242b;
            AbstractC6405j.m14278f(onBackPressedCallback, "onBackPressedCallback");
            C1264z c1264z = this.f5244d;
            c1264z.f5248b.addLast(onBackPressedCallback);
            C1263y c1263y = new C1263y(c1264z, onBackPressedCallback);
            onBackPressedCallback.f5231b.add(c1263y);
            c1264z.m2992e();
            onBackPressedCallback.f5232c = new C0648i0(0, c1264z, C1264z.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 20);
            this.f5243c = c1263y;
            return;
        }
        if (enumC0553o != EnumC0553o.ON_STOP) {
            if (enumC0553o == EnumC0553o.ON_DESTROY) {
                cancel();
            }
        } else {
            C1263y c1263y2 = this.f5243c;
            if (c1263y2 != null) {
                c1263y2.cancel();
            }
        }
    }
}
