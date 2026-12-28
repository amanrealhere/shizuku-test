package p450t0;

import android.os.Trace;
import android.util.SparseArray;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6419x;
import mu.AbstractC7336s;
import p004a3.C0076d;
import p024b1.C0972b;
import p024b1.C0974d;
import p024b1.C0975e;
import p040c0.C1308v0;
import p042c2.C1474v;
import p079d0.C3645g1;
import p080d1.AbstractC3709o;
import p080d1.C3716v;
import p109e1.AbstractC4166b;
import p20.C8114d;
import p334o2.C7783n;
import p465u0.AbstractC9968c0;
import p465u0.C9963a;
import p465u0.C9965b;
import p465u0.C9966b0;
import p465u0.C9967c;
import p465u0.C9970d0;
import p465u0.C9971e;
import p465u0.C9974h;
import p465u0.C9975i;
import p465u0.C9976j;
import p465u0.C9977k;
import p465u0.C9978l;
import p465u0.C9979m;
import p465u0.C9980n;
import p465u0.C9981o;
import p465u0.C9982p;
import p465u0.C9984r;
import p465u0.C9985s;
import p465u0.C9987u;
import p465u0.C9989w;
import p465u0.C9990x;
import p465u0.C9991y;
import p465u0.C9992z;
import p492v0.C10629d;
import p545x9.AbstractC11820na;
import p600z.AbstractC12936e0;
import p600z.C12928a0;
import p600z.C12947n;
import p600z.C12949p;
import p600z.C12954u;
import p600z.C12955v;
import p600z.C12957x;
import p600z.C12958y;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: t0.o */
/* JADX INFO: loaded from: classes.dex */
public final class C9663o {

    /* JADX INFO: renamed from: A */
    public int f39878A;

    /* JADX INFO: renamed from: B */
    public boolean f39879B;

    /* JADX INFO: renamed from: C */
    public final C3716v f39880C;

    /* JADX INFO: renamed from: D */
    public final C1308v0 f39881D;

    /* JADX INFO: renamed from: E */
    public boolean f39882E;

    /* JADX INFO: renamed from: F */
    public C9665o1 f39883F;

    /* JADX INFO: renamed from: G */
    public C9668p1 f39884G;

    /* JADX INFO: renamed from: H */
    public C9674r1 f39885H;

    /* JADX INFO: renamed from: I */
    public boolean f39886I;

    /* JADX INFO: renamed from: J */
    public InterfaceC9631d1 f39887J;

    /* JADX INFO: renamed from: K */
    public C9963a f39888K;

    /* JADX INFO: renamed from: L */
    public final C9965b f39889L;

    /* JADX INFO: renamed from: M */
    public C9625c f39890M;

    /* JADX INFO: renamed from: N */
    public C9967c f39891N;

    /* JADX INFO: renamed from: O */
    public boolean f39892O;

    /* JADX INFO: renamed from: P */
    public int f39893P;

    /* JADX INFO: renamed from: a */
    public final C0076d f39894a;

    /* JADX INFO: renamed from: b */
    public final AbstractC9669q f39895b;

    /* JADX INFO: renamed from: c */
    public final C9668p1 f39896c;

    /* JADX INFO: renamed from: d */
    public final C12928a0 f39897d;

    /* JADX INFO: renamed from: e */
    public final C9963a f39898e;

    /* JADX INFO: renamed from: f */
    public final C9963a f39899f;

    /* JADX INFO: renamed from: g */
    public final C9675s f39900g;

    /* JADX INFO: renamed from: i */
    public C9627c1 f39902i;

    /* JADX INFO: renamed from: j */
    public int f39903j;

    /* JADX INFO: renamed from: k */
    public int f39904k;

    /* JADX INFO: renamed from: l */
    public int f39905l;

    /* JADX INFO: renamed from: n */
    public int[] f39907n;

    /* JADX INFO: renamed from: o */
    public C12947n f39908o;

    /* JADX INFO: renamed from: p */
    public boolean f39909p;

    /* JADX INFO: renamed from: q */
    public boolean f39910q;

    /* JADX INFO: renamed from: u */
    public C7783n f39914u;

    /* JADX INFO: renamed from: v */
    public boolean f39915v;

    /* JADX INFO: renamed from: x */
    public boolean f39917x;

    /* JADX INFO: renamed from: z */
    public int f39919z;

    /* JADX INFO: renamed from: h */
    public final C1308v0 f39901h = new C1308v0(2);

    /* JADX INFO: renamed from: m */
    public final C1474v f39906m = new C1474v(1, false);

    /* JADX INFO: renamed from: r */
    public final ArrayList f39911r = new ArrayList();

    /* JADX INFO: renamed from: s */
    public final C1474v f39912s = new C1474v(1, false);

    /* JADX INFO: renamed from: t */
    public InterfaceC9631d1 f39913t = C0975e.f4108d;

    /* JADX INFO: renamed from: w */
    public final C1474v f39916w = new C1474v(1, false);

    /* JADX INFO: renamed from: y */
    public int f39918y = -1;

