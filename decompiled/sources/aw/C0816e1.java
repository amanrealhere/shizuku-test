package aw;

import com.samsung.android.ocr.AbstractC2834b;

/* JADX INFO: renamed from: aw.e1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0816e1 {

    /* JADX INFO: renamed from: a */
    public final int f3798a;

    /* JADX INFO: renamed from: b */
    public final int f3799b;

    /* JADX INFO: renamed from: c */
    public final int f3800c;

    public C0816e1(int i11, int i12, int i13) {
        this.f3798a = i11;
        this.f3799b = i12;
        this.f3800c = i13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0816e1)) {
            return false;
        }
        C0816e1 c0816e1 = (C0816e1) obj;
        return this.f3798a == c0816e1.f3798a && this.f3799b == c0816e1.f3799b && this.f3800c == c0816e1.f3800c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f3800c) + AbstractC2834b.m8485b(this.f3799b, Integer.hashCode(this.f3798a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f3798a);
        sb2.append('.');
        sb2.append(this.f3799b);
        sb2.append('.');
        sb2.append(this.f3800c);
        return sb2.toString();
    }
}
