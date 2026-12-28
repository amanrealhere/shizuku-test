package p275l2;

import com.samsung.android.ocr.AbstractC2834b;

/* JADX INFO: renamed from: l2.i */
/* JADX INFO: loaded from: classes.dex */
public final class C6532i {

    /* JADX INFO: renamed from: a */
    public final int f28624a;

    /* JADX INFO: renamed from: b */
    public final int f28625b;

    /* JADX INFO: renamed from: c */
    public final boolean f28626c;

    public C6532i(int i11, int i12, boolean z9) {
        this.f28624a = i11;
        this.f28625b = i12;
        this.f28626c = z9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6532i)) {
            return false;
        }
        C6532i c6532i = (C6532i) obj;
        return this.f28624a == c6532i.f28624a && this.f28625b == c6532i.f28625b && this.f28626c == c6532i.f28626c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f28626c) + AbstractC2834b.m8485b(this.f28625b, Integer.hashCode(this.f28624a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BidiRun(start=");
        sb2.append(this.f28624a);
        sb2.append(", end=");
        sb2.append(this.f28625b);
        sb2.append(", isRtl=");
        return AbstractC2834b.m8497n(sb2, this.f28626c, ')');
    }
}
