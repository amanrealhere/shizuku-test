package q00;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.fragment.app.C0454i2;
import androidx.fragment.app.C0468m0;
import aq.C0726b0;
import b50.AbstractC1062b;
import b50.AbstractC1064d;
import c10.C1332a1;
import c10.C1335b1;
import c10.C1336c;
import c10.C1338c1;
import c10.C1339d;
import c10.C1342e;
import c10.C1345f;
import c10.C1355i0;
import c10.C1358j0;
import c10.C1361k0;
import c10.C1364l0;
import c10.C1374o1;
import c10.C1380q1;
import c10.C1384s;
import c10.C1386s1;
import c10.C1389t1;
import c10.C1390u;
import c10.C1394v0;
import c10.C1397w0;
import c10.C1399x;
import c10.C1400x0;
import c10.C1402y;
import c10.C1403y0;
import c10.C1406z0;
import com.google.android.datatransport.cct.CctBackendFactory;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.sdk.globalpostprocmgr.IGPPDBInterface;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import gt.C5165g;
import h00.AbstractC5254o;
import h00.C5236f;
import h00.C5248l;
import h00.C5250m;
import h00.InterfaceC5228b;
import h10.C5272a;
import i10.AbstractC5603e;
import io.grpc.Metadata;
import j20.AbstractC5996a0;
import j20.C6014q;
import j20.InterfaceC5995a;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.ref.SoftReference;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Level;
import java.util.logging.Logger;
import je.C6146a;
import kotlin.Result;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.reflect.KClass;
import l00.C6489h0;
import mu.AbstractC7333p;
import okhttp3.Call;
import okhttp3.Response;
import p005a4.RunnableC0104p;
import p008a7.RunnableC0127e;
import p010a9.C0179d;
import p027b4.C0998f;
import p042c2.C1474v;
import p083d4.C3890k1;
import p083d4.C3896m1;
import p083d4.InterfaceC3894m;
import p088d9.C3977g;
import p193hd.C5412a;
import p193hd.EnumC5413b;
import p224iv.InterfaceC5857u;
import p227iz.C5906g;
import p227iz.C5909j;
import p227iz.InterfaceC5908i;
import p228j.C5955o0;
import p301m3.C7141d;
import p321nd.C7539a;
import p330ny.InterfaceC7696a;
import p386q4.C8506a;
import p386q4.C8514i;
import p403qr.C8606a;
import p403qr.C8668t1;
import p403qr.C8676w0;
import p403qr.EnumC8665s1;
import p403qr.RunnableC8683y1;
import p421rb.EnumC8946g;
import p430rr.AbstractC9023h1;
import p430rr.C9038j2;
import p430rr.C9100s1;
import p430rr.C9110t4;
import p430rr.C9124v4;
import p430rr.C9130w4;
import p430rr.C9136x4;
import p430rr.EnumC9131x;
import p430rr.InterfaceC9010f2;
import p430rr.InterfaceC9137y;
import p430rr.RunnableC9043k0;
import p430rr.RunnableC9047k4;
import p430rr.RunnableC9117u4;
import p434ry.C9308k;
import p434ry.C9309k0;
import p434ry.C9326q;
import p434ry.C9333s0;
import p434ry.C9351y0;
import p434ry.InterfaceC9313l1;
import p513vy.AbstractC10866h0;
import p513vy.C10864g0;
import p513vy.C10884w;
import p513vy.InterfaceC10861f;
import p522w9.AbstractC11246pc;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11817n7;
import p545x9.AbstractC11949y7;
import p566xx.AbstractC12151a;
import p578y9.AbstractC12315b1;
import p578y9.AbstractC12457j0;
import p578y9.AbstractC12544nf;
import p578y9.AbstractC12580pf;
import p578y9.AbstractC12670uf;
import p610zc.AbstractC13102g0;
import p610zc.C13107k;
import p610zc.C13111o;
import p610zc.EnumC13122z;
import r50.AbstractC8887s0;
import r50.C8872l;
import r50.C8879o0;
import r50.C8886s;
import r50.C8892x;
import r50.InterfaceC8856d;
import r50.InterfaceC8860f;
import r50.InterfaceC8862g;
import r50.InterfaceC8870k;
import sb.C9433d;
import sr.C9498p;
import sr.EnumC9499q;
import sr.EnumC9500r;
import tr.EnumC9876a;
import u00.C9993a;
import u00.C9994b;
import v00.C10632a;
import w00.C10894a;

/* JADX INFO: renamed from: q00.c */
/* JADX INFO: loaded from: classes2.dex */
public class C8473c implements InterfaceC5228b, InterfaceC5995a, InterfaceC8860f, InterfaceC8862g, InterfaceC10861f, InterfaceC3894m, InterfaceC9137y, InterfaceC9313l1, InterfaceC8870k {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f35950a;

    /* JADX INFO: renamed from: b */
    public Object f35951b;

    /* JADX INFO: renamed from: c */
    public Object f35952c;

    /* JADX INFO: renamed from: z */
    public static String m17572z(C5906g c5906g) {
        long j11 = c5906g.f26512b;
        if (j11 <= 64) {
            return c5906g.m13515P().mo13547d();
        }
        return c5906g.m13516T((int) Math.min(j11, 64L)).mo13547d() + "...";
    }

    @Override // r50.InterfaceC8862g
    /* JADX INFO: renamed from: H */
    public void mo11602H(InterfaceC8856d interfaceC8856d, Throwable th2) {
        ((C8872l) this.f35951b).f36965a.execute(new RunnableC0127e(this, (InterfaceC8862g) this.f35952c, th2, 14));
    }

    @Override // r50.InterfaceC8862g
    /* JADX INFO: renamed from: I */
    public void mo11603I(InterfaceC8856d interfaceC8856d, C8879o0 c8879o0) {
        ((C8872l) this.f35951b).f36965a.execute(new RunnableC0127e(this, (InterfaceC8862g) this.f35952c, c8879o0, 13));
    }

    @Override // h00.InterfaceC5228b
    /* JADX INFO: renamed from: K */
    public void mo2525K(C5236f c5236f) {
        switch (this.f35950a) {
            case 0:
                this.f35952c = ((C1336c) c5236f).f5484c;
                this.f35951b = c5236f.f24422a;
                break;
            case 1:
                C1390u c1390u = (C1390u) c5236f;
                this.f35951b = c1390u.f24422a;
                C1384s c1384s = c1390u.f5656c;
                this.f35952c = c1384s;
                AbstractC11246pc.m20524a(c1384s.f5640a);
                ((C5248l) AbstractC5254o.f24436e.get()).getClass();
                break;
            case 2:
            default:
                this.f35951b = c5236f.f24422a;
                this.f35952c = ((C1374o1) c5236f).f5588c;
                break;
            case 3:
                this.f35952c = ((C1355i0) c5236f).f5532c;
                this.f35951b = c5236f.f24422a;
                break;
            case 4:
                this.f35952c = ((C1394v0) c5236f).f5660c;
                this.f35951b = c5236f.f24422a;
                break;
            case 5:
                this.f35952c = ((C1406z0) c5236f).f5690c;
                this.f35951b = c5236f.f24422a;
                break;
        }
    }

    @Override // p430rr.InterfaceC9137y
    /* JADX INFO: renamed from: a */
    public void mo15552a(C8886s c8886s) {
        switch (this.f35950a) {
            case 19:
                ((InterfaceC9137y) this.f35952c).mo15552a(c8886s);
                break;
            default:
                C9110t4 c9110t4 = ((C9038j2) this.f35951b).f37517o;
                AbstractC12580pf.m22117n("Headers should be received prior to messages.", c9110t4.f37741f != null);
                if (c9110t4.f37741f == ((C9124v4) this.f35952c)) {
                    ((C9038j2) this.f35951b).f37505c.execute(new RunnableC9043k0(18, this, c8886s));
                } else {
                    Logger logger = AbstractC9023h1.f37425a;
                    while (true) {
                        InputStream inputStreamM18154d = c8886s.m18154d();
                        if (inputStreamM18154d != null) {
                            AbstractC9023h1.m18315b(inputStreamM18154d);
                        }
                    }
                }
                break;
        }
    }

    @Override // p430rr.InterfaceC9137y
    /* JADX INFO: renamed from: b */
    public void mo15553b(Metadata metadata) {
        int i11;
        int i12;
        switch (this.f35950a) {
            case 19:
                ((InterfaceC9137y) this.f35952c).mo15553b(metadata);
                break;
            default:
                if (((C9124v4) this.f35952c).f37887d > 0) {
                    C8676w0 c8676w0 = C9038j2.f37494E;
                    metadata.m13224a(c8676w0);
                    metadata.m13231h(c8676w0, String.valueOf(((C9124v4) this.f35952c).f37887d));
                }
                C9038j2 c9038j2 = (C9038j2) this.f35951b;
                C9124v4 c9124v4 = (C9124v4) this.f35952c;
                C8676w0 c8676w1 = C9038j2.f37494E;
                RunnableC9047k4 runnableC9047k4M18361o = c9038j2.m18361o(c9124v4);
                if (runnableC9047k4M18361o != null) {
                    c9038j2.f37504b.execute(runnableC9047k4M18361o);
                }
                if (((C9038j2) this.f35951b).f37517o.f37741f == ((C9124v4) this.f35952c)) {
                    C9130w4 c9130w4 = ((C9038j2) this.f35951b).f37515m;
                    if (c9130w4 != null) {
                        AtomicInteger atomicInteger = c9130w4.f37960d;
                        do {
                            i11 = atomicInteger.get();
                            i12 = c9130w4.f37957a;
                            if (i11 == i12) {
                            }
                        } while (!atomicInteger.compareAndSet(i11, Math.min(c9130w4.f37959c + i11, i12)));
                    }
                    ((C9038j2) this.f35951b).f37505c.execute(new RunnableC9043k0(16, this, metadata));
                }
                break;
        }
    }

    @Override // r50.InterfaceC8860f
    /* JADX INFO: renamed from: c */
    public Type mo16471c() {
        return (Type) this.f35952c;
    }

    @Override // p430rr.InterfaceC9137y
    /* JADX INFO: renamed from: d */
    public void mo15554d() {
        switch (this.f35950a) {
            case 19:
                ((InterfaceC9137y) this.f35952c).mo15554d();
                break;
            default:
                C9038j2 c9038j2 = (C9038j2) this.f35951b;
                if (c9038j2.mo18273c()) {
                    c9038j2.f37505c.execute(new RunnableC9117u4(this, 1));
                    break;
                }
                break;
        }
    }

    @Override // r50.InterfaceC8860f
    /* JADX INFO: renamed from: e */
    public Object mo16472e(C8892x c8892x) {
        Executor executor = (Executor) this.f35951b;
        return executor == null ? c8892x : new C8872l(executor, c8892x);
    }

