package p271kx;

import android.graphics.Rect;
import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableString;
import android.util.SparseIntArray;
import android.view.Choreographer;
import android.view.View;
import androidx.fragment.app.C0436e0;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import androidx.room.C0645h0;
import androidx.viewpager.widget.ViewPager;
import aq.C0726b0;
import c10.C1377p1;
import com.google.protobuf.EnumC1814f0;
import gd.C5130a;
import j20.AbstractC5996a0;
import j20.AbstractC6013p;
import j20.InterfaceC6018u;
import j20.InterfaceC6019v;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManagerFactory;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import lc.C6703f;
import lu.C6866o;
import mq.C7293b;
import mu.AbstractC7325h0;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mw.C7386n;
import mw.C7388p;
import mw.C7390r;
import n20.C7462a;
import n20.C7463b;
import nu.C7660j;
import o50.InterfaceC7830l;
import p004a3.AbstractC0073a;
import p008a7.RunnableC0139k;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0921r1;
import p083d4.AbstractC3898n0;
import p083d4.C3863b1;
import p083d4.C3896m1;
import p083d4.InterfaceC3894m;
import p086d7.C3950h;
import p106dy.AbstractC4054d;
import p106dy.C4057f;
import p106dy.C4058g;
import p106dy.C4061j;
import p106dy.C4075x;
import p193hd.C5412a;
import p202hx.C5495f;
import p202hx.InterfaceC5496g;
import p203hy.C5518c;
import p234j5.C6099a;
import p250jw.C6199a;
import p250jw.C6204f;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC6978b1;
import p295lx.AbstractC6979c;
import p295lx.AbstractC7007p0;
import p295lx.AbstractC7010r;
import p295lx.AbstractC7013s0;
import p295lx.AbstractC7022x;
import p295lx.C6989g0;
import p295lx.C6993i0;
import p295lx.C7005o0;
import p295lx.C7021w0;
import p295lx.EnumC6981c1;
import p301m3.C7141d;
import p303m5.C7195z;
import p303m5.InterfaceC7184o;
import p313n2.C7460b;
import p315n4.C7472c;
import p321nd.C7539a;
import p328nw.C7667f;
import p328nw.C7679r;
import p328nw.C7680s;
import p329nx.C7691i;
import p334o2.C7783n;
import p336o4.C7812s;
import p336o4.C7813t;
import p336o4.C7814u;
import p336o4.InterfaceC7806m;
import p341ob.C7844h;
import p341ob.C7845i;
import p341ob.InterfaceC7841e;
import p341ob.InterfaceC7849m;
import p342oc.AbstractC7853a;
import p342oc.AbstractC7866n;
import p342oc.C7854b;
import p342oc.C7855c;
import p342oc.C7856d;
import p342oc.C7857e;
import p342oc.C7858f;
import p342oc.C7859g;
import p342oc.C7860h;
import p342oc.C7861i;
import p342oc.C7862j;
import p342oc.C7863k;
import p342oc.C7867o;
import p342oc.C7869q;
import p342oc.C7871s;
import p342oc.C7872t;
import p342oc.C7873u;
import p348on.C7886d;
import p359ow.C8055d;
import p367p5.C8160s0;
import p367p5.InterfaceC8166v0;
import p372pb.C8215c;
import p392qc.C8561b;
import p403qr.AbstractC8618d;
import p403qr.C8660r;
import p403qr.C8668t1;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9224s0;
import p475ub.C10353n;
import p489uw.C10469b;
import p489uw.C10473f;
import p500v9.C10736h;
import p504vm.C10762a;
import p522w9.AbstractC11099hg;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11250pg;
import p532wv.C11524b;
import p545x9.AbstractC11732g6;
import p545x9.AbstractC11828o6;
import p545x9.AbstractC11960z6;
import p564xv.AbstractC12109d;
import p578y9.AbstractC12297a1;
import p610zc.C13107k;
import p610zc.C13111o;
import p610zc.C13117u;
import rw.C9243e;

