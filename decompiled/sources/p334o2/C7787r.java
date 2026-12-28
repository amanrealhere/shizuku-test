package p334o2;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: o2.r */
/* JADX INFO: loaded from: classes.dex */
public final class C7787r {

    /* JADX INFO: renamed from: a */
    public final AbstractC7786q f32550a;

    /* JADX INFO: renamed from: b */
    public final C7780k f32551b;

    /* JADX INFO: renamed from: c */
    public final int f32552c;

    /* JADX INFO: renamed from: d */
    public final int f32553d;

    /* JADX INFO: renamed from: e */
    public final Object f32554e;

    public C7787r(AbstractC7786q abstractC7786q, C7780k c7780k, int i11, int i12, Object obj) {
        this.f32550a = abstractC7786q;
        this.f32551b = c7780k;
        this.f32552c = i11;
        this.f32553d = i12;
        this.f32554e = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7787r)) {
            return false;
        }
        C7787r c7787r = (C7787r) obj;
        return AbstractC6405j.m14274b(this.f32550a, c7787r.f32550a) && AbstractC6405j.m14274b(this.f32551b, c7787r.f32551b) && this.f32552c == c7787r.f32552c && this.f32553d == c7787r.f32553d && AbstractC6405j.m14274b(this.f32554e, c7787r.f32554e);
    }

    public final int hashCode() {
        AbstractC7786q abstractC7786q = this.f32550a;
        int iM8485b = AbstractC2834b.m8485b(this.f32553d, AbstractC2834b.m8485b(this.f32552c, (((abstractC7786q == null ? 0 : abstractC7786q.hashCode()) * 31) + this.f32551b.f32544a) * 31, 31), 31);
        Object obj = this.f32554e;
        return iM8485b + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("TypefaceRequest(fontFamily=");
        sb2.append(this.f32550a);
        sb2.append(", fontWeight=");
        sb2.append(this.f32551b);
        sb2.append(", fontStyle=");
        String str2 = "Invalid";
        int i11 = this.f32552c;
        if (i11 == 0) {
            str = "Normal";
        } else {
            str = i11 == 1 ? "Italic" : "Invalid";
        }
        sb2.append((Object) str);
        sb2.append(", fontSynthesis=");
        int i12 = this.f32553d;
        if (i12 == 0) {
            str2 = "None";
        } else if (i12 == 1) {
            str2 = "All";
        } else if (i12 == 2) {
            str2 = "Weight";
        } else if (i12 == 3) {
            str2 = "Style";
        }
        sb2.append((Object) str2);
        sb2.append(", resourceLoaderCacheKey=");
        sb2.append(this.f32554e);
        sb2.append(')');
        return sb2.toString();
    }
}