    public C9663o(C0076d c0076d, AbstractC9669q abstractC9669q, C9668p1 c9668p1, C12928a0 c12928a0, C9963a c9963a, C9963a c9963a2, C9675s c9675s) {
        this.f39894a = c0076d;
        this.f39895b = abstractC9669q;
        this.f39896c = c9668p1;
        this.f39897d = c12928a0;
        this.f39898e = c9963a;
        this.f39899f = c9963a2;
        this.f39900g = c9675s;
        this.f39879B = abstractC9669q.mo18807e() || abstractC9669q.mo18805c();
        this.f39880C = new C3716v(1, this);
        this.f39881D = new C1308v0(2);
        C9665o1 c9665o1M18900h = c9668p1.m18900h();
        c9665o1M18900h.m18886c();
        this.f39883F = c9665o1M18900h;
        C9668p1 c9668p2 = new C9668p1();
        if (abstractC9669q.mo18807e()) {
            c9668p2.m18899f();
        }
        if (abstractC9669q.mo18805c()) {
            c9668p2.f39942M = new C12949p();
        }
        this.f39884G = c9668p2;
        C9674r1 c9674r1M18901j = c9668p2.m18901j();
        c9674r1M18901j.m18919e(true);
        this.f39885H = c9674r1M18901j;
        this.f39889L = new C9965b(this, c9963a);
        C9665o1 c9665o1M18900h2 = this.f39884G.m18900h();
        try {
            C9625c c9625cM18884a = c9665o1M18900h2.m18884a(0);
            c9665o1M18900h2.m18886c();
            this.f39890M = c9625cM18884a;
            this.f39891N = new C9967c();
        } catch (Throwable th2) {
            c9665o1M18900h2.m18886c();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: I */
    public static final int m18827I(C9663o c9663o, int i11, boolean z9, int i12) {
        C9665o1 c9665o1 = c9663o.f39883F;
        C9965b c9965b = c9663o.f39889L;
        int[] iArr = c9665o1.f39927b;
        int i13 = i11 * 5;
        if ((iArr[i13 + 1] & 134217728) != 0) {
            int i14 = iArr[i13];
            Object objM18893j = c9665o1.m18893j(i11, iArr);
            if (i14 == 206 && AbstractC6405j.m14274b(objM18893j, C9629d.f39768e)) {
                Object objM18890g = c9665o1.m18890g(i11, 0);
                C9657m c9657m = objM18890g instanceof C9657m ? (C9657m) objM18890g : null;
                if (c9657m != null) {
                    for (C9663o c9663o2 : c9657m.f39863a.f39873e) {
                        C9965b c9965b2 = c9663o2.f39889L;
                        C9668p1 c9668p1 = c9663o2.f39896c;
                        if (c9668p1.f39944b > 0 && C9629d.m18765f(0, c9668p1.f39943a)) {
                            C9963a c9963a = new C9963a();
                            c9663o2.f39888K = c9963a;
                            C9665o1 c9665o1M18900h = c9668p1.m18900h();
                            try {
                                c9663o2.f39883F = c9665o1M18900h;
                                C9963a c9963a2 = c9965b2.f40821b;
                                try {
                                    c9965b2.f40821b = c9963a;
                                    c9663o2.m18835H(0);
                                    c9965b2.m19252b();
                                    if (c9965b2.f40822c) {
                                        c9965b2.f40821b.f40818a.m19263g(C9989w.f40868c);
                                        if (c9965b2.f40822c) {
                                            c9965b2.m19254d(false);
                                            c9965b2.m19254d(false);
                                            c9965b2.f40821b.f40818a.m19263g(C9975i.f40850c);
                                            c9965b2.f40822c = false;
                                        }
                                    }
                                    c9965b2.f40821b = c9963a2;
                                    c9665o1M18900h.m18886c();
                                } catch (Throwable th2) {
                                    c9965b2.f40821b = c9963a2;
                                    throw th2;
                                }
                            } catch (Throwable th3) {
                                c9665o1M18900h.m18886c();
                                throw th3;
                            }
                        }
                        c9663o.f39895b.mo18812l(c9663o2.f39900g);
                    }
                }
                return C9629d.m18772m(i11, iArr);
            }
            if (!C9629d.m18770k(i11, iArr)) {
                return C9629d.m18772m(i11, iArr);
            }
        } else if (C9629d.m18765f(i11, iArr)) {
            int i15 = iArr[i13 + 3] + i11;
            int iM18827I = 0;
            for (int i16 = i11 + 1; i16 < i15; i16 += iArr[(i16 * 5) + 3]) {
                boolean zM18770k = C9629d.m18770k(i16, iArr);
                if (zM18770k) {
                    c9965b.m19253c();
                    Object objM18892i = c9665o1.m18892i(i16);
                    c9965b.m19253c();
                    c9965b.f40827h.f5413b.add(objM18892i);
                }
                iM18827I += m18827I(c9663o, i16, zM18770k || z9, zM18770k ? 0 : i12 + iM18827I);
                if (zM18770k) {
                    c9965b.m19253c();
                    c9965b.m19251a();
                }
            }
            if (!C9629d.m18770k(i11, iArr)) {
                return iM18827I;
            }
        } else if (!C9629d.m18770k(i11, iArr)) {
            return C9629d.m18772m(i11, iArr);
        }
        return 1;
    }

    /* JADX INFO: renamed from: A */
    public final int m18828A(int i11) {
        int iM18773n = C9629d.m18773n(i11, this.f39883F.f39927b) + 1;
        int i12 = 0;
        while (iM18773n < i11) {
            if (!C9629d.m18769j(iM18773n, this.f39883F.f39927b)) {
                i12++;
            }
            iM18773n += C9629d.m18767h(iM18773n, this.f39883F.f39927b);
        }
        return i12;
    }

    /* JADX INFO: renamed from: B */
    public final boolean m18829B(C8114d c8114d) {
        C9970d0 c9970d0 = this.f39898e.f40818a;
        if (!c9970d0.m19260d()) {
            C9629d.m18778s("Expected applyChanges() to have been called");
            throw null;
        }
        if (((C12957x) c8114d.f34309b).f47925e <= 0 && this.f39911r.isEmpty()) {
            return false;
        }
        m18869n(c8114d, null);
        return c9970d0.m19261e();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003a  */
    /* JADX WARN: Code duplicated, block: B:136:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:53:0x010e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0122  */
    /* JADX WARN: Code duplicated, block: B:64:0x0159  */
    /* JADX WARN: Code duplicated, block: B:65:0x015b  */
    /* JADX WARN: Code duplicated, block: B:68:0x0160  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:69:0x016e
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /* JADX INFO: renamed from: C */
    public final void m18830C() {
        /*
            Method dump skipped, instruction units count: 761
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p450t0.C9663o.m18830C():void");
    }

    /* JADX INFO: renamed from: D */
    public final void m18831D() {
        m18835H(this.f39883F.f39932g);
        C9965b c9965b = this.f39889L;
        c9965b.m19254d(false);
        C1474v c1474v = c9965b.f40823d;
        C9663o c9663o = c9965b.f40820a;
        C9665o1 c9665o1 = c9663o.f39883F;
        if (c9665o1.f39928c > 0) {
            int i11 = c9665o1.f39934i;
            int i12 = c1474v.f5948b;
            if ((i12 > 0 ? c1474v.f5947a[i12 - 1] : -2) != i11) {
                if (!c9965b.f40822c && c9965b.f40824e) {
                    c9965b.m19254d(false);
                    c9965b.f40821b.f40818a.m19263g(C9978l.f40853c);
                    c9965b.f40822c = true;
                }
                if (i11 > 0) {
                    C9625c c9625cM18884a = c9665o1.m18884a(i11);
                    c1474v.m3307c(i11);
                    c9965b.m19254d(false);
                    C9970d0 c9970d0 = c9965b.f40821b.f40818a;
                    C9977k c9977k = C9977k.f40852c;
                    int i13 = c9977k.f40836b;
                    c9970d0.m19264h(c9977k);
                    AbstractC11820na.m21126b(c9970d0, 0, c9625cM18884a);
                    int i14 = c9970d0.f40844g;
                    int i15 = c9977k.f40835a;
                    if (i14 != C9970d0.m19257a(c9970d0, i15) || c9970d0.f40845h != C9970d0.m19257a(c9970d0, i13)) {
                        StringBuilder sb2 = new StringBuilder();
                        int i16 = 0;
                        for (int i17 = 0; i17 < i15; i17++) {
                            if (((1 << i17) & c9970d0.f40844g) != 0) {
                                if (i16 > 0) {
                                    sb2.append(ArcCommonLog.TAG_COMMA);
                                }
                                sb2.append(c9977k.mo19250b(i17));
                                i16++;
                            }
                        }
                        String string = sb2.toString();
                        StringBuilder sbM17553n = AbstractC8471a.m17553n(string, "StringBuilder().apply(builderAction).toString()");
                        int i18 = 0;
                        for (int i19 = 0; i19 < i13; i19++) {
                            if (((1 << i19) & c9970d0.f40845h) != 0) {
                                if (i16 > 0) {
                                    sbM17553n.append(ArcCommonLog.TAG_COMMA);
                                }
                                sbM17553n.append(c9977k.mo19256c(i19));
                                i18++;
                            }
                        }
                        String string2 = sbM17553n.toString();
                        AbstractC6405j.m14277e(string2, "StringBuilder().apply(builderAction).toString()");
                        StringBuilder sb3 = new StringBuilder("Error while pushing ");
                        sb3.append(c9977k);
                        sb3.append(". Not all arguments were provided. Missing ");
                        AbstractC8471a.m17561v(sb3, i16, " int arguments (", string, ") and ");
                        AbstractC8471a.m17536A(sb3, i18, " object arguments (", string2, ").");
                        throw null;
                    }
                    c9965b.f40822c = true;
                }
            }
        }
        c9965b.f40821b.f40818a.m19263g(C9985s.f40864c);
        int i21 = c9965b.f40825f;
        C9665o1 c9665o2 = c9663o.f39883F;
        c9965b.f40825f = c9665o2.f39927b[(c9665o2.f39932g * 5) + 3] + i21;
    }

    /* JADX INFO: renamed from: E */
    public final void m18832E(InterfaceC9631d1 interfaceC9631d1) {
        C7783n c7783n = this.f39914u;
        if (c7783n == null) {
            c7783n = new C7783n(18);
            this.f39914u = c7783n;
        }
        ((SparseArray) c7783n.f32546a).put(this.f39883F.f39932g, interfaceC9631d1);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0022  */
    /* JADX INFO: renamed from: F */
    public final void m18833F(int i11, int i12, int i13) {
        C9665o1 c9665o1 = this.f39883F;
        if (i11 == i12) {
            i13 = i11;
        } else if (i11 != i13 && i12 != i13) {
            int[] iArr = c9665o1.f39927b;
            int[] iArr2 = c9665o1.f39927b;
            int i14 = iArr[(i11 * 5) + 2];
            if (i14 == i12) {
                i13 = i12;
            } else {
                int i15 = iArr[(i12 * 5) + 2];
                if (i15 == i11) {
                    i13 = i11;
                } else if (i14 == i15) {
                    i13 = i14;
                } else {
                    int iM18773n = i11;
                    int i16 = 0;
                    while (iM18773n > 0 && iM18773n != i13) {
                        iM18773n = C9629d.m18773n(iM18773n, iArr2);
                        i16++;
                    }
                    int iM18773n2 = i12;
                    int i17 = 0;
                    while (iM18773n2 > 0 && iM18773n2 != i13) {
                        iM18773n2 = C9629d.m18773n(iM18773n2, iArr2);
                        i17++;
                    }
                    int i18 = i16 - i17;
                    int i19 = i11;
                    for (int i21 = 0; i21 < i18; i21++) {
                        i19 = iArr[(i19 * 5) + 2];
                    }
                    int i22 = i17 - i16;
                    int i23 = i12;
                    for (int i24 = 0; i24 < i22; i24++) {
                        i23 = iArr[(i23 * 5) + 2];
                    }
                    i13 = i19;
                    for (int i25 = i23; i13 != i25; i25 = iArr[(i25 * 5) + 2]) {
                        i13 = iArr[(i13 * 5) + 2];
                    }
                }
            }
        }
        while (i11 > 0 && i11 != i13) {
            if (C9629d.m18770k(i11, c9665o1.f39927b)) {
                this.f39889L.m19251a();
            }
            i11 = c9665o1.f39927b[(i11 * 5) + 2];
        }
        m18870o(i12, i13);
    }

    /* JADX INFO: renamed from: G */
    public final Object m18834G() {
        if (!this.f39892O) {
            Object objM18891h = this.f39883F.m18891h();
            if (!this.f39917x || (objM18891h instanceof C9657m)) {
                return objM18891h instanceof C9659m1 ? ((C9659m1) objM18891h).f39867a : objM18891h;
            }
        } else if (this.f39910q) {
            C9629d.m18778s("A call to createNode(), emitNode() or useNode() expected");
            throw null;
        }
        return C9654l.f39858a;
    }

    /* JADX INFO: renamed from: H */
    public final void m18835H(int i11) {
        m18827I(this, i11, false, 0);
        this.f39889L.m19253c();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x008f  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:38:0x00df  */
    /* JADX INFO: renamed from: J */
    public final void m18836J() {
        int iRotateLeft;
        if (this.f39911r.isEmpty()) {
            this.f39904k = this.f39883F.m18895l() + this.f39904k;
            return;
        }
        C9665o1 c9665o1 = this.f39883F;
        int iM18889f = c9665o1.m18889f();
        int[] iArr = c9665o1.f39927b;
        int i11 = c9665o1.f39932g;
        Object objM18893j = i11 < c9665o1.f39933h ? c9665o1.m18893j(i11, iArr) : null;
        Object objM18888e = c9665o1.m18888e();
        int i12 = this.f39905l;
        C9664o0 c9664o0 = C9654l.f39858a;
        if (objM18893j == null) {
            if (objM18888e == null || iM18889f != 207 || objM18888e.equals(c9664o0)) {
                iRotateLeft = Integer.rotateLeft(Integer.rotateLeft(this.f39893P, 3) ^ iM18889f, 3) ^ i12;
            } else {
                this.f39893P = Integer.rotateLeft(objM18888e.hashCode() ^ Integer.rotateLeft(this.f39893P, 3), 3) ^ i12;
            }
            m18842P(null, C9629d.m18770k(c9665o1.f39932g, iArr));
            m18830C();
            c9665o1.m18887d();
            if (objM18893j != null) {
                if (objM18893j instanceof Enum) {
                    this.f39893P = Integer.rotateRight(Integer.hashCode(((Enum) objM18893j).ordinal()) ^ Integer.rotateRight(this.f39893P, 3), 3);
                } else {
                    this.f39893P = Integer.rotateRight(Integer.hashCode(objM18893j.hashCode()) ^ Integer.rotateRight(this.f39893P, 3), 3);
                }
            }
            if (objM18888e != null || iM18889f != 207 || objM18888e.equals(c9664o0)) {
                this.f39893P = Integer.rotateRight(Integer.rotateRight(this.f39893P ^ i12, 3) ^ Integer.hashCode(iM18889f), 3);
            } else {
                this.f39893P = Integer.rotateRight(Integer.hashCode(objM18888e.hashCode()) ^ Integer.rotateRight(this.f39893P ^ i12, 3), 3);
                return;
            }
        }
        iRotateLeft = Integer.rotateLeft((objM18893j instanceof Enum ? ((Enum) objM18893j).ordinal() : objM18893j.hashCode()) ^ Integer.rotateLeft(this.f39893P, 3), 3);
        this.f39893P = iRotateLeft;
        m18842P(null, C9629d.m18770k(c9665o1.f39932g, iArr));
        m18830C();
        c9665o1.m18887d();
        if (objM18893j != null) {
            if (objM18888e != null) {
            }
            this.f39893P = Integer.rotateRight(Integer.rotateRight(this.f39893P ^ i12, 3) ^ Integer.hashCode(iM18889f), 3);
        } else if (objM18893j instanceof Enum) {
            this.f39893P = Integer.rotateRight(Integer.hashCode(((Enum) objM18893j).ordinal()) ^ Integer.rotateRight(this.f39893P, 3), 3);
        } else {
            this.f39893P = Integer.rotateRight(Integer.hashCode(objM18893j.hashCode()) ^ Integer.rotateRight(this.f39893P, 3), 3);
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m18837K() {
        C9665o1 c9665o1 = this.f39883F;
        int i11 = c9665o1.f39934i;
        this.f39904k = i11 >= 0 ? C9629d.m18772m(i11, c9665o1.f39927b) : 0;
        this.f39883F.m18896m();
    }

    /* JADX INFO: renamed from: L */
    public final void m18838L() {
        if (this.f39904k != 0) {
            C9629d.m18778s("No nodes can be emitted before calling skipAndEndGroup");
            throw null;
        }
        C9641g1 c9641g1M18877v = m18877v();
        if (c9641g1M18877v != null) {
            c9641g1M18877v.f39796a |= 16;
        }
        if (this.f39911r.isEmpty()) {
            m18837K();
        } else {
            m18830C();
        }
    }

    /* JADX WARN: Code duplicated, block: B:193:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:21:0x0068  */
    /* JADX WARN: Code duplicated, block: B:222:0x045b  */
    /* JADX WARN: Code duplicated, block: B:225:0x0476  */
    /* JADX WARN: Code duplicated, block: B:226:0x047c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:227:0x047e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:228:0x0480  */
    /* JADX WARN: Code duplicated, block: B:230:0x0486  */
    /* JADX WARN: Code duplicated, block: B:232:0x0489  */
    /* JADX WARN: Code duplicated, block: B:237:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:239:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:24:0x0070  */
    /* JADX WARN: Code duplicated, block: B:25:0x0072  */
    /* JADX WARN: Code duplicated, block: B:28:0x0078  */
    /* JADX WARN: Code duplicated, block: B:30:0x0085  */
    /* JADX WARN: Code duplicated, block: B:31:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x008d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0094  */
    /* JADX WARN: Code duplicated, block: B:40:0x009c  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00da  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:64:0x0105  */
    /* JADX WARN: Code duplicated, block: B:66:0x010c  */
    /* JADX WARN: Code duplicated, block: B:69:0x0114  */
    /* JADX WARN: Code duplicated, block: B:71:0x0126  */
    /* JADX WARN: Code duplicated, block: B:72:0x012b  */
    /* JADX WARN: Code duplicated, block: B:77:0x014f  */
    /* JADX WARN: Code duplicated, block: B:79:0x0157  */
    /* JADX WARN: Code duplicated, block: B:80:0x0161  */
    /* JADX WARN: Code duplicated, block: B:83:0x0175  */
    /* JADX WARN: Code duplicated, block: B:85:0x017b  */
    /* JADX WARN: Code duplicated, block: B:87:0x018a  */
    /* JADX WARN: Code duplicated, block: B:89:0x018f  */
    /* JADX WARN: Code duplicated, block: B:91:0x0198  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26, types: [int] */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v5, types: [t0.d1] */
    /* JADX INFO: renamed from: M */
    public final void m18839M(Object obj, int i11, Object obj2, int i12) {
        int iRotateLeft;
        boolean z9;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        C9627c1 c9627c1;
        C9627c1 c9627c2;
        ArrayList arrayList;
        C12949p c12949p;
        int i13;
        Object objValueOf;
        C12957x c12957x;
        Object objM22490e;
        ?? r5;
        C9674r1 c9674r1;
        int i14;
        int i15;
        Object[] objArr;
        int i16;
        Object[] objArr2;
        Object[] objArr3;
        Object[] objArr4;
        int i17;
        List listM14297b;
        C9665o1 c9665o1;
        int[] iArr;
        ArrayList arrayList2;
        int i18;
        boolean z15;
        ?? M18772m;
        C9665o1 c9665o2;
        int i19;
        Object objM18893j;
        C9674r1 c9674r2;
        int i21;
        C9627c1 c9627c3;
        C9663o c9663o = this;
        Object obj3 = obj;
        Throwable th2 = null;
        if (c9663o.f39910q) {
            C9629d.m18778s("A call to createNode(), emitNode() or useNode() expected");
            throw null;
        }
        int i22 = c9663o.f39905l;
        C9664o0 c9664o0 = C9654l.f39858a;
        if (obj3 == null) {
            if (obj2 == null || i11 != 207 || obj2.equals(c9664o0)) {
                iRotateLeft = i22 ^ Integer.rotateLeft(Integer.rotateLeft(c9663o.f39893P, 3) ^ i11, 3);
            } else {
                c9663o.f39893P = i22 ^ Integer.rotateLeft(obj2.hashCode() ^ Integer.rotateLeft(c9663o.f39893P, 3), 3);
            }
            z9 = true;
            if (obj3 == null) {
                c9663o.f39905l++;
            }
            if (i12 != 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (c9663o.f39892O) {
                c9663o.f39883F.f39936k++;
                c9674r2 = c9663o.f39885H;
                i21 = c9674r2.f39973t;
                if (z11) {
                    c9674r2.m18910H(i11, c9664o0, c9664o0, true);
                } else if (obj2 != null) {
                    if (obj3 == null) {
                        obj3 = c9664o0;
                    }
                    c9674r2.m18910H(i11, obj3, obj2, false);
                } else {
                    if (obj3 == null) {
                        obj3 = c9664o0;
                    }
                    c9674r2.m18910H(i11, obj3, c9664o0, false);
                }
                c9627c3 = c9663o.f39902i;
                if (c9627c3 != null) {
                    int i23 = (-2) - i21;
                    C9655l0 c9655l0 = new C9655l0(-1, i11, i23, -1);
                    c9627c3.f39762e.m22456g(i23, new C9637f0(-1, c9663o.f39903j - c9627c3.f39759b, 0));
                    c9627c3.f39761d.add(c9655l0);
                }
                c9663o.m18875t(z11, null);
                return;
            }
            if (i12 != 1 && c9663o.f39917x) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (c9663o.f39902i == null) {
                int iM18889f = c9663o.f39883F.m18889f();
                if (!z12 && iM18889f == i11) {
                    c9665o2 = c9663o.f39883F;
                    i19 = c9665o2.f39932g;
                    if (i19 < c9665o2.f39933h) {
                        objM18893j = c9665o2.m18893j(i19, c9665o2.f39927b);
                    } else {
                        objM18893j = null;
                    }
                    if (AbstractC6405j.m14274b(obj3, objM18893j)) {
                        c9663o.m18842P(obj2, z11);
                        z13 = z12;
                        z14 = true;
                        th2 = null;
                    }
                }
                c9665o1 = c9663o.f39883F;
                iArr = c9665o1.f39927b;
                arrayList2 = new ArrayList();
                if (c9665o1.f39936k > 0) {
                    i18 = c9665o1.f39932g;
                    while (i18 < c9665o1.f39933h) {
                        int i24 = i18 * 5;
                        z15 = z9;
                        int i25 = iArr[i24];
                        Object objM18893j2 = c9665o1.m18893j(i18, iArr);
                        if (C9629d.m18770k(i18, iArr)) {
                            M18772m = z15;
                        } else {
                            M18772m = C9629d.m18772m(i18, iArr);
                        }
                        arrayList2.add(new C9655l0(objM18893j2, i25, i18, M18772m));
                        i18 += iArr[i24 + 3];
                        z12 = z12;
                        z9 = z15;
                    }
                }
                z13 = z12;
                z14 = z9;
                c9663o.f39902i = new C9627c1(c9663o.f39903j, arrayList2);
            } else {
                z13 = z12;
                z14 = true;
                th2 = null;
            }
            c9627c1 = c9663o.f39902i;
            if (c9627c1 != null) {
                arrayList = c9627c1.f39761d;
                c12949p = c9627c1.f39762e;
                i13 = c9627c1.f39759b;
                if (obj3 != null) {
                    objValueOf = new C9652k0(Integer.valueOf(i11), obj3);
                } else {
                    objValueOf = Integer.valueOf(i11);
                }
                c12957x = ((C9676s0) c9627c1.f39763f.getValue()).f39996a;
                objM22490e = c12957x.m22490e(objValueOf);
                if (objM22490e != null) {
                    if (AbstractC6419x.m14303h(objM22490e)) {
                        listM14297b = AbstractC6419x.m14297b(objM22490e);
                        Object objRemove = listM14297b.remove(0);
                        if (listM14297b.isEmpty()) {
                            c12957x.m22492g(objValueOf);
                        }
                        objM22490e = objRemove;
                    } else {
                        c12957x.m22492g(objValueOf);
                    }
                    AbstractC6405j.m14276d(objM22490e, "null cannot be cast to non-null type V of androidx.compose.runtime.MutableScatterMultiMap.pop_impl$lambda$1");
                } else {
                    objM22490e = th2;
                }
                C9655l0 c9655l1 = (C9655l0) objM22490e;
                if (!z13 || c9655l1 == null) {
                    z11 = z11;
                    c9663o.f39883F.f39936k++;
                    c9663o.f39892O = true;
                    r5 = th2;
                    c9663o.f39887J = r5;
                    if (c9663o.f39885H.f39976w) {
                        C9674r1 c9674r1M18901j = c9663o.f39884G.m18901j();
                        c9663o.f39885H = c9674r1M18901j;
                        c9674r1M18901j.m18906D();
                        c9663o.f39886I = false;
                        c9663o.f39887J = r5;
                    }
                    c9663o.f39885H.m18918d();
                    c9674r1 = c9663o.f39885H;
                    int i26 = c9674r1.f39973t;
                    if (z11) {
                        c9674r1.m18910H(i11, c9664o0, c9664o0, true);
                        i14 = 0;
                    } else if (obj2 != null) {
                        if (obj3 == null) {
                            obj3 = c9664o0;
                        }
                        i14 = 0;
                        c9674r1.m18910H(i11, obj3, obj2, false);
                    } else {
                        i14 = 0;
                        if (obj3 == null) {
                            obj3 = c9664o0;
                        }
                        c9674r1.m18910H(i11, obj3, c9664o0, false);
                    }
                    c9663o.f39890M = c9663o.f39885H.m18916b(i26);
                    int i27 = (-2) - i26;
                    C9655l0 c9655l2 = new C9655l0(-1, i11, i27, -1);
                    c12949p.m22456g(i27, new C9637f0(-1, c9663o.f39903j - i13, i14));
                    arrayList.add(c9655l2);
                    ArrayList arrayList3 = new ArrayList();
                    if (!z11) {
                        i14 = c9663o.f39903j;
                    }
                    c9627c2 = new C9627c1(i14, arrayList3);
                } else {
                    int i28 = c9655l1.f39861c;
                    arrayList.add(c9655l1);
                    C9637f0 c9637f0 = (C9637f0) c12949p.m22453d(i28);
                    c9663o.f39903j = (c9637f0 != null ? c9637f0.f39777b : -1) + i13;
                    C9637f0 c9637f1 = (C9637f0) c12949p.m22453d(i28);
                    int i29 = c9637f1 != null ? c9637f1.f39776a : -1;
                    int i31 = c9627c1.f39760c;
                    int i32 = i29 - i31;
                    int i33 = 8;
                    if (i29 <= i31) {
                        if (i31 > i29) {
                            Object[] objArr5 = c12949p.f47881c;
                            long[] jArr = c12949p.f47879a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i34 = 0;
                                while (true) {
                                    long j11 = jArr[i34];
                                    if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i35 = 8 - ((~(i34 - length)) >>> 31);
                                        int i36 = 0;
                                        while (i36 < i35) {
                                            if ((j11 & 255) < 128) {
                                                C9637f0 c9637f2 = (C9637f0) objArr5[(i34 << 3) + i36];
                                                objArr2 = objArr5;
                                                int i37 = c9637f2.f39776a;
                                                if (i37 == i29) {
                                                    c9637f2.f39776a = i31;
                                                    i16 = i29;
                                                } else {
                                                    i16 = i29;
                                                    if (i16 + 1 <= i37 && i37 < i31) {
                                                        c9637f2.f39776a = i37 - 1;
                                                    }
                                                }
                                            } else {
                                                i16 = i29;
                                                objArr2 = objArr5;
                                            }
                                            j11 >>= 8;
                                            i36++;
                                            i29 = i16;
                                            objArr5 = objArr2;
                                        }
                                        i15 = i29;
                                        objArr = objArr5;
                                        if (i35 != 8) {
                                            break;
                                        }
                                    } else {
                                        i15 = i29;
                                        objArr = objArr5;
                                    }
                                    if (i34 == length) {
                                        break;
                                    }
                                    i34++;
                                    i29 = i15;
                                    objArr5 = objArr;
                                }
                            }
                        }
                    } else {
                        Object[] objArr6 = c12949p.f47881c;
                        long[] jArr2 = c12949p.f47879a;
                        int length2 = jArr2.length - 2;
                        if (length2 >= 0) {
                            int i38 = 0;
                            while (true) {
                                long j12 = jArr2[i38];
                                if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i39 = 8 - ((~(i38 - length2)) >>> 31);
                                    int i41 = 0;
                                    while (i41 < i39) {
                                        if ((j12 & 255) < 128) {
                                            i17 = i33;
                                            C9637f0 c9637f3 = (C9637f0) objArr6[(i38 << 3) + i41];
                                            objArr4 = objArr6;
                                            int i42 = c9637f3.f39776a;
                                            if (i42 == i29) {
                                                c9637f3.f39776a = i31;
                                            } else if (i31 <= i42 && i42 < i29) {
                                                c9637f3.f39776a = i42 + 1;
                                            }
                                        } else {
                                            objArr4 = objArr6;
                                            i17 = i33;
                                        }
                                        j12 >>= i17;
                                        i41++;
                                        i33 = i17;
                                        objArr6 = objArr4;
                                    }
                                    objArr3 = objArr6;
                                    if (i39 != i33) {
                                        break;
                                    }
                                } else {
                                    objArr3 = objArr6;
                                }
                                if (i38 == length2) {
                                    break;
                                }
                                i38++;
                                objArr6 = objArr3;
                                i33 = 8;
                            }
                        }
                    }
                    C9965b c9965b = c9663o.f39889L;
                    int i43 = c9965b.f40825f;
                    C9663o c9663o2 = c9965b.f40820a;
                    c9965b.f40825f = (i28 - c9663o2.f39883F.f39932g) + i43;
                    c9663o.f39883F.m18894k(i28);
                    if (i32 > 0) {
                        c9965b.m19254d(false);
                        C1474v c1474v = c9965b.f40823d;
                        C9665o1 c9665o3 = c9663o2.f39883F;
                        if (c9665o3.f39928c > 0) {
                            int i44 = c9665o3.f39934i;
                            int i45 = c1474v.f5948b;
                            if ((i45 > 0 ? c1474v.f5947a[i45 - 1] : -2) != i44) {
                                if (!c9965b.f40822c && c9965b.f40824e) {
                                    c9965b.m19254d(false);
                                    c9965b.f40821b.f40818a.m19263g(C9978l.f40853c);
                                    c9965b.f40822c = z14;
                                }
                                if (i44 > 0) {
                                    C9625c c9625cM18884a = c9665o3.m18884a(i44);
                                    c1474v.m3307c(i44);
                                    c9965b.m19254d(false);
                                    C9970d0 c9970d0 = c9965b.f40821b.f40818a;
                                    C9977k c9977k = C9977k.f40852c;
                                    int i46 = c9977k.f40836b;
                                    c9970d0.m19264h(c9977k);
                                    AbstractC11820na.m21126b(c9970d0, 0, c9625cM18884a);
                                    int i47 = c9970d0.f40844g;
                                    int i48 = c9977k.f40835a;
                                    if (i47 != C9970d0.m19257a(c9970d0, i48) || c9970d0.f40845h != C9970d0.m19257a(c9970d0, i46)) {
                                        int i49 = 1;
                                        StringBuilder sb2 = new StringBuilder();
                                        int i51 = 0;
                                        int i52 = 0;
                                        while (i51 < i48) {
                                            if (((i49 << i51) & c9970d0.f40844g) != 0) {
                                                if (i52 > 0) {
                                                    sb2.append(ArcCommonLog.TAG_COMMA);
                                                }
                                                sb2.append(c9977k.mo19250b(i51));
                                                i52++;
                                            }
                                            i51++;
                                            i49 = 1;
                                        }
                                        String string = sb2.toString();
                                        StringBuilder sbM17553n = AbstractC8471a.m17553n(string, "StringBuilder().apply(builderAction).toString()");
                                        int i53 = 0;
                                        int i54 = 0;
                                        while (i53 < i46) {
                                            int i55 = i46;
                                            if (((1 << i53) & c9970d0.f40845h) != 0) {
                                                if (i52 > 0) {
                                                    sbM17553n.append(ArcCommonLog.TAG_COMMA);
                                                }
                                                sbM17553n.append(c9977k.mo19256c(i53));
                                                i54++;
                                            }
                                            i53++;
                                            i46 = i55;
                                        }
                                        String string2 = sbM17553n.toString();
                                        AbstractC6405j.m14277e(string2, "StringBuilder().apply(builderAction).toString()");
                                        StringBuilder sb3 = new StringBuilder("Error while pushing ");
                                        sb3.append(c9977k);
                                        sb3.append(". Not all arguments were provided. Missing ");
                                        AbstractC8471a.m17561v(sb3, i52, " int arguments (", string, ") and ");
                                        AbstractC8471a.m17536A(sb3, i54, " object arguments (", string2, ").");
                                        throw th2;
                                    }
                                    c9965b.f40822c = true;
                                }
                            }
                        }
                        C9970d0 c9970d1 = c9965b.f40821b.f40818a;
                        C9982p c9982p = C9982p.f40861c;
                        int i56 = c9982p.f40836b;
                        c9970d1.m19264h(c9982p);
                        AbstractC11820na.m21125a(c9970d1, 0, i32);
                        int i57 = c9970d1.f40844g;
                        int i58 = c9982p.f40835a;
                        if (i57 != C9970d0.m19257a(c9970d1, i58) || c9970d1.f40845h != C9970d0.m19257a(c9970d1, i56)) {
                            StringBuilder sb4 = new StringBuilder();
                            int i59 = 0;
                            int i60 = 0;
                            while (i59 < i58) {
                                int i61 = i58;
                                if ((c9970d1.f40844g & (1 << i59)) != 0) {
                                    if (i60 > 0) {
                                        sb4.append(ArcCommonLog.TAG_COMMA);
                                    }
                                    sb4.append(c9982p.mo19250b(i59));
                                    i60++;
                                }
                                i59++;
                                i58 = i61;
                            }
                            String string3 = sb4.toString();
                            StringBuilder sbM17553n2 = AbstractC8471a.m17553n(string3, "StringBuilder().apply(builderAction).toString()");
                            int i62 = 0;
                            int i63 = 0;
                            while (i62 < i56) {
                                int i64 = i56;
                                if (((1 << i62) & c9970d1.f40845h) != 0) {
                                    if (i60 > 0) {
                                        sbM17553n2.append(ArcCommonLog.TAG_COMMA);
                                    }
                                    sbM17553n2.append(c9982p.mo19256c(i62));
                                    i63++;
                                }
                                i62++;
                                i56 = i64;
                            }
                            String string4 = sbM17553n2.toString();
                            AbstractC6405j.m14277e(string4, "StringBuilder().apply(builderAction).toString()");
                            StringBuilder sb5 = new StringBuilder("Error while pushing ");
                            sb5.append(c9982p);
                            sb5.append(". Not all arguments were provided. Missing ");
                            AbstractC8471a.m17561v(sb5, i60, " int arguments (", string3, ") and ");
                            AbstractC8471a.m17536A(sb5, i63, " object arguments (", string4, ").");
                            throw th2;
                        }
                    }
                    c9663o = this;
                    c9663o.m18842P(obj2, z11);
                }
                c9663o.m18875t(z11, c9627c2);
            }
            z11 = z11;
            c9627c2 = null;
            c9663o.m18875t(z11, c9627c2);
        }
        iRotateLeft = Integer.rotateLeft((obj3 instanceof Enum ? ((Enum) obj3).ordinal() : obj3.hashCode()) ^ Integer.rotateLeft(c9663o.f39893P, 3), 3);
        c9663o.f39893P = iRotateLeft;
        z9 = true;
        if (obj3 == null) {
            c9663o.f39905l++;
        }
        if (i12 != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (c9663o.f39892O) {
            c9663o.f39883F.f39936k++;
            c9674r2 = c9663o.f39885H;
            i21 = c9674r2.f39973t;
            if (z11) {
                c9674r2.m18910H(i11, c9664o0, c9664o0, true);
            } else if (obj2 != null) {
                if (obj3 == null) {
                    obj3 = c9664o0;
                }
                c9674r2.m18910H(i11, obj3, obj2, false);
            } else {
                if (obj3 == null) {
                    obj3 = c9664o0;
                }
                c9674r2.m18910H(i11, obj3, c9664o0, false);
            }
            c9627c3 = c9663o.f39902i;
            if (c9627c3 != null) {
                int i210 = (-2) - i21;
                C9655l0 c9655l3 = new C9655l0(-1, i11, i210, -1);
                c9627c3.f39762e.m22456g(i210, new C9637f0(-1, c9663o.f39903j - c9627c3.f39759b, 0));
                c9627c3.f39761d.add(c9655l3);
            }
            c9663o.m18875t(z11, null);
            return;
        }
        if (i12 != 1) {
            z12 = false;
        } else {
            z12 = true;
        }
        if (c9663o.f39902i == null) {
            int iM18889f2 = c9663o.f39883F.m18889f();
            if (!z12) {
                c9665o2 = c9663o.f39883F;
                i19 = c9665o2.f39932g;
                if (i19 < c9665o2.f39933h) {
                    objM18893j = c9665o2.m18893j(i19, c9665o2.f39927b);
                } else {
                    objM18893j = null;
                }
                if (AbstractC6405j.m14274b(obj3, objM18893j)) {
                    c9663o.m18842P(obj2, z11);
                    z13 = z12;
                    z14 = true;
                    th2 = null;
                }
            }
            c9665o1 = c9663o.f39883F;
            iArr = c9665o1.f39927b;
            arrayList2 = new ArrayList();
            if (c9665o1.f39936k > 0) {
                i18 = c9665o1.f39932g;
                while (i18 < c9665o1.f39933h) {
                    int i211 = i18 * 5;
                    z15 = z9;
                    int i212 = iArr[i211];
                    Object objM18893j3 = c9665o1.m18893j(i18, iArr);
                    if (C9629d.m18770k(i18, iArr)) {
                        M18772m = z15;
                    } else {
                        M18772m = C9629d.m18772m(i18, iArr);
                    }
                    arrayList2.add(new C9655l0(objM18893j3, i212, i18, M18772m));
                    i18 += iArr[i211 + 3];
                    z12 = z12;
                    z9 = z15;
                }
            }
            z13 = z12;
            z14 = z9;
            c9663o.f39902i = new C9627c1(c9663o.f39903j, arrayList2);
        } else {
            z13 = z12;
            z14 = true;
            th2 = null;
        }
        c9627c1 = c9663o.f39902i;
        if (c9627c1 != null) {
            arrayList = c9627c1.f39761d;
            c12949p = c9627c1.f39762e;
            i13 = c9627c1.f39759b;
            if (obj3 != null) {
                objValueOf = new C9652k0(Integer.valueOf(i11), obj3);
            } else {
                objValueOf = Integer.valueOf(i11);
            }
            c12957x = ((C9676s0) c9627c1.f39763f.getValue()).f39996a;
            objM22490e = c12957x.m22490e(objValueOf);
            if (objM22490e != null) {
                if (AbstractC6419x.m14303h(objM22490e)) {
                    listM14297b = AbstractC6419x.m14297b(objM22490e);
                    Object objRemove2 = listM14297b.remove(0);
                    if (listM14297b.isEmpty()) {
                        c12957x.m22492g(objValueOf);
                    }
                    objM22490e = objRemove2;
                } else {
                    c12957x.m22492g(objValueOf);
                }
                AbstractC6405j.m14276d(objM22490e, "null cannot be cast to non-null type V of androidx.compose.runtime.MutableScatterMultiMap.pop_impl$lambda$1");
            } else {
                objM22490e = th2;
            }
            C9655l0 c9655l4 = (C9655l0) objM22490e;
            if (z13) {
            }
            z11 = z11;
            c9663o.f39883F.f39936k++;
            c9663o.f39892O = true;
            r5 = th2;
            c9663o.f39887J = r5;
            if (c9663o.f39885H.f39976w) {
                C9674r1 c9674r1M18901j2 = c9663o.f39884G.m18901j();
                c9663o.f39885H = c9674r1M18901j2;
                c9674r1M18901j2.m18906D();
                c9663o.f39886I = false;
                c9663o.f39887J = r5;
            }
            c9663o.f39885H.m18918d();
            c9674r1 = c9663o.f39885H;
            int i213 = c9674r1.f39973t;
            if (z11) {
                c9674r1.m18910H(i11, c9664o0, c9664o0, true);
                i14 = 0;
            } else if (obj2 != null) {
                if (obj3 == null) {
                    obj3 = c9664o0;
                }
                i14 = 0;
                c9674r1.m18910H(i11, obj3, obj2, false);
            } else {
                i14 = 0;
                if (obj3 == null) {
                    obj3 = c9664o0;
                }
                c9674r1.m18910H(i11, obj3, c9664o0, false);
            }
            c9663o.f39890M = c9663o.f39885H.m18916b(i213);
            int i214 = (-2) - i213;
            C9655l0 c9655l5 = new C9655l0(-1, i11, i214, -1);
            c12949p.m22456g(i214, new C9637f0(-1, c9663o.f39903j - i13, i14));
            arrayList.add(c9655l5);
            ArrayList arrayList4 = new ArrayList();
            if (!z11) {
                i14 = c9663o.f39903j;
            }
            c9627c2 = new C9627c1(i14, arrayList4);
            c9663o.m18875t(z11, c9627c2);
        }
        z11 = z11;
        c9627c2 = null;
        c9663o.m18875t(z11, c9627c2);
    }

    /* JADX INFO: renamed from: N */
    public final void m18840N() {
        m18839M(null, -127, null, 0);
    }

    /* JADX INFO: renamed from: O */
    public final void m18841O(int i11, C9682u0 c9682u0) {
        m18839M(c9682u0, i11, null, 0);
    }

    /* JADX INFO: renamed from: P */
    public final void m18842P(Object obj, boolean z9) {
        if (z9) {
            C9665o1 c9665o1 = this.f39883F;
            if (c9665o1.f39936k <= 0) {
                if (C9629d.m18770k(c9665o1.f39932g, c9665o1.f39927b)) {
                    c9665o1.m18897n();
                    return;
                } else {
                    C9629d.m18756N("Expected a node group");
                    throw null;
                }
            }
            return;
        }
        if (obj != null && this.f39883F.m18888e() != obj) {
            C9965b c9965b = this.f39889L;
            c9965b.getClass();
            c9965b.m19254d(false);
            C9970d0 c9970d0 = c9965b.f40821b.f40818a;
            C9991y c9991y = C9991y.f40870c;
            int i11 = c9991y.f40836b;
            c9970d0.m19264h(c9991y);
            AbstractC11820na.m21126b(c9970d0, 0, obj);
            int i12 = c9970d0.f40844g;
            int i13 = c9991y.f40835a;
            if (i12 != C9970d0.m19257a(c9970d0, i13) || c9970d0.f40845h != C9970d0.m19257a(c9970d0, i11)) {
                StringBuilder sb2 = new StringBuilder();
                int i14 = 0;
                for (int i15 = 0; i15 < i13; i15++) {
                    if (((1 << i15) & c9970d0.f40844g) != 0) {
                        if (i14 > 0) {
                            sb2.append(ArcCommonLog.TAG_COMMA);
                        }
                        sb2.append(c9991y.mo19250b(i15));
                        i14++;
                    }
                }
                String string = sb2.toString();
                StringBuilder sbM17553n = AbstractC8471a.m17553n(string, "StringBuilder().apply(builderAction).toString()");
                int i16 = 0;
                for (int i17 = 0; i17 < i11; i17++) {
                    if (((1 << i17) & c9970d0.f40845h) != 0) {
                        if (i14 > 0) {
                            sbM17553n.append(ArcCommonLog.TAG_COMMA);
                        }
                        sbM17553n.append(c9991y.mo19256c(i17));
                        i16++;
                    }
                }
                String string2 = sbM17553n.toString();
                AbstractC6405j.m14277e(string2, "StringBuilder().apply(builderAction).toString()");
                StringBuilder sb3 = new StringBuilder("Error while pushing ");
                sb3.append(c9991y);
                sb3.append(". Not all arguments were provided. Missing ");
                AbstractC8471a.m17561v(sb3, i14, " int arguments (", string, ") and ");
                AbstractC8471a.m17536A(sb3, i16, " object arguments (", string2, ").");
                throw null;
            }
        }
        this.f39883F.m18897n();
    }

    /* JADX INFO: renamed from: Q */
    public final void m18843Q(int i11) {
        int i12;
        int i13;
        if (this.f39902i != null) {
            m18839M(null, i11, null, 0);
            return;
        }
        if (this.f39910q) {
            C9629d.m18778s("A call to createNode(), emitNode() or useNode() expected");
            throw null;
        }
        this.f39893P = this.f39905l ^ Integer.rotateLeft(Integer.rotateLeft(this.f39893P, 3) ^ i11, 3);
        this.f39905l++;
        C9665o1 c9665o1 = this.f39883F;
        boolean z9 = this.f39892O;
        C9664o0 c9664o0 = C9654l.f39858a;
        if (z9) {
            c9665o1.f39936k++;
            this.f39885H.m18910H(i11, c9664o0, c9664o0, false);
            m18875t(false, null);
            return;
        }
        if (c9665o1.m18889f() == i11 && ((i13 = c9665o1.f39932g) >= c9665o1.f39933h || !C9629d.m18769j(i13, c9665o1.f39927b))) {
            c9665o1.m18897n();
            m18875t(false, null);
            return;
        }
        if (c9665o1.f39936k <= 0 && (i12 = c9665o1.f39932g) != c9665o1.f39933h) {
            int i14 = this.f39903j;
            m18831D();
            this.f39889L.m19255e(i14, c9665o1.m18895l());
            C9629d.m18774o(i12, c9665o1.f39932g, this.f39911r);
        }
        c9665o1.f39936k++;
        this.f39892O = true;
        this.f39887J = null;
        if (this.f39885H.f39976w) {
            C9674r1 c9674r1M18901j = this.f39884G.m18901j();
            this.f39885H = c9674r1M18901j;
            c9674r1M18901j.m18906D();
            this.f39886I = false;
            this.f39887J = null;
        }
        C9674r1 c9674r1 = this.f39885H;
        c9674r1.m18918d();
        int i15 = c9674r1.f39973t;
        c9674r1.m18910H(i11, c9664o0, c9664o0, false);
        this.f39890M = c9674r1.m18916b(i15);
        m18875t(false, null);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0070  */
    /* JADX INFO: renamed from: R */
    public final C9663o m18844R(int i11) {
        C9641g1 c9641g1;
        m18843Q(i11);
        boolean z9 = this.f39892O;
        C1308v0 c1308v0 = this.f39881D;
        C9675s c9675s = this.f39900g;
        if (z9) {
            C9641g1 c9641g2 = new C9641g1(c9675s);
            c1308v0.f5413b.add(c9641g2);
            m18854a0(c9641g2);
            c9641g2.f39800e = this.f39878A;
            c9641g2.f39796a &= -17;
            return this;
        }
        int i12 = this.f39883F.f39934i;
        ArrayList arrayList = this.f39911r;
        int iM18785z = C9629d.m18785z(i12, arrayList);
        C9646i0 c9646i0 = iM18785z >= 0 ? (C9646i0) arrayList.remove(iM18785z) : null;
        Object objM18891h = this.f39883F.m18891h();
        if (AbstractC6405j.m14274b(objM18891h, C9654l.f39858a)) {
            c9641g1 = new C9641g1(c9675s);
            m18854a0(c9641g1);
        } else {
            AbstractC6405j.m14276d(objM18891h, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
            c9641g1 = (C9641g1) objM18891h;
        }
        if (c9646i0 == null) {
            int i13 = c9641g1.f39796a;
            boolean z11 = (i13 & 64) != 0;
            if (z11) {
                c9641g1.f39796a = i13 & (-65);
            }
            if (z11) {
                c9641g1.f39796a |= 8;
            } else {
                c9641g1.f39796a &= -9;
            }
        } else {
            c9641g1.f39796a |= 8;
        }
        c1308v0.f5413b.add(c9641g1);
        c9641g1.f39800e = this.f39878A;
        c9641g1.f39796a &= -17;
        return this;
    }

    /* JADX INFO: renamed from: S */
    public final void m18845S(Object obj) {
        if (!this.f39892O && this.f39883F.m18889f() == 207 && !AbstractC6405j.m14274b(this.f39883F.m18888e(), obj) && this.f39918y < 0) {
            this.f39918y = this.f39883F.f39932g;
            this.f39917x = true;
        }
        m18839M(null, 207, obj, 0);
    }

    /* JADX INFO: renamed from: T */
    public final void m18846T() {
        m18839M(null, 125, null, 2);
        this.f39910q = true;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: U */
    public final void m18847U() {
        this.f39905l = 0;
        C9668p1 c9668p1 = this.f39896c;
        this.f39883F = c9668p1.m18900h();
        m18839M(null, 100, null, 0);
        AbstractC9669q abstractC9669q = this.f39895b;
        abstractC9669q.mo18824m();
        this.f39913t = abstractC9669q.mo18822f();
        this.f39916w.m3307c(this.f39915v ? 1 : 0);
        this.f39915v = m18861f(this.f39913t);
        this.f39887J = null;
        if (!this.f39909p) {
            this.f39909p = abstractC9669q.mo18806d();
        }
        if (!this.f39879B) {
            this.f39879B = abstractC9669q.mo18807e();
        }
        Set set = (Set) C9629d.m18749G(this.f39913t, AbstractC4166b.f21256a);
        if (set != null) {
            set.add(c9668p1);
            abstractC9669q.mo18811j(set);
        }
        m18839M(null, abstractC9669q.mo18808g(), null, 0);
    }

    /* JADX INFO: renamed from: V */
    public final boolean m18848V(C9641g1 c9641g1, Object obj) {
        C9625c c9625c = c9641g1.f39798c;
        if (c9625c == null) {
            return false;
        }
        int iM18898e = this.f39883F.f39926a.m18898e(c9625c);
        if (!this.f39882E || iM18898e < this.f39883F.f39932g) {
            return false;
        }
        ArrayList arrayList = this.f39911r;
        int iM18785z = C9629d.m18785z(iM18898e, arrayList);
        if (iM18785z < 0) {
            int i11 = -(iM18785z + 1);
            if (!(obj instanceof C9618a0)) {
                obj = null;
            }
            arrayList.add(i11, new C9646i0(c9641g1, iM18898e, obj));
            return true;
        }
        C9646i0 c9646i0 = (C9646i0) arrayList.get(iM18785z);
        if (!(obj instanceof C9618a0)) {
            c9646i0.f39811c = null;
            return true;
        }
        Object obj2 = c9646i0.f39811c;
        if (obj2 == null) {
            c9646i0.f39811c = obj;
            return true;
        }
        if (obj2 instanceof C12958y) {
            ((C12958y) obj2).m22495a(obj);
            return true;
        }
        int i12 = AbstractC12936e0.f47852a;
        C12958y c12958y = new C12958y(2);
        c12958y.f47928b[c12958y.m22498d(obj2)] = obj2;
        c12958y.f47928b[c12958y.m22498d(obj)] = obj;
        c9646i0.f39811c = c12958y;
        return true;
    }

    /* JADX INFO: renamed from: W */
    public final void m18849W(int i11, int i12) {
        if (m18856b0(i11) != i12) {
            if (i11 < 0) {
                C12947n c12947n = this.f39908o;
                if (c12947n == null) {
                    c12947n = new C12947n();
                    this.f39908o = c12947n;
                }
                c12947n.m22446e(i11, i12);
                return;
            }
            int[] iArr = this.f39907n;
            if (iArr == null) {
                int i13 = this.f39883F.f39928c;
                int[] iArr2 = new int[i13];
                Arrays.fill(iArr2, 0, i13, -1);
                this.f39907n = iArr2;
                iArr = iArr2;
            }
            iArr[i11] = i12;
        }
    }

    /* JADX INFO: renamed from: X */
    public final void m18850X(int i11, int i12) {
        int iM18856b0 = m18856b0(i11);
        if (iM18856b0 != i12) {
            int i13 = i12 - iM18856b0;
            C1308v0 c1308v0 = this.f39901h;
            int size = c1308v0.f5413b.size() - 1;
            while (i11 != -1) {
                int iM18856b1 = m18856b0(i11) + i13;
                m18849W(i11, iM18856b1);
                for (int i14 = size; -1 < i14; i14--) {
                    C9627c1 c9627c1 = (C9627c1) c1308v0.f5413b.get(i14);
                    if (c9627c1 != null && c9627c1.m18742a(i11, iM18856b1)) {
                        size = i14 - 1;
                        break;
                    }
                }
                if (i11 < 0) {
                    i11 = this.f39883F.f39934i;
                } else if (C9629d.m18770k(i11, this.f39883F.f39927b)) {
                    return;
                } else {
                    i11 = C9629d.m18773n(i11, this.f39883F.f39927b);
                }
            }
        }
    }

    /* JADX INFO: renamed from: Y */
    public final C0975e m18851Y(InterfaceC9631d1 interfaceC9631d1, C0975e c0975e) {
        C0975e c0975e2 = (C0975e) interfaceC9631d1;
        c0975e2.getClass();
        C0974d c0974d = new C0974d(c0975e2);
        c0974d.putAll(c0975e);
        C0975e c0975eM2512a = c0974d.m2512a();
        m18841O(204, C9629d.f39767d);
        m18881z();
        m18854a0(c0975eM2512a);
        m18881z();
        m18854a0(c0975e);
        m18871p(false);
        return c0975eM2512a;
    }

    /* JADX INFO: renamed from: Z */
    public final void m18852Z(Object obj) {
        int i11;
        C9665o1 c9665o1;
        int i12;
        C9674r1 c9674r1;
        if (obj instanceof InterfaceC9656l1) {
            C9625c c9625cM18884a = null;
            if (this.f39892O) {
                C9970d0 c9970d0 = this.f39889L.f40821b.f40818a;
                C9984r c9984r = C9984r.f40863c;
                int i13 = c9984r.f40836b;
                c9970d0.m19264h(c9984r);
                AbstractC11820na.m21126b(c9970d0, 0, (InterfaceC9656l1) obj);
                int i14 = c9970d0.f40844g;
                int i15 = c9984r.f40835a;
                if (i14 != C9970d0.m19257a(c9970d0, i15) || c9970d0.f40845h != C9970d0.m19257a(c9970d0, i13)) {
                    StringBuilder sb2 = new StringBuilder();
                    int i16 = 0;
                    for (int i17 = 0; i17 < i15; i17++) {
                        if (((1 << i17) & c9970d0.f40844g) != 0) {
                            if (i16 > 0) {
                                sb2.append(ArcCommonLog.TAG_COMMA);
                            }
                            sb2.append(c9984r.mo19250b(i17));
                            i16++;
                        }
                    }
                    String string = sb2.toString();
                    StringBuilder sbM17553n = AbstractC8471a.m17553n(string, "StringBuilder().apply(builderAction).toString()");
                    int i18 = 0;
                    for (int i19 = 0; i19 < i13; i19++) {
                        if (((1 << i19) & c9970d0.f40845h) != 0) {
                            if (i16 > 0) {
                                sbM17553n.append(ArcCommonLog.TAG_COMMA);
                            }
                            sbM17553n.append(c9984r.mo19256c(i19));
                            i18++;
                        }
                    }
                    String string2 = sbM17553n.toString();
                    AbstractC6405j.m14277e(string2, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb3 = new StringBuilder("Error while pushing ");
                    sb3.append(c9984r);
                    sb3.append(". Not all arguments were provided. Missing ");
                    AbstractC8471a.m17561v(sb3, i16, " int arguments (", string, ") and ");
                    AbstractC8471a.m17536A(sb3, i18, " object arguments (", string2, ").");
                    throw null;
                }
            }
            this.f39897d.add(obj);
            InterfaceC9656l1 interfaceC9656l1 = (InterfaceC9656l1) obj;
            if (this.f39892O) {
                C9674r1 c9674r2 = this.f39885H;
                int i21 = c9674r2.f39973t;
                if (i21 > c9674r2.f39975v + 1) {
                    int i22 = i21 - 1;
                    int iM18937x = c9674r2.m18937x(i22, c9674r2.f39955b);
                    while (true) {
                        i12 = i22;
                        i22 = iM18937x;
                        c9674r1 = this.f39885H;
                        if (i22 == c9674r1.f39975v || i22 < 0) {
                            break;
                        } else {
                            iM18937x = c9674r1.m18937x(i22, c9674r1.f39955b);
                        }
                    }
                    c9625cM18884a = c9674r1.m18916b(i12);
                }
            } else {
                C9665o1 c9665o2 = this.f39883F;
                int i23 = c9665o2.f39932g;
                if (i23 > c9665o2.f39934i + 1) {
                    int i24 = i23 - 1;
                    int i25 = c9665o2.f39927b[(i24 * 5) + 2];
                    while (true) {
                        i11 = i24;
                        i24 = i25;
                        c9665o1 = this.f39883F;
                        if (i24 == c9665o1.f39934i || i24 < 0) {
                            break;
                        } else {
                            i25 = c9665o1.f39927b[(i24 * 5) + 2];
                        }
                    }
                    c9625cM18884a = c9665o1.m18884a(i11);
                }
            }
            C9659m1 c9659m1 = new C9659m1();
            c9659m1.f39867a = interfaceC9656l1;
            c9659m1.f39868b = c9625cM18884a;
            obj = c9659m1;
        }
        m18854a0(obj);
    }

    /* JADX INFO: renamed from: a */
    public final void m18853a() {
        m18864i();
        this.f39901h.f5413b.clear();
        this.f39906m.f5948b = 0;
        this.f39912s.f5948b = 0;
        this.f39916w.f5948b = 0;
        this.f39914u = null;
        C9967c c9967c = this.f39891N;
        c9967c.f40834b.m19258b();
        c9967c.f40833a.m19258b();
        this.f39893P = 0;
        this.f39919z = 0;
        this.f39910q = false;
        this.f39892O = false;
        this.f39917x = false;
        this.f39882E = false;
        this.f39918y = -1;
        C9665o1 c9665o1 = this.f39883F;
        if (!c9665o1.f39931f) {
            c9665o1.m18886c();
        }
        if (this.f39885H.f39976w) {
            return;
        }
        m18876u();
    }

    /* JADX INFO: renamed from: a0 */
    public final void m18854a0(Object obj) {
        int i11;
        int i12;
        if (this.f39892O) {
            C9674r1 c9674r1 = this.f39885H;
            if (c9674r1.f39967n <= 0 || c9674r1.f39962i == c9674r1.f39964k) {
                c9674r1.m18938y(obj);
                return;
            }
            C12949p c12949p = c9674r1.f39972s;
            if (c12949p == null) {
                c12949p = new C12949p();
            }
            c9674r1.f39972s = c12949p;
            int i13 = c9674r1.f39975v;
            Object objM22453d = c12949p.m22453d(i13);
            if (objM22453d == null) {
                objM22453d = new C12955v();
                c12949p.m22456g(i13, objM22453d);
            }
            ((C12955v) objM22453d).m22480a(obj);
            return;
        }
        C9665o1 c9665o1 = this.f39883F;
        boolean z9 = c9665o1.f39939n;
        C9965b c9965b = this.f39889L;
        int i14 = 0;
        if (!z9) {
            C9625c c9625cM18884a = c9665o1.m18884a(c9665o1.f39934i);
            C9970d0 c9970d0 = c9965b.f40821b.f40818a;
            C9971e c9971e = C9971e.f40846c;
            int i15 = c9971e.f40836b;
            c9970d0.m19264h(c9971e);
            AbstractC11820na.m21126b(c9970d0, 0, c9625cM18884a);
            AbstractC11820na.m21126b(c9970d0, 1, obj);
            int i16 = c9970d0.f40844g;
            int i17 = c9971e.f40835a;
            if (i16 == C9970d0.m19257a(c9970d0, i17) && c9970d0.f40845h == C9970d0.m19257a(c9970d0, i15)) {
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            int i18 = 0;
            for (int i19 = 0; i19 < i17; i19++) {
                if (((1 << i19) & c9970d0.f40844g) != 0) {
                    if (i18 > 0) {
                        sb2.append(ArcCommonLog.TAG_COMMA);
                    }
                    sb2.append(c9971e.mo19250b(i19));
                    i18++;
                }
            }
            String string = sb2.toString();
            StringBuilder sbM17553n = AbstractC8471a.m17553n(string, "StringBuilder().apply(builderAction).toString()");
            int i21 = 0;
            int i22 = 0;
            while (i22 < i15) {
                int i23 = i15;
                if (((1 << i22) & c9970d0.f40845h) != 0) {
                    if (i18 > 0) {
                        sbM17553n.append(ArcCommonLog.TAG_COMMA);
                    }
                    sbM17553n.append(c9971e.mo19256c(i22));
                    i21++;
                }
                i22++;
                i15 = i23;
            }
            String string2 = sbM17553n.toString();
            AbstractC6405j.m14277e(string2, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb3 = new StringBuilder("Error while pushing ");
            sb3.append(c9971e);
            sb3.append(". Not all arguments were provided. Missing ");
            AbstractC8471a.m17561v(sb3, i18, " int arguments (", string, ") and ");
            AbstractC8471a.m17536A(sb3, i21, " object arguments (", string2, ").");
            throw null;
        }
        int iM18775p = (c9665o1.f39937l - C9629d.m18775p(c9665o1.f39934i, c9665o1.f39927b)) - 1;
        if (c9965b.f40820a.f39883F.f39934i - c9965b.f40825f >= 0) {
            c9965b.m19254d(true);
            C9970d0 c9970d1 = c9965b.f40821b.f40818a;
            C9979m c9979m = C9979m.f40857g;
            c9970d1.m19264h(c9979m);
            AbstractC11820na.m21126b(c9970d1, 0, obj);
            AbstractC11820na.m21125a(c9970d1, 0, iM18775p);
            if (c9970d1.f40844g == C9970d0.m19257a(c9970d1, 1) && c9970d1.f40845h == C9970d0.m19257a(c9970d1, 1)) {
                return;
            }
            StringBuilder sb4 = new StringBuilder();
            if ((c9970d1.f40844g & 1) != 0) {
                sb4.append(c9979m.mo19250b(0));
                i11 = 1;
            } else {
                i11 = 0;
            }
            String string3 = sb4.toString();
            StringBuilder sbM17553n2 = AbstractC8471a.m17553n(string3, "StringBuilder().apply(builderAction).toString()");
            if ((c9970d1.f40845h & 1) != 0) {
                if (i11 > 0) {
                    sbM17553n2.append(ArcCommonLog.TAG_COMMA);
                }
                sbM17553n2.append(c9979m.mo19256c(0));
                i14 = 1;
            }
            String string4 = sbM17553n2.toString();
            AbstractC6405j.m14277e(string4, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb5 = new StringBuilder("Error while pushing ");
            sb5.append(c9979m);
            sb5.append(". Not all arguments were provided. Missing ");
            AbstractC8471a.m17561v(sb5, i11, " int arguments (", string3, ") and ");
            AbstractC8471a.m17536A(sb5, i14, " object arguments (", string4, ").");
            throw null;
        }
        C9665o1 c9665o2 = this.f39883F;
        C9625c c9625cM18884a2 = c9665o2.m18884a(c9665o2.f39934i);
        C9970d0 c9970d2 = c9965b.f40821b.f40818a;
        C9979m c9979m2 = C9979m.f40856f;
        c9970d2.m19264h(c9979m2);
        AbstractC11820na.m21126b(c9970d2, 0, obj);
        AbstractC11820na.m21126b(c9970d2, 1, c9625cM18884a2);
        AbstractC11820na.m21125a(c9970d2, 0, iM18775p);
        if (c9970d2.f40844g == C9970d0.m19257a(c9970d2, 1) && c9970d2.f40845h == C9970d0.m19257a(c9970d2, 2)) {
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        if ((c9970d2.f40844g & 1) != 0) {
            sb6.append(c9979m2.mo19250b(0));
            i12 = 1;
        } else {
            i12 = 0;
        }
        String string5 = sb6.toString();
        StringBuilder sbM17553n3 = AbstractC8471a.m17553n(string5, "StringBuilder().apply(builderAction).toString()");
        int i24 = 0;
        for (int i25 = 2; i14 < i25; i25 = 2) {
            if (((1 << i14) & c9970d2.f40845h) != 0) {
                if (i12 > 0) {
                    sbM17553n3.append(ArcCommonLog.TAG_COMMA);
                }
                sbM17553n3.append(c9979m2.mo19256c(i14));
                i24++;
            }
            i14++;
        }
        String string6 = sbM17553n3.toString();
        AbstractC6405j.m14277e(string6, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb7 = new StringBuilder("Error while pushing ");
        sb7.append(c9979m2);
        sb7.append(". Not all arguments were provided. Missing ");
        AbstractC8471a.m17561v(sb7, i12, " int arguments (", string5, ") and ");
        AbstractC8471a.m17536A(sb7, i24, " object arguments (", string6, ").");
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public final void m18855b(Object obj, Function2 function2) {
        if (this.f39892O) {
            C9970d0 c9970d0 = this.f39891N.f40833a;
            C9992z c9992z = C9992z.f40871c;
            int i11 = c9992z.f40836b;
            c9970d0.m19264h(c9992z);
            AbstractC11820na.m21126b(c9970d0, 0, obj);
            AbstractC6405j.m14276d(function2, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
            AbstractC6419x.m14300e(2, function2);
            AbstractC11820na.m21126b(c9970d0, 1, function2);
            int i12 = c9970d0.f40844g;
            int i13 = c9992z.f40835a;
            if (i12 == C9970d0.m19257a(c9970d0, i13) && c9970d0.f40845h == C9970d0.m19257a(c9970d0, i11)) {
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            int i14 = 0;
            for (int i15 = 0; i15 < i13; i15++) {
                if (((1 << i15) & c9970d0.f40844g) != 0) {
                    if (i14 > 0) {
                        sb2.append(ArcCommonLog.TAG_COMMA);
                    }
                    sb2.append(c9992z.mo19250b(i15));
                    i14++;
                }
            }
            String string = sb2.toString();
            StringBuilder sbM17553n = AbstractC8471a.m17553n(string, "StringBuilder().apply(builderAction).toString()");
            int i16 = 0;
            int i17 = 0;
            while (i17 < i11) {
                int i18 = i11;
                if (((1 << i17) & c9970d0.f40845h) != 0) {
                    if (i14 > 0) {
                        sbM17553n.append(ArcCommonLog.TAG_COMMA);
                    }
                    sbM17553n.append(c9992z.mo19256c(i17));
                    i16++;
                }
                i17++;
                i11 = i18;
            }
            String string2 = sbM17553n.toString();
            AbstractC6405j.m14277e(string2, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb3 = new StringBuilder("Error while pushing ");
            sb3.append(c9992z);
            sb3.append(". Not all arguments were provided. Missing ");
            AbstractC8471a.m17561v(sb3, i14, " int arguments (", string, ") and ");
            AbstractC8471a.m17536A(sb3, i16, " object arguments (", string2, ").");
            throw null;
        }
        C9965b c9965b = this.f39889L;
        c9965b.m19252b();
        C9970d0 c9970d1 = c9965b.f40821b.f40818a;
        C9992z c9992z2 = C9992z.f40871c;
        int i19 = c9992z2.f40836b;
        c9970d1.m19264h(c9992z2);
        AbstractC11820na.m21126b(c9970d1, 0, obj);
        AbstractC6405j.m14276d(function2, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
        AbstractC6419x.m14300e(2, function2);
        AbstractC11820na.m21126b(c9970d1, 1, function2);
        int i21 = c9970d1.f40844g;
        int i22 = c9992z2.f40835a;
        if (i21 == C9970d0.m19257a(c9970d1, i22) && c9970d1.f40845h == C9970d0.m19257a(c9970d1, i19)) {
            return;
        }
        StringBuilder sb4 = new StringBuilder();
        int i23 = 0;
        for (int i24 = 0; i24 < i22; i24++) {
            if (((1 << i24) & c9970d1.f40844g) != 0) {
                if (i23 > 0) {
                    sb4.append(ArcCommonLog.TAG_COMMA);
                }
                sb4.append(c9992z2.mo19250b(i24));
                i23++;
            }
        }
        String string3 = sb4.toString();
        StringBuilder sbM17553n2 = AbstractC8471a.m17553n(string3, "StringBuilder().apply(builderAction).toString()");
        int i25 = 0;
        int i26 = 0;
        while (i26 < i19) {
            int i27 = i19;
            if (((1 << i26) & c9970d1.f40845h) != 0) {
                if (i23 > 0) {
                    sbM17553n2.append(ArcCommonLog.TAG_COMMA);
                }
                sbM17553n2.append(c9992z2.mo19256c(i26));
                i25++;
            }
            i26++;
            i19 = i27;
        }
        String string4 = sbM17553n2.toString();
        AbstractC6405j.m14277e(string4, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb5 = new StringBuilder("Error while pushing ");
        sb5.append(c9992z2);
        sb5.append(". Not all arguments were provided. Missing ");
        AbstractC8471a.m17561v(sb5, i23, " int arguments (", string3, ") and ");
        AbstractC8471a.m17536A(sb5, i25, " object arguments (", string4, ").");
        throw null;
    }

    /* JADX INFO: renamed from: b0 */
    public final int m18856b0(int i11) {
        int i12;
        if (i11 >= 0) {
            int[] iArr = this.f39907n;
            return (iArr == null || (i12 = iArr[i11]) < 0) ? C9629d.m18772m(i11, this.f39883F.f39927b) : i12;
        }
        C12947n c12947n = this.f39908o;
        if (c12947n == null || c12947n.m22444c(i11) < 0) {
            return 0;
        }
        int iM22444c = c12947n.m22444c(i11);
        if (iM22444c >= 0) {
            return c12947n.f47873c[iM22444c];
        }
        String message = "Cannot find value for key " + i11;
        AbstractC6405j.m14278f(message, "message");
        throw new NoSuchElementException(message);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m18857c(float f11) {
        Object objM18881z = m18881z();
        if ((objM18881z instanceof Float) && f11 == ((Number) objM18881z).floatValue()) {
            return false;
        }
        m18854a0(Float.valueOf(f11));
        return true;
    }

    /* JADX INFO: renamed from: c0 */
    public final void m18858c0() {
        if (!this.f39910q) {
            C9629d.m18778s("A call to createNode(), emitNode() or useNode() expected was not expected");
            throw null;
        }
        this.f39910q = false;
        if (this.f39892O) {
            C9629d.m18778s("useNode() called while inserting");
            throw null;
        }
        C9665o1 c9665o1 = this.f39883F;
        Object objM18892i = c9665o1.m18892i(c9665o1.f39934i);
        C9965b c9965b = this.f39889L;
        c9965b.m19253c();
        c9965b.f40827h.f5413b.add(objM18892i);
        if (this.f39917x && (objM18892i instanceof InterfaceC9648j)) {
            c9965b.m19252b();
            c9965b.f40821b.f40818a.m19263g(C9966b0.f40832c);
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m18859d(int i11) {
        Object objM18881z = m18881z();
        if ((objM18881z instanceof Integer) && i11 == ((Number) objM18881z).intValue()) {
            return false;
        }
        m18854a0(Integer.valueOf(i11));
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m18860e(long j11) {
        Object objM18881z = m18881z();
        if ((objM18881z instanceof Long) && j11 == ((Number) objM18881z).longValue()) {
            return false;
        }
        m18854a0(Long.valueOf(j11));
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m18861f(Object obj) {
        if (AbstractC6405j.m14274b(m18881z(), obj)) {
            return false;
        }
        m18854a0(obj);
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m18862g(boolean z9) {
        Object objM18881z = m18881z();
        if ((objM18881z instanceof Boolean) && z9 == ((Boolean) objM18881z).booleanValue()) {
            return false;
        }
        m18854a0(Boolean.valueOf(z9));
        return true;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m18863h(Object obj) {
        if (m18881z() == obj) {
            return false;
        }
        m18854a0(obj);
        return true;
    }

    /* JADX INFO: renamed from: i */
    public final void m18864i() {
        this.f39902i = null;
        this.f39903j = 0;
        this.f39904k = 0;
        this.f39893P = 0;
        this.f39910q = false;
        C9965b c9965b = this.f39889L;
        c9965b.f40822c = false;
        c9965b.f40823d.f5948b = 0;
        c9965b.f40825f = 0;
        this.f39881D.f5413b.clear();
        this.f39907n = null;
        this.f39908o = null;
    }

    /* JADX INFO: renamed from: j */
    public final int m18865j(int i11, int i12, int i13, int i14) {
        int iHashCode;
        Object objM18885b;
        if (i11 == i13) {
            return i14;
        }
        C9665o1 c9665o1 = this.f39883F;
        int[] iArr = c9665o1.f39927b;
        if (C9629d.m18769j(i11, iArr)) {
            Object objM18893j = c9665o1.m18893j(i11, iArr);
            if (objM18893j != null) {
                iHashCode = objM18893j instanceof Enum ? ((Enum) objM18893j).ordinal() : objM18893j.hashCode();
            } else {
                iHashCode = 0;
            }
        } else {
            int i15 = c9665o1.f39927b[i11 * 5];
            iHashCode = (i15 != 207 || (objM18885b = c9665o1.m18885b(i11, iArr)) == null || objM18885b.equals(C9654l.f39858a)) ? i15 : objM18885b.hashCode();
        }
        if (iHashCode == 126665345) {
            return iHashCode;
        }
        int i16 = this.f39883F.f39927b[(i11 * 5) + 2];
        if (i16 != i13) {
            i14 = m18865j(i16, m18828A(i16), i13, i14);
        }
        if (C9629d.m18769j(i11, this.f39883F.f39927b)) {
            i12 = 0;
        }
        return Integer.rotateLeft(Integer.rotateLeft(i14, 3) ^ iHashCode, 3) ^ i12;
    }

    /* JADX INFO: renamed from: k */
    public final Object m18866k(AbstractC9635e1 abstractC9635e1) {
        return C9629d.m18749G(m18868m(), abstractC9635e1);
    }

    /* JADX INFO: renamed from: l */
    public final void m18867l(Function0 function0) {
        int i11;
        int i12;
        int i13;
        int i14;
        if (!this.f39910q) {
            C9629d.m18778s("A call to createNode(), emitNode() or useNode() expected was not expected");
            throw null;
        }
        this.f39910q = false;
        if (!this.f39892O) {
            C9629d.m18778s("createNode() can only be called when inserting");
            throw null;
        }
        C1474v c1474v = this.f39906m;
        int i15 = c1474v.f5947a[c1474v.f5948b - 1];
        C9674r1 c9674r1 = this.f39885H;
        C9625c c9625cM18916b = c9674r1.m18916b(c9674r1.f39975v);
        this.f39904k++;
        C9967c c9967c = this.f39891N;
        C9970d0 c9970d0 = c9967c.f40833a;
        C9979m c9979m = C9979m.f40854d;
        c9970d0.m19264h(c9979m);
        AbstractC11820na.m21126b(c9970d0, 0, function0);
        AbstractC11820na.m21125a(c9970d0, 0, i15);
        AbstractC11820na.m21126b(c9970d0, 1, c9625cM18916b);
        if (c9970d0.f40844g != C9970d0.m19257a(c9970d0, 1) || c9970d0.f40845h != C9970d0.m19257a(c9970d0, 2)) {
            StringBuilder sb2 = new StringBuilder();
            if ((1 & c9970d0.f40844g) != 0) {
                i11 = 0;
                sb2.append(c9979m.mo19250b(0));
                i12 = 1;
            } else {
                i11 = 0;
                i12 = 0;
            }
            String string = sb2.toString();
            StringBuilder sbM17553n = AbstractC8471a.m17553n(string, "StringBuilder().apply(builderAction).toString()");
            int i16 = i11;
            for (int i17 = 2; i11 < i17; i17 = 2) {
                if (((1 << i11) & c9970d0.f40845h) != 0) {
                    if (i12 > 0) {
                        sbM17553n.append(ArcCommonLog.TAG_COMMA);
                    }
                    sbM17553n.append(c9979m.mo19256c(i11));
                    i16++;
                }
                i11++;
            }
            String string2 = sbM17553n.toString();
            AbstractC6405j.m14277e(string2, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb3 = new StringBuilder("Error while pushing ");
            sb3.append(c9979m);
            sb3.append(". Not all arguments were provided. Missing ");
            AbstractC8471a.m17561v(sb3, i12, " int arguments (", string, ") and ");
            AbstractC8471a.m17536A(sb3, i16, " object arguments (", string2, ").");
            throw null;
        }
        C9970d0 c9970d1 = c9967c.f40834b;
        C9979m c9979m2 = C9979m.f40855e;
        c9970d1.m19264h(c9979m2);
        AbstractC11820na.m21125a(c9970d1, 0, i15);
        AbstractC11820na.m21126b(c9970d1, 0, c9625cM18916b);
        if (c9970d1.f40844g == C9970d0.m19257a(c9970d1, 1) && c9970d1.f40845h == C9970d0.m19257a(c9970d1, 1)) {
            return;
        }
        StringBuilder sb4 = new StringBuilder();
        if ((c9970d1.f40844g & 1) != 0) {
            sb4.append(c9979m2.mo19250b(0));
            i13 = 1;
        } else {
            i13 = 0;
        }
        String string3 = sb4.toString();
        StringBuilder sbM17553n2 = AbstractC8471a.m17553n(string3, "StringBuilder().apply(builderAction).toString()");
        if ((c9970d1.f40845h & 1) != 0) {
            if (i13 > 0) {
                sbM17553n2.append(ArcCommonLog.TAG_COMMA);
            }
            sbM17553n2.append(c9979m2.mo19256c(0));
            i14 = 1;
        } else {
            i14 = 0;
        }
        String string4 = sbM17553n2.toString();
        AbstractC6405j.m14277e(string4, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb5 = new StringBuilder("Error while pushing ");
        sb5.append(c9979m2);
        sb5.append(". Not all arguments were provided. Missing ");
        AbstractC8471a.m17561v(sb5, i13, " int arguments (", string3, ") and ");
        AbstractC8471a.m17536A(sb5, i14, " object arguments (", string4, ").");
        throw null;
    }

    /* JADX INFO: renamed from: m */
    public final InterfaceC9631d1 m18868m() {
        InterfaceC9631d1 interfaceC9631d1;
        Object obj;
        Object obj2;
        int i11;
        InterfaceC9631d1 interfaceC9631d2 = this.f39887J;
        if (interfaceC9631d2 != null) {
            return interfaceC9631d2;
        }
        int i12 = this.f39883F.f39934i;
        C9682u0 c9682u0 = C9629d.f39766c;
        if (this.f39892O && this.f39886I) {
            int iM18937x = this.f39885H.f39975v;
            while (iM18937x > 0) {
                C9674r1 c9674r1 = this.f39885H;
                if (c9674r1.f39955b[c9674r1.m18929p(iM18937x) * 5] == 202) {
                    C9674r1 c9674r2 = this.f39885H;
                    int iM18929p = c9674r2.m18929p(iM18937x);
                    int i13 = 0;
                    if (C9629d.m18769j(iM18929p, c9674r2.f39955b)) {
                        Object[] objArr = c9674r2.f39956c;
                        int[] iArr = c9674r2.f39955b;
                        int i14 = iM18929p * 5;
                        int i15 = iArr[i14 + 4];
                        switch (iArr[i14 + 1] >> 30) {
                            case 0:
                                i11 = 0;
                                break;
                            case 1:
                            case 2:
                            case 4:
                                i11 = 1;
                                break;
                            case 3:
                            case 5:
                            case 6:
                                i11 = 2;
                                break;
                            default:
                                i11 = 3;
                                break;
                        }
                        obj = objArr[i11 + i15];
                    } else {
                        obj = null;
                    }
                    if (AbstractC6405j.m14274b(obj, c9682u0)) {
                        C9674r1 c9674r3 = this.f39885H;
                        int iM18929p2 = c9674r3.m18929p(iM18937x);
                        if (C9629d.m18768i(iM18929p2, c9674r3.f39955b)) {
                            Object[] objArr2 = c9674r3.f39956c;
                            int[] iArr2 = c9674r3.f39955b;
                            int iM18920f = c9674r3.m18920f(iM18929p2, iArr2);
                            switch (iArr2[(iM18929p2 * 5) + 1] >> 29) {
                                case 0:
                                    break;
                                case 1:
                                case 2:
                                case 4:
                                    i13 = 1;
                                    break;
                                case 3:
                                case 5:
                                case 6:
                                    i13 = 2;
                                    break;
                                default:
                                    i13 = 3;
                                    break;
                            }
                            obj2 = objArr2[i13 + iM18920f];
                        } else {
                            obj2 = C9654l.f39858a;
                        }
                        AbstractC6405j.m14276d(obj2, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                        InterfaceC9631d1 interfaceC9631d3 = (InterfaceC9631d1) obj2;
                        this.f39887J = interfaceC9631d3;
                        return interfaceC9631d3;
                    }
                }
                C9674r1 c9674r4 = this.f39885H;
                iM18937x = c9674r4.m18937x(iM18937x, c9674r4.f39955b);
            }
        }
        if (this.f39883F.f39928c > 0) {
            while (i12 > 0) {
                C9665o1 c9665o1 = this.f39883F;
                int[] iArr3 = c9665o1.f39927b;
                int i16 = i12 * 5;
                if (iArr3[i16] == 202 && AbstractC6405j.m14274b(c9665o1.m18893j(i12, iArr3), c9682u0)) {
                    C7783n c7783n = this.f39914u;
                    if (c7783n == null || (interfaceC9631d1 = (InterfaceC9631d1) ((SparseArray) c7783n.f32546a).get(i12)) == null) {
                        C9665o1 c9665o2 = this.f39883F;
                        Object objM18885b = c9665o2.m18885b(i12, c9665o2.f39927b);
                        AbstractC6405j.m14276d(objM18885b, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                        interfaceC9631d1 = (InterfaceC9631d1) objM18885b;
                    }
                    this.f39887J = interfaceC9631d1;
                    return interfaceC9631d1;
                }
                i12 = this.f39883F.f39927b[i16 + 2];
            }
        }
        InterfaceC9631d1 interfaceC9631d4 = this.f39913t;
        this.f39887J = interfaceC9631d4;
        return interfaceC9631d4;
    }

    /* JADX INFO: renamed from: n */
    public final void m18869n(C8114d c8114d, C0972b c0972b) {
        long[] jArr;
        Object obj;
        int i11;
        C9682u0 c9682u0 = C9629d.f39764a;
        Object obj2 = null;
        if (this.f39882E) {
            C9629d.m18778s("Reentrant composition is not supported");
            throw null;
        }
        Trace.beginSection("Compose:recompose");
        try {
            this.f39878A = AbstractC3709o.m10970k().mo10943d();
            this.f39914u = null;
            C12957x c12957x = (C12957x) c8114d.f34309b;
            Object[] objArr = c12957x.f47922b;
            Object[] objArr2 = c12957x.f47923c;
            long[] jArr2 = c12957x.f47921a;
            int length = jArr2.length - 2;
            ArrayList arrayList = this.f39911r;
            if (length >= 0) {
                int i12 = 0;
                while (true) {
                    long j11 = jArr2[i12];
                    if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i13 = 8;
                        int i14 = 8 - ((~(i12 - length)) >>> 31);
                        obj = obj2;
                        int i15 = 0;
                        while (i15 < i14) {
                            if ((j11 & 255) < 128) {
                                int i16 = (i12 << 3) + i15;
                                Object obj3 = objArr[i16];
                                Object obj4 = objArr2[i16];
                                i11 = i13;
                                AbstractC6405j.m14276d(obj3, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
                                C9625c c9625c = ((C9641g1) obj3).f39798c;
                                if (c9625c != null) {
                                    int i17 = c9625c.f39757a;
                                    C9641g1 c9641g1 = (C9641g1) obj3;
                                    if (obj4 == C9664o0.f39923e) {
                                        obj4 = obj;
                                    }
                                    arrayList.add(new C9646i0(c9641g1, i17, obj4));
                                }
                            } else {
                                i11 = i13;
                            }
                            j11 >>= i11;
                            i15++;
                            i13 = i11;
                            jArr2 = jArr2;
                        }
                        jArr = jArr2;
                        if (i14 != i13) {
                            break;
                        }
                    } else {
                        jArr = jArr2;
                        obj = obj2;
                    }
                    if (i12 == length) {
                        break;
                    }
                    i12++;
                    obj2 = obj;
                    jArr2 = jArr;
                }
            }
            AbstractC7336s.m15787q(arrayList, C9629d.f39769f);
            this.f39903j = 0;
            this.f39882E = true;
            try {
                m18847U();
                Object objM18881z = m18881z();
                if (objM18881z != c0972b && c0972b != null) {
                    m18854a0(c0972b);
                }
                C3716v c3716v = this.f39880C;
                C10629d c10629dM18783x = C9629d.m18783x();
                try {
                    c10629dM18783x.m19930b(c3716v);
                    if (c0972b != null) {
                        m18841O(200, c9682u0);
                        C9629d.m18744B(this, c0972b);
                        m18871p(false);
                    } else if (!this.f39915v || objM18881z == null || objM18881z.equals(C9654l.f39858a)) {
                        m18836J();
                    } else {
                        m18841O(200, c9682u0);
                        AbstractC6419x.m14300e(2, objM18881z);
                        C9629d.m18744B(this, (Function2) objM18881z);
                        m18871p(false);
                    }
                    c10629dM18783x.m19942o(c10629dM18783x.f42457c - 1);
                    m18874s();
                    this.f39882E = false;
                    arrayList.clear();
                    C9629d.m18753K(this.f39885H.f39976w);
                    m18876u();
                    Trace.endSection();
                } catch (Throwable th2) {
                    c10629dM18783x.m19942o(c10629dM18783x.f42457c - 1);
                    throw th2;
                }
            } catch (Throwable th3) {
                this.f39882E = false;
                arrayList.clear();
                m18853a();
                C9629d.m18753K(this.f39885H.f39976w);
                m18876u();
                throw th3;
            }
        } catch (Throwable th4) {
            Trace.endSection();
            throw th4;
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m18870o(int i11, int i12) {
        if (i11 <= 0 || i11 == i12) {
            return;
        }
        m18870o(this.f39883F.f39927b[(i11 * 5) + 2], i12);
        if (C9629d.m18770k(i11, this.f39883F.f39927b)) {
            Object objM18892i = this.f39883F.m18892i(i11);
            C9965b c9965b = this.f39889L;
            c9965b.m19253c();
            c9965b.f40827h.f5413b.add(objM18892i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:168:0x03de  */
    /* JADX WARN: Code duplicated, block: B:247:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:249:0x05f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:250:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:255:0x0618  */
    /* JADX WARN: Code duplicated, block: B:257:0x0624 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:258:0x0626  */
    /* JADX WARN: Code duplicated, block: B:301:0x073a  */
    /* JADX WARN: Code duplicated, block: B:375:0x08f1  */
    /* JADX WARN: Code duplicated, block: B:453:0x0607 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:456:0x0632 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: p */
    public final void m18871p(boolean z9) {
        int iHashCode;
        C1474v c1474v;
        int i11;
        int i12;
        Throwable th2;
        C9663o c9663o;
        int i13;
        int i14;
        C9663o c9663o2;
        C9970d0 c9970d0;
        C9980n c9980n;
        int i15;
        int i16;
        int i17;
        StringBuilder sb2;
        int i18;
        int i19;
        StringBuilder sbM17553n;
        int i21;
        int i22;
        int i23;
        C1474v c1474v2;
        int i24;
        C9627c1 c9627c1;
        HashSet hashSet;
        int i25;
        int i26;
        int i27;
        ArrayList arrayList;
        int i28;
        int i29;
        int i31;
        Object[] objArr;
        int i32;
        int i33;
        Object[] objArr2;
        long[] jArr;
        long j11;
        long[] jArr2;
        Object obj;
        Object obj2;
        int iHashCode2;
        int i34;
        int i35;
        C1474v c1474v3 = this.f39906m;
        int i36 = 2;
        int i37 = c1474v3.f5947a[c1474v3.f5948b - 2] - 1;
        boolean z11 = this.f39892O;
        C9664o0 c9664o0 = C9654l.f39858a;
        if (z11) {
            C9674r1 c9674r1 = this.f39885H;
            int i38 = c9674r1.f39975v;
            int i39 = c9674r1.f39955b[c9674r1.m18929p(i38) * 5];
            C9674r1 c9674r2 = this.f39885H;
            int iM18929p = c9674r2.m18929p(i38);
            if (C9629d.m18769j(iM18929p, c9674r2.f39955b)) {
                Object[] objArr3 = c9674r2.f39956c;
                int[] iArr = c9674r2.f39955b;
                int i41 = iM18929p * 5;
                int i42 = iArr[i41 + 4];
                switch (iArr[i41 + 1] >> 30) {
                    case 0:
                        i35 = 0;
                        break;
                    case 1:
                    case 2:
                    case 4:
                        i35 = 1;
                        break;
                    case 3:
                    case 5:
                    case 6:
                        i35 = 2;
                        break;
                    default:
                        i35 = 3;
                        break;
                }
                obj = objArr3[i35 + i42];
            } else {
                obj = null;
            }
            C9674r1 c9674r3 = this.f39885H;
            int iM18929p2 = c9674r3.m18929p(i38);
            if (C9629d.m18768i(iM18929p2, c9674r3.f39955b)) {
                Object[] objArr4 = c9674r3.f39956c;
                int[] iArr2 = c9674r3.f39955b;
                int iM18920f = c9674r3.m18920f(iM18929p2, iArr2);
                switch (iArr2[(iM18929p2 * 5) + 1] >> 29) {
                    case 0:
                        i34 = 0;
                        break;
                    case 1:
                    case 2:
                    case 4:
                        i34 = 1;
                        break;
                    case 3:
                    case 5:
                    case 6:
                        i34 = 2;
                        break;
                    default:
                        i34 = 3;
                        break;
                }
                obj2 = objArr4[i34 + iM18920f];
            } else {
                obj2 = c9664o0;
            }
            if (obj != null) {
                iHashCode2 = Integer.hashCode(obj instanceof Enum ? ((Enum) obj).ordinal() : obj.hashCode()) ^ Integer.rotateRight(this.f39893P, 3);
            } else if (obj2 == null || i39 != 207 || obj2.equals(c9664o0)) {
                iHashCode2 = Integer.rotateRight(i37 ^ this.f39893P, 3) ^ Integer.hashCode(i39);
            } else {
                this.f39893P = Integer.rotateRight(Integer.rotateRight(i37 ^ this.f39893P, 3) ^ Integer.hashCode(obj2.hashCode()), 3);
            }
            this.f39893P = Integer.rotateRight(iHashCode2, 3);
        } else {
            C9665o1 c9665o1 = this.f39883F;
            int i43 = c9665o1.f39934i;
            int[] iArr3 = c9665o1.f39927b;
            int i44 = iArr3[i43 * 5];
            Object objM18893j = c9665o1.m18893j(i43, iArr3);
            C9665o1 c9665o2 = this.f39883F;
            Object objM18885b = c9665o2.m18885b(i43, c9665o2.f39927b);
            if (objM18893j != null) {
                iHashCode = Integer.hashCode(objM18893j instanceof Enum ? ((Enum) objM18893j).ordinal() : objM18893j.hashCode()) ^ Integer.rotateRight(this.f39893P, 3);
            } else if (objM18885b == null || i44 != 207 || objM18885b.equals(c9664o0)) {
                iHashCode = Integer.rotateRight(i37 ^ this.f39893P, 3) ^ Integer.hashCode(i44);
            } else {
                this.f39893P = Integer.rotateRight(Integer.rotateRight(i37 ^ this.f39893P, 3) ^ Integer.hashCode(objM18885b.hashCode()), 3);
            }
            this.f39893P = Integer.rotateRight(iHashCode, 3);
        }
        int i45 = this.f39904k;
        C9627c1 c9627c2 = this.f39902i;
        ArrayList arrayList2 = this.f39911r;
        C9965b c9965b = this.f39889L;
        if (c9627c2 != null) {
            C12949p c12949p = c9627c2.f39762e;
            int i46 = c9627c2.f39759b;
            ArrayList arrayList3 = c9627c2.f39758a;
            if (arrayList3.size() > 0) {
                ArrayList arrayList4 = c9627c2.f39761d;
                i12 = -1;
                th2 = null;
                HashSet hashSet2 = new HashSet(arrayList4.size());
                int size = arrayList4.size();
                int i47 = 0;
                while (i47 < size) {
                    hashSet2.add(arrayList4.get(i47));
                    i47++;
                    i36 = i36;
                }
                i11 = i36;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                int size2 = arrayList4.size();
                int size3 = arrayList3.size();
                int i48 = 0;
                int i49 = 0;
                int i51 = 0;
                while (i48 < size3) {
                    C9655l0 c9655l0 = (C9655l0) arrayList3.get(i48);
                    if (hashSet2.contains(c9655l0)) {
                        c1474v2 = c1474v3;
                        i24 = i48;
                        if (!linkedHashSet.contains(c9655l0)) {
                            int i52 = i49;
                            if (i52 < size2) {
                                C9655l0 c9655l1 = (C9655l0) arrayList4.get(i52);
                                if (c9655l1 != c9655l0) {
                                    C9637f0 c9637f0 = (C9637f0) c12949p.m22453d(c9655l1.f39861c);
                                    int i53 = c9637f0 != null ? c9637f0.f39777b : -1;
                                    linkedHashSet.add(c9655l1);
                                    i28 = i51;
                                    if (i53 != i28) {
                                        C9637f0 c9637f1 = (C9637f0) c12949p.m22453d(c9655l1.f39861c);
                                        int i54 = c9637f1 != null ? c9637f1.f39778c : c9655l1.f39862d;
                                        c9627c1 = c9627c2;
                                        int i55 = i53 + i46;
                                        hashSet = hashSet2;
                                        int i56 = i28 + i46;
                                        if (i54 > 0) {
                                            i25 = size2;
                                            int i57 = c9965b.f40831l;
                                            if (i57 > 0) {
                                                i26 = size3;
                                                if (c9965b.f40829j == i55 - i57 && c9965b.f40830k == i56 - i57) {
                                                    c9965b.f40831l = i57 + i54;
                                                }
                                            } else {
                                                i26 = size3;
                                            }
                                            c9965b.m19253c();
                                            c9965b.f40829j = i55;
                                            c9965b.f40830k = i56;
                                            c9965b.f40831l = i54;
                                        } else {
                                            i25 = size2;
                                            i26 = size3;
                                            c9965b.getClass();
                                        }
                                        if (i53 > i28) {
                                            Object[] objArr5 = c12949p.f47881c;
                                            long[] jArr3 = c12949p.f47879a;
                                            int length = jArr3.length - 2;
                                            if (length >= 0) {
                                                int i58 = i54;
                                                int i59 = 0;
                                                while (true) {
                                                    long j12 = jArr3[i59];
                                                    i27 = i46;
                                                    arrayList = arrayList3;
                                                    if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i60 = 8 - ((~(i59 - length)) >>> 31);
                                                        int i61 = 0;
                                                        while (i61 < i60) {
                                                            if ((j12 & 255) < 128) {
                                                                j11 = j12;
                                                                C9637f0 c9637f2 = (C9637f0) objArr5[(i59 << 3) + i61];
                                                                int i62 = c9637f2.f39777b;
                                                                jArr2 = jArr3;
                                                                if (i53 <= i62 && i62 < i53 + i58) {
                                                                    c9637f2.f39777b = (i62 - i53) + i28;
                                                                } else if (i28 <= i62 && i62 < i53) {
                                                                    c9637f2.f39777b = i62 + i58;
                                                                }
                                                            } else {
                                                                j11 = j12;
                                                                jArr2 = jArr3;
                                                            }
                                                            j12 = j11 >> 8;
                                                            i61++;
                                                            jArr3 = jArr2;
                                                        }
                                                        jArr = jArr3;
                                                        if (i60 == 8) {
                                                        }
                                                    } else {
                                                        jArr = jArr3;
                                                    }
                                                    if (i59 != length) {
                                                        i59++;
                                                        i46 = i27;
                                                        arrayList3 = arrayList;
                                                        jArr3 = jArr;
                                                    }
                                                }
                                            }
                                        } else {
                                            int i63 = i54;
                                            i27 = i46;
                                            arrayList = arrayList3;
                                            if (i28 > i53) {
                                                Object[] objArr6 = c12949p.f47881c;
                                                long[] jArr4 = c12949p.f47879a;
                                                int length2 = jArr4.length - 2;
                                                if (length2 >= 0) {
                                                    int i64 = 0;
                                                    while (true) {
                                                        long j13 = jArr4[i64];
                                                        Object[] objArr7 = objArr6;
                                                        long[] jArr5 = jArr4;
                                                        if ((((~j13) << 7) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                            int i65 = 8 - ((~(i64 - length2)) >>> 31);
                                                            int i66 = 0;
                                                            while (i66 < i65) {
                                                                if ((j13 & 255) < 128) {
                                                                    i32 = i66;
                                                                    C9637f0 c9637f3 = (C9637f0) objArr7[(i64 << 3) + i66];
                                                                    objArr2 = objArr7;
                                                                    int i67 = c9637f3.f39777b;
                                                                    i33 = i53;
                                                                    if (i53 <= i67 && i67 < i33 + i63) {
                                                                        c9637f3.f39777b = (i67 - i33) + i28;
                                                                    } else if (i33 + 1 <= i67 && i67 < i28) {
                                                                        c9637f3.f39777b = i67 - i63;
                                                                    }
                                                                } else {
                                                                    i32 = i66;
                                                                    i33 = i53;
                                                                    objArr2 = objArr7;
                                                                }
                                                                j13 >>= 8;
                                                                i66 = i32 + 1;
                                                                objArr7 = objArr2;
                                                                i53 = i33;
                                                            }
                                                            i31 = i53;
                                                            objArr = objArr7;
                                                            if (i65 == 8) {
                                                            }
                                                        } else {
                                                            i31 = i53;
                                                            objArr = objArr7;
                                                        }
                                                        if (i64 != length2) {
                                                            i64++;
                                                            jArr4 = jArr5;
                                                            objArr6 = objArr;
                                                            i53 = i31;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        i29 = i24;
                                    } else {
                                        c9627c1 = c9627c2;
                                        hashSet = hashSet2;
                                        i25 = size2;
                                        i26 = size3;
                                    }
                                    i27 = i46;
                                    arrayList = arrayList3;
                                    i29 = i24;
                                } else {
                                    c9627c1 = c9627c2;
                                    hashSet = hashSet2;
                                    i25 = size2;
                                    i26 = size3;
                                    i27 = i46;
                                    arrayList = arrayList3;
                                    i28 = i51;
                                    i29 = i24 + 1;
                                }
                                i49 = i52 + 1;
                                C9637f0 c9637f4 = (C9637f0) c12949p.m22453d(c9655l1.f39861c);
                                int i68 = i28 + (c9637f4 != null ? c9637f4.f39778c : c9655l1.f39862d);
                                i48 = i29;
                                linkedHashSet = linkedHashSet;
                                c9627c2 = c9627c1;
                                hashSet2 = hashSet;
                                size2 = i25;
                                size3 = i26;
                                i46 = i27;
                                arrayList3 = arrayList;
                                i51 = i68;
                                c1474v3 = c1474v2;
                            } else {
                                i49 = i52;
                                c1474v3 = c1474v2;
                                i48 = i24;
                            }
                        }
                    } else {
                        c1474v2 = c1474v3;
                        C9637f0 c9637f5 = (C9637f0) c12949p.m22453d(c9655l0.f39861c);
                        int i69 = c9637f5 != null ? c9637f5.f39777b : -1;
                        int i70 = c9655l0.f39861c;
                        i24 = i48;
                        c9965b.m19255e(i69 + i46, c9655l0.f39862d);
                        c9627c2.m18742a(i70, 0);
                        c9965b.f40825f = (i70 - c9965b.f40820a.f39883F.f39932g) + c9965b.f40825f;
                        this.f39883F.m18894k(i70);
                        m18831D();
                        this.f39883F.m18895l();
                        C9629d.m18774o(i70, this.f39883F.f39927b[(i70 * 5) + 3] + i70, arrayList2);
                    }
                    i48 = i24 + 1;
                    c1474v3 = c1474v2;
                }
                c1474v = c1474v3;
                c9965b.m19253c();
                if (arrayList3.size() > 0) {
                    C9665o1 c9665o3 = this.f39883F;
                    c9965b.f40825f = (c9665o3.f39933h - c9965b.f40820a.f39883F.f39932g) + c9965b.f40825f;
                    c9665o3.m18896m();
                }
            } else {
                c1474v = c1474v3;
                i11 = 2;
                i12 = -1;
                th2 = null;
            }
        } else {
            c1474v = c1474v3;
            i11 = 2;
            i12 = -1;
            th2 = null;
        }
        int i71 = this.f39903j;
        while (true) {
            C9665o1 c9665o4 = this.f39883F;
            if (c9665o4.f39936k <= 0 && (i23 = c9665o4.f39932g) != c9665o4.f39933h) {
                m18831D();
                c9965b.m19255e(i71, this.f39883F.m18895l());
                C9629d.m18774o(i23, this.f39883F.f39932g, arrayList2);
                i45 = i45;
            }
        }
        boolean z12 = this.f39892O;
        if (z12) {
            if (z9) {
                C9967c c9967c = this.f39891N;
                C9970d0 c9970d1 = c9967c.f40834b;
                if (!c9970d1.m19261e()) {
                    C9629d.m18778s("Cannot end node insertion, there are no pending operations that can be realized.");
                    throw th2;
                }
                C9970d0 c9970d2 = c9967c.f40833a;
                if (c9970d1.m19260d()) {
                    throw new NoSuchElementException("Cannot pop(), because the stack is empty.");
                }
                AbstractC9968c0[] abstractC9968c0Arr = c9970d1.f40838a;
                int i72 = c9970d1.f40839b - 1;
                c9970d1.f40839b = i72;
                AbstractC9968c0 abstractC9968c0 = abstractC9968c0Arr[i72];
                AbstractC6405j.m14275c(abstractC9968c0);
                int i73 = abstractC9968c0.f40835a;
                i13 = -2;
                int i74 = abstractC9968c0.f40836b;
                c9970d1.f40838a[c9970d1.f40839b] = th2;
                c9970d2.m19264h(abstractC9968c0);
                int i75 = c9970d1.f40843f;
                int i76 = c9970d2.f40843f;
                int i77 = i75;
                int i78 = 0;
                while (i78 < i74) {
                    i76--;
                    int i79 = i77 - 1;
                    int i80 = i78;
                    Object[] objArr8 = c9970d2.f40842e;
                    Object[] objArr9 = c9970d1.f40842e;
                    objArr8[i76] = objArr9[i79];
                    objArr9[i79] = th2;
                    i78 = i80 + 1;
                    i77 = i79;
                }
                int i81 = c9970d1.f40841d;
                int i82 = c9970d2.f40841d;
                int i83 = i81;
                int i84 = 0;
                while (i84 < i73) {
                    i82--;
                    int i85 = i83 - 1;
                    int i86 = i84;
                    int[] iArr4 = c9970d2.f40840c;
                    int[] iArr5 = c9970d1.f40840c;
                    iArr4[i82] = iArr5[i85];
                    iArr5[i85] = 0;
                    i84 = i86 + 1;
                    i83 = i85;
                }
                c9970d1.f40843f -= i74;
                c9970d1.f40841d -= i73;
                i45 = 1;
            } else {
                i13 = -2;
            }
            C9665o1 c9665o5 = this.f39883F;
            int i87 = c9665o5.f39936k;
            if (i87 <= 0) {
                C9629d.m18756N("Unbalanced begin/end empty");
                throw th2;
            }
            c9665o5.f39936k = i87 - 1;
            C9674r1 c9674r4 = this.f39885H;
            int i88 = c9674r4.f39975v;
            c9674r4.m18922i();
            if (this.f39883F.f39936k > 0) {
                c9663o2 = this;
            } else {
                int i89 = (-2) - i88;
                this.f39885H.m18923j();
                this.f39885H.m18919e(true);
                C9625c c9625c = this.f39890M;
                if (this.f39891N.f40833a.m19260d()) {
                    C9668p1 c9668p1 = this.f39884G;
                    c9965b.m19252b();
                    c9965b.m19254d(false);
                    C1474v c1474v4 = c9965b.f40823d;
                    C9665o1 c9665o6 = c9965b.f40820a.f39883F;
                    if (c9665o6.f39928c > 0) {
                        int i90 = c9665o6.f39934i;
                        i14 = i89;
                        int i91 = c1474v4.f5948b;
                        if ((i91 > 0 ? c1474v4.f5947a[i91 - 1] : i13) != i90) {
                            if (!c9965b.f40822c && c9965b.f40824e) {
                                c9965b.m19254d(false);
                                c9965b.f40821b.f40818a.m19263g(C9978l.f40853c);
                                c9965b.f40822c = true;
                            }
                            if (i90 > 0) {
                                C9625c c9625cM18884a = c9665o6.m18884a(i90);
                                c1474v4.m3307c(i90);
                                c9965b.m19254d(false);
                                C9970d0 c9970d3 = c9965b.f40821b.f40818a;
                                C9977k c9977k = C9977k.f40852c;
                                int i92 = c9977k.f40836b;
                                c9970d3.m19264h(c9977k);
                                AbstractC11820na.m21126b(c9970d3, 0, c9625cM18884a);
                                int i93 = c9970d3.f40844g;
                                int i94 = c9977k.f40835a;
                                if (i93 != C9970d0.m19257a(c9970d3, i94) || c9970d3.f40845h != C9970d0.m19257a(c9970d3, i92)) {
                                    int i95 = 1;
                                    StringBuilder sb3 = new StringBuilder();
                                    int i96 = 0;
                                    int i97 = 0;
                                    while (i96 < i94) {
                                        if (((i95 << i96) & c9970d3.f40844g) != 0) {
                                            if (i97 > 0) {
                                                sb3.append(ArcCommonLog.TAG_COMMA);
                                            }
                                            sb3.append(c9977k.mo19250b(i96));
                                            i97++;
                                        }
                                        i96++;
                                        i95 = 1;
                                    }
                                    String string = sb3.toString();
                                    StringBuilder sbM17553n2 = AbstractC8471a.m17553n(string, "StringBuilder().apply(builderAction).toString()");
                                    int i98 = 0;
                                    int i99 = 0;
                                    while (i98 < i92) {
                                        int i100 = i92;
                                        if (((1 << i98) & c9970d3.f40845h) != 0) {
                                            if (i97 > 0) {
                                                sbM17553n2.append(ArcCommonLog.TAG_COMMA);
                                            }
                                            sbM17553n2.append(c9977k.mo19256c(i98));
                                            i99++;
                                        }
                                        i98++;
                                        i92 = i100;
                                    }
                                    String string2 = sbM17553n2.toString();
                                    AbstractC6405j.m14277e(string2, "StringBuilder().apply(builderAction).toString()");
                                    StringBuilder sb4 = new StringBuilder("Error while pushing ");
                                    sb4.append(c9977k);
                                    sb4.append(". Not all arguments were provided. Missing ");
                                    AbstractC8471a.m17561v(sb4, i97, " int arguments (", string, ") and ");
                                    AbstractC8471a.m17536A(sb4, i99, " object arguments (", string2, ").");
                                    throw th2;
                                }
                                c9965b.f40822c = true;
                            }
                        }
                        c9965b.m19253c();
                        c9970d0 = c9965b.f40821b.f40818a;
                        c9980n = C9980n.f40859c;
                        i15 = c9980n.f40836b;
                        c9970d0.m19264h(c9980n);
                        AbstractC11820na.m21126b(c9970d0, 0, c9625c);
                        AbstractC11820na.m21126b(c9970d0, 1, c9668p1);
                        i16 = c9970d0.f40844g;
                        i17 = c9980n.f40835a;
                        if (i16 == C9970d0.m19257a(c9970d0, i17) || c9970d0.f40845h != C9970d0.m19257a(c9970d0, i15)) {
                            sb2 = new StringBuilder();
                            i18 = 0;
                            i19 = 0;
                            while (i18 < i17) {
                                int i101 = i17;
                                if ((c9970d0.f40844g & (1 << i18)) == 0) {
                                    if (i19 > 0) {
                                        sb2.append(ArcCommonLog.TAG_COMMA);
                                    }
                                    sb2.append(c9980n.mo19250b(i18));
                                    i19++;
                                }
                                i18++;
                                i17 = i101;
                            }
                            String string3 = sb2.toString();
                            sbM17553n = AbstractC8471a.m17553n(string3, "StringBuilder().apply(builderAction).toString()");
                            i21 = 0;
                            i22 = 0;
                            while (i21 < i15) {
                                int i102 = i15;
                                if (((1 << i21) & c9970d0.f40845h) == 0) {
                                    if (i19 > 0) {
                                        sbM17553n.append(ArcCommonLog.TAG_COMMA);
                                    }
                                    sbM17553n.append(c9980n.mo19256c(i21));
                                    i22++;
                                }
                                i21++;
                                i15 = i102;
                            }
                            String string4 = sbM17553n.toString();
                            AbstractC6405j.m14277e(string4, "StringBuilder().apply(builderAction).toString()");
                            StringBuilder sb5 = new StringBuilder("Error while pushing ");
                            sb5.append(c9980n);
                            sb5.append(". Not all arguments were provided. Missing ");
                            AbstractC8471a.m17561v(sb5, i19, " int arguments (", string3, ") and ");
                            AbstractC8471a.m17536A(sb5, i22, " object arguments (", string4, ").");
                            throw th2;
                        }
                        c9663o2 = this;
                    } else {
                        i14 = i89;
                    }
                    c9965b.m19253c();
                    c9970d0 = c9965b.f40821b.f40818a;
                    c9980n = C9980n.f40859c;
                    i15 = c9980n.f40836b;
                    c9970d0.m19264h(c9980n);
                    AbstractC11820na.m21126b(c9970d0, 0, c9625c);
                    AbstractC11820na.m21126b(c9970d0, 1, c9668p1);
                    i16 = c9970d0.f40844g;
                    i17 = c9980n.f40835a;
                    if (i16 == C9970d0.m19257a(c9970d0, i17)) {
                    }
                    sb2 = new StringBuilder();
                    i18 = 0;
                    i19 = 0;
                    while (i18 < i17) {
                        int i103 = i17;
                        if ((c9970d0.f40844g & (1 << i18)) == 0) {
                            if (i19 > 0) {
                                sb2.append(ArcCommonLog.TAG_COMMA);
                            }
                            sb2.append(c9980n.mo19250b(i18));
                            i19++;
                        }
                        i18++;
                        i17 = i103;
                    }
                    String string5 = sb2.toString();
                    sbM17553n = AbstractC8471a.m17553n(string5, "StringBuilder().apply(builderAction).toString()");
                    i21 = 0;
                    i22 = 0;
                    while (i21 < i15) {
                        int i104 = i15;
                        if (((1 << i21) & c9970d0.f40845h) == 0) {
                            if (i19 > 0) {
                                sbM17553n.append(ArcCommonLog.TAG_COMMA);
                            }
                            sbM17553n.append(c9980n.mo19256c(i21));
                            i22++;
                        }
                        i21++;
                        i15 = i104;
                    }
                    String string6 = sbM17553n.toString();
                    AbstractC6405j.m14277e(string6, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb6 = new StringBuilder("Error while pushing ");
                    sb6.append(c9980n);
                    sb6.append(". Not all arguments were provided. Missing ");
                    AbstractC8471a.m17561v(sb6, i19, " int arguments (", string5, ") and ");
                    AbstractC8471a.m17536A(sb6, i22, " object arguments (", string6, ").");
                    throw th2;
                }
                i14 = i89;
                C9668p1 c9668p2 = this.f39884G;
                C9967c c9967c2 = this.f39891N;
                c9965b.m19252b();
                c9965b.m19254d(false);
                C1474v c1474v5 = c9965b.f40823d;
                C9665o1 c9665o7 = c9965b.f40820a.f39883F;
                if (c9665o7.f39928c > 0) {
                    int i105 = c9665o7.f39934i;
                    int i106 = c1474v5.f5948b;
                    if ((i106 > 0 ? c1474v5.f5947a[i106 - 1] : i13) != i105) {
                        if (!c9965b.f40822c && c9965b.f40824e) {
                            c9965b.m19254d(false);
                            c9965b.f40821b.f40818a.m19263g(C9978l.f40853c);
                            c9965b.f40822c = true;
                        }
                        if (i105 > 0) {
                            C9625c c9625cM18884a2 = c9665o7.m18884a(i105);
                            c1474v5.m3307c(i105);
                            c9965b.m19254d(false);
                            C9970d0 c9970d4 = c9965b.f40821b.f40818a;
                            C9977k c9977k2 = C9977k.f40852c;
                            int i107 = c9977k2.f40836b;
                            c9970d4.m19264h(c9977k2);
                            AbstractC11820na.m21126b(c9970d4, 0, c9625cM18884a2);
                            int i108 = c9970d4.f40844g;
                            int i109 = c9977k2.f40835a;
                            if (i108 != C9970d0.m19257a(c9970d4, i109) || c9970d4.f40845h != C9970d0.m19257a(c9970d4, i107)) {
                                int i110 = 1;
                                StringBuilder sb7 = new StringBuilder();
                                int i111 = 0;
                                int i112 = 0;
                                while (i111 < i109) {
                                    if (((i110 << i111) & c9970d4.f40844g) != 0) {
                                        if (i112 > 0) {
                                            sb7.append(ArcCommonLog.TAG_COMMA);
                                        }
                                        sb7.append(c9977k2.mo19250b(i111));
                                        i112++;
                                    }
                                    i111++;
                                    i110 = 1;
                                }
                                String string7 = sb7.toString();
                                StringBuilder sbM17553n3 = AbstractC8471a.m17553n(string7, "StringBuilder().apply(builderAction).toString()");
                                int i113 = 0;
                                int i114 = 0;
                                while (i113 < i107) {
                                    int i115 = i107;
                                    if (((1 << i113) & c9970d4.f40845h) != 0) {
                                        if (i112 > 0) {
                                            sbM17553n3.append(ArcCommonLog.TAG_COMMA);
                                        }
                                        sbM17553n3.append(c9977k2.mo19256c(i113));
                                        i114++;
                                    }
                                    i113++;
                                    i107 = i115;
                                }
                                String string8 = sbM17553n3.toString();
                                AbstractC6405j.m14277e(string8, "StringBuilder().apply(builderAction).toString()");
                                StringBuilder sb8 = new StringBuilder("Error while pushing ");
                                sb8.append(c9977k2);
                                sb8.append(". Not all arguments were provided. Missing ");
                                AbstractC8471a.m17561v(sb8, i112, " int arguments (", string7, ") and ");
                                AbstractC8471a.m17536A(sb8, i114, " object arguments (", string8, ").");
                                throw th2;
                            }
                            c9965b.f40822c = true;
                        }
                    } else {
                        c9967c2 = c9967c2;
                    }
                } else {
                    c9967c2 = c9967c2;
                }
                c9965b.m19253c();
                C9970d0 c9970d5 = c9965b.f40821b.f40818a;
                C9981o c9981o = C9981o.f40860c;
                int i116 = c9981o.f40836b;
                c9970d5.m19264h(c9981o);
                AbstractC11820na.m21126b(c9970d5, 0, c9625c);
                AbstractC11820na.m21126b(c9970d5, 1, c9668p2);
                AbstractC11820na.m21126b(c9970d5, i11, c9967c2);
                int i117 = c9970d5.f40844g;
                int i118 = c9981o.f40835a;
                if (i117 != C9970d0.m19257a(c9970d5, i118) || c9970d5.f40845h != C9970d0.m19257a(c9970d5, i116)) {
                    StringBuilder sb9 = new StringBuilder();
                    int i119 = 0;
                    int i120 = 0;
                    while (i119 < i118) {
                        int i121 = i118;
                        if ((c9970d5.f40844g & (1 << i119)) != 0) {
                            if (i120 > 0) {
                                sb9.append(ArcCommonLog.TAG_COMMA);
                            }
                            sb9.append(c9981o.mo19250b(i119));
                            i120++;
                        }
                        i119++;
                        i118 = i121;
                    }
                    String string9 = sb9.toString();
                    StringBuilder sbM17553n4 = AbstractC8471a.m17553n(string9, "StringBuilder().apply(builderAction).toString()");
                    int i122 = 0;
                    int i123 = 0;
                    while (i122 < i116) {
                        int i124 = i116;
                        if (((1 << i122) & c9970d5.f40845h) != 0) {
                            if (i120 > 0) {
                                sbM17553n4.append(ArcCommonLog.TAG_COMMA);
                            }
                            sbM17553n4.append(c9981o.mo19256c(i122));
                            i123++;
                        }
                        i122++;
                        i116 = i124;
                    }
                    String string10 = sbM17553n4.toString();
                    AbstractC6405j.m14277e(string10, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb10 = new StringBuilder("Error while pushing ");
                    sb10.append(c9981o);
                    sb10.append(". Not all arguments were provided. Missing ");
                    AbstractC8471a.m17561v(sb10, i120, " int arguments (", string9, ") and ");
                    AbstractC8471a.m17536A(sb10, i123, " object arguments (", string10, ").");
                    throw th2;
                }
                c9663o2 = this;
                c9663o2.f39891N = new C9967c();
                c9663o2.f39892O = false;
                if (c9663o2.f39896c.f39944b == 0) {
                    i45 = i45;
                } else {
                    int i125 = i14;
                    c9663o2.m18849W(i125, 0);
                    i45 = i45;
                    c9663o2.m18850X(i125, i45);
                }
            }
            c9663o = c9663o2;
        } else {
            z12 = z12;
            if (z9) {
                c9965b.m19251a();
            }
            C9665o1 c9665o8 = this.f39883F;
            int i126 = c9665o8.f39938m - c9665o8.f39937l;
            if (i126 <= 0) {
                i45 = i45;
            } else if (i126 > 0) {
                c9965b.m19254d(false);
                C1474v c1474v6 = c9965b.f40823d;
                C9665o1 c9665o9 = c9965b.f40820a.f39883F;
                if (c9665o9.f39928c > 0) {
                    int i127 = c9665o9.f39934i;
                    int i128 = c1474v6.f5948b;
                    if ((i128 > 0 ? c1474v6.f5947a[i128 - 1] : -2) != i127) {
                        if (!c9965b.f40822c && c9965b.f40824e) {
                            c9965b.m19254d(false);
                            c9965b.f40821b.f40818a.m19263g(C9978l.f40853c);
                            c9965b.f40822c = true;
                        }
                        if (i127 > 0) {
                            C9625c c9625cM18884a3 = c9665o9.m18884a(i127);
                            c1474v6.m3307c(i127);
                            c9965b.m19254d(false);
                            C9970d0 c9970d6 = c9965b.f40821b.f40818a;
                            C9977k c9977k3 = C9977k.f40852c;
                            int i129 = c9977k3.f40836b;
                            c9970d6.m19264h(c9977k3);
                            AbstractC11820na.m21126b(c9970d6, 0, c9625cM18884a3);
                            int i130 = c9970d6.f40844g;
                            int i131 = c9977k3.f40835a;
                            if (i130 != C9970d0.m19257a(c9970d6, i131) || c9970d6.f40845h != C9970d0.m19257a(c9970d6, i129)) {
                                int i132 = 1;
                                StringBuilder sb11 = new StringBuilder();
                                int i133 = 0;
                                int i134 = 0;
                                while (i133 < i131) {
                                    if (((i132 << i133) & c9970d6.f40844g) != 0) {
                                        if (i134 > 0) {
                                            sb11.append(ArcCommonLog.TAG_COMMA);
                                        }
                                        sb11.append(c9977k3.mo19250b(i133));
                                        i134++;
                                    }
                                    i133++;
                                    i132 = 1;
                                }
                                String string11 = sb11.toString();
                                StringBuilder sbM17553n5 = AbstractC8471a.m17553n(string11, "StringBuilder().apply(builderAction).toString()");
                                int i135 = 0;
                                int i136 = 0;
                                while (i135 < i129) {
                                    int i137 = i129;
                                    if (((1 << i135) & c9970d6.f40845h) != 0) {
                                        if (i134 > 0) {
                                            sbM17553n5.append(ArcCommonLog.TAG_COMMA);
                                        }
                                        sbM17553n5.append(c9977k3.mo19256c(i135));
                                        i136++;
                                    }
                                    i135++;
                                    i129 = i137;
                                }
                                String string12 = sbM17553n5.toString();
                                AbstractC6405j.m14277e(string12, "StringBuilder().apply(builderAction).toString()");
                                StringBuilder sb12 = new StringBuilder("Error while pushing ");
                                sb12.append(c9977k3);
                                sb12.append(". Not all arguments were provided. Missing ");
                                AbstractC8471a.m17561v(sb12, i134, " int arguments (", string11, ") and ");
                                AbstractC8471a.m17536A(sb12, i136, " object arguments (", string12, ").");
                                throw th2;
                            }
                            c9965b.f40822c = true;
                        }
                    } else {
                        i45 = i45;
                    }
                } else {
                    i45 = i45;
                }
                C9970d0 c9970d7 = c9965b.f40821b.f40818a;
                C9990x c9990x = C9990x.f40869c;
                int i138 = c9990x.f40836b;
                c9970d7.m19264h(c9990x);
                AbstractC11820na.m21125a(c9970d7, 0, i126);
                int i139 = c9970d7.f40844g;
                int i140 = c9990x.f40835a;
                if (i139 != C9970d0.m19257a(c9970d7, i140) || c9970d7.f40845h != C9970d0.m19257a(c9970d7, i138)) {
                    StringBuilder sb13 = new StringBuilder();
                    int i141 = 0;
                    int i142 = 0;
                    while (i141 < i140) {
                        int i143 = i140;
                        if ((c9970d7.f40844g & (1 << i141)) != 0) {
                            if (i142 > 0) {
                                sb13.append(ArcCommonLog.TAG_COMMA);
                            }
                            sb13.append(c9990x.mo19250b(i141));
                            i142++;
                        }
                        i141++;
                        i140 = i143;
                    }
                    String string13 = sb13.toString();
                    StringBuilder sbM17553n6 = AbstractC8471a.m17553n(string13, "StringBuilder().apply(builderAction).toString()");
                    int i144 = 0;
                    int i145 = 0;
                    while (i144 < i138) {
                        int i146 = i138;
                        if (((1 << i144) & c9970d7.f40845h) != 0) {
                            if (i142 > 0) {
                                sbM17553n6.append(ArcCommonLog.TAG_COMMA);
                            }
                            sbM17553n6.append(c9990x.mo19256c(i144));
                            i145++;
                        }
                        i144++;
                        i138 = i146;
                    }
                    String string14 = sbM17553n6.toString();
                    AbstractC6405j.m14277e(string14, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb14 = new StringBuilder("Error while pushing ");
                    sb14.append(c9990x);
                    sb14.append(". Not all arguments were provided. Missing ");
                    AbstractC8471a.m17561v(sb14, i142, " int arguments (", string13, ") and ");
                    AbstractC8471a.m17536A(sb14, i145, " object arguments (", string14, ").");
                    throw th2;
                }
            } else {
                i45 = i45;
                c9965b.getClass();
            }
            int i147 = c9965b.f40820a.f39883F.f39934i;
            C1474v c1474v7 = c9965b.f40823d;
            int i148 = c1474v7.f5948b;
            if ((i148 > 0 ? c1474v7.f5947a[i148 - 1] : i12) > i147) {
                C9629d.m18778s("Missed recording an endGroup");
                throw th2;
            }
            if ((i148 > 0 ? c1474v7.f5947a[i148 - 1] : i12) == i147) {
                c9965b.m19254d(false);
                c1474v7.m3306b();
                c9965b.f40821b.f40818a.m19263g(C9975i.f40850c);
            }
            c9663o = this;
            int i149 = c9663o.f39883F.f39934i;
            int i150 = i45;
            if (i150 != c9663o.m18856b0(i149)) {
                c9663o.m18850X(i149, i150);
            }
            i45 = z9 ? 1 : i150;
            c9663o.f39883F.m18887d();
            c9965b.m19253c();
        }
        ArrayList arrayList5 = c9663o.f39901h.f5413b;
        C9627c1 c9627c3 = (C9627c1) arrayList5.remove(arrayList5.size() - 1);
        if (c9627c3 != null && !z12) {
            c9627c3.f39760c++;
        }
        c9663o.f39902i = c9627c3;
        c9663o.f39903j = c1474v.m3306b() + i45;
        c9663o.f39905l = c1474v.m3306b();
        c9663o.f39904k = c1474v.m3306b() + i45;
    }

    /* JADX INFO: renamed from: q */
    public final void m18872q() {
        m18871p(false);
        C9641g1 c9641g1M18877v = m18877v();
        if (c9641g1M18877v != null) {
            int i11 = c9641g1M18877v.f39796a;
            if ((i11 & 1) != 0) {
                c9641g1M18877v.f39796a = i11 | 2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0090  */
    /* JADX WARN: Code duplicated, block: B:79:0x0169  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: r */
    public final C9641g1 m18873r() throws Throwable {
        C9641g1 c9641g1;
        Throwable th2;
        C9641g1 c9641g2;
        C9625c c9625cM18884a;
        Object c3645g1;
        C1308v0 c1308v0 = this.f39881D;
        if (c1308v0.f5413b.isEmpty()) {
            c9641g1 = null;
        } else {
            ArrayList arrayList = c1308v0.f5413b;
            c9641g1 = (C9641g1) arrayList.remove(arrayList.size() - 1);
        }
        if (c9641g1 != null) {
            c9641g1.f39796a &= -9;
        }
        if (c9641g1 != null) {
            int i11 = this.f39878A;
            C12954u c12954u = c9641g1.f39801f;
            if (c12954u == null || (c9641g1.f39796a & 16) != 0) {
                th2 = null;
                c3645g1 = th2;
                break;
            }
            Object[] objArr = c12954u.f47908b;
            int[] iArr = c12954u.f47909c;
            long[] jArr = c12954u.f47907a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i12 = 0;
                loop0: while (true) {
                    long j11 = jArr[i12];
                    if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i13 = 8 - ((~(i12 - length)) >>> 31);
                        th2 = null;
                        for (int i14 = 0; i14 < i13; i14++) {
                            if ((j11 & 255) < 128) {
                                int i15 = (i12 << 3) + i14;
                                Object obj = objArr[i15];
                                if (iArr[i15] != i11) {
                                    c3645g1 = new C3645g1(c9641g1, i11, c12954u, 1);
                                    break loop0;
                                }
                            }
                            j11 >>= 8;
                        }
                        if (i13 == 8) {
                        }
                    } else {
                        th2 = null;
                    }
                    if (i12 != length) {
                        i12++;
                    }
                }
            } else {
                th2 = null;
            }
            c3645g1 = th2;
            break;
            if (c3645g1 != null) {
                C9970d0 c9970d0 = this.f39889L.f40821b.f40818a;
                C9974h c9974h = C9974h.f40849c;
                int i16 = c9974h.f40836b;
                c9970d0.m19264h(c9974h);
                AbstractC11820na.m21126b(c9970d0, 0, c3645g1);
                AbstractC11820na.m21126b(c9970d0, 1, this.f39900g);
                int i17 = c9970d0.f40844g;
                int i18 = c9974h.f40835a;
                if (i17 != C9970d0.m19257a(c9970d0, i18) || c9970d0.f40845h != C9970d0.m19257a(c9970d0, i16)) {
                    StringBuilder sb2 = new StringBuilder();
                    int i19 = 0;
                    for (int i21 = 0; i21 < i18; i21++) {
                        if (((1 << i21) & c9970d0.f40844g) != 0) {
                            if (i19 > 0) {
                                sb2.append(ArcCommonLog.TAG_COMMA);
                            }
                            sb2.append(c9974h.mo19250b(i21));
                            i19++;
                        }
                    }
                    String string = sb2.toString();
                    StringBuilder sbM17553n = AbstractC8471a.m17553n(string, "StringBuilder().apply(builderAction).toString()");
                    int i22 = 0;
                    for (int i23 = 0; i23 < i16; i23++) {
                        if (((1 << i23) & c9970d0.f40845h) != 0) {
                            if (i19 > 0) {
                                sbM17553n.append(ArcCommonLog.TAG_COMMA);
                            }
                            sbM17553n.append(c9974h.mo19256c(i23));
                            i22++;
                        }
                    }
                    String string2 = sbM17553n.toString();
                    AbstractC6405j.m14277e(string2, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder sb3 = new StringBuilder("Error while pushing ");
                    sb3.append(c9974h);
                    sb3.append(". Not all arguments were provided. Missing ");
                    AbstractC8471a.m17561v(sb3, i19, " int arguments (", string, ") and ");
                    AbstractC8471a.m17536A(sb3, i22, " object arguments (", string2, ").");
                    throw th2;
                }
            }
        } else {
            th2 = null;
        }
        if (c9641g1 != null) {
            int i24 = c9641g1.f39796a;
            if ((i24 & 16) == 0 && ((i24 & 1) != 0 || this.f39909p)) {
                if (c9641g1.f39798c == null) {
                    if (this.f39892O) {
                        C9674r1 c9674r1 = this.f39885H;
                        c9625cM18884a = c9674r1.m18916b(c9674r1.f39975v);
                    } else {
                        C9665o1 c9665o1 = this.f39883F;
                        c9625cM18884a = c9665o1.m18884a(c9665o1.f39934i);
                    }
                    c9641g1.f39798c = c9625cM18884a;
                }
                c9641g1.f39796a &= -5;
                c9641g2 = c9641g1;
            } else {
                c9641g2 = th2;
            }
        } else {
            c9641g2 = th2;
        }
        m18871p(false);
        return c9641g2;
    }

    /* JADX INFO: renamed from: s */
    public final void m18874s() {
        m18871p(false);
        this.f39895b.mo18821b();
        m18871p(false);
        C9965b c9965b = this.f39889L;
        if (c9965b.f40822c) {
            c9965b.m19254d(false);
            c9965b.m19254d(false);
            c9965b.f40821b.f40818a.m19263g(C9975i.f40850c);
            c9965b.f40822c = false;
        }
        c9965b.m19252b();
        if (c9965b.f40823d.f5948b != 0) {
            C9629d.m18778s("Missed recording an endGroup()");
            throw null;
        }
        if (!this.f39901h.f5413b.isEmpty()) {
            C9629d.m18778s("Start/end imbalance");
            throw null;
        }
        m18864i();
        this.f39883F.m18886c();
        this.f39915v = this.f39916w.m3306b() != 0;
    }

    /* JADX INFO: renamed from: t */
    public final void m18875t(boolean z9, C9627c1 c9627c1) {
        this.f39901h.f5413b.add(this.f39902i);
        this.f39902i = c9627c1;
        int i11 = this.f39904k;
        C1474v c1474v = this.f39906m;
        c1474v.m3307c(i11);
        c1474v.m3307c(this.f39905l);
        c1474v.m3307c(this.f39903j);
        if (z9) {
            this.f39903j = 0;
        }
        this.f39904k = 0;
        this.f39905l = 0;
    }

    /* JADX INFO: renamed from: u */
    public final void m18876u() {
        C9668p1 c9668p1 = new C9668p1();
        if (this.f39879B) {
            c9668p1.m18899f();
        }
        if (this.f39895b.mo18805c()) {
            c9668p1.f39942M = new C12949p();
        }
        this.f39884G = c9668p1;
        C9674r1 c9674r1M18901j = c9668p1.m18901j();
        c9674r1M18901j.m18919e(true);
        this.f39885H = c9674r1M18901j;
    }

    /* JADX INFO: renamed from: v */
    public final C9641g1 m18877v() {
        if (this.f39919z != 0) {
            return null;
        }
        C1308v0 c1308v0 = this.f39881D;
        if (c1308v0.f5413b.isEmpty()) {
            return null;
        }
        return (C9641g1) AbstractC2834b.m8491h(1, c1308v0.f5413b);
    }

    /* JADX INFO: renamed from: w */
    public final boolean m18878w() {
        if (!m18879x() || this.f39915v) {
            return true;
        }
        C9641g1 c9641g1M18877v = m18877v();
        return (c9641g1M18877v == null || (c9641g1M18877v.f39796a & 4) == 0) ? false : true;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m18879x() {
        C9641g1 c9641g1M18877v;
        return (this.f39892O || this.f39917x || this.f39915v || (c9641g1M18877v = m18877v()) == null || (c9641g1M18877v.f39796a & 8) != 0) ? false : true;
    }

    /* JADX INFO: renamed from: y */
    public final void m18880y(ArrayList arrayList) {
        C9963a c9963a = this.f39899f;
        C9965b c9965b = this.f39889L;
        C9963a c9963a2 = c9965b.f40821b;
        try {
            c9965b.f40821b = c9963a;
            c9963a.f40818a.m19263g(C9987u.f40866c);
            if (arrayList.size() <= 0) {
                c9965b.f40821b.f40818a.m19263g(C9976j.f40851c);
                c9965b.f40825f = 0;
                c9965b.f40821b = c9963a2;
            } else {
                Pair pair = (Pair) arrayList.get(0);
                AbstractC9673r0 abstractC9673r0 = (AbstractC9673r0) pair.f28131a;
                abstractC9673r0.getClass();
                throw null;
            }
        } catch (Throwable th2) {
            c9965b.f40821b = c9963a2;
            throw th2;
        }
    }

    /* JADX INFO: renamed from: z */
    public final Object m18881z() {
        if (!this.f39892O) {
            Object objM18891h = this.f39883F.m18891h();
            if (!this.f39917x || (objM18891h instanceof C9657m)) {
                return objM18891h;
            }
        } else if (this.f39910q) {
            C9629d.m18778s("A call to createNode(), emitNode() or useNode() expected");
            throw null;
        }
        return C9654l.f39858a;
    }
}
