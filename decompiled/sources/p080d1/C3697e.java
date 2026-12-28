package p080d1;

import java.util.Arrays;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p600z.C12958y;

/* JADX INFO: renamed from: d1.e */
/* JADX INFO: loaded from: classes.dex */
public final class C3697e extends C3695d {

    /* JADX INFO: renamed from: o */
    public final C3695d f19814o;

    /* JADX INFO: renamed from: p */
    public boolean f19815p;

    public C3697e(int i11, C3707m c3707m, Function1 function1, Function1 function2, C3695d c3695d) {
        super(i11, c3707m, function1, function2);
        this.f19814o = c3695d;
        c3695d.mo10922k();
    }

    @Override // p080d1.C3695d, p080d1.AbstractC3702h
    /* JADX INFO: renamed from: c */
    public final void mo10921c() {
        if (this.f19832c) {
            return;
        }
        super.mo10921c();
        if (this.f19815p) {
            return;
        }
        this.f19815p = true;
        this.f19814o.mo10923l();
    }

    @Override // p080d1.C3695d
    /* JADX INFO: renamed from: v */
    public final AbstractC3715u mo10926v() {
        C3695d c3695d = this.f19814o;
        if (c3695d.f19809m || c3695d.f19832c) {
            return new C3703i();
        }
        C12958y c12958y = this.f19804h;
        int i11 = this.f19831b;
        HashMap mapM10962c = c12958y != null ? AbstractC3709o.m10962c(c3695d, this, c3695d.mo10944e()) : null;
        Object obj = AbstractC3709o.f19855b;
        synchronized (obj) {
            try {
                AbstractC3709o.m10963d(this);
                if (c12958y == null || c12958y.f47930d == 0) {
                    m10949a();
                } else {
                    AbstractC3715u abstractC3715uM10939y = m10939y(this.f19814o.mo10943d(), mapM10962c, this.f19814o.mo10944e());
                    if (!abstractC3715uM10939y.equals(C3704j.f19834b)) {
                        return abstractC3715uM10939y;
                    }
                    C12958y c12958yMo10937w = this.f19814o.mo10937w();
                    if (c12958yMo10937w != null) {
                        c12958yMo10937w.m22503i(c12958y);
                    } else {
                        this.f19814o.mo10927A(c12958y);
                        this.f19804h = null;
                    }
                }
                if (this.f19814o.mo10943d() < i11) {
                    this.f19814o.m10936u();
                }
                C3695d c3695d2 = this.f19814o;
                c3695d2.mo10946r(c3695d2.mo10944e().m10956f(i11).m10955e(this.f19806j));
                this.f19814o.m10940z(i11);
                C3695d c3695d3 = this.f19814o;
                int i12 = this.f19833d;
                this.f19833d = -1;
                if (i12 >= 0) {
                    int[] iArr = c3695d3.f19807k;
                    AbstractC6405j.m14278f(iArr, "<this>");
                    int length = iArr.length;
                    int[] iArrCopyOf = Arrays.copyOf(iArr, length + 1);
                    iArrCopyOf[length] = i12;
                    c3695d3.f19807k = iArrCopyOf;
                } else {
                    c3695d3.getClass();
                }
                C3695d c3695d4 = this.f19814o;
                C3707m c3707m = this.f19806j;
                c3695d4.getClass();
                synchronized (obj) {
                    c3695d4.f19806j = c3695d4.f19806j.m10958j(c3707m);
                    C3695d c3695d5 = this.f19814o;
                    int[] iArr2 = this.f19807k;
                    c3695d5.getClass();
                    if (iArr2.length != 0) {
                        int[] iArr3 = c3695d5.f19807k;
                        if (iArr3.length != 0) {
                            int length2 = iArr3.length;
                            int length3 = iArr2.length;
                            int[] iArrCopyOf2 = Arrays.copyOf(iArr3, length2 + length3);
                            System.arraycopy(iArr2, 0, iArrCopyOf2, length2, length3);
                            AbstractC6405j.m14275c(iArrCopyOf2);
                            iArr2 = iArrCopyOf2;
                        }
                        c3695d5.f19807k = iArr2;
                    }
                }
                this.f19809m = true;
                if (!this.f19815p) {
                    this.f19815p = true;
                    this.f19814o.mo10923l();
                }
                return C3704j.f19834b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