    @Override // p434ry.InterfaceC9313l1
    /* JADX INFO: renamed from: f */
    public InterfaceC7696a mo15070f(KClass kClass) {
        Object obj = ((C9326q) this.f35951b).get(AbstractC12670uf.m22192b(kClass));
        AbstractC6405j.m14277e(obj, "get(...)");
        C9333s0 c9333s0 = (C9333s0) obj;
        Object c9308k = c9333s0.f38341a.get();
        if (c9308k == null) {
            synchronized (c9333s0) {
                c9308k = c9333s0.f38341a.get();
                if (c9308k == null) {
                    c9308k = new C9308k((InterfaceC7696a) ((Function1) this.f35952c).invoke(kClass));
                    c9333s0.f38341a = new SoftReference(c9308k);
                }
            }
        }
        return ((C9308k) c9308k).f38302a;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x023c  */
    @Override // p430rr.InterfaceC9137y
    /* JADX INFO: renamed from: g */
    public void mo15556g(C8668t1 c8668t1, EnumC9131x enumC9131x, Metadata metadata) {
        boolean z9;
        C5955o0 c5955o0;
        C9038j2 c9038j2;
        C6146a c6146a;
        switch (this.f35950a) {
            case 19:
                C0726b0 c0726b0 = ((C9100s1) this.f35951b).f37720b.f37730b;
                if (c8668t1.m17839f()) {
                    ((InterfaceC9010f2) c0726b0.f3521d).mo17193i();
                } else {
                    ((InterfaceC9010f2) c0726b0.f3522e).mo17193i();
                }
                ((InterfaceC9137y) this.f35952c).mo15556g(c8668t1, enumC9131x, metadata);
                return;
            default:
                Integer numValueOf = -1;
                synchronized (((C9038j2) this.f35951b).f37511i) {
                    C9038j2 c9038j3 = (C9038j2) this.f35951b;
                    c9038j3.f37517o = c9038j3.f37517o.m18413d((C9124v4) this.f35952c);
                    ((C9038j2) this.f35951b).f37516n.f5413b.add(String.valueOf(c8668t1.f36460a));
                    break;
                }
                if (((C9038j2) this.f35951b).f37520r.decrementAndGet() == Integer.MIN_VALUE) {
                    ((C9038j2) this.f35951b).f37505c.execute(new RunnableC9117u4(this, 0));
                    return;
                }
                C9124v4 c9124v4 = (C9124v4) this.f35952c;
                if (c9124v4.f37886c) {
                    C9038j2 c9038j4 = (C9038j2) this.f35951b;
                    RunnableC9047k4 runnableC9047k4M18361o = c9038j4.m18361o(c9124v4);
                    if (runnableC9047k4M18361o != null) {
                        c9038j4.f37504b.execute(runnableC9047k4M18361o);
                    }
                    if (((C9038j2) this.f35951b).f37517o.f37741f == ((C9124v4) this.f35952c)) {
                        ((C9038j2) this.f35951b).m18367u(c8668t1, enumC9131x, metadata);
                        return;
                    }
                    return;
                }
                EnumC9131x enumC9131x2 = EnumC9131x.MISCARRIED;
                if (enumC9131x == enumC9131x2 && ((C9038j2) this.f35951b).f37519q.incrementAndGet() > 1000) {
                    C9038j2 c9038j5 = (C9038j2) this.f35951b;
                    RunnableC9047k4 runnableC9047k4M18361o2 = c9038j5.m18361o((C9124v4) this.f35952c);
                    if (runnableC9047k4M18361o2 != null) {
                        c9038j5.f37504b.execute(runnableC9047k4M18361o2);
                    }
                    if (((C9038j2) this.f35951b).f37517o.f37741f == ((C9124v4) this.f35952c)) {
                        ((C9038j2) this.f35951b).m18367u(AbstractC9023h1.m18321h(EnumC8665s1.INTERNAL, "Too many transparent retries. Might be a bug in gRPC", c8668t1), enumC9131x, metadata);
                        return;
                    }
                    return;
                }
                if (((C9038j2) this.f35951b).f37517o.f37741f == null) {
                    if (enumC9131x == enumC9131x2 || (enumC9131x == EnumC9131x.REFUSED && ((C9038j2) this.f35951b).f37518p.compareAndSet(false, true))) {
                        C9124v4 c9124v4M18362p = ((C9038j2) this.f35951b).m18362p(((C9124v4) this.f35952c).f37887d, true, false);
                        if (c9124v4M18362p == null) {
                            return;
                        }
                        C9038j2 c9038j6 = (C9038j2) this.f35951b;
                        if (c9038j6.f37510h) {
                            synchronized (c9038j6.f37511i) {
                                C9038j2 c9038j7 = (C9038j2) this.f35951b;
                                c9038j7.f37517o = c9038j7.f37517o.m18412c((C9124v4) this.f35952c, c9124v4M18362p);
                                break;
                            }
                        }
                        ((C9038j2) this.f35951b).f37504b.execute(new RunnableC9043k0(17, this, c9124v4M18362p));
                        return;
                    }
                    if (enumC9131x == EnumC9131x.DROPPED) {
                        C9038j2 c9038j8 = (C9038j2) this.f35951b;
                        if (c9038j8.f37510h) {
                            c9038j8.m18365s();
                        }
                    } else {
                        ((C9038j2) this.f35951b).f37518p.set(true);
                        C9038j2 c9038j9 = (C9038j2) this.f35951b;
                        if (c9038j9.f37510h) {
                            String str = (String) metadata.m13226c(C9038j2.f37495F);
                            if (str != null) {
                                try {
                                    numValueOf = Integer.valueOf(str);
                                    break;
                                } catch (NumberFormatException unused) {
                                }
                            } else {
                                numValueOf = null;
                            }
                            C9038j2 c9038j10 = (C9038j2) this.f35951b;
                            boolean zContains = c9038j10.f37509g.f37551c.contains(c8668t1.f36460a);
                            boolean z11 = (c9038j10.f37515m == null || (!zContains && (numValueOf == null || numValueOf.intValue() >= 0))) ? false : !c9038j10.f37515m.m18446a();
                            if (zContains && !z11 && !c8668t1.m17839f() && numValueOf != null && numValueOf.intValue() > 0) {
                                numValueOf = 0;
                            }
                            boolean z12 = zContains && !z11;
                            if (z12) {
                                C9038j2.m18360n((C9038j2) this.f35951b, numValueOf);
                            }
                            synchronized (((C9038j2) this.f35951b).f37511i) {
                                try {
                                    C9038j2 c9038j11 = (C9038j2) this.f35951b;
                                    c9038j11.f37517o = c9038j11.f37517o.m18411b((C9124v4) this.f35952c);
                                    if (z12) {
                                        C9038j2 c9038j12 = (C9038j2) this.f35951b;
                                        if (!c9038j12.m18366t(c9038j12.f37517o)) {
                                            if (!((C9038j2) this.f35951b).f37517o.f37739d.isEmpty()) {
                                            }
                                        }
                                        return;
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        } else {
                            C9136x4 c9136x4 = c9038j9.f37508f;
                            long nanos = 0;
                            if (c9136x4 == null) {
                                c5955o0 = new C5955o0(0L, false);
                            } else {
                                boolean zContains2 = c9136x4.f37978f.contains(c8668t1.f36460a);
                                String str2 = (String) metadata.m13226c(C9038j2.f37495F);
                                if (str2 != null) {
                                    try {
                                        numValueOf = Integer.valueOf(str2);
                                        break;
                                    } catch (NumberFormatException unused2) {
                                    }
                                } else {
                                    numValueOf = null;
                                }
                                boolean z13 = (c9038j9.f37515m == null || (!zContains2 && (numValueOf == null || numValueOf.intValue() >= 0))) ? false : !c9038j9.f37515m.m18446a();
                                if (c9038j9.f37508f.f37973a <= ((C9124v4) this.f35952c).f37887d + 1 || z13) {
                                    z9 = false;
                                } else if (numValueOf == null) {
                                    if (zContains2) {
                                        long j11 = c9038j9.f37526x;
                                        Random random = C9038j2.f37497H;
                                        nanos = (long) (j11 * (C9038j2.f37498I ? (random.nextDouble() * 0.4d) + 0.8d : random.nextDouble()));
                                        double d11 = c9038j9.f37526x;
                                        C9136x4 c9136x5 = c9038j9.f37508f;
                                        c9038j9.f37526x = Math.min((long) (d11 * c9136x5.f37976d), c9136x5.f37975c);
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                } else if (numValueOf.intValue() >= 0) {
                                    nanos = TimeUnit.MILLISECONDS.toNanos(numValueOf.intValue());
                                    c9038j9.f37526x = c9038j9.f37508f.f37974b;
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                c5955o0 = new C5955o0(nanos, z9);
                            }
                            if (c5955o0.f26743a) {
                                C9124v4 c9124v4M18362p2 = ((C9038j2) this.f35951b).m18362p(((C9124v4) this.f35952c).f37887d + 1, false, false);
                                if (c9124v4M18362p2 == null) {
                                    return;
                                }
                                synchronized (((C9038j2) this.f35951b).f37511i) {
                                    c9038j2 = (C9038j2) this.f35951b;
                                    c6146a = new C6146a(c9038j2.f37511i);
                                    c9038j2.f37524v = c6146a;
                                    break;
                                }
                                c6146a.m13932l(c9038j2.f37506d.schedule(new RunnableC0104p(this, c6146a, c9124v4M18362p2, 7, false), c5955o0.f26744b, TimeUnit.NANOSECONDS));
                                return;
                            }
                        }
                    }
                }
                C9038j2 c9038j13 = (C9038j2) this.f35951b;
                RunnableC9047k4 runnableC9047k4M18361o3 = c9038j13.m18361o((C9124v4) this.f35952c);
                if (runnableC9047k4M18361o3 != null) {
                    c9038j13.f37504b.execute(runnableC9047k4M18361o3);
                }
                if (((C9038j2) this.f35951b).f37517o.f37741f == ((C9124v4) this.f35952c)) {
                    ((C9038j2) this.f35951b).m18367u(c8668t1, enumC9131x, metadata);
                    return;
                }
                return;
        }
    }

    /* JADX INFO: renamed from: h */
    public C8606a m17573h() {
        if (((IdentityHashMap) this.f35951b) != null) {
            this.f35952c = new C8606a((IdentityHashMap) this.f35951b);
            this.f35951b = null;
        }
        return (C8606a) this.f35952c;
    }

    /* JADX INFO: renamed from: i */
    public void m17574i() {
        ((RunnableC8683y1) this.f35952c).f36489b = true;
        ((ScheduledFuture) this.f35951b).cancel(false);
    }

    /* JADX INFO: renamed from: j */
    public IdentityHashMap m17575j(int i11) {
        if (((IdentityHashMap) this.f35951b) == null) {
            IdentityHashMap identityHashMap = new IdentityHashMap(((C8606a) this.f35952c).f36291a.size() + i11);
            this.f35951b = identityHashMap;
            identityHashMap.putAll(((C8606a) this.f35952c).f36291a);
            this.f35952c = null;
        }
        return (IdentityHashMap) this.f35951b;
    }

    /* JADX INFO: renamed from: k */
    public byte[] m17576k(byte[] bArr) {
        byte b9;
        switch (this.f35950a) {
            case 28:
                int length = bArr.length;
                C9994b c9994b = (C9994b) this.f35951b;
                int iM19275b = c9994b.m19275b();
                int i11 = c9994b.f40875a;
                int i12 = c9994b.f40876b;
                C7539a c7539a = c9994b.f40885k;
                if (length != iM19275b) {
                    throw new IllegalArgumentException("encapsulation wrong length");
                }
                byte[] bArr2 = new byte[32];
                byte[] bArrM2647h = AbstractC1064d.m2647h(((C1342e) this.f35952c).f5513c);
                int i13 = c9994b.f40882h;
                int i14 = i11 / 8;
                byte[] bArr3 = new byte[i14];
                int i15 = i14 + 1;
                int length2 = bArr.length + i15;
                byte[] bArr4 = new byte[length2];
                boolean z9 = c9994b.f40887m;
                int i16 = z9 ? ((byte) ((((byte) (((byte) ((bArr[i13 - 1] & 255) >>> (c9994b.f40879e % 8))) - 1)) & 255) >>> 7)) - 1 : 0;
                int i17 = i12 + 1;
                short[] sArr = new short[i17];
                short[] sArr2 = new short[i11];
                int i18 = i12 * 2;
                int i19 = i16;
                short[] sArr3 = new short[i18];
                short[] sArr4 = new short[i18];
                short[] sArr5 = new short[i17];
                short[] sArr6 = new short[i11];
                byte[] bArr5 = new byte[i14];
                if (i13 >= 0) {
                    System.arraycopy(bArr, 0, bArr5, 0, i13);
                }
                byte b11 = 0;
                int i21 = i13;
                while (i21 < i14) {
                    bArr5[i21] = b11;
                    i21++;
                    b11 = 0;
                }
                int i22 = 0;
                while (i22 < i12) {
                    int i23 = i22;
                    sArr[i23] = (short) (AbstractC1064d.m2627O((i22 * 2) + 40, bArrM2647h) & c9994b.f40883i);
                    i22 = i23 + 1;
                    i13 = i13;
                }
                int i24 = i13;
                sArr[i12] = 1;
                C9993a c9993a = c9994b.f40886l;
                c9993a.getClass();
                int i25 = 0;
                byte[][] bArr6 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, 13, SpenSettingSelectionInfo.FIND_TYPE_FORMULA);
                int i26 = 0;
                while (i26 < 13) {
                    int i27 = i26;
                    for (int i28 = 0; i28 < 1024; i28++) {
                        bArr6[i27][i28] = 0;
                    }
                    i26 = i27 + 1;
                }
                int i29 = 0;
                while (i29 < 8192) {
                    short sM21978a = AbstractC12457j0.m21978a((short) i29);
                    int i31 = i29;
                    for (int i32 = 0; i32 < 13; i32++) {
                        byte[] bArr7 = bArr6[i32];
                        int i33 = i31 / 8;
                        bArr7[i33] = (byte) (bArr7[i33] | (((sM21978a >> i32) & 1) << (i31 % 8)));
                    }
                    i29 = i31 + 1;
                }
                int i34 = 0;
                while (i34 < 13) {
                    byte[] bArr8 = bArr6[i34];
                    int i35 = i34;
                    short[] sArr7 = sArr4;
                    long[] jArr = new long[128];
                    long[] jArr2 = new long[128];
                    byte[] bArr9 = bArr3;
                    int i36 = i14;
                    long[] jArr3 = new long[64];
                    int i37 = i12;
                    long[] jArr4 = new long[64];
                    int i38 = (c9993a.f40874b * 2) + 40;
                    int i39 = i18;
                    int i41 = i25;
                    for (int i42 = 64; i41 < i42; i42 = 64) {
                        int i43 = i41 * 16;
                        jArr[i41] = AbstractC1064d.m2625M(i43, bArr8);
                        jArr[i41 + 64] = AbstractC1064d.m2625M(i43 + 8, bArr8);
                        i41++;
                    }
                    C9993a.m19267c(i25, jArr2, jArr);
                    C9993a.m19267c(64, jArr2, jArr);
                    int i44 = 0;
                    while (true) {
                        short[] sArr8 = sArr3;
                        int i45 = i17;
                        if (i44 <= 6) {
                            int i46 = i38;
                            for (int i47 = 0; i47 < 64; i47++) {
                                jArr3[i47] = AbstractC1064d.m2625M(i46, bArrM2647h);
                                i46 += 8;
                            }
                            C9993a.m19267c(0, jArr4, jArr3);
                            C9993a.m19265a(i44, jArr2, jArr4);
                            i44++;
                            i38 = i46;
                            i17 = i45;
                            sArr3 = sArr8;
                        } else {
                            C9993a.m19267c(0, jArr, jArr2);
                            int i48 = 64;
                            C9993a.m19267c(64, jArr, jArr2);
                            int i49 = 0;
                            while (i49 <= 5) {
                                int i51 = i38;
                                int i52 = 0;
                                while (i52 < i48) {
                                    jArr3[i52] = AbstractC1064d.m2625M(i51, bArrM2647h);
                                    i51 += 8;
                                    i52++;
                                    i48 = 64;
                                }
                                C9993a.m19266b(i49, jArr, jArr3);
                                i49++;
                                i38 = i51;
                                i48 = 64;
                            }
                            int i53 = 4;
                            while (i53 >= 0) {
                                int i54 = i38;
                                for (int i55 = 0; i55 < 64; i55++) {
                                    jArr3[i55] = AbstractC1064d.m2625M(i54, bArrM2647h);
                                    i54 += 8;
                                }
                                C9993a.m19266b(i53, jArr, jArr3);
                                i53--;
                                i38 = i54;
                            }
                            C9993a.m19267c(0, jArr2, jArr);
                            int i56 = 64;
                            C9993a.m19267c(64, jArr2, jArr);
                            int i57 = 6;
                            while (i57 >= 0) {
                                int i58 = i38;
                                int i59 = 0;
                                while (i59 < i56) {
                                    jArr3[i59] = AbstractC1064d.m2625M(i58, bArrM2647h);
                                    i58 += 8;
                                    i59++;
                                    i56 = 64;
                                }
                                C9993a.m19267c(0, jArr4, jArr3);
                                C9993a.m19265a(i57, jArr2, jArr4);
                                i57--;
                                i38 = i58;
                                i56 = 64;
                            }
                            C9993a.m19267c(0, jArr, jArr2);
                            C9993a.m19267c(64, jArr, jArr2);
                            for (int i60 = 0; i60 < 64; i60++) {
                                int i61 = i60 * 16;
                                AbstractC12457j0.m21979b(jArr[i60], i61, bArr8);
                                AbstractC12457j0.m21979b(jArr[i60 + 64], i61 + 8, bArr8);
                            }
                            i34 = i35 + 1;
                            sArr4 = sArr7;
                            bArr3 = bArr9;
                            i14 = i36;
                            i12 = i37;
                            i18 = i39;
                            i17 = i45;
                            sArr3 = sArr8;
                            i25 = 0;
                        }
                    }
                }
                short[] sArr9 = sArr3;
                short[] sArr10 = sArr4;
                int i62 = i12;
                int i63 = i14;
                byte[] bArr10 = bArr3;
                int i64 = i18;
                int i65 = i17;
                for (int i66 = 0; i66 < c9993a.f40873a; i66++) {
                    sArr2[i66] = 0;
                    for (int i67 = 12; i67 >= 0; i67--) {
                        short s5 = (short) (sArr2[i66] << 1);
                        sArr2[i66] = s5;
                        sArr2[i66] = (short) (s5 | ((bArr6[i67][i66 / 8] >> (i66 % 8)) & 1));
                    }
                }
                short[] sArr11 = new short[i11];
                for (int i68 = 0; i68 < i11; i68++) {
                    short s6 = sArr2[i68];
                    short sM16076f = sArr[i62];
                    for (int i69 = i62 - 1; i69 >= 0; i69--) {
                        sM16076f = (short) (c7539a.m16076f(sM16076f, s6) ^ sArr[i69]);
                    }
                    sArr11[i68] = c7539a.m16075e(c7539a.m16078h(AbstractC11817n7.m21118a(sM16076f)));
                }
                short[] sArr12 = sArr9;
                c9994b.m19277i(sArr12, sArr11, sArr2, bArr5);
                short[] sArr13 = new short[i65];
                short[] sArr14 = new short[i65];
                short[] sArr15 = new short[i65];
                for (int i70 = 0; i70 < i65; i70++) {
                    sArr15[i70] = 0;
                    sArr14[i70] = 0;
                }
                sArr14[0] = 1;
                sArr15[1] = 1;
                short s11 = 1;
                short s12 = 0;
                short s13 = 0;
                while (true) {
                    int i71 = i64;
                    if (s12 >= i71) {
                        byte[] bArr11 = bArrM2647h;
                        short[] sArr16 = sArr12;
                        int i72 = i62;
                        for (int i73 = 0; i73 <= i72; i73++) {
                            sArr5[i73] = sArr14[i72 - i73];
                        }
                        for (int i74 = 0; i74 < i11; i74++) {
                            short s14 = sArr2[i74];
                            short sM16076f2 = sArr5[i72];
                            for (int i75 = i72 - 1; i75 >= 0; i75--) {
                                sM16076f2 = (short) (c7539a.m16076f(sM16076f2, s14) ^ sArr5[i75]);
                            }
                            sArr6[i74] = sM16076f2;
                        }
                        for (int i76 = 0; i76 < i63; i76++) {
                            bArr10[i76] = 0;
                        }
                        int i77 = 0;
                        for (int i78 = 0; i78 < i11; i78++) {
                            short s15 = sArr6[i78];
                            c7539a.getClass();
                            short s16 = (short) (((short) ((s15 - 1) >> 31)) & 1);
                            int i79 = i78 / 8;
                            bArr10[i79] = (byte) (bArr10[i79] | (s16 << (i78 % 8)));
                            i77 += s16;
                        }
                        c9994b.m19277i(sArr10, sArr11, sArr2, bArr10);
                        int i80 = i72 ^ i77;
                        for (int i81 = 0; i81 < i71; i81++) {
                            i80 |= sArr16[i81] ^ sArr10[i81];
                        }
                        byte b12 = (byte) ((((i80 - 1) >> 15) & 1) ^ 1);
                        if (c9994b.f40890p) {
                            byte[] bArr12 = new byte[32];
                            C6489h0 c6489h0 = new C6489h0(256);
                            c6489h0.mo11226d((byte) 2);
                            c6489h0.m14448k(0, i63, bArr10);
                            c6489h0.mo12729h(0, 32, bArr12);
                            int i82 = 0;
                            b9 = 0;
                            for (int i83 = 32; i82 < i83; i83 = 32) {
                                b9 = (byte) ((bArr12[i82] ^ bArr[i24 + i82]) | b9);
                                i82++;
                            }
                        } else {
                            b9 = 0;
                        }
                        short s17 = (short) (((short) (((short) (((short) ((b12 | b9) & ScoverState.TYPE_NFC_SMART_COVER)) - 1)) >> 8)) & 255);
                        bArr4[0] = (byte) (s17 & 1);
                        int i84 = 0;
                        while (i84 < i63) {
                            int i85 = i84 + 1;
                            bArr4[i85] = (byte) (((~s17) & bArr11[i84 + 40 + c9994b.f40877c + c9994b.f40878d]) | (bArr10[i84] & s17));
                            i84 = i85;
                        }
                        for (int i86 = 0; i86 < bArr.length; i86++) {
                            bArr4[i15 + i86] = bArr[i86];
                        }
                        C6489h0 c6489h1 = new C6489h0(256);
                        c6489h1.m14448k(0, length2, bArr4);
                        c6489h1.mo12729h(0, 32, bArr2);
                        if (z9) {
                            byte b13 = (byte) i19;
                            for (int i87 = 0; i87 < 32; i87++) {
                                bArr2[i87] = (byte) (bArr2[i87] | b13);
                            }
                        }
                        return bArr2;
                    }
                    byte[] bArr13 = bArrM2647h;
                    int i88 = i62;
                    int i89 = 0;
                    int iM16077g = 0;
                    while (true) {
                        short[] sArr17 = sArr12;
                        if (i89 <= (s12 < i88 ? s12 : i88)) {
                            iM16077g ^= c7539a.m16077g(sArr14[i89], sArr17[s12 - i89]);
                            i89++;
                            sArr13 = sArr13;
                            sArr12 = sArr17;
                        } else {
                            short[] sArr18 = sArr13;
                            short sM16078h = c7539a.m16078h(iM16077g);
                            short s18 = (short) (((short) (((short) (((short) (sM16078h - 1)) >> 15)) & 1)) - 1);
                            short s19 = (short) (((short) (((short) (((short) (((short) (s12 - (s13 * 2))) >> 15)) & 1)) - 1)) & s18);
                            for (int i90 = 0; i90 <= i88; i90++) {
                                sArr18[i90] = sArr14[i90];
                            }
                            short sM16074d = c7539a.m16074d(s11, sM16078h);
                            int i91 = 0;
                            while (i91 <= i88) {
                                int i92 = i91;
                                sArr14[i92] = (short) (sArr14[i91] ^ (c7539a.m16076f(sM16074d, sArr15[i92]) & s18));
                                i91 = i92 + 1;
                            }
                            int i93 = ~s19;
                            int i94 = s12 + 1;
                            s13 = (short) ((s13 & i93) | ((i94 - s13) & s19));
                            int i95 = i88 - 1;
                            while (i95 >= 0) {
                                sArr15[i95 + 1] = (short) ((sArr15[i95] & i93) | (sArr18[i95] & s19));
                                i95--;
                                i93 = i93;
                            }
                            sArr15[0] = 0;
                            s11 = (short) ((s11 & i93) | (sM16078h & s19));
                            s12 = (short) i94;
                            i62 = i88;
                            i64 = i71;
                            bArrM2647h = bArr13;
                            sArr13 = sArr18;
                            sArr12 = sArr17;
                        }
                    }
                }
                break;
            default:
                int length3 = bArr.length;
                C10632a c10632a = (C10632a) this.f35951b;
                int i96 = c10632a.f42476f;
                int i97 = c10632a.f42483m;
                if (length3 != i96) {
                    throw new IllegalArgumentException("encapsulation wrong length");
                }
                byte[] bArr14 = new byte[i97];
                byte[] bArrM2647h2 = AbstractC1064d.m2647h(((C1361k0) this.f35952c).f5558c);
                int i98 = c10632a.f42482l;
                int i99 = c10632a.f42481k;
                int i100 = c10632a.f42479i;
                C6489h0 c6489h2 = c10632a.f42485o;
                int i101 = c10632a.f42472b;
                int i102 = (i101 * 128) / 8;
                byte[] bArrM2659t = AbstractC1064d.m2659t(0, i102, bArr);
                int i103 = i102 + 128;
                byte[] bArrM2659t2 = AbstractC1064d.m2659t(i102, i103, bArr);
                int i104 = c10632a.f42484n;
                byte[] bArrM2659t3 = AbstractC1064d.m2659t(i103, i103 + i104, bArr);
                int i105 = c10632a.f42480j;
                int i106 = i105 + 16;
                int i107 = i102 + i106;
                byte[] bArrM2659t4 = AbstractC1064d.m2659t(i106, i107, bArrM2647h2);
                int i108 = i102 + i107;
                byte[] bArrM2659t5 = AbstractC1064d.m2659t(i107, i108, bArrM2647h2);
                int i109 = i101 * 8;
                short[] sArr19 = new short[i109];
                int i110 = 0;
                while (true) {
                    int i111 = i97;
                    if (i110 < 8) {
                        int i112 = 0;
                        while (i112 < i101) {
                            int i113 = i110 * i101;
                            sArr19[i113 + i112] = AbstractC1064d.m2627O((i112 * 2) + (i113 * 2), bArrM2659t5);
                            i112++;
                            i110 = i110;
                        }
                        i110++;
                        i97 = i111;
                    } else {
                        short[] sArrM19946e = C10632a.m19946e(sArr19, i101);
                        byte[] bArrM2659t6 = AbstractC1064d.m2659t(i108, i108 + i98, bArrM2647h2);
                        int i114 = 8;
                        short[] sArrM19952h = c10632a.m19952h(8, i101, bArrM2659t);
                        short[] sArrM19952h2 = c10632a.m19952h(8, 8, bArrM2659t2);
                        short[] sArrM19949d = c10632a.m19949d(sArrM19952h, 8, c10632a.f42472b, sArrM19946e, 8);
                        int i115 = c10632a.f42471a - 1;
                        short[] sArr20 = new short[64];
                        int i116 = 0;
                        while (i116 < i114) {
                            short[] sArr21 = sArrM19952h;
                            int i117 = 0;
                            while (i117 < i114) {
                                int i118 = (i116 * 8) + i117;
                                short[] sArr22 = sArrM19949d;
                                sArr20[i118] = (short) ((sArrM19952h2[i118] - sArr22[i118]) & i115);
                                i117++;
                                sArrM19949d = sArr22;
                                i114 = 8;
                            }
                            i116++;
                            sArrM19952h = sArr21;
                            sArrM19949d = sArrM19949d;
                            i114 = 8;
                        }
                        short[] sArr23 = sArrM19952h;
                        int i119 = c10632a.f42473c;
                        short s21 = (short) ((1 << i119) - 1);
                        short s22 = (short) 65535;
                        byte[] bArr15 = new byte[i119 * 8];
                        int i120 = 0;
                        int i121 = 0;
                        while (true) {
                            if (i120 >= 8) {
                                int i122 = i100 + i99;
                                byte[] bArr16 = new byte[i122];
                                c6489h2.m14448k(0, i98, bArrM2659t6);
                                c6489h2.m14448k(0, c10632a.f42478h, bArr15);
                                c6489h2.m14448k(0, i104, bArrM2659t3);
                                c6489h2.mo12729h(0, i122, bArr16);
                                byte[] bArrM2659t7 = AbstractC1064d.m2659t(i100, i122, bArr16);
                                int i123 = i101 * 16;
                                int i124 = (i123 + 64) * 2;
                                byte[] bArr17 = new byte[i124];
                                c6489h2.mo11226d((byte) -106);
                                c6489h2.m14448k(0, i100, bArr16);
                                c6489h2.mo12729h(0, i124, bArr17);
                                short[] sArrM2628P = AbstractC1064d.m2628P(i124 / 2, bArr17);
                                short[] sArrM19951g = c10632a.m19951g(sArrM2628P, 0, 8, i101);
                                short[] sArrM19951g2 = c10632a.m19951g(sArrM2628P, i109, 8, i101);
                                short[] sArrMo336c = c10632a.f42486p.mo336c(i105, bArrM2647h2);
                                int i125 = c10632a.f42472b;
                                short[] sArrM19948c = c10632a.m19948c(c10632a.m19949d(sArrM19951g, 8, i125, sArrMo336c, i125), sArrM19951g2, 8, i101);
                                short[] sArrM19948c2 = c10632a.m19948c(c10632a.m19948c(c10632a.m19949d(sArrM19951g, 8, c10632a.f42472b, c10632a.m19952h(i101, 8, bArrM2659t4), 8), c10632a.m19951g(sArrM2628P, i123, 8, 8), 8, 8), c10632a.m19947a(bArr15), 8, 8);
                                int i126 = 0;
                                for (int i127 = 0; i127 < sArr23.length; i127++) {
                                    i126 |= sArr23[i127] ^ sArrM19948c[i127];
                                }
                                for (int i128 = 0; i128 < sArrM19952h2.length; i128++) {
                                    i126 |= sArrM19952h2[i128] ^ sArrM19948c2[i128];
                                }
                                int iM21343h = AbstractC11949y7.m21343h(i126);
                                int length4 = bArrM2659t7.length;
                                int iM21343h2 = AbstractC11949y7.m21343h(~iM21343h);
                                int i129 = ~iM21343h2;
                                for (int i130 = 0; i130 < length4; i130++) {
                                    bArrM2659t7[i130] = (byte) ((bArrM2647h2[i130] & i129) | (bArrM2659t7[i130] & iM21343h2));
                                }
                                c6489h2.m14448k(0, bArrM2659t.length, bArrM2659t);
                                c6489h2.m14448k(0, bArrM2659t2.length, bArrM2659t2);
                                c6489h2.m14448k(0, i104, bArrM2659t3);
                                c6489h2.m14448k(0, bArrM2659t7.length, bArrM2659t7);
                                c6489h2.mo12729h(0, i111, bArr14);
                                return bArr14;
                            }
                            int i131 = i120;
                            long j11 = 0;
                            int i132 = 0;
                            int i133 = i121;
                            for (int i134 = 8; i132 < i134; i134 = 8) {
                                int i135 = i132;
                                j11 |= ((long) (((short) (((sArr20[i133] & s22) + (1 << (15 - i119))) >> (16 - i119))) & s21)) << (i119 * i135);
                                i133++;
                                i132 = i135 + 1;
                            }
                            int i136 = 0;
                            while (i136 < i119) {
                                bArr15[(i131 * i119) + i136] = (byte) ((j11 >> (i136 * 8)) & 255);
                                i136++;
                                i119 = i119;
                            }
                            i120 = i131 + 1;
                            i121 = i133;
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    /* JADX WARN: Code duplicated, block: B:17:0x0046  */
    /* JADX WARN: Code duplicated, block: B:20:0x0059  */
    /* JADX INFO: renamed from: l */
    public CctBackendFactory m17577l(String str) {
        Bundle bundle;
        Map map;
        Object obj;
        if (((Map) this.f35951b) == null) {
            Context context = (Context) this.f35952c;
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    Log.w("BackendRegistry", "Context has no PackageManager.");
                } else {
                    ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128);
                    if (serviceInfo == null) {
                        Log.w("BackendRegistry", "TransportBackendDiscovery has no service info.");
                    } else {
                        bundle = serviceInfo.metaData;
                    }
                    if (bundle == null) {
                        Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                        map = Collections.EMPTY_MAP;
                    } else {
                        HashMap map2 = new HashMap();
                        for (String str2 : bundle.keySet()) {
                            obj = bundle.get(str2);
                            if (!(obj instanceof String) && str2.startsWith("backend:")) {
                                for (String str3 : ((String) obj).split(",", -1)) {
                                    String strTrim = str3.trim();
                                    if (!strTrim.isEmpty()) {
                                        map2.put(strTrim, str2.substring(8));
                                    }
                                }
                            }
                        }
                        map = map2;
                    }
                    this.f35951b = map;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("BackendRegistry", "Application info not found.");
            }
            bundle = null;
            if (bundle == null) {
                Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                map = Collections.EMPTY_MAP;
            } else {
                HashMap map3 = new HashMap();
                while (r6.hasNext()) {
                    obj = bundle.get(str2);
                    if (!(obj instanceof String)) {
                    }
                }
                map = map3;
            }
            this.f35951b = map;
        }
        String str4 = (String) ((Map) this.f35951b).get(str);
        if (str4 == null) {
            return null;
        }
        try {
            return (CctBackendFactory) Class.forName(str4).asSubclass(CctBackendFactory.class).getDeclaredConstructor(null).newInstance(null);
        } catch (ClassNotFoundException e2) {
            Log.w("BackendRegistry", "Class " + str4 + " is not found.", e2);
            return null;
        } catch (IllegalAccessException e11) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e11);
            return null;
        } catch (InstantiationException e12) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e12);
            return null;
        } catch (NoSuchMethodException e13) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e13);
            return null;
        } catch (InvocationTargetException e14) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e14);
            return null;
        }
    }

