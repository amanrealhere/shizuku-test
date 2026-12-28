package p240jc;

import java.util.Arrays;

/* JADX INFO: renamed from: jc.c */
/* JADX INFO: loaded from: classes.dex */
public final class C6126c implements Comparable {

    /* JADX INFO: renamed from: a */
    public final int f27242a;

    /* JADX INFO: renamed from: b */
    public final int f27243b;

    /* JADX INFO: renamed from: c */
    public final C6125b f27244c;

    public C6126c(int i11, int i12, C6125b c6125b) {
        if (i11 < 0) {
            throw new IllegalArgumentException("start < 0");
        }
        if (i12 <= i11) {
            throw new IllegalArgumentException("end <= start");
        }
        if (c6125b.f36196a) {
            throw new IllegalArgumentException("handlers.isMutable()");
        }
        this.f27242a = i11;
        this.f27243b = i12;
        this.f27244c = c6125b;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C6126c c6126c) {
        int i11 = c6126c.f27242a;
        int i12 = this.f27242a;
        if (i12 < i11) {
            return -1;
        }
        if (i12 > i11) {
            return 1;
        }
        int i13 = c6126c.f27243b;
        int i14 = this.f27243b;
        if (i14 < i13) {
            return -1;
        }
        if (i14 > i13) {
            return 1;
        }
        return this.f27244c.compareTo(c6126c.f27244c);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C6126c) && compareTo((C6126c) obj) == 0;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f27244c.f36185b) + (((this.f27242a * 31) + this.f27243b) * 31);
    }
}
