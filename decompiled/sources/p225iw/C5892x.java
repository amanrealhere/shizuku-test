package p225iw;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6415t;
import p158fw.C4902h;
import p201hw.C5480a;
import p271kx.C6448h;
import p271kx.C6452l;
import p271kx.InterfaceC6456p;
import p432rv.InterfaceC9212m0;
import p564xv.C12128u;

/* JADX INFO: renamed from: iw.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C5892x implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f26473a;

    /* JADX INFO: renamed from: b */
    public final AbstractC5864a0 f26474b;

    /* JADX INFO: renamed from: c */
    public final C12128u f26475c;

    /* JADX INFO: renamed from: d */
    public final C6415t f26476d;

    public /* synthetic */ C5892x(AbstractC5864a0 abstractC5864a0, C12128u c12128u, C6415t c6415t, int i11) {
        this.f26473a = i11;
        this.f26474b = abstractC5864a0;
        this.f26475c = c12128u;
        this.f26476d = c6415t;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f26473a) {
            case 0:
                AbstractC5864a0 abstractC5864a0 = this.f26474b;
                InterfaceC6456p interfaceC6456p = ((C5480a) abstractC5864a0.f26373b.f3519b).f25230a;
                C5892x c5892x = new C5892x(abstractC5864a0, this.f26475c, this.f26476d, 1);
                C6452l c6452l = (C6452l) interfaceC6456p;
                c6452l.getClass();
                return new C6448h(c6452l, c5892x);
            default:
                C4902h c4902h = ((C5480a) this.f26474b.f26373b.f3519b).f25237h;
                InterfaceC9212m0 descriptor = (InterfaceC9212m0) this.f26476d.f28155a;
                c4902h.getClass();
                C12128u field = this.f26475c;
                AbstractC6405j.m14278f(field, "field");
                AbstractC6405j.m14278f(descriptor, "descriptor");
                return null;
        }
    }
}
