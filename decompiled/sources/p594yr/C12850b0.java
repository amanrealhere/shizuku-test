package p594yr;

import androidx.fragment.app.C0468m0;
import com.google.protobuf.EnumC1814f0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import p403qr.AbstractC8652o0;
import p403qr.C8646m0;
import p430rr.C8977a4;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: yr.b0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C12850b0 extends AbstractC8652o0 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f47554a;

    /* JADX INFO: renamed from: b */
    public final AtomicInteger f47555b;

    /* JADX INFO: renamed from: c */
    public final int f47556c;

    public C12850b0(ArrayList arrayList, AtomicInteger atomicInteger) {
        AbstractC12580pf.m22108e(!arrayList.isEmpty(), "empty list");
        this.f47554a = arrayList;
        AbstractC12580pf.m22112i(atomicInteger, "index");
        this.f47555b = atomicInteger;
        Iterator it = arrayList.iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += ((AbstractC8652o0) it.next()).hashCode();
        }
        this.f47556c = iHashCode;
    }

    @Override // p403qr.AbstractC8652o0
    /* JADX INFO: renamed from: a */
    public final C8646m0 mo17808a(C8977a4 c8977a4) {
        int andIncrement = this.f47555b.getAndIncrement() & EnumC1814f0.EDITION_MAX_VALUE;
        ArrayList arrayList = this.f47554a;
        return ((AbstractC8652o0) arrayList.get(andIncrement % arrayList.size())).mo17808a(c8977a4);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C12850b0)) {
            return false;
        }
        C12850b0 c12850b0 = (C12850b0) obj;
        ArrayList arrayList = c12850b0.f47554a;
        if (c12850b0 == this) {
            return true;
        }
        if (this.f47556c != c12850b0.f47556c || this.f47555b != c12850b0.f47555b) {
            return false;
        }
        ArrayList arrayList2 = this.f47554a;
        return arrayList2.size() == arrayList.size() && new HashSet(arrayList2).containsAll(arrayList);
    }

    public final int hashCode() {
        return this.f47556c;
    }

    public final String toString() {
        C0468m0 c0468m0 = new C0468m0(C12850b0.class.getSimpleName());
        c0468m0.m1372j(this.f47554a, "subchannelPickers");
        return c0468m0.toString();
    }
}
