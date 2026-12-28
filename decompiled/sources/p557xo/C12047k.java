package p557xo;

import com.samsung.android.ocr.AbstractC2834b;

/* JADX INFO: renamed from: xo.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C12047k extends AbstractC12049m {

    /* JADX INFO: renamed from: a */
    public final String f45887a;

    public C12047k(String str) {
        this.f45887a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C12047k) && this.f45887a.equals(((C12047k) obj).f45887a);
    }

    public final int hashCode() {
        return (this.f45887a.hashCode() * 31) + 3202466;
    }

    public final String toString() {
        return AbstractC2834b.m8493j("ImageUrl(url=", this.f45887a, ", detail=high)");
    }
}