/* JADX INFO: renamed from: kx.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C6455o implements InterfaceC7184o, InterfaceC6018u, InterfaceC5496g, InterfaceC7806m, InterfaceC7849m, InterfaceC3894m {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f28241a;

    /* JADX INFO: renamed from: b */
    public Object f28242b;

    /* JADX INFO: renamed from: c */
    public Object f28243c;

    public /* synthetic */ C6455o(int i11, Object obj, Object obj2) {
        this.f28241a = i11;
        this.f28242b = obj;
        this.f28243c = obj2;
    }

    /* JADX INFO: renamed from: f */
    public static void m14340f(C6703f c6703f, AbstractC7853a abstractC7853a) {
        if (!(abstractC7853a instanceof C7855c)) {
            c6703f.m14849a(abstractC7853a);
            return;
        }
        C7854b c7854b = ((C7855c) abstractC7853a).f32724a;
        int length = c7854b.f36185b.length;
        for (int i11 = 0; i11 < length; i11++) {
            m14340f(c6703f, (AbstractC7853a) c7854b.m17672d(i11));
        }
    }

    /* JADX INFO: renamed from: j */
    public static int m14341j(AbstractC7853a abstractC7853a) {
        if (abstractC7853a instanceof C7857e) {
            return 0;
        }
        if (abstractC7853a instanceof C7871s) {
            return 2;
        }
        if (abstractC7853a instanceof C7858f) {
            return 3;
        }
        if (abstractC7853a instanceof C7862j) {
            return 4;
        }
        if (abstractC7853a instanceof C7867o) {
            return 6;
        }
        if (abstractC7853a instanceof C7861i) {
            return 16;
        }
        if (abstractC7853a instanceof C7859g) {
            return 17;
        }
        if (abstractC7853a instanceof C7872t) {
            return 23;
        }
        if (abstractC7853a instanceof C7873u) {
            return 24;
        }
        if (abstractC7853a instanceof C7860h) {
            return 25;
        }
        if (abstractC7853a instanceof C7869q) {
            return 26;
        }
        if (abstractC7853a instanceof C7855c) {
            return 28;
        }
        if (abstractC7853a instanceof C7863k) {
            return 30;
        }
        if (abstractC7853a instanceof C7856d) {
            return 31;
        }
        throw new RuntimeException("Shouldn't happen");
    }

    /* JADX INFO: renamed from: m */
    public static C6993i0 m14342m(List list) {
        return list.isEmpty() ? C6993i0.f30075c : new C6993i0(list);
    }

    /* JADX INFO: renamed from: v */
    public static int m14343v(int i11, int i12) {
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < i11; i15++) {
            i13++;
            if (i13 == i12) {
                i14++;
                i13 = 0;
            } else if (i13 > i12) {
                i14++;
                i13 = 1;
            }
        }
        return i13 + 1 > i12 ? i14 + 1 : i14;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:47:0x0127  */
    /* JADX WARN: Code duplicated, block: B:71:0x01af  */
    /* JADX INFO: renamed from: A */
    public C7660j m14344A(C7021w0 c7021w0, List list, C6199a c6199a) {
        AbstractC6978b1 abstractC6978b1M15156r;
        C7660j c7660j = new C7660j();
        Iterator it = list.iterator();
        if (it.hasNext()) {
            AbstractC7022x abstractC7022x = (AbstractC7022x) it.next();
            InterfaceC9203i interfaceC9203iMo13435f = abstractC7022x.mo15168i0().mo13435f();
            if (interfaceC9203iMo13435f instanceof InterfaceC9196f) {
                Set set = c6199a.f27546e;
                AbstractC6978b1 abstractC6978b1Mo15131s0 = abstractC7022x.mo15131s0();
                if (abstractC6978b1Mo15131s0 instanceof AbstractC7010r) {
                    AbstractC7010r abstractC7010r = (AbstractC7010r) abstractC6978b1Mo15131s0;
                    AbstractC6977b0 abstractC6977b0M15156r = abstractC7010r.f30101b;
                    if (!abstractC6977b0M15156r.mo15168i0().getParameters().isEmpty() && abstractC6977b0M15156r.mo15168i0().mo13435f() != null) {
                        List<InterfaceC9224s0> parameters = abstractC6977b0M15156r.mo15168i0().getParameters();
                        AbstractC6405j.m14277e(parameters, "getParameters(...)");
                        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(parameters, 10));
                        for (InterfaceC9224s0 interfaceC9224s0 : parameters) {
                            AbstractC7007p0 c6989g0 = (AbstractC7007p0) AbstractC7332o.m15723K(interfaceC9224s0.getIndex(), abstractC7022x.mo15166R());
                            boolean z9 = set != null && set.contains(interfaceC9224s0);
                            if (c6989g0 == null || z9) {
                                c6989g0 = new C6989g0(interfaceC9224s0);
                            } else {
                                AbstractC7013s0 abstractC7013s0M15220f = c7021w0.m15220f();
                                AbstractC7022x abstractC7022xMo15190b = c6989g0.mo15190b();
                                AbstractC6405j.m14277e(abstractC7022xMo15190b, "getType(...)");
                                if (abstractC7013s0M15220f.mo14011d(abstractC7022xMo15190b) == null) {
                                    c6989g0 = new C6989g0(interfaceC9224s0);
                                }
                            }
                            arrayList.add(c6989g0);
                        }
                        abstractC6977b0M15156r = AbstractC6979c.m15156r(abstractC6977b0M15156r, arrayList, null, 2);
                    }
                    AbstractC6977b0 abstractC6977b0M15156r2 = abstractC7010r.f30102c;
                    if (!abstractC6977b0M15156r2.mo15168i0().getParameters().isEmpty() && abstractC6977b0M15156r2.mo15168i0().mo13435f() != null) {
                        List<InterfaceC9224s0> parameters2 = abstractC6977b0M15156r2.mo15168i0().getParameters();
                        AbstractC6405j.m14277e(parameters2, "getParameters(...)");
                        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(parameters2, 10));
                        for (InterfaceC9224s0 interfaceC9224s1 : parameters2) {
                            AbstractC7007p0 c6989g1 = (AbstractC7007p0) AbstractC7332o.m15723K(interfaceC9224s1.getIndex(), abstractC7022x.mo15166R());
                            boolean z11 = set != null && set.contains(interfaceC9224s1);
                            if (c6989g1 == null || z11) {
                                c6989g1 = new C6989g0(interfaceC9224s1);
                            } else {
                                AbstractC7013s0 abstractC7013s0M15220f2 = c7021w0.m15220f();
                                AbstractC7022x abstractC7022xMo15190b2 = c6989g1.mo15190b();
                                AbstractC6405j.m14277e(abstractC7022xMo15190b2, "getType(...)");
                                if (abstractC7013s0M15220f2.mo14011d(abstractC7022xMo15190b2) == null) {
                                    c6989g1 = new C6989g0(interfaceC9224s1);
                                }
                            }
                            arrayList2.add(c6989g1);
                        }
                        abstractC6977b0M15156r2 = AbstractC6979c.m15156r(abstractC6977b0M15156r2, arrayList2, null, 2);
                    }
                    abstractC6978b1M15156r = AbstractC6979c.m15144f(abstractC6977b0M15156r, abstractC6977b0M15156r2);
                } else {
                    if (!(abstractC6978b1Mo15131s0 instanceof AbstractC6977b0)) {
                        throw new C0436e0(7);
                    }
                    AbstractC6977b0 abstractC6977b0 = (AbstractC6977b0) abstractC6978b1Mo15131s0;
                    if (abstractC6977b0.mo15168i0().getParameters().isEmpty() || abstractC6977b0.mo15168i0().mo13435f() == null) {
                        abstractC6978b1M15156r = abstractC6977b0;
                    } else {
                        List<InterfaceC9224s0> parameters3 = abstractC6977b0.mo15168i0().getParameters();
                        AbstractC6405j.m14277e(parameters3, "getParameters(...)");
                        ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(parameters3, 10));
                        for (InterfaceC9224s0 interfaceC9224s2 : parameters3) {
                            AbstractC7007p0 c6989g2 = (AbstractC7007p0) AbstractC7332o.m15723K(interfaceC9224s2.getIndex(), abstractC7022x.mo15166R());
                            boolean z12 = set != null && set.contains(interfaceC9224s2);
                            if (c6989g2 == null || z12) {
                                c6989g2 = new C6989g0(interfaceC9224s2);
                            } else {
                                AbstractC7013s0 abstractC7013s0M15220f3 = c7021w0.m15220f();
                                AbstractC7022x abstractC7022xMo15190b3 = c6989g2.mo15190b();
                                AbstractC6405j.m14277e(abstractC7022xMo15190b3, "getType(...)");
                                if (abstractC7013s0M15220f3.mo14011d(abstractC7022xMo15190b3) == null) {
                                    c6989g2 = new C6989g0(interfaceC9224s2);
                                }
                            }
                            arrayList3.add(c6989g2);
                        }
                        abstractC6978b1M15156r = AbstractC6979c.m15156r(abstractC6977b0, arrayList3, null, 2);
                    }
                }
                c7660j.add(c7021w0.m15221g(AbstractC6979c.m15147i(abstractC6978b1M15156r, abstractC6978b1Mo15131s0), EnumC6981c1.OUT_VARIANCE));
            } else if (interfaceC9203iMo13435f instanceof InterfaceC9224s0) {
                Set set2 = c6199a.f27546e;
                if (set2 == null || !set2.contains(interfaceC9203iMo13435f)) {
                    List upperBounds = ((InterfaceC9224s0) interfaceC9203iMo13435f).getUpperBounds();
                    AbstractC6405j.m14277e(upperBounds, "getUpperBounds(...)");
                    c7660j.addAll(m14344A(c7021w0, upperBounds, c6199a));
                } else {
                    c7660j.add(m14360r(c6199a));
                }
            }
        }
        return AbstractC7325h0.m15653a(c7660j);
    }

    /* JADX INFO: renamed from: B */
    public void m14345B(FileInputStream fileInputStream) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, KeyManagementException {
        KeyStore keyStore = KeyStore.getInstance("JKS");
        keyStore.load(null, null);
        Iterator<? extends Certificate> it = CertificateFactory.getInstance("X.509").generateCertificates(fileInputStream).iterator();
        int i11 = 0;
        while (it.hasNext()) {
            keyStore.setCertificateEntry(String.valueOf(i11), it.next());
            i11++;
        }
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance("PKIX");
        trustManagerFactory.init(keyStore);
        sSLContext.init(null, trustManagerFactory.getTrustManagers(), null);
        this.f28242b = sSLContext.getSocketFactory();
    }

    /* JADX INFO: renamed from: C */
    public C0726b0 m14346C(C10473f name, String str) {
        AbstractC6405j.m14278f(name, "name");
        String strM19776b = name.m19776b();
        AbstractC6405j.m14277e(strM19776b, "asString(...)");
        return new C0726b0(this, new C7679r(strM19776b.concat(str)));
    }

    /* JADX WARN: Code duplicated, block: B:50:0x011a  */
    /* JADX WARN: Code duplicated, block: B:52:0x0136 A[LOOP:1: B:51:0x0134->B:52:0x0136, LOOP_END] */
    /* JADX INFO: renamed from: D */
    public void m14347D(C7855c c7855c, boolean z9) {
        long jMo16611h;
        int iNumberOfLeadingZeros;
        C8561b c8561b = (C8561b) this.f28243c;
        boolean z11 = z9 && c8561b.m17661d();
        C7854b c7854b = c7855c.f32724a;
        int length = c7854b.f36185b.length;
        if (z11) {
            c8561b.m17660c("  size: ".concat(AbstractC11828o6.m21130c(length)));
        }
        c8561b.m17669m(length);
        for (int i11 = 0; i11 < length; i11++) {
            AbstractC7853a abstractC7853a = (AbstractC7853a) c7854b.m17672d(i11);
            if (z11) {
                StringBuilder sb2 = new StringBuilder("  [");
                sb2.append(Integer.toHexString(i11));
                sb2.append("] ");
                sb2.append(m14341j(abstractC7853a) == 30 ? "null" : abstractC7853a.mo16606e() + ' ' + abstractC7853a.mo13896a());
                c8561b.m17660c(sb2.toString());
            }
            C6703f c6703f = (C6703f) this.f28242b;
            int iM14341j = m14341j(abstractC7853a);
            if (iM14341j == 0 || iM14341j == 6 || iM14341j == 2) {
                jMo16611h = ((AbstractC7866n) abstractC7853a).mo16611h();
                iNumberOfLeadingZeros = (72 - Long.numberOfLeadingZeros((jMo16611h >> 63) ^ jMo16611h)) >> 3;
                c8561b.m17665i(iM14341j | ((iNumberOfLeadingZeros - 1) << 5));
                while (iNumberOfLeadingZeros > 0) {
                    c8561b.m17665i((byte) jMo16611h);
                    jMo16611h >>= 8;
                    iNumberOfLeadingZeros--;
                }
            } else if (iM14341j == 3) {
                m14349F(iM14341j, ((AbstractC7866n) abstractC7853a).mo16611h());
            } else if (iM14341j == 4) {
                jMo16611h = ((AbstractC7866n) abstractC7853a).mo16611h();
                iNumberOfLeadingZeros = (72 - Long.numberOfLeadingZeros((jMo16611h >> 63) ^ jMo16611h)) >> 3;
                c8561b.m17665i(iM14341j | ((iNumberOfLeadingZeros - 1) << 5));
                while (iNumberOfLeadingZeros > 0) {
                    c8561b.m17665i((byte) jMo16611h);
                    jMo16611h >>= 8;
                    iNumberOfLeadingZeros--;
                }
            } else if (iM14341j == 16) {
                m14348E(iM14341j, ((long) ((C7861i) abstractC7853a).f32734a) << 32);
            } else if (iM14341j != 17) {
                switch (iM14341j) {
                    case 23:
                        m14349F(iM14341j, c6703f.f29277e.m14833l((C7872t) abstractC7853a));
                        break;
                    case 24:
                        m14349F(iM14341j, c6703f.f29278f.m14834m((C7873u) abstractC7853a));
                        break;
                    case 25:
                        m14349F(iM14341j, c6703f.f29280h.m14855l((C7860h) abstractC7853a));
                        break;
                    case 26:
                        m14349F(iM14341j, c6703f.f29281i.m14863l((C7869q) abstractC7853a));
                        break;
                    case 27:
                        throw new ClassCastException();
                    case 28:
                        c8561b.m17665i(iM14341j);
                        m14347D((C7855c) abstractC7853a, false);
                        break;
                    case 29:
                        c8561b.m17665i(iM14341j);
                        throw new ClassCastException();
                    case 30:
                        c8561b.m17665i(iM14341j);
                        break;
                    case 31:
                        c8561b.m17665i((((C7856d) abstractC7853a).f32734a << 5) | iM14341j);
                        break;
                    default:
                        throw new RuntimeException("Shouldn't happen");
                }
            } else {
                m14348E(iM14341j, ((C7859g) abstractC7853a).f32735a);
            }
        }
        if (z11) {
            c8561b.m17662e();
        }
    }

    /* JADX INFO: renamed from: E */
    public void m14348E(int i11, long j11) {
        C8561b c8561b = (C8561b) this.f28243c;
        int iNumberOfTrailingZeros = 64 - Long.numberOfTrailingZeros(j11);
        if (iNumberOfTrailingZeros == 0) {
            iNumberOfTrailingZeros = 1;
        }
        int i12 = (iNumberOfTrailingZeros + 7) >> 3;
        long j12 = j11 >> (64 - (i12 * 8));
        c8561b.m17665i(i11 | ((i12 - 1) << 5));
        while (i12 > 0) {
            c8561b.m17665i((byte) j12);
            j12 >>= 8;
            i12--;
        }
    }

    /* JADX INFO: renamed from: F */
    public void m14349F(int i11, long j11) {
        C8561b c8561b = (C8561b) this.f28243c;
        int iNumberOfLeadingZeros = 64 - Long.numberOfLeadingZeros(j11);
        if (iNumberOfLeadingZeros == 0) {
            iNumberOfLeadingZeros = 1;
        }
        int i12 = (iNumberOfLeadingZeros + 7) >> 3;
        c8561b.m17665i(i11 | ((i12 - 1) << 5));
        while (i12 > 0) {
            c8561b.m17665i((byte) j11);
            j11 >>= 8;
            i12--;
        }
    }

    @Override // p341ob.InterfaceC7849m
    /* JADX INFO: renamed from: a */
    public boolean mo14350a(C7844h c7844h, C7845i c7845i, boolean z9) {
        if (z9 && ((InterfaceC7841e) this.f28243c).mo15975f(c7845i)) {
            try {
                return AbstractC12297a1.m21835a((C10353n) this.f28242b);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
        return false;
    }

    @Override // p303m5.InterfaceC7184o
    /* JADX INFO: renamed from: b */
    public void mo568b(Preference preference) {
        ((PreferenceGroup) this.f28242b).f2597W2 = EnumC1814f0.EDITION_MAX_VALUE;
        ((C7195z) this.f28243c).onPreferenceHierarchyChange(preference);
    }

    @Override // p202hx.InterfaceC5496g
    /* JADX INFO: renamed from: c */
    public C5495f mo2245c(C10469b classId) {
        AbstractC6405j.m14278f(classId, "classId");
        C8055d c8055d = (C8055d) this.f28242b;
        C7667f c7667f = (C7667f) this.f28243c;
        c7667f.m16199c().f25283c.getClass();
        C11524b c11524bM20530a = AbstractC11250pg.m20530a(c8055d, classId, C9243e.f38160g);
        if (c11524bM20530a == null) {
            return null;
        }
        AbstractC12109d.m21542a(c11524bM20530a.f44556a).equals(classId);
        return c7667f.m16203g(c11524bM20530a);
    }

    @Override // p336o4.InterfaceC7806m
    /* JADX INFO: renamed from: d */
    public boolean mo2769d(CharSequence charSequence, int i11, int i12, C7812s c7812s) {
        if ((c7812s.f32625c & 4) > 0) {
            return true;
        }
        if (((C7814u) this.f28242b) == null) {
            this.f28242b = new C7814u(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((C7539a) this.f28243c).getClass();
        ((C7814u) this.f28242b).setSpan(new C7813t(c7812s), i11, i12, 33);
        return true;
    }

    /* JADX INFO: renamed from: e */
    public void m14351e(InterfaceC7830l interfaceC7830l) {
        ArrayList arrayList = (ArrayList) this.f28242b;
        arrayList.add(interfaceC7830l);
        String name = interfaceC7830l.getClass().getName();
        HashMap map = (HashMap) this.f28243c;
        if (!map.containsKey(name)) {
            map.put(name, new ArrayList());
        }
        ((List) map.get(name)).add(Integer.valueOf(arrayList.size() - 1));
    }

    /* JADX INFO: renamed from: g */
    public void m14352g(Exception exc) {
        C7293b c7293b = (C7293b) this.f28242b;
        if (c7293b.f30846r.compareAndSet(false, true)) {
            C8660r c8660r = c7293b.f30841m.f36305a;
            c7293b.f30850v.m4046h(true, new RunnableC0139k(exc, (AbstractC8618d) this.f28243c, (c8660r == null || !c8660r.m17825b()) ? C8668t1.m17836e(exc) : C8668t1.f36452h.m17841h("OHTTP call exceeded its deadline").m17840g(exc), c7293b, 5));
        }
    }

    @Override // p336o4.InterfaceC7806m
    public Object getResult() {
        return (C7814u) this.f28242b;
    }

    /* JADX INFO: renamed from: h */
    public C8215c m14353h() {
        if (System.getProperty("com.google.api.client.should_use_proxy") != null) {
            String[] strArr = C8215c.f34642d;
            this.f28243c = new Proxy(Proxy.Type.HTTP, new InetSocketAddress(System.getProperty("https.proxyHost"), Integer.parseInt(System.getProperty("https.proxyPort"))));
        }
        if (((Proxy) this.f28243c) == null) {
            return new C8215c(null, (SSLSocketFactory) this.f28242b);
        }
        Proxy proxy = (Proxy) this.f28243c;
        return new C8215c(new C7783n(proxy), (SSLSocketFactory) this.f28242b);
    }

    /* JADX INFO: renamed from: i */
    public void m14354i() {
        int[] iArr = (int[]) this.f28242b;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        this.f28243c = null;
    }

    @Override // j20.InterfaceC6018u
    /* JADX INFO: renamed from: k */
    public InterfaceC6019v mo538k(InterfaceC6019v interfaceC6019v) {
        C7463b c7463b = (C7463b) this.f28242b;
        C7462a c7462a = interfaceC6019v instanceof C7462a ? (C7462a) interfaceC6019v : null;
        if (c7462a != null && c7462a.f31230a == c7463b && c7462a.f31231b != null) {
            return c7462a;
        }
        AbstractC6013p abstractC6013pMo13790t = ((AbstractC6013p) this.f28243c).mo13790t((AbstractC5996a0) c7463b.f31233b.f40245b);
        C7462a c7462a2 = new C7462a();
        c7462a2.f31230a = c7463b;
        c7462a2.f31231b = abstractC6013pMo13790t;
        return c7462a2;
    }

    /* JADX INFO: renamed from: l */
    public Object m14355l(Class cls) throws C7886d {
        try {
            C13107k c13107k = new C13107k();
            String str = (String) this.f28242b;
            return str != null ? c13107k.m22571d(str, cls) : c13107k.m22569b(new C5412a(new InputStreamReader((InputStream) this.f28243c)), C5130a.get((Type) cls));
        } catch (C13111o | C13117u e2) {
            throw new C7886d(80000000, "An error occurred in the process of Json parsing.", e2);
        }
    }

    /* JADX INFO: renamed from: n */
    public void m14356n(int i11) {
        int[] iArr = (int[]) this.f28242b;
        if (iArr == null) {
            int[] iArr2 = new int[Math.max(i11, 10) + 1];
            this.f28242b = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i11 >= iArr.length) {
            int length = iArr.length;
            while (length <= i11) {
                length *= 2;
            }
            int[] iArr3 = new int[length];
            this.f28242b = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            int[] iArr4 = (int[]) this.f28242b;
            Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
        }
    }

    /* JADX INFO: renamed from: o */
    public View m14357o(int i11, int i12, int i13, int i14) {
        C1377p1 c1377p1 = (C1377p1) this.f28243c;
        InterfaceC8166v0 interfaceC8166v0 = (InterfaceC8166v0) this.f28242b;
        int iMo17147v = interfaceC8166v0.mo17147v();
        int iMo17136g = interfaceC8166v0.mo17136g();
        int i15 = i12 > i11 ? 1 : -1;
        View view = null;
        while (i11 != i12) {
            View viewMo17126J = interfaceC8166v0.mo17126J(i11);
            if (viewMo17126J != null) {
                int iMo17139k = interfaceC8166v0.mo17139k(viewMo17126J);
                int iMo17127L = interfaceC8166v0.mo17127L(viewMo17126J);
                c1377p1.f5593c = iMo17147v;
                c1377p1.f5594d = iMo17136g;
                c1377p1.f5595e = iMo17139k;
                c1377p1.f5596f = iMo17127L;
                if (i13 != 0) {
                    c1377p1.f5592b = i13;
                    if (c1377p1.m3051a()) {
                        return viewMo17126J;
                    }
                }
                if (i14 != 0) {
                    c1377p1.f5592b = i14;
                    if (c1377p1.m3051a()) {
                        view = viewMo17126J;
                    }
                }
            }
            i11 += i15;
        }
        return view;
    }

    /* JADX INFO: renamed from: p */
    public View m14358p(int i11, int i12, int i13, int i14) {
        C1377p1 c1377p1 = (C1377p1) this.f28243c;
        InterfaceC8166v0 interfaceC8166v0 = (InterfaceC8166v0) this.f28242b;
        int iMo17146t = interfaceC8166v0.mo17146t();
        int iMo17120A = interfaceC8166v0.mo17120A();
        int i15 = i12 > i11 ? 1 : -1;
        View view = null;
        while (i11 != i12) {
            View viewMo17126J = interfaceC8166v0.mo17126J(i11);
            if (viewMo17126J != null) {
                int iMo17139k = interfaceC8166v0.mo17139k(viewMo17126J);
                int iMo17127L = interfaceC8166v0.mo17127L(viewMo17126J);
                c1377p1.f5593c = iMo17146t;
                c1377p1.f5594d = iMo17120A;
                c1377p1.f5595e = iMo17139k;
                c1377p1.f5596f = iMo17127L;
                if (i13 != 0) {
                    c1377p1.f5592b = i13;
                    if (c1377p1.m3051a()) {
                        return viewMo17126J;
                    }
                }
                if (i14 != 0) {
                    c1377p1.f5592b = i14;
                    if (c1377p1.m3051a()) {
                        view = viewMo17126J;
                    }
                }
            }
            i11 += i15;
        }
        return view;
    }

    /* JADX INFO: renamed from: q */
    public void m14359q(String str, String str2, Function1 function1) {
        LinkedHashMap linkedHashMap = ((C0645h0) this.f28243c).f3181a;
        C7388p c7388p = new C7388p(this, str, str2);
        function1.invoke(c7388p);
        String internalName = (String) this.f28242b;
        ArrayList arrayList = c7388p.f31008b;
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add((String) ((Pair) it.next()).f28131a);
        }
        String ret = (String) c7388p.f31009c.f28131a;
        AbstractC6405j.m14278f(ret, "ret");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append('(');
        sb2.append(AbstractC7332o.m15727O(arrayList2, "", null, null, C7680s.f32142a, 30));
        sb2.append(')');
        if (ret.length() > 1) {
            ret = AbstractC0073a.m155g(';', "L", ret);
        }
        sb2.append(ret);
        String jvmDescriptor = sb2.toString();
        AbstractC6405j.m14278f(internalName, "internalName");
        AbstractC6405j.m14278f(jvmDescriptor, "jvmDescriptor");
        String str3 = internalName + '.' + jvmDescriptor;
        C7390r c7390r = (C7390r) c7388p.f31009c.f28132b;
        ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList3.add((C7390r) ((Pair) it2.next()).f28132b);
        }
        linkedHashMap.put(str3, new C7386n(c7390r, arrayList3, c7388p.f31007a));
    }

    /* JADX INFO: renamed from: r */
    public AbstractC6978b1 m14360r(C6199a c6199a) {
        AbstractC6978b1 abstractC6978b1M21032j;
        AbstractC6977b0 abstractC6977b0 = c6199a.f27547f;
        return (abstractC6977b0 == null || (abstractC6978b1M21032j = AbstractC11732g6.m21032j(abstractC6977b0)) == null) ? (C7691i) ((C6866o) this.f28242b).getValue() : abstractC6978b1M21032j;
    }

    @Override // p083d4.InterfaceC3894m
    /* JADX INFO: renamed from: s */
    public C3896m1 mo49s(View view, C3896m1 c3896m1) {
        ViewPager viewPager = (ViewPager) this.f28243c;
        C3896m1 c3896m1M11319e = AbstractC3898n0.m11319e(view, c3896m1);
        if (c3896m1M11319e.f20458a.mo11265k()) {
            return c3896m1M11319e;
        }
        Rect rect = (Rect) this.f28242b;
        rect.left = c3896m1M11319e.m11310b();
        rect.top = c3896m1M11319e.m11312d();
        rect.right = c3896m1M11319e.m11311c();
        rect.bottom = c3896m1M11319e.m11309a();
        int childCount = viewPager.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            C3896m1 c3896m1M11316b = AbstractC3898n0.m11316b(viewPager.getChildAt(i11), c3896m1M11319e);
            rect.left = Math.min(c3896m1M11316b.m11310b(), rect.left);
            rect.top = Math.min(c3896m1M11316b.m11312d(), rect.top);
            rect.right = Math.min(c3896m1M11316b.m11311c(), rect.right);
            rect.bottom = Math.min(c3896m1M11316b.m11309a(), rect.bottom);
        }
        C3863b1 c3863b1 = new C3863b1(c3896m1M11319e);
        c3863b1.mo11250e(C7141d.m15477b(rect.left, rect.top, rect.right, rect.bottom));
        return c3863b1.mo11247b();
    }

    /* JADX INFO: renamed from: t */
    public AbstractC7022x m14361t(InterfaceC9224s0 typeParameter, C6199a typeAttr) {
        AbstractC6405j.m14278f(typeParameter, "typeParameter");
        AbstractC6405j.m14278f(typeAttr, "typeAttr");
        return (AbstractC7022x) ((C6445e) this.f28243c).invoke(new C7005o0(typeParameter, typeAttr));
    }

    public String toString() {
        switch (this.f28241a) {
            case 29:
                if (((String) this.f28242b) == null) {
                    AbstractC11099hg.m20405b(new C6099a(10, this), false);
                }
                return (String) this.f28242b;
            default:
                return super.toString();
        }
    }

    /* JADX INFO: renamed from: u */
    public int m14362u(String str) {
        int andIncrement;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f28242b;
        AbstractC6405j.m14278f(concurrentHashMap, "<this>");
        Integer num = (Integer) concurrentHashMap.get(str);
        if (num != null) {
            return num.intValue();
        }
        synchronized (concurrentHashMap) {
            try {
                Integer num2 = (Integer) concurrentHashMap.get(str);
                if (num2 != null) {
                    andIncrement = num2.intValue();
                } else {
                    andIncrement = ((AtomicInteger) this.f28243c).getAndIncrement();
                    concurrentHashMap.putIfAbsent(str, Integer.valueOf(andIncrement));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return andIncrement;
    }

    /* JADX INFO: renamed from: w */
    public void m14363w() {
        ((SparseIntArray) this.f28242b).clear();
    }

    /* JADX INFO: renamed from: x */
    public boolean m14364x(View view) {
        C1377p1 c1377p1 = (C1377p1) this.f28243c;
        InterfaceC8166v0 interfaceC8166v0 = (InterfaceC8166v0) this.f28242b;
        int iMo17146t = interfaceC8166v0.mo17146t();
        int iMo17120A = interfaceC8166v0.mo17120A();
        int iMo17139k = interfaceC8166v0.mo17139k(view);
        int iMo17127L = interfaceC8166v0.mo17127L(view);
        c1377p1.f5593c = iMo17146t;
        c1377p1.f5594d = iMo17120A;
        c1377p1.f5595e = iMo17139k;
        c1377p1.f5596f = iMo17127L;
        c1377p1.f5592b = 24579;
        return c1377p1.m3051a();
    }

    /* JADX INFO: renamed from: y */
    public void m14365y(int i11, int i12) {
        int[] iArr = (int[]) this.f28242b;
        if (iArr == null || i11 >= iArr.length) {
            return;
        }
        int i13 = i11 + i12;
        m14356n(i13);
        int[] iArr2 = (int[]) this.f28242b;
        System.arraycopy(iArr2, i11, iArr2, i13, (iArr2.length - i11) - i12);
        Arrays.fill((int[]) this.f28242b, i11, i13, -1);
        ArrayList arrayList = (ArrayList) this.f28243c;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C8160s0 c8160s0 = (C8160s0) ((ArrayList) this.f28243c).get(size);
            int i14 = c8160s0.f34512a;
            if (i14 >= i11) {
                c8160s0.f34512a = i14 + i12;
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public void m14366z(int i11, int i12) {
        int[] iArr = (int[]) this.f28242b;
        if (iArr == null || i11 >= iArr.length) {
            return;
        }
        int i13 = i11 + i12;
        m14356n(i13);
        int[] iArr2 = (int[]) this.f28242b;
        System.arraycopy(iArr2, i13, iArr2, i11, (iArr2.length - i11) - i12);
        int[] iArr3 = (int[]) this.f28242b;
        Arrays.fill(iArr3, iArr3.length - i12, iArr3.length, -1);
        ArrayList arrayList = (ArrayList) this.f28243c;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C8160s0 c8160s0 = (C8160s0) ((ArrayList) this.f28243c).get(size);
            int i14 = c8160s0.f34512a;
            if (i14 >= i11) {
                if (i14 < i13) {
                    ((ArrayList) this.f28243c).remove(size);
                } else {
                    c8160s0.f34512a = i14 - i12;
                }
            }
        }
    }

    public /* synthetic */ C6455o(int i11, boolean z9) {
        this.f28241a = i11;
    }

    public C6455o(C0726b0 secureInvocationClient) {
        this.f28241a = 21;
        C0921r1 c0921r1M2363e = AbstractC0878d0.m2363e();
        C6237f c6237f = AbstractC0899k0.f3948a;
        C5518c c5518cM2361c = AbstractC0878d0.m2361c(AbstractC11960z6.m21366c(ExecutorC6236e.f27668c, c0921r1M2363e));
        AbstractC6405j.m14278f(secureInvocationClient, "secureInvocationClient");
        this.f28242b = secureInvocationClient;
        this.f28243c = c5518cM2361c;
    }

    public C6455o(C6204f c6204f) {
        this.f28241a = 5;
        C6452l c6452l = new C6452l("Type parameter upper bound erasure results");
        this.f28242b = AbstractC11248pe.m20529b(new C3950h(21, this));
        this.f28243c = c6452l.m14338b(new C4075x(16, this));
    }

    public C6455o(Object obj) {
        this.f28241a = 0;
        this.f28242b = obj;
        this.f28243c = Thread.currentThread();
    }

    public C6455o(InputStream inputStream) {
        this.f28241a = 29;
        this.f28242b = null;
        this.f28243c = inputStream;
    }

    public C6455o(C10353n c10353n) {
        this.f28241a = 20;
        this.f28243c = InterfaceC7841e.f32670J0;
        this.f28242b = c10353n;
    }

    public C6455o(int i11) {
        this.f28241a = i11;
        switch (i11) {
            case 14:
                this.f28242b = Choreographer.getInstance();
                this.f28243c = Looper.myLooper();
                break;
            case 17:
                this.f28242b = new C10736h(16);
                this.f28243c = new C7460b(0);
                break;
            case 19:
                this.f28242b = new ArrayList();
                this.f28243c = new HashMap();
                break;
            case 22:
                this.f28242b = new LinkedHashMap();
                this.f28243c = new LinkedHashMap();
                break;
            case 24:
                this.f28242b = new SparseIntArray();
                this.f28243c = new SparseIntArray();
                break;
            default:
                this.f28242b = new ConcurrentHashMap();
                this.f28243c = new AtomicInteger(0);
                break;
        }
    }

    public C6455o(C10762a c10762a, HashMap map, HashMap map2) {
        this.f28241a = 15;
        this.f28242b = c10762a;
        this.f28243c = map;
    }

    public C6455o(C6703f c6703f, C8561b c8561b) {
        this.f28241a = 2;
        if (c6703f != null) {
            this.f28242b = c6703f;
            this.f28243c = c8561b;
            return;
        }
        throw new NullPointerException("file == null");
    }

    public C6455o(InterfaceC8166v0 interfaceC8166v0) {
        this.f28241a = 26;
        this.f28242b = interfaceC8166v0;
        C1377p1 c1377p1 = new C1377p1();
        c1377p1.f5592b = 0;
        this.f28243c = c1377p1;
    }

    public C6455o(C4061j c4061j, AbstractC4054d abstractC4054d) {
        this.f28241a = 1;
        C4057f c4057f = C4057f.f20914a;
        C4058g c4058g = C4058g.f20915a;
        this.f28242b = c4061j;
        this.f28243c = abstractC4054d;
    }

    public C6455o(C7472c c7472c) {
        this.f28241a = 13;
        this.f28243c = c7472c;
    }

    public C6455o(C0645h0 c0645h0, String className) {
        this.f28241a = 10;
        AbstractC6405j.m14278f(className, "className");
        this.f28243c = c0645h0;
        this.f28242b = className;
    }

    public C6455o(C7195z c7195z, PreferenceGroup preferenceGroup) {
        this.f28241a = 6;
        this.f28243c = c7195z;
        this.f28242b = preferenceGroup;
    }

    public C6455o(ViewPager viewPager) {
        this.f28241a = 27;
        this.f28243c = viewPager;
        this.f28242b = new Rect();
    }
}
