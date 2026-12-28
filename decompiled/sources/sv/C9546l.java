package sv;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC6405j;
import p295lx.C7018v;
import p489uw.C10470c;

/* JADX INFO: renamed from: sv.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C9546l implements InterfaceC9542h {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9542h f39184a;

    /* JADX INFO: renamed from: b */
    public final C7018v f39185b;

    public C9546l(InterfaceC9542h interfaceC9542h, C7018v c7018v) {
        this.f39184a = interfaceC9542h;
        this.f39185b = c7018v;
    }

    @Override // sv.InterfaceC9542h
    public final boolean isEmpty() {
        InterfaceC9542h interfaceC9542h = this.f39184a;
        if ((interfaceC9542h instanceof Collection) && ((Collection) interfaceC9542h).isEmpty()) {
            return false;
        }
        Iterator it = interfaceC9542h.iterator();
        while (it.hasNext()) {
            C10470c c10470cMo12356a = ((InterfaceC9536b) it.next()).mo12356a();
            if (c10470cMo12356a != null && ((Boolean) this.f39185b.invoke(c10470cMo12356a)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.f39184a) {
            C10470c c10470cMo12356a = ((InterfaceC9536b) obj).mo12356a();
            if (c10470cMo12356a != null && ((Boolean) this.f39185b.invoke(c10470cMo12356a)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList.iterator();
    }

    @Override // sv.InterfaceC9542h
    /* JADX INFO: renamed from: n */
    public final boolean mo13018n(C10470c fqName) {
        AbstractC6405j.m14278f(fqName, "fqName");
        if (((Boolean) this.f39185b.invoke(fqName)).booleanValue()) {
            return this.f39184a.mo13018n(fqName);
        }
        return false;
    }

    @Override // sv.InterfaceC9542h
    /* JADX INFO: renamed from: u */
    public final InterfaceC9536b mo13019u(C10470c fqName) {
        AbstractC6405j.m14278f(fqName, "fqName");
        if (((Boolean) this.f39185b.invoke(fqName)).booleanValue()) {
            return this.f39184a.mo13019u(fqName);
        }
        return null;
    }
}
