package rw;

import com.samsung.android.ocr.AbstractC2834b;

/* JADX INFO: renamed from: rw.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C9248j {

    /* JADX INFO: renamed from: d */
    public static final C9248j f38167d = new C9248j(256, 256, 256);

    /* JADX INFO: renamed from: a */
    public final int f38168a;

    /* JADX INFO: renamed from: b */
    public final int f38169b;

    /* JADX INFO: renamed from: c */
    public final int f38170c;

    public C9248j(int i11, int i12, int i13) {
        this.f38168a = i11;
        this.f38169b = i12;
        this.f38170c = i13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9248j)) {
            return false;
        }
        C9248j c9248j = (C9248j) obj;
        return this.f38168a == c9248j.f38168a && this.f38169b == c9248j.f38169b && this.f38170c == c9248j.f38170c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f38170c) + AbstractC2834b.m8485b(this.f38169b, Integer.hashCode(this.f38168a) * 31, 31);
    }

    public final String toString() {
        int i11 = this.f38169b;
        int i12 = this.f38168a;
        int i13 = this.f38170c;
        if (i13 == 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i12);
            sb2.append('.');
            sb2.append(i11);
            return sb2.toString();
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append(i12);
        sb3.append('.');
        sb3.append(i11);
        sb3.append('.');
        sb3.append(i13);
        return sb3.toString();
    }
}
