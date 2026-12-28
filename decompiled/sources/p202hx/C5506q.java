package p202hx;

import kotlin.jvm.internal.AbstractC6405j;
import q00.AbstractC8471a;
import rw.C9243e;

/* JADX INFO: renamed from: hx.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C5506q {

    /* JADX INFO: renamed from: a */
    public final Object f25318a;

    /* JADX INFO: renamed from: b */
    public final Object f25319b;

    /* JADX INFO: renamed from: c */
    public final Object f25320c;

    /* JADX INFO: renamed from: d */
    public final C9243e f25321d;

    /* JADX INFO: renamed from: e */
    public final String f25322e;

    public C5506q(Object obj, Object obj2, C9243e c9243e, C9243e c9243e2, String filePath) {
        AbstractC6405j.m14278f(filePath, "filePath");
        this.f25318a = obj;
        this.f25319b = obj2;
        this.f25320c = c9243e;
        this.f25321d = c9243e2;
        this.f25322e = filePath;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5506q)) {
            return false;
        }
        C5506q c5506q = (C5506q) obj;
        return this.f25318a.equals(c5506q.f25318a) && AbstractC6405j.m14274b(this.f25319b, c5506q.f25319b) && AbstractC6405j.m14274b(this.f25320c, c5506q.f25320c) && this.f25321d.equals(c5506q.f25321d) && AbstractC6405j.m14274b(this.f25322e, c5506q.f25322e);
    }

    public final int hashCode() {
        int iHashCode = this.f25318a.hashCode() * 31;
        Object obj = this.f25319b;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.f25320c;
        return this.f25322e.hashCode() + ((this.f25321d.hashCode() + ((iHashCode2 + (obj2 != null ? obj2.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("IncompatibleVersionErrorData(actualVersion=");
        sb2.append(this.f25318a);
        sb2.append(", compilerVersion=");
        sb2.append(this.f25319b);
        sb2.append(", languageVersion=");
        sb2.append(this.f25320c);
        sb2.append(", expectedVersion=");
        sb2.append(this.f25321d);
        sb2.append(", filePath=");
        return AbstractC8471a.m17550k(sb2, this.f25322e, ')');
    }
}
