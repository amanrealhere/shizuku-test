package p430rr;

import ac.C0218d;
import ac.C0222h;
import android.content.res.Resources;
import com.google.protobuf.EnumC1814f0;
import io.grpc.Metadata;
import java.util.Arrays;
import java.util.Locale;
import md.AbstractC7248c;
import p009a8.C0175j;
import p172g9.AbstractC5116s;
import p403qr.C8668t1;
import p474u9.AbstractC10164j9;
import p474u9.AbstractC10255s5;
import p474u9.C10076b9;
import p474u9.C10108e8;
import p474u9.C10119f8;
import p474u9.C10142h9;
import p474u9.C10186l9;
import p474u9.C10205n6;
import p474u9.EnumC10194m6;
import p499v8.C10725d;
import p504vm.C10762a;
import p522w9.C11045f0;
import p522w9.C11342uf;
import p522w9.C11379wg;
import p522w9.EnumC11095hc;
import p545x9.AbstractC11860r2;
import p545x9.AbstractC11880sa;
import p545x9.C11795l9;
import p545x9.C11796la;
import p545x9.C11856qa;
import p545x9.C11904ua;
import p545x9.EnumC11769j7;
import p578y9.AbstractC12400fe;
import p578y9.AbstractC12546o;
import p578y9.C12472jf;
import p578y9.C12491kg;
import p578y9.C12672v;
import p578y9.EnumC12684vb;
import p603z3.C12986d;
import p603z3.C12987e;
import t00.C9699a;

