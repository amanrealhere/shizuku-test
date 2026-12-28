package lu;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: lu.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C6859h implements Comparable {

    /* JADX INFO: renamed from: a */
    public final int f29826a;

    /* JADX INFO: renamed from: b */
    public final int f29827b;

    /* JADX INFO: renamed from: c */
    public final int f29828c;

    /* JADX INFO: renamed from: d */
    public final int f29829d;

    static {
        new C6859h(2, 2, 21);
    }

    public C6859h(int i11, int i12, int i13) {
        this.f29826a = i11;
        this.f29827b = i12;
        this.f29828c = i13;
        if (i11 >= 0 && i11 < 256 && i12 >= 0 && i12 < 256 && i13 >= 0 && i13 < 256) {
            this.f29829d = (i11 << 16) + (i12 << 8) + i13;
            return;
        }
        throw new IllegalArgumentException(("Version components are out of range: " + i11 + '.' + i12 + '.' + i13).toString());
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C6859h other = (C6859h) obj;
        AbstractC6405j.m14278f(other, "other");
        return this.f29829d - other.f29829d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        C6859h c6859h = obj instanceof C6859h ? (C6859h) obj : null;
        return c6859h != null && this.f29829d == c6859h.f29829d;
    }

    public final int hashCode() {
        return this.f29829d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f29826a);
        sb2.append('.');
        sb2.append(this.f29827b);
        sb2.append('.');
        sb2.append(this.f29828c);
        return sb2.toString();
    }
}
