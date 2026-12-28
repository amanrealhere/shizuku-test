package p046c6;

import java.util.AbstractSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.C7339v;
import p004a3.C0079g;
import p474u9.AbstractC10133h0;
import p566xx.AbstractC12166p;

/* JADX INFO: renamed from: c6.l */
/* JADX INFO: loaded from: classes.dex */
public final class C1572l {

    /* JADX INFO: renamed from: a */
    public final String f6432a;

    /* JADX INFO: renamed from: b */
    public final Object f6433b;

    /* JADX INFO: renamed from: c */
    public final Set f6434c;

    /* JADX INFO: renamed from: d */
    public final Set f6435d;

    public C1572l(String str, Map map, AbstractSet foreignKeys, AbstractSet abstractSet) {
        AbstractC6405j.m14278f(foreignKeys, "foreignKeys");
        this.f6432a = str;
        this.f6433b = map;
        this.f6434c = foreignKeys;
        this.f6435d = abstractSet;
    }

    public final boolean equals(Object obj) {
        Set set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1572l)) {
            return false;
        }
        C1572l c1572l = (C1572l) obj;
        if (!this.f6432a.equals(c1572l.f6432a) || !this.f6433b.equals(c1572l.f6433b) || !AbstractC6405j.m14274b(this.f6434c, c1572l.f6434c)) {
            return false;
        }
        Set set2 = this.f6435d;
        if (set2 == null || (set = c1572l.f6435d) == null) {
            return true;
        }
        return set2.equals(set);
    }

    public final int hashCode() {
        return this.f6434c.hashCode() + ((this.f6433b.hashCode() + (this.f6432a.hashCode() * 31)) * 31);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, java.util.Map] */
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("\n            |TableInfo {\n            |    name = '");
        sb2.append(this.f6432a);
        sb2.append("',\n            |    columns = {");
        sb2.append(AbstractC10133h0.m19379b(AbstractC7332o.m15754p0(this.f6433b.values(), new C0079g(4))));
        sb2.append("\n            |    foreignKeys = {");
        sb2.append(AbstractC10133h0.m19379b(this.f6434c));
        sb2.append("\n            |    indices = {");
        Set set = this.f6435d;
        sb2.append(AbstractC10133h0.m19379b(set != null ? AbstractC7332o.m15754p0(set, new C0079g(5)) : C7339v.f30921a));
        sb2.append("\n            |}\n        ");
        return AbstractC12166p.m21683d(sb2.toString());
    }
}
