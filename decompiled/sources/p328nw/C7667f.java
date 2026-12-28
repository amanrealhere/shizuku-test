package p328nw;

import bz.C1234h;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7325h0;
import mu.AbstractC7329l;
import p202hx.C5495f;
import p202hx.C5500k;
import p202hx.C5506q;
import p251jx.C6225r;
import p251jx.C6231x;
import p251jx.EnumC6217j;
import p359ow.EnumC8053b;
import p432rv.InterfaceC9197f0;
import p511vw.C10843t;
import p532wv.C11524b;
import pw.C8303f0;
import pw.C8315k;
import rw.C9243e;
import tw.C9898f;
import tw.C9900h;

/* JADX INFO: renamed from: nw.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C7667f {

    /* JADX INFO: renamed from: b */
    public static final Set f32117b = AbstractC7325h0.m15659g(EnumC8053b.CLASS);

    /* JADX INFO: renamed from: c */
    public static final Set f32118c = AbstractC7329l.m15683Q(new EnumC8053b[]{EnumC8053b.FILE_FACADE, EnumC8053b.MULTIFILE_CLASS_PART});

    /* JADX INFO: renamed from: d */
    public static final C9243e f32119d;

    /* JADX INFO: renamed from: e */
    public static final C9243e f32120e;

    /* JADX INFO: renamed from: a */
    public C5500k f32121a;

    static {
        new C9243e(new int[]{1, 1, 2}, false);
        f32119d = new C9243e(new int[]{1, 1, 11}, false);
        f32120e = new C9243e(new int[]{1, 1, 13}, false);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    /* JADX INFO: renamed from: a */
    public final C6225r m16197a(InterfaceC9197f0 interfaceC9197f0, C11524b kotlinClass) {
        Pair pairM19137h;
        AbstractC6405j.m14278f(kotlinClass, "kotlinClass");
        C1234h c1234h = kotlinClass.f44557b;
        String[] strArr = (String[]) c1234h.f5165e;
        if (strArr == null) {
            strArr = (String[]) c1234h.f5166f;
        }
        if (strArr != null) {
            if (!f32118c.contains((EnumC8053b) c1234h.f5163c)) {
                strArr = null;
            }
        } else {
            strArr = null;
        }
        if (strArr != null) {
            C9243e c9243e = (C9243e) c1234h.f5164d;
            String[] strArr2 = (String[]) c1234h.f5167g;
            if (strArr2 != null) {
                try {
                    try {
                        pairM19137h = C9900h.m19137h(strArr, strArr2);
                    } catch (C10843t e2) {
                        throw new IllegalStateException("Could not read data from " + kotlinClass.m20733a(), e2);
                    }
                } catch (Throwable th2) {
                    m16199c().f25283c.getClass();
                    if (c9243e.m18488b(m16201e())) {
                        throw th2;
                    }
                    pairM19137h = null;
                }
                if (pairM19137h != null) {
                    C9898f c9898f = (C9898f) pairM19137h.f28131a;
                    C8303f0 c8303f0 = (C8303f0) pairM19137h.f28132b;
                    m16200d(kotlinClass);
                    C7669h c7669h = new C7669h(kotlinClass, c8303f0, c9898f, m16202f(kotlinClass), m16198b(kotlinClass));
                    return new C6225r(interfaceC9197f0, c8303f0, c9898f, c9243e, c7669h, m16199c(), "scope for " + c7669h + " in " + interfaceC9197f0, C7666e.f32116a);
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final EnumC6217j m16198b(C11524b c11524b) {
        m16199c().f25283c.getClass();
        int i11 = c11524b.f44557b.f5162b;
        return ((i11 & 16) == 0 || (i11 & 32) != 0) ? EnumC6217j.STABLE : EnumC6217j.UNSTABLE;
    }

    /* JADX INFO: renamed from: c */
    public final C5500k m16199c() {
        C5500k c5500k = this.f32121a;
        if (c5500k != null) {
            return c5500k;
        }
        AbstractC6405j.m14283k("components");
        throw null;
    }

    /* JADX INFO: renamed from: d */
    public final C5506q m16200d(C11524b c11524b) {
        m16199c().f25283c.getClass();
        if (((C9243e) c11524b.f44557b.f5164d).m18488b(m16201e())) {
            return null;
        }
        C9243e c9243e = (C9243e) c11524b.f44557b.f5164d;
        C9243e c9243e2 = C9243e.f38160g;
        C9243e c9243eM16201e = m16201e();
        C9243e c9243eM16201e2 = m16201e();
        boolean z9 = c9243e.f38162f;
        c9243eM16201e2.getClass();
        C9243e c9243e3 = z9 ? c9243e2 : C9243e.f38161h;
        int i11 = c9243e3.f38113b;
        int i12 = c9243eM16201e2.f38113b;
        if (i11 <= i12 && (i11 < i12 || c9243e3.f38114c <= c9243eM16201e2.f38114c)) {
            c9243e3 = c9243eM16201e2;
        }
        return new C5506q(c9243e, c9243e2, c9243eM16201e, c9243e3, c11524b.m20733a());
    }

    /* JADX INFO: renamed from: e */
    public final C9243e m16201e() {
        m16199c().f25283c.getClass();
        return C9243e.f38160g;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m16202f(C11524b c11524b) {
        m16199c().f25283c.getClass();
        m16199c().f25283c.getClass();
        C1234h c1234h = c11524b.f44557b;
        return (c1234h.f5162b & 2) != 0 && ((C9243e) c1234h.f5164d).equals(f32119d);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e  */
    /* JADX INFO: renamed from: g */
    public final C5495f m16203g(C11524b c11524b) {
        Pair pairM19135f;
        C1234h c1234h = c11524b.f44557b;
        String[] strArr = (String[]) c1234h.f5165e;
        if (strArr == null) {
            strArr = (String[]) c1234h.f5166f;
        }
        if (strArr != null) {
            if (!f32117b.contains((EnumC8053b) c1234h.f5163c)) {
                strArr = null;
            }
        } else {
            strArr = null;
        }
        if (strArr != null) {
            C9243e c9243e = (C9243e) c1234h.f5164d;
            String[] strArr2 = (String[]) c1234h.f5167g;
            try {
                if (strArr2 != null) {
                    try {
                        pairM19135f = C9900h.m19135f(strArr, strArr2);
                        if (pairM19135f != null) {
                            C9898f c9898f = (C9898f) pairM19135f.f28131a;
                            C8315k c8315k = (C8315k) pairM19135f.f28132b;
                            m16200d(c11524b);
                            return new C5495f(c9898f, c8315k, c9243e, new C7678q(c11524b, new C6231x(m16202f(c11524b)), m16198b(c11524b)));
                        }
                    } catch (C10843t e2) {
                        throw new IllegalStateException("Could not read data from " + c11524b.m20733a(), e2);
                    }
                }
            } catch (Throwable th2) {
                m16199c().f25283c.getClass();
                if (c9243e.m18488b(m16201e())) {
                    throw th2;
                }
                pairM19135f = null;
            }
        }
        return null;
    }
}
