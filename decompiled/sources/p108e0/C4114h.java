package p108e0;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.C0868a0;
import p021ay.C0904m;
import p229j0.C5971b;
import p578y9.AbstractC12524md;

/* JADX INFO: renamed from: e0.h */
/* JADX INFO: loaded from: classes.dex */
public final class C4114h {

    /* JADX INFO: renamed from: a */
    public final C5971b f21067a;

    /* JADX INFO: renamed from: b */
    public final C0904m f21068b;

    public C4114h(C5971b c5971b, C0904m c0904m) {
        this.f21067a = c5971b;
        this.f21068b = c0904m;
    }

    public final String toString() {
        String strM8493j;
        C0904m c0904m = this.f21068b;
        C0868a0 c0868a0 = (C0868a0) c0904m.f3958e.mo2090U(C0868a0.f3892c);
        String str = c0868a0 != null ? c0868a0.f3893b : null;
        StringBuilder sb2 = new StringBuilder("Request@");
        int iHashCode = hashCode();
        AbstractC12524md.m22040a(16);
        String string = Integer.toString(iHashCode, 16);
        AbstractC6405j.m14277e(string, "toString(this, checkRadix(radix))");
        sb2.append(string);
        if (str == null || (strM8493j = AbstractC2834b.m8493j("[", str, "](")) == null) {
            strM8493j = "(";
        }
        sb2.append(strM8493j);
        sb2.append("currentBounds()=");
        sb2.append(this.f21067a.invoke());
        sb2.append(", continuation=");
        sb2.append(c0904m);
        sb2.append(')');
        return sb2.toString();
    }
}
