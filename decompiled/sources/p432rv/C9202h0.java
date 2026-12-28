package p432rv;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p488uv.AbstractC10426b0;
import p489uw.C10470c;
import p534wx.AbstractC11564l;

/* JADX INFO: renamed from: rv.h0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9202h0 implements InterfaceC9204i0 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f38073a;

    public C9202h0(ArrayList arrayList) {
        this.f38073a = arrayList;
    }

    @Override // p432rv.InterfaceC9204i0
    /* JADX INFO: renamed from: a */
    public final void mo13020a(C10470c fqName, ArrayList arrayList) {
        AbstractC6405j.m14278f(fqName, "fqName");
        for (Object obj : this.f38073a) {
            if (AbstractC6405j.m14274b(((AbstractC10426b0) ((InterfaceC9197f0) obj)).f41696f, fqName)) {
                arrayList.add(obj);
            }
        }
    }

    @Override // p432rv.InterfaceC9204i0
    /* JADX INFO: renamed from: b */
    public final boolean mo13021b(C10470c fqName) {
        AbstractC6405j.m14278f(fqName, "fqName");
        ArrayList arrayList = this.f38073a;
        if (arrayList.isEmpty()) {
            return true;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (AbstractC6405j.m14274b(((AbstractC10426b0) ((InterfaceC9197f0) it.next())).f41696f, fqName)) {
                return false;
            }
        }
        return true;
    }

    @Override // p432rv.InterfaceC9204i0
    /* JADX INFO: renamed from: i */
    public final Collection mo13023i(C10470c fqName, Function1 function1) {
        AbstractC6405j.m14278f(fqName, "fqName");
        return AbstractC11564l.m20819l(AbstractC11564l.m20811d(AbstractC11564l.m20817j(AbstractC7332o.m15765x(this.f38073a), C9221r.f38100c), new C9200g0(fqName, 0)));
    }
}
