package p078d;

import kotlin.Unit;
import p081d2.C3744f1;
import p133f.C4451h;
import p206i0.C5547b0;
import p206i0.C5576q;
import p206i0.C5583x;
import p450t0.InterfaceC9626c0;
import p572y2.DialogC12256m;

/* JADX INFO: renamed from: d.b */
/* JADX INFO: loaded from: classes.dex */
public final class C3619b implements InterfaceC9626c0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19558a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f19559b;

    public /* synthetic */ C3619b(int i11, Object obj) {
        this.f19558a = i11;
        this.f19559b = obj;
    }

    @Override // p450t0.InterfaceC9626c0
    public final void dispose() {
        Unit unit;
        switch (this.f19558a) {
            case 0:
                C4451h c4451h = ((C3618a) this.f19559b).f19557a;
                if (c4451h != null) {
                    c4451h.m11866b();
                    unit = Unit.f28134a;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    throw new IllegalStateException("Launcher has not been initialized");
                }
                return;
            case 1:
                ((C3744f1) this.f19559b).f20026a.invoke();
                return;
            case 2:
                ((C5576q) this.f19559b).f25506d = null;
                return;
            case 3:
                ((C5547b0) this.f19559b).f25433c = null;
                return;
            case 4:
                C5583x c5583x = (C5583x) this.f19559b;
                int iM18965d = c5583x.f25530d.m18965d();
                for (int i11 = 0; i11 < iM18965d; i11++) {
                    c5583x.m13103b();
                }
                return;
            default:
                DialogC12256m dialogC12256m = (DialogC12256m) this.f19559b;
                dialogC12256m.dismiss();
                dialogC12256m.f46470d.m11009c();
                return;
        }
    }
}
