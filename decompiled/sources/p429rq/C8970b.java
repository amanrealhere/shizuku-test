package p429rq;

import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import p402qq.C8605a;

/* JADX INFO: renamed from: rq.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C8970b {

    /* JADX INFO: renamed from: a */
    public final ArrayList f37288a;

    /* JADX INFO: renamed from: b */
    public final int f37289b;

    /* JADX INFO: renamed from: c */
    public final int f37290c;

    /* JADX INFO: renamed from: d */
    public final C8605a f37291d;

    public C8970b(ArrayList arrayList, int i11, int i12, C8605a c8605a) {
        this.f37288a = arrayList;
        this.f37289b = i11;
        this.f37290c = i12;
        this.f37291d = c8605a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8970b)) {
            return false;
        }
        C8970b c8970b = (C8970b) obj;
        return this.f37288a.equals(c8970b.f37288a) && this.f37289b == c8970b.f37289b && this.f37290c == c8970b.f37290c && this.f37291d.equals(c8970b.f37291d);
    }

    public final int hashCode() {
        return this.f37291d.hashCode() + AbstractC2834b.m8485b(this.f37290c, AbstractC2834b.m8485b(this.f37289b, this.f37288a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "ProofNodes(ids=" + this.f37288a + ", ephemBegin=" + this.f37289b + ", ephemEnd=" + this.f37290c + ", ephem=" + this.f37291d + ")";
    }
}
