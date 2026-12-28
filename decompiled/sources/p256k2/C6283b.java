package p256k2;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.jvm.internal.AbstractC6405j;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: k2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C6283b {

    /* JADX INFO: renamed from: a */
    public final Object f27769a;

    /* JADX INFO: renamed from: b */
    public final int f27770b;

    /* JADX INFO: renamed from: c */
    public final int f27771c;

    /* JADX INFO: renamed from: d */
    public final String f27772d;

    public C6283b(int i11, String str, int i12, Object obj) {
        this.f27769a = obj;
        this.f27770b = i11;
        this.f27771c = i12;
        this.f27772d = str;
        if (i11 > i12) {
            throw new IllegalArgumentException("Reversed range is not supported");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6283b)) {
            return false;
        }
        C6283b c6283b = (C6283b) obj;
        return AbstractC6405j.m14274b(this.f27769a, c6283b.f27769a) && this.f27770b == c6283b.f27770b && this.f27771c == c6283b.f27771c && AbstractC6405j.m14274b(this.f27772d, c6283b.f27772d);
    }

    public final int hashCode() {
        Object obj = this.f27769a;
        return this.f27772d.hashCode() + AbstractC2834b.m8485b(this.f27771c, AbstractC2834b.m8485b(this.f27770b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Range(item=");
        sb2.append(this.f27769a);
        sb2.append(", start=");
        sb2.append(this.f27770b);
        sb2.append(", end=");
        sb2.append(this.f27771c);
        sb2.append(", tag=");
        return AbstractC8471a.m17550k(sb2, this.f27772d, ')');
    }

    public C6283b(int i11, int i12, Object obj) {
        this(i11, "", i12, obj);
    }
}
