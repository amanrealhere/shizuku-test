package p383q1;

import a10.C0009b;
import android.graphics.Bitmap;
import com.samsung.android.sdk.scs.p071ai.visual.c2pa.C2paManifestList;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p042c2.C1439j0;
import p274l1.C6521f;
import p299m1.C7047f;
import p299m1.C7057k;
import p333o1.C7763b;
import p333o1.InterfaceC7765d;
import p403qr.C8626f1;
import p494v2.C10646g;
import p494v2.C10648i;
import p494v2.EnumC10649j;
import p578y9.AbstractC12396fa;

/* JADX INFO: renamed from: q1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C8490a {

    /* JADX INFO: renamed from: a */
    public C8626f1 f35994a;

    /* JADX INFO: renamed from: b */
    public C7057k f35995b;

    /* JADX INFO: renamed from: c */
    public float f35996c;

    /* JADX INFO: renamed from: d */
    public EnumC10649j f35997d;

    /* JADX INFO: renamed from: e */
    public final C7047f f35998e;

    /* JADX INFO: renamed from: f */
    public final long f35999f;

    /* JADX INFO: renamed from: g */
    public int f36000g;

    /* JADX INFO: renamed from: h */
    public final long f36001h;

    /* JADX INFO: renamed from: i */
    public float f36002i;

    /* JADX INFO: renamed from: j */
    public C7057k f36003j;

    public C8490a(C7047f c7047f, long j11) {
        int i11;
        int i12;
        Bitmap bitmap = c7047f.f30157a;
        this.f35996c = 1.0f;
        this.f35997d = EnumC10649j.Ltr;
        this.f35998e = c7047f;
        this.f35999f = j11;
        this.f36000g = 1;
        if (((int) 0) < 0 || ((int) 0) < 0 || (i11 = (int) (j11 >> 32)) < 0 || (i12 = (int) (SeslTokenColorPrimitives.basic_token_gray_white & j11)) < 0 || i11 > bitmap.getWidth() || i12 > bitmap.getHeight()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.f36001h = j11;
        this.f36002i = 1.0f;
    }

    /* JADX INFO: renamed from: a */
    public final void m17606a(C1439j0 c1439j0, long j11, float f11, C7057k c7057k) {
        C7763b c7763b = c1439j0.f5805a;
        if (this.f35996c != f11) {
            this.f36002i = f11;
            this.f35996c = f11;
        }
        if (!AbstractC6405j.m14274b(this.f35995b, c7057k)) {
            this.f36003j = c7057k;
            this.f35995b = c7057k;
        }
        EnumC10649j layoutDirection = c1439j0.getLayoutDirection();
        if (this.f35997d != layoutDirection) {
            this.f35997d = layoutDirection;
        }
        float fM14539d = C6521f.m14539d(c7763b.mo3204c()) - C6521f.m14539d(j11);
        float fM14537b = C6521f.m14537b(c7763b.mo3204c()) - C6521f.m14537b(j11);
        ((C0009b) c7763b.f32515b.f30697b).m17B(0.0f, 0.0f, fM14539d, fM14537b);
        if (f11 > 0.0f) {
            try {
                if (C6521f.m14539d(j11) > 0.0f && C6521f.m14537b(j11) > 0.0f) {
                    InterfaceC7765d.m16452t(c1439j0, this.f35998e, this.f35999f, AbstractC12396fa.m21909a(Math.round(C6521f.m14539d(c1439j0.mo3204c())), Math.round(C6521f.m14537b(c1439j0.mo3204c()))), this.f36002i, this.f36003j, this.f36000g, 328);
                }
            } finally {
                ((C0009b) c7763b.f32515b.f30697b).m17B(-0.0f, -0.0f, -fM14539d, -fM14537b);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final long m17607b() {
        return AbstractC12396fa.m21910b(this.f36001h);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8490a)) {
            return false;
        }
        C8490a c8490a = (C8490a) obj;
        return AbstractC6405j.m14274b(this.f35998e, c8490a.f35998e) && C10646g.m19971a(0L, 0L) && C10648i.m19975a(this.f35999f, c8490a.f35999f) && this.f36000g == c8490a.f36000g;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f36000g) + AbstractC0073a.m153e(AbstractC0073a.m153e(this.f35998e.hashCode() * 31, 0L, 31), this.f35999f, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("BitmapPainter(image=");
        sb2.append(this.f35998e);
        sb2.append(", srcOffset=");
        sb2.append((Object) C10646g.m19974d(0L));
        sb2.append(", srcSize=");
        sb2.append((Object) C10648i.m19976b(this.f35999f));
        sb2.append(", filterQuality=");
        int i11 = this.f36000g;
        if (i11 == 0) {
            str = "None";
        } else if (i11 == 1) {
            str = "Low";
        } else if (i11 == 2) {
            str = "Medium";
        } else {
            str = i11 == 3 ? "High" : C2paManifestList.UNKNOWN_VALUE;
        }
        sb2.append((Object) str);
        sb2.append(')');
        return sb2.toString();
    }
}
