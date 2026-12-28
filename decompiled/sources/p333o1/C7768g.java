package p333o1;

import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.p071ai.visual.c2pa.C2paManifestList;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: o1.g */
/* JADX INFO: loaded from: classes.dex */
public final class C7768g extends AbstractC7764c {

    /* JADX INFO: renamed from: b */
    public final float f32520b;

    /* JADX INFO: renamed from: c */
    public final float f32521c;

    /* JADX INFO: renamed from: d */
    public final int f32522d;

    /* JADX INFO: renamed from: e */
    public final int f32523e;

    public C7768g(float f11, float f12, int i11, int i12) {
        f12 = (i12 & 2) != 0 ? 4.0f : f12;
        i11 = (i12 & 8) != 0 ? 0 : i11;
        this.f32520b = f11;
        this.f32521c = f12;
        this.f32522d = 0;
        this.f32523e = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7768g)) {
            return false;
        }
        C7768g c7768g = (C7768g) obj;
        return this.f32520b == c7768g.f32520b && this.f32521c == c7768g.f32521c && this.f32522d == c7768g.f32522d && this.f32523e == c7768g.f32523e;
    }

    public final int hashCode() {
        return AbstractC2834b.m8485b(this.f32523e, AbstractC2834b.m8485b(this.f32522d, AbstractC0073a.m149a(this.f32521c, Float.hashCode(this.f32520b) * 31, 31), 31), 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("Stroke(width=");
        sb2.append(this.f32520b);
        sb2.append(", miter=");
        sb2.append(this.f32521c);
        sb2.append(", cap=");
        String str2 = C2paManifestList.UNKNOWN_VALUE;
        int i11 = this.f32522d;
        if (i11 == 0) {
            str = "Butt";
        } else if (i11 == 1) {
            str = "Round";
        } else {
            str = i11 == 2 ? "Square" : C2paManifestList.UNKNOWN_VALUE;
        }
        sb2.append((Object) str);
        sb2.append(", join=");
        int i12 = this.f32523e;
        if (i12 == 0) {
            str2 = "Miter";
        } else if (i12 == 1) {
            str2 = "Round";
        } else if (i12 == 2) {
            str2 = "Bevel";
        }
        sb2.append((Object) str2);
        sb2.append(", pathEffect=null)");
        return sb2.toString();
    }
}
