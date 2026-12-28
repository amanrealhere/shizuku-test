package p256k2;

import com.samsung.android.ocr.AbstractC2834b;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p334o2.InterfaceC7773d;
import p494v2.C10640a;
import p494v2.EnumC10649j;
import p494v2.InterfaceC10641b;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: k2.y */
/* JADX INFO: loaded from: classes.dex */
public final class C6311y {

    /* JADX INFO: renamed from: a */
    public final C6285c f27905a;

    /* JADX INFO: renamed from: b */
    public final C6286c0 f27906b;

    /* JADX INFO: renamed from: c */
    public final List f27907c;

    /* JADX INFO: renamed from: d */
    public final int f27908d;

    /* JADX INFO: renamed from: e */
    public final boolean f27909e;

    /* JADX INFO: renamed from: f */
    public final int f27910f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC10641b f27911g;

    /* JADX INFO: renamed from: h */
    public final EnumC10649j f27912h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC7773d f27913i;

    /* JADX INFO: renamed from: j */
    public final long f27914j;

    public C6311y(C6285c c6285c, C6286c0 c6286c0, List list, int i11, boolean z9, int i12, InterfaceC10641b interfaceC10641b, EnumC10649j enumC10649j, InterfaceC7773d interfaceC7773d, long j11) {
        this.f27905a = c6285c;
        this.f27906b = c6286c0;
        this.f27907c = list;
        this.f27908d = i11;
        this.f27909e = z9;
        this.f27910f = i12;
        this.f27911g = interfaceC10641b;
        this.f27912h = enumC10649j;
        this.f27913i = interfaceC7773d;
        this.f27914j = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6311y)) {
            return false;
        }
        C6311y c6311y = (C6311y) obj;
        return AbstractC6405j.m14274b(this.f27905a, c6311y.f27905a) && AbstractC6405j.m14274b(this.f27906b, c6311y.f27906b) && this.f27907c.equals(c6311y.f27907c) && this.f27908d == c6311y.f27908d && this.f27909e == c6311y.f27909e && this.f27910f == c6311y.f27910f && AbstractC6405j.m14274b(this.f27911g, c6311y.f27911g) && this.f27912h == c6311y.f27912h && AbstractC6405j.m14274b(this.f27913i, c6311y.f27913i) && C10640a.m19959b(this.f27914j, c6311y.f27914j);
    }

    public final int hashCode() {
        return Long.hashCode(this.f27914j) + ((this.f27913i.hashCode() + ((this.f27912h.hashCode() + ((this.f27911g.hashCode() + AbstractC2834b.m8485b(this.f27910f, AbstractC0073a.m151c((AbstractC8471a.m17541b((this.f27906b.hashCode() + (this.f27905a.hashCode() * 31)) * 31, 31, this.f27907c) + this.f27908d) * 31, 31, this.f27909e), 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("TextLayoutInput(text=");
        sb2.append((Object) this.f27905a);
        sb2.append(", style=");
        sb2.append(this.f27906b);
        sb2.append(", placeholders=");
        sb2.append(this.f27907c);
        sb2.append(", maxLines=");
        sb2.append(this.f27908d);
        sb2.append(", softWrap=");
        sb2.append(this.f27909e);
        sb2.append(", overflow=");
        int i11 = this.f27910f;
        if (i11 == 1) {
            str = "Clip";
        } else if (i11 == 2) {
            str = "Ellipsis";
        } else {
            str = i11 == 3 ? "Visible" : "Invalid";
        }
        sb2.append((Object) str);
        sb2.append(", density=");
        sb2.append(this.f27911g);
        sb2.append(", layoutDirection=");
        sb2.append(this.f27912h);
        sb2.append(", fontFamilyResolver=");
        sb2.append(this.f27913i);
        sb2.append(", constraints=");
        sb2.append((Object) C10640a.m19968k(this.f27914j));
        sb2.append(')');
        return sb2.toString();
    }
}