/* JADX INFO: renamed from: rr.a */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC8972a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37294a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f37295b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f37296c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f37297d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f37298e;

    public /* synthetic */ RunnableC8972a(Object obj, Object obj2, Enum r5, String str, int i11) {
        this.f37294a = i11;
        this.f37295b = obj;
        this.f37296c = obj2;
        this.f37297d = r5;
        this.f37298e = str;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0028  */
    /* JADX INFO: renamed from: a */
    private final void m18254a() {
        String str;
        C11904ua c11904ua;
        C11796la c11796la = (C11796la) this.f37295b;
        C9699a c9699a = (C9699a) this.f37296c;
        EnumC11769j7 enumC11769j7 = (EnumC11769j7) this.f37297d;
        String str2 = (String) this.f37298e;
        C10725d c10725d = (C10725d) c9699a.f40026b;
        c10725d.f42840c = enumC11769j7;
        C11795l9 c11795l9 = (C11795l9) c10725d.f42839b;
        if (c11795l9 != null) {
            str = c11795l9.f45362d;
            int i11 = AbstractC11860r2.f45440a;
            if (str == null || str.isEmpty()) {
                str = "NA";
            }
        } else {
            str = "NA";
        }
        C10108e8 c10108e8 = new C10108e8();
        c10108e8.f41159a = c11796la.f45372a;
        c10108e8.f41160b = c11796la.f45373b;
        synchronized (C11796la.class) {
            c11904ua = C11796la.f45370j;
            if (c11904ua == null) {
                C12986d c12986d = new C12986d(new C12987e(Resources.getSystem().getConfiguration().getLocales()));
                Object[] objArrCopyOf = new Object[4];
                int i12 = 0;
                int i13 = 0;
                while (i12 < c12986d.f47997a.f47998a.size()) {
                    Locale locale = c12986d.f47997a.f47998a.get(i12);
                    C0175j c0175j = AbstractC7248c.f30710a;
                    String languageTag = locale.toLanguageTag();
                    languageTag.getClass();
                    int i14 = i13 + 1;
                    int length = objArrCopyOf.length;
                    if (length < i14) {
                        int i15 = length + (length >> 1) + 1;
                        if (i15 < i14) {
                            int iHighestOneBit = Integer.highestOneBit(i13);
                            i15 = iHighestOneBit + iHighestOneBit;
                        }
                        if (i15 < 0) {
                            i15 = EnumC1814f0.EDITION_MAX_VALUE;
                        }
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, i15);
                    }
                    objArrCopyOf[i13] = languageTag;
                    i12++;
                    i13 = i14;
                }
                C11856qa c11856qa = AbstractC11880sa.f45453b;
                c11904ua = i13 == 0 ? C11904ua.f45467e : new C11904ua(i13, objArrCopyOf);
                C11796la.f45370j = c11904ua;
            }
        }
        c10108e8.f41169k = c11904ua;
        c10108e8.f41165g = Boolean.TRUE;
        c10108e8.f41162d = str;
        c10108e8.f41161c = str2;
        c10108e8.f41163e = c11796la.f45377f.m3461f() ? (String) c11796la.f45377f.m3459d() : c11796la.f45375d.m15612a();
        c10108e8.f41167i = 10;
        c10108e8.f41168j = Integer.valueOf(c11796la.f45379h);
        c9699a.f40027c = c10108e8;
        c11796la.f45374c.mo21083a(c9699a);
    }

    /* JADX WARN: Code duplicated, block: B:78:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:9:0x0037  */
    @Override // java.lang.Runnable
    public final void run() {
        String str;
        C10186l9 c10186l9;
        String str2;
        C11045f0 c11045f0M518g;
        String str3;
        C12672v c12672vM22076l;
        int i11 = 0;
        switch (this.f37294a) {
            case 0:
                ((AbstractC8979b) this.f37298e).m18257b((C8668t1) this.f37295b, (EnumC9131x) this.f37296c, (Metadata) this.f37297d);
                return;
            case 1:
                ((C9092r0) this.f37298e).f37699a.mo15556g((C8668t1) this.f37295b, (EnumC9131x) this.f37296c, (Metadata) this.f37297d);
                return;
            case 2:
                C9038j2 c9038j2 = (C9038j2) this.f37298e;
                c9038j2.f37528z = true;
                c9038j2.f37523u.mo15556g((C8668t1) this.f37295b, (EnumC9131x) this.f37296c, (Metadata) this.f37297d);
                return;
            case 3:
                synchronized (((C9048k5) this.f37298e)) {
                    try {
                        if (((C9034i5) this.f37295b).f37485b != 0) {
                            return;
                        }
                        ((C9048k5) this.f37298e).f37568a.remove((InterfaceC9041j5) this.f37296c);
                        if (((C9048k5) this.f37298e).f37568a.isEmpty()) {
                            ((C9048k5) this.f37298e).f37570c.shutdown();
                            ((C9048k5) this.f37298e).f37570c = null;
                        }
                        ((InterfaceC9041j5) this.f37296c).mo15596e(this.f37297d);
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            case 4:
                C10076b9 c10076b9 = (C10076b9) this.f37295b;
                C9699a c9699a = (C9699a) this.f37296c;
                EnumC10194m6 enumC10194m6 = (EnumC10194m6) this.f37297d;
                String str4 = (String) this.f37298e;
                c10076b9.getClass();
                C10205n6 c10205n6 = (C10205n6) c9699a.f40026b;
                c10205n6.f41257b = enumC10194m6;
                C10119f8 c10119f8 = (C10119f8) c10205n6.f41256a;
                if (c10119f8 != null) {
                    str = c10119f8.f41178d;
                    int i12 = AbstractC10255s5.f41307a;
                    if (str == null || str.isEmpty()) {
                        str = "NA";
                    }
                } else {
                    str = "NA";
                }
                C10108e8 c10108e8 = new C10108e8();
                c10108e8.f41159a = c10076b9.f41122a;
                c10108e8.f41160b = c10076b9.f41123b;
                synchronized (C10076b9.class) {
                    c10186l9 = C10076b9.f41120i;
                    if (c10186l9 == null) {
                        C12986d c12986d = new C12986d(new C12987e(Resources.getSystem().getConfiguration().getLocales()));
                        Object[] objArrCopyOf = new Object[4];
                        int i13 = 0;
                        while (i11 < c12986d.f47997a.f47998a.size()) {
                            Locale locale = c12986d.f47997a.f47998a.get(i11);
                            C0175j c0175j = AbstractC7248c.f30710a;
                            String languageTag = locale.toLanguageTag();
                            languageTag.getClass();
                            int i14 = i13 + 1;
                            int length = objArrCopyOf.length;
                            if (length < i14) {
                                int i15 = length + (length >> 1) + 1;
                                if (i15 < i14) {
                                    int iHighestOneBit = Integer.highestOneBit(i13);
                                    i15 = iHighestOneBit + iHighestOneBit;
                                }
                                if (i15 < 0) {
                                    i15 = Integer.MAX_VALUE;
                                }
                                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i15);
                            }
                            objArrCopyOf[i13] = languageTag;
                            i11++;
                            i13 = i14;
                        }
                        C10142h9 c10142h9 = AbstractC10164j9.f41227b;
                        c10186l9 = i13 == 0 ? C10186l9.f41242e : new C10186l9(i13, objArrCopyOf);
                        C10076b9.f41120i = c10186l9;
                    }
                }
                c10108e8.f41169k = c10186l9;
                c10108e8.f41165g = Boolean.TRUE;
                c10108e8.f41162d = str;
                c10108e8.f41161c = str4;
                c10108e8.f41163e = c10076b9.f41127f.m3461f() ? (String) c10076b9.f41127f.m3459d() : c10076b9.f41125d.m15612a();
                c10108e8.f41167i = 10;
                c10108e8.f41168j = Integer.valueOf(c10076b9.f41129h);
                c9699a.f40027c = c10108e8;
                c10076b9.f41124c.mo19326a(c9699a);
                return;
            case 5:
                C11379wg c11379wg = (C11379wg) this.f37295b;
                C0222h c0222h = (C0222h) this.f37296c;
                EnumC11095hc enumC11095hc = (EnumC11095hc) this.f37297d;
                String str5 = (String) this.f37298e;
                C10762a c10762a = (C10762a) c0222h.f677c;
                c10762a.f42935c = enumC11095hc;
                C11342uf c11342uf = (C11342uf) c10762a.f42934b;
                if (c11342uf == null || (str2 = c11342uf.f44204d) == null || str2.isEmpty()) {
                    str2 = "NA";
                } else {
                    AbstractC5116s.m12595e(str2);
                }
                C10108e8 c10108e9 = new C10108e8();
                c10108e9.f41159a = c11379wg.f44243a;
                c10108e9.f41160b = c11379wg.f44244b;
                synchronized (C11379wg.class) {
                    try {
                        c11045f0M518g = C11379wg.f44241k;
                        if (c11045f0M518g == null) {
                            C12986d c12986d2 = new C12986d(new C12987e(Resources.getSystem().getConfiguration().getLocales()));
                            C0218d c0218d = new C0218d(1);
                            while (i11 < c12986d2.f47997a.f47998a.size()) {
                                Locale locale2 = c12986d2.f47997a.f47998a.get(i11);
                                C0175j c0175j2 = AbstractC7248c.f30710a;
                                c0218d.m516e(locale2.toLanguageTag());
                                i11++;
                            }
                            c11045f0M518g = c0218d.m518g();
                            C11379wg.f44241k = c11045f0M518g;
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                c10108e9.f41169k = c11045f0M518g;
                c10108e9.f41165g = Boolean.TRUE;
                c10108e9.f41162d = str2;
                c10108e9.f41161c = str5;
                c10108e9.f41163e = c11379wg.f44248f.m3461f() ? (String) c11379wg.f44248f.m3459d() : c11379wg.f44246d.m15612a();
                c10108e9.f41167i = 10;
                c10108e9.f41168j = Integer.valueOf(c11379wg.f44250h);
                c0222h.f678d = c10108e9;
                c11379wg.f44245c.mo20552a(c0222h);
                return;
            case 6:
                m18254a();
                return;
            default:
                C12491kg c12491kg = (C12491kg) this.f37295b;
                C0222h c0222h2 = (C0222h) this.f37296c;
                EnumC12684vb enumC12684vb = (EnumC12684vb) this.f37297d;
                String str6 = (String) this.f37298e;
                C10762a c10762a2 = (C10762a) c0222h2.f677c;
                c10762a2.f42935c = enumC12684vb;
                C12472jf c12472jf = (C12472jf) c10762a2.f42934b;
                if (c12472jf != null) {
                    str3 = c12472jf.f46775d;
                    if (AbstractC12400fe.m21917b(str3)) {
                        str3 = "NA";
                    } else {
                        AbstractC5116s.m12595e(str3);
                    }
                } else {
                    str3 = "NA";
                }
                C10108e8 c10108e10 = new C10108e8();
                c10108e10.f41159a = c12491kg.f46796a;
                c10108e10.f41160b = c12491kg.f46797b;
                synchronized (C12491kg.class) {
                    c12672vM22076l = C12491kg.f46794k;
                    if (c12672vM22076l == null) {
                        C12986d c12986d3 = new C12986d(new C12987e(Resources.getSystem().getConfiguration().getLocales()));
                        Object[] objArrCopyOf2 = new Object[4];
                        int i16 = 0;
                        while (i11 < c12986d3.f47997a.f47998a.size()) {
                            Locale locale3 = c12986d3.f47997a.f47998a.get(i11);
                            C0175j c0175j3 = AbstractC7248c.f30710a;
                            String languageTag2 = locale3.toLanguageTag();
                            languageTag2.getClass();
                            int i17 = i16 + 1;
                            int length2 = objArrCopyOf2.length;
                            if (length2 < i17) {
                                int i18 = length2 + (length2 >> 1) + 1;
                                if (i18 < i17) {
                                    int iHighestOneBit2 = Integer.highestOneBit(i16);
                                    i18 = iHighestOneBit2 + iHighestOneBit2;
                                }
                                if (i18 < 0) {
                                    i18 = Integer.MAX_VALUE;
                                }
                                objArrCopyOf2 = Arrays.copyOf(objArrCopyOf2, i18);
                            }
                            objArrCopyOf2[i16] = languageTag2;
                            i11++;
                            i16 = i17;
                        }
                        c12672vM22076l = AbstractC12546o.m22076l(i16, objArrCopyOf2);
                        C12491kg.f46794k = c12672vM22076l;
                    }
                }
                c10108e10.f41169k = c12672vM22076l;
                c10108e10.f41165g = Boolean.TRUE;
                c10108e10.f41162d = str3;
                c10108e10.f41161c = str6;
                c10108e10.f41163e = c12491kg.f46801f.m3461f() ? (String) c12491kg.f46801f.m3459d() : c12491kg.f46799d.m15612a();
                c10108e10.f41167i = 10;
                c10108e10.f41168j = Integer.valueOf(c12491kg.f46803h);
                c0222h2.f678d = c10108e10;
                c12491kg.f46798c.mo21918a(c0222h2);
                return;
        }
    }

    public /* synthetic */ RunnableC8972a(Object obj, Object obj2, Object obj3, Object obj4, int i11) {
        this.f37294a = i11;
        this.f37298e = obj;
        this.f37295b = obj2;
        this.f37296c = obj3;
        this.f37297d = obj4;
    }
}
