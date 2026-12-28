package p046c6;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import p474u9.AbstractC10133h0;
import p566xx.AbstractC12166p;
import p566xx.AbstractC12172v;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: c6.k */
/* JADX INFO: loaded from: classes.dex */
public final class C1571k {

    /* JADX INFO: renamed from: a */
    public final String f6428a;

    /* JADX INFO: renamed from: b */
    public final boolean f6429b;

    /* JADX INFO: renamed from: c */
    public final List f6430c;

    /* JADX INFO: renamed from: d */
    public final List f6431d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
    public C1571k(String name, boolean z9, List columns, List orders) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(columns, "columns");
        AbstractC6405j.m14278f(orders, "orders");
        this.f6428a = name;
        this.f6429b = z9;
        this.f6430c = columns;
        this.f6431d = orders;
        if (orders.isEmpty()) {
            int size = columns.size();
            orders = new ArrayList(size);
            for (int i11 = 0; i11 < size; i11++) {
                orders.add("ASC");
            }
        }
        this.f6431d = orders;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1571k) {
            C1571k c1571k = (C1571k) obj;
            String str = c1571k.f6428a;
            if (this.f6429b == c1571k.f6429b && AbstractC6405j.m14274b(this.f6430c, c1571k.f6430c) && AbstractC6405j.m14274b(this.f6431d, c1571k.f6431d)) {
                String str2 = this.f6428a;
                return AbstractC12172v.m21694o(str2, "index_", false) ? AbstractC12172v.m21694o(str, "index_", false) : str2.equals(str);
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f6428a;
        return this.f6431d.hashCode() + AbstractC8471a.m17541b((((AbstractC12172v.m21694o(str, "index_", false) ? -1184239155 : str.hashCode()) * 31) + (this.f6429b ? 1 : 0)) * 31, 31, this.f6430c);
    }

    public final String toString() {
        return AbstractC12166p.m21681b(AbstractC12166p.m21683d("\n            |Index {\n            |   name = '" + this.f6428a + "',\n            |   unique = '" + this.f6429b + "',\n            |   columns = {" + AbstractC10133h0.m19381d(this.f6430c) + "\n            |   orders = {" + AbstractC10133h0.m19380c(this.f6431d) + "\n            |}\n        "));
    }
}
