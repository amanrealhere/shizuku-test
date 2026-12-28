package p256k2;

import com.samsung.android.ocr.AbstractC2834b;
import p004a3.AbstractC0073a;
import p413r2.C8827d;

/* JADX INFO: renamed from: k2.k */
/* JADX INFO: loaded from: classes.dex */
public final class C6297k {

    /* JADX INFO: renamed from: a */
    public final C8827d f27801a;

    /* JADX INFO: renamed from: b */
    public final int f27802b;

    /* JADX INFO: renamed from: c */
    public final int f27803c;

    public C6297k(C8827d c8827d, int i11, int i12) {
        this.f27801a = c8827d;
        this.f27802b = i11;
        this.f27803c = i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6297k)) {
            return false;
        }
        C6297k c6297k = (C6297k) obj;
        return this.f27801a.equals(c6297k.f27801a) && this.f27802b == c6297k.f27802b && this.f27803c == c6297k.f27803c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f27803c) + AbstractC2834b.m8485b(this.f27802b, this.f27801a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ParagraphIntrinsicInfo(intrinsics=");
        sb2.append(this.f27801a);
        sb2.append(", startIndex=");
        sb2.append(this.f27802b);
        sb2.append(", endIndex=");
        return AbstractC0073a.m166r(sb2, this.f27803c, ')');
    }
}