    /* JADX INFO: renamed from: m */
    public Object m17578m(KClass kClass, ArrayList arrayList) {
        Object objM20541a;
        Object objM20541a2;
        Object objPutIfAbsent;
        switch (this.f35950a) {
            case 24:
                Object obj = ((C9326q) this.f35951b).get(AbstractC12670uf.m22192b(kClass));
                AbstractC6405j.m14277e(obj, "get(...)");
                C9333s0 c9333s0 = (C9333s0) obj;
                Object c9351y0 = c9333s0.f38341a.get();
                if (c9351y0 == null) {
                    synchronized (c9333s0) {
                        c9351y0 = c9333s0.f38341a.get();
                        if (c9351y0 == null) {
                            c9351y0 = new C9351y0();
                            c9333s0.f38341a = new SoftReference(c9351y0);
                        }
                    }
                }
                C9351y0 c9351y1 = (C9351y0) c9351y0;
                ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new C9309k0((InterfaceC5857u) it.next()));
                }
                ConcurrentHashMap concurrentHashMap = c9351y1.f38372a;
                Object obj2 = concurrentHashMap.get(arrayList2);
                if (obj2 == null) {
                    try {
                        objM20541a = (InterfaceC7696a) ((Function2) this.f35952c).invoke(kClass, arrayList);
                    } catch (Throwable th2) {
                        objM20541a = AbstractC11267qe.m20541a(th2);
                    }
                    Result result = new Result(objM20541a);
                    Object objPutIfAbsent2 = concurrentHashMap.putIfAbsent(arrayList2, result);
                    obj2 = objPutIfAbsent2 == null ? result : objPutIfAbsent2;
                    break;
                }
                return ((Result) obj2).f28133a;
            default:
                ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) this.f35951b;
                Class clsM22192b = AbstractC12670uf.m22192b(kClass);
                Object c9351y2 = concurrentHashMap2.get(clsM22192b);
                if (c9351y2 == null && (objPutIfAbsent = concurrentHashMap2.putIfAbsent(clsM22192b, (c9351y2 = new C9351y0()))) != null) {
                    c9351y2 = objPutIfAbsent;
                }
                C9351y0 c9351y3 = (C9351y0) c9351y2;
                ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(new C9309k0((InterfaceC5857u) it2.next()));
                }
                ConcurrentHashMap concurrentHashMap3 = c9351y3.f38372a;
                Object obj3 = concurrentHashMap3.get(arrayList3);
                if (obj3 == null) {
                    try {
                        objM20541a2 = (InterfaceC7696a) ((Function2) this.f35952c).invoke(kClass, arrayList);
                    } catch (Throwable th3) {
                        objM20541a2 = AbstractC11267qe.m20541a(th3);
                    }
                    Result result2 = new Result(objM20541a2);
                    Object objPutIfAbsent3 = concurrentHashMap3.putIfAbsent(arrayList3, result2);
                    obj3 = objPutIfAbsent3 == null ? result2 : objPutIfAbsent3;
                    break;
                }
                return ((Result) obj3).f28133a;
        }
    }

    @Override // r50.InterfaceC8870k
    /* JADX INFO: renamed from: n */
    public Object mo17158n(Object obj) {
        Charset charsetM20278a;
        AbstractC10866h0 abstractC10866h0 = (AbstractC10866h0) obj;
        C13107k c13107k = (C13107k) this.f35952c;
        C10864g0 c10864g0 = abstractC10866h0.f43260a;
        if (c10864g0 == null) {
            InterfaceC5908i interfaceC5908iMo2500h = abstractC10866h0.mo2500h();
            C10884w c10884wMo2499e = abstractC10866h0.mo2499e();
            if (c10884wMo2499e == null || (charsetM20278a = c10884wMo2499e.m20278a(AbstractC12151a.f46090a)) == null) {
                charsetM20278a = AbstractC12151a.f46090a;
            }
            c10864g0 = new C10864g0(interfaceC5908iMo2500h, charsetM20278a);
            abstractC10866h0.f43260a = c10864g0;
        }
        c13107k.getClass();
        C5412a c5412a = new C5412a(c10864g0);
        EnumC13122z enumC13122z = c13107k.f48288i;
        if (enumC13122z == null) {
            enumC13122z = EnumC13122z.LEGACY_STRICT;
        }
        c5412a.m12942j0(enumC13122z);
        try {
            Object objMo2771b = ((AbstractC13102g0) this.f35951b).mo2771b(c5412a);
            if (c5412a.mo3509g0() != EnumC5413b.END_DOCUMENT) {
                throw new C13111o("JSON document was not fully consumed.");
            }
            abstractC10866h0.close();
            return objMo2771b;
        } catch (Throwable th2) {
            abstractC10866h0.close();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: o */
    public boolean m17579o() {
        return ((Logger) this.f35952c).isLoggable((Level) this.f35951b);
    }

    @Override // p513vy.InterfaceC10861f
    public void onFailure(Call call, IOException iOException) {
        try {
            ((InterfaceC8862g) this.f35952c).mo11602H((C8892x) this.f35951b, iOException);
        } catch (Throwable th2) {
            AbstractC8887s0.m18171r(th2);
            th2.printStackTrace();
        }
    }

    @Override // p513vy.InterfaceC10861f
    public void onResponse(Call call, Response response) {
        InterfaceC8862g interfaceC8862g = (InterfaceC8862g) this.f35952c;
        C8892x c8892x = (C8892x) this.f35951b;
        try {
            try {
                interfaceC8862g.mo11603I(c8892x, c8892x.m18175c(response));
            } catch (Throwable th2) {
                AbstractC8887s0.m18171r(th2);
                th2.printStackTrace();
            }
        } catch (Throwable th3) {
            AbstractC8887s0.m18171r(th3);
            try {
                interfaceC8862g.mo11602H(c8892x, th3);
            } catch (Throwable th4) {
                AbstractC8887s0.m18171r(th4);
                th4.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public void m17580p(EnumC9499q enumC9499q, int i11, C5906g c5906g, int i12, boolean z9) {
        if (m17579o()) {
            ((Logger) this.f35952c).log((Level) this.f35951b, enumC9499q + " DATA: streamId=" + i11 + " endStream=" + z9 + " length=" + i12 + " bytes=" + m17572z(c5906g));
        }
    }

    /* JADX INFO: renamed from: q */
    public void m17581q(EnumC9499q enumC9499q, int i11, EnumC9876a enumC9876a, C5909j c5909j) {
        if (m17579o()) {
            Logger logger = (Logger) this.f35952c;
            Level level = (Level) this.f35951b;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(enumC9499q);
            sb2.append(" GO_AWAY: lastStreamId=");
            sb2.append(i11);
            sb2.append(" errorCode=");
            sb2.append(enumC9876a);
            sb2.append(" length=");
            sb2.append(c5909j.mo13546c());
            sb2.append(" bytes=");
            C5906g c5906g = new C5906g();
            c5906g.m13519W(c5909j);
            sb2.append(m17572z(c5906g));
            logger.log(level, sb2.toString());
        }
    }

    /* JADX INFO: renamed from: r */
    public void m17582r(EnumC9499q enumC9499q, long j11) {
        if (m17579o()) {
            ((Logger) this.f35952c).log((Level) this.f35951b, enumC9499q + " PING: ack=false bytes=" + j11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0091  */
    @Override // p083d4.InterfaceC3894m
    /* JADX INFO: renamed from: s */
    public C3896m1 mo49s(View view, C3896m1 c3896m1) {
        boolean z9;
        C0998f c0998f = (C0998f) this.f35952c;
        C0454i2 c0454i2 = (C0454i2) this.f35951b;
        int i11 = c0454i2.f1920a;
        int i12 = c0454i2.f1921b;
        int i13 = c0454i2.f1922c;
        C3890k1 c3890k1 = c3896m1.f20458a;
        C7141d c7141dMo11294f = c3890k1.mo11294f(519);
        C7141d c7141dMo11294f2 = c3890k1.mo11294f(32);
        BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) c0998f.f4149c;
        int i14 = c7141dMo11294f.f30401b;
        int i15 = c7141dMo11294f.f30402c;
        int i16 = c7141dMo11294f.f30400a;
        bottomSheetBehavior.f7073o2 = i14;
        boolean z11 = true;
        boolean z12 = view.getLayoutDirection() == 1;
        int paddingBottom = view.getPaddingBottom();
        int paddingLeft = view.getPaddingLeft();
        int paddingRight = view.getPaddingRight();
        boolean z13 = bottomSheetBehavior.f7053V1;
        if (z13) {
            int iM11309a = c3896m1.m11309a();
            bottomSheetBehavior.f7072n2 = iM11309a;
            paddingBottom = iM11309a + i13;
        }
        if (bottomSheetBehavior.f7066h2) {
            paddingLeft = (z12 ? i12 : i11) + i16;
        }
        if (bottomSheetBehavior.f7067i2) {
            if (!z12) {
                i11 = i12;
            }
            paddingRight = i11 + i15;
        }
        int i17 = paddingRight;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (!bottomSheetBehavior.f7069k2 || marginLayoutParams.leftMargin == i16) {
            z9 = false;
        } else {
            marginLayoutParams.leftMargin = i16;
            z9 = true;
        }
        if (bottomSheetBehavior.f7070l2 && marginLayoutParams.rightMargin != i15) {
            marginLayoutParams.rightMargin = i15;
            z9 = true;
        }
        if (bottomSheetBehavior.f7071m2) {
            int i18 = marginLayoutParams.topMargin;
            int i19 = c7141dMo11294f.f30401b;
            if (i18 != i19) {
                marginLayoutParams.topMargin = i19;
            } else {
                z11 = z9;
            }
        } else {
            z11 = z9;
        }
        if (z11) {
            view.setLayoutParams(marginLayoutParams);
        }
        view.setPadding(paddingLeft, view.getPaddingTop(), i17, paddingBottom);
        boolean z14 = c0998f.f4148b;
        if (z14) {
            bottomSheetBehavior.f7058Y = c7141dMo11294f2.f30403d;
        }
        if (!z13 && !z14) {
            return c3896m1;
        }
        bottomSheetBehavior.m3692K();
        return c3896m1;
    }

    /* JADX INFO: renamed from: t */
    public void m17583t(EnumC9499q enumC9499q, int i11, EnumC9876a enumC9876a) {
        if (m17579o()) {
            ((Logger) this.f35952c).log((Level) this.f35951b, enumC9499q + " RST_STREAM: streamId=" + i11 + " errorCode=" + enumC9876a);
        }
    }

    public String toString() {
        switch (this.f35950a) {
            case 10:
                return (String) this.f35952c;
            case 19:
                C0468m0 c0468m0M22073b = AbstractC12544nf.m22073b(this);
                c0468m0M22073b.m1372j((InterfaceC9137y) this.f35952c, "delegate");
                return c0468m0M22073b.toString();
            default:
                return super.toString();
        }
    }

    @Override // h00.InterfaceC5228b
    /* JADX INFO: renamed from: u */
    public C5250m mo2526u() {
        byte[] bArr;
        int i11;
        byte[] bArr2;
        int i12;
        long j11;
        int i13;
        byte[][] bArr3;
        int i14;
        int i15;
        long[] jArr;
        long jM2625M;
        byte[] bArr4;
        char c11;
        int i16;
        switch (this.f35950a) {
            case 0:
                int i17 = 2;
                C9994b c9994bM19269c = C9994b.m19269c((C1339d) this.f35952c);
                int i18 = c9994bM19269c.f40877c;
                int i19 = c9994bM19269c.f40875a;
                int i21 = (i19 / 8) + 12800 + i18 + 40;
                byte[] bArr5 = new byte[i21];
                byte[] bArr6 = new byte[c9994bM19269c.m19276d()];
                SecureRandom secureRandom = (SecureRandom) this.f35951b;
                boolean z9 = c9994bM19269c.f40889o;
                C7539a c7539a = c9994bM19269c.f40885k;
                byte[] bArr7 = new byte[32];
                byte[] bArr8 = {64};
                secureRandom.nextBytes(bArr7);
                int i22 = i19 / 8;
                int i23 = i22 + SpenSettingSelectionInfo.FIND_TYPE_VIDEO;
                int i24 = c9994bM19269c.f40876b;
                int i25 = i24 * 2;
                int i26 = i25 + i23;
                int i27 = i26 + 32;
                byte[] bArr9 = new byte[i27];
                long[] jArr2 = {0};
                C6489h0 c6489h0 = new C6489h0(256);
                byte[] bArr10 = bArr7;
                byte[] bArr11 = bArr10;
                while (true) {
                    c6489h0.m14448k(0, 1, bArr8);
                    c6489h0.m14448k(0, bArr10.length, bArr10);
                    c6489h0.mo12729h(0, i27, bArr9);
                    byte[] bArrM2659t = AbstractC1064d.m2659t(i26, i27, bArr9);
                    System.arraycopy(bArr11, 0, bArr5, 0, 32);
                    byte[] bArrM2659t2 = AbstractC1064d.m2659t(0, 32, bArrM2659t);
                    short[] sArr = new short[i24];
                    int i28 = i26 - i25;
                    byte[] bArr12 = bArr8;
                    int i29 = 0;
                    while (i29 < i24) {
                        int i31 = i29;
                        sArr[i31] = (short) (AbstractC1064d.m2627O((i29 * 2) + i28, bArr9) & 8191);
                        i29 = i31 + 1;
                    }
                    int i32 = i24 + 1;
                    int i33 = i26;
                    int[] iArr = new int[i17];
                    iArr[1] = i24;
                    iArr[0] = i32;
                    short[][] sArr2 = (short[][]) Array.newInstance((Class<?>) Short.TYPE, iArr);
                    sArr2[0][0] = 1;
                    System.arraycopy(sArr, 0, sArr2[1], 0, i24);
                    int[] iArr2 = new int[i25 - 1];
                    int i34 = 2;
                    while (true) {
                        int i35 = c9994bM19269c.f40876b;
                        int i36 = i27;
                        if (i34 < i35) {
                            c9994bM19269c.f40885k.m16081k(i35, c9994bM19269c.f40884j, sArr2[i34], sArr2[i34 >>> 1], iArr2);
                            C7539a c7539a2 = c9994bM19269c.f40885k;
                            int i37 = c9994bM19269c.f40876b;
                            C6489h0 c6489h1 = c6489h0;
                            int[] iArr3 = c9994bM19269c.f40884j;
                            short[] sArr3 = sArr2[i34 + 1];
                            short[] sArr4 = sArr2[i34];
                            c7539a2.getClass();
                            byte[] bArr13 = bArrM2659t2;
                            int i38 = 0;
                            byte[] bArr14 = bArr6;
                            iArr2[0] = c7539a2.m16077g(sArr4[0], sArr[0]);
                            int i39 = 1;
                            while (i39 < i37) {
                                int i41 = i39 + i39;
                                iArr2[i41 - 1] = i38;
                                short s5 = sArr4[i39];
                                int i42 = i22;
                                short s6 = sArr[i39];
                                int i43 = i19;
                                int i44 = 0;
                                while (i44 < i39) {
                                    int i45 = i39 + i44;
                                    int i46 = iArr2[i45];
                                    short s11 = sArr[i44];
                                    short s12 = sArr4[i44];
                                    int i47 = (s11 & 1) * s5;
                                    int i48 = (s6 & 1) * s12;
                                    int i49 = i44;
                                    int i51 = i39;
                                    for (int i52 = 1; i52 < 13; i52++) {
                                        int i53 = 1 << i52;
                                        i47 ^= (s11 & i53) * s5;
                                        i48 ^= (i53 & s6) * s12;
                                    }
                                    iArr2[i45] = i46 ^ (i47 ^ i48);
                                    i44 = i49 + 1;
                                    i39 = i51;
                                }
                                iArr2[i41] = c7539a2.m16077g(s5, s6);
                                i39++;
                                i22 = i42;
                                i19 = i43;
                                i38 = 0;
                            }
                            int i54 = i19;
                            int i55 = i22;
                            for (int i56 = (i37 - 1) * 2; i56 >= i37; i56--) {
                                int i57 = iArr2[i56];
                                for (int i58 : iArr3) {
                                    int i59 = (i56 - i37) + i58;
                                    iArr2[i59] = iArr2[i59] ^ i57;
                                }
                            }
                            for (int i60 = 0; i60 < i37; i60++) {
                                sArr3[i60] = c7539a2.m16078h(iArr2[i60]);
                            }
                            i34 += 2;
                            i27 = i36;
                            c6489h0 = c6489h1;
                            bArrM2659t2 = bArr13;
                            bArr6 = bArr14;
                            i22 = i55;
                            i19 = i54;
                        } else {
                            int i61 = i19;
                            C6489h0 c6489h2 = c6489h0;
                            byte[] bArr15 = bArrM2659t2;
                            byte[] bArr16 = bArr6;
                            int i62 = i22;
                            if (i34 == i35) {
                                c9994bM19269c.f40885k.m16081k(i35, c9994bM19269c.f40884j, sArr2[i34], sArr2[i34 >>> 1], iArr2);
                            }
                            int i63 = 0;
                            while (true) {
                                int i64 = 31;
                                if (i63 < i24) {
                                    int i65 = i63 + 1;
                                    for (int i66 = i65; i66 < i24; i66++) {
                                        short s13 = sArr2[i63][i63];
                                        c7539a.getClass();
                                        short s14 = (short) ((s13 - 1) >> i64);
                                        int i67 = i63;
                                        while (i67 < i32) {
                                            short[] sArr5 = sArr2[i67];
                                            sArr5[i63] = (short) (((short) (sArr5[i66] & s14)) ^ sArr5[i63]);
                                            i67++;
                                            i64 = i64;
                                        }
                                    }
                                    short s15 = sArr2[i63][i63];
                                    if (s15 == 0) {
                                        bArr = bArr9;
                                    } else {
                                        short sM16075e = c7539a.m16075e(s15);
                                        for (int i68 = i63; i68 < i32; i68++) {
                                            short[] sArr6 = sArr2[i68];
                                            sArr6[i63] = c7539a.m16076f(sArr6[i63], sM16075e);
                                        }
                                        for (int i69 = 0; i69 < i24; i69++) {
                                            if (i69 != i63) {
                                                short s16 = sArr2[i63][i69];
                                                for (int i70 = i63; i70 <= i24; i70++) {
                                                    short[] sArr7 = sArr2[i70];
                                                    sArr7[i69] = (short) (sArr7[i69] ^ c7539a.m16076f(sArr7[i63], s16));
                                                }
                                            }
                                        }
                                        i63 = i65;
                                    }
                                } else {
                                    System.arraycopy(sArr2[i24], 0, sArr, 0, i24);
                                    for (int i71 = 0; i71 < i24; i71++) {
                                        int i72 = i71 * 2;
                                        short s17 = sArr[i71];
                                        bArr5[40 + i72] = (byte) (s17 & 255);
                                        bArr5[i72 + 41] = (byte) (s17 >> 8);
                                    }
                                    int[] iArr4 = new int[SpenSettingSelectionInfo.FIND_TYPE_PAINTING];
                                    int i73 = i28 - 32768;
                                    for (int i74 = 0; i74 < 8192; i74++) {
                                        iArr4[i74] = AbstractC1064d.m2621I((i74 * 4) + i73, bArr9);
                                    }
                                    short[] sArr8 = new short[SpenSettingSelectionInfo.FIND_TYPE_PAINTING];
                                    boolean z11 = c9994bM19269c.f40887m;
                                    int i75 = c9994bM19269c.f40879e;
                                    short[] sArr9 = new short[i32];
                                    sArr9[i24] = 1;
                                    for (int i76 = 0; i76 < i24; i76++) {
                                        sArr9[i76] = (short) (AbstractC1064d.m2627O((i76 * 2) + 40, bArr5) & 8191);
                                    }
                                    long[] jArr3 = new long[SpenSettingSelectionInfo.FIND_TYPE_PAINTING];
                                    int i77 = 0;
                                    for (int i78 = SpenSettingSelectionInfo.FIND_TYPE_PAINTING; i77 < i78; i78 = SpenSettingSelectionInfo.FIND_TYPE_PAINTING) {
                                        long j12 = iArr4[i77];
                                        jArr3[i77] = j12;
                                        long j13 = j12 << 31;
                                        jArr3[i77] = j13;
                                        long j14 = ((long) i77) | j13;
                                        jArr3[i77] = j14;
                                        jArr3[i77] = j14 & Long.MAX_VALUE;
                                        i77++;
                                        bArr9 = bArr9;
                                    }
                                    bArr = bArr9;
                                    int i79 = 1;
                                    while (i79 < 8192 - i79) {
                                        i79 += i79;
                                    }
                                    int i80 = i79;
                                    while (i80 > 0) {
                                        int i81 = 0;
                                        while (i81 < 8192 - i80) {
                                            if ((i81 & i80) == 0) {
                                                int i82 = i81 + i80;
                                                long j15 = jArr3[i82];
                                                long j16 = jArr3[i81];
                                                long j17 = (-((j15 - j16) >>> 63)) & (j16 ^ j15);
                                                jArr3[i81] = j16 ^ j17;
                                                jArr3[i82] = jArr3[i82] ^ j17;
                                            }
                                            i81++;
                                            sArr8 = sArr8;
                                        }
                                        short[] sArr10 = sArr8;
                                        char c12 = '?';
                                        int i83 = 0;
                                        for (int i84 = i79; i84 > i80; i84 >>>= 1) {
                                            while (i83 < 8192 - i84) {
                                                if ((i83 & i80) == 0) {
                                                    int i85 = i83 + i80;
                                                    long j18 = jArr3[i85];
                                                    int i86 = i84;
                                                    while (i86 > i80) {
                                                        int i87 = i83 + i86;
                                                        long j19 = jArr3[i87];
                                                        char c13 = c12;
                                                        long j21 = (-((j19 - j18) >>> c13)) & (j18 ^ j19);
                                                        j18 ^= j21;
                                                        jArr3[i87] = j19 ^ j21;
                                                        i86 >>>= 1;
                                                        i73 = i73;
                                                        c12 = c13;
                                                    }
                                                    c11 = c12;
                                                    i16 = i73;
                                                    jArr3[i85] = j18;
                                                } else {
                                                    c11 = c12;
                                                    i16 = i73;
                                                }
                                                i83++;
                                                i73 = i16;
                                                c12 = c11;
                                            }
                                        }
                                        i80 >>>= 1;
                                        sArr8 = sArr10;
                                    }
                                    short[] sArr11 = sArr8;
                                    int i88 = i73;
                                    int i89 = 1;
                                    while (true) {
                                        if (i89 >= 8192) {
                                            int i90 = i61;
                                            short[] sArr12 = new short[i90];
                                            int i91 = 0;
                                            while (i91 < 8192) {
                                                sArr11[i91] = (short) (((long) 8191) & jArr3[i91]);
                                                i91++;
                                                sArr9 = sArr9;
                                                sArr12 = sArr12;
                                            }
                                            short[] sArr13 = sArr12;
                                            short[] sArr14 = sArr9;
                                            for (int i92 = 0; i92 < i90; i92++) {
                                                sArr13[i92] = AbstractC12457j0.m21978a(sArr11[i92]);
                                            }
                                            short[] sArr15 = new short[i90];
                                            for (int i93 = 0; i93 < i90; i93++) {
                                                short s18 = sArr13[i93];
                                                short sM16076f = sArr14[i24];
                                                for (int i94 = i24 - 1; i94 >= 0; i94--) {
                                                    sM16076f = (short) (c7539a.m16076f(sM16076f, s18) ^ sArr14[i94]);
                                                }
                                                sArr15[i93] = sM16076f;
                                            }
                                            for (int i95 = 0; i95 < i90; i95++) {
                                                sArr15[i95] = c7539a.m16075e(sArr15[i95]);
                                            }
                                            byte b9 = 0;
                                            byte[][] bArr17 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i75, i62);
                                            int i96 = 0;
                                            while (i96 < i75) {
                                                int i97 = b9;
                                                int i98 = i62;
                                                while (i97 < i98) {
                                                    bArr17[i96][i97] = b9;
                                                    i97++;
                                                    b9 = 0;
                                                }
                                                i96++;
                                                i62 = i98;
                                                b9 = 0;
                                            }
                                            i11 = i62;
                                            for (int i99 = 0; i99 < i24; i99++) {
                                                for (int i100 = 0; i100 < i90; i100 += 8) {
                                                    for (int i101 = 0; i101 < 13; i101++) {
                                                        bArr17[(i99 * 13) + i101][i100 / 8] = (byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) (((byte) ((sArr15[i100 + 7] >>> i101) & 1)) << 1)) | ((sArr15[i100 + 6] >>> i101) & 1))) << 1)) | ((sArr15[i100 + 5] >>> i101) & 1))) << 1)) | ((sArr15[i100 + 4] >>> i101) & 1))) << 1)) | ((sArr15[i100 + 3] >>> i101) & 1))) << 1)) | ((sArr15[i100 + 2] >>> i101) & 1))) << 1)) | ((sArr15[i100 + 1] >>> i101) & 1))) << 1)) | ((sArr15[i100] >>> i101) & 1));
                                                    }
                                                }
                                                for (int i102 = 0; i102 < i90; i102++) {
                                                    sArr15[i102] = c7539a.m16076f(sArr15[i102], sArr13[i102]);
                                                }
                                            }
                                            int i103 = (i11 + 7) / 8;
                                            long[][] jArr4 = (long[][]) Array.newInstance((Class<?>) Long.TYPE, i75, i103);
                                            for (int i104 = 0; i104 < i75; i104++) {
                                                C9994b.m19272g(i11, bArr17[i104], jArr4[i104]);
                                            }
                                            int i105 = 0;
                                            while (true) {
                                                if (i105 < i75) {
                                                    int i106 = i105 >>> 6;
                                                    int i107 = i105 & 63;
                                                    if (z9 && i105 == (i15 = i75 - 32)) {
                                                        int i108 = 0;
                                                        while (i108 < i75) {
                                                            C9994b.m19274j(i11, bArr17[i108], jArr4[i108]);
                                                            i108++;
                                                            c9994bM19269c = c9994bM19269c;
                                                            i90 = i90;
                                                        }
                                                        c9994bM19269c = c9994bM19269c;
                                                        i61 = i90;
                                                        long[] jArr5 = new long[64];
                                                        long[] jArr6 = new long[32];
                                                        byte[] bArr18 = new byte[9];
                                                        int i109 = i15 / 8;
                                                        int i110 = i15 % 8;
                                                        if (z11) {
                                                            jArr = jArr5;
                                                            int i111 = 0;
                                                            while (i111 < 32) {
                                                                int i112 = i111;
                                                                for (int i113 = 0; i113 < 9; i113++) {
                                                                    bArr18[i113] = bArr17[i15 + i112][i109 + i113];
                                                                }
                                                                int i114 = 0;
                                                                while (i114 < 8) {
                                                                    int i115 = i114 + 1;
                                                                    bArr18[i114] = (byte) (((bArr18[i114] & 255) >> i110) | (bArr18[i115] << (8 - i110)));
                                                                    i114 = i115;
                                                                }
                                                                jArr[i112] = AbstractC1064d.m2625M(0, bArr18);
                                                                i111 = i112 + 1;
                                                            }
                                                        } else {
                                                            jArr = jArr5;
                                                            for (int i116 = 0; i116 < 32; i116++) {
                                                                jArr[i116] = AbstractC1064d.m2625M(i109, bArr17[i15 + i116]);
                                                            }
                                                        }
                                                        jArr2[0] = 0;
                                                        int i117 = 0;
                                                        int i118 = 32;
                                                        while (true) {
                                                            if (i117 < i118) {
                                                                int i119 = i117 + 1;
                                                                byte[][] bArr19 = bArr17;
                                                                i14 = i24;
                                                                long j22 = jArr[i117];
                                                                int i120 = i117;
                                                                int i121 = i119;
                                                                while (i121 < i118) {
                                                                    j22 |= jArr[i121];
                                                                    i121++;
                                                                    i118 = 32;
                                                                }
                                                                if (j22 == 0) {
                                                                    i17 = 2;
                                                                }
                                                                long j23 = ~j22;
                                                                long j24 = 72340172838076673L;
                                                                long j25 = 0;
                                                                for (int i122 = 0; i122 < 8; i122++) {
                                                                    j24 &= j23 >>> i122;
                                                                    j25 += j24;
                                                                }
                                                                long j26 = j25 & 578721382704613384L;
                                                                long j27 = j26 | (j26 >>> 1);
                                                                long j28 = j27 | (j27 >>> 2);
                                                                long j29 = j25 >>> 8;
                                                                long j31 = j25 + (j29 & j28);
                                                                long j32 = j28;
                                                                long j33 = j31;
                                                                int i123 = 2;
                                                                for (int i124 = 8; i123 < i124; i124 = 8) {
                                                                    j32 &= j32 >>> i124;
                                                                    j29 >>>= i124;
                                                                    j33 += j29 & j32;
                                                                    i123++;
                                                                }
                                                                int i125 = ((int) j33) & ScoverState.TYPE_NFC_SMART_COVER;
                                                                long j34 = i125;
                                                                jArr6[i120] = j34;
                                                                jArr2[0] = jArr2[0] | (1 << ((int) j34));
                                                                int i126 = i119;
                                                                while (true) {
                                                                    int i127 = 32;
                                                                    if (i126 < 32) {
                                                                        long j35 = jArr[i120];
                                                                        jArr[i120] = j35 ^ (jArr[i126] & (((j35 >> i125) & 1) - 1));
                                                                        i126++;
                                                                    } else {
                                                                        int i128 = i119;
                                                                        while (i128 < i127) {
                                                                            long j36 = jArr[i128];
                                                                            int i129 = i128;
                                                                            jArr[i129] = (jArr[i120] & (-((j36 >> i125) & 1))) ^ j36;
                                                                            i128 = i129 + 1;
                                                                            i125 = i125;
                                                                            i127 = 32;
                                                                        }
                                                                        i118 = i127;
                                                                        i117 = i119;
                                                                        i24 = i14;
                                                                        bArr17 = bArr19;
                                                                    }
                                                                }
                                                            } else {
                                                                bArr3 = bArr17;
                                                                i14 = i24;
                                                                i17 = 2;
                                                                int i130 = 0;
                                                                while (i130 < i118) {
                                                                    int i131 = i130 + 1;
                                                                    int i132 = i131;
                                                                    while (i132 < 64) {
                                                                        int i133 = i15 + i130;
                                                                        short s19 = sArr11[i133];
                                                                        int i134 = i15 + i132;
                                                                        int i135 = i130;
                                                                        long j37 = ((long) (s19 ^ sArr11[i134])) & (-((((long) (((short) i132) ^ ((short) jArr6[i135]))) - 1) >>> 63));
                                                                        sArr11[i133] = (short) (((long) s19) ^ j37);
                                                                        sArr11[i134] = (short) (((long) sArr11[i134]) ^ j37);
                                                                        i132++;
                                                                        i131 = i131;
                                                                        i130 = i135;
                                                                    }
                                                                    i130 = i131;
                                                                    i118 = 32;
                                                                }
                                                                int i136 = 0;
                                                                while (i136 < i75) {
                                                                    if (z11) {
                                                                        for (int i137 = 0; i137 < 9; i137++) {
                                                                            bArr18[i137] = bArr3[i136][i109 + i137];
                                                                        }
                                                                        int i138 = 0;
                                                                        while (i138 < 8) {
                                                                            int i139 = i138 + 1;
                                                                            bArr18[i138] = (byte) (((bArr18[i138] & 255) >> i110) | (bArr18[i139] << (8 - i110)));
                                                                            i138 = i139;
                                                                        }
                                                                        jM2625M = AbstractC1064d.m2625M(0, bArr18);
                                                                    } else {
                                                                        jM2625M = AbstractC1064d.m2625M(i109, bArr3[i136]);
                                                                    }
                                                                    long j38 = jM2625M;
                                                                    int i140 = 0;
                                                                    while (i140 < 32) {
                                                                        int i141 = i136;
                                                                        int i142 = i140;
                                                                        int i143 = (int) jArr6[i142];
                                                                        long j39 = ((j38 >> i140) ^ (j38 >> i143)) & 1;
                                                                        j38 = (j39 << i142) ^ ((j39 << i143) ^ j38);
                                                                        i140 = i142 + 1;
                                                                        i136 = i141;
                                                                    }
                                                                    int i144 = i136;
                                                                    if (z11) {
                                                                        AbstractC12457j0.m21979b(j38, 0, bArr18);
                                                                        byte[] bArr20 = bArr3[i144];
                                                                        int i145 = i109 + 8;
                                                                        int i146 = 8 - i110;
                                                                        bArr20[i145] = (byte) ((((bArr20[i145] & 255) >>> i110) << i110) | ((bArr18[7] & 255) >>> i146));
                                                                        bArr20[i109] = (byte) (((bArr18[0] & 255) << i110) | (((bArr20[i109] & 255) << i146) >>> i146));
                                                                        int i147 = 7;
                                                                        while (i147 >= 1) {
                                                                            byte[] bArr21 = bArr18;
                                                                            bArr3[i144][i109 + i147] = (byte) (((bArr21[i147 - 1] & 255) >>> i146) | ((bArr18[i147] & 255) << i110));
                                                                            i147--;
                                                                            bArr18 = bArr21;
                                                                        }
                                                                        bArr4 = bArr18;
                                                                    } else {
                                                                        bArr4 = bArr18;
                                                                        AbstractC12457j0.m21979b(j38, i109, bArr3[i144]);
                                                                    }
                                                                    i136 = i144 + 1;
                                                                    bArr18 = bArr4;
                                                                }
                                                                for (int i148 = 0; i148 < i75; i148++) {
                                                                    C9994b.m19272g(i11, bArr3[i148], jArr4[i148]);
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        c9994bM19269c = c9994bM19269c;
                                                        i61 = i90;
                                                        jArr4 = jArr4;
                                                        bArr3 = bArr17;
                                                        i14 = i24;
                                                        i17 = 2;
                                                    }
                                                    long[] jArr7 = jArr4[i105];
                                                    int i149 = i105 + 1;
                                                    int i150 = i149;
                                                    while (i150 < i75) {
                                                        long[] jArr8 = jArr4[i150];
                                                        long[] jArr9 = jArr7;
                                                        int i151 = i149;
                                                        long j41 = -(((jArr7[i106] ^ jArr8[i106]) >>> i107) & 1);
                                                        for (int i152 = 0; i152 < i103; i152++) {
                                                            jArr9[i152] = jArr9[i152] ^ (jArr8[i152] & j41);
                                                        }
                                                        i150++;
                                                        jArr7 = jArr9;
                                                        i149 = i151;
                                                    }
                                                    long[] jArr10 = jArr7;
                                                    int i153 = i149;
                                                    if (((jArr10[i106] >>> i107) & 1) == 0) {
                                                    }
                                                    for (int i154 = 0; i154 < i75; i154++) {
                                                        if (i154 != i105) {
                                                            long[] jArr11 = jArr4[i154];
                                                            long j42 = -((jArr11[i106] >>> i107) & 1);
                                                            for (int i155 = 0; i155 < i103; i155++) {
                                                                jArr11[i155] = jArr11[i155] ^ (jArr10[i155] & j42);
                                                            }
                                                        }
                                                    }
                                                    i105 = i153;
                                                    c9994bM19269c = c9994bM19269c;
                                                    i90 = i61;
                                                    jArr4 = jArr4;
                                                    i24 = i14;
                                                    bArr17 = bArr3;
                                                } else {
                                                    int i156 = i90;
                                                    long[][] jArr12 = jArr4;
                                                    byte[][] bArr22 = bArr17;
                                                    for (int i157 = 0; i157 < i75; i157++) {
                                                        C9994b.m19274j(i11, bArr22[i157], jArr12[i157]);
                                                    }
                                                    int i158 = i75 - 1;
                                                    int i159 = i158 >>> 3;
                                                    if (z11) {
                                                        int i160 = i75 % 8;
                                                        if (i160 == 0) {
                                                            bArr2 = bArr16;
                                                            System.arraycopy(bArr22[i159], i158 / 8, bArr2, 0, i11);
                                                        } else {
                                                            bArr2 = bArr16;
                                                            int i161 = 0;
                                                            int i162 = 0;
                                                            while (i161 < i75) {
                                                                int i163 = i158 / 8;
                                                                while (true) {
                                                                    i13 = i162 + 1;
                                                                    if (i163 < i11 - 1) {
                                                                        byte[] bArr23 = bArr22[i161];
                                                                        int i164 = (bArr23[i163] & 255) >>> i160;
                                                                        i163++;
                                                                        bArr2[i162] = (byte) ((bArr23[i163] << (8 - i160)) | i164);
                                                                        i162 = i13;
                                                                    }
                                                                }
                                                                bArr2[i162] = (byte) ((bArr22[i161][i163] & 255) >>> i160);
                                                                i161++;
                                                                i162 = i13;
                                                            }
                                                        }
                                                    } else {
                                                        bArr2 = bArr16;
                                                        int i165 = ((i156 - i75) + 7) / 8;
                                                        for (int i166 = 0; i166 < i75; i166++) {
                                                            System.arraycopy(bArr22[i166], i75 / 8, bArr2, i165 * i166, i165);
                                                        }
                                                    }
                                                    byte[] bArr24 = new byte[12800];
                                                    long j43 = 13;
                                                    long j44 = SpenSettingSelectionInfo.FIND_TYPE_PAINTING;
                                                    int[] iArr5 = new int[(int) (j44 * 2)];
                                                    int i167 = (int) j44;
                                                    short[] sArr16 = new short[i167];
                                                    while (true) {
                                                        for (int i168 = 0; i168 < (((((j43 * 2) - 1) * j44) / 2) + 7) / 8; i168++) {
                                                            bArr24[i168] = 0;
                                                        }
                                                        int[] iArr6 = iArr5;
                                                        byte[] bArr25 = bArr24;
                                                        long j45 = j43;
                                                        long j46 = j44;
                                                        C9994b.m19268a(bArr25, 0L, 1L, sArr11, 0, j45, j46, iArr6);
                                                        for (int i169 = 0; i169 < j46; i169++) {
                                                            sArr16[i169] = (short) i169;
                                                        }
                                                        int i170 = 0;
                                                        for (int i171 = 0; i171 < j45; i171++) {
                                                            C9994b.m19271f(sArr16, bArr25, i170, i171, i167);
                                                            i170 = (int) (((long) i170) + (j46 >> 4));
                                                        }
                                                        for (int i172 = (int) (j45 - 2); i172 >= 0; i172--) {
                                                            C9994b.m19271f(sArr16, bArr25, i170, i172, i167);
                                                            i170 = (int) (((long) i170) + (j46 >> 4));
                                                        }
                                                        short s21 = 0;
                                                        for (int i173 = 0; i173 < j46; i173++) {
                                                            s21 = (short) (s21 | (sArr11[i173] ^ sArr16[i173]));
                                                        }
                                                        if (s21 == 0) {
                                                            System.arraycopy(bArr25, 0, bArr5, i18 + 40, 12800);
                                                            System.arraycopy(bArr, i88 - i11, bArr5, i21 - i11, i11);
                                                            if (z9) {
                                                                i12 = 32;
                                                                j11 = jArr2[0];
                                                            } else {
                                                                j11 = SeslTokenColorPrimitives.basic_token_gray_white;
                                                                i12 = 32;
                                                            }
                                                            AbstractC12457j0.m21979b(j11, i12, bArr5);
                                                            return new C5250m(new C1345f((C1339d) this.f35952c, bArr2), new C1342e((C1339d) this.f35952c, bArr5));
                                                        }
                                                        bArr24 = bArr25;
                                                        j43 = j45;
                                                        j44 = j46;
                                                        iArr5 = iArr6;
                                                    }
                                                }
                                                break;
                                            }
                                        } else if ((jArr3[i89 - 1] >> 31) != (jArr3[i89] >> 31)) {
                                            i89++;
                                        }
                                        i22 = i11;
                                        bArr10 = bArrM2659t;
                                        bArr8 = bArr12;
                                        c9994bM19269c = c9994bM19269c;
                                        i26 = i33;
                                        bArr9 = bArr;
                                        i27 = i36;
                                        c6489h0 = c6489h2;
                                        bArr11 = bArr15;
                                        bArr6 = bArr16;
                                        i19 = i61;
                                        i24 = i14;
                                    }
                                }
                                i14 = i24;
                                i11 = i62;
                                i17 = 2;
                                i22 = i11;
                                bArr10 = bArrM2659t;
                                bArr8 = bArr12;
                                c9994bM19269c = c9994bM19269c;
                                i26 = i33;
                                bArr9 = bArr;
                                i27 = i36;
                                c6489h0 = c6489h2;
                                bArr11 = bArr15;
                                bArr6 = bArr16;
                                i19 = i61;
                                i24 = i14;
                            }
                        }
                    }
                }
                break;
            case 1:
                BigInteger bigInteger = ((C1384s) this.f35952c).f5643d;
                int iBitLength = bigInteger.bitLength();
                int i174 = iBitLength >>> 2;
                while (true) {
                    BigInteger bigIntegerM2606d = AbstractC1062b.m2606d(iBitLength, (SecureRandom) this.f35951b);
                    if (bigIntegerM2606d.compareTo(InterfaceC5995a.f26860y0) >= 0 && bigIntegerM2606d.compareTo(bigInteger) < 0 && AbstractC5996a0.m13716l(bigIntegerM2606d) >= i174) {
                        return new C5250m(new C1402y(new C6014q(0).m13743w(((C1384s) this.f35952c).f5642c, bigIntegerM2606d), (C1384s) this.f35952c), new C1399x(bigIntegerM2606d, (C1384s) this.f35952c));
                    }
                }
                break;
            case 2:
            default:
                byte[] bArr26 = new byte[((C1380q1) this.f35952c).f5629b.m3053c()];
                ((SecureRandom) this.f35951b).nextBytes(bArr26);
                byte[] bArr27 = new byte[((C1380q1) this.f35952c).f5629b.m3053c()];
                ((SecureRandom) this.f35951b).nextBytes(bArr27);
                byte[] bArr28 = new byte[((C1380q1) this.f35952c).f5629b.m3053c()];
                ((SecureRandom) this.f35951b).nextBytes(bArr28);
                C1380q1 c1380q1 = (C1380q1) this.f35952c;
                AbstractC5603e abstractC5603eM3052b = c1380q1.f5629b.m3052b();
                abstractC5603eM3052b.mo13117g(bArr28);
                return new C5250m(new C1389t1(c1380q1, AbstractC1064d.m2652m(bArr28, (byte[]) new C0179d(abstractC5603eM3052b, bArr26, bArr28).f527f)), new C1386s1(c1380q1, bArr26, bArr27, bArr28, (byte[]) new C0179d(abstractC5603eM3052b, bArr26, bArr28).f527f));
            case 3:
                C10632a c10632aM19945b = C10632a.m19945b((C1358j0) this.f35952c);
                int i175 = c10632aM19945b.f42474d;
                byte[] bArr29 = new byte[i175];
                int i176 = c10632aM19945b.f42475e;
                byte[] bArr30 = new byte[i176];
                SecureRandom secureRandom2 = (SecureRandom) this.f35951b;
                int i177 = c10632aM19945b.f42480j;
                int i178 = c10632aM19945b.f42479i + i177;
                int i179 = i178 + 16;
                byte[] bArr31 = new byte[i179];
                secureRandom2.nextBytes(bArr31);
                byte[] bArrM2659t3 = AbstractC1064d.m2659t(0, i177, bArr31);
                byte[] bArrM2659t4 = AbstractC1064d.m2659t(i177, i178, bArr31);
                byte[] bArrM2659t5 = AbstractC1064d.m2659t(i178, i179, bArr31);
                byte[] bArr32 = new byte[16];
                C6489h0 c6489h3 = c10632aM19945b.f42485o;
                c6489h3.m14448k(0, bArrM2659t5.length, bArrM2659t5);
                c6489h3.mo12729h(0, 16, bArr32);
                short[] sArrMo336c = c10632aM19945b.f42486p.mo336c(0, bArr32);
                int i180 = c10632aM19945b.f42472b;
                int i181 = i180 * 32;
                byte[] bArr33 = new byte[i181];
                c6489h3.mo11226d((byte) 95);
                c6489h3.m14448k(0, bArrM2659t4.length, bArrM2659t4);
                c6489h3.mo12729h(0, i181, bArr33);
                short[] sArrM2628P = AbstractC1064d.m2628P(i181 / 2, bArr33);
                short[] sArrM19951g = c10632aM19945b.m19951g(sArrM2628P, 0, 8, i180);
                short[] sArrM19946e = C10632a.m19946e(sArrM19951g, i180);
                short[] sArrM19951g2 = c10632aM19945b.m19951g(sArrM2628P, i180 * 8, i180, 8);
                int i182 = c10632aM19945b.f42472b;
                byte[] bArrM19950f = c10632aM19945b.m19950f(c10632aM19945b.m19948c(c10632aM19945b.m19949d(sArrMo336c, i182, i182, sArrM19946e, 8), sArrM19951g2, i180, 8));
                System.arraycopy(bArr32, 0, bArr30, 0, 16);
                System.arraycopy(bArrM19950f, 0, bArr30, 16, i176 - 16);
                int i183 = c10632aM19945b.f42482l;
                byte[] bArr34 = new byte[i183];
                c6489h3.m14448k(0, i176, bArr30);
                c6489h3.mo12729h(0, i183, bArr34);
                System.arraycopy(bArrM2659t3, 0, bArr29, 0, i177);
                System.arraycopy(bArr30, 0, bArr29, i177, i176);
                int i184 = i177 + i176;
                for (short s22 : sArrM19951g) {
                    AbstractC1064d.m2635W(s22, bArr29, i184);
                    i184 += 2;
                }
                System.arraycopy(bArr34, 0, bArr29, i175 - i183, i183);
                return new C5250m(new C1364l0((C1358j0) this.f35952c, bArr30), new C1361k0((C1358j0) this.f35952c, bArr29));
            case 4:
                C5272a c5272aM12745d = C5272a.m12745d((C1397w0) this.f35952c, (SecureRandom) this.f35951b);
                byte[] bArr35 = new byte[32];
                c5272aM12745d.f24467a.nextBytes(bArr35);
                byte[][] bArrM12747b = c5272aM12745d.m12747b(bArr35);
                return new C5250m(new C1403y0((C1397w0) this.f35952c, bArrM12747b[0], bArrM12747b[6]), new C1400x0((C1397w0) this.f35952c, bArrM12747b[0], bArrM12747b[1], bArrM12747b[2], bArrM12747b[3], bArrM12747b[4], bArrM12747b[5], bArrM12747b[6], bArrM12747b[7]));
            case 5:
                C10894a c10894aM20284c = C10894a.m20284c((C1332a1) this.f35952c);
                SecureRandom secureRandom3 = (SecureRandom) this.f35951b;
                c10894aM20284c.getClass();
                byte[] bArr36 = new byte[32];
                byte[] bArr37 = new byte[32];
                secureRandom3.nextBytes(bArr36);
                secureRandom3.nextBytes(bArr37);
                byte[][] bArrM20288b = c10894aM20284c.m20288b(bArr36, bArr37);
                return new C5250m(new C1338c1((C1332a1) this.f35952c, bArrM20288b[0], bArrM20288b[1]), new C1335b1((C1332a1) this.f35952c, bArrM20288b[2], bArrM20288b[3], bArrM20288b[4], bArrM20288b[0], bArrM20288b[1], bArrM20288b[5]));
        }
    }

    /* JADX INFO: renamed from: v */
    public void m17584v(EnumC9499q enumC9499q, C1474v c1474v) {
        if (m17579o()) {
            Logger logger = (Logger) this.f35952c;
            Level level = (Level) this.f35951b;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(enumC9499q);
            sb2.append(" SETTINGS: ack=false settings=");
            EnumMap enumMap = new EnumMap(EnumC9500r.class);
            for (EnumC9500r enumC9500r : EnumC9500r.values()) {
                if (c1474v.m3305a(enumC9500r.m18660a())) {
                    enumMap.put(enumC9500r, Integer.valueOf(c1474v.f5947a[enumC9500r.m18660a()]));
                }
            }
            sb2.append(enumMap.toString());
            logger.log(level, sb2.toString());
        }
    }

    /* JADX INFO: renamed from: w */
    public void m17585w(EnumC9499q enumC9499q, int i11, long j11) {
        if (m17579o()) {
            ((Logger) this.f35952c).log((Level) this.f35951b, enumC9499q + " WINDOW_UPDATE: streamId=" + i11 + " windowSizeIncrement=" + j11);
        }
    }

    /* JADX INFO: renamed from: x */
    public Object m17586x(InputStream inputStream, Charset charset, Class cls) {
        String str;
        C3977g c3977g = (C3977g) this.f35952c;
        c3977g.getClass();
        C9433d c9433d = charset == null ? new C9433d(c3977g, new C5412a(new InputStreamReader(inputStream, StandardCharsets.UTF_8))) : new C9433d(c3977g, new C5412a(new InputStreamReader(inputStream, charset)));
        HashSet hashSet = (HashSet) this.f35951b;
        if (!hashSet.isEmpty()) {
            try {
                EnumC8946g enumC8946gM18248t = c9433d.m18248t();
                while (true) {
                    if (enumC8946gM18248t != EnumC8946g.FIELD_NAME) {
                        str = null;
                        break;
                    }
                    str = c9433d.f38832s;
                    c9433d.mo18241d();
                    if (hashSet.contains(str)) {
                        break;
                    }
                    c9433d.mo18246r();
                    enumC8946gM18248t = c9433d.mo18241d();
                }
                AbstractC12315b1.m21845a((str == null || c9433d.f38831f == EnumC8946g.END_OBJECT) ? false : true, "wrapper key(s) not found: %s", hashSet);
            } catch (Throwable th2) {
                c9433d.close();
                throw th2;
            }
        }
        return c9433d.m18242e(cls, true);
    }

    /* JADX INFO: renamed from: y */
    public void m17587y(C5165g c5165g, Object obj) {
        m17575j(1).put(c5165g, obj);
    }

    public /* synthetic */ C8473c(int i11, Object obj, Object obj2) {
        this.f35950a = i11;
        this.f35952c = obj;
        this.f35951b = obj2;
    }

    public /* synthetic */ C8473c(int i11, Object obj, Object obj2, boolean z9) {
        this.f35950a = i11;
        this.f35951b = obj;
        this.f35952c = obj2;
    }

    public C8473c(C1342e c1342e) {
        this.f35950a = 28;
        if (c1342e == null) {
            throw new NullPointerException("'privParams' cannot be null");
        }
        this.f35952c = c1342e;
        this.f35951b = C9994b.m19269c((C1339d) c1342e.f220b);
    }

    public C8473c(C1361k0 c1361k0) {
        this.f35950a = 29;
        if (c1361k0 == null) {
            throw new NullPointerException("'privParams' cannot be null");
        }
        this.f35952c = c1361k0;
        this.f35951b = C10632a.m19945b((C1358j0) c1361k0.f220b);
    }

    public C8473c(C3977g c3977g) {
        this.f35950a = 17;
        HashSet hashSet = new HashSet();
        c3977g.getClass();
        this.f35952c = c3977g;
        this.f35951b = new HashSet(hashSet);
    }

    public C8473c() {
        this.f35950a = 27;
        Level level = Level.FINE;
        Logger logger = Logger.getLogger(C9498p.class.getName());
        AbstractC12580pf.m22112i(level, "level");
        this.f35951b = level;
        AbstractC12580pf.m22112i(logger, "logger");
        this.f35952c = logger;
    }

    public C8473c(Function1 function1) {
        this.f35950a = 23;
        this.f35952c = function1;
        this.f35951b = new C9326q();
    }

    public C8473c(C8668t1 c8668t1, Object obj) {
        this.f35950a = 9;
        AbstractC12580pf.m22112i(c8668t1, IGPPDBInterface.IRequestQueue.FIELD_REQUEST_STATUS);
        this.f35952c = c8668t1;
        this.f35951b = obj;
    }

    public C8473c(Context context) {
        this.f35950a = 15;
        this.f35951b = null;
        this.f35952c = context;
    }

    public C8473c(Function2 function2, int i11) {
        this.f35950a = i11;
        switch (i11) {
            case 25:
                this.f35952c = function2;
                this.f35951b = new ConcurrentHashMap();
                break;
            default:
                this.f35952c = function2;
                this.f35951b = new C9326q();
                break;
        }
    }

    public C8473c(C8606a c8606a) {
        this.f35950a = 8;
        this.f35952c = c8606a;
    }

    public C8473c(EditText editText) {
        this.f35950a = 7;
        this.f35952c = editText;
        C8514i c8514i = new C8514i(editText);
        this.f35951b = c8514i;
        editText.addTextChangedListener(c8514i);
        if (C8506a.f36070b == null) {
            synchronized (C8506a.f36069a) {
                try {
                    if (C8506a.f36070b == null) {
                        C8506a c8506a = new C8506a();
                        try {
                            C8506a.f36071c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, C8506a.class.getClassLoader());
                        } catch (Throwable unused) {
                        }
                        C8506a.f36070b = c8506a;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        editText.setEditableFactory(C8506a.f36070b);
    }

    public C8473c(RunnableC8683y1 runnableC8683y1, ScheduledFuture scheduledFuture) {
        this.f35950a = 11;
        this.f35952c = runnableC8683y1;
        AbstractC12580pf.m22112i(scheduledFuture, "future");
        this.f35951b = scheduledFuture;
    }
}
