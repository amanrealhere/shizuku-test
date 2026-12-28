package com.google.protobuf;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.logging.Logger;
import net.zetetic.database.sqlcipher.SQLiteDatabase;

/* JADX INFO: renamed from: com.google.protobuf.a4 */
/* JADX INFO: loaded from: classes.dex */
public final class C1757a4 extends AbstractC1902m4 {

    /* JADX INFO: renamed from: H */
    public final C1757a4[] f7401H;

    /* JADX INFO: renamed from: L */
    public final C1818f4[] f7402L;

    /* JADX INFO: renamed from: M */
    public final C1878k4[] f7403M;

    /* JADX INFO: renamed from: Q */
    public final C1878k4[] f7404Q;

    /* JADX INFO: renamed from: V1 */
    public final int[] f7405V1;

    /* JADX INFO: renamed from: X */
    public final C1878k4[] f7406X;

    /* JADX INFO: renamed from: Y */
    public final C1926o4[] f7407Y;

    /* JADX INFO: renamed from: Z */
    public final int f7408Z;

    /* JADX INFO: renamed from: c */
    public final C1802e0 f7409c;

    /* JADX INFO: renamed from: d */
    public volatile C1972s2 f7410d;

    /* JADX INFO: renamed from: e */
    public final String f7411e;

    /* JADX INFO: renamed from: f */
    public final C1890l4 f7412f;

    /* JADX INFO: renamed from: h2 */
    public final int[] f7413h2;

    /* JADX INFO: renamed from: s */
    public final C1757a4 f7414s;

    public C1757a4(C1802e0 c1802e0, C1890l4 c1890l4, C1757a4 c1757a4) throws C1794d4 {
        if (c1757a4 == null) {
            this.f7817a = c1890l4;
        } else {
            this.f7817a = c1757a4;
        }
        this.f7409c = c1802e0;
        this.f7411e = AbstractC1950q4.m4488a(c1890l4, c1757a4, c1802e0.m3997N());
        this.f7412f = c1890l4;
        this.f7414s = c1757a4;
        this.f7407Y = c1802e0.f7529M.size() > 0 ? new C1926o4[c1802e0.f7529M.size()] : AbstractC1950q4.f7995g;
        int i11 = 0;
        for (int i12 = 0; i12 < c1802e0.f7529M.size(); i12++) {
            this.f7407Y[i12] = new C1926o4((C1781c3) c1802e0.f7529M.get(i12), c1890l4, this, i12);
        }
        this.f7401H = c1802e0.f7538s.size() > 0 ? new C1757a4[c1802e0.f7538s.size()] : AbstractC1950q4.f7991c;
        for (int i13 = 0; i13 < c1802e0.f7538s.size(); i13++) {
            this.f7401H[i13] = new C1757a4((C1802e0) c1802e0.f7538s.get(i13), c1890l4, this);
        }
        this.f7402L = c1802e0.f7527H.size() > 0 ? new C1818f4[c1802e0.f7527H.size()] : AbstractC1950q4.f7993e;
        for (int i14 = 0; i14 < c1802e0.f7527H.size(); i14++) {
            this.f7402L[i14] = new C1818f4((C1886l0) c1802e0.f7527H.get(i14), c1890l4, this);
        }
        this.f7403M = c1802e0.f7536e.size() > 0 ? new C1878k4[c1802e0.f7536e.size()] : AbstractC1950q4.f7992d;
        for (int i15 = 0; i15 < c1802e0.f7536e.size(); i15++) {
            this.f7403M[i15] = new C1878k4((C2007v1) c1802e0.f7536e.get(i15), c1890l4, this, i15, false);
        }
        this.f7404Q = c1802e0.f7536e.size() > 0 ? (C1878k4[]) this.f7403M.clone() : AbstractC1950q4.f7992d;
        this.f7406X = c1802e0.f7537f.size() > 0 ? new C1878k4[c1802e0.f7537f.size()] : AbstractC1950q4.f7992d;
        for (int i16 = 0; i16 < c1802e0.f7537f.size(); i16++) {
            this.f7406X[i16] = new C1878k4((C2007v1) c1802e0.f7537f.get(i16), c1890l4, this, i16, true);
        }
        for (int i17 = 0; i17 < c1802e0.f7529M.size(); i17++) {
            C1926o4 c1926o4 = this.f7407Y[i17];
            c1926o4.f7893L = new C1878k4[c1926o4.f7892H];
            c1926o4.f7892H = 0;
        }
        for (int i18 = 0; i18 < c1802e0.f7536e.size(); i18++) {
            C1878k4 c1878k4 = this.f7403M[i18];
            C1926o4 c1926o5 = c1878k4.f7730X;
            if (c1926o5 != null) {
                C1878k4[] c1878k4Arr = c1926o5.f7893L;
                int i19 = c1926o5.f7892H;
                c1926o5.f7892H = i19 + 1;
                c1878k4Arr[i19] = c1878k4;
            }
        }
        int i21 = 0;
        for (C1926o4 c1926o6 : this.f7407Y) {
            C1878k4[] c1878k4Arr2 = c1926o6.f7893L;
            if (c1878k4Arr2.length == 1 && c1878k4Arr2[0].f7726H) {
                i21++;
            } else if (i21 > 0) {
                throw new C1794d4(this, "Synthetic oneofs must come last.");
            }
        }
        this.f7408Z = this.f7407Y.length - i21;
        c1890l4.f7788M.m584f(this);
        if (c1802e0.f7528L.size() <= 0) {
            int[] iArr = AbstractC1950q4.f7990b;
            this.f7405V1 = iArr;
            this.f7413h2 = iArr;
            return;
        }
        this.f7405V1 = new int[c1802e0.f7528L.size()];
        this.f7413h2 = new int[c1802e0.f7528L.size()];
        for (C1753a0 c1753a0 : c1802e0.f7528L) {
            this.f7405V1[i11] = c1753a0.f7394d;
            this.f7413h2[i11] = c1753a0.f7395e;
            i11++;
        }
        Arrays.sort(this.f7405V1);
        Arrays.sort(this.f7413h2);
    }

