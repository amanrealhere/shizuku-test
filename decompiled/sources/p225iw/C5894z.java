package p225iw;

import java.util.ArrayList;
import java.util.List;
import p004a3.AbstractC0073a;
import p295lx.AbstractC7022x;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: iw.z */
/* JADX INFO: loaded from: classes2.dex */
public final class C5894z {

    /* JADX INFO: renamed from: a */
    public final AbstractC7022x f26479a;

    /* JADX INFO: renamed from: b */
    public final List f26480b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f26481c;

    /* JADX INFO: renamed from: d */
    public final List f26482d;

    public C5894z(AbstractC7022x abstractC7022x, List list, ArrayList arrayList, List list2) {
        this.f26479a = abstractC7022x;
        this.f26480b = list;
        this.f26481c = arrayList;
        this.f26482d = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5894z)) {
            return false;
        }
        C5894z c5894z = (C5894z) obj;
        return this.f26479a.equals(c5894z.f26479a) && this.f26480b.equals(c5894z.f26480b) && this.f26481c.equals(c5894z.f26481c) && this.f26482d.equals(c5894z.f26482d);
    }

    public final int hashCode() {
        return this.f26482d.hashCode() + AbstractC0073a.m151c((this.f26481c.hashCode() + AbstractC8471a.m17541b(this.f26479a.hashCode() * 961, 31, this.f26480b)) * 31, 31, false);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MethodSignatureData(returnType=");
        sb2.append(this.f26479a);
        sb2.append(", receiverType=null, valueParameters=");
        sb2.append(this.f26480b);
        sb2.append(", typeParameters=");
        sb2.append(this.f26481c);
        sb2.append(", hasStableParameterNames=false, errors=");
        return AbstractC8471a.m17551l(sb2, this.f26482d, ')');
    }
}
