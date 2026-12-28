package p046c6;

import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p257k3.AbstractC6317a;
import p474u9.AbstractC10133h0;
import p566xx.AbstractC12166p;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: c6.j */
/* JADX INFO: loaded from: classes.dex */
public final class C1570j {

    /* JADX INFO: renamed from: a */
    public final String f6423a;

    /* JADX INFO: renamed from: b */
    public final String f6424b;

    /* JADX INFO: renamed from: c */
    public final String f6425c;

    /* JADX INFO: renamed from: d */
    public final List f6426d;

    /* JADX INFO: renamed from: e */
    public final List f6427e;

    public C1570j(String referenceTable, String onDelete, String onUpdate, List columnNames, List referenceColumnNames) {
        AbstractC6405j.m14278f(referenceTable, "referenceTable");
        AbstractC6405j.m14278f(onDelete, "onDelete");
        AbstractC6405j.m14278f(onUpdate, "onUpdate");
        AbstractC6405j.m14278f(columnNames, "columnNames");
        AbstractC6405j.m14278f(referenceColumnNames, "referenceColumnNames");
        this.f6423a = referenceTable;
        this.f6424b = onDelete;
        this.f6425c = onUpdate;
        this.f6426d = columnNames;
        this.f6427e = referenceColumnNames;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1570j)) {
            return false;
        }
        C1570j c1570j = (C1570j) obj;
        if (AbstractC6405j.m14274b(this.f6423a, c1570j.f6423a) && AbstractC6405j.m14274b(this.f6424b, c1570j.f6424b) && AbstractC6405j.m14274b(this.f6425c, c1570j.f6425c) && AbstractC6405j.m14274b(this.f6426d, c1570j.f6426d)) {
            return AbstractC6405j.m14274b(this.f6427e, c1570j.f6427e);
        }
        return false;
    }

    public final int hashCode() {
        return this.f6427e.hashCode() + AbstractC8471a.m17541b(AbstractC6317a.m14159c(AbstractC6317a.m14159c(this.f6423a.hashCode() * 31, 31, this.f6424b), 31, this.f6425c), 31, this.f6426d);
    }

    public final String toString() {
        return AbstractC12166p.m21681b(AbstractC12166p.m21683d("\n            |ForeignKey {\n            |   referenceTable = '" + this.f6423a + "',\n            |   onDelete = '" + this.f6424b + "',\n            |   onUpdate = '" + this.f6425c + "',\n            |   columnNames = {" + AbstractC10133h0.m19381d(AbstractC7332o.m15753o0(this.f6426d)) + "\n            |   referenceColumnNames = {" + AbstractC10133h0.m19380c(AbstractC7332o.m15753o0(this.f6427e)) + "\n            |}\n        "));
    }
}
