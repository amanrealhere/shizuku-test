package androidx.compose.foundation.text.modifiers;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p042c2.AbstractC1414b1;
import p042c2.AbstractC1426f;
import p135f1.AbstractC4518k;
import p256k2.C6286c0;
import p311n0.C7432d;
import p311n0.C7435g;
import p334o2.InterfaceC7773d;
import p578y9.AbstractC12324ba;
import p578y9.AbstractC12396fa;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m14256d2 = {"Landroidx/compose/foundation/text/modifiers/TextStringSimpleElement;", "Lc2/b1;", "Ln0/g;", "foundation_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
public final class TextStringSimpleElement extends AbstractC1414b1 {

    /* JADX INFO: renamed from: a */
    public final String f1330a;

    /* JADX INFO: renamed from: b */
    public final C6286c0 f1331b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC7773d f1332c;

    /* JADX INFO: renamed from: d */
    public final int f1333d;

    /* JADX INFO: renamed from: e */
    public final boolean f1334e;

    /* JADX INFO: renamed from: f */
    public final int f1335f;

    /* JADX INFO: renamed from: g */
    public final int f1336g;

    public TextStringSimpleElement(String str, C6286c0 c6286c0, InterfaceC7773d interfaceC7773d, int i11, boolean z9, int i12, int i13) {
        this.f1330a = str;
        this.f1331b = c6286c0;
        this.f1332c = interfaceC7773d;
        this.f1333d = i11;
        this.f1334e = z9;
        this.f1335f = i12;
        this.f1336g = i13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextStringSimpleElement)) {
            return false;
        }
        TextStringSimpleElement textStringSimpleElement = (TextStringSimpleElement) obj;
        return AbstractC6405j.m14274b(this.f1330a, textStringSimpleElement.f1330a) && AbstractC6405j.m14274b(this.f1331b, textStringSimpleElement.f1331b) && AbstractC6405j.m14274b(this.f1332c, textStringSimpleElement.f1332c) && this.f1333d == textStringSimpleElement.f1333d && this.f1334e == textStringSimpleElement.f1334e && this.f1335f == textStringSimpleElement.f1335f && this.f1336g == textStringSimpleElement.f1336g;
    }

    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: f */
    public final AbstractC4518k mo733f() {
        C7435g c7435g = new C7435g();
        c7435g.f31106Z = this.f1330a;
        c7435g.f31105V1 = this.f1331b;
        c7435g.f31107h2 = this.f1332c;
        c7435g.f31108i2 = this.f1333d;
        c7435g.f31109j2 = this.f1334e;
        c7435g.f31110k2 = this.f1335f;
        c7435g.f31111l2 = this.f1336g;
        return c7435g;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0029  */
    /* JADX WARN: Code duplicated, block: B:13:0x002b  */
    /* JADX WARN: Code duplicated, block: B:16:0x0034  */
    /* JADX WARN: Code duplicated, block: B:22:0x004b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0058  */
    /* JADX WARN: Code duplicated, block: B:29:0x0061  */
    /* JADX WARN: Code duplicated, block: B:32:0x006a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0077  */
    /* JADX WARN: Code duplicated, block: B:38:0x0080  */
    /* JADX WARN: Code duplicated, block: B:39:0x0082  */
    /* JADX WARN: Code duplicated, block: B:41:0x0086 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:42:0x0088  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:53:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:? A[RETURN, SYNTHETIC] */
    @Override // p042c2.AbstractC1414b1
    /* JADX INFO: renamed from: g */
    public final void mo734g(AbstractC4518k abstractC4518k) {
        boolean z9;
        String str;
        String str2;
        boolean z11;
        C6286c0 c6286c0;
        boolean z12;
        boolean z13;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z14;
        boolean z15;
        InterfaceC7773d interfaceC7773d;
        InterfaceC7773d interfaceC7773d2;
        int i15;
        int i16;
        C7435g c7435g = (C7435g) abstractC4518k;
        c7435g.getClass();
        C6286c0 c6286c1 = c7435g.f31105V1;
        boolean z16 = true;
        C6286c0 c6286c2 = this.f1331b;
        if (c6286c2 != c6286c1) {
            if (!c6286c2.f27781a.m14137b(c6286c1.f27781a)) {
                z9 = true;
            }
            str = c7435g.f31106Z;
            str2 = this.f1330a;
            if (AbstractC6405j.m14274b(str, str2)) {
                z11 = false;
            } else {
                c7435g.f31106Z = str2;
                c7435g.f31115p2 = null;
                z11 = true;
            }
            c6286c0 = c7435g.f31105V1;
            if (c6286c0 != c6286c2) {
                if (AbstractC6405j.m14274b(c6286c0.f27782b, c6286c2.f27782b) || !c6286c0.f27781a.m14136a(c6286c2.f27781a)) {
                    z12 = false;
                }
                z13 = !z12;
                c7435g.f31105V1 = c6286c2;
                i11 = c7435g.f31111l2;
                i12 = this.f1336g;
                if (i11 != i12) {
                    c7435g.f31111l2 = i12;
                    z13 = true;
                }
                i13 = c7435g.f31110k2;
                i14 = this.f1335f;
                if (i13 != i14) {
                    c7435g.f31110k2 = i14;
                    z13 = true;
                }
                z14 = c7435g.f31109j2;
                z15 = this.f1334e;
                if (z14 != z15) {
                    c7435g.f31109j2 = z15;
                    z13 = true;
                }
                interfaceC7773d = c7435g.f31107h2;
                interfaceC7773d2 = this.f1332c;
                if (!AbstractC6405j.m14274b(interfaceC7773d, interfaceC7773d2)) {
                    c7435g.f31107h2 = interfaceC7773d2;
                    z13 = true;
                }
                i15 = c7435g.f31108i2;
                i16 = this.f1333d;
                if (i15 == i16) {
                    z16 = z13;
                } else {
                    c7435g.f31108i2 = i16;
                }
                if (z11 || z16) {
                    C7432d c7432dM15959v0 = c7435g.m15959v0();
                    String str3 = c7435g.f31106Z;
                    C6286c0 c6286c3 = c7435g.f31105V1;
                    InterfaceC7773d interfaceC7773d3 = c7435g.f31107h2;
                    int i17 = c7435g.f31108i2;
                    boolean z17 = c7435g.f31109j2;
                    int i18 = c7435g.f31110k2;
                    int i19 = c7435g.f31111l2;
                    c7432dM15959v0.f31081a = str3;
                    c7432dM15959v0.f31082b = c6286c3;
                    c7432dM15959v0.f31083c = interfaceC7773d3;
                    c7432dM15959v0.f31084d = i17;
                    c7432dM15959v0.f31085e = z17;
                    c7432dM15959v0.f31086f = i18;
                    c7432dM15959v0.f31087g = i19;
                    c7432dM15959v0.f31090j = null;
                    c7432dM15959v0.f31094n = null;
                    c7432dM15959v0.f31095o = null;
                    c7432dM15959v0.f31097q = -1;
                    c7432dM15959v0.f31098r = -1;
                    c7432dM15959v0.f31096p = AbstractC12324ba.m21854i(0, 0, 0, 0);
                    c7432dM15959v0.f31092l = AbstractC12396fa.m21909a(0, 0);
                    c7432dM15959v0.f31091k = false;
                }
                if (c7435g.f22173Y) {
                    if (z11 || (z9 && c7435g.f31114o2 != null)) {
                        AbstractC1426f.m3131p(c7435g);
                    }
                    if (z11 || z16) {
                        AbstractC1426f.m3130o(c7435g);
                        AbstractC1426f.m3129n(c7435g);
                    }
                    if (z9) {
                        AbstractC1426f.m3129n(c7435g);
                    }
                }
                return;
            }
            c6286c0.getClass();
            z12 = true;
            z13 = !z12;
            c7435g.f31105V1 = c6286c2;
            i11 = c7435g.f31111l2;
            i12 = this.f1336g;
            if (i11 != i12) {
                c7435g.f31111l2 = i12;
                z13 = true;
            }
            i13 = c7435g.f31110k2;
            i14 = this.f1335f;
            if (i13 != i14) {
                c7435g.f31110k2 = i14;
                z13 = true;
            }
            z14 = c7435g.f31109j2;
            z15 = this.f1334e;
            if (z14 != z15) {
                c7435g.f31109j2 = z15;
                z13 = true;
            }
            interfaceC7773d = c7435g.f31107h2;
            interfaceC7773d2 = this.f1332c;
            if (!AbstractC6405j.m14274b(interfaceC7773d, interfaceC7773d2)) {
                c7435g.f31107h2 = interfaceC7773d2;
                z13 = true;
            }
            i15 = c7435g.f31108i2;
            i16 = this.f1333d;
            if (i15 == i16) {
                z16 = z13;
            } else {
                c7435g.f31108i2 = i16;
            }
            if (z11) {
                C7432d c7432dM15959v1 = c7435g.m15959v0();
                String str4 = c7435g.f31106Z;
                C6286c0 c6286c4 = c7435g.f31105V1;
                InterfaceC7773d interfaceC7773d4 = c7435g.f31107h2;
                int i110 = c7435g.f31108i2;
                boolean z18 = c7435g.f31109j2;
                int i111 = c7435g.f31110k2;
                int i112 = c7435g.f31111l2;
                c7432dM15959v1.f31081a = str4;
                c7432dM15959v1.f31082b = c6286c4;
                c7432dM15959v1.f31083c = interfaceC7773d4;
                c7432dM15959v1.f31084d = i110;
                c7432dM15959v1.f31085e = z18;
                c7432dM15959v1.f31086f = i111;
                c7432dM15959v1.f31087g = i112;
                c7432dM15959v1.f31090j = null;
                c7432dM15959v1.f31094n = null;
                c7432dM15959v1.f31095o = null;
                c7432dM15959v1.f31097q = -1;
                c7432dM15959v1.f31098r = -1;
                c7432dM15959v1.f31096p = AbstractC12324ba.m21854i(0, 0, 0, 0);
                c7432dM15959v1.f31092l = AbstractC12396fa.m21909a(0, 0);
                c7432dM15959v1.f31091k = false;
            } else {
                C7432d c7432dM15959v2 = c7435g.m15959v0();
                String str5 = c7435g.f31106Z;
                C6286c0 c6286c5 = c7435g.f31105V1;
                InterfaceC7773d interfaceC7773d5 = c7435g.f31107h2;
                int i113 = c7435g.f31108i2;
                boolean z19 = c7435g.f31109j2;
                int i114 = c7435g.f31110k2;
                int i115 = c7435g.f31111l2;
                c7432dM15959v2.f31081a = str5;
                c7432dM15959v2.f31082b = c6286c5;
                c7432dM15959v2.f31083c = interfaceC7773d5;
                c7432dM15959v2.f31084d = i113;
                c7432dM15959v2.f31085e = z19;
                c7432dM15959v2.f31086f = i114;
                c7432dM15959v2.f31087g = i115;
                c7432dM15959v2.f31090j = null;
                c7432dM15959v2.f31094n = null;
                c7432dM15959v2.f31095o = null;
                c7432dM15959v2.f31097q = -1;
                c7432dM15959v2.f31098r = -1;
                c7432dM15959v2.f31096p = AbstractC12324ba.m21854i(0, 0, 0, 0);
                c7432dM15959v2.f31092l = AbstractC12396fa.m21909a(0, 0);
                c7432dM15959v2.f31091k = false;
            }
            if (c7435g.f22173Y) {
                return;
            }
            if (z11) {
                AbstractC1426f.m3131p(c7435g);
            } else {
                AbstractC1426f.m3131p(c7435g);
            }
            if (z11) {
                AbstractC1426f.m3130o(c7435g);
                AbstractC1426f.m3129n(c7435g);
            } else {
                AbstractC1426f.m3130o(c7435g);
                AbstractC1426f.m3129n(c7435g);
            }
            if (z9) {
                AbstractC1426f.m3129n(c7435g);
            }
        }
        c6286c2.getClass();
        z9 = false;
        str = c7435g.f31106Z;
        str2 = this.f1330a;
        if (AbstractC6405j.m14274b(str, str2)) {
            z11 = false;
        } else {
            c7435g.f31106Z = str2;
            c7435g.f31115p2 = null;
            z11 = true;
        }
        c6286c0 = c7435g.f31105V1;
        if (c6286c0 != c6286c2) {
            if (AbstractC6405j.m14274b(c6286c0.f27782b, c6286c2.f27782b)) {
            }
            z12 = false;
            z13 = !z12;
            c7435g.f31105V1 = c6286c2;
            i11 = c7435g.f31111l2;
            i12 = this.f1336g;
            if (i11 != i12) {
                c7435g.f31111l2 = i12;
                z13 = true;
            }
            i13 = c7435g.f31110k2;
            i14 = this.f1335f;
            if (i13 != i14) {
                c7435g.f31110k2 = i14;
                z13 = true;
            }
            z14 = c7435g.f31109j2;
            z15 = this.f1334e;
            if (z14 != z15) {
                c7435g.f31109j2 = z15;
                z13 = true;
            }
            interfaceC7773d = c7435g.f31107h2;
            interfaceC7773d2 = this.f1332c;
            if (!AbstractC6405j.m14274b(interfaceC7773d, interfaceC7773d2)) {
                c7435g.f31107h2 = interfaceC7773d2;
                z13 = true;
            }
            i15 = c7435g.f31108i2;
            i16 = this.f1333d;
            if (i15 == i16) {
                z16 = z13;
            } else {
                c7435g.f31108i2 = i16;
            }
            if (z11) {
                C7432d c7432dM15959v3 = c7435g.m15959v0();
                String str6 = c7435g.f31106Z;
                C6286c0 c6286c6 = c7435g.f31105V1;
                InterfaceC7773d interfaceC7773d6 = c7435g.f31107h2;
                int i116 = c7435g.f31108i2;
                boolean z110 = c7435g.f31109j2;
                int i117 = c7435g.f31110k2;
                int i118 = c7435g.f31111l2;
                c7432dM15959v3.f31081a = str6;
                c7432dM15959v3.f31082b = c6286c6;
                c7432dM15959v3.f31083c = interfaceC7773d6;
                c7432dM15959v3.f31084d = i116;
                c7432dM15959v3.f31085e = z110;
                c7432dM15959v3.f31086f = i117;
                c7432dM15959v3.f31087g = i118;
                c7432dM15959v3.f31090j = null;
                c7432dM15959v3.f31094n = null;
                c7432dM15959v3.f31095o = null;
                c7432dM15959v3.f31097q = -1;
                c7432dM15959v3.f31098r = -1;
                c7432dM15959v3.f31096p = AbstractC12324ba.m21854i(0, 0, 0, 0);
                c7432dM15959v3.f31092l = AbstractC12396fa.m21909a(0, 0);
                c7432dM15959v3.f31091k = false;
            } else {
                C7432d c7432dM15959v4 = c7435g.m15959v0();
                String str7 = c7435g.f31106Z;
                C6286c0 c6286c7 = c7435g.f31105V1;
                InterfaceC7773d interfaceC7773d7 = c7435g.f31107h2;
                int i119 = c7435g.f31108i2;
                boolean z111 = c7435g.f31109j2;
                int i1110 = c7435g.f31110k2;
                int i1111 = c7435g.f31111l2;
                c7432dM15959v4.f31081a = str7;
                c7432dM15959v4.f31082b = c6286c7;
                c7432dM15959v4.f31083c = interfaceC7773d7;
                c7432dM15959v4.f31084d = i119;
                c7432dM15959v4.f31085e = z111;
                c7432dM15959v4.f31086f = i1110;
                c7432dM15959v4.f31087g = i1111;
                c7432dM15959v4.f31090j = null;
                c7432dM15959v4.f31094n = null;
                c7432dM15959v4.f31095o = null;
                c7432dM15959v4.f31097q = -1;
                c7432dM15959v4.f31098r = -1;
                c7432dM15959v4.f31096p = AbstractC12324ba.m21854i(0, 0, 0, 0);
                c7432dM15959v4.f31092l = AbstractC12396fa.m21909a(0, 0);
                c7432dM15959v4.f31091k = false;
            }
            if (c7435g.f22173Y) {
                return;
            }
            if (z11) {
                AbstractC1426f.m3131p(c7435g);
            } else {
                AbstractC1426f.m3131p(c7435g);
            }
            if (z11) {
                AbstractC1426f.m3130o(c7435g);
                AbstractC1426f.m3129n(c7435g);
            } else {
                AbstractC1426f.m3130o(c7435g);
                AbstractC1426f.m3129n(c7435g);
            }
            if (z9) {
                AbstractC1426f.m3129n(c7435g);
            }
        }
        c6286c0.getClass();
        z12 = true;
        z13 = !z12;
        c7435g.f31105V1 = c6286c2;
        i11 = c7435g.f31111l2;
        i12 = this.f1336g;
        if (i11 != i12) {
            c7435g.f31111l2 = i12;
            z13 = true;
        }
        i13 = c7435g.f31110k2;
        i14 = this.f1335f;
        if (i13 != i14) {
            c7435g.f31110k2 = i14;
            z13 = true;
        }
        z14 = c7435g.f31109j2;
        z15 = this.f1334e;
        if (z14 != z15) {
            c7435g.f31109j2 = z15;
            z13 = true;
        }
        interfaceC7773d = c7435g.f31107h2;
        interfaceC7773d2 = this.f1332c;
        if (!AbstractC6405j.m14274b(interfaceC7773d, interfaceC7773d2)) {
            c7435g.f31107h2 = interfaceC7773d2;
            z13 = true;
        }
        i15 = c7435g.f31108i2;
        i16 = this.f1333d;
        if (i15 == i16) {
            z16 = z13;
        } else {
            c7435g.f31108i2 = i16;
        }
        if (z11) {
            C7432d c7432dM15959v5 = c7435g.m15959v0();
            String str8 = c7435g.f31106Z;
            C6286c0 c6286c8 = c7435g.f31105V1;
            InterfaceC7773d interfaceC7773d8 = c7435g.f31107h2;
            int i1112 = c7435g.f31108i2;
            boolean z112 = c7435g.f31109j2;
            int i1113 = c7435g.f31110k2;
            int i1114 = c7435g.f31111l2;
            c7432dM15959v5.f31081a = str8;
            c7432dM15959v5.f31082b = c6286c8;
            c7432dM15959v5.f31083c = interfaceC7773d8;
            c7432dM15959v5.f31084d = i1112;
            c7432dM15959v5.f31085e = z112;
            c7432dM15959v5.f31086f = i1113;
            c7432dM15959v5.f31087g = i1114;
            c7432dM15959v5.f31090j = null;
            c7432dM15959v5.f31094n = null;
            c7432dM15959v5.f31095o = null;
            c7432dM15959v5.f31097q = -1;
            c7432dM15959v5.f31098r = -1;
            c7432dM15959v5.f31096p = AbstractC12324ba.m21854i(0, 0, 0, 0);
            c7432dM15959v5.f31092l = AbstractC12396fa.m21909a(0, 0);
            c7432dM15959v5.f31091k = false;
        } else {
            C7432d c7432dM15959v6 = c7435g.m15959v0();
            String str9 = c7435g.f31106Z;
            C6286c0 c6286c9 = c7435g.f31105V1;
            InterfaceC7773d interfaceC7773d9 = c7435g.f31107h2;
            int i1115 = c7435g.f31108i2;
            boolean z113 = c7435g.f31109j2;
            int i1116 = c7435g.f31110k2;
            int i1117 = c7435g.f31111l2;
            c7432dM15959v6.f31081a = str9;
            c7432dM15959v6.f31082b = c6286c9;
            c7432dM15959v6.f31083c = interfaceC7773d9;
            c7432dM15959v6.f31084d = i1115;
            c7432dM15959v6.f31085e = z113;
            c7432dM15959v6.f31086f = i1116;
            c7432dM15959v6.f31087g = i1117;
            c7432dM15959v6.f31090j = null;
            c7432dM15959v6.f31094n = null;
            c7432dM15959v6.f31095o = null;
            c7432dM15959v6.f31097q = -1;
            c7432dM15959v6.f31098r = -1;
            c7432dM15959v6.f31096p = AbstractC12324ba.m21854i(0, 0, 0, 0);
            c7432dM15959v6.f31092l = AbstractC12396fa.m21909a(0, 0);
            c7432dM15959v6.f31091k = false;
        }
        if (c7435g.f22173Y) {
            return;
        }
        if (z11) {
            AbstractC1426f.m3131p(c7435g);
        } else {
            AbstractC1426f.m3131p(c7435g);
        }
        if (z11) {
            AbstractC1426f.m3130o(c7435g);
            AbstractC1426f.m3129n(c7435g);
        } else {
            AbstractC1426f.m3130o(c7435g);
            AbstractC1426f.m3129n(c7435g);
        }
        if (z9) {
            AbstractC1426f.m3129n(c7435g);
        }
    }

    public final int hashCode() {
        return (((AbstractC0073a.m151c(AbstractC2834b.m8485b(this.f1333d, (this.f1332c.hashCode() + ((this.f1331b.hashCode() + (this.f1330a.hashCode() * 31)) * 31)) * 31, 31), 31, this.f1334e) + this.f1335f) * 31) + this.f1336g) * 31;
    }
}
