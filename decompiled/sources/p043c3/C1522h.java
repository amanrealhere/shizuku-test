package p043c3;

import android.view.View;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.google.protobuf.EnumC1814f0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import p004a3.AbstractC0073a;
import p004a3.C0075c;
import p004a3.C0076d;
import p004a3.C0077e;
import p004a3.C0083k;
import p082d3.C3828c;
import p082d3.C3832g;
import p082d3.C3838m;
import p082d3.C3841p;
import p082d3.EnumC3831f;
import p257k3.AbstractC6317a;
import p474u9.AbstractC10177l0;

/* JADX INFO: renamed from: c3.h */
/* JADX INFO: loaded from: classes.dex */
public class C1522h {

    /* JADX INFO: renamed from: A */
    public int f6126A;

    /* JADX INFO: renamed from: B */
    public float f6127B;

    /* JADX INFO: renamed from: C */
    public final int[] f6128C;

    /* JADX INFO: renamed from: D */
    public float f6129D;

    /* JADX INFO: renamed from: E */
    public boolean f6130E;

    /* JADX INFO: renamed from: F */
    public int f6131F;

    /* JADX INFO: renamed from: G */
    public int f6132G;

    /* JADX INFO: renamed from: H */
    public final C1519e f6133H;

    /* JADX INFO: renamed from: I */
    public final C1519e f6134I;

    /* JADX INFO: renamed from: J */
    public final C1519e f6135J;

    /* JADX INFO: renamed from: K */
    public final C1519e f6136K;

    /* JADX INFO: renamed from: L */
    public final C1519e f6137L;

    /* JADX INFO: renamed from: M */
    public final C1519e f6138M;

    /* JADX INFO: renamed from: N */
    public final C1519e f6139N;

    /* JADX INFO: renamed from: O */
    public final C1519e f6140O;

    /* JADX INFO: renamed from: P */
    public final C1519e[] f6141P;

    /* JADX INFO: renamed from: Q */
    public final ArrayList f6142Q;

    /* JADX INFO: renamed from: R */
    public final boolean[] f6143R;

    /* JADX INFO: renamed from: S */
    public final EnumC1521g[] f6144S;

    /* JADX INFO: renamed from: T */
    public C1522h f6145T;

    /* JADX INFO: renamed from: U */
    public int f6146U;

    /* JADX INFO: renamed from: V */
    public int f6147V;

    /* JADX INFO: renamed from: W */
    public float f6148W;

    /* JADX INFO: renamed from: X */
    public int f6149X;

    /* JADX INFO: renamed from: Y */
    public int f6150Y;

    /* JADX INFO: renamed from: Z */
    public int f6151Z;

    /* JADX INFO: renamed from: a0 */
    public int f6153a0;

    /* JADX INFO: renamed from: b */
    public C3828c f6154b;

    /* JADX INFO: renamed from: b0 */
    public int f6155b0;

    /* JADX INFO: renamed from: c */
    public C3828c f6156c;

    /* JADX INFO: renamed from: c0 */
    public int f6157c0;

    /* JADX INFO: renamed from: d0 */
    public float f6159d0;

    /* JADX INFO: renamed from: e0 */
    public float f6161e0;

    /* JADX INFO: renamed from: f0 */
    public View f6163f0;

    /* JADX INFO: renamed from: g0 */
    public int f6165g0;

    /* JADX INFO: renamed from: h0 */
    public String f6167h0;

    /* JADX INFO: renamed from: i0 */
    public int f6169i0;

    /* JADX INFO: renamed from: j */
    public String f6170j;

    /* JADX INFO: renamed from: j0 */
    public int f6171j0;

    /* JADX INFO: renamed from: k */
    public boolean f6172k;

    /* JADX INFO: renamed from: k0 */
    public final float[] f6173k0;

    /* JADX INFO: renamed from: l */
    public boolean f6174l;

    /* JADX INFO: renamed from: l0 */
    public final C1522h[] f6175l0;

    /* JADX INFO: renamed from: m */
    public boolean f6176m;

    /* JADX INFO: renamed from: m0 */
    public final C1522h[] f6177m0;

    /* JADX INFO: renamed from: n */
    public boolean f6178n;

    /* JADX INFO: renamed from: n0 */
    public int f6179n0;

    /* JADX INFO: renamed from: o */
    public int f6180o;

    /* JADX INFO: renamed from: o0 */
    public int f6181o0;

    /* JADX INFO: renamed from: p */
    public int f6182p;

    /* JADX INFO: renamed from: q */
    public int f6183q;

    /* JADX INFO: renamed from: r */
    public int f6184r;

    /* JADX INFO: renamed from: s */
    public int f6185s;

    /* JADX INFO: renamed from: t */
    public final int[] f6186t;

    /* JADX INFO: renamed from: u */
    public int f6187u;

    /* JADX INFO: renamed from: v */
    public int f6188v;

    /* JADX INFO: renamed from: w */
    public float f6189w;

    /* JADX INFO: renamed from: x */
    public int f6190x;

    /* JADX INFO: renamed from: y */
    public int f6191y;

    /* JADX INFO: renamed from: z */
    public float f6192z;

    /* JADX INFO: renamed from: a */
    public boolean f6152a = false;

    /* JADX INFO: renamed from: d */
    public C3838m f6158d = null;

    /* JADX INFO: renamed from: e */
    public C3841p f6160e = null;

    /* JADX INFO: renamed from: f */
    public final boolean[] f6162f = {true, true};

    /* JADX INFO: renamed from: g */
    public boolean f6164g = true;

    /* JADX INFO: renamed from: h */
    public int f6166h = -1;

    /* JADX INFO: renamed from: i */
    public int f6168i = -1;

    public C1522h() {
        new HashMap();
        this.f6172k = false;
        this.f6174l = false;
        this.f6176m = false;
        this.f6178n = false;
        this.f6180o = -1;
        this.f6182p = -1;
        this.f6183q = 0;
        this.f6184r = 0;
        this.f6185s = 0;
        this.f6186t = new int[2];
        this.f6187u = 0;
        this.f6188v = 0;
        this.f6189w = 1.0f;
        this.f6190x = 0;
        this.f6191y = 0;
        this.f6192z = 1.0f;
        this.f6126A = -1;
        this.f6127B = 1.0f;
        this.f6128C = new int[]{EnumC1814f0.EDITION_MAX_VALUE, EnumC1814f0.EDITION_MAX_VALUE};
        this.f6129D = 0.0f;
        this.f6130E = false;
        this.f6131F = 0;
        this.f6132G = 0;
        C1519e c1519e = new C1519e(this, EnumC1518d.LEFT);
        this.f6133H = c1519e;
        C1519e c1519e2 = new C1519e(this, EnumC1518d.TOP);
        this.f6134I = c1519e2;
        C1519e c1519e3 = new C1519e(this, EnumC1518d.RIGHT);
        this.f6135J = c1519e3;
        C1519e c1519e4 = new C1519e(this, EnumC1518d.BOTTOM);
        this.f6136K = c1519e4;
        C1519e c1519e5 = new C1519e(this, EnumC1518d.BASELINE);
        this.f6137L = c1519e5;
        C1519e c1519e6 = new C1519e(this, EnumC1518d.CENTER_X);
        this.f6138M = c1519e6;
        C1519e c1519e7 = new C1519e(this, EnumC1518d.CENTER_Y);
        this.f6139N = c1519e7;
        C1519e c1519e8 = new C1519e(this, EnumC1518d.CENTER);
        this.f6140O = c1519e8;
        this.f6141P = new C1519e[]{c1519e, c1519e3, c1519e2, c1519e4, c1519e5, c1519e8};
        ArrayList arrayList = new ArrayList();
        this.f6142Q = arrayList;
        this.f6143R = new boolean[2];
        EnumC1521g enumC1521g = EnumC1521g.FIXED;
        this.f6144S = new EnumC1521g[]{enumC1521g, enumC1521g};
        this.f6145T = null;
        this.f6146U = 0;
        this.f6147V = 0;
        this.f6148W = 0.0f;
        this.f6149X = -1;
        this.f6150Y = 0;
        this.f6151Z = 0;
        this.f6153a0 = 0;
        this.f6159d0 = 0.5f;
        this.f6161e0 = 0.5f;
        this.f6165g0 = 0;
        this.f6167h0 = null;
        this.f6169i0 = 0;
        this.f6171j0 = 0;
        this.f6173k0 = new float[]{-1.0f, -1.0f};
        this.f6175l0 = new C1522h[]{null, null};
        this.f6177m0 = new C1522h[]{null, null};
        this.f6179n0 = -1;
        this.f6181o0 = -1;
        arrayList.add(c1519e);
        arrayList.add(c1519e2);
        arrayList.add(c1519e3);
        arrayList.add(c1519e4);
        arrayList.add(c1519e6);
        arrayList.add(c1519e7);
        arrayList.add(c1519e8);
        arrayList.add(c1519e5);
    }

    /* JADX INFO: renamed from: D */
    public static void m3365D(int i11, int i12, String str, StringBuilder sb2) {
        if (i11 == i12) {
            return;
        }
        sb2.append(str);
        sb2.append(" :   ");
        sb2.append(i11);
        sb2.append(",\n");
    }

    /* JADX INFO: renamed from: E */
    public static void m3366E(StringBuilder sb2, String str, float f11, float f12) {
        if (f11 == f12) {
            return;
        }
        sb2.append(str);
        sb2.append(" :   ");
        sb2.append(f11);
        sb2.append(",\n");
    }

    /* JADX INFO: renamed from: m */
    public static void m3367m(StringBuilder sb2, String str, int i11, int i12, int i13, int i14, int i15, float f11) {
        sb2.append(str);
        sb2.append(" :  {\n");
        m3365D(i11, 0, "      size", sb2);
        m3365D(i12, 0, "      min", sb2);
        m3365D(i13, EnumC1814f0.EDITION_MAX_VALUE, "      max", sb2);
        m3365D(i14, 0, "      matchMin", sb2);
        m3365D(i15, 0, "      matchDef", sb2);
        m3366E(sb2, "      matchPercent", f11, 1.0f);
        sb2.append("    },\n");
    }

    /* JADX INFO: renamed from: n */
    public static void m3368n(StringBuilder sb2, String str, C1519e c1519e) {
        if (c1519e.f6120f == null) {
            return;
        }
        AbstractC10177l0.m19458x(sb2, "    ", str, " : [ '");
        sb2.append(c1519e.f6120f);
        sb2.append("'");
        if (c1519e.f6122h != Integer.MIN_VALUE || c1519e.f6121g != 0) {
            sb2.append(",");
            sb2.append(c1519e.f6121g);
            if (c1519e.f6122h != Integer.MIN_VALUE) {
                sb2.append(",");
                sb2.append(c1519e.f6122h);
                sb2.append(",");
            }
        }
        sb2.append(" ] ,\n");
    }

    /* JADX INFO: renamed from: A */
    public void mo3369A() {
        this.f6133H.m3362g();
        this.f6134I.m3362g();
        this.f6135J.m3362g();
        this.f6136K.m3362g();
        this.f6137L.m3362g();
        this.f6138M.m3362g();
        this.f6139N.m3362g();
        this.f6140O.m3362g();
        this.f6145T = null;
        this.f6129D = 0.0f;
        this.f6146U = 0;
        this.f6147V = 0;
        this.f6148W = 0.0f;
        this.f6149X = -1;
        this.f6150Y = 0;
        this.f6151Z = 0;
        this.f6153a0 = 0;
        this.f6155b0 = 0;
        this.f6157c0 = 0;
        this.f6159d0 = 0.5f;
        this.f6161e0 = 0.5f;
        EnumC1521g enumC1521g = EnumC1521g.FIXED;
        EnumC1521g[] enumC1521gArr = this.f6144S;
        enumC1521gArr[0] = enumC1521g;
        enumC1521gArr[1] = enumC1521g;
        this.f6163f0 = null;
        this.f6165g0 = 0;
        this.f6169i0 = 0;
        this.f6171j0 = 0;
        float[] fArr = this.f6173k0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.f6180o = -1;
        this.f6182p = -1;
        int[] iArr = this.f6128C;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.f6184r = 0;
        this.f6185s = 0;
        this.f6189w = 1.0f;
        this.f6192z = 1.0f;
        this.f6188v = EnumC1814f0.EDITION_MAX_VALUE;
        this.f6191y = EnumC1814f0.EDITION_MAX_VALUE;
        this.f6187u = 0;
        this.f6190x = 0;
        this.f6126A = -1;
        this.f6127B = 1.0f;
        boolean[] zArr = this.f6162f;
        zArr[0] = true;
        zArr[1] = true;
        boolean[] zArr2 = this.f6143R;
        zArr2[0] = false;
        zArr2[1] = false;
        this.f6164g = true;
        int[] iArr2 = this.f6186t;
        iArr2[0] = 0;
        iArr2[1] = 0;
        this.f6166h = -1;
        this.f6168i = -1;
    }

