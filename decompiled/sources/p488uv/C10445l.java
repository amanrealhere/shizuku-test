package p488uv;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p432rv.AbstractC9231w;
import p432rv.InterfaceC9204i0;
import p489uw.C10470c;

/* JADX INFO: renamed from: uv.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C10445l implements InterfaceC9204i0 {

    /* JADX INFO: renamed from: a */
    public final List f41769a;

    /* JADX INFO: renamed from: b */
    public final String f41770b;

    public C10445l(List list, String debugName) {
        AbstractC6405j.m14278f(debugName, "debugName");
        this.f41769a = list;
        this.f41770b = debugName;
        list.size();
        AbstractC7332o.m15711A0(list).size();
    }

    @Override // p432rv.InterfaceC9204i0
    /* JADX INFO: renamed from: a */
    public final void mo13020a(C10470c fqName, ArrayList arrayList) {
        AbstractC6405j.m14278f(fqName, "fqName");
        Iterator it = this.f41769a.iterator();
        while (it.hasNext()) {
            AbstractC9231w.m18475b((InterfaceC9204i0) it.next(), fqName, arrayList);
        }
    }

    @Override // p432rv.InterfaceC9204i0
    /* JADX INFO: renamed from: b */
    public final boolean mo13021b(C10470c fqName) {
        AbstractC6405j.m14278f(fqName, "fqName");
        List list = this.f41769a;
        if (list != null && list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!AbstractC9231w.m18481h((InterfaceC9204i0) it.next(), fqName)) {
                return false;
            }
        }
        return true;
    }

    @Override // p432rv.InterfaceC9204i0
    /* JADX INFO: renamed from: i */
    public final Collection mo13023i(C10470c fqName, Function1 function1) {
        AbstractC6405j.m14278f(fqName, "fqName");
        HashSet hashSet = new HashSet();
        Iterator it = this.f41769a.iterator();
        while (it.hasNext()) {
            hashSet.addAll(((InterfaceC9204i0) it.next()).mo13023i(fqName, function1));
        }
        return hashSet;
    }

    public final String toString() {
        return this.f41770b;
    }
}
