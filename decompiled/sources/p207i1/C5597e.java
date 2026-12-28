package p207i1;

import android.view.DragEvent;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6415t;
import p040c0.C1265a;
import p042c2.AbstractC1426f;
import p042c2.InterfaceC1415b2;
import p042c2.InterfaceC1447m;
import p135f1.AbstractC4518k;
import p403qr.C8642l;
import p522w9.AbstractC11093ha;
import p522w9.AbstractC11247pd;

/* JADX INFO: renamed from: i1.e */
/* JADX INFO: loaded from: classes.dex */
public final class C5597e extends AbstractC4518k implements InterfaceC1415b2, InterfaceC1447m {

    /* JADX INFO: renamed from: Z */
    public C5597e f25550Z;

    @Override // p042c2.InterfaceC1415b2
    /* JADX INFO: renamed from: g */
    public final Object mo3081g() {
        return C5595c.f25548a;
    }

    @Override // p135f1.AbstractC4518k
    /* JADX INFO: renamed from: o0 */
    public final void mo3098o0() {
        this.f25550Z = null;
    }

    /* JADX INFO: renamed from: v0 */
    public final boolean m13105v0(C8642l c8642l) {
        C5597e c5597e = this.f25550Z;
        if (c5597e == null) {
            return false;
        }
        return c5597e.m13105v0(c8642l);
    }

    /* JADX INFO: renamed from: w0 */
    public final void m13106w0(C8642l c8642l) {
        C5597e c5597e = this.f25550Z;
        if (c5597e != null) {
            c5597e.m13106w0(c8642l);
        }
    }

    /* JADX INFO: renamed from: x0 */
    public final void m13107x0(C8642l c8642l) {
        C5597e c5597e = this.f25550Z;
        if (c5597e != null) {
            c5597e.m13107x0(c8642l);
        }
        this.f25550Z = null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0023  */
    /* JADX INFO: renamed from: y0 */
    public final void m13108y0(C8642l c8642l) {
        InterfaceC1415b2 interfaceC1415b2;
        C5597e c5597e;
        C5597e c5597e2 = this.f25550Z;
        if (c5597e2 != null) {
            DragEvent dragEvent = (DragEvent) c8642l.f36396b;
            if (AbstractC11093ha.m20397a(c5597e2, AbstractC11247pd.m20526a(dragEvent.getX(), dragEvent.getY()))) {
                c5597e = c5597e2;
            } else {
                if (this.f22174a.f22173Y) {
                    C6415t c6415t = new C6415t();
                    AbstractC1426f.m3139x(this, new C1265a(c6415t, this, c8642l, 6));
                    interfaceC1415b2 = (InterfaceC1415b2) c6415t.f28155a;
                } else {
                    interfaceC1415b2 = null;
                }
                c5597e = (C5597e) interfaceC1415b2;
            }
        } else {
            if (this.f22174a.f22173Y) {
                interfaceC1415b2 = null;
            } else {
                C6415t c6415t2 = new C6415t();
                AbstractC1426f.m3139x(this, new C1265a(c6415t2, this, c8642l, 6));
                interfaceC1415b2 = (InterfaceC1415b2) c6415t2.f28155a;
            }
            c5597e = (C5597e) interfaceC1415b2;
        }
        if (c5597e != null && c5597e2 == null) {
            c5597e.m13106w0(c8642l);
            c5597e.m13108y0(c8642l);
        } else if (c5597e == null && c5597e2 != null) {
            c5597e2.m13107x0(c8642l);
        } else if (!AbstractC6405j.m14274b(c5597e, c5597e2)) {
            if (c5597e != null) {
                c5597e.m13106w0(c8642l);
                c5597e.m13108y0(c8642l);
            }
            if (c5597e2 != null) {
                c5597e2.m13107x0(c8642l);
            }
        } else if (c5597e != null) {
            c5597e.m13108y0(c8642l);
        }
        this.f25550Z = c5597e;
    }

    /* JADX INFO: renamed from: z0 */
    public final void m13109z0(C8642l c8642l) {
        C5597e c5597e = this.f25550Z;
        if (c5597e != null) {
            c5597e.m13109z0(c8642l);
        }
    }
}