    /* JADX INFO: renamed from: B */
    public final void m3370B() {
        this.f6172k = false;
        this.f6174l = false;
        this.f6176m = false;
        this.f6178n = false;
        ArrayList arrayList = this.f6142Q;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            C1519e c1519e = (C1519e) arrayList.get(i11);
            c1519e.f6117c = false;
            c1519e.f6116b = 0;
        }
    }

    /* JADX INFO: renamed from: C */
    public void mo3371C(C0076d c0076d) {
        this.f6133H.m3363h();
        this.f6134I.m3363h();
        this.f6135J.m3363h();
        this.f6136K.m3363h();
        this.f6137L.m3363h();
        this.f6140O.m3363h();
        this.f6138M.m3363h();
        this.f6139N.m3363h();
    }

    /* JADX INFO: renamed from: F */
    public final void m3372F(int i11, int i12) {
        if (this.f6172k) {
            return;
        }
        this.f6133H.m3364i(i11);
        this.f6135J.m3364i(i12);
        this.f6150Y = i11;
        this.f6146U = i12 - i11;
        this.f6172k = true;
    }

    /* JADX INFO: renamed from: G */
    public final void m3373G(int i11, int i12) {
        if (this.f6174l) {
            return;
        }
        this.f6134I.m3364i(i11);
        this.f6136K.m3364i(i12);
        this.f6151Z = i11;
        this.f6147V = i12 - i11;
        if (this.f6130E) {
            this.f6137L.m3364i(i11 + this.f6153a0);
        }
        this.f6174l = true;
    }

    /* JADX INFO: renamed from: H */
    public final void m3374H(int i11) {
        this.f6147V = i11;
        int i12 = this.f6157c0;
        if (i11 < i12) {
            this.f6147V = i12;
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m3375I(EnumC1521g enumC1521g) {
        this.f6144S[0] = enumC1521g;
    }

    /* JADX INFO: renamed from: J */
    public final void m3376J(EnumC1521g enumC1521g) {
        this.f6144S[1] = enumC1521g;
    }

    /* JADX INFO: renamed from: K */
    public final void m3377K(int i11) {
        this.f6146U = i11;
        int i12 = this.f6155b0;
        if (i11 < i12) {
            this.f6146U = i12;
        }
    }

    /* JADX INFO: renamed from: L */
    public void mo3378L(boolean z9, boolean z11) {
        int i11;
        int i12;
        C3838m c3838m = this.f6158d;
        boolean z12 = z9 & c3838m.f20371g;
        C3841p c3841p = this.f6160e;
        boolean z13 = z11 & c3841p.f20371g;
        int i13 = c3838m.f20372h.f20343g;
        int i14 = c3841p.f20372h.f20343g;
        int i15 = c3838m.f20373i.f20343g;
        int i16 = c3841p.f20373i.f20343g;
        int i17 = i16 - i14;
        if (i15 - i13 < 0 || i17 < 0 || i13 == Integer.MIN_VALUE || i13 == Integer.MAX_VALUE || i14 == Integer.MIN_VALUE || i14 == Integer.MAX_VALUE || i15 == Integer.MIN_VALUE || i15 == Integer.MAX_VALUE || i16 == Integer.MIN_VALUE || i16 == Integer.MAX_VALUE) {
            i15 = 0;
            i16 = 0;
            i13 = 0;
            i14 = 0;
        }
        int i18 = i15 - i13;
        int i19 = i16 - i14;
        if (z12) {
            this.f6150Y = i13;
        }
        if (z13) {
            this.f6151Z = i14;
        }
        if (this.f6165g0 == 8) {
            this.f6146U = 0;
            this.f6147V = 0;
            return;
        }
        EnumC1521g[] enumC1521gArr = this.f6144S;
        if (z12) {
            if (enumC1521gArr[0] == EnumC1521g.FIXED && i18 < (i12 = this.f6146U)) {
                i18 = i12;
            }
            this.f6146U = i18;
            int i21 = this.f6155b0;
            if (i18 < i21) {
                this.f6146U = i21;
            }
        }
        if (z13) {
            if (enumC1521gArr[1] == EnumC1521g.FIXED && i19 < (i11 = this.f6147V)) {
                i19 = i11;
            }
            this.f6147V = i19;
            int i22 = this.f6157c0;
            if (i19 < i22) {
                this.f6147V = i22;
            }
        }
    }

    /* JADX INFO: renamed from: M */
    public void mo3379M(C0077e c0077e, boolean z9) {
        int i11;
        int i12;
        C3841p c3841p;
        C3838m c3838m;
        c0077e.getClass();
        int iM232n = C0077e.m232n(this.f6133H);
        int iM232n2 = C0077e.m232n(this.f6134I);
        int iM232n3 = C0077e.m232n(this.f6135J);
        int iM232n4 = C0077e.m232n(this.f6136K);
        if (z9 && (c3838m = this.f6158d) != null) {
            C3832g c3832g = c3838m.f20372h;
            if (c3832g.f20346j) {
                C3832g c3832g2 = c3838m.f20373i;
                if (c3832g2.f20346j) {
                    iM232n = c3832g.f20343g;
                    iM232n3 = c3832g2.f20343g;
                }
            }
        }
        if (z9 && (c3841p = this.f6160e) != null) {
            C3832g c3832g3 = c3841p.f20372h;
            if (c3832g3.f20346j) {
                C3832g c3832g4 = c3841p.f20373i;
                if (c3832g4.f20346j) {
                    iM232n2 = c3832g3.f20343g;
                    iM232n4 = c3832g4.f20343g;
                }
            }
        }
        int i13 = iM232n4 - iM232n2;
        if (iM232n3 - iM232n < 0 || i13 < 0 || iM232n == Integer.MIN_VALUE || iM232n == Integer.MAX_VALUE || iM232n2 == Integer.MIN_VALUE || iM232n2 == Integer.MAX_VALUE || iM232n3 == Integer.MIN_VALUE || iM232n3 == Integer.MAX_VALUE || iM232n4 == Integer.MIN_VALUE || iM232n4 == Integer.MAX_VALUE) {
            iM232n = 0;
            iM232n2 = 0;
            iM232n3 = 0;
            iM232n4 = 0;
        }
        int i14 = iM232n3 - iM232n;
        int i15 = iM232n4 - iM232n2;
        this.f6150Y = iM232n;
        this.f6151Z = iM232n2;
        if (this.f6165g0 == 8) {
            this.f6146U = 0;
            this.f6147V = 0;
            return;
        }
        EnumC1521g[] enumC1521gArr = this.f6144S;
        EnumC1521g enumC1521g = enumC1521gArr[0];
        EnumC1521g enumC1521g2 = EnumC1521g.FIXED;
        if (enumC1521g == enumC1521g2 && i14 < (i12 = this.f6146U)) {
            i14 = i12;
        }
        if (enumC1521gArr[1] == enumC1521g2 && i15 < (i11 = this.f6147V)) {
            i15 = i11;
        }
        this.f6146U = i14;
        this.f6147V = i15;
        int i16 = this.f6157c0;
        if (i15 < i16) {
            this.f6147V = i16;
        }
        int i17 = this.f6155b0;
        if (i14 < i17) {
            this.f6146U = i17;
        }
        int i18 = this.f6188v;
        if (i18 > 0 && enumC1521g == EnumC1521g.MATCH_CONSTRAINT) {
            this.f6146U = Math.min(this.f6146U, i18);
        }
        int i19 = this.f6191y;
        if (i19 > 0 && enumC1521gArr[1] == EnumC1521g.MATCH_CONSTRAINT) {
            this.f6147V = Math.min(this.f6147V, i19);
        }
        int i21 = this.f6146U;
        if (i14 != i21) {
            this.f6166h = i21;
        }
        int i22 = this.f6147V;
        if (i15 != i22) {
            this.f6168i = i22;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3380a(C1523i c1523i, C0077e c0077e, HashSet hashSet, int i11, boolean z9) {
        if (z9) {
            if (!hashSet.contains(this)) {
                return;
            }
            AbstractC1526l.m3409b(c1523i, c0077e, this);
            hashSet.remove(this);
            mo3352b(c0077e, c1523i.m3405S(64));
        }
        if (i11 == 0) {
            HashSet hashSet2 = this.f6133H.f6115a;
            if (hashSet2 != null) {
                Iterator it = hashSet2.iterator();
                while (it.hasNext()) {
                    ((C1519e) it.next()).f6118d.m3380a(c1523i, c0077e, hashSet, i11, true);
                }
            }
            HashSet hashSet3 = this.f6135J.f6115a;
            if (hashSet3 != null) {
                Iterator it2 = hashSet3.iterator();
                while (it2.hasNext()) {
                    ((C1519e) it2.next()).f6118d.m3380a(c1523i, c0077e, hashSet, i11, true);
                }
                return;
            }
            return;
        }
        HashSet hashSet4 = this.f6134I.f6115a;
        if (hashSet4 != null) {
            Iterator it3 = hashSet4.iterator();
            while (it3.hasNext()) {
                ((C1519e) it3.next()).f6118d.m3380a(c1523i, c0077e, hashSet, i11, true);
            }
        }
        HashSet hashSet5 = this.f6136K.f6115a;
        if (hashSet5 != null) {
            Iterator it4 = hashSet5.iterator();
            while (it4.hasNext()) {
                ((C1519e) it4.next()).f6118d.m3380a(c1523i, c0077e, hashSet, i11, true);
            }
        }
        HashSet hashSet6 = this.f6137L.f6115a;
        if (hashSet6 != null) {
            Iterator it5 = hashSet6.iterator();
            while (it5.hasNext()) {
                ((C1519e) it5.next()).f6118d.m3380a(c1523i, c0077e, hashSet, i11, true);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:122:0x0205  */
    /* JADX WARN: Code duplicated, block: B:126:0x020d  */
    /* JADX WARN: Code duplicated, block: B:129:0x0216  */
    /* JADX WARN: Code duplicated, block: B:131:0x021c  */
    /* JADX WARN: Code duplicated, block: B:132:0x0227  */
    /* JADX WARN: Code duplicated, block: B:135:0x0233  */
    /* JADX WARN: Code duplicated, block: B:136:0x023c  */
    /* JADX WARN: Code duplicated, block: B:146:0x0262  */
    /* JADX WARN: Code duplicated, block: B:158:0x028c  */
    /* JADX WARN: Code duplicated, block: B:162:0x029b  */
    /* JADX WARN: Code duplicated, block: B:165:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:166:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:169:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:171:0x02be  */
    /* JADX WARN: Code duplicated, block: B:174:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:176:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:179:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:181:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:184:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:188:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:251:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:253:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:25:0x0063  */
    /* JADX WARN: Code duplicated, block: B:260:0x03cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:261:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:273:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:277:0x0411  */
    /* JADX WARN: Code duplicated, block: B:279:0x0416 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:27:0x006f  */
    /* JADX WARN: Code duplicated, block: B:281:0x041a  */
    /* JADX WARN: Code duplicated, block: B:284:0x041e  */
    /* JADX WARN: Code duplicated, block: B:289:0x042a  */
    /* JADX WARN: Code duplicated, block: B:292:0x0433  */
    /* JADX WARN: Code duplicated, block: B:295:0x043a  */
    /* JADX WARN: Code duplicated, block: B:297:0x043e  */
    /* JADX WARN: Code duplicated, block: B:300:0x045a  */
    /* JADX WARN: Code duplicated, block: B:336:0x0549  */
    /* JADX WARN: Code duplicated, block: B:338:0x055f  */
    /* JADX WARN: Code duplicated, block: B:354:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:357:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:359:0x05c3  */
    /* JADX WARN: Code duplicated, block: B:381:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:383:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:385:0x0611  */
    /* JADX WARN: Code duplicated, block: B:387:0x061e  */
    /* JADX WARN: Code duplicated, block: B:389:0x0622  */
    /* JADX WARN: Code duplicated, block: B:390:0x062a  */
    /* JADX WARN: Code duplicated, block: B:396:0x0685  */
    /* JADX WARN: Code duplicated, block: B:398:0x068b  */
    /* JADX WARN: Code duplicated, block: B:39:0x0093  */
    /* JADX WARN: Code duplicated, block: B:400:0x0692  */
    /* JADX WARN: Code duplicated, block: B:401:0x06bb  */
    /* JADX WARN: Code duplicated, block: B:404:0x06e9  */
    /* JADX WARN: Code duplicated, block: B:407:0x008a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x009f  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00db  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:68:0x0110  */
    /* JADX WARN: Code duplicated, block: B:72:0x0120  */
    /* JADX WARN: Code duplicated, block: B:76:0x012a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0142  */
    /* JADX WARN: Code duplicated, block: B:83:0x014d  */
    /* JADX WARN: Code duplicated, block: B:87:0x0165  */
    /* JADX WARN: Code duplicated, block: B:90:0x0170  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v67 */
    /* JADX WARN: Type inference failed for: r12v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r17v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r17v9, types: [boolean] */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r19v14 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r20v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r22v8 */
    /* JADX WARN: Type inference failed for: r27v3 */
    /* JADX WARN: Type inference failed for: r27v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r27v6 */
    /* JADX WARN: Type inference failed for: r27v7 */
    /* JADX WARN: Type inference failed for: r27v8 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r4v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r60v0, types: [c3.h] */
    /* JADX INFO: renamed from: b */
    public void mo3352b(C0077e c0077e, boolean z9) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean[] zArr;
        int i16;
        int i17;
        boolean z11;
        HashSet hashSet;
        C1522h c1522h;
        C1523i c1523i;
        WeakReference weakReference;
        WeakReference weakReference2;
        C1522h c1522h2;
        C1523i c1523i2;
        WeakReference weakReference3;
        WeakReference weakReference4;
        boolean[] zArr2;
        C1519e c1519e;
        boolean[] zArr3;
        ?? r12;
        boolean z12;
        int i18;
        int i19;
        int i21;
        int i22;
        int i23;
        EnumC1521g enumC1521g;
        EnumC1521g enumC1521g2;
        boolean z13;
        EnumC1521g enumC1521g3;
        boolean z14;
        float f11;
        int i24;
        int i25;
        C0083k c0083k;
        C0083k c0083k2;
        int i26;
        int i27;
        int i28;
        boolean z15;
        int i29;
        boolean z16;
        EnumC1521g enumC1521g4;
        EnumC1521g enumC1521g5;
        boolean z17;
        C1519e c1519e2;
        int i31;
        C1519e c1519e3;
        int i32;
        ?? r19;
        ?? r5;
        ?? r11;
        C0083k c0083k3;
        C0083k c0083k4;
        C0083k c0083k5;
        int i33;
        int i34;
        int i35;
        int i36;
        C0083k c0083k6;
        C1519e c1519e4;
        ?? r27;
        C3841p c3841p;
        C1519e c1519e5;
        C3838m c3838m;
        int i37;
        int i38;
        int i39;
        ?? M3397v;
        boolean zM3398w;
        C3838m c3838m2;
        C3841p c3841p2;
        boolean z18;
        ArrayList arrayList;
        int size;
        int i41;
        HashSet hashSet2;
        C0077e c0077e2 = c0077e;
        C1519e c1519e6 = this.f6133H;
        C0083k c0083kM243k = c0077e2.m243k(c1519e6);
        C1519e c1519e7 = this.f6135J;
        C0083k c0083kM243k2 = c0077e2.m243k(c1519e7);
        C1519e c1519e8 = this.f6134I;
        C0083k c0083kM243k3 = c0077e2.m243k(c1519e8);
        C1519e c1519e9 = this.f6136K;
        C0083k c0083kM243k4 = c0077e2.m243k(c1519e9);
        C1519e c1519e10 = this.f6137L;
        C0083k c0083kM243k5 = c0077e2.m243k(c1519e10);
        C1522h c1522h3 = this.f6145T;
        if (c1522h3 != null) {
            EnumC1521g[] enumC1521gArr = c1522h3.f6144S;
            i12 = 0;
            EnumC1521g enumC1521g6 = enumC1521gArr[0];
            EnumC1521g enumC1521g7 = EnumC1521g.WRAP_CONTENT;
            i13 = enumC1521g6 == enumC1521g7 ? 1 : 0;
            i14 = enumC1521gArr[1] == enumC1521g7 ? 1 : 0;
            int i42 = this.f6183q;
            i11 = 1;
            if (i42 == 1) {
                i14 = 0;
            } else if (i42 == 2) {
                i13 = 0;
            } else if (i42 == 3) {
            }
            i15 = this.f6165g0;
            zArr = this.f6143R;
            i16 = i14;
            if (i15 == 8) {
                arrayList = this.f6142Q;
                size = arrayList.size();
                i17 = i13;
                i41 = i12;
                while (true) {
                    if (i41 < size) {
                        if (!zArr[i12] || zArr[i11]) {
                            break;
                            break;
                        }
                        return;
                    }
                    int i43 = size;
                    hashSet2 = ((C1519e) arrayList.get(i41)).f6115a;
                    if (hashSet2 != null && hashSet2.size() > 0) {
                        break;
                    }
                    i41++;
                    size = i43;
                }
            } else {
                i17 = i13;
            }
            z11 = this.f6172k;
            if (z11 || this.f6174l) {
                if (z11) {
                    c0077e2.m236d(c0083kM243k, this.f6150Y);
                    c0077e2.m236d(c0083kM243k2, this.f6150Y + this.f6146U);
                    if (i17 != 0 && (c1522h2 = this.f6145T) != null) {
                        c1523i2 = (C1523i) c1522h2;
                        weakReference3 = c1523i2.f6199G0;
                        if (weakReference3 != null || weakReference3.get() == null || c1519e6.m3358c() > ((C1519e) c1523i2.f6199G0.get()).m3358c()) {
                            c1523i2.f6199G0 = new WeakReference(c1519e6);
                        }
                        weakReference4 = c1523i2.f6201I0;
                        if (weakReference4 != null || weakReference4.get() == null || c1519e7.m3358c() > ((C1519e) c1523i2.f6201I0.get()).m3358c()) {
                            c1523i2.f6201I0 = new WeakReference(c1519e7);
                        }
                    }
                }
                if (this.f6174l) {
                    c0077e2.m236d(c0083kM243k3, this.f6151Z);
                    c0077e2.m236d(c0083kM243k4, this.f6151Z + this.f6147V);
                    hashSet = c1519e10.f6115a;
                    if (hashSet != null && hashSet.size() > 0) {
                        c0077e2.m236d(c0083kM243k5, this.f6151Z + this.f6153a0);
                    }
                    if (i16 != 0 && (c1522h = this.f6145T) != null) {
                        c1523i = (C1523i) c1522h;
                        weakReference = c1523i.f6198F0;
                        if (weakReference != null || weakReference.get() == null || c1519e8.m3358c() > ((C1519e) c1523i.f6198F0.get()).m3358c()) {
                            c1523i.f6198F0 = new WeakReference(c1519e8);
                        }
                        weakReference2 = c1523i.f6200H0;
                        if (weakReference2 != null || weakReference2.get() == null || c1519e9.m3358c() > ((C1519e) c1523i.f6200H0.get()).m3358c()) {
                            c1523i.f6200H0 = new WeakReference(c1519e9);
                        }
                    }
                }
                if (this.f6172k && this.f6174l) {
                    ?? r13 = i12;
                    this.f6172k = r13;
                    this.f6174l = r13;
                    return;
                }
            }
            zArr2 = this.f6162f;
            if (z9 || (c3838m2 = this.f6158d) == null || (c3841p2 = this.f6160e) == null) {
                c1519e = c1519e10;
                zArr3 = zArr2;
            } else {
                c1519e = c1519e10;
                C3832g c3832g = c3838m2.f20372h;
                zArr3 = zArr2;
                if (c3832g.f20346j && c3838m2.f20373i.f20346j && c3841p2.f20372h.f20346j && c3841p2.f20373i.f20346j) {
                    c0077e2.m236d(c0083kM243k, c3832g.f20343g);
                    c0077e2.m236d(c0083kM243k2, this.f6158d.f20373i.f20343g);
                    c0077e2.m236d(c0083kM243k3, this.f6160e.f20372h.f20343g);
                    c0077e2.m236d(c0083kM243k4, this.f6160e.f20373i.f20343g);
                    c0077e2.m236d(c0083kM243k5, this.f6160e.f20356k.f20343g);
                    if (this.f6145T == null) {
                        z18 = false;
                    } else {
                        if (i17 != 0 && zArr3[0] && !m3397v()) {
                            c0077e2.m238f(c0077e2.m243k(this.f6145T.f6135J), c0083kM243k2, 0, 8);
                        }
                        if (i16 == 0 || !zArr3[i11] || m3398w()) {
                            z18 = false;
                        } else {
                            z18 = false;
                            c0077e2.m238f(c0077e2.m243k(this.f6145T.f6136K), c0083kM243k4, 0, 8);
                        }
                    }
                    this.f6172k = z18;
                    this.f6174l = z18;
                    return;
                }
            }
            if (this.f6145T != null) {
                if (m3396u(0)) {
                    ((C1523i) this.f6145T).m3401N(this, 0);
                    int i44 = i11;
                    i39 = i44 == true ? 1 : 0;
                    M3397v = i44;
                } else {
                    i39 = i11;
                    M3397v = m3397v();
                }
                if (m3396u(i39)) {
                    ((C1523i) this.f6145T).m3401N(this, i39);
                    zM3398w = true;
                } else {
                    zM3398w = m3398w();
                }
                if (M3397v != 0 && i17 != 0 && this.f6165g0 != 8 && c1519e6.f6120f == null && c1519e7.f6120f == null) {
                    c0077e2.m238f(c0077e2.m243k(this.f6145T.f6135J), c0083kM243k2, 0, 1);
                }
                if (!zM3398w && i16 != 0 && this.f6165g0 != 8 && c1519e8.f6120f == null && c1519e9.f6120f == null && c1519e == null) {
                    c0077e2.m238f(c0077e2.m243k(this.f6145T.f6136K), c0083kM243k4, 0, 1);
                }
                z12 = zM3398w;
                r12 = M3397v;
            } else {
                c1519e6 = c1519e6;
                r12 = 0;
                z12 = false;
            }
            i18 = this.f6146U;
            i19 = this.f6155b0;
            if (i18 >= i19) {
                i19 = i18;
            }
            i21 = this.f6147V;
            i22 = this.f6157c0;
            if (i21 < i22) {
                i23 = i22;
            } else {
                i23 = i21;
            }
            EnumC1521g[] enumC1521gArr2 = this.f6144S;
            enumC1521g = enumC1521gArr2[0];
            enumC1521g2 = EnumC1521g.MATCH_CONSTRAINT;
            if (enumC1521g != enumC1521g2) {
                z13 = true;
            } else {
                z13 = false;
            }
            enumC1521g3 = enumC1521gArr2[1];
            if (enumC1521g3 != enumC1521g2) {
                z14 = true;
            } else {
                z14 = false;
            }
            int i45 = this.f6149X;
            this.f6126A = i45;
            f11 = this.f6148W;
            this.f6127B = f11;
            i24 = this.f6184r;
            i25 = this.f6185s;
            if (f11 > 0.0f) {
                c0083k = c0083kM243k4;
                if (this.f6165g0 != 8) {
                    if (enumC1521g == enumC1521g2 || i24 != 0) {
                        i27 = i24;
                    } else {
                        i27 = 3;
                    }
                    if (enumC1521g3 == enumC1521g2 || i25 != 0) {
                        i38 = i25;
                    } else {
                        i38 = 3;
                    }
                    if (enumC1521g != enumC1521g2 && enumC1521g3 == enumC1521g2) {
                        c0083k2 = c0083kM243k5;
                        if (i27 == 3 && i38 == 3) {
                            if (i45 == -1) {
                                if (z13 && !z14) {
                                    this.f6126A = 0;
                                } else if (!z13 && z14) {
                                    this.f6126A = 1;
                                    if (i45 == -1) {
                                        this.f6127B = 1.0f / f11;
                                    }
                                }
                            }
                            if (this.f6126A == 0 && (!c1519e8.m3361f() || !c1519e9.m3361f())) {
                                this.f6126A = 1;
                            } else if (this.f6126A == 1 && (!c1519e6.m3361f() || !c1519e7.m3361f())) {
                                this.f6126A = 0;
                            }
                            if (this.f6126A == -1 && (!c1519e8.m3361f() || !c1519e9.m3361f() || !c1519e6.m3361f() || !c1519e7.m3361f())) {
                                if (c1519e8.m3361f() && c1519e9.m3361f()) {
                                    this.f6126A = 0;
                                } else if (c1519e6.m3361f() && c1519e7.m3361f()) {
                                    this.f6127B = 1.0f / this.f6127B;
                                    this.f6126A = 1;
                                }
                            }
                            if (this.f6126A == -1) {
                                int i46 = this.f6187u;
                                if (i46 > 0 && this.f6190x == 0) {
                                    this.f6126A = 0;
                                } else if (i46 == 0 && this.f6190x > 0) {
                                    this.f6127B = 1.0f / this.f6127B;
                                    this.f6126A = 1;
                                }
                            }
                        }
                        c1519e = c1519e;
                        i26 = i23;
                        z15 = true;
                        i28 = i38;
                        int[] iArr = this.f6186t;
                        iArr[0] = i27;
                        iArr[1] = i28;
                        if (z15) {
                            int i47 = this.f6126A;
                            i29 = -1;
                            boolean z19 = i47 != 0 || i47 == -1;
                            if (z15 || !((i37 = this.f6126A) == 1 || i37 == i29)) {
                                z16 = false;
                            } else {
                                z16 = true;
                            }
                            enumC1521g4 = enumC1521gArr2[0];
                            enumC1521g5 = EnumC1521g.WRAP_CONTENT;
                            if (enumC1521g4 == enumC1521g5 || !(this instanceof C1523i)) {
                                z17 = false;
                            } else {
                                z17 = true;
                            }
                            if (z17) {
                                i19 = 0;
                            }
                            c1519e2 = this.f6140O;
                            boolean z21 = !c1519e2.m3361f();
                            boolean z22 = zArr[0];
                            boolean z23 = zArr[1];
                            i31 = this.f6180o;
                            int[] iArr2 = this.f6128C;
                            if (i31 == 2 && !this.f6172k) {
                                if (z9 && (c3838m = this.f6158d) != null) {
                                    C3832g c3832g2 = c3838m.f20372h;
                                    c1519e5 = c1519e;
                                    if (c3832g2.f20346j && c3838m.f20373i.f20346j) {
                                        if (z9) {
                                            c0077e2.m236d(c0083kM243k, c3832g2.f20343g);
                                            c0077e2.m236d(c0083kM243k2, this.f6158d.f20373i.f20343g);
                                            if (this.f6145T != null && i17 != 0 && zArr3[0] && !m3397v()) {
                                                c0077e2.m238f(c0077e2.m243k(this.f6145T.f6135J), c0083kM243k2, 0, 8);
                                            }
                                        }
                                        c1519e3 = c1519e5;
                                    }
                                    if (z9 || (c3841p = this.f6160e) == null) {
                                        c0083k3 = r33;
                                        c0083k4 = c0083k;
                                        c0083k5 = c0083k2;
                                        i33 = 0;
                                        i34 = 8;
                                        i35 = 1;
                                        i36 = 1;
                                    } else {
                                        C3832g c3832g3 = c3841p.f20372h;
                                        if (c3832g3.f20346j && c3841p.f20373i.f20346j) {
                                            int i48 = c3832g3.f20343g;
                                            c0083k3 = c0083kM243k3;
                                            c0077e2.m236d(c0083k3, i48);
                                            c0083k4 = c0083k;
                                            c0077e2.m236d(c0083k4, this.f6160e.f20373i.f20343g);
                                            c0083k5 = c0083k2;
                                            c0077e2.m236d(c0083k5, this.f6160e.f20356k.f20343g);
                                            C1522h c1522h4 = this.f6145T;
                                            if (c1522h4 == null || z12 || r5 == 0) {
                                                i33 = 0;
                                                i34 = 8;
                                                i35 = 1;
                                            } else {
                                                i35 = 1;
                                                if (zArr3[1]) {
                                                    i33 = 0;
                                                    i34 = 8;
                                                    c0077e2.m238f(c0077e2.m243k(c1522h4.f6136K), c0083k4, 0, 8);
                                                } else {
                                                    i33 = 0;
                                                    i34 = 8;
                                                }
                                            }
                                            i36 = i33;
                                        } else {
                                            c0083k3 = r33;
                                            c0083k4 = c0083k;
                                            c0083k5 = c0083k2;
                                            i33 = 0;
                                            i34 = 8;
                                            i35 = 1;
                                            i36 = 1;
                                        }
                                    }
                                    if (this.f6182p == 2) {
                                        i36 = i33;
                                    }
                                    if (i36 != 0 || this.f6174l) {
                                        c0083k6 = c0083k3;
                                    } else {
                                        int i49 = (enumC1521gArr2[i35] == enumC1521g5 && (this instanceof C1523i)) ? i35 : i33;
                                        int i51 = i49 != 0 ? i33 : i26;
                                        C1522h c1522h5 = this.f6145T;
                                        C0083k c0083kM243k6 = c1522h5 != null ? c0077e2.m243k(c1522h5.f6136K) : null;
                                        C1522h c1522h6 = this.f6145T;
                                        C0083k c0083kM243k7 = c1522h6 != null ? c0077e2.m243k(c1522h6.f6134I) : null;
                                        int i52 = this.f6153a0;
                                        if (i52 <= 0) {
                                            r27 = z21;
                                            if (this.f6165g0 == i34) {
                                                c1519e4 = c1519e3;
                                                if (c1519e4.f6120f != null) {
                                                    c0077e2.m237e(c0083k5, c0083k3, i52, i34);
                                                    c0077e2.m237e(c0083k5, c0077e2.m243k(c1519e4.f6120f), c1519e4.m3359d(), i34);
                                                    if (r5 != 0) {
                                                        c0077e2.m238f(c0083kM243k6, c0077e2.m243k(c1519e9), i33, 5);
                                                    }
                                                    r27 = i33;
                                                } else if (this.f6165g0 == i34) {
                                                    c0077e2.m237e(c0083k5, c0083k3, c1519e4.m3359d(), i34);
                                                    r27 = z21;
                                                } else {
                                                    c0077e2.m237e(c0083k5, c0083k3, i52, i34);
                                                    r27 = z21;
                                                }
                                            }
                                        } else {
                                            c1519e4 = c1519e3;
                                            if (c1519e4.f6120f != null) {
                                                c0077e2.m237e(c0083k5, c0083k3, i52, i34);
                                                c0077e2.m237e(c0083k5, c0077e2.m243k(c1519e4.f6120f), c1519e4.m3359d(), i34);
                                                if (r5 != 0) {
                                                    c0077e2.m238f(c0083kM243k6, c0077e2.m243k(c1519e9), i33, 5);
                                                }
                                                r27 = i33;
                                            } else if (this.f6165g0 == i34) {
                                                c0077e2.m237e(c0083k5, c0083k3, c1519e4.m3359d(), i34);
                                                r27 = z21;
                                            } else {
                                                c0077e2.m237e(c0083k5, c0083k3, i52, i34);
                                                r27 = z21;
                                            }
                                        }
                                        int i53 = i33;
                                        int i54 = i35;
                                        c0083k6 = c0083k3;
                                        c0077e2 = c0077e;
                                        m3381d(c0077e2, false, r5, r11, zArr3[i35], c0083kM243k7, c0083kM243k6, enumC1521gArr2[i35], i49, this.f6134I, this.f6136K, this.f6151Z, i51, this.f6157c0, iArr2[i54], this.f6161e0, z16, enumC1521gArr2[i53] == enumC1521g2 ? i54 : i53, z12, r19, z23, i28, i32, this.f6190x, this.f6191y, this.f6192z, r27);
                                    }
                                    if (z15) {
                                        if (this.f6126A == 1) {
                                            float f12 = this.f6127B;
                                            C0075c c0075cM244l = c0077e2.m244l();
                                            c0075cM244l.f174d.m181g(c0083k4, -1.0f);
                                            c0075cM244l.f174d.m181g(c0083k6, 1.0f);
                                            c0075cM244l.f174d.m181g(c0083kM243k2, f12);
                                            c0075cM244l.f174d.m181g(c0083kM243k, -f12);
                                            c0077e2.m235c(c0075cM244l);
                                        } else {
                                            float f13 = this.f6127B;
                                            C0075c c0075cM244l2 = c0077e2.m244l();
                                            c0075cM244l2.f174d.m181g(c0083kM243k2, -1.0f);
                                            c0075cM244l2.f174d.m181g(c0083kM243k, 1.0f);
                                            c0075cM244l2.f174d.m181g(c0083k4, f13);
                                            c0075cM244l2.f174d.m181g(c0083k6, -f13);
                                            c0077e2.m235c(c0075cM244l2);
                                        }
                                    }
                                    if (c1519e2.m3361f()) {
                                        C1519e c1519e11 = c1519e2;
                                        C1522h c1522h7 = c1519e11.f6120f.f6118d;
                                        float radians = (float) Math.toRadians(this.f6129D + 90.0f);
                                        int iM3359d = c1519e11.m3359d();
                                        EnumC1518d enumC1518d = EnumC1518d.LEFT;
                                        C0083k c0083kM243k8 = c0077e2.m243k(mo3384g(enumC1518d));
                                        EnumC1518d enumC1518d2 = EnumC1518d.TOP;
                                        C0083k c0083kM243k9 = c0077e2.m243k(mo3384g(enumC1518d2));
                                        EnumC1518d enumC1518d3 = EnumC1518d.RIGHT;
                                        C0083k c0083kM243k10 = c0077e2.m243k(mo3384g(enumC1518d3));
                                        EnumC1518d enumC1518d4 = EnumC1518d.BOTTOM;
                                        C0083k c0083kM243k11 = c0077e2.m243k(mo3384g(enumC1518d4));
                                        C0083k c0083kM243k12 = c0077e2.m243k(c1522h7.mo3384g(enumC1518d));
                                        C0083k c0083kM243k13 = c0077e2.m243k(c1522h7.mo3384g(enumC1518d2));
                                        C0083k c0083kM243k14 = c0077e2.m243k(c1522h7.mo3384g(enumC1518d3));
                                        C0083k c0083kM243k15 = c0077e2.m243k(c1522h7.mo3384g(enumC1518d4));
                                        C0075c c0075cM244l3 = c0077e2.m244l();
                                        double d11 = radians;
                                        double dSin = Math.sin(d11);
                                        double d12 = iM3359d;
                                        c0075cM244l3.f174d.m181g(c0083kM243k13, 0.5f);
                                        c0075cM244l3.f174d.m181g(c0083kM243k15, 0.5f);
                                        c0075cM244l3.f174d.m181g(c0083kM243k9, -0.5f);
                                        c0075cM244l3.f174d.m181g(c0083kM243k11, -0.5f);
                                        c0075cM244l3.f172b = -((float) (dSin * d12));
                                        c0077e2.m235c(c0075cM244l3);
                                        C0075c c0075cM244l4 = c0077e2.m244l();
                                        float fCos = (float) (Math.cos(d11) * d12);
                                        c0075cM244l4.f174d.m181g(c0083kM243k12, 0.5f);
                                        c0075cM244l4.f174d.m181g(c0083kM243k14, 0.5f);
                                        c0075cM244l4.f174d.m181g(c0083kM243k8, -0.5f);
                                        c0075cM244l4.f174d.m181g(c0083kM243k10, -0.5f);
                                        c0075cM244l4.f172b = -fCos;
                                        c0077e2.m235c(c0075cM244l4);
                                    }
                                    this.f6172k = false;
                                    this.f6174l = false;
                                }
                                c1519e5 = c1519e;
                                C1522h c1522h8 = this.f6145T;
                                C0083k c0083kM243k16 = c1522h8 != null ? c0077e2.m243k(c1522h8.f6135J) : null;
                                C1522h c1522h9 = this.f6145T;
                                C0083k c0083kM243k17 = c1522h9 != null ? c0077e2.m243k(c1522h9.f6133H) : null;
                                boolean z24 = zArr3[0];
                                boolean z25 = i17 == true ? 1 : 0;
                                i32 = i27;
                                EnumC1521g enumC1521g8 = enumC1521gArr2[0];
                                boolean z26 = r12 == true ? 1 : 0;
                                int i55 = this.f6150Y;
                                int i56 = this.f6155b0;
                                iArr2 = iArr2;
                                int i57 = iArr2[0];
                                float f14 = this.f6159d0;
                                boolean z27 = enumC1521gArr2[1] == enumC1521g2;
                                c1519e2 = c1519e2;
                                enumC1521g2 = enumC1521g2;
                                c0083kM243k2 = c0083kM243k2;
                                c1519e3 = c1519e5;
                                c0083kM243k = c0083kM243k;
                                ?? r14 = i16;
                                enumC1521g5 = enumC1521g5;
                                c0077e2 = c0077e;
                                m3381d(c0077e2, true, z25, r14, z24, c0083kM243k17, c0083kM243k16, enumC1521g8, z17, this.f6133H, this.f6135J, i55, i19, i56, i57, f14, z19, z27, z26, z12, z22, i32, i28, this.f6187u, this.f6188v, this.f6189w, z21);
                                r11 = z25;
                                r5 = r14;
                                r19 = z26;
                                if (z9) {
                                    c0083k3 = r33;
                                    c0083k4 = c0083k;
                                    c0083k5 = c0083k2;
                                    i33 = 0;
                                    i34 = 8;
                                    i35 = 1;
                                    i36 = 1;
                                } else {
                                    c0083k3 = r33;
                                    c0083k4 = c0083k;
                                    c0083k5 = c0083k2;
                                    i33 = 0;
                                    i34 = 8;
                                    i35 = 1;
                                    i36 = 1;
                                }
                                if (this.f6182p == 2) {
                                    i36 = i33;
                                }
                                if (i36 != 0) {
                                    c0083k6 = c0083k3;
                                } else {
                                    c0083k6 = c0083k3;
                                }
                                if (z15) {
                                    if (this.f6126A == 1) {
                                        float f15 = this.f6127B;
                                        C0075c c0075cM244l5 = c0077e2.m244l();
                                        c0075cM244l5.f174d.m181g(c0083k4, -1.0f);
                                        c0075cM244l5.f174d.m181g(c0083k6, 1.0f);
                                        c0075cM244l5.f174d.m181g(c0083kM243k2, f15);
                                        c0075cM244l5.f174d.m181g(c0083kM243k, -f15);
                                        c0077e2.m235c(c0075cM244l5);
                                    } else {
                                        float f16 = this.f6127B;
                                        C0075c c0075cM244l6 = c0077e2.m244l();
                                        c0075cM244l6.f174d.m181g(c0083kM243k2, -1.0f);
                                        c0075cM244l6.f174d.m181g(c0083kM243k, 1.0f);
                                        c0075cM244l6.f174d.m181g(c0083k4, f16);
                                        c0075cM244l6.f174d.m181g(c0083k6, -f16);
                                        c0077e2.m235c(c0075cM244l6);
                                    }
                                }
                                if (c1519e2.m3361f()) {
                                    C1519e c1519e12 = c1519e2;
                                    C1522h c1522h10 = c1519e12.f6120f.f6118d;
                                    float radians2 = (float) Math.toRadians(this.f6129D + 90.0f);
                                    int iM3359d2 = c1519e12.m3359d();
                                    EnumC1518d enumC1518d5 = EnumC1518d.LEFT;
                                    C0083k c0083kM243k18 = c0077e2.m243k(mo3384g(enumC1518d5));
                                    EnumC1518d enumC1518d6 = EnumC1518d.TOP;
                                    C0083k c0083kM243k19 = c0077e2.m243k(mo3384g(enumC1518d6));
                                    EnumC1518d enumC1518d7 = EnumC1518d.RIGHT;
                                    C0083k c0083kM243k110 = c0077e2.m243k(mo3384g(enumC1518d7));
                                    EnumC1518d enumC1518d8 = EnumC1518d.BOTTOM;
                                    C0083k c0083kM243k111 = c0077e2.m243k(mo3384g(enumC1518d8));
                                    C0083k c0083kM243k112 = c0077e2.m243k(c1522h10.mo3384g(enumC1518d5));
                                    C0083k c0083kM243k113 = c0077e2.m243k(c1522h10.mo3384g(enumC1518d6));
                                    C0083k c0083kM243k114 = c0077e2.m243k(c1522h10.mo3384g(enumC1518d7));
                                    C0083k c0083kM243k115 = c0077e2.m243k(c1522h10.mo3384g(enumC1518d8));
                                    C0075c c0075cM244l7 = c0077e2.m244l();
                                    double d13 = radians2;
                                    double dSin2 = Math.sin(d13);
                                    double d14 = iM3359d2;
                                    c0075cM244l7.f174d.m181g(c0083kM243k113, 0.5f);
                                    c0075cM244l7.f174d.m181g(c0083kM243k115, 0.5f);
                                    c0075cM244l7.f174d.m181g(c0083kM243k19, -0.5f);
                                    c0075cM244l7.f174d.m181g(c0083kM243k111, -0.5f);
                                    c0075cM244l7.f172b = -((float) (dSin2 * d14));
                                    c0077e2.m235c(c0075cM244l7);
                                    C0075c c0075cM244l8 = c0077e2.m244l();
                                    float fCos2 = (float) (Math.cos(d13) * d14);
                                    c0075cM244l8.f174d.m181g(c0083kM243k112, 0.5f);
                                    c0075cM244l8.f174d.m181g(c0083kM243k114, 0.5f);
                                    c0075cM244l8.f174d.m181g(c0083kM243k18, -0.5f);
                                    c0075cM244l8.f174d.m181g(c0083kM243k110, -0.5f);
                                    c0075cM244l8.f172b = -fCos2;
                                    c0077e2.m235c(c0075cM244l8);
                                }
                                this.f6172k = false;
                                this.f6174l = false;
                            }
                            c1519e3 = c1519e;
                            r5 = i16;
                            i32 = i27;
                            r11 = i17;
                            r19 = r12;
                            if (z9) {
                                c0083k3 = r33;
                                c0083k4 = c0083k;
                                c0083k5 = c0083k2;
                                i33 = 0;
                                i34 = 8;
                                i35 = 1;
                                i36 = 1;
                            } else {
                                c0083k3 = r33;
                                c0083k4 = c0083k;
                                c0083k5 = c0083k2;
                                i33 = 0;
                                i34 = 8;
                                i35 = 1;
                                i36 = 1;
                            }
                            if (this.f6182p == 2) {
                                i36 = i33;
                            }
                            if (i36 != 0) {
                                c0083k6 = c0083k3;
                            } else {
                                c0083k6 = c0083k3;
                            }
                            if (z15) {
                                if (this.f6126A == 1) {
                                    float f17 = this.f6127B;
                                    C0075c c0075cM244l9 = c0077e2.m244l();
                                    c0075cM244l9.f174d.m181g(c0083k4, -1.0f);
                                    c0075cM244l9.f174d.m181g(c0083k6, 1.0f);
                                    c0075cM244l9.f174d.m181g(c0083kM243k2, f17);
                                    c0075cM244l9.f174d.m181g(c0083kM243k, -f17);
                                    c0077e2.m235c(c0075cM244l9);
                                } else {
                                    float f18 = this.f6127B;
                                    C0075c c0075cM244l10 = c0077e2.m244l();
                                    c0075cM244l10.f174d.m181g(c0083kM243k2, -1.0f);
                                    c0075cM244l10.f174d.m181g(c0083kM243k, 1.0f);
                                    c0075cM244l10.f174d.m181g(c0083k4, f18);
                                    c0075cM244l10.f174d.m181g(c0083k6, -f18);
                                    c0077e2.m235c(c0075cM244l10);
                                }
                            }
                            if (c1519e2.m3361f()) {
                                C1519e c1519e13 = c1519e2;
                                C1522h c1522h11 = c1519e13.f6120f.f6118d;
                                float radians3 = (float) Math.toRadians(this.f6129D + 90.0f);
                                int iM3359d3 = c1519e13.m3359d();
                                EnumC1518d enumC1518d9 = EnumC1518d.LEFT;
                                C0083k c0083kM243k116 = c0077e2.m243k(mo3384g(enumC1518d9));
                                EnumC1518d enumC1518d10 = EnumC1518d.TOP;
                                C0083k c0083kM243k117 = c0077e2.m243k(mo3384g(enumC1518d10));
                                EnumC1518d enumC1518d11 = EnumC1518d.RIGHT;
                                C0083k c0083kM243k118 = c0077e2.m243k(mo3384g(enumC1518d11));
                                EnumC1518d enumC1518d12 = EnumC1518d.BOTTOM;
                                C0083k c0083kM243k119 = c0077e2.m243k(mo3384g(enumC1518d12));
                                C0083k c0083kM243k1110 = c0077e2.m243k(c1522h11.mo3384g(enumC1518d9));
                                C0083k c0083kM243k1111 = c0077e2.m243k(c1522h11.mo3384g(enumC1518d10));
                                C0083k c0083kM243k1112 = c0077e2.m243k(c1522h11.mo3384g(enumC1518d11));
                                C0083k c0083kM243k1113 = c0077e2.m243k(c1522h11.mo3384g(enumC1518d12));
                                C0075c c0075cM244l11 = c0077e2.m244l();
                                double d15 = radians3;
                                double dSin3 = Math.sin(d15);
                                double d16 = iM3359d3;
                                c0075cM244l11.f174d.m181g(c0083kM243k1111, 0.5f);
                                c0075cM244l11.f174d.m181g(c0083kM243k1113, 0.5f);
                                c0075cM244l11.f174d.m181g(c0083kM243k117, -0.5f);
                                c0075cM244l11.f174d.m181g(c0083kM243k119, -0.5f);
                                c0075cM244l11.f172b = -((float) (dSin3 * d16));
                                c0077e2.m235c(c0075cM244l11);
                                C0075c c0075cM244l12 = c0077e2.m244l();
                                float fCos3 = (float) (Math.cos(d15) * d16);
                                c0075cM244l12.f174d.m181g(c0083kM243k1110, 0.5f);
                                c0075cM244l12.f174d.m181g(c0083kM243k1112, 0.5f);
                                c0075cM244l12.f174d.m181g(c0083kM243k116, -0.5f);
                                c0075cM244l12.f174d.m181g(c0083kM243k118, -0.5f);
                                c0075cM244l12.f172b = -fCos3;
                                c0077e2.m235c(c0075cM244l12);
                            }
                            this.f6172k = false;
                            this.f6174l = false;
                        }
                        i29 = -1;
                        if (z15) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        enumC1521g4 = enumC1521gArr2[0];
                        enumC1521g5 = EnumC1521g.WRAP_CONTENT;
                        if (enumC1521g4 == enumC1521g5) {
                            z17 = false;
                        } else {
                            z17 = false;
                        }
                        if (z17) {
                            i19 = 0;
                        }
                        c1519e2 = this.f6140O;
                        boolean z28 = !c1519e2.m3361f();
                        boolean z29 = zArr[0];
                        boolean z210 = zArr[1];
                        i31 = this.f6180o;
                        int[] iArr3 = this.f6128C;
                        if (i31 == 2) {
                            c1519e3 = c1519e;
                            r5 = i16;
                            i32 = i27;
                            r11 = i17;
                            r19 = r12;
                        } else {
                            c1519e3 = c1519e;
                            r5 = i16;
                            i32 = i27;
                            r11 = i17;
                            r19 = r12;
                        }
                        if (z9) {
                            c0083k3 = r33;
                            c0083k4 = c0083k;
                            c0083k5 = c0083k2;
                            i33 = 0;
                            i34 = 8;
                            i35 = 1;
                            i36 = 1;
                        } else {
                            c0083k3 = r33;
                            c0083k4 = c0083k;
                            c0083k5 = c0083k2;
                            i33 = 0;
                            i34 = 8;
                            i35 = 1;
                            i36 = 1;
                        }
                        if (this.f6182p == 2) {
                            i36 = i33;
                        }
                        if (i36 != 0) {
                            c0083k6 = c0083k3;
                        } else {
                            c0083k6 = c0083k3;
                        }
                        if (z15) {
                            if (this.f6126A == 1) {
                                float f19 = this.f6127B;
                                C0075c c0075cM244l13 = c0077e2.m244l();
                                c0075cM244l13.f174d.m181g(c0083k4, -1.0f);
                                c0075cM244l13.f174d.m181g(c0083k6, 1.0f);
                                c0075cM244l13.f174d.m181g(c0083kM243k2, f19);
                                c0075cM244l13.f174d.m181g(c0083kM243k, -f19);
                                c0077e2.m235c(c0075cM244l13);
                            } else {
                                float f110 = this.f6127B;
                                C0075c c0075cM244l14 = c0077e2.m244l();
                                c0075cM244l14.f174d.m181g(c0083kM243k2, -1.0f);
                                c0075cM244l14.f174d.m181g(c0083kM243k, 1.0f);
                                c0075cM244l14.f174d.m181g(c0083k4, f110);
                                c0075cM244l14.f174d.m181g(c0083k6, -f110);
                                c0077e2.m235c(c0075cM244l14);
                            }
                        }
                        if (c1519e2.m3361f()) {
                            C1519e c1519e14 = c1519e2;
                            C1522h c1522h12 = c1519e14.f6120f.f6118d;
                            float radians4 = (float) Math.toRadians(this.f6129D + 90.0f);
                            int iM3359d4 = c1519e14.m3359d();
                            EnumC1518d enumC1518d13 = EnumC1518d.LEFT;
                            C0083k c0083kM243k1114 = c0077e2.m243k(mo3384g(enumC1518d13));
                            EnumC1518d enumC1518d14 = EnumC1518d.TOP;
                            C0083k c0083kM243k1115 = c0077e2.m243k(mo3384g(enumC1518d14));
                            EnumC1518d enumC1518d15 = EnumC1518d.RIGHT;
                            C0083k c0083kM243k1116 = c0077e2.m243k(mo3384g(enumC1518d15));
                            EnumC1518d enumC1518d16 = EnumC1518d.BOTTOM;
                            C0083k c0083kM243k1117 = c0077e2.m243k(mo3384g(enumC1518d16));
                            C0083k c0083kM243k1118 = c0077e2.m243k(c1522h12.mo3384g(enumC1518d13));
                            C0083k c0083kM243k1119 = c0077e2.m243k(c1522h12.mo3384g(enumC1518d14));
                            C0083k c0083kM243k11110 = c0077e2.m243k(c1522h12.mo3384g(enumC1518d15));
                            C0083k c0083kM243k11111 = c0077e2.m243k(c1522h12.mo3384g(enumC1518d16));
                            C0075c c0075cM244l15 = c0077e2.m244l();
                            double d17 = radians4;
                            double dSin4 = Math.sin(d17);
                            double d18 = iM3359d4;
                            c0075cM244l15.f174d.m181g(c0083kM243k1119, 0.5f);
                            c0075cM244l15.f174d.m181g(c0083kM243k11111, 0.5f);
                            c0075cM244l15.f174d.m181g(c0083kM243k1115, -0.5f);
                            c0075cM244l15.f174d.m181g(c0083kM243k1117, -0.5f);
                            c0075cM244l15.f172b = -((float) (dSin4 * d18));
                            c0077e2.m235c(c0075cM244l15);
                            C0075c c0075cM244l16 = c0077e2.m244l();
                            float fCos4 = (float) (Math.cos(d17) * d18);
                            c0075cM244l16.f174d.m181g(c0083kM243k1118, 0.5f);
                            c0075cM244l16.f174d.m181g(c0083kM243k11110, 0.5f);
                            c0075cM244l16.f174d.m181g(c0083kM243k1114, -0.5f);
                            c0075cM244l16.f174d.m181g(c0083kM243k1116, -0.5f);
                            c0075cM244l16.f172b = -fCos4;
                            c0077e2.m235c(c0075cM244l16);
                        }
                        this.f6172k = false;
                        this.f6174l = false;
                    }
                    c0083k2 = c0083kM243k5;
                    if (enumC1521g != enumC1521g2 && i27 == 3) {
                        this.f6126A = 0;
                        i19 = (int) (i21 * f11);
                        c1519e = c1519e;
                        i26 = i23;
                        if (enumC1521g3 != enumC1521g2) {
                            i27 = 4;
                            z15 = false;
                        }
                        i28 = i38;
                        int[] iArr4 = this.f6186t;
                        iArr4[0] = i27;
                        iArr4[1] = i28;
                        if (z15) {
                            int i410 = this.f6126A;
                            i29 = -1;
                            if (i410 != 0) {
                            }
                            if (z15) {
                                z16 = false;
                            } else {
                                z16 = false;
                            }
                            enumC1521g4 = enumC1521gArr2[0];
                            enumC1521g5 = EnumC1521g.WRAP_CONTENT;
                            if (enumC1521g4 == enumC1521g5) {
                                z17 = false;
                            } else {
                                z17 = false;
                            }
                            if (z17) {
                                i19 = 0;
                            }
                            c1519e2 = this.f6140O;
                            boolean z211 = !c1519e2.m3361f();
                            boolean z212 = zArr[0];
                            boolean z213 = zArr[1];
                            i31 = this.f6180o;
                            int[] iArr5 = this.f6128C;
                            if (i31 == 2) {
                                c1519e3 = c1519e;
                                r5 = i16;
                                i32 = i27;
                                r11 = i17;
                                r19 = r12;
                            } else {
                                c1519e3 = c1519e;
                                r5 = i16;
                                i32 = i27;
                                r11 = i17;
                                r19 = r12;
                            }
                            if (z9) {
                                c0083k3 = r33;
                                c0083k4 = c0083k;
                                c0083k5 = c0083k2;
                                i33 = 0;
                                i34 = 8;
                                i35 = 1;
                                i36 = 1;
                            } else {
                                c0083k3 = r33;
                                c0083k4 = c0083k;
                                c0083k5 = c0083k2;
                                i33 = 0;
                                i34 = 8;
                                i35 = 1;
                                i36 = 1;
                            }
                            if (this.f6182p == 2) {
                                i36 = i33;
                            }
                            if (i36 != 0) {
                                c0083k6 = c0083k3;
                            } else {
                                c0083k6 = c0083k3;
                            }
                            if (z15) {
                                if (this.f6126A == 1) {
                                    float f111 = this.f6127B;
                                    C0075c c0075cM244l17 = c0077e2.m244l();
                                    c0075cM244l17.f174d.m181g(c0083k4, -1.0f);
                                    c0075cM244l17.f174d.m181g(c0083k6, 1.0f);
                                    c0075cM244l17.f174d.m181g(c0083kM243k2, f111);
                                    c0075cM244l17.f174d.m181g(c0083kM243k, -f111);
                                    c0077e2.m235c(c0075cM244l17);
                                } else {
                                    float f112 = this.f6127B;
                                    C0075c c0075cM244l18 = c0077e2.m244l();
                                    c0075cM244l18.f174d.m181g(c0083kM243k2, -1.0f);
                                    c0075cM244l18.f174d.m181g(c0083kM243k, 1.0f);
                                    c0075cM244l18.f174d.m181g(c0083k4, f112);
                                    c0075cM244l18.f174d.m181g(c0083k6, -f112);
                                    c0077e2.m235c(c0075cM244l18);
                                }
                            }
                            if (c1519e2.m3361f()) {
                                C1519e c1519e15 = c1519e2;
                                C1522h c1522h13 = c1519e15.f6120f.f6118d;
                                float radians5 = (float) Math.toRadians(this.f6129D + 90.0f);
                                int iM3359d5 = c1519e15.m3359d();
                                EnumC1518d enumC1518d17 = EnumC1518d.LEFT;
                                C0083k c0083kM243k11112 = c0077e2.m243k(mo3384g(enumC1518d17));
                                EnumC1518d enumC1518d18 = EnumC1518d.TOP;
                                C0083k c0083kM243k11113 = c0077e2.m243k(mo3384g(enumC1518d18));
                                EnumC1518d enumC1518d19 = EnumC1518d.RIGHT;
                                C0083k c0083kM243k11114 = c0077e2.m243k(mo3384g(enumC1518d19));
                                EnumC1518d enumC1518d110 = EnumC1518d.BOTTOM;
                                C0083k c0083kM243k11115 = c0077e2.m243k(mo3384g(enumC1518d110));
                                C0083k c0083kM243k11116 = c0077e2.m243k(c1522h13.mo3384g(enumC1518d17));
                                C0083k c0083kM243k11117 = c0077e2.m243k(c1522h13.mo3384g(enumC1518d18));
                                C0083k c0083kM243k11118 = c0077e2.m243k(c1522h13.mo3384g(enumC1518d19));
                                C0083k c0083kM243k11119 = c0077e2.m243k(c1522h13.mo3384g(enumC1518d110));
                                C0075c c0075cM244l19 = c0077e2.m244l();
                                double d19 = radians5;
                                double dSin5 = Math.sin(d19);
                                double d110 = iM3359d5;
                                c0075cM244l19.f174d.m181g(c0083kM243k11117, 0.5f);
                                c0075cM244l19.f174d.m181g(c0083kM243k11119, 0.5f);
                                c0075cM244l19.f174d.m181g(c0083kM243k11113, -0.5f);
                                c0075cM244l19.f174d.m181g(c0083kM243k11115, -0.5f);
                                c0075cM244l19.f172b = -((float) (dSin5 * d110));
                                c0077e2.m235c(c0075cM244l19);
                                C0075c c0075cM244l110 = c0077e2.m244l();
                                float fCos5 = (float) (Math.cos(d19) * d110);
                                c0075cM244l110.f174d.m181g(c0083kM243k11116, 0.5f);
                                c0075cM244l110.f174d.m181g(c0083kM243k11118, 0.5f);
                                c0075cM244l110.f174d.m181g(c0083kM243k11112, -0.5f);
                                c0075cM244l110.f174d.m181g(c0083kM243k11114, -0.5f);
                                c0075cM244l110.f172b = -fCos5;
                                c0077e2.m235c(c0075cM244l110);
                            }
                            this.f6172k = false;
                            this.f6174l = false;
                        }
                        i29 = -1;
                        if (z15) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        enumC1521g4 = enumC1521gArr2[0];
                        enumC1521g5 = EnumC1521g.WRAP_CONTENT;
                        if (enumC1521g4 == enumC1521g5) {
                            z17 = false;
                        } else {
                            z17 = false;
                        }
                        if (z17) {
                            i19 = 0;
                        }
                        c1519e2 = this.f6140O;
                        boolean z214 = !c1519e2.m3361f();
                        boolean z215 = zArr[0];
                        boolean z216 = zArr[1];
                        i31 = this.f6180o;
                        int[] iArr6 = this.f6128C;
                        if (i31 == 2) {
                            c1519e3 = c1519e;
                            r5 = i16;
                            i32 = i27;
                            r11 = i17;
                            r19 = r12;
                        } else {
                            c1519e3 = c1519e;
                            r5 = i16;
                            i32 = i27;
                            r11 = i17;
                            r19 = r12;
                        }
                        if (z9) {
                            c0083k3 = r33;
                            c0083k4 = c0083k;
                            c0083k5 = c0083k2;
                            i33 = 0;
                            i34 = 8;
                            i35 = 1;
                            i36 = 1;
                        } else {
                            c0083k3 = r33;
                            c0083k4 = c0083k;
                            c0083k5 = c0083k2;
                            i33 = 0;
                            i34 = 8;
                            i35 = 1;
                            i36 = 1;
                        }
                        if (this.f6182p == 2) {
                            i36 = i33;
                        }
                        if (i36 != 0) {
                            c0083k6 = c0083k3;
                        } else {
                            c0083k6 = c0083k3;
                        }
                        if (z15) {
                            if (this.f6126A == 1) {
                                float f113 = this.f6127B;
                                C0075c c0075cM244l111 = c0077e2.m244l();
                                c0075cM244l111.f174d.m181g(c0083k4, -1.0f);
                                c0075cM244l111.f174d.m181g(c0083k6, 1.0f);
                                c0075cM244l111.f174d.m181g(c0083kM243k2, f113);
                                c0075cM244l111.f174d.m181g(c0083kM243k, -f113);
                                c0077e2.m235c(c0075cM244l111);
                            } else {
                                float f114 = this.f6127B;
                                C0075c c0075cM244l112 = c0077e2.m244l();
                                c0075cM244l112.f174d.m181g(c0083kM243k2, -1.0f);
                                c0075cM244l112.f174d.m181g(c0083kM243k, 1.0f);
                                c0075cM244l112.f174d.m181g(c0083k4, f114);
                                c0075cM244l112.f174d.m181g(c0083k6, -f114);
                                c0077e2.m235c(c0075cM244l112);
                            }
                        }
                        if (c1519e2.m3361f()) {
                            C1519e c1519e16 = c1519e2;
                            C1522h c1522h14 = c1519e16.f6120f.f6118d;
                            float radians6 = (float) Math.toRadians(this.f6129D + 90.0f);
                            int iM3359d6 = c1519e16.m3359d();
                            EnumC1518d enumC1518d111 = EnumC1518d.LEFT;
                            C0083k c0083kM243k111110 = c0077e2.m243k(mo3384g(enumC1518d111));
                            EnumC1518d enumC1518d112 = EnumC1518d.TOP;
                            C0083k c0083kM243k111111 = c0077e2.m243k(mo3384g(enumC1518d112));
                            EnumC1518d enumC1518d113 = EnumC1518d.RIGHT;
                            C0083k c0083kM243k111112 = c0077e2.m243k(mo3384g(enumC1518d113));
                            EnumC1518d enumC1518d114 = EnumC1518d.BOTTOM;
                            C0083k c0083kM243k111113 = c0077e2.m243k(mo3384g(enumC1518d114));
                            C0083k c0083kM243k111114 = c0077e2.m243k(c1522h14.mo3384g(enumC1518d111));
                            C0083k c0083kM243k111115 = c0077e2.m243k(c1522h14.mo3384g(enumC1518d112));
                            C0083k c0083kM243k111116 = c0077e2.m243k(c1522h14.mo3384g(enumC1518d113));
                            C0083k c0083kM243k111117 = c0077e2.m243k(c1522h14.mo3384g(enumC1518d114));
                            C0075c c0075cM244l113 = c0077e2.m244l();
                            double d111 = radians6;
                            double dSin6 = Math.sin(d111);
                            double d112 = iM3359d6;
                            c0075cM244l113.f174d.m181g(c0083kM243k111115, 0.5f);
                            c0075cM244l113.f174d.m181g(c0083kM243k111117, 0.5f);
                            c0075cM244l113.f174d.m181g(c0083kM243k111111, -0.5f);
                            c0075cM244l113.f174d.m181g(c0083kM243k111113, -0.5f);
                            c0075cM244l113.f172b = -((float) (dSin6 * d112));
                            c0077e2.m235c(c0075cM244l113);
                            C0075c c0075cM244l114 = c0077e2.m244l();
                            float fCos6 = (float) (Math.cos(d111) * d112);
                            c0075cM244l114.f174d.m181g(c0083kM243k111114, 0.5f);
                            c0075cM244l114.f174d.m181g(c0083kM243k111116, 0.5f);
                            c0075cM244l114.f174d.m181g(c0083kM243k111110, -0.5f);
                            c0075cM244l114.f174d.m181g(c0083kM243k111112, -0.5f);
                            c0075cM244l114.f172b = -fCos6;
                            c0077e2.m235c(c0075cM244l114);
                        }
                        this.f6172k = false;
                        this.f6174l = false;
                    }
                    if (enumC1521g3 == enumC1521g2 || i38 != 3) {
                        c1519e = c1519e;
                        i26 = i23;
                    } else {
                        this.f6126A = 1;
                        if (i45 == -1) {
                            this.f6127B = 1.0f / f11;
                        }
                        i26 = (int) (this.f6127B * i18);
                        if (enumC1521g != enumC1521g2) {
                            i28 = 4;
                        } else {
                            c1519e = c1519e;
                        }
                    }
                    z15 = true;
                    i28 = i38;
                    int[] iArr7 = this.f6186t;
                    iArr7[0] = i27;
                    iArr7[1] = i28;
                    if (z15) {
                        int i411 = this.f6126A;
                        i29 = -1;
                        if (i411 != 0) {
                        }
                        if (z15) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        enumC1521g4 = enumC1521gArr2[0];
                        enumC1521g5 = EnumC1521g.WRAP_CONTENT;
                        if (enumC1521g4 == enumC1521g5) {
                            z17 = false;
                        } else {
                            z17 = false;
                        }
                        if (z17) {
                            i19 = 0;
                        }
                        c1519e2 = this.f6140O;
                        boolean z217 = !c1519e2.m3361f();
                        boolean z218 = zArr[0];
                        boolean z219 = zArr[1];
                        i31 = this.f6180o;
                        int[] iArr8 = this.f6128C;
                        if (i31 == 2) {
                            c1519e3 = c1519e;
                            r5 = i16;
                            i32 = i27;
                            r11 = i17;
                            r19 = r12;
                        } else {
                            c1519e3 = c1519e;
                            r5 = i16;
                            i32 = i27;
                            r11 = i17;
                            r19 = r12;
                        }
                        if (z9) {
                            c0083k3 = r33;
                            c0083k4 = c0083k;
                            c0083k5 = c0083k2;
                            i33 = 0;
                            i34 = 8;
                            i35 = 1;
                            i36 = 1;
                        } else {
                            c0083k3 = r33;
                            c0083k4 = c0083k;
                            c0083k5 = c0083k2;
                            i33 = 0;
                            i34 = 8;
                            i35 = 1;
                            i36 = 1;
                        }
                        if (this.f6182p == 2) {
                            i36 = i33;
                        }
                        if (i36 != 0) {
                            c0083k6 = c0083k3;
                        } else {
                            c0083k6 = c0083k3;
                        }
                        if (z15) {
                            if (this.f6126A == 1) {
                                float f115 = this.f6127B;
                                C0075c c0075cM244l115 = c0077e2.m244l();
                                c0075cM244l115.f174d.m181g(c0083k4, -1.0f);
                                c0075cM244l115.f174d.m181g(c0083k6, 1.0f);
                                c0075cM244l115.f174d.m181g(c0083kM243k2, f115);
                                c0075cM244l115.f174d.m181g(c0083kM243k, -f115);
                                c0077e2.m235c(c0075cM244l115);
                            } else {
                                float f116 = this.f6127B;
                                C0075c c0075cM244l116 = c0077e2.m244l();
                                c0075cM244l116.f174d.m181g(c0083kM243k2, -1.0f);
                                c0075cM244l116.f174d.m181g(c0083kM243k, 1.0f);
                                c0075cM244l116.f174d.m181g(c0083k4, f116);
                                c0075cM244l116.f174d.m181g(c0083k6, -f116);
                                c0077e2.m235c(c0075cM244l116);
                            }
                        }
                        if (c1519e2.m3361f()) {
                            C1519e c1519e17 = c1519e2;
                            C1522h c1522h15 = c1519e17.f6120f.f6118d;
                            float radians7 = (float) Math.toRadians(this.f6129D + 90.0f);
                            int iM3359d7 = c1519e17.m3359d();
                            EnumC1518d enumC1518d115 = EnumC1518d.LEFT;
                            C0083k c0083kM243k111118 = c0077e2.m243k(mo3384g(enumC1518d115));
                            EnumC1518d enumC1518d116 = EnumC1518d.TOP;
                            C0083k c0083kM243k111119 = c0077e2.m243k(mo3384g(enumC1518d116));
                            EnumC1518d enumC1518d117 = EnumC1518d.RIGHT;
                            C0083k c0083kM243k1111110 = c0077e2.m243k(mo3384g(enumC1518d117));
                            EnumC1518d enumC1518d118 = EnumC1518d.BOTTOM;
                            C0083k c0083kM243k1111111 = c0077e2.m243k(mo3384g(enumC1518d118));
                            C0083k c0083kM243k1111112 = c0077e2.m243k(c1522h15.mo3384g(enumC1518d115));
                            C0083k c0083kM243k1111113 = c0077e2.m243k(c1522h15.mo3384g(enumC1518d116));
                            C0083k c0083kM243k1111114 = c0077e2.m243k(c1522h15.mo3384g(enumC1518d117));
                            C0083k c0083kM243k1111115 = c0077e2.m243k(c1522h15.mo3384g(enumC1518d118));
                            C0075c c0075cM244l117 = c0077e2.m244l();
                            double d113 = radians7;
                            double dSin7 = Math.sin(d113);
                            double d114 = iM3359d7;
                            c0075cM244l117.f174d.m181g(c0083kM243k1111113, 0.5f);
                            c0075cM244l117.f174d.m181g(c0083kM243k1111115, 0.5f);
                            c0075cM244l117.f174d.m181g(c0083kM243k111119, -0.5f);
                            c0075cM244l117.f174d.m181g(c0083kM243k1111111, -0.5f);
                            c0075cM244l117.f172b = -((float) (dSin7 * d114));
                            c0077e2.m235c(c0075cM244l117);
                            C0075c c0075cM244l118 = c0077e2.m244l();
                            float fCos7 = (float) (Math.cos(d113) * d114);
                            c0075cM244l118.f174d.m181g(c0083kM243k1111112, 0.5f);
                            c0075cM244l118.f174d.m181g(c0083kM243k1111114, 0.5f);
                            c0075cM244l118.f174d.m181g(c0083kM243k111118, -0.5f);
                            c0075cM244l118.f174d.m181g(c0083kM243k1111110, -0.5f);
                            c0075cM244l118.f172b = -fCos7;
                            c0077e2.m235c(c0075cM244l118);
                        }
                        this.f6172k = false;
                        this.f6174l = false;
                    }
                    i29 = -1;
                    if (z15) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    enumC1521g4 = enumC1521gArr2[0];
                    enumC1521g5 = EnumC1521g.WRAP_CONTENT;
                    if (enumC1521g4 == enumC1521g5) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    if (z17) {
                        i19 = 0;
                    }
                    c1519e2 = this.f6140O;
                    boolean z2110 = !c1519e2.m3361f();
                    boolean z2111 = zArr[0];
                    boolean z2112 = zArr[1];
                    i31 = this.f6180o;
                    int[] iArr9 = this.f6128C;
                    if (i31 == 2) {
                        c1519e3 = c1519e;
                        r5 = i16;
                        i32 = i27;
                        r11 = i17;
                        r19 = r12;
                    } else {
                        c1519e3 = c1519e;
                        r5 = i16;
                        i32 = i27;
                        r11 = i17;
                        r19 = r12;
                    }
                    if (z9) {
                        c0083k3 = r33;
                        c0083k4 = c0083k;
                        c0083k5 = c0083k2;
                        i33 = 0;
                        i34 = 8;
                        i35 = 1;
                        i36 = 1;
                    } else {
                        c0083k3 = r33;
                        c0083k4 = c0083k;
                        c0083k5 = c0083k2;
                        i33 = 0;
                        i34 = 8;
                        i35 = 1;
                        i36 = 1;
                    }
                    if (this.f6182p == 2) {
                        i36 = i33;
                    }
                    if (i36 != 0) {
                        c0083k6 = c0083k3;
                    } else {
                        c0083k6 = c0083k3;
                    }
                    if (z15) {
                        if (this.f6126A == 1) {
                            float f117 = this.f6127B;
                            C0075c c0075cM244l119 = c0077e2.m244l();
                            c0075cM244l119.f174d.m181g(c0083k4, -1.0f);
                            c0075cM244l119.f174d.m181g(c0083k6, 1.0f);
                            c0075cM244l119.f174d.m181g(c0083kM243k2, f117);
                            c0075cM244l119.f174d.m181g(c0083kM243k, -f117);
                            c0077e2.m235c(c0075cM244l119);
                        } else {
                            float f118 = this.f6127B;
                            C0075c c0075cM244l1110 = c0077e2.m244l();
                            c0075cM244l1110.f174d.m181g(c0083kM243k2, -1.0f);
                            c0075cM244l1110.f174d.m181g(c0083kM243k, 1.0f);
                            c0075cM244l1110.f174d.m181g(c0083k4, f118);
                            c0075cM244l1110.f174d.m181g(c0083k6, -f118);
                            c0077e2.m235c(c0075cM244l1110);
                        }
                    }
                    if (c1519e2.m3361f()) {
                        C1519e c1519e18 = c1519e2;
                        C1522h c1522h16 = c1519e18.f6120f.f6118d;
                        float radians8 = (float) Math.toRadians(this.f6129D + 90.0f);
                        int iM3359d8 = c1519e18.m3359d();
                        EnumC1518d enumC1518d119 = EnumC1518d.LEFT;
                        C0083k c0083kM243k1111116 = c0077e2.m243k(mo3384g(enumC1518d119));
                        EnumC1518d enumC1518d1110 = EnumC1518d.TOP;
                        C0083k c0083kM243k1111117 = c0077e2.m243k(mo3384g(enumC1518d1110));
                        EnumC1518d enumC1518d1111 = EnumC1518d.RIGHT;
                        C0083k c0083kM243k1111118 = c0077e2.m243k(mo3384g(enumC1518d1111));
                        EnumC1518d enumC1518d1112 = EnumC1518d.BOTTOM;
                        C0083k c0083kM243k1111119 = c0077e2.m243k(mo3384g(enumC1518d1112));
                        C0083k c0083kM243k11111110 = c0077e2.m243k(c1522h16.mo3384g(enumC1518d119));
                        C0083k c0083kM243k11111111 = c0077e2.m243k(c1522h16.mo3384g(enumC1518d1110));
                        C0083k c0083kM243k11111112 = c0077e2.m243k(c1522h16.mo3384g(enumC1518d1111));
                        C0083k c0083kM243k11111113 = c0077e2.m243k(c1522h16.mo3384g(enumC1518d1112));
                        C0075c c0075cM244l1111 = c0077e2.m244l();
                        double d115 = radians8;
                        double dSin8 = Math.sin(d115);
                        double d116 = iM3359d8;
                        c0075cM244l1111.f174d.m181g(c0083kM243k11111111, 0.5f);
                        c0075cM244l1111.f174d.m181g(c0083kM243k11111113, 0.5f);
                        c0075cM244l1111.f174d.m181g(c0083kM243k1111117, -0.5f);
                        c0075cM244l1111.f174d.m181g(c0083kM243k1111119, -0.5f);
                        c0075cM244l1111.f172b = -((float) (dSin8 * d116));
                        c0077e2.m235c(c0075cM244l1111);
                        C0075c c0075cM244l1112 = c0077e2.m244l();
                        float fCos8 = (float) (Math.cos(d115) * d116);
                        c0075cM244l1112.f174d.m181g(c0083kM243k11111110, 0.5f);
                        c0075cM244l1112.f174d.m181g(c0083kM243k11111112, 0.5f);
                        c0075cM244l1112.f174d.m181g(c0083kM243k1111116, -0.5f);
                        c0075cM244l1112.f174d.m181g(c0083kM243k1111118, -0.5f);
                        c0075cM244l1112.f172b = -fCos8;
                        c0077e2.m235c(c0075cM244l1112);
                    }
                    this.f6172k = false;
                    this.f6174l = false;
                }
                z15 = false;
                int[] iArr10 = this.f6186t;
                iArr10[0] = i27;
                iArr10[1] = i28;
                if (z15) {
                    int i412 = this.f6126A;
                    i29 = -1;
                    if (i412 != 0) {
                    }
                    if (z15) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    enumC1521g4 = enumC1521gArr2[0];
                    enumC1521g5 = EnumC1521g.WRAP_CONTENT;
                    if (enumC1521g4 == enumC1521g5) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    if (z17) {
                        i19 = 0;
                    }
                    c1519e2 = this.f6140O;
                    boolean z2113 = !c1519e2.m3361f();
                    boolean z2114 = zArr[0];
                    boolean z2115 = zArr[1];
                    i31 = this.f6180o;
                    int[] iArr11 = this.f6128C;
                    if (i31 == 2) {
                        c1519e3 = c1519e;
                        r5 = i16;
                        i32 = i27;
                        r11 = i17;
                        r19 = r12;
                    } else {
                        c1519e3 = c1519e;
                        r5 = i16;
                        i32 = i27;
                        r11 = i17;
                        r19 = r12;
                    }
                    if (z9) {
                        c0083k3 = r33;
                        c0083k4 = c0083k;
                        c0083k5 = c0083k2;
                        i33 = 0;
                        i34 = 8;
                        i35 = 1;
                        i36 = 1;
                    } else {
                        c0083k3 = r33;
                        c0083k4 = c0083k;
                        c0083k5 = c0083k2;
                        i33 = 0;
                        i34 = 8;
                        i35 = 1;
                        i36 = 1;
                    }
                    if (this.f6182p == 2) {
                        i36 = i33;
                    }
                    if (i36 != 0) {
                        c0083k6 = c0083k3;
                    } else {
                        c0083k6 = c0083k3;
                    }
                    if (z15) {
                        if (this.f6126A == 1) {
                            float f119 = this.f6127B;
                            C0075c c0075cM244l1113 = c0077e2.m244l();
                            c0075cM244l1113.f174d.m181g(c0083k4, -1.0f);
                            c0075cM244l1113.f174d.m181g(c0083k6, 1.0f);
                            c0075cM244l1113.f174d.m181g(c0083kM243k2, f119);
                            c0075cM244l1113.f174d.m181g(c0083kM243k, -f119);
                            c0077e2.m235c(c0075cM244l1113);
                        } else {
                            float f1110 = this.f6127B;
                            C0075c c0075cM244l1114 = c0077e2.m244l();
                            c0075cM244l1114.f174d.m181g(c0083kM243k2, -1.0f);
                            c0075cM244l1114.f174d.m181g(c0083kM243k, 1.0f);
                            c0075cM244l1114.f174d.m181g(c0083k4, f1110);
                            c0075cM244l1114.f174d.m181g(c0083k6, -f1110);
                            c0077e2.m235c(c0075cM244l1114);
                        }
                    }
                    if (c1519e2.m3361f()) {
                        C1519e c1519e19 = c1519e2;
                        C1522h c1522h17 = c1519e19.f6120f.f6118d;
                        float radians9 = (float) Math.toRadians(this.f6129D + 90.0f);
                        int iM3359d9 = c1519e19.m3359d();
                        EnumC1518d enumC1518d1113 = EnumC1518d.LEFT;
                        C0083k c0083kM243k11111114 = c0077e2.m243k(mo3384g(enumC1518d1113));
                        EnumC1518d enumC1518d1114 = EnumC1518d.TOP;
                        C0083k c0083kM243k11111115 = c0077e2.m243k(mo3384g(enumC1518d1114));
                        EnumC1518d enumC1518d1115 = EnumC1518d.RIGHT;
                        C0083k c0083kM243k11111116 = c0077e2.m243k(mo3384g(enumC1518d1115));
                        EnumC1518d enumC1518d1116 = EnumC1518d.BOTTOM;
                        C0083k c0083kM243k11111117 = c0077e2.m243k(mo3384g(enumC1518d1116));
                        C0083k c0083kM243k11111118 = c0077e2.m243k(c1522h17.mo3384g(enumC1518d1113));
                        C0083k c0083kM243k11111119 = c0077e2.m243k(c1522h17.mo3384g(enumC1518d1114));
                        C0083k c0083kM243k111111110 = c0077e2.m243k(c1522h17.mo3384g(enumC1518d1115));
                        C0083k c0083kM243k111111111 = c0077e2.m243k(c1522h17.mo3384g(enumC1518d1116));
                        C0075c c0075cM244l1115 = c0077e2.m244l();
                        double d117 = radians9;
                        double dSin9 = Math.sin(d117);
                        double d118 = iM3359d9;
                        c0075cM244l1115.f174d.m181g(c0083kM243k11111119, 0.5f);
                        c0075cM244l1115.f174d.m181g(c0083kM243k111111111, 0.5f);
                        c0075cM244l1115.f174d.m181g(c0083kM243k11111115, -0.5f);
                        c0075cM244l1115.f174d.m181g(c0083kM243k11111117, -0.5f);
                        c0075cM244l1115.f172b = -((float) (dSin9 * d118));
                        c0077e2.m235c(c0075cM244l1115);
                        C0075c c0075cM244l1116 = c0077e2.m244l();
                        float fCos9 = (float) (Math.cos(d117) * d118);
                        c0075cM244l1116.f174d.m181g(c0083kM243k11111118, 0.5f);
                        c0075cM244l1116.f174d.m181g(c0083kM243k111111110, 0.5f);
                        c0075cM244l1116.f174d.m181g(c0083kM243k11111114, -0.5f);
                        c0075cM244l1116.f174d.m181g(c0083kM243k11111116, -0.5f);
                        c0075cM244l1116.f172b = -fCos9;
                        c0077e2.m235c(c0075cM244l1116);
                    }
                    this.f6172k = false;
                    this.f6174l = false;
                }
                i29 = -1;
                if (z15) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                enumC1521g4 = enumC1521gArr2[0];
                enumC1521g5 = EnumC1521g.WRAP_CONTENT;
                if (enumC1521g4 == enumC1521g5) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                if (z17) {
                    i19 = 0;
                }
                c1519e2 = this.f6140O;
                boolean z2116 = !c1519e2.m3361f();
                boolean z2117 = zArr[0];
                boolean z2118 = zArr[1];
                i31 = this.f6180o;
                int[] iArr12 = this.f6128C;
                if (i31 == 2) {
                    c1519e3 = c1519e;
                    r5 = i16;
                    i32 = i27;
                    r11 = i17;
                    r19 = r12;
                } else {
                    c1519e3 = c1519e;
                    r5 = i16;
                    i32 = i27;
                    r11 = i17;
                    r19 = r12;
                }
                if (z9) {
                    c0083k3 = r33;
                    c0083k4 = c0083k;
                    c0083k5 = c0083k2;
                    i33 = 0;
                    i34 = 8;
                    i35 = 1;
                    i36 = 1;
                } else {
                    c0083k3 = r33;
                    c0083k4 = c0083k;
                    c0083k5 = c0083k2;
                    i33 = 0;
                    i34 = 8;
                    i35 = 1;
                    i36 = 1;
                }
                if (this.f6182p == 2) {
                    i36 = i33;
                }
                if (i36 != 0) {
                    c0083k6 = c0083k3;
                } else {
                    c0083k6 = c0083k3;
                }
                if (z15) {
                    if (this.f6126A == 1) {
                        float f1111 = this.f6127B;
                        C0075c c0075cM244l1117 = c0077e2.m244l();
                        c0075cM244l1117.f174d.m181g(c0083k4, -1.0f);
                        c0075cM244l1117.f174d.m181g(c0083k6, 1.0f);
                        c0075cM244l1117.f174d.m181g(c0083kM243k2, f1111);
                        c0075cM244l1117.f174d.m181g(c0083kM243k, -f1111);
                        c0077e2.m235c(c0075cM244l1117);
                    } else {
                        float f1112 = this.f6127B;
                        C0075c c0075cM244l1118 = c0077e2.m244l();
                        c0075cM244l1118.f174d.m181g(c0083kM243k2, -1.0f);
                        c0075cM244l1118.f174d.m181g(c0083kM243k, 1.0f);
                        c0075cM244l1118.f174d.m181g(c0083k4, f1112);
                        c0075cM244l1118.f174d.m181g(c0083k6, -f1112);
                        c0077e2.m235c(c0075cM244l1118);
                    }
                }
                if (c1519e2.m3361f()) {
                    C1519e c1519e110 = c1519e2;
                    C1522h c1522h18 = c1519e110.f6120f.f6118d;
                    float radians10 = (float) Math.toRadians(this.f6129D + 90.0f);
                    int iM3359d10 = c1519e110.m3359d();
                    EnumC1518d enumC1518d1117 = EnumC1518d.LEFT;
                    C0083k c0083kM243k111111112 = c0077e2.m243k(mo3384g(enumC1518d1117));
                    EnumC1518d enumC1518d1118 = EnumC1518d.TOP;
                    C0083k c0083kM243k111111113 = c0077e2.m243k(mo3384g(enumC1518d1118));
                    EnumC1518d enumC1518d1119 = EnumC1518d.RIGHT;
                    C0083k c0083kM243k111111114 = c0077e2.m243k(mo3384g(enumC1518d1119));
                    EnumC1518d enumC1518d11110 = EnumC1518d.BOTTOM;
                    C0083k c0083kM243k111111115 = c0077e2.m243k(mo3384g(enumC1518d11110));
                    C0083k c0083kM243k111111116 = c0077e2.m243k(c1522h18.mo3384g(enumC1518d1117));
                    C0083k c0083kM243k111111117 = c0077e2.m243k(c1522h18.mo3384g(enumC1518d1118));
                    C0083k c0083kM243k111111118 = c0077e2.m243k(c1522h18.mo3384g(enumC1518d1119));
                    C0083k c0083kM243k111111119 = c0077e2.m243k(c1522h18.mo3384g(enumC1518d11110));
                    C0075c c0075cM244l1119 = c0077e2.m244l();
                    double d119 = radians10;
                    double dSin10 = Math.sin(d119);
                    double d1110 = iM3359d10;
                    c0075cM244l1119.f174d.m181g(c0083kM243k111111117, 0.5f);
                    c0075cM244l1119.f174d.m181g(c0083kM243k111111119, 0.5f);
                    c0075cM244l1119.f174d.m181g(c0083kM243k111111113, -0.5f);
                    c0075cM244l1119.f174d.m181g(c0083kM243k111111115, -0.5f);
                    c0075cM244l1119.f172b = -((float) (dSin10 * d1110));
                    c0077e2.m235c(c0075cM244l1119);
                    C0075c c0075cM244l11110 = c0077e2.m244l();
                    float fCos10 = (float) (Math.cos(d119) * d1110);
                    c0075cM244l11110.f174d.m181g(c0083kM243k111111116, 0.5f);
                    c0075cM244l11110.f174d.m181g(c0083kM243k111111118, 0.5f);
                    c0075cM244l11110.f174d.m181g(c0083kM243k111111112, -0.5f);
                    c0075cM244l11110.f174d.m181g(c0083kM243k111111114, -0.5f);
                    c0075cM244l11110.f172b = -fCos10;
                    c0077e2.m235c(c0075cM244l11110);
                }
                this.f6172k = false;
                this.f6174l = false;
            }
            c0083k = c0083kM243k4;
            c0083k2 = c0083kM243k5;
            i26 = i23;
            i27 = i24;
            i28 = i25;
            z15 = false;
            int[] iArr13 = this.f6186t;
            iArr13[0] = i27;
            iArr13[1] = i28;
            if (z15) {
                int i413 = this.f6126A;
                i29 = -1;
                if (i413 != 0) {
                }
                if (z15) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                enumC1521g4 = enumC1521gArr2[0];
                enumC1521g5 = EnumC1521g.WRAP_CONTENT;
                if (enumC1521g4 == enumC1521g5) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                if (z17) {
                    i19 = 0;
                }
                c1519e2 = this.f6140O;
                boolean z2119 = !c1519e2.m3361f();
                boolean z21110 = zArr[0];
                boolean z21111 = zArr[1];
                i31 = this.f6180o;
                int[] iArr14 = this.f6128C;
                if (i31 == 2) {
                    c1519e3 = c1519e;
                    r5 = i16;
                    i32 = i27;
                    r11 = i17;
                    r19 = r12;
                } else {
                    c1519e3 = c1519e;
                    r5 = i16;
                    i32 = i27;
                    r11 = i17;
                    r19 = r12;
                }
                if (z9) {
                    c0083k3 = r33;
                    c0083k4 = c0083k;
                    c0083k5 = c0083k2;
                    i33 = 0;
                    i34 = 8;
                    i35 = 1;
                    i36 = 1;
                } else {
                    c0083k3 = r33;
                    c0083k4 = c0083k;
                    c0083k5 = c0083k2;
                    i33 = 0;
                    i34 = 8;
                    i35 = 1;
                    i36 = 1;
                }
                if (this.f6182p == 2) {
                    i36 = i33;
                }
                if (i36 != 0) {
                    c0083k6 = c0083k3;
                } else {
                    c0083k6 = c0083k3;
                }
                if (z15) {
                    if (this.f6126A == 1) {
                        float f1113 = this.f6127B;
                        C0075c c0075cM244l11111 = c0077e2.m244l();
                        c0075cM244l11111.f174d.m181g(c0083k4, -1.0f);
                        c0075cM244l11111.f174d.m181g(c0083k6, 1.0f);
                        c0075cM244l11111.f174d.m181g(c0083kM243k2, f1113);
                        c0075cM244l11111.f174d.m181g(c0083kM243k, -f1113);
                        c0077e2.m235c(c0075cM244l11111);
                    } else {
                        float f1114 = this.f6127B;
                        C0075c c0075cM244l11112 = c0077e2.m244l();
                        c0075cM244l11112.f174d.m181g(c0083kM243k2, -1.0f);
                        c0075cM244l11112.f174d.m181g(c0083kM243k, 1.0f);
                        c0075cM244l11112.f174d.m181g(c0083k4, f1114);
                        c0075cM244l11112.f174d.m181g(c0083k6, -f1114);
                        c0077e2.m235c(c0075cM244l11112);
                    }
                }
                if (c1519e2.m3361f()) {
                    C1519e c1519e111 = c1519e2;
                    C1522h c1522h19 = c1519e111.f6120f.f6118d;
                    float radians11 = (float) Math.toRadians(this.f6129D + 90.0f);
                    int iM3359d11 = c1519e111.m3359d();
                    EnumC1518d enumC1518d11111 = EnumC1518d.LEFT;
                    C0083k c0083kM243k1111111110 = c0077e2.m243k(mo3384g(enumC1518d11111));
                    EnumC1518d enumC1518d11112 = EnumC1518d.TOP;
                    C0083k c0083kM243k1111111111 = c0077e2.m243k(mo3384g(enumC1518d11112));
                    EnumC1518d enumC1518d11113 = EnumC1518d.RIGHT;
                    C0083k c0083kM243k1111111112 = c0077e2.m243k(mo3384g(enumC1518d11113));
                    EnumC1518d enumC1518d11114 = EnumC1518d.BOTTOM;
                    C0083k c0083kM243k1111111113 = c0077e2.m243k(mo3384g(enumC1518d11114));
                    C0083k c0083kM243k1111111114 = c0077e2.m243k(c1522h19.mo3384g(enumC1518d11111));
                    C0083k c0083kM243k1111111115 = c0077e2.m243k(c1522h19.mo3384g(enumC1518d11112));
                    C0083k c0083kM243k1111111116 = c0077e2.m243k(c1522h19.mo3384g(enumC1518d11113));
                    C0083k c0083kM243k1111111117 = c0077e2.m243k(c1522h19.mo3384g(enumC1518d11114));
                    C0075c c0075cM244l11113 = c0077e2.m244l();
                    double d1111 = radians11;
                    double dSin11 = Math.sin(d1111);
                    double d1112 = iM3359d11;
                    c0075cM244l11113.f174d.m181g(c0083kM243k1111111115, 0.5f);
                    c0075cM244l11113.f174d.m181g(c0083kM243k1111111117, 0.5f);
                    c0075cM244l11113.f174d.m181g(c0083kM243k1111111111, -0.5f);
                    c0075cM244l11113.f174d.m181g(c0083kM243k1111111113, -0.5f);
                    c0075cM244l11113.f172b = -((float) (dSin11 * d1112));
                    c0077e2.m235c(c0075cM244l11113);
                    C0075c c0075cM244l11114 = c0077e2.m244l();
                    float fCos11 = (float) (Math.cos(d1111) * d1112);
                    c0075cM244l11114.f174d.m181g(c0083kM243k1111111114, 0.5f);
                    c0075cM244l11114.f174d.m181g(c0083kM243k1111111116, 0.5f);
                    c0075cM244l11114.f174d.m181g(c0083kM243k1111111110, -0.5f);
                    c0075cM244l11114.f174d.m181g(c0083kM243k1111111112, -0.5f);
                    c0075cM244l11114.f172b = -fCos11;
                    c0077e2.m235c(c0075cM244l11114);
                }
                this.f6172k = false;
                this.f6174l = false;
            }
            i29 = -1;
            if (z15) {
                z16 = false;
            } else {
                z16 = false;
            }
            enumC1521g4 = enumC1521gArr2[0];
            enumC1521g5 = EnumC1521g.WRAP_CONTENT;
            if (enumC1521g4 == enumC1521g5) {
                z17 = false;
            } else {
                z17 = false;
            }
            if (z17) {
                i19 = 0;
            }
            c1519e2 = this.f6140O;
            boolean z21112 = !c1519e2.m3361f();
            boolean z21113 = zArr[0];
            boolean z21114 = zArr[1];
            i31 = this.f6180o;
            int[] iArr15 = this.f6128C;
            if (i31 == 2) {
                c1519e3 = c1519e;
                r5 = i16;
                i32 = i27;
                r11 = i17;
                r19 = r12;
            } else {
                c1519e3 = c1519e;
                r5 = i16;
                i32 = i27;
                r11 = i17;
                r19 = r12;
            }
            if (z9) {
                c0083k3 = r33;
                c0083k4 = c0083k;
                c0083k5 = c0083k2;
                i33 = 0;
                i34 = 8;
                i35 = 1;
                i36 = 1;
            } else {
                c0083k3 = r33;
                c0083k4 = c0083k;
                c0083k5 = c0083k2;
                i33 = 0;
                i34 = 8;
                i35 = 1;
                i36 = 1;
            }
            if (this.f6182p == 2) {
                i36 = i33;
            }
            if (i36 != 0) {
                c0083k6 = c0083k3;
            } else {
                c0083k6 = c0083k3;
            }
            if (z15) {
                if (this.f6126A == 1) {
                    float f1115 = this.f6127B;
                    C0075c c0075cM244l11115 = c0077e2.m244l();
                    c0075cM244l11115.f174d.m181g(c0083k4, -1.0f);
                    c0075cM244l11115.f174d.m181g(c0083k6, 1.0f);
                    c0075cM244l11115.f174d.m181g(c0083kM243k2, f1115);
                    c0075cM244l11115.f174d.m181g(c0083kM243k, -f1115);
                    c0077e2.m235c(c0075cM244l11115);
                } else {
                    float f1116 = this.f6127B;
                    C0075c c0075cM244l11116 = c0077e2.m244l();
                    c0075cM244l11116.f174d.m181g(c0083kM243k2, -1.0f);
                    c0075cM244l11116.f174d.m181g(c0083kM243k, 1.0f);
                    c0075cM244l11116.f174d.m181g(c0083k4, f1116);
                    c0075cM244l11116.f174d.m181g(c0083k6, -f1116);
                    c0077e2.m235c(c0075cM244l11116);
                }
            }
            if (c1519e2.m3361f()) {
                C1519e c1519e112 = c1519e2;
                C1522h c1522h110 = c1519e112.f6120f.f6118d;
                float radians12 = (float) Math.toRadians(this.f6129D + 90.0f);
                int iM3359d12 = c1519e112.m3359d();
                EnumC1518d enumC1518d11115 = EnumC1518d.LEFT;
                C0083k c0083kM243k1111111118 = c0077e2.m243k(mo3384g(enumC1518d11115));
                EnumC1518d enumC1518d11116 = EnumC1518d.TOP;
                C0083k c0083kM243k1111111119 = c0077e2.m243k(mo3384g(enumC1518d11116));
                EnumC1518d enumC1518d11117 = EnumC1518d.RIGHT;
                C0083k c0083kM243k11111111110 = c0077e2.m243k(mo3384g(enumC1518d11117));
                EnumC1518d enumC1518d11118 = EnumC1518d.BOTTOM;
                C0083k c0083kM243k11111111111 = c0077e2.m243k(mo3384g(enumC1518d11118));
                C0083k c0083kM243k11111111112 = c0077e2.m243k(c1522h110.mo3384g(enumC1518d11115));
                C0083k c0083kM243k11111111113 = c0077e2.m243k(c1522h110.mo3384g(enumC1518d11116));
                C0083k c0083kM243k11111111114 = c0077e2.m243k(c1522h110.mo3384g(enumC1518d11117));
                C0083k c0083kM243k11111111115 = c0077e2.m243k(c1522h110.mo3384g(enumC1518d11118));
                C0075c c0075cM244l11117 = c0077e2.m244l();
                double d1113 = radians12;
                double dSin12 = Math.sin(d1113);
                double d1114 = iM3359d12;
                c0075cM244l11117.f174d.m181g(c0083kM243k11111111113, 0.5f);
                c0075cM244l11117.f174d.m181g(c0083kM243k11111111115, 0.5f);
                c0075cM244l11117.f174d.m181g(c0083kM243k1111111119, -0.5f);
                c0075cM244l11117.f174d.m181g(c0083kM243k11111111111, -0.5f);
                c0075cM244l11117.f172b = -((float) (dSin12 * d1114));
                c0077e2.m235c(c0075cM244l11117);
                C0075c c0075cM244l11118 = c0077e2.m244l();
                float fCos12 = (float) (Math.cos(d1113) * d1114);
                c0075cM244l11118.f174d.m181g(c0083kM243k11111111112, 0.5f);
                c0075cM244l11118.f174d.m181g(c0083kM243k11111111114, 0.5f);
                c0075cM244l11118.f174d.m181g(c0083kM243k1111111118, -0.5f);
                c0075cM244l11118.f174d.m181g(c0083kM243k11111111110, -0.5f);
                c0075cM244l11118.f172b = -fCos12;
                c0077e2.m235c(c0075cM244l11118);
            }
            this.f6172k = false;
            this.f6174l = false;
        }
        i11 = 1;
        i12 = 0;
        i14 = i12;
        i13 = i14;
        i15 = this.f6165g0;
        zArr = this.f6143R;
        i16 = i14;
        if (i15 == 8) {
            arrayList = this.f6142Q;
            size = arrayList.size();
            i17 = i13;
            i41 = i12;
            while (true) {
                if (i41 < size) {
                    if (!zArr[i12]) {
                        break;
                    } else {
                        return;
                    }
                }
                int i414 = size;
                hashSet2 = ((C1519e) arrayList.get(i41)).f6115a;
                if (hashSet2 != null) {
                    break;
                    break;
                }
                i41++;
                size = i414;
            }
        } else {
            i17 = i13;
        }
        z11 = this.f6172k;
        if (z11) {
            if (z11) {
                c0077e2.m236d(c0083kM243k, this.f6150Y);
                c0077e2.m236d(c0083kM243k2, this.f6150Y + this.f6146U);
                if (i17 != 0) {
                    c1523i2 = (C1523i) c1522h2;
                    weakReference3 = c1523i2.f6199G0;
                    if (weakReference3 != null) {
                        c1523i2.f6199G0 = new WeakReference(c1519e6);
                    } else {
                        c1523i2.f6199G0 = new WeakReference(c1519e6);
                    }
                    weakReference4 = c1523i2.f6201I0;
                    if (weakReference4 != null) {
                        c1523i2.f6201I0 = new WeakReference(c1519e7);
                    } else {
                        c1523i2.f6201I0 = new WeakReference(c1519e7);
                    }
                }
            }
            if (this.f6174l) {
                c0077e2.m236d(c0083kM243k3, this.f6151Z);
                c0077e2.m236d(c0083kM243k4, this.f6151Z + this.f6147V);
                hashSet = c1519e10.f6115a;
                if (hashSet != null) {
                    c0077e2.m236d(c0083kM243k5, this.f6151Z + this.f6153a0);
                }
                if (i16 != 0) {
                    c1523i = (C1523i) c1522h;
                    weakReference = c1523i.f6198F0;
                    if (weakReference != null) {
                        c1523i.f6198F0 = new WeakReference(c1519e8);
                    } else {
                        c1523i.f6198F0 = new WeakReference(c1519e8);
                    }
                    weakReference2 = c1523i.f6200H0;
                    if (weakReference2 != null) {
                        c1523i.f6200H0 = new WeakReference(c1519e9);
                    } else {
                        c1523i.f6200H0 = new WeakReference(c1519e9);
                    }
                }
            }
            if (this.f6172k) {
                ?? r15 = i12;
                this.f6172k = r15;
                this.f6174l = r15;
                return;
            }
        } else {
            if (z11) {
                c0077e2.m236d(c0083kM243k, this.f6150Y);
                c0077e2.m236d(c0083kM243k2, this.f6150Y + this.f6146U);
                if (i17 != 0) {
                    c1523i2 = (C1523i) c1522h2;
                    weakReference3 = c1523i2.f6199G0;
                    if (weakReference3 != null) {
                        c1523i2.f6199G0 = new WeakReference(c1519e6);
                    } else {
                        c1523i2.f6199G0 = new WeakReference(c1519e6);
                    }
                    weakReference4 = c1523i2.f6201I0;
                    if (weakReference4 != null) {
                        c1523i2.f6201I0 = new WeakReference(c1519e7);
                    } else {
                        c1523i2.f6201I0 = new WeakReference(c1519e7);
                    }
                }
            }
            if (this.f6174l) {
                c0077e2.m236d(c0083kM243k3, this.f6151Z);
                c0077e2.m236d(c0083kM243k4, this.f6151Z + this.f6147V);
                hashSet = c1519e10.f6115a;
                if (hashSet != null) {
                    c0077e2.m236d(c0083kM243k5, this.f6151Z + this.f6153a0);
                }
                if (i16 != 0) {
                    c1523i = (C1523i) c1522h;
                    weakReference = c1523i.f6198F0;
                    if (weakReference != null) {
                        c1523i.f6198F0 = new WeakReference(c1519e8);
                    } else {
                        c1523i.f6198F0 = new WeakReference(c1519e8);
                    }
                    weakReference2 = c1523i.f6200H0;
                    if (weakReference2 != null) {
                        c1523i.f6200H0 = new WeakReference(c1519e9);
                    } else {
                        c1523i.f6200H0 = new WeakReference(c1519e9);
                    }
                }
            }
            if (this.f6172k) {
                ?? r16 = i12;
                this.f6172k = r16;
                this.f6174l = r16;
                return;
            }
        }
        zArr2 = this.f6162f;
        if (z9) {
            c1519e = c1519e10;
            zArr3 = zArr2;
        } else {
            c1519e = c1519e10;
            zArr3 = zArr2;
        }
        if (this.f6145T != null) {
            if (m3396u(0)) {
                ((C1523i) this.f6145T).m3401N(this, 0);
                int i415 = i11;
                i39 = i415 == true ? 1 : 0;
                M3397v = i415;
            } else {
                i39 = i11;
                M3397v = m3397v();
            }
            if (m3396u(i39)) {
                ((C1523i) this.f6145T).m3401N(this, i39);
                zM3398w = true;
            } else {
                zM3398w = m3398w();
            }
            if (M3397v != 0) {
            }
            if (!zM3398w) {
                c0077e2.m238f(c0077e2.m243k(this.f6145T.f6136K), c0083kM243k4, 0, 1);
            }
            z12 = zM3398w;
            r12 = M3397v;
        } else {
            c1519e6 = c1519e6;
            r12 = 0;
            z12 = false;
        }
        i18 = this.f6146U;
        i19 = this.f6155b0;
        if (i18 >= i19) {
            i19 = i18;
        }
        i21 = this.f6147V;
        i22 = this.f6157c0;
        if (i21 < i22) {
            i23 = i22;
        } else {
            i23 = i21;
        }
        EnumC1521g[] enumC1521gArr3 = this.f6144S;
        enumC1521g = enumC1521gArr3[0];
        enumC1521g2 = EnumC1521g.MATCH_CONSTRAINT;
        if (enumC1521g != enumC1521g2) {
            z13 = true;
        } else {
            z13 = false;
        }
        enumC1521g3 = enumC1521gArr3[1];
        if (enumC1521g3 != enumC1521g2) {
            z14 = true;
        } else {
            z14 = false;
        }
        int i416 = this.f6149X;
        this.f6126A = i416;
        f11 = this.f6148W;
        this.f6127B = f11;
        i24 = this.f6184r;
        i25 = this.f6185s;
        if (f11 > 0.0f) {
            c0083k = c0083kM243k4;
            if (this.f6165g0 != 8) {
                if (enumC1521g == enumC1521g2) {
                    i27 = i24;
                } else {
                    i27 = i24;
                }
                if (enumC1521g3 == enumC1521g2) {
                    i38 = i25;
                } else {
                    i38 = i25;
                }
                if (enumC1521g != enumC1521g2) {
                    c0083k2 = c0083kM243k5;
                    if (enumC1521g != enumC1521g2) {
                        if (enumC1521g3 == enumC1521g2) {
                        }
                        z15 = true;
                    } else {
                        if (enumC1521g3 == enumC1521g2) {
                        }
                        z15 = true;
                    }
                    i28 = i38;
                    int[] iArr16 = this.f6186t;
                    iArr16[0] = i27;
                    iArr16[1] = i28;
                    if (z15) {
                        int i417 = this.f6126A;
                        i29 = -1;
                        if (i417 != 0) {
                        }
                        if (z15) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        enumC1521g4 = enumC1521gArr3[0];
                        enumC1521g5 = EnumC1521g.WRAP_CONTENT;
                        if (enumC1521g4 == enumC1521g5) {
                            z17 = false;
                        } else {
                            z17 = false;
                        }
                        if (z17) {
                            i19 = 0;
                        }
                        c1519e2 = this.f6140O;
                        boolean z21115 = !c1519e2.m3361f();
                        boolean z21116 = zArr[0];
                        boolean z21117 = zArr[1];
                        i31 = this.f6180o;
                        int[] iArr17 = this.f6128C;
                        if (i31 == 2) {
                            c1519e3 = c1519e;
                            r5 = i16;
                            i32 = i27;
                            r11 = i17;
                            r19 = r12;
                        } else {
                            c1519e3 = c1519e;
                            r5 = i16;
                            i32 = i27;
                            r11 = i17;
                            r19 = r12;
                        }
                        if (z9) {
                            c0083k3 = r33;
                            c0083k4 = c0083k;
                            c0083k5 = c0083k2;
                            i33 = 0;
                            i34 = 8;
                            i35 = 1;
                            i36 = 1;
                        } else {
                            c0083k3 = r33;
                            c0083k4 = c0083k;
                            c0083k5 = c0083k2;
                            i33 = 0;
                            i34 = 8;
                            i35 = 1;
                            i36 = 1;
                        }
                        if (this.f6182p == 2) {
                            i36 = i33;
                        }
                        if (i36 != 0) {
                            c0083k6 = c0083k3;
                        } else {
                            c0083k6 = c0083k3;
                        }
                        if (z15) {
                            if (this.f6126A == 1) {
                                float f1117 = this.f6127B;
                                C0075c c0075cM244l11119 = c0077e2.m244l();
                                c0075cM244l11119.f174d.m181g(c0083k4, -1.0f);
                                c0075cM244l11119.f174d.m181g(c0083k6, 1.0f);
                                c0075cM244l11119.f174d.m181g(c0083kM243k2, f1117);
                                c0075cM244l11119.f174d.m181g(c0083kM243k, -f1117);
                                c0077e2.m235c(c0075cM244l11119);
                            } else {
                                float f1118 = this.f6127B;
                                C0075c c0075cM244l111110 = c0077e2.m244l();
                                c0075cM244l111110.f174d.m181g(c0083kM243k2, -1.0f);
                                c0075cM244l111110.f174d.m181g(c0083kM243k, 1.0f);
                                c0075cM244l111110.f174d.m181g(c0083k4, f1118);
                                c0075cM244l111110.f174d.m181g(c0083k6, -f1118);
                                c0077e2.m235c(c0075cM244l111110);
                            }
                        }
                        if (c1519e2.m3361f()) {
                            C1519e c1519e113 = c1519e2;
                            C1522h c1522h111 = c1519e113.f6120f.f6118d;
                            float radians13 = (float) Math.toRadians(this.f6129D + 90.0f);
                            int iM3359d13 = c1519e113.m3359d();
                            EnumC1518d enumC1518d11119 = EnumC1518d.LEFT;
                            C0083k c0083kM243k11111111116 = c0077e2.m243k(mo3384g(enumC1518d11119));
                            EnumC1518d enumC1518d111110 = EnumC1518d.TOP;
                            C0083k c0083kM243k11111111117 = c0077e2.m243k(mo3384g(enumC1518d111110));
                            EnumC1518d enumC1518d111111 = EnumC1518d.RIGHT;
                            C0083k c0083kM243k11111111118 = c0077e2.m243k(mo3384g(enumC1518d111111));
                            EnumC1518d enumC1518d111112 = EnumC1518d.BOTTOM;
                            C0083k c0083kM243k11111111119 = c0077e2.m243k(mo3384g(enumC1518d111112));
                            C0083k c0083kM243k111111111110 = c0077e2.m243k(c1522h111.mo3384g(enumC1518d11119));
                            C0083k c0083kM243k111111111111 = c0077e2.m243k(c1522h111.mo3384g(enumC1518d111110));
                            C0083k c0083kM243k111111111112 = c0077e2.m243k(c1522h111.mo3384g(enumC1518d111111));
                            C0083k c0083kM243k111111111113 = c0077e2.m243k(c1522h111.mo3384g(enumC1518d111112));
                            C0075c c0075cM244l111111 = c0077e2.m244l();
                            double d1115 = radians13;
                            double dSin13 = Math.sin(d1115);
                            double d1116 = iM3359d13;
                            c0075cM244l111111.f174d.m181g(c0083kM243k111111111111, 0.5f);
                            c0075cM244l111111.f174d.m181g(c0083kM243k111111111113, 0.5f);
                            c0075cM244l111111.f174d.m181g(c0083kM243k11111111117, -0.5f);
                            c0075cM244l111111.f174d.m181g(c0083kM243k11111111119, -0.5f);
                            c0075cM244l111111.f172b = -((float) (dSin13 * d1116));
                            c0077e2.m235c(c0075cM244l111111);
                            C0075c c0075cM244l111112 = c0077e2.m244l();
                            float fCos13 = (float) (Math.cos(d1115) * d1116);
                            c0075cM244l111112.f174d.m181g(c0083kM243k111111111110, 0.5f);
                            c0075cM244l111112.f174d.m181g(c0083kM243k111111111112, 0.5f);
                            c0075cM244l111112.f174d.m181g(c0083kM243k11111111116, -0.5f);
                            c0075cM244l111112.f174d.m181g(c0083kM243k11111111118, -0.5f);
                            c0075cM244l111112.f172b = -fCos13;
                            c0077e2.m235c(c0075cM244l111112);
                        }
                        this.f6172k = false;
                        this.f6174l = false;
                    }
                    i29 = -1;
                    if (z15) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    enumC1521g4 = enumC1521gArr3[0];
                    enumC1521g5 = EnumC1521g.WRAP_CONTENT;
                    if (enumC1521g4 == enumC1521g5) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    if (z17) {
                        i19 = 0;
                    }
                    c1519e2 = this.f6140O;
                    boolean z21118 = !c1519e2.m3361f();
                    boolean z21119 = zArr[0];
                    boolean z211110 = zArr[1];
                    i31 = this.f6180o;
                    int[] iArr18 = this.f6128C;
                    if (i31 == 2) {
                        c1519e3 = c1519e;
                        r5 = i16;
                        i32 = i27;
                        r11 = i17;
                        r19 = r12;
                    } else {
                        c1519e3 = c1519e;
                        r5 = i16;
                        i32 = i27;
                        r11 = i17;
                        r19 = r12;
                    }
                    if (z9) {
                        c0083k3 = r33;
                        c0083k4 = c0083k;
                        c0083k5 = c0083k2;
                        i33 = 0;
                        i34 = 8;
                        i35 = 1;
                        i36 = 1;
                    } else {
                        c0083k3 = r33;
                        c0083k4 = c0083k;
                        c0083k5 = c0083k2;
                        i33 = 0;
                        i34 = 8;
                        i35 = 1;
                        i36 = 1;
                    }
                    if (this.f6182p == 2) {
                        i36 = i33;
                    }
                    if (i36 != 0) {
                        c0083k6 = c0083k3;
                    } else {
                        c0083k6 = c0083k3;
                    }
                    if (z15) {
                        if (this.f6126A == 1) {
                            float f1119 = this.f6127B;
                            C0075c c0075cM244l111113 = c0077e2.m244l();
                            c0075cM244l111113.f174d.m181g(c0083k4, -1.0f);
                            c0075cM244l111113.f174d.m181g(c0083k6, 1.0f);
                            c0075cM244l111113.f174d.m181g(c0083kM243k2, f1119);
                            c0075cM244l111113.f174d.m181g(c0083kM243k, -f1119);
                            c0077e2.m235c(c0075cM244l111113);
                        } else {
                            float f11110 = this.f6127B;
                            C0075c c0075cM244l111114 = c0077e2.m244l();
                            c0075cM244l111114.f174d.m181g(c0083kM243k2, -1.0f);
                            c0075cM244l111114.f174d.m181g(c0083kM243k, 1.0f);
                            c0075cM244l111114.f174d.m181g(c0083k4, f11110);
                            c0075cM244l111114.f174d.m181g(c0083k6, -f11110);
                            c0077e2.m235c(c0075cM244l111114);
                        }
                    }
                    if (c1519e2.m3361f()) {
                        C1519e c1519e114 = c1519e2;
                        C1522h c1522h112 = c1519e114.f6120f.f6118d;
                        float radians14 = (float) Math.toRadians(this.f6129D + 90.0f);
                        int iM3359d14 = c1519e114.m3359d();
                        EnumC1518d enumC1518d111113 = EnumC1518d.LEFT;
                        C0083k c0083kM243k111111111114 = c0077e2.m243k(mo3384g(enumC1518d111113));
                        EnumC1518d enumC1518d111114 = EnumC1518d.TOP;
                        C0083k c0083kM243k111111111115 = c0077e2.m243k(mo3384g(enumC1518d111114));
                        EnumC1518d enumC1518d111115 = EnumC1518d.RIGHT;
                        C0083k c0083kM243k111111111116 = c0077e2.m243k(mo3384g(enumC1518d111115));
                        EnumC1518d enumC1518d111116 = EnumC1518d.BOTTOM;
                        C0083k c0083kM243k111111111117 = c0077e2.m243k(mo3384g(enumC1518d111116));
                        C0083k c0083kM243k111111111118 = c0077e2.m243k(c1522h112.mo3384g(enumC1518d111113));
                        C0083k c0083kM243k111111111119 = c0077e2.m243k(c1522h112.mo3384g(enumC1518d111114));
                        C0083k c0083kM243k1111111111110 = c0077e2.m243k(c1522h112.mo3384g(enumC1518d111115));
                        C0083k c0083kM243k1111111111111 = c0077e2.m243k(c1522h112.mo3384g(enumC1518d111116));
                        C0075c c0075cM244l111115 = c0077e2.m244l();
                        double d1117 = radians14;
                        double dSin14 = Math.sin(d1117);
                        double d1118 = iM3359d14;
                        c0075cM244l111115.f174d.m181g(c0083kM243k111111111119, 0.5f);
                        c0075cM244l111115.f174d.m181g(c0083kM243k1111111111111, 0.5f);
                        c0075cM244l111115.f174d.m181g(c0083kM243k111111111115, -0.5f);
                        c0075cM244l111115.f174d.m181g(c0083kM243k111111111117, -0.5f);
                        c0075cM244l111115.f172b = -((float) (dSin14 * d1118));
                        c0077e2.m235c(c0075cM244l111115);
                        C0075c c0075cM244l111116 = c0077e2.m244l();
                        float fCos14 = (float) (Math.cos(d1117) * d1118);
                        c0075cM244l111116.f174d.m181g(c0083kM243k111111111118, 0.5f);
                        c0075cM244l111116.f174d.m181g(c0083kM243k1111111111110, 0.5f);
                        c0075cM244l111116.f174d.m181g(c0083kM243k111111111114, -0.5f);
                        c0075cM244l111116.f174d.m181g(c0083kM243k111111111116, -0.5f);
                        c0075cM244l111116.f172b = -fCos14;
                        c0077e2.m235c(c0075cM244l111116);
                    }
                    this.f6172k = false;
                    this.f6174l = false;
                }
                c0083k2 = c0083kM243k5;
                if (enumC1521g != enumC1521g2) {
                    if (enumC1521g3 == enumC1521g2) {
                    }
                    z15 = true;
                } else {
                    if (enumC1521g3 == enumC1521g2) {
                    }
                    z15 = true;
                }
                i28 = i38;
                int[] iArr19 = this.f6186t;
                iArr19[0] = i27;
                iArr19[1] = i28;
                if (z15) {
                    int i418 = this.f6126A;
                    i29 = -1;
                    if (i418 != 0) {
                    }
                    if (z15) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    enumC1521g4 = enumC1521gArr3[0];
                    enumC1521g5 = EnumC1521g.WRAP_CONTENT;
                    if (enumC1521g4 == enumC1521g5) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    if (z17) {
                        i19 = 0;
                    }
                    c1519e2 = this.f6140O;
                    boolean z211111 = !c1519e2.m3361f();
                    boolean z211112 = zArr[0];
                    boolean z211113 = zArr[1];
                    i31 = this.f6180o;
                    int[] iArr110 = this.f6128C;
                    if (i31 == 2) {
                        c1519e3 = c1519e;
                        r5 = i16;
                        i32 = i27;
                        r11 = i17;
                        r19 = r12;
                    } else {
                        c1519e3 = c1519e;
                        r5 = i16;
                        i32 = i27;
                        r11 = i17;
                        r19 = r12;
                    }
                    if (z9) {
                        c0083k3 = r33;
                        c0083k4 = c0083k;
                        c0083k5 = c0083k2;
                        i33 = 0;
                        i34 = 8;
                        i35 = 1;
                        i36 = 1;
                    } else {
                        c0083k3 = r33;
                        c0083k4 = c0083k;
                        c0083k5 = c0083k2;
                        i33 = 0;
                        i34 = 8;
                        i35 = 1;
                        i36 = 1;
                    }
                    if (this.f6182p == 2) {
                        i36 = i33;
                    }
                    if (i36 != 0) {
                        c0083k6 = c0083k3;
                    } else {
                        c0083k6 = c0083k3;
                    }
                    if (z15) {
                        if (this.f6126A == 1) {
                            float f11111 = this.f6127B;
                            C0075c c0075cM244l111117 = c0077e2.m244l();
                            c0075cM244l111117.f174d.m181g(c0083k4, -1.0f);
                            c0075cM244l111117.f174d.m181g(c0083k6, 1.0f);
                            c0075cM244l111117.f174d.m181g(c0083kM243k2, f11111);
                            c0075cM244l111117.f174d.m181g(c0083kM243k, -f11111);
                            c0077e2.m235c(c0075cM244l111117);
                        } else {
                            float f11112 = this.f6127B;
                            C0075c c0075cM244l111118 = c0077e2.m244l();
                            c0075cM244l111118.f174d.m181g(c0083kM243k2, -1.0f);
                            c0075cM244l111118.f174d.m181g(c0083kM243k, 1.0f);
                            c0075cM244l111118.f174d.m181g(c0083k4, f11112);
                            c0075cM244l111118.f174d.m181g(c0083k6, -f11112);
                            c0077e2.m235c(c0075cM244l111118);
                        }
                    }
                    if (c1519e2.m3361f()) {
                        C1519e c1519e115 = c1519e2;
                        C1522h c1522h113 = c1519e115.f6120f.f6118d;
                        float radians15 = (float) Math.toRadians(this.f6129D + 90.0f);
                        int iM3359d15 = c1519e115.m3359d();
                        EnumC1518d enumC1518d111117 = EnumC1518d.LEFT;
                        C0083k c0083kM243k1111111111112 = c0077e2.m243k(mo3384g(enumC1518d111117));
                        EnumC1518d enumC1518d111118 = EnumC1518d.TOP;
                        C0083k c0083kM243k1111111111113 = c0077e2.m243k(mo3384g(enumC1518d111118));
                        EnumC1518d enumC1518d111119 = EnumC1518d.RIGHT;
                        C0083k c0083kM243k1111111111114 = c0077e2.m243k(mo3384g(enumC1518d111119));
                        EnumC1518d enumC1518d1111110 = EnumC1518d.BOTTOM;
                        C0083k c0083kM243k1111111111115 = c0077e2.m243k(mo3384g(enumC1518d1111110));
                        C0083k c0083kM243k1111111111116 = c0077e2.m243k(c1522h113.mo3384g(enumC1518d111117));
                        C0083k c0083kM243k1111111111117 = c0077e2.m243k(c1522h113.mo3384g(enumC1518d111118));
                        C0083k c0083kM243k1111111111118 = c0077e2.m243k(c1522h113.mo3384g(enumC1518d111119));
                        C0083k c0083kM243k1111111111119 = c0077e2.m243k(c1522h113.mo3384g(enumC1518d1111110));
                        C0075c c0075cM244l111119 = c0077e2.m244l();
                        double d1119 = radians15;
                        double dSin15 = Math.sin(d1119);
                        double d11110 = iM3359d15;
                        c0075cM244l111119.f174d.m181g(c0083kM243k1111111111117, 0.5f);
                        c0075cM244l111119.f174d.m181g(c0083kM243k1111111111119, 0.5f);
                        c0075cM244l111119.f174d.m181g(c0083kM243k1111111111113, -0.5f);
                        c0075cM244l111119.f174d.m181g(c0083kM243k1111111111115, -0.5f);
                        c0075cM244l111119.f172b = -((float) (dSin15 * d11110));
                        c0077e2.m235c(c0075cM244l111119);
                        C0075c c0075cM244l1111110 = c0077e2.m244l();
                        float fCos15 = (float) (Math.cos(d1119) * d11110);
                        c0075cM244l1111110.f174d.m181g(c0083kM243k1111111111116, 0.5f);
                        c0075cM244l1111110.f174d.m181g(c0083kM243k1111111111118, 0.5f);
                        c0075cM244l1111110.f174d.m181g(c0083kM243k1111111111112, -0.5f);
                        c0075cM244l1111110.f174d.m181g(c0083kM243k1111111111114, -0.5f);
                        c0075cM244l1111110.f172b = -fCos15;
                        c0077e2.m235c(c0075cM244l1111110);
                    }
                    this.f6172k = false;
                    this.f6174l = false;
                }
                i29 = -1;
                if (z15) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                enumC1521g4 = enumC1521gArr3[0];
                enumC1521g5 = EnumC1521g.WRAP_CONTENT;
                if (enumC1521g4 == enumC1521g5) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                if (z17) {
                    i19 = 0;
                }
                c1519e2 = this.f6140O;
                boolean z211114 = !c1519e2.m3361f();
                boolean z211115 = zArr[0];
                boolean z211116 = zArr[1];
                i31 = this.f6180o;
                int[] iArr111 = this.f6128C;
                if (i31 == 2) {
                    c1519e3 = c1519e;
                    r5 = i16;
                    i32 = i27;
                    r11 = i17;
                    r19 = r12;
                } else {
                    c1519e3 = c1519e;
                    r5 = i16;
                    i32 = i27;
                    r11 = i17;
                    r19 = r12;
                }
                if (z9) {
                    c0083k3 = r33;
                    c0083k4 = c0083k;
                    c0083k5 = c0083k2;
                    i33 = 0;
                    i34 = 8;
                    i35 = 1;
                    i36 = 1;
                } else {
                    c0083k3 = r33;
                    c0083k4 = c0083k;
                    c0083k5 = c0083k2;
                    i33 = 0;
                    i34 = 8;
                    i35 = 1;
                    i36 = 1;
                }
                if (this.f6182p == 2) {
                    i36 = i33;
                }
                if (i36 != 0) {
                    c0083k6 = c0083k3;
                } else {
                    c0083k6 = c0083k3;
                }
                if (z15) {
                    if (this.f6126A == 1) {
                        float f11113 = this.f6127B;
                        C0075c c0075cM244l1111111 = c0077e2.m244l();
                        c0075cM244l1111111.f174d.m181g(c0083k4, -1.0f);
                        c0075cM244l1111111.f174d.m181g(c0083k6, 1.0f);
                        c0075cM244l1111111.f174d.m181g(c0083kM243k2, f11113);
                        c0075cM244l1111111.f174d.m181g(c0083kM243k, -f11113);
                        c0077e2.m235c(c0075cM244l1111111);
                    } else {
                        float f11114 = this.f6127B;
                        C0075c c0075cM244l1111112 = c0077e2.m244l();
                        c0075cM244l1111112.f174d.m181g(c0083kM243k2, -1.0f);
                        c0075cM244l1111112.f174d.m181g(c0083kM243k, 1.0f);
                        c0075cM244l1111112.f174d.m181g(c0083k4, f11114);
                        c0075cM244l1111112.f174d.m181g(c0083k6, -f11114);
                        c0077e2.m235c(c0075cM244l1111112);
                    }
                }
                if (c1519e2.m3361f()) {
                    C1519e c1519e116 = c1519e2;
                    C1522h c1522h114 = c1519e116.f6120f.f6118d;
                    float radians16 = (float) Math.toRadians(this.f6129D + 90.0f);
                    int iM3359d16 = c1519e116.m3359d();
                    EnumC1518d enumC1518d1111111 = EnumC1518d.LEFT;
                    C0083k c0083kM243k11111111111110 = c0077e2.m243k(mo3384g(enumC1518d1111111));
                    EnumC1518d enumC1518d1111112 = EnumC1518d.TOP;
                    C0083k c0083kM243k11111111111111 = c0077e2.m243k(mo3384g(enumC1518d1111112));
                    EnumC1518d enumC1518d1111113 = EnumC1518d.RIGHT;
                    C0083k c0083kM243k11111111111112 = c0077e2.m243k(mo3384g(enumC1518d1111113));
                    EnumC1518d enumC1518d1111114 = EnumC1518d.BOTTOM;
                    C0083k c0083kM243k11111111111113 = c0077e2.m243k(mo3384g(enumC1518d1111114));
                    C0083k c0083kM243k11111111111114 = c0077e2.m243k(c1522h114.mo3384g(enumC1518d1111111));
                    C0083k c0083kM243k11111111111115 = c0077e2.m243k(c1522h114.mo3384g(enumC1518d1111112));
                    C0083k c0083kM243k11111111111116 = c0077e2.m243k(c1522h114.mo3384g(enumC1518d1111113));
                    C0083k c0083kM243k11111111111117 = c0077e2.m243k(c1522h114.mo3384g(enumC1518d1111114));
                    C0075c c0075cM244l1111113 = c0077e2.m244l();
                    double d11111 = radians16;
                    double dSin16 = Math.sin(d11111);
                    double d11112 = iM3359d16;
                    c0075cM244l1111113.f174d.m181g(c0083kM243k11111111111115, 0.5f);
                    c0075cM244l1111113.f174d.m181g(c0083kM243k11111111111117, 0.5f);
                    c0075cM244l1111113.f174d.m181g(c0083kM243k11111111111111, -0.5f);
                    c0075cM244l1111113.f174d.m181g(c0083kM243k11111111111113, -0.5f);
                    c0075cM244l1111113.f172b = -((float) (dSin16 * d11112));
                    c0077e2.m235c(c0075cM244l1111113);
                    C0075c c0075cM244l1111114 = c0077e2.m244l();
                    float fCos16 = (float) (Math.cos(d11111) * d11112);
                    c0075cM244l1111114.f174d.m181g(c0083kM243k11111111111114, 0.5f);
                    c0075cM244l1111114.f174d.m181g(c0083kM243k11111111111116, 0.5f);
                    c0075cM244l1111114.f174d.m181g(c0083kM243k11111111111110, -0.5f);
                    c0075cM244l1111114.f174d.m181g(c0083kM243k11111111111112, -0.5f);
                    c0075cM244l1111114.f172b = -fCos16;
                    c0077e2.m235c(c0075cM244l1111114);
                }
                this.f6172k = false;
                this.f6174l = false;
                c1519e = c1519e;
                i26 = i23;
                z15 = true;
                i28 = i38;
                int[] iArr112 = this.f6186t;
                iArr112[0] = i27;
                iArr112[1] = i28;
                if (z15) {
                    int i419 = this.f6126A;
                    i29 = -1;
                    if (i419 != 0) {
                    }
                    if (z15) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    enumC1521g4 = enumC1521gArr3[0];
                    enumC1521g5 = EnumC1521g.WRAP_CONTENT;
                    if (enumC1521g4 == enumC1521g5) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    if (z17) {
                        i19 = 0;
                    }
                    c1519e2 = this.f6140O;
                    boolean z211117 = !c1519e2.m3361f();
                    boolean z211118 = zArr[0];
                    boolean z211119 = zArr[1];
                    i31 = this.f6180o;
                    int[] iArr113 = this.f6128C;
                    if (i31 == 2) {
                        c1519e3 = c1519e;
                        r5 = i16;
                        i32 = i27;
                        r11 = i17;
                        r19 = r12;
                    } else {
                        c1519e3 = c1519e;
                        r5 = i16;
                        i32 = i27;
                        r11 = i17;
                        r19 = r12;
                    }
                    if (z9) {
                        c0083k3 = r33;
                        c0083k4 = c0083k;
                        c0083k5 = c0083k2;
                        i33 = 0;
                        i34 = 8;
                        i35 = 1;
                        i36 = 1;
                    } else {
                        c0083k3 = r33;
                        c0083k4 = c0083k;
                        c0083k5 = c0083k2;
                        i33 = 0;
                        i34 = 8;
                        i35 = 1;
                        i36 = 1;
                    }
                    if (this.f6182p == 2) {
                        i36 = i33;
                    }
                    if (i36 != 0) {
                        c0083k6 = c0083k3;
                    } else {
                        c0083k6 = c0083k3;
                    }
                    if (z15) {
                        if (this.f6126A == 1) {
                            float f11115 = this.f6127B;
                            C0075c c0075cM244l1111115 = c0077e2.m244l();
                            c0075cM244l1111115.f174d.m181g(c0083k4, -1.0f);
                            c0075cM244l1111115.f174d.m181g(c0083k6, 1.0f);
                            c0075cM244l1111115.f174d.m181g(c0083kM243k2, f11115);
                            c0075cM244l1111115.f174d.m181g(c0083kM243k, -f11115);
                            c0077e2.m235c(c0075cM244l1111115);
                        } else {
                            float f11116 = this.f6127B;
                            C0075c c0075cM244l1111116 = c0077e2.m244l();
                            c0075cM244l1111116.f174d.m181g(c0083kM243k2, -1.0f);
                            c0075cM244l1111116.f174d.m181g(c0083kM243k, 1.0f);
                            c0075cM244l1111116.f174d.m181g(c0083k4, f11116);
                            c0075cM244l1111116.f174d.m181g(c0083k6, -f11116);
                            c0077e2.m235c(c0075cM244l1111116);
                        }
                    }
                    if (c1519e2.m3361f()) {
                        C1519e c1519e117 = c1519e2;
                        C1522h c1522h115 = c1519e117.f6120f.f6118d;
                        float radians17 = (float) Math.toRadians(this.f6129D + 90.0f);
                        int iM3359d17 = c1519e117.m3359d();
                        EnumC1518d enumC1518d1111115 = EnumC1518d.LEFT;
                        C0083k c0083kM243k11111111111118 = c0077e2.m243k(mo3384g(enumC1518d1111115));
                        EnumC1518d enumC1518d1111116 = EnumC1518d.TOP;
                        C0083k c0083kM243k11111111111119 = c0077e2.m243k(mo3384g(enumC1518d1111116));
                        EnumC1518d enumC1518d1111117 = EnumC1518d.RIGHT;
                        C0083k c0083kM243k111111111111110 = c0077e2.m243k(mo3384g(enumC1518d1111117));
                        EnumC1518d enumC1518d1111118 = EnumC1518d.BOTTOM;
                        C0083k c0083kM243k111111111111111 = c0077e2.m243k(mo3384g(enumC1518d1111118));
                        C0083k c0083kM243k111111111111112 = c0077e2.m243k(c1522h115.mo3384g(enumC1518d1111115));
                        C0083k c0083kM243k111111111111113 = c0077e2.m243k(c1522h115.mo3384g(enumC1518d1111116));
                        C0083k c0083kM243k111111111111114 = c0077e2.m243k(c1522h115.mo3384g(enumC1518d1111117));
                        C0083k c0083kM243k111111111111115 = c0077e2.m243k(c1522h115.mo3384g(enumC1518d1111118));
                        C0075c c0075cM244l1111117 = c0077e2.m244l();
                        double d11113 = radians17;
                        double dSin17 = Math.sin(d11113);
                        double d11114 = iM3359d17;
                        c0075cM244l1111117.f174d.m181g(c0083kM243k111111111111113, 0.5f);
                        c0075cM244l1111117.f174d.m181g(c0083kM243k111111111111115, 0.5f);
                        c0075cM244l1111117.f174d.m181g(c0083kM243k11111111111119, -0.5f);
                        c0075cM244l1111117.f174d.m181g(c0083kM243k111111111111111, -0.5f);
                        c0075cM244l1111117.f172b = -((float) (dSin17 * d11114));
                        c0077e2.m235c(c0075cM244l1111117);
                        C0075c c0075cM244l1111118 = c0077e2.m244l();
                        float fCos17 = (float) (Math.cos(d11113) * d11114);
                        c0075cM244l1111118.f174d.m181g(c0083kM243k111111111111112, 0.5f);
                        c0075cM244l1111118.f174d.m181g(c0083kM243k111111111111114, 0.5f);
                        c0075cM244l1111118.f174d.m181g(c0083kM243k11111111111118, -0.5f);
                        c0075cM244l1111118.f174d.m181g(c0083kM243k111111111111110, -0.5f);
                        c0075cM244l1111118.f172b = -fCos17;
                        c0077e2.m235c(c0075cM244l1111118);
                    }
                    this.f6172k = false;
                    this.f6174l = false;
                }
                i29 = -1;
                if (z15) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                enumC1521g4 = enumC1521gArr3[0];
                enumC1521g5 = EnumC1521g.WRAP_CONTENT;
                if (enumC1521g4 == enumC1521g5) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                if (z17) {
                    i19 = 0;
                }
                c1519e2 = this.f6140O;
                boolean z2111110 = !c1519e2.m3361f();
                boolean z2111111 = zArr[0];
                boolean z2111112 = zArr[1];
                i31 = this.f6180o;
                int[] iArr114 = this.f6128C;
                if (i31 == 2) {
                    c1519e3 = c1519e;
                    r5 = i16;
                    i32 = i27;
                    r11 = i17;
                    r19 = r12;
                } else {
                    c1519e3 = c1519e;
                    r5 = i16;
                    i32 = i27;
                    r11 = i17;
                    r19 = r12;
                }
                if (z9) {
                    c0083k3 = r33;
                    c0083k4 = c0083k;
                    c0083k5 = c0083k2;
                    i33 = 0;
                    i34 = 8;
                    i35 = 1;
                    i36 = 1;
                } else {
                    c0083k3 = r33;
                    c0083k4 = c0083k;
                    c0083k5 = c0083k2;
                    i33 = 0;
                    i34 = 8;
                    i35 = 1;
                    i36 = 1;
                }
                if (this.f6182p == 2) {
                    i36 = i33;
                }
                if (i36 != 0) {
                    c0083k6 = c0083k3;
                } else {
                    c0083k6 = c0083k3;
                }
                if (z15) {
                    if (this.f6126A == 1) {
                        float f11117 = this.f6127B;
                        C0075c c0075cM244l1111119 = c0077e2.m244l();
                        c0075cM244l1111119.f174d.m181g(c0083k4, -1.0f);
                        c0075cM244l1111119.f174d.m181g(c0083k6, 1.0f);
                        c0075cM244l1111119.f174d.m181g(c0083kM243k2, f11117);
                        c0075cM244l1111119.f174d.m181g(c0083kM243k, -f11117);
                        c0077e2.m235c(c0075cM244l1111119);
                    } else {
                        float f11118 = this.f6127B;
                        C0075c c0075cM244l11111110 = c0077e2.m244l();
                        c0075cM244l11111110.f174d.m181g(c0083kM243k2, -1.0f);
                        c0075cM244l11111110.f174d.m181g(c0083kM243k, 1.0f);
                        c0075cM244l11111110.f174d.m181g(c0083k4, f11118);
                        c0075cM244l11111110.f174d.m181g(c0083k6, -f11118);
                        c0077e2.m235c(c0075cM244l11111110);
                    }
                }
                if (c1519e2.m3361f()) {
                    C1519e c1519e118 = c1519e2;
                    C1522h c1522h116 = c1519e118.f6120f.f6118d;
                    float radians18 = (float) Math.toRadians(this.f6129D + 90.0f);
                    int iM3359d18 = c1519e118.m3359d();
                    EnumC1518d enumC1518d1111119 = EnumC1518d.LEFT;
                    C0083k c0083kM243k111111111111116 = c0077e2.m243k(mo3384g(enumC1518d1111119));
                    EnumC1518d enumC1518d11111110 = EnumC1518d.TOP;
                    C0083k c0083kM243k111111111111117 = c0077e2.m243k(mo3384g(enumC1518d11111110));
                    EnumC1518d enumC1518d11111111 = EnumC1518d.RIGHT;
                    C0083k c0083kM243k111111111111118 = c0077e2.m243k(mo3384g(enumC1518d11111111));
                    EnumC1518d enumC1518d11111112 = EnumC1518d.BOTTOM;
                    C0083k c0083kM243k111111111111119 = c0077e2.m243k(mo3384g(enumC1518d11111112));
                    C0083k c0083kM243k1111111111111110 = c0077e2.m243k(c1522h116.mo3384g(enumC1518d1111119));
                    C0083k c0083kM243k1111111111111111 = c0077e2.m243k(c1522h116.mo3384g(enumC1518d11111110));
                    C0083k c0083kM243k1111111111111112 = c0077e2.m243k(c1522h116.mo3384g(enumC1518d11111111));
                    C0083k c0083kM243k1111111111111113 = c0077e2.m243k(c1522h116.mo3384g(enumC1518d11111112));
                    C0075c c0075cM244l11111111 = c0077e2.m244l();
                    double d11115 = radians18;
                    double dSin18 = Math.sin(d11115);
                    double d11116 = iM3359d18;
                    c0075cM244l11111111.f174d.m181g(c0083kM243k1111111111111111, 0.5f);
                    c0075cM244l11111111.f174d.m181g(c0083kM243k1111111111111113, 0.5f);
                    c0075cM244l11111111.f174d.m181g(c0083kM243k111111111111117, -0.5f);
                    c0075cM244l11111111.f174d.m181g(c0083kM243k111111111111119, -0.5f);
                    c0075cM244l11111111.f172b = -((float) (dSin18 * d11116));
                    c0077e2.m235c(c0075cM244l11111111);
                    C0075c c0075cM244l11111112 = c0077e2.m244l();
                    float fCos18 = (float) (Math.cos(d11115) * d11116);
                    c0075cM244l11111112.f174d.m181g(c0083kM243k1111111111111110, 0.5f);
                    c0075cM244l11111112.f174d.m181g(c0083kM243k1111111111111112, 0.5f);
                    c0075cM244l11111112.f174d.m181g(c0083kM243k111111111111116, -0.5f);
                    c0075cM244l11111112.f174d.m181g(c0083kM243k111111111111118, -0.5f);
                    c0075cM244l11111112.f172b = -fCos18;
                    c0077e2.m235c(c0075cM244l11111112);
                }
                this.f6172k = false;
                this.f6174l = false;
            }
            z15 = false;
            int[] iArr115 = this.f6186t;
            iArr115[0] = i27;
            iArr115[1] = i28;
            if (z15) {
                int i4110 = this.f6126A;
                i29 = -1;
                if (i4110 != 0) {
                }
                if (z15) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                enumC1521g4 = enumC1521gArr3[0];
                enumC1521g5 = EnumC1521g.WRAP_CONTENT;
                if (enumC1521g4 == enumC1521g5) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                if (z17) {
                    i19 = 0;
                }
                c1519e2 = this.f6140O;
                boolean z2111113 = !c1519e2.m3361f();
                boolean z2111114 = zArr[0];
                boolean z2111115 = zArr[1];
                i31 = this.f6180o;
                int[] iArr116 = this.f6128C;
                if (i31 == 2) {
                    c1519e3 = c1519e;
                    r5 = i16;
                    i32 = i27;
                    r11 = i17;
                    r19 = r12;
                } else {
                    c1519e3 = c1519e;
                    r5 = i16;
                    i32 = i27;
                    r11 = i17;
                    r19 = r12;
                }
                if (z9) {
                    c0083k3 = r33;
                    c0083k4 = c0083k;
                    c0083k5 = c0083k2;
                    i33 = 0;
                    i34 = 8;
                    i35 = 1;
                    i36 = 1;
                } else {
                    c0083k3 = r33;
                    c0083k4 = c0083k;
                    c0083k5 = c0083k2;
                    i33 = 0;
                    i34 = 8;
                    i35 = 1;
                    i36 = 1;
                }
                if (this.f6182p == 2) {
                    i36 = i33;
                }
                if (i36 != 0) {
                    c0083k6 = c0083k3;
                } else {
                    c0083k6 = c0083k3;
                }
                if (z15) {
                    if (this.f6126A == 1) {
                        float f11119 = this.f6127B;
                        C0075c c0075cM244l11111113 = c0077e2.m244l();
                        c0075cM244l11111113.f174d.m181g(c0083k4, -1.0f);
                        c0075cM244l11111113.f174d.m181g(c0083k6, 1.0f);
                        c0075cM244l11111113.f174d.m181g(c0083kM243k2, f11119);
                        c0075cM244l11111113.f174d.m181g(c0083kM243k, -f11119);
                        c0077e2.m235c(c0075cM244l11111113);
                    } else {
                        float f111110 = this.f6127B;
                        C0075c c0075cM244l11111114 = c0077e2.m244l();
                        c0075cM244l11111114.f174d.m181g(c0083kM243k2, -1.0f);
                        c0075cM244l11111114.f174d.m181g(c0083kM243k, 1.0f);
                        c0075cM244l11111114.f174d.m181g(c0083k4, f111110);
                        c0075cM244l11111114.f174d.m181g(c0083k6, -f111110);
                        c0077e2.m235c(c0075cM244l11111114);
                    }
                }
                if (c1519e2.m3361f()) {
                    C1519e c1519e119 = c1519e2;
                    C1522h c1522h117 = c1519e119.f6120f.f6118d;
                    float radians19 = (float) Math.toRadians(this.f6129D + 90.0f);
                    int iM3359d19 = c1519e119.m3359d();
                    EnumC1518d enumC1518d11111113 = EnumC1518d.LEFT;
                    C0083k c0083kM243k1111111111111114 = c0077e2.m243k(mo3384g(enumC1518d11111113));
                    EnumC1518d enumC1518d11111114 = EnumC1518d.TOP;
                    C0083k c0083kM243k1111111111111115 = c0077e2.m243k(mo3384g(enumC1518d11111114));
                    EnumC1518d enumC1518d11111115 = EnumC1518d.RIGHT;
                    C0083k c0083kM243k1111111111111116 = c0077e2.m243k(mo3384g(enumC1518d11111115));
                    EnumC1518d enumC1518d11111116 = EnumC1518d.BOTTOM;
                    C0083k c0083kM243k1111111111111117 = c0077e2.m243k(mo3384g(enumC1518d11111116));
                    C0083k c0083kM243k1111111111111118 = c0077e2.m243k(c1522h117.mo3384g(enumC1518d11111113));
                    C0083k c0083kM243k1111111111111119 = c0077e2.m243k(c1522h117.mo3384g(enumC1518d11111114));
                    C0083k c0083kM243k11111111111111110 = c0077e2.m243k(c1522h117.mo3384g(enumC1518d11111115));
                    C0083k c0083kM243k11111111111111111 = c0077e2.m243k(c1522h117.mo3384g(enumC1518d11111116));
                    C0075c c0075cM244l11111115 = c0077e2.m244l();
                    double d11117 = radians19;
                    double dSin19 = Math.sin(d11117);
                    double d11118 = iM3359d19;
                    c0075cM244l11111115.f174d.m181g(c0083kM243k1111111111111119, 0.5f);
                    c0075cM244l11111115.f174d.m181g(c0083kM243k11111111111111111, 0.5f);
                    c0075cM244l11111115.f174d.m181g(c0083kM243k1111111111111115, -0.5f);
                    c0075cM244l11111115.f174d.m181g(c0083kM243k1111111111111117, -0.5f);
                    c0075cM244l11111115.f172b = -((float) (dSin19 * d11118));
                    c0077e2.m235c(c0075cM244l11111115);
                    C0075c c0075cM244l11111116 = c0077e2.m244l();
                    float fCos19 = (float) (Math.cos(d11117) * d11118);
                    c0075cM244l11111116.f174d.m181g(c0083kM243k1111111111111118, 0.5f);
                    c0075cM244l11111116.f174d.m181g(c0083kM243k11111111111111110, 0.5f);
                    c0075cM244l11111116.f174d.m181g(c0083kM243k1111111111111114, -0.5f);
                    c0075cM244l11111116.f174d.m181g(c0083kM243k1111111111111116, -0.5f);
                    c0075cM244l11111116.f172b = -fCos19;
                    c0077e2.m235c(c0075cM244l11111116);
                }
                this.f6172k = false;
                this.f6174l = false;
            }
            i29 = -1;
            if (z15) {
                z16 = false;
            } else {
                z16 = false;
            }
            enumC1521g4 = enumC1521gArr3[0];
            enumC1521g5 = EnumC1521g.WRAP_CONTENT;
            if (enumC1521g4 == enumC1521g5) {
                z17 = false;
            } else {
                z17 = false;
            }
            if (z17) {
                i19 = 0;
            }
            c1519e2 = this.f6140O;
            boolean z2111116 = !c1519e2.m3361f();
            boolean z2111117 = zArr[0];
            boolean z2111118 = zArr[1];
            i31 = this.f6180o;
            int[] iArr117 = this.f6128C;
            if (i31 == 2) {
                c1519e3 = c1519e;
                r5 = i16;
                i32 = i27;
                r11 = i17;
                r19 = r12;
            } else {
                c1519e3 = c1519e;
                r5 = i16;
                i32 = i27;
                r11 = i17;
                r19 = r12;
            }
            if (z9) {
                c0083k3 = r33;
                c0083k4 = c0083k;
                c0083k5 = c0083k2;
                i33 = 0;
                i34 = 8;
                i35 = 1;
                i36 = 1;
            } else {
                c0083k3 = r33;
                c0083k4 = c0083k;
                c0083k5 = c0083k2;
                i33 = 0;
                i34 = 8;
                i35 = 1;
                i36 = 1;
            }
            if (this.f6182p == 2) {
                i36 = i33;
            }
            if (i36 != 0) {
                c0083k6 = c0083k3;
            } else {
                c0083k6 = c0083k3;
            }
            if (z15) {
                if (this.f6126A == 1) {
                    float f111111 = this.f6127B;
                    C0075c c0075cM244l11111117 = c0077e2.m244l();
                    c0075cM244l11111117.f174d.m181g(c0083k4, -1.0f);
                    c0075cM244l11111117.f174d.m181g(c0083k6, 1.0f);
                    c0075cM244l11111117.f174d.m181g(c0083kM243k2, f111111);
                    c0075cM244l11111117.f174d.m181g(c0083kM243k, -f111111);
                    c0077e2.m235c(c0075cM244l11111117);
                } else {
                    float f111112 = this.f6127B;
                    C0075c c0075cM244l11111118 = c0077e2.m244l();
                    c0075cM244l11111118.f174d.m181g(c0083kM243k2, -1.0f);
                    c0075cM244l11111118.f174d.m181g(c0083kM243k, 1.0f);
                    c0075cM244l11111118.f174d.m181g(c0083k4, f111112);
                    c0075cM244l11111118.f174d.m181g(c0083k6, -f111112);
                    c0077e2.m235c(c0075cM244l11111118);
                }
            }
            if (c1519e2.m3361f()) {
                C1519e c1519e1110 = c1519e2;
                C1522h c1522h118 = c1519e1110.f6120f.f6118d;
                float radians110 = (float) Math.toRadians(this.f6129D + 90.0f);
                int iM3359d110 = c1519e1110.m3359d();
                EnumC1518d enumC1518d11111117 = EnumC1518d.LEFT;
                C0083k c0083kM243k11111111111111112 = c0077e2.m243k(mo3384g(enumC1518d11111117));
                EnumC1518d enumC1518d11111118 = EnumC1518d.TOP;
                C0083k c0083kM243k11111111111111113 = c0077e2.m243k(mo3384g(enumC1518d11111118));
                EnumC1518d enumC1518d11111119 = EnumC1518d.RIGHT;
                C0083k c0083kM243k11111111111111114 = c0077e2.m243k(mo3384g(enumC1518d11111119));
                EnumC1518d enumC1518d111111110 = EnumC1518d.BOTTOM;
                C0083k c0083kM243k11111111111111115 = c0077e2.m243k(mo3384g(enumC1518d111111110));
                C0083k c0083kM243k11111111111111116 = c0077e2.m243k(c1522h118.mo3384g(enumC1518d11111117));
                C0083k c0083kM243k11111111111111117 = c0077e2.m243k(c1522h118.mo3384g(enumC1518d11111118));
                C0083k c0083kM243k11111111111111118 = c0077e2.m243k(c1522h118.mo3384g(enumC1518d11111119));
                C0083k c0083kM243k11111111111111119 = c0077e2.m243k(c1522h118.mo3384g(enumC1518d111111110));
                C0075c c0075cM244l11111119 = c0077e2.m244l();
                double d11119 = radians110;
                double dSin110 = Math.sin(d11119);
                double d111110 = iM3359d110;
                c0075cM244l11111119.f174d.m181g(c0083kM243k11111111111111117, 0.5f);
                c0075cM244l11111119.f174d.m181g(c0083kM243k11111111111111119, 0.5f);
                c0075cM244l11111119.f174d.m181g(c0083kM243k11111111111111113, -0.5f);
                c0075cM244l11111119.f174d.m181g(c0083kM243k11111111111111115, -0.5f);
                c0075cM244l11111119.f172b = -((float) (dSin110 * d111110));
                c0077e2.m235c(c0075cM244l11111119);
                C0075c c0075cM244l111111110 = c0077e2.m244l();
                float fCos110 = (float) (Math.cos(d11119) * d111110);
                c0075cM244l111111110.f174d.m181g(c0083kM243k11111111111111116, 0.5f);
                c0075cM244l111111110.f174d.m181g(c0083kM243k11111111111111118, 0.5f);
                c0075cM244l111111110.f174d.m181g(c0083kM243k11111111111111112, -0.5f);
                c0075cM244l111111110.f174d.m181g(c0083kM243k11111111111111114, -0.5f);
                c0075cM244l111111110.f172b = -fCos110;
                c0077e2.m235c(c0075cM244l111111110);
            }
            this.f6172k = false;
            this.f6174l = false;
        }
        c0083k = c0083kM243k4;
        c0083k2 = c0083kM243k5;
        i26 = i23;
        i27 = i24;
        i28 = i25;
        z15 = false;
        int[] iArr118 = this.f6186t;
        iArr118[0] = i27;
        iArr118[1] = i28;
        if (z15) {
            int i4111 = this.f6126A;
            i29 = -1;
            if (i4111 != 0) {
            }
            if (z15) {
                z16 = false;
            } else {
                z16 = false;
            }
            enumC1521g4 = enumC1521gArr3[0];
            enumC1521g5 = EnumC1521g.WRAP_CONTENT;
            if (enumC1521g4 == enumC1521g5) {
                z17 = false;
            } else {
                z17 = false;
            }
            if (z17) {
                i19 = 0;
            }
            c1519e2 = this.f6140O;
            boolean z2111119 = !c1519e2.m3361f();
            boolean z21111110 = zArr[0];
            boolean z21111111 = zArr[1];
            i31 = this.f6180o;
            int[] iArr119 = this.f6128C;
            if (i31 == 2) {
                c1519e3 = c1519e;
                r5 = i16;
                i32 = i27;
                r11 = i17;
                r19 = r12;
            } else {
                c1519e3 = c1519e;
                r5 = i16;
                i32 = i27;
                r11 = i17;
                r19 = r12;
            }
            if (z9) {
                c0083k3 = r33;
                c0083k4 = c0083k;
                c0083k5 = c0083k2;
                i33 = 0;
                i34 = 8;
                i35 = 1;
                i36 = 1;
            } else {
                c0083k3 = r33;
                c0083k4 = c0083k;
                c0083k5 = c0083k2;
                i33 = 0;
                i34 = 8;
                i35 = 1;
                i36 = 1;
            }
            if (this.f6182p == 2) {
                i36 = i33;
            }
            if (i36 != 0) {
                c0083k6 = c0083k3;
            } else {
                c0083k6 = c0083k3;
            }
            if (z15) {
                if (this.f6126A == 1) {
                    float f111113 = this.f6127B;
                    C0075c c0075cM244l111111111 = c0077e2.m244l();
                    c0075cM244l111111111.f174d.m181g(c0083k4, -1.0f);
                    c0075cM244l111111111.f174d.m181g(c0083k6, 1.0f);
                    c0075cM244l111111111.f174d.m181g(c0083kM243k2, f111113);
                    c0075cM244l111111111.f174d.m181g(c0083kM243k, -f111113);
                    c0077e2.m235c(c0075cM244l111111111);
                } else {
                    float f111114 = this.f6127B;
                    C0075c c0075cM244l111111112 = c0077e2.m244l();
                    c0075cM244l111111112.f174d.m181g(c0083kM243k2, -1.0f);
                    c0075cM244l111111112.f174d.m181g(c0083kM243k, 1.0f);
                    c0075cM244l111111112.f174d.m181g(c0083k4, f111114);
                    c0075cM244l111111112.f174d.m181g(c0083k6, -f111114);
                    c0077e2.m235c(c0075cM244l111111112);
                }
            }
            if (c1519e2.m3361f()) {
                C1519e c1519e1111 = c1519e2;
                C1522h c1522h119 = c1519e1111.f6120f.f6118d;
                float radians111 = (float) Math.toRadians(this.f6129D + 90.0f);
                int iM3359d111 = c1519e1111.m3359d();
                EnumC1518d enumC1518d111111111 = EnumC1518d.LEFT;
                C0083k c0083kM243k111111111111111110 = c0077e2.m243k(mo3384g(enumC1518d111111111));
                EnumC1518d enumC1518d111111112 = EnumC1518d.TOP;
                C0083k c0083kM243k111111111111111111 = c0077e2.m243k(mo3384g(enumC1518d111111112));
                EnumC1518d enumC1518d111111113 = EnumC1518d.RIGHT;
                C0083k c0083kM243k111111111111111112 = c0077e2.m243k(mo3384g(enumC1518d111111113));
                EnumC1518d enumC1518d111111114 = EnumC1518d.BOTTOM;
                C0083k c0083kM243k111111111111111113 = c0077e2.m243k(mo3384g(enumC1518d111111114));
                C0083k c0083kM243k111111111111111114 = c0077e2.m243k(c1522h119.mo3384g(enumC1518d111111111));
                C0083k c0083kM243k111111111111111115 = c0077e2.m243k(c1522h119.mo3384g(enumC1518d111111112));
                C0083k c0083kM243k111111111111111116 = c0077e2.m243k(c1522h119.mo3384g(enumC1518d111111113));
                C0083k c0083kM243k111111111111111117 = c0077e2.m243k(c1522h119.mo3384g(enumC1518d111111114));
                C0075c c0075cM244l111111113 = c0077e2.m244l();
                double d111111 = radians111;
                double dSin111 = Math.sin(d111111);
                double d111112 = iM3359d111;
                c0075cM244l111111113.f174d.m181g(c0083kM243k111111111111111115, 0.5f);
                c0075cM244l111111113.f174d.m181g(c0083kM243k111111111111111117, 0.5f);
                c0075cM244l111111113.f174d.m181g(c0083kM243k111111111111111111, -0.5f);
                c0075cM244l111111113.f174d.m181g(c0083kM243k111111111111111113, -0.5f);
                c0075cM244l111111113.f172b = -((float) (dSin111 * d111112));
                c0077e2.m235c(c0075cM244l111111113);
                C0075c c0075cM244l111111114 = c0077e2.m244l();
                float fCos111 = (float) (Math.cos(d111111) * d111112);
                c0075cM244l111111114.f174d.m181g(c0083kM243k111111111111111114, 0.5f);
                c0075cM244l111111114.f174d.m181g(c0083kM243k111111111111111116, 0.5f);
                c0075cM244l111111114.f174d.m181g(c0083kM243k111111111111111110, -0.5f);
                c0075cM244l111111114.f174d.m181g(c0083kM243k111111111111111112, -0.5f);
                c0075cM244l111111114.f172b = -fCos111;
                c0077e2.m235c(c0075cM244l111111114);
            }
            this.f6172k = false;
            this.f6174l = false;
        }
        i29 = -1;
        if (z15) {
            z16 = false;
        } else {
            z16 = false;
        }
        enumC1521g4 = enumC1521gArr3[0];
        enumC1521g5 = EnumC1521g.WRAP_CONTENT;
        if (enumC1521g4 == enumC1521g5) {
            z17 = false;
        } else {
            z17 = false;
        }
        if (z17) {
            i19 = 0;
        }
        c1519e2 = this.f6140O;
        boolean z21111112 = !c1519e2.m3361f();
        boolean z21111113 = zArr[0];
        boolean z21111114 = zArr[1];
        i31 = this.f6180o;
        int[] iArr1110 = this.f6128C;
        if (i31 == 2) {
            c1519e3 = c1519e;
            r5 = i16;
            i32 = i27;
            r11 = i17;
            r19 = r12;
        } else {
            c1519e3 = c1519e;
            r5 = i16;
            i32 = i27;
            r11 = i17;
            r19 = r12;
        }
        if (z9) {
            c0083k3 = r33;
            c0083k4 = c0083k;
            c0083k5 = c0083k2;
            i33 = 0;
            i34 = 8;
            i35 = 1;
            i36 = 1;
        } else {
            c0083k3 = r33;
            c0083k4 = c0083k;
            c0083k5 = c0083k2;
            i33 = 0;
            i34 = 8;
            i35 = 1;
            i36 = 1;
        }
        if (this.f6182p == 2) {
            i36 = i33;
        }
        if (i36 != 0) {
            c0083k6 = c0083k3;
        } else {
            c0083k6 = c0083k3;
        }
        if (z15) {
            if (this.f6126A == 1) {
                float f111115 = this.f6127B;
                C0075c c0075cM244l111111115 = c0077e2.m244l();
                c0075cM244l111111115.f174d.m181g(c0083k4, -1.0f);
                c0075cM244l111111115.f174d.m181g(c0083k6, 1.0f);
                c0075cM244l111111115.f174d.m181g(c0083kM243k2, f111115);
                c0075cM244l111111115.f174d.m181g(c0083kM243k, -f111115);
                c0077e2.m235c(c0075cM244l111111115);
            } else {
                float f111116 = this.f6127B;
                C0075c c0075cM244l111111116 = c0077e2.m244l();
                c0075cM244l111111116.f174d.m181g(c0083kM243k2, -1.0f);
                c0075cM244l111111116.f174d.m181g(c0083kM243k, 1.0f);
                c0075cM244l111111116.f174d.m181g(c0083k4, f111116);
                c0075cM244l111111116.f174d.m181g(c0083k6, -f111116);
                c0077e2.m235c(c0075cM244l111111116);
            }
        }
        if (c1519e2.m3361f()) {
            C1519e c1519e1112 = c1519e2;
            C1522h c1522h1110 = c1519e1112.f6120f.f6118d;
            float radians112 = (float) Math.toRadians(this.f6129D + 90.0f);
            int iM3359d112 = c1519e1112.m3359d();
            EnumC1518d enumC1518d111111115 = EnumC1518d.LEFT;
            C0083k c0083kM243k111111111111111118 = c0077e2.m243k(mo3384g(enumC1518d111111115));
            EnumC1518d enumC1518d111111116 = EnumC1518d.TOP;
            C0083k c0083kM243k111111111111111119 = c0077e2.m243k(mo3384g(enumC1518d111111116));
            EnumC1518d enumC1518d111111117 = EnumC1518d.RIGHT;
            C0083k c0083kM243k1111111111111111110 = c0077e2.m243k(mo3384g(enumC1518d111111117));
            EnumC1518d enumC1518d111111118 = EnumC1518d.BOTTOM;
            C0083k c0083kM243k1111111111111111111 = c0077e2.m243k(mo3384g(enumC1518d111111118));
            C0083k c0083kM243k1111111111111111112 = c0077e2.m243k(c1522h1110.mo3384g(enumC1518d111111115));
            C0083k c0083kM243k1111111111111111113 = c0077e2.m243k(c1522h1110.mo3384g(enumC1518d111111116));
            C0083k c0083kM243k1111111111111111114 = c0077e2.m243k(c1522h1110.mo3384g(enumC1518d111111117));
            C0083k c0083kM243k1111111111111111115 = c0077e2.m243k(c1522h1110.mo3384g(enumC1518d111111118));
            C0075c c0075cM244l111111117 = c0077e2.m244l();
            double d111113 = radians112;
            double dSin112 = Math.sin(d111113);
            double d111114 = iM3359d112;
            c0075cM244l111111117.f174d.m181g(c0083kM243k1111111111111111113, 0.5f);
            c0075cM244l111111117.f174d.m181g(c0083kM243k1111111111111111115, 0.5f);
            c0075cM244l111111117.f174d.m181g(c0083kM243k111111111111111119, -0.5f);
            c0075cM244l111111117.f174d.m181g(c0083kM243k1111111111111111111, -0.5f);
            c0075cM244l111111117.f172b = -((float) (dSin112 * d111114));
            c0077e2.m235c(c0075cM244l111111117);
            C0075c c0075cM244l111111118 = c0077e2.m244l();
            float fCos112 = (float) (Math.cos(d111113) * d111114);
            c0075cM244l111111118.f174d.m181g(c0083kM243k1111111111111111112, 0.5f);
            c0075cM244l111111118.f174d.m181g(c0083kM243k1111111111111111114, 0.5f);
            c0075cM244l111111118.f174d.m181g(c0083kM243k111111111111111118, -0.5f);
            c0075cM244l111111118.f174d.m181g(c0083kM243k1111111111111111110, -0.5f);
            c0075cM244l111111118.f172b = -fCos112;
            c0077e2.m235c(c0075cM244l111111118);
        }
        this.f6172k = false;
        this.f6174l = false;
    }

    /* JADX INFO: renamed from: c */
    public boolean mo3353c() {
        return this.f6165g0 != 8;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x015d  */
    /* JADX WARN: Code duplicated, block: B:104:0x0197  */
    /* JADX WARN: Code duplicated, block: B:106:0x019e  */
    /* JADX WARN: Code duplicated, block: B:108:0x01a5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:225:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:227:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:234:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:236:0x040e  */
    /* JADX WARN: Code duplicated, block: B:245:0x042b  */
    /* JADX WARN: Code duplicated, block: B:262:0x045e  */
    /* JADX WARN: Code duplicated, block: B:264:0x0462  */
    /* JADX WARN: Code duplicated, block: B:275:0x0477  */
    /* JADX WARN: Code duplicated, block: B:280:0x0481  */
    /* JADX WARN: Code duplicated, block: B:282:0x0485  */
    /* JADX WARN: Code duplicated, block: B:283:0x0487  */
    /* JADX WARN: Code duplicated, block: B:286:0x048f  */
    /* JADX WARN: Code duplicated, block: B:294:0x04ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:295:0x04af  */
    /* JADX WARN: Code duplicated, block: B:296:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:298:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:307:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:321:0x04f1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:33:0x0081  */
    /* JADX WARN: Code duplicated, block: B:340:0x0529  */
    /* JADX WARN: Code duplicated, block: B:351:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x008b  */
    /* JADX WARN: Code duplicated, block: B:37:0x008f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0093  */
    /* JADX WARN: Code duplicated, block: B:43:0x009e  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00a5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:47:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:56:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:74:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:79:0x0106  */
    /* JADX WARN: Code duplicated, block: B:82:0x0110  */
    /* JADX WARN: Code duplicated, block: B:83:0x0112 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:85:0x0115  */
    /* JADX WARN: Code duplicated, block: B:88:0x011e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x0120  */
    /* JADX WARN: Code duplicated, block: B:90:0x0124 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0126  */
    /* JADX WARN: Code duplicated, block: B:92:0x012e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0136  */
    /* JADX WARN: Code duplicated, block: B:95:0x0139  */
    /* JADX WARN: Code duplicated, block: B:97:0x013f  */
    /* JADX INFO: renamed from: d */
    public final void m3381d(C0077e c0077e, boolean z9, boolean z11, boolean z12, boolean z13, C0083k c0083k, C0083k c0083k2, EnumC1521g enumC1521g, boolean z14, C1519e c1519e, C1519e c1519e2, int i11, int i12, int i13, int i14, float f11, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, int i15, int i16, int i17, int i18, float f12, boolean z21) {
        int i19;
        boolean z22;
        int i21;
        int i22;
        int i23;
        int iMin;
        int i24;
        int i25;
        boolean z23;
        EnumC1518d enumC1518d;
        EnumC1518d enumC1518d2;
        C0083k c0083kM243k;
        C0083k c0083kM243k2;
        C1519e c1519e3;
        C0083k c0083k3;
        int i26;
        int i27;
        boolean z24;
        boolean z25;
        boolean z26;
        boolean z27;
        C1522h c1522h;
        boolean z28;
        int iMin2;
        int i28;
        int iM3359d;
        int i29;
        HashSet hashSet;
        boolean z29;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        boolean z31;
        boolean z32;
        c0077e = c0077e;
        int i37 = i17;
        int i38 = i18;
        C0083k c0083kM243k3 = c0077e.m243k(c1519e);
        C0083k c0083kM243k4 = c0077e.m243k(c1519e2);
        C0083k c0083kM243k5 = c0077e.m243k(c1519e.f6120f);
        C0083k c0083kM243k6 = c0077e.m243k(c1519e2.f6120f);
        boolean zM3361f = c1519e.m3361f();
        boolean zM3361f2 = c1519e2.m3361f();
        boolean zM3361f3 = this.f6140O.m3361f();
        int i39 = zM3361f2 ? (zM3361f ? 1 : 0) + 1 : zM3361f ? 1 : 0;
        if (zM3361f3) {
            i39++;
        }
        int i41 = i39;
        int i42 = z15 ? 3 : i15;
        int i43 = AbstractC1520f.f6125b[enumC1521g.ordinal()];
        if (i43 != 1 && i43 != 2 && i43 != 3 && i43 == 4) {
            i19 = i42;
            z22 = i19 != 4;
            i21 = this.f6166h;
            if (i21 != -1 && z9) {
                this.f6166h = -1;
                i12 = i21;
                z22 = false;
            }
            i22 = this.f6168i;
            if (i22 != -1 || z9) {
                i22 = i12;
            } else {
                this.f6168i = -1;
                z22 = false;
            }
            i23 = i22;
            if (this.f6165g0 == 8) {
                iMin = 0;
                z22 = false;
            } else {
                iMin = i23;
            }
            if (!z21) {
                if (zM3361f && !zM3361f2 && !zM3361f3) {
                    c0077e.m236d(c0083kM243k3, i11);
                } else if (zM3361f && !zM3361f2) {
                    i24 = 8;
                    c0077e.m237e(c0083kM243k3, c0083kM243k5, c1519e.m3359d(), 8);
                }
                i24 = 8;
            } else {
                i24 = 8;
            }
            if (!z22) {
                if (i41 == 2 && !z15 && (i19 == 1 || i19 == 0)) {
                    int iMax = Math.max(i37, iMin);
                    if (i38 > 0) {
                        iMax = Math.min(i38, iMax);
                    }
                    c0077e.m237e(c0083kM243k4, c0083kM243k3, iMax, 8);
                    z23 = z13;
                    i25 = i37;
                    z22 = false;
                } else {
                    if (i37 == -2) {
                        i37 = iMin;
                    }
                    if (i38 == -2) {
                        i38 = iMin;
                    }
                    if (iMin > 0 && i19 != 1) {
                        iMin = 0;
                    }
                    if (i37 > 0) {
                        c0077e.m238f(c0083kM243k4, c0083kM243k3, i37, 8);
                        iMin = Math.max(iMin, i37);
                    }
                    if (i38 > 0) {
                        if (z11 || i19 != 1) {
                            c0077e.m239g(c0083kM243k4, c0083kM243k3, i38, 8);
                        }
                        iMin = Math.min(iMin, i38);
                    }
                    if (i19 == 1) {
                        if (z11) {
                            c0077e.m237e(c0083kM243k4, c0083kM243k3, iMin, 8);
                        } else if (z17) {
                            c0077e.m237e(c0083kM243k4, c0083kM243k3, iMin, 5);
                            c0077e.m239g(c0083kM243k4, c0083kM243k3, iMin, 8);
                        } else {
                            c0077e.m237e(c0083kM243k4, c0083kM243k3, iMin, 5);
                            c0077e.m239g(c0083kM243k4, c0083kM243k3, iMin, 8);
                        }
                    } else if (i19 == 2) {
                        enumC1518d = c1519e.f6119e;
                        enumC1518d2 = EnumC1518d.TOP;
                        if (enumC1518d != enumC1518d2 || enumC1518d == EnumC1518d.BOTTOM) {
                            c0083kM243k = c0077e.m243k(this.f6145T.mo3384g(enumC1518d2));
                            c0083kM243k2 = c0077e.m243k(this.f6145T.mo3384g(EnumC1518d.BOTTOM));
                        } else {
                            c0083kM243k = c0077e.m243k(this.f6145T.mo3384g(EnumC1518d.LEFT));
                            c0083kM243k2 = c0077e.m243k(this.f6145T.mo3384g(EnumC1518d.RIGHT));
                        }
                        C0075c c0075cM244l = c0077e.m244l();
                        int i44 = i37;
                        c0075cM244l.f174d.m181g(c0083kM243k4, -1.0f);
                        c0075cM244l.f174d.m181g(c0083kM243k3, 1.0f);
                        c0075cM244l.f174d.m181g(c0083kM243k2, f12);
                        c0075cM244l.f174d.m181g(c0083kM243k, -f12);
                        c0077e.m235c(c0075cM244l);
                        if (z11) {
                            z22 = false;
                        }
                        z23 = z13;
                        i25 = i44;
                    } else {
                        i25 = i37;
                        z23 = true;
                    }
                }
                if (z21 || z17) {
                    boolean z33 = z23;
                    if (i41 >= 2 && z11 && z33) {
                        c0077e.m238f(c0083kM243k3, c0083k, 0, 8);
                        C1519e c1519e4 = this.f6137L;
                        boolean z34 = z9 || c1519e4.f6120f == null;
                        if (!z9 && (c1519e3 = c1519e4.f6120f) != null) {
                            C1522h c1522h2 = c1519e3.f6118d;
                            if (c1522h2.f6148W != 0.0f) {
                                EnumC1521g[] enumC1521gArr = c1522h2.f6144S;
                                EnumC1521g enumC1521g2 = enumC1521gArr[0];
                                EnumC1521g enumC1521g3 = EnumC1521g.MATCH_CONSTRAINT;
                                if (enumC1521g2 == enumC1521g3 && enumC1521gArr[1] == enumC1521g3) {
                                    z34 = true;
                                } else {
                                    z34 = false;
                                }
                            } else {
                                z34 = false;
                            }
                        }
                        if (z34) {
                            c0077e.m238f(c0083k2, c0083kM243k4, 0, 8);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (zM3361f || zM3361f2 || zM3361f3) {
                    if (zM3361f && !zM3361f2) {
                        z28 = z11;
                        c0083kM243k4 = c0083kM243k4;
                        z23 = z23;
                        i28 = (z11 && (c1519e.f6120f.f6118d instanceof C1515a)) ? 8 : 5;
                        c0083k3 = c0083kM243k6;
                        c1519e2 = c1519e2;
                    } else if (zM3361f || !zM3361f2) {
                        c0083k3 = c0083kM243k6;
                        if (zM3361f && zM3361f2) {
                            C1522h c1522h3 = c1519e.f6120f.f6118d;
                            C1522h c1522h4 = c1519e2.f6120f.f6118d;
                            z23 = z23;
                            C1522h c1522h5 = this.f6145T;
                            int i45 = 6;
                            if (z22) {
                                if (i19 == 0) {
                                    if (i38 != 0 || i25 != 0) {
                                        i35 = 5;
                                        i36 = 5;
                                        z31 = true;
                                        z32 = false;
                                        z25 = true;
                                    } else if (c0083kM243k5.f218f && c0083k3.f218f) {
                                        c0077e.m237e(c0083kM243k3, c0083kM243k5, c1519e.m3359d(), 8);
                                        c0077e.m237e(c0083kM243k4, c0083k3, -c1519e2.m3359d(), 8);
                                        return;
                                    } else {
                                        i35 = 8;
                                        i36 = 8;
                                        z31 = false;
                                        z32 = true;
                                        z25 = false;
                                    }
                                    if ((c1522h3 instanceof C1515a) || (c1522h4 instanceof C1515a)) {
                                        i26 = i35;
                                        c0083kM243k5 = c0083kM243k5;
                                        c0077e = c0077e;
                                        i19 = i19;
                                        c0083kM243k3 = c0083kM243k3;
                                        c0083kM243k4 = c0083kM243k4;
                                        i45 = 6;
                                        z26 = z32;
                                        c0083k2 = c0083k2;
                                        z24 = z31;
                                        i27 = 4;
                                    } else {
                                        i26 = i35;
                                        c0083kM243k5 = c0083kM243k5;
                                        c0077e = c0077e;
                                        c0083kM243k3 = c0083kM243k3;
                                        c0083kM243k4 = c0083kM243k4;
                                        i45 = 6;
                                        z26 = z32;
                                        z24 = z31;
                                        i27 = i36;
                                        i19 = i19;
                                        c0083k2 = c0083k2;
                                    }
                                } else {
                                    if (i19 == 2) {
                                        if ((c1522h3 instanceof C1515a) || (c1522h4 instanceof C1515a)) {
                                            i26 = 5;
                                        } else {
                                            c0077e = c0077e;
                                            i19 = i19;
                                            c0083kM243k3 = c0083kM243k3;
                                            c0083kM243k4 = c0083kM243k4;
                                            c0083kM243k5 = c0083kM243k5;
                                            i45 = 6;
                                            i26 = 5;
                                            i27 = 5;
                                        }
                                        z24 = true;
                                        z25 = true;
                                        z26 = false;
                                        c0083k2 = c0083k2;
                                    } else if (i19 == 1) {
                                        i26 = 8;
                                    } else if (i19 == 3) {
                                        i19 = i19;
                                        if (this.f6126A == -1) {
                                            if (z18) {
                                                c0077e = c0077e;
                                                c0083k2 = c0083k2;
                                                c0083kM243k3 = c0083kM243k3;
                                                c0083kM243k4 = c0083kM243k4;
                                                c0083kM243k5 = c0083kM243k5;
                                                i45 = z11 ? 5 : 4;
                                            } else {
                                                c0077e = c0077e;
                                                c0083k2 = c0083k2;
                                                c0083kM243k3 = c0083kM243k3;
                                                c0083kM243k4 = c0083kM243k4;
                                                c0083kM243k5 = c0083kM243k5;
                                                i45 = 8;
                                            }
                                            i26 = 8;
                                        } else {
                                            if (z15) {
                                                if (i16 == 2 || i16 == 1) {
                                                    i33 = 5;
                                                    i34 = 4;
                                                } else {
                                                    i33 = 8;
                                                    i34 = 5;
                                                }
                                                i27 = i34;
                                                z24 = true;
                                                z25 = true;
                                                z26 = true;
                                            } else {
                                                if (i38 > 0) {
                                                    c0077e = c0077e;
                                                    c0083k2 = c0083k2;
                                                    c0083kM243k3 = c0083kM243k3;
                                                    c0083kM243k4 = c0083kM243k4;
                                                    c0083kM243k5 = c0083kM243k5;
                                                    i45 = 6;
                                                    i26 = 5;
                                                } else if (i38 != 0 || i25 != 0) {
                                                    c0077e = c0077e;
                                                    c0083k2 = c0083k2;
                                                    c0083kM243k3 = c0083kM243k3;
                                                    c0083kM243k4 = c0083kM243k4;
                                                    c0083kM243k5 = c0083kM243k5;
                                                    i45 = 6;
                                                    i26 = 5;
                                                    i27 = 4;
                                                } else if (z18) {
                                                    i33 = (c1522h3 == c1522h5 || c1522h4 == c1522h5) ? 5 : 4;
                                                    i27 = 4;
                                                    z24 = true;
                                                    z25 = true;
                                                    z26 = true;
                                                } else {
                                                    c0077e = c0077e;
                                                    c0083k2 = c0083k2;
                                                    c0083kM243k3 = c0083kM243k3;
                                                    c0083kM243k4 = c0083kM243k4;
                                                    c0083kM243k5 = c0083kM243k5;
                                                    i45 = 6;
                                                    i26 = 5;
                                                    i27 = 8;
                                                }
                                                z24 = true;
                                                z25 = true;
                                                z26 = true;
                                            }
                                            i26 = i33;
                                            c0077e = c0077e;
                                        }
                                        i27 = 5;
                                        z24 = true;
                                        z25 = true;
                                        z26 = true;
                                    } else {
                                        i26 = 5;
                                        i27 = 4;
                                        z24 = false;
                                        z25 = false;
                                    }
                                    i27 = 4;
                                    z24 = true;
                                    z25 = true;
                                    z26 = false;
                                    c0083k2 = c0083k2;
                                }
                                if (z25 || c0083kM243k5 != c0083k3 || c1522h3 == c1522h5) {
                                    z27 = true;
                                } else {
                                    z25 = false;
                                    z27 = false;
                                }
                                if (z24) {
                                    if (z22 && !z16 && !z18 && c0083kM243k5 == c0083k && c0083k3 == c0083k2) {
                                        i32 = 8;
                                        z28 = false;
                                        i31 = 8;
                                        z29 = false;
                                    } else {
                                        z28 = z11;
                                        z29 = z27;
                                        i31 = i26;
                                        i32 = i45;
                                    }
                                    C0083k c0083k4 = c0083kM243k5;
                                    c1522h = c1522h4;
                                    c0077e.m234b(c0083kM243k3, c0083k4, c1519e.m3359d(), f11, c0083k3, c0083kM243k4, c1519e2.m3359d(), i32);
                                    c0083kM243k5 = c0083k4;
                                    i26 = i31;
                                    z27 = z29;
                                } else {
                                    c1522h = c1522h4;
                                    z28 = z11;
                                }
                                if (this.f6165g0 != 8 && ((hashSet = c1519e2.f6115a) == null || hashSet.size() <= 0)) {
                                    return;
                                }
                                if (z25) {
                                    if (z28 && c0083kM243k5 != c0083k3 && !z22 && ((c1522h3 instanceof C1515a) || (c1522h instanceof C1515a))) {
                                        i26 = 6;
                                    }
                                    c0077e.m238f(c0083kM243k3, c0083kM243k5, c1519e.m3359d(), i26);
                                    c0077e.m239g(c0083kM243k4, c0083k3, -c1519e2.m3359d(), i26);
                                }
                                if (z28 || !z19 || (c1522h3 instanceof C1515a) || (c1522h instanceof C1515a) || c1522h == c1522h5) {
                                    iMin2 = i27;
                                } else {
                                    iMin2 = 6;
                                    i26 = 6;
                                    z27 = true;
                                }
                                if (z27) {
                                    if (z26 && (!z18 || z12)) {
                                        if (c1522h3 != c1522h5 && c1522h != c1522h5) {
                                            i45 = iMin2;
                                        }
                                        if ((c1522h3 instanceof C1525k) || (c1522h instanceof C1525k)) {
                                            i45 = 5;
                                        }
                                        if ((c1522h3 instanceof C1515a) || (c1522h instanceof C1515a)) {
                                            i45 = 5;
                                        }
                                        if (z18) {
                                            i29 = 5;
                                        } else {
                                            i29 = i45;
                                        }
                                        iMin2 = Math.max(i29, iMin2);
                                    }
                                    if (z28) {
                                        iMin2 = Math.min(i26, iMin2);
                                        if (z15 && !z18 && (c1522h3 == c1522h5 || c1522h == c1522h5)) {
                                            iMin2 = 4;
                                        }
                                    }
                                    c0077e.m237e(c0083kM243k3, c0083kM243k5, c1519e.m3359d(), iMin2);
                                    c0077e.m237e(c0083kM243k4, c0083k3, -c1519e2.m3359d(), iMin2);
                                }
                                if (z28) {
                                    if (c0083k == c0083kM243k5) {
                                        iM3359d = c1519e.m3359d();
                                    } else {
                                        iM3359d = 0;
                                    }
                                    if (c0083kM243k5 != c0083k) {
                                        c0077e.m238f(c0083kM243k3, c0083k, iM3359d, 5);
                                    }
                                }
                                if (z28 || !z22 || i13 != 0 || i25 != 0) {
                                    i28 = 5;
                                } else if (z22 && i19 == 3) {
                                    c0077e.m238f(c0083kM243k4, c0083kM243k3, 0, 8);
                                    i28 = 5;
                                } else {
                                    i28 = 5;
                                    c0077e.m238f(c0083kM243k4, c0083kM243k3, 0, 5);
                                }
                            } else {
                                if (c0083kM243k5.f218f && c0083k3.f218f) {
                                    c0077e.m234b(c0083kM243k3, c0083kM243k5, c1519e.m3359d(), f11, c0083k3, c0083kM243k4, c1519e2.m3359d(), 8);
                                    if (z11 && z23) {
                                        int iM3359d2 = c1519e2.f6120f != null ? c1519e2.m3359d() : 0;
                                        if (c0083k3 != c0083k2) {
                                            c0077e.m238f(c0083k2, c0083kM243k4, iM3359d2, 5);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                i26 = 5;
                                i27 = 4;
                                z24 = true;
                                z25 = true;
                            }
                            z26 = false;
                            if (z25) {
                                z27 = true;
                            } else {
                                z27 = true;
                            }
                            if (z24) {
                                if (z22) {
                                    z28 = z11;
                                    z29 = z27;
                                    i31 = i26;
                                    i32 = i45;
                                } else {
                                    z28 = z11;
                                    z29 = z27;
                                    i31 = i26;
                                    i32 = i45;
                                }
                                C0083k c0083k5 = c0083kM243k5;
                                c1522h = c1522h4;
                                c0077e.m234b(c0083kM243k3, c0083k5, c1519e.m3359d(), f11, c0083k3, c0083kM243k4, c1519e2.m3359d(), i32);
                                c0083kM243k5 = c0083k5;
                                i26 = i31;
                                z27 = z29;
                            } else {
                                c1522h = c1522h4;
                                z28 = z11;
                            }
                            if (this.f6165g0 != 8) {
                            }
                            if (z25) {
                                if (z28) {
                                    i26 = 6;
                                }
                                c0077e.m238f(c0083kM243k3, c0083kM243k5, c1519e.m3359d(), i26);
                                c0077e.m239g(c0083kM243k4, c0083k3, -c1519e2.m3359d(), i26);
                            }
                            if (z28) {
                                iMin2 = i27;
                            } else {
                                iMin2 = i27;
                            }
                            if (z27) {
                                if (z26) {
                                    if (c1522h3 != c1522h5) {
                                        i45 = iMin2;
                                    }
                                    if (c1522h3 instanceof C1525k) {
                                        i45 = 5;
                                    } else {
                                        i45 = 5;
                                    }
                                    if (c1522h3 instanceof C1515a) {
                                        i45 = 5;
                                    } else {
                                        i45 = 5;
                                    }
                                    if (z18) {
                                        i29 = 5;
                                    } else {
                                        i29 = i45;
                                    }
                                    iMin2 = Math.max(i29, iMin2);
                                }
                                if (z28) {
                                    iMin2 = Math.min(i26, iMin2);
                                    if (z15) {
                                        iMin2 = 4;
                                    }
                                }
                                c0077e.m237e(c0083kM243k3, c0083kM243k5, c1519e.m3359d(), iMin2);
                                c0077e.m237e(c0083kM243k4, c0083k3, -c1519e2.m3359d(), iMin2);
                            }
                            if (z28) {
                                if (c0083k == c0083kM243k5) {
                                    iM3359d = c1519e.m3359d();
                                } else {
                                    iM3359d = 0;
                                }
                                if (c0083kM243k5 != c0083k) {
                                    c0077e.m238f(c0083kM243k3, c0083k, iM3359d, 5);
                                }
                            }
                            if (z28) {
                                i28 = 5;
                            } else {
                                i28 = 5;
                            }
                        }
                    } else {
                        c0083k3 = c0083kM243k6;
                        c0077e.m237e(c0083kM243k4, c0083k3, -c1519e2.m3359d(), 8);
                        if (z11) {
                            c0077e.m238f(c0083kM243k3, c0083k, 0, 5);
                            c1519e2 = c1519e2;
                            i28 = 5;
                            c0083kM243k4 = c0083kM243k4;
                            z23 = z23;
                        }
                        z28 = z11;
                    }
                    if (z28 || !z23) {
                        return;
                    }
                    int iM3359d3 = c1519e2.f6120f != null ? c1519e2.m3359d() : 0;
                    if (c0083k3 != c0083k2) {
                        c0077e.m238f(c0083k2, c0083kM243k4, iM3359d3, i28);
                        return;
                    }
                    return;
                }
                c0083k3 = c0083kM243k6;
                i28 = 5;
                z28 = z11;
                if (z28) {
                    return;
                } else {
                    return;
                }
            }
            if (z14) {
                c0077e.m237e(c0083kM243k4, c0083kM243k3, 0, 3);
                if (i13 > 0) {
                    c0077e.m238f(c0083kM243k4, c0083kM243k3, i13, i24);
                }
                if (i14 < Integer.MAX_VALUE) {
                    c0077e.m239g(c0083kM243k4, c0083kM243k3, i14, i24);
                }
            } else {
                c0077e.m237e(c0083kM243k4, c0083kM243k3, iMin, i24);
            }
            z23 = z13;
            i25 = i37;
            if (z21) {
            }
            boolean z35 = z23;
            if (i41 >= 2) {
            }
        }
        i19 = i42;
        i21 = this.f6166h;
        if (i21 != -1) {
            this.f6166h = -1;
            i12 = i21;
            z22 = false;
        }
        i22 = this.f6168i;
        if (i22 != -1) {
            i22 = i12;
        } else {
            i22 = i12;
        }
        i23 = i22;
        if (this.f6165g0 == 8) {
            iMin = 0;
            z22 = false;
        } else {
            iMin = i23;
        }
        if (!z21) {
            i24 = 8;
        } else if (zM3361f) {
            if (zM3361f) {
                i24 = 8;
            } else {
                i24 = 8;
            }
        } else if (zM3361f) {
            i24 = 8;
        } else {
            i24 = 8;
        }
        if (!z22) {
            if (i41 == 2) {
                if (i37 == -2) {
                    i37 = iMin;
                }
                if (i38 == -2) {
                    i38 = iMin;
                }
                if (iMin > 0) {
                    iMin = 0;
                }
                if (i37 > 0) {
                    c0077e.m238f(c0083kM243k4, c0083kM243k3, i37, 8);
                    iMin = Math.max(iMin, i37);
                }
                if (i38 > 0) {
                    if (z11) {
                        c0077e.m239g(c0083kM243k4, c0083kM243k3, i38, 8);
                    } else {
                        c0077e.m239g(c0083kM243k4, c0083kM243k3, i38, 8);
                    }
                    iMin = Math.min(iMin, i38);
                }
                if (i19 == 1) {
                    if (z11) {
                        c0077e.m237e(c0083kM243k4, c0083kM243k3, iMin, 8);
                    } else if (z17) {
                        c0077e.m237e(c0083kM243k4, c0083kM243k3, iMin, 5);
                        c0077e.m239g(c0083kM243k4, c0083kM243k3, iMin, 8);
                    } else {
                        c0077e.m237e(c0083kM243k4, c0083kM243k3, iMin, 5);
                        c0077e.m239g(c0083kM243k4, c0083kM243k3, iMin, 8);
                    }
                } else if (i19 == 2) {
                    enumC1518d = c1519e.f6119e;
                    enumC1518d2 = EnumC1518d.TOP;
                    if (enumC1518d != enumC1518d2) {
                        c0083kM243k = c0077e.m243k(this.f6145T.mo3384g(enumC1518d2));
                        c0083kM243k2 = c0077e.m243k(this.f6145T.mo3384g(EnumC1518d.BOTTOM));
                    } else {
                        c0083kM243k = c0077e.m243k(this.f6145T.mo3384g(enumC1518d2));
                        c0083kM243k2 = c0077e.m243k(this.f6145T.mo3384g(EnumC1518d.BOTTOM));
                    }
                    C0075c c0075cM244l2 = c0077e.m244l();
                    int i46 = i37;
                    c0075cM244l2.f174d.m181g(c0083kM243k4, -1.0f);
                    c0075cM244l2.f174d.m181g(c0083kM243k3, 1.0f);
                    c0075cM244l2.f174d.m181g(c0083kM243k2, f12);
                    c0075cM244l2.f174d.m181g(c0083kM243k, -f12);
                    c0077e.m235c(c0075cM244l2);
                    if (z11) {
                        z22 = false;
                    }
                    z23 = z13;
                    i25 = i46;
                } else {
                    i25 = i37;
                    z23 = true;
                }
            } else {
                if (i37 == -2) {
                    i37 = iMin;
                }
                if (i38 == -2) {
                    i38 = iMin;
                }
                if (iMin > 0) {
                    iMin = 0;
                }
                if (i37 > 0) {
                    c0077e.m238f(c0083kM243k4, c0083kM243k3, i37, 8);
                    iMin = Math.max(iMin, i37);
                }
                if (i38 > 0) {
                    if (z11) {
                        c0077e.m239g(c0083kM243k4, c0083kM243k3, i38, 8);
                    } else {
                        c0077e.m239g(c0083kM243k4, c0083kM243k3, i38, 8);
                    }
                    iMin = Math.min(iMin, i38);
                }
                if (i19 == 1) {
                    if (z11) {
                        c0077e.m237e(c0083kM243k4, c0083kM243k3, iMin, 8);
                    } else if (z17) {
                        c0077e.m237e(c0083kM243k4, c0083kM243k3, iMin, 5);
                        c0077e.m239g(c0083kM243k4, c0083kM243k3, iMin, 8);
                    } else {
                        c0077e.m237e(c0083kM243k4, c0083kM243k3, iMin, 5);
                        c0077e.m239g(c0083kM243k4, c0083kM243k3, iMin, 8);
                    }
                } else if (i19 == 2) {
                    enumC1518d = c1519e.f6119e;
                    enumC1518d2 = EnumC1518d.TOP;
                    if (enumC1518d != enumC1518d2) {
                        c0083kM243k = c0077e.m243k(this.f6145T.mo3384g(enumC1518d2));
                        c0083kM243k2 = c0077e.m243k(this.f6145T.mo3384g(EnumC1518d.BOTTOM));
                    } else {
                        c0083kM243k = c0077e.m243k(this.f6145T.mo3384g(enumC1518d2));
                        c0083kM243k2 = c0077e.m243k(this.f6145T.mo3384g(EnumC1518d.BOTTOM));
                    }
                    C0075c c0075cM244l3 = c0077e.m244l();
                    int i47 = i37;
                    c0075cM244l3.f174d.m181g(c0083kM243k4, -1.0f);
                    c0075cM244l3.f174d.m181g(c0083kM243k3, 1.0f);
                    c0075cM244l3.f174d.m181g(c0083kM243k2, f12);
                    c0075cM244l3.f174d.m181g(c0083kM243k, -f12);
                    c0077e.m235c(c0075cM244l3);
                    if (z11) {
                        z22 = false;
                    }
                    z23 = z13;
                    i25 = i47;
                } else {
                    i25 = i37;
                    z23 = true;
                }
            }
            if (z21) {
            }
            boolean z36 = z23;
            if (i41 >= 2) {
            }
        }
        if (z14) {
            c0077e.m237e(c0083kM243k4, c0083kM243k3, 0, 3);
            if (i13 > 0) {
                c0077e.m238f(c0083kM243k4, c0083kM243k3, i13, i24);
            }
            if (i14 < Integer.MAX_VALUE) {
                c0077e.m239g(c0083kM243k4, c0083kM243k3, i14, i24);
            }
        } else {
            c0077e.m237e(c0083kM243k4, c0083kM243k3, iMin, i24);
        }
        z23 = z13;
        i25 = i37;
        if (z21) {
        }
        boolean z37 = z23;
        if (i41 >= 2) {
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m3382e(C0077e c0077e) {
        c0077e.m243k(this.f6133H);
        c0077e.m243k(this.f6134I);
        c0077e.m243k(this.f6135J);
        c0077e.m243k(this.f6136K);
        if (this.f6153a0 > 0) {
            c0077e.m243k(this.f6137L);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m3383f() {
        if (this.f6158d == null) {
            C3838m c3838m = new C3838m(this);
            c3838m.f20372h.f20341e = EnumC3831f.LEFT;
            c3838m.f20373i.f20341e = EnumC3831f.RIGHT;
            c3838m.f20370f = 0;
            this.f6158d = c3838m;
        }
        if (this.f6160e == null) {
            C3841p c3841p = new C3841p(this);
            C3832g c3832g = new C3832g(c3841p);
            c3841p.f20356k = c3832g;
            c3841p.f20357l = null;
            c3841p.f20372h.f20341e = EnumC3831f.TOP;
            c3841p.f20373i.f20341e = EnumC3831f.BOTTOM;
            c3832g.f20341e = EnumC3831f.BASELINE;
            c3841p.f20370f = 1;
            this.f6160e = c3841p;
        }
    }

    /* JADX INFO: renamed from: g */
    public C1519e mo3384g(EnumC1518d enumC1518d) {
        switch (AbstractC1520f.f6124a[enumC1518d.ordinal()]) {
            case 1:
                return this.f6133H;
            case 2:
                return this.f6134I;
            case 3:
                return this.f6135J;
            case 4:
                return this.f6136K;
            case 5:
                return this.f6137L;
            case 6:
                return this.f6140O;
            case 7:
                return this.f6138M;
            case 8:
                return this.f6139N;
            case 9:
                return null;
            default:
                throw new AssertionError(enumC1518d.name());
        }
    }

    /* JADX INFO: renamed from: h */
    public final EnumC1521g m3385h(int i11) {
        EnumC1521g[] enumC1521gArr = this.f6144S;
        if (i11 == 0) {
            return enumC1521gArr[0];
        }
        if (i11 == 1) {
            return enumC1521gArr[1];
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final int m3386i() {
        if (this.f6165g0 == 8) {
            return 0;
        }
        return this.f6147V;
    }

    /* JADX INFO: renamed from: j */
    public final C1522h m3387j(int i11) {
        C1519e c1519e;
        C1519e c1519e2;
        if (i11 != 0) {
            if (i11 == 1 && (c1519e2 = (c1519e = this.f6136K).f6120f) != null && c1519e2.f6120f == c1519e) {
                return c1519e2.f6118d;
            }
            return null;
        }
        C1519e c1519e3 = this.f6135J;
        C1519e c1519e4 = c1519e3.f6120f;
        if (c1519e4 == null || c1519e4.f6120f != c1519e3) {
            return null;
        }
        return c1519e4.f6118d;
    }

    /* JADX INFO: renamed from: k */
    public final C1522h m3388k(int i11) {
        C1519e c1519e;
        C1519e c1519e2;
        if (i11 != 0) {
            if (i11 == 1 && (c1519e2 = (c1519e = this.f6134I).f6120f) != null && c1519e2.f6120f == c1519e) {
                return c1519e2.f6118d;
            }
            return null;
        }
        C1519e c1519e3 = this.f6133H;
        C1519e c1519e4 = c1519e3.f6120f;
        if (c1519e4 == null || c1519e4.f6120f != c1519e3) {
            return null;
        }
        return c1519e4.f6118d;
    }

    /* JADX INFO: renamed from: l */
    public void mo3389l(StringBuilder sb2) {
        sb2.append("  " + this.f6170j + ":{\n");
        StringBuilder sb3 = new StringBuilder("    actualWidth:");
        sb3.append(this.f6146U);
        sb2.append(sb3.toString());
        sb2.append("\n");
        sb2.append("    actualHeight:" + this.f6147V);
        sb2.append("\n");
        sb2.append("    actualLeft:" + this.f6150Y);
        sb2.append("\n");
        sb2.append("    actualTop:" + this.f6151Z);
        sb2.append("\n");
        m3368n(sb2, "left", this.f6133H);
        m3368n(sb2, "top", this.f6134I);
        m3368n(sb2, "right", this.f6135J);
        m3368n(sb2, "bottom", this.f6136K);
        m3368n(sb2, "baseline", this.f6137L);
        m3368n(sb2, "centerX", this.f6138M);
        m3368n(sb2, "centerY", this.f6139N);
        int i11 = this.f6146U;
        int i12 = this.f6155b0;
        int[] iArr = this.f6128C;
        int i13 = iArr[0];
        int i14 = this.f6187u;
        int i15 = this.f6184r;
        float f11 = this.f6189w;
        float[] fArr = this.f6173k0;
        float f12 = fArr[0];
        m3367m(sb2, "    width", i11, i12, i13, i14, i15, f11);
        int i16 = this.f6147V;
        int i17 = this.f6157c0;
        int i18 = iArr[1];
        int i19 = this.f6190x;
        int i21 = this.f6185s;
        float f13 = this.f6192z;
        float f14 = fArr[1];
        m3367m(sb2, "    height", i16, i17, i18, i19, i21, f13);
        float f15 = this.f6148W;
        int i22 = this.f6149X;
        if (f15 != 0.0f) {
            sb2.append("    dimensionRatio");
            sb2.append(" :  [");
            sb2.append(f15);
            sb2.append(",");
            sb2.append(i22);
            sb2.append("");
            sb2.append("],\n");
        }
        m3366E(sb2, "    horizontalBias", this.f6159d0, 0.5f);
        m3366E(sb2, "    verticalBias", this.f6161e0, 0.5f);
        m3365D(this.f6169i0, 0, "    horizontalChainStyle", sb2);
        m3365D(this.f6171j0, 0, "    verticalChainStyle", sb2);
        sb2.append("  }");
    }

    /* JADX INFO: renamed from: o */
    public final int m3390o() {
        if (this.f6165g0 == 8) {
            return 0;
        }
        return this.f6146U;
    }

    /* JADX INFO: renamed from: p */
    public final int m3391p() {
        C1522h c1522h = this.f6145T;
        return (c1522h == null || !(c1522h instanceof C1523i)) ? this.f6150Y : ((C1523i) c1522h).f6211w0 + this.f6150Y;
    }

    /* JADX INFO: renamed from: q */
    public final int m3392q() {
        C1522h c1522h = this.f6145T;
        return (c1522h == null || !(c1522h instanceof C1523i)) ? this.f6151Z : ((C1523i) c1522h).f6212x0 + this.f6151Z;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x003a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x003b A[RETURN] */
    /* JADX INFO: renamed from: r */
    public final boolean m3393r(int i11) {
        if (i11 == 0) {
            if ((this.f6133H.f6120f != null ? 1 : 0) + (this.f6135J.f6120f != null ? 1 : 0) < 2) {
                return true;
            }
            return false;
        }
        if ((this.f6134I.f6120f != null ? 1 : 0) + (this.f6136K.f6120f != null ? 1 : 0) + (this.f6137L.f6120f != null ? 1 : 0) < 2) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m3394s(int i11, int i12) {
        C1519e c1519e;
        C1519e c1519e2;
        C1519e c1519e3;
        C1519e c1519e4;
        if (i11 == 0) {
            C1519e c1519e5 = this.f6133H;
            C1519e c1519e6 = c1519e5.f6120f;
            if (c1519e6 == null || !c1519e6.f6117c || (c1519e4 = (c1519e3 = this.f6135J).f6120f) == null || !c1519e4.f6117c) {
                return false;
            }
            return (c1519e4.m3358c() - c1519e3.m3359d()) - (c1519e5.m3359d() + c1519e5.f6120f.m3358c()) >= i12;
        }
        C1519e c1519e7 = this.f6134I;
        C1519e c1519e8 = c1519e7.f6120f;
        if (c1519e8 == null || !c1519e8.f6117c || (c1519e2 = (c1519e = this.f6136K).f6120f) == null || !c1519e2.f6117c) {
            return false;
        }
        return (c1519e2.m3358c() - c1519e.m3359d()) - (c1519e7.m3359d() + c1519e7.f6120f.m3358c()) >= i12;
    }

    /* JADX INFO: renamed from: t */
    public final void m3395t(EnumC1518d enumC1518d, C1522h c1522h, EnumC1518d enumC1518d2, int i11, int i12) {
        mo3384g(enumC1518d).m3356a(c1522h.mo3384g(enumC1518d2), i11, i12);
    }

    public String toString() {
        StringBuilder sbM170v = AbstractC0073a.m170v("");
        sbM170v.append(this.f6167h0 != null ? AbstractC0073a.m167s(new StringBuilder("id: "), this.f6167h0, " ") : "");
        sbM170v.append("(");
        sbM170v.append(this.f6150Y);
        sbM170v.append(ArcCommonLog.TAG_COMMA);
        sbM170v.append(this.f6151Z);
        sbM170v.append(") - (");
        sbM170v.append(this.f6146U);
        sbM170v.append(" x ");
        return AbstractC6317a.m14169m(sbM170v, this.f6147V, ")");
    }

    /* JADX INFO: renamed from: u */
    public final boolean m3396u(int i11) {
        C1519e c1519e;
        C1519e c1519e2;
        int i12 = i11 * 2;
        C1519e[] c1519eArr = this.f6141P;
        C1519e c1519e3 = c1519eArr[i12];
        C1519e c1519e4 = c1519e3.f6120f;
        return (c1519e4 == null || c1519e4.f6120f == c1519e3 || (c1519e2 = (c1519e = c1519eArr[i12 + 1]).f6120f) == null || c1519e2.f6120f != c1519e) ? false : true;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m3397v() {
        C1519e c1519e = this.f6133H;
        C1519e c1519e2 = c1519e.f6120f;
        if (c1519e2 != null && c1519e2.f6120f == c1519e) {
            return true;
        }
        C1519e c1519e3 = this.f6135J;
        C1519e c1519e4 = c1519e3.f6120f;
        return c1519e4 != null && c1519e4.f6120f == c1519e3;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m3398w() {
        C1519e c1519e = this.f6134I;
        C1519e c1519e2 = c1519e.f6120f;
        if (c1519e2 != null && c1519e2.f6120f == c1519e) {
            return true;
        }
        C1519e c1519e3 = this.f6136K;
        C1519e c1519e4 = c1519e3.f6120f;
        return c1519e4 != null && c1519e4.f6120f == c1519e3;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m3399x() {
        return this.f6164g && this.f6165g0 != 8;
    }

    /* JADX INFO: renamed from: y */
    public boolean mo3354y() {
        if (this.f6172k) {
            return true;
        }
        return this.f6133H.f6117c && this.f6135J.f6117c;
    }

    /* JADX INFO: renamed from: z */
    public boolean mo3355z() {
        if (this.f6174l) {
            return true;
        }
        return this.f6134I.f6117c && this.f6136K.f6117c;
    }
}