    @Override // com.google.protobuf.AbstractC1902m4
    /* JADX INFO: renamed from: c */
    public final C1890l4 mo3898c() {
        return this.f7412f;
    }

    @Override // com.google.protobuf.AbstractC1902m4
    /* JADX INFO: renamed from: d */
    public final String mo3899d() {
        return this.f7411e;
    }

    @Override // com.google.protobuf.AbstractC1902m4
    /* JADX INFO: renamed from: e */
    public final String mo3900e() {
        return this.f7409c.m3997N();
    }

    @Override // com.google.protobuf.AbstractC1902m4
    /* JADX INFO: renamed from: i */
    public final AbstractC1777c mo3901i() {
        return this.f7409c;
    }

    /* JADX INFO: renamed from: k */
    public final void m3902k() throws C1794d4 {
        for (C1757a4 c1757a4 : this.f7401H) {
            c1757a4.m3902k();
        }
        for (C1878k4 c1878k4 : this.f7403M) {
            C1878k4.m4194k(c1878k4);
        }
        C1878k4[] c1878k4Arr = this.f7404Q;
        Arrays.sort(c1878k4Arr);
        int i11 = 0;
        while (true) {
            int i12 = i11 + 1;
            if (i12 >= c1878k4Arr.length) {
                for (C1878k4 c1878k5 : this.f7406X) {
                    C1878k4.m4194k(c1878k5);
                }
                return;
            }
            C1878k4 c1878k6 = c1878k4Arr[i11];
            C1878k4 c1878k7 = c1878k4Arr[i12];
            if (c1878k6.f7734d.f8154e == c1878k7.f7734d.f8154e) {
                throw new C1794d4(c1878k7, "Field number " + c1878k7.f7734d.f8154e + " has already been used in \"" + c1878k7.f7728M.f7411e + "\" by field \"" + c1878k6.f7734d.m4683Q() + "\".");
            }
            i11 = i12;
        }
    }

