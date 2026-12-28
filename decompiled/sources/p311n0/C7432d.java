package p311n0;

import com.google.protobuf.EnumC1814f0;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import f10.C4522a;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import p256k2.C6286c0;
import p256k2.InterfaceC6298l;
import p334o2.InterfaceC7773d;
import p413r2.C8827d;
import p494v2.C10640a;
import p494v2.EnumC10649j;
import p494v2.InterfaceC10641b;
import p522w9.AbstractC11003cf;
import p522w9.AbstractC11346v1;
import p522w9.AbstractC11393xc;
import p578y9.AbstractC12324ba;
import p578y9.AbstractC12396fa;

/* JADX INFO: renamed from: n0.d */
/* JADX INFO: loaded from: classes.dex */
public final class C7432d {

    /* JADX INFO: renamed from: a */
    public String f31081a;

    /* JADX INFO: renamed from: b */
    public C6286c0 f31082b;

    /* JADX INFO: renamed from: c */
    public InterfaceC7773d f31083c;

    /* JADX INFO: renamed from: d */
    public int f31084d;

    /* JADX INFO: renamed from: e */
    public boolean f31085e;

    /* JADX INFO: renamed from: f */
    public int f31086f;

    /* JADX INFO: renamed from: g */
    public int f31087g;

    /* JADX INFO: renamed from: i */
    public InterfaceC10641b f31089i;

    /* JADX INFO: renamed from: j */
    public C4522a f31090j;

    /* JADX INFO: renamed from: k */
    public boolean f31091k;

    /* JADX INFO: renamed from: m */
    public C7430b f31093m;

    /* JADX INFO: renamed from: n */
    public InterfaceC6298l f31094n;

    /* JADX INFO: renamed from: o */
    public EnumC10649j f31095o;

    /* JADX INFO: renamed from: h */
    public long f31088h = AbstractC7429a.f31069a;

    /* JADX INFO: renamed from: l */
    public long f31092l = AbstractC12396fa.m21909a(0, 0);

    /* JADX INFO: renamed from: p */
    public long f31096p = AbstractC12324ba.m21854i(0, 0, 0, 0);

    /* JADX INFO: renamed from: q */
    public int f31097q = -1;

    /* JADX INFO: renamed from: r */
    public int f31098r = -1;

    public C7432d(String str, C6286c0 c6286c0, InterfaceC7773d interfaceC7773d, int i11, boolean z9, int i12, int i13) {
        this.f31081a = str;
        this.f31082b = c6286c0;
        this.f31083c = interfaceC7773d;
        this.f31084d = i11;
        this.f31085e = z9;
        this.f31086f = i12;
        this.f31087g = i13;
    }

    /* JADX INFO: renamed from: a */
    public final int m15955a(int i11, EnumC10649j enumC10649j) {
        int i12 = this.f31097q;
        int i13 = this.f31098r;
        if (i11 == i12 && i12 != -1) {
            return i13;
        }
        int iM20354a = AbstractC11003cf.m20354a(m15956b(AbstractC12324ba.m21846a(0, i11, 0, EnumC1814f0.EDITION_MAX_VALUE), enumC10649j).m11941e());
        this.f31097q = i11;
        this.f31098r = iM20354a;
        return iM20354a;
    }

    /* JADX INFO: renamed from: b */
    public final C4522a m15956b(long j11, EnumC10649j enumC10649j) {
        InterfaceC6298l interfaceC6298lM15958d = m15958d(enumC10649j);
        boolean z9 = this.f31085e;
        int i11 = this.f31084d;
        float fMo432e = interfaceC6298lM15958d.mo432e();
        int iMin = EnumC1814f0.EDITION_MAX_VALUE;
        int iM19965h = ((z9 || i11 == 2) && C10640a.m19961d(j11)) ? C10640a.m19965h(j11) : Integer.MAX_VALUE;
        if (C10640a.m19967j(j11) != iM19965h) {
            iM19965h = AbstractC11346v1.m20596c(AbstractC11003cf.m20354a(fMo432e), C10640a.m19967j(j11), iM19965h);
        }
        int iM19964g = C10640a.m19964g(j11);
        int iMin2 = Math.min(0, 262142);
        int iMin3 = iM19965h == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(iM19965h, 262142);
        int iM21848c = AbstractC12324ba.m21848c(iMin3 == Integer.MAX_VALUE ? iMin2 : iMin3);
        if (iM19964g != Integer.MAX_VALUE) {
            iMin = Math.min(iM21848c, iM19964g);
        }
        long jM21846a = AbstractC12324ba.m21846a(iMin2, iMin3, Math.min(iM21848c, 0), iMin);
        boolean z11 = this.f31085e;
        int i12 = this.f31084d;
        int i13 = this.f31086f;
        return new C4522a((C8827d) interfaceC6298lM15958d, ((z11 || i12 != 2) && i13 >= 1) ? i13 : 1, i12 == 2, jM21846a);
    }

    /* JADX INFO: renamed from: c */
    public final void m15957c(InterfaceC10641b interfaceC10641b) {
        long jM15954a;
        InterfaceC10641b interfaceC10641b2 = this.f31089i;
        if (interfaceC10641b != null) {
            int i11 = AbstractC7429a.f31070b;
            jM15954a = AbstractC7429a.m15954a(interfaceC10641b.mo122b(), interfaceC10641b.mo117J());
        } else {
            jM15954a = AbstractC7429a.f31069a;
        }
        if (interfaceC10641b2 == null) {
            this.f31089i = interfaceC10641b;
            this.f31088h = jM15954a;
            return;
        }
        if (interfaceC10641b == null || this.f31088h != jM15954a) {
            this.f31089i = interfaceC10641b;
            this.f31088h = jM15954a;
            this.f31090j = null;
            this.f31094n = null;
            this.f31095o = null;
            this.f31097q = -1;
            this.f31098r = -1;
            this.f31096p = AbstractC12324ba.m21854i(0, 0, 0, 0);
            this.f31092l = AbstractC12396fa.m21909a(0, 0);
            this.f31091k = false;
        }
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceC6298l m15958d(EnumC10649j enumC10649j) {
        InterfaceC6298l c8827d = this.f31094n;
        if (c8827d == null || enumC10649j != this.f31095o || c8827d.mo428a()) {
            this.f31095o = enumC10649j;
            String str = this.f31081a;
            C6286c0 c6286c0M20661a = AbstractC11393xc.m20661a(this.f31082b, enumC10649j);
            InterfaceC10641b interfaceC10641b = this.f31089i;
            AbstractC6405j.m14275c(interfaceC10641b);
            InterfaceC7773d interfaceC7773d = this.f31083c;
            C7339v c7339v = C7339v.f30921a;
            c8827d = new C8827d(str, c6286c0M20661a, c7339v, c7339v, interfaceC7773d, interfaceC10641b);
        }
        this.f31094n = c8827d;
        return c8827d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ParagraphLayoutCache(paragraph=");
        sb2.append(this.f31090j != null ? "<paragraph>" : "null");
        sb2.append(", lastDensity=");
        long j11 = this.f31088h;
        int i11 = AbstractC7429a.f31070b;
        sb2.append((Object) ("InlineDensity(density=" + Float.intBitsToFloat((int) (j11 >> 32)) + ", fontScale=" + Float.intBitsToFloat((int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white)) + ')'));
        sb2.append(')');
        return sb2.toString();
    }
}
