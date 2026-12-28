package p355os;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import p566xx.AbstractC12171u;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: os.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C7985i {

    /* JADX INFO: renamed from: a */
    public final String f33888a;

    /* JADX INFO: renamed from: b */
    public final List f33889b;

    /* JADX INFO: renamed from: c */
    public final double f33890c;

    public C7985i(String value, List params) {
        Double d11;
        Object next;
        String str;
        Double dM21685f;
        AbstractC6405j.m14278f(value, "value");
        AbstractC6405j.m14278f(params, "params");
        this.f33888a = value;
        this.f33889b = params;
        Iterator it = params.iterator();
        do {
            d11 = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!AbstractC6405j.m14274b(((C7986j) next).f33891a, "q"));
        C7986j c7986j = (C7986j) next;
        double dDoubleValue = 1.0d;
        if (c7986j != null && (str = c7986j.f33892b) != null && (dM21685f = AbstractC12171u.m21685f(str)) != null) {
            double dDoubleValue2 = dM21685f.doubleValue();
            if (0.0d <= dDoubleValue2 && dDoubleValue2 <= 1.0d) {
                d11 = dM21685f;
            }
            if (d11 != null) {
                dDoubleValue = d11.doubleValue();
            }
        }
        this.f33890c = dDoubleValue;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7985i)) {
            return false;
        }
        C7985i c7985i = (C7985i) obj;
        return AbstractC6405j.m14274b(this.f33888a, c7985i.f33888a) && AbstractC6405j.m14274b(this.f33889b, c7985i.f33889b);
    }

    public final int hashCode() {
        return this.f33889b.hashCode() + (this.f33888a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("HeaderValue(value=");
        sb2.append(this.f33888a);
        sb2.append(", params=");
        return AbstractC8471a.m17551l(sb2, this.f33889b, ')');
    }
}