    /* JADX INFO: renamed from: l */
    public final C1878k4 m3903l(String str) {
        AbstractC1902m4 abstractC1902m4M585h = this.f7412f.f7788M.m585h(this.f7411e + '.' + str, EnumC1782c4.ALL_SYMBOLS);
        if (abstractC1902m4M585h instanceof C1878k4) {
            return (C1878k4) abstractC1902m4M585h;
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public final C1878k4 m3904m(int i11) {
        C1878k4[] c1878k4Arr = this.f7404Q;
        int length = c1878k4Arr.length;
        EnumC2004ua[] enumC2004uaArr = C1878k4.f7725V1;
        Logger logger = AbstractC1950q4.f7989a;
        int i12 = length - 1;
        int i13 = 0;
        while (i13 <= i12) {
            int i14 = (i13 + i12) / 2;
            C1878k4 c1878k4 = c1878k4Arr[i14];
            int i15 = c1878k4.f7734d.f8154e;
            if (i11 < i15) {
                i12 = i14 - 1;
            } else {
                if (i11 <= i15) {
                    return c1878k4;
                }
                i13 = i14 + 1;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    public final List m3905n() {
        return Collections.unmodifiableList(Arrays.asList(this.f7403M));
    }

    /* JADX INFO: renamed from: o */
    public final List m3906o() {
        return Collections.unmodifiableList(Arrays.asList(this.f7401H));
    }

    /* JADX INFO: renamed from: p */
    public final List m3907p() {
        return Collections.unmodifiableList(Arrays.asList(this.f7407Y));
    }

    /* JADX INFO: renamed from: q */
    public final C1972s2 m3908q() {
        if (this.f7410d == null) {
            C1972s2 c1972s2M3998O = this.f7409c.m3998O();
            if (c1972s2M3998O.m4602S()) {
                C1960r2 c1960r2M4605V = c1972s2M3998O.mo3883d();
                c1960r2M4605V.f8038f &= -33;
                c1960r2M4605V.f8035X = null;
                C1859i9 c1859i9 = c1960r2M4605V.f8036Y;
                if (c1859i9 != null) {
                    c1859i9.f7661b = null;
                    c1960r2M4605V.f8036Y = null;
                }
                c1960r2M4605V.m4634Z();
                c1972s2M3998O = c1960r2M4605V.mo3894t();
                if (!c1972s2M3998O.mo3882b()) {
                    throw AbstractC1752a.m3854N(c1972s2M3998O);
                }
            }
            synchronized (this) {
                try {
                    if (this.f7410d == null) {
                        this.f7410d = c1972s2M3998O;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f7410d;
    }

    /* JADX INFO: renamed from: r */
    public final void m3909r() {
        m4306h(this.f7409c.m3998O().m4599P());
        for (C1757a4 c1757a4 : this.f7401H) {
            c1757a4.m3909r();
        }
        for (C1818f4 c1818f4 : this.f7402L) {
            C1818f4.m4032k(c1818f4);
        }
        for (C1926o4 c1926o4 : this.f7407Y) {
            c1926o4.m4306h(c1926o4.f7895d.m3961O().m4029P());
        }
        for (C1878k4 c1878k4 : this.f7403M) {
            c1878k4.m4306h(c1878k4.f7734d.m4684R().m4113Q());
        }
        for (C1878k4 c1878k5 : this.f7406X) {
            c1878k5.m4306h(c1878k5.f7734d.m4684R().m4113Q());
        }
    }

    public C1757a4(String str) {
        String strSubstring;
        String strSubstring2;
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf != -1) {
            strSubstring2 = str.substring(iLastIndexOf + 1);
            strSubstring = str.substring(0, iLastIndexOf);
        } else {
            strSubstring = "";
            strSubstring2 = str;
        }
        C2029x c2029xM4000Q = C1802e0.f7525V1.mo3883d();
        strSubstring2.getClass();
        c2029xM4000Q.f8205f = strSubstring2;
        c2029xM4000Q.f8204e |= 1;
        c2029xM4000Q.m4634Z();
        C2053z c2053zM3880Q = C1753a0.f7391H.mo3883d();
        c2053zM3880Q.f8328f = 1;
        c2053zM3880Q.f8327e |= 1;
        c2053zM3880Q.m4634Z();
        c2053zM3880Q.f8329s = SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING;
        c2053zM3880Q.f8327e |= 2;
        c2053zM3880Q.m4634Z();
        C1753a0 c1753a0M4766c0 = c2053zM3880Q.mo3894t();
        if (c1753a0M4766c0.mo3882b()) {
            c2029xM4000Q.m4727d0();
            c2029xM4000Q.f8199Q.add(c1753a0M4766c0);
            c2029xM4000Q.m4634Z();
            C1802e0 c1802e0M4726c0 = c2029xM4000Q.mo3894t();
            if (c1802e0M4726c0.mo3882b()) {
                this.f7409c = c1802e0M4726c0;
                this.f7411e = str;
                this.f7414s = null;
                this.f7401H = AbstractC1950q4.f7991c;
                this.f7402L = AbstractC1950q4.f7993e;
                C1878k4[] c1878k4Arr = AbstractC1950q4.f7992d;
                this.f7403M = c1878k4Arr;
                this.f7404Q = c1878k4Arr;
                this.f7406X = c1878k4Arr;
                this.f7407Y = AbstractC1950q4.f7995g;
                this.f7408Z = 0;
                C1890l4 c1890l4 = new C1890l4(strSubstring, this);
                this.f7412f = c1890l4;
                this.f7817a = c1890l4;
                this.f7405V1 = new int[]{1};
                this.f7413h2 = new int[]{SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING};
                return;
            }
            throw AbstractC1752a.m3854N(c1802e0M4726c0);
        }
        throw AbstractC1752a.m3854N(c1753a0M4766c0);
    }
}
