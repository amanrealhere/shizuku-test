package p504vm;

import android.content.Context;
import android.net.TrafficStats;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import aq.C0726b0;
import b50.AbstractC1064d;
import bd.C1106b;
import bo.C1152e;
import bo.C1154f;
import bw.C1219i;
import c20.AbstractC1500l;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.lib.episode.EternalContract;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.pen.ocr.C2885a;
import com.sec.spac.core.domain.model.Attestation;
import com.sec.spac.core.domain.model.AttestationPublicKey;
import com.sec.spac.core.domain.model.EncryptionHeader;
import com.sec.spac.shaded.google.protobuf.C3454h;
import com.sec.spac.shaded.google.protobuf.C3499s0;
import cz.AbstractC3601j;
import g50.C5072b;
import h00.C5265x;
import io.grpc.Metadata;
import io.grpc.stub.StreamObserver;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.zip.GZIPInputStream;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import kotlin.jvm.internal.Ref$BooleanRef;
import mu.AbstractC7313b0;
import mu.AbstractC7329l;
import mu.AbstractC7333p;
import mu.C7339v;
import okhttp3.Response;
import p008a7.C0154r0;
import p010a9.C0178c;
import p010a9.C0179d;
import p011aa.C0185a;
import p014aj.C0265c;
import p021ay.AbstractC0878d0;
import p079d0.C3676v0;
import p079d0.EnumC3670s0;
import p088d9.C3977g;
import p099dq.AbstractC4012c;
import p106dy.C4075x;
import p108e0.C4132n;
import p108e0.InterfaceC4157x0;
import p115e8.C4206c;
import p129ew.AbstractC4335v;
import p143f9.C4679l;
import p197ho.C5436f;
import p197ho.C5447q;
import p197ho.C5450t;
import p20.C8114d;
import p202hx.C5512w;
import p202hx.EnumC5487b;
import p202hx.InterfaceC5489c;
import p202hx.InterfaceC5493e;
import p271kx.C6445e;
import p271kx.C6452l;
import p295lx.AbstractC7022x;
import p312n1.C7441d;
import p316n5.C7480a;
import p324nn.AbstractC7563a;
import p324nn.C7567e;
import p327nv.AbstractC7661a;
import p328nw.AbstractC7664c;
import p328nw.C7662a;
import p328nw.C7665d;
import p328nw.C7667f;
import p328nw.C7678q;
import p328nw.C7679r;
import p328nw.EnumC7663b;
import p348on.C7886d;
import p358ov.AbstractC8051u;
import p359ow.C8055d;
import p376pp.C8243b;
import p376pp.C8245d;
import p389q8.C8540a;
import p389q8.C8544e;
import p403qr.AbstractC8608a1;
import p403qr.AbstractC8618d;
import p403qr.C8633i;
import p403qr.C8668t1;
import p403qr.C8676w0;
import p403qr.InterfaceC8620d1;
import p432rv.AbstractC9231w;
import p432rv.InterfaceC9216o0;
import p448sw.AbstractC9559j;
import p448sw.C9552c;
import p448sw.C9553d;
import p450t0.C9619a1;
import p450t0.C9629d;
import p450t0.C9664o0;
import p474u9.AbstractC10177l0;
import p474u9.AbstractC10267t7;
import p482un.C10384a;
import p482un.C10385b;
import p482un.C10386c;
import p488uv.C10467z;
import p489uw.C10469b;
import p489uw.C10473f;
import p511vw.AbstractC10811a;
import p511vw.AbstractC10835m;
import p511vw.C10823g;
import p511vw.C10838o;
import p513vy.AbstractC10860e0;
import p513vy.AbstractC10866h0;
import p513vy.C10852a0;
import p513vy.C10880s;
import p513vy.C10882u;
import p513vy.C10887z;
import p513vy.InterfaceC10859e;
import p522w9.AbstractC11117ig;
import p522w9.AbstractC11155kg;
import p522w9.AbstractC11174lg;
import p522w9.AbstractC11250pg;
import p522w9.AbstractC11433zg;
import p532wv.C11523a;
import p532wv.C11524b;
import p545x9.AbstractC11710e8;
import p554xk.C12033a;
import p556xn.AbstractC12036b;
import p564xv.AbstractC12109d;
import p566xx.AbstractC12151a;
import p566xx.AbstractC12165o;
import p570y0.C12188a;
import p578y9.AbstractC12505lc;
import p578y9.AbstractC12670uf;
import p592yp.C12820a;
import p598yy.C12901c;
import p624zy.C13224i;
import pw.C8291b0;
import pw.C8292b1;
import pw.C8308h;
import pw.C8314j0;
import pw.C8321n;
import pw.C8334t0;
import pw.C8339w;
import pw.C8344y0;
import pw.EnumC8313j;
import q00.AbstractC8471a;
import r00.C8818a;
import r00.C8820c;
import r00.C8821d;
import r00.C8822e;
import r50.AbstractC8858e;
import r50.AbstractC8868j;
import r50.InterfaceC8860f;
import r50.InterfaceC8870k;
import ru.EnumC9174a;
import rw.AbstractC9242d;
import rw.C9243e;
import rw.InterfaceC9244f;
import sn.AbstractC9469j;
import su.AbstractC9529c;
import tm.C9809a;
import tn.AbstractC9815f;
import tn.C9811b;
import tn.C9814e;
import tn.InterfaceC9812c;
import tn.InterfaceC9813d;
import tw.AbstractC9894b;
import tw.C9897e;
import tw.C9900h;
import vn.C10764b;
import vn.InterfaceC10765c;
import zw.AbstractC13195g;
import zw.C13189a0;
import zw.C13192d;
import zw.C13196h;
import zw.C13198j;
import zw.C13199k;
import zw.C13210v;
import zw.C13212x;

/* JADX INFO: renamed from: vm.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C10762a implements InterfaceC4157x0, StreamObserver, InterfaceC5489c, InterfaceC5493e, InterfaceC9813d {

    /* JADX INFO: renamed from: H */
    public static volatile C10762a f42932H;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42933a;

    /* JADX INFO: renamed from: b */
    public Object f42934b;

    /* JADX INFO: renamed from: c */
    public Object f42935c;

    /* JADX INFO: renamed from: d */
    public Object f42936d;

    /* JADX INFO: renamed from: e */
    public Object f42937e;

    /* JADX INFO: renamed from: f */
    public Object f42938f;

    /* JADX INFO: renamed from: s */
    public Object f42939s;

    public /* synthetic */ C10762a(int i11) {
        this.f42933a = i11;
    }

    /* JADX INFO: renamed from: C */
    public static /* synthetic */ List m20084C(C10762a c10762a, AbstractC1500l abstractC1500l, C7679r c7679r, Boolean bool, boolean z9, int i11) {
        boolean z11 = (i11 & 4) == 0;
        if ((i11 & 16) != 0) {
            bool = null;
        }
        return c10762a.m20090B(abstractC1500l, c7679r, z11, false, bool, (i11 & 32) != 0 ? false : z9);
    }

    /* JADX INFO: renamed from: D */
    public static C7679r m20085D(AbstractC10811a proto, InterfaceC9244f nameResolver, C0178c c0178c, EnumC5487b kind, boolean z9) {
        AbstractC6405j.m14278f(proto, "proto");
        AbstractC6405j.m14278f(nameResolver, "nameResolver");
        AbstractC6405j.m14278f(kind, "kind");
        if (proto instanceof C8321n) {
            C10823g c10823g = C9900h.f40568a;
            C9897e c9897eM19130a = C9900h.m19130a((C8321n) proto, nameResolver, c0178c);
            if (c9897eM19130a != null) {
                return AbstractC11433zg.m20691a(c9897eM19130a);
            }
        } else if (proto instanceof C8291b0) {
            C10823g c10823g2 = C9900h.f40568a;
            C9897e c9897eM19132c = C9900h.m19132c((C8291b0) proto, nameResolver, c0178c);
            if (c9897eM19132c != null) {
                return AbstractC11433zg.m20691a(c9897eM19132c);
            }
        } else if (proto instanceof C8314j0) {
            C10838o propertySignature = AbstractC9559j.f39252d;
            AbstractC6405j.m14277e(propertySignature, "propertySignature");
            C9553d c9553d = (C9553d) AbstractC11710e8.m20983a((AbstractC10835m) proto, propertySignature);
            if (c9553d != null) {
                int i11 = AbstractC7664c.f32112a[kind.ordinal()];
                if (i11 != 1) {
                    if (i11 == 2) {
                        if ((c9553d.f39211b & 8) != 8) {
                            return null;
                        }
                        C9552c c9552c = c9553d.f39215f;
                        AbstractC6405j.m14277e(c9552c, "getSetter(...)");
                        return new C7679r(nameResolver.getString(c9552c.f39202c).concat(nameResolver.getString(c9552c.f39203d)));
                    }
                    if (i11 == 3) {
                        return AbstractC11174lg.m20475a((C8314j0) proto, nameResolver, c0178c, true, true, z9);
                    }
                } else if (c9553d.m18704i()) {
                    C9552c c9552c2 = c9553d.f39214e;
                    AbstractC6405j.m14277e(c9552c2, "getGetter(...)");
                    return new C7679r(nameResolver.getString(c9552c2.f39202c).concat(nameResolver.getString(c9552c2.f39203d)));
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: E */
    public static C10762a m20086E(Context context) {
        synchronized (C10762a.class) {
            try {
                if (f42932H == null) {
                    f42932H = new C10762a(context);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f42932H;
    }

    /* JADX INFO: renamed from: u */
    public static C1154f m20087u(Map.Entry header) {
        AbstractC6405j.m14278f(header, "header");
        C1152e c1152eM2817x = C1154f.m2817x();
        C3454h c3454hM19538a = AbstractC10267t7.m19538a(((EncryptionHeader) header.getValue()).getNodeId());
        c1152eM2817x.m10468c();
        C1154f.m2816u((C1154f) c1152eM2817x.f19181b, c3454hM19538a);
        C3454h c3454hM19538a2 = AbstractC10267t7.m19538a(((EncryptionHeader) header.getValue()).getKeyId());
        c1152eM2817x.m10468c();
        C1154f.m2815t((C1154f) c1152eM2817x.f19181b, c3454hM19538a2);
        C3454h c3454hM19538a3 = AbstractC10267t7.m19538a(((EncryptionHeader) header.getValue()).getHeader());
        c1152eM2817x.m10468c();
        C1154f.m2814s((C1154f) c1152eM2817x.f19181b, c3454hM19538a3);
        return (C1154f) c1152eM2817x.m10466a();
    }

    /* JADX INFO: renamed from: v */
    public static final AbstractC13195g m20088v(C10762a c10762a, C10473f c10473f, Object obj) {
        AbstractC13195g abstractC13195gM22668b = C13196h.m22668b(obj, (C10467z) c10762a.f42936d);
        if (abstractC13195gM22668b != null) {
            return abstractC13195gM22668b;
        }
        String message = "Unsupported annotation argument: " + c10473f;
        AbstractC6405j.m14278f(message, "message");
        return new C13198j(message);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.CharSequence, java.lang.Object, java.lang.String, okhttp3.Response] */
    /* JADX INFO: renamed from: A */
    public void m20089A(C9811b c9811b, InterfaceC10765c interfaceC10765c, InterfaceC9812c interfaceC9812c) throws C7886d {
        InputStream c5072b;
        ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) this.f42938f;
        ArrayList arrayList = c9811b.f40261g;
        C1106b c1106b = (C1106b) this.f42934b;
        if (!((Predicate) this.f42935c).test(c9811b.f40255a)) {
            throw new C7886d(80300002, "Network is not allowed.");
        }
        TrafficStats.setThreadStatsTag(1);
        HashMap map = new HashMap();
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            map.put((String) arrayList.get(i11), (String) c9811b.f40262h.get(i11));
        }
        c1106b.m2768c(new C10386c(map, c9811b, 1));
        String str = c9811b.f40258d;
        Integer numValueOf = Integer.valueOf(c9811b.hashCode());
        ?? r11 = c9811b.f40255a;
        AbstractC12036b.m21477d(r11);
        c1106b.m2770e(String.format("[%s][%s][%s][%s]", str, numValueOf, r11, AbstractC9469j.f38908a.f38924k2.get()));
        InputStream inputStream = null;
        try {
            try {
                C0179d c0179d = new C0179d(14);
                c0179d.m425P(c9811b.f40255a);
                for (Map.Entry entry : map.entrySet()) {
                    c0179d.m433f((String) entry.getKey(), (String) entry.getValue());
                }
                interfaceC10765c.mo15974b(c0179d);
                C13224i c13224iM20105z = m20105z(c9811b, c0179d.m434g());
                try {
                    concurrentLinkedQueue.add(c13224iM20105z);
                    c1106b.m2770e("call is added.");
                    final Response responseM22686f = c13224iM20105z.m22686f();
                    try {
                        final int i12 = 0;
                        c1106b.m2768c(new Supplier() { // from class: vn.a
                            @Override // java.util.function.Supplier
                            public final Object get() {
                                switch (i12) {
                                    case 0:
                                        return "protocol: " + responseM22686f.f32776b;
                                    default:
                                        return "header : " + responseM22686f.f32780f;
                                }
                            }
                        });
                        int i13 = responseM22686f.f32778d;
                        AbstractC10866h0 abstractC10866h0 = responseM22686f.f32781s;
                        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                        treeMap.putAll((Map) responseM22686f.f32780f.m20262h().stream().filter(new C0265c(15)).collect(Collectors.toMap(new C10764b(0), new C2885a(10, responseM22686f))));
                        treeMap.put("HTTP_STATUS", Collections.singletonList(Integer.toString(i13)));
                        final int i14 = 1;
                        c1106b.m2768c(new Supplier() { // from class: vn.a
                            @Override // java.util.function.Supplier
                            public final Object get() {
                                switch (i14) {
                                    case 0:
                                        return "protocol: " + responseM22686f.f32776b;
                                    default:
                                        return "header : " + responseM22686f.f32780f;
                                }
                            }
                        });
                        if (Arrays.stream(AbstractC9815f.f40268a).anyMatch(new C9814e(Integer.valueOf(i13), 0))) {
                            String strM16615a = Response.m16615a("Content-Encoding", responseM22686f);
                            if (abstractC10866h0 != null) {
                                InputStream inputStreamMo13530e0 = abstractC10866h0.mo2500h().mo13530e0();
                                if (TextUtils.isEmpty(strM16615a) || !"gzip".equals(strM16615a.toLowerCase(Locale.getDefault()).trim())) {
                                    if (!TextUtils.isEmpty(strM16615a) && "br".equals(strM16615a.toLowerCase(Locale.getDefault()).trim())) {
                                        c1106b.m2768c(new C7567e(8));
                                        c5072b = new C5072b(inputStreamMo13530e0);
                                    }
                                    interfaceC9812c.mo5192b(treeMap, inputStreamMo13530e0);
                                } else {
                                    c1106b.m2768c(new C7567e(7));
                                    c5072b = new GZIPInputStream(inputStreamMo13530e0);
                                }
                                inputStreamMo13530e0 = c5072b;
                                inputStream = inputStreamMo13530e0;
                                interfaceC9812c.mo5192b(treeMap, inputStreamMo13530e0);
                            }
                        } else if (Arrays.stream(AbstractC9815f.f40269b).anyMatch(new C9814e(Integer.valueOf(i13), 1))) {
                            String strM16615a2 = Response.m16615a("Location", responseM22686f);
                            c1106b.m2770e("[" + c9811b.f40258d + "][" + c9811b.hashCode() + "][redirected]");
                            c1106b.m2768c(new C10385b(c9811b, strM16615a2, 1));
                            c9811b.f40255a = strM16615a2;
                            m20089A(c9811b, interfaceC10765c, interfaceC9812c);
                        } else {
                            InputStream inputStreamMo13530e1 = abstractC10866h0 != null ? abstractC10866h0.mo2500h().mo13530e0() : null;
                            ((C3977g) this.f42936d).getClass();
                            C3977g.m11416j(c9811b, treeMap, inputStreamMo13530e1);
                        }
                        try {
                            inputStream.close();
                        } catch (Throwable th2) {
                            AbstractC7563a.m16099a(th2);
                        }
                        try {
                            responseM22686f.close();
                        } catch (Throwable th3) {
                            AbstractC7563a.m16099a(th3);
                        }
                        try {
                            concurrentLinkedQueue.remove(c13224iM20105z);
                            c1106b.m2770e("call is removed.");
                        } catch (Throwable th4) {
                            th4.printStackTrace();
                            AbstractC7563a.m16099a(th4);
                        }
                    } catch (C7886d e2) {
                        e = e2;
                        throw e;
                    } catch (Throwable th5) {
                        th = th5;
                        throw new C7886d(60000004, "IOException occurred during network use.", th);
                    }
                } catch (C7886d e11) {
                    e = e11;
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Throwable th7) {
                try {
                    c9811b.close();
                } catch (Throwable th8) {
                    AbstractC7563a.m16099a(th8);
                }
                try {
                    r11.close();
                } catch (Throwable th9) {
                    AbstractC7563a.m16099a(th9);
                }
                try {
                    concurrentLinkedQueue.remove(null);
                    c1106b.m2770e("call is removed.");
                    throw th7;
                } catch (Throwable th10) {
                    th10.printStackTrace();
                    AbstractC7563a.m16099a(th10);
                    throw th7;
                }
            }
        } catch (C7886d e12) {
            throw e12;
        } catch (Throwable th11) {
            th = th11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002e  */
    /* JADX INFO: renamed from: B */
    public List m20090B(AbstractC1500l abstractC1500l, C7679r c7679r, boolean z9, boolean z11, Boolean bool, boolean z12) {
        List list;
        C11524b c11524bM20448a = AbstractC11155kg.m20448a(abstractC1500l, z9, z11, bool, z12, (C8055d) this.f42934b, (C9243e) this.f42939s);
        if (c11524bM20448a == null) {
            if (abstractC1500l instanceof C5512w) {
                InterfaceC9216o0 interfaceC9216o0 = (InterfaceC9216o0) ((C5512w) abstractC1500l).f6034d;
                C7678q c7678q = interfaceC9216o0 instanceof C7678q ? (C7678q) interfaceC9216o0 : null;
                if (c7678q != null) {
                    c11524bM20448a = c7678q.f32140a;
                } else {
                    c11524bM20448a = null;
                }
            } else {
                c11524bM20448a = null;
            }
        }
        return (c11524bM20448a == null || (list = (List) ((C7665d) ((C6445e) this.f42935c).invoke(c11524bM20448a)).f32113a.get(c7679r)) == null) ? C7339v.f30921a : list;
    }

    /* JADX INFO: renamed from: F */
    public boolean m20091F(C10469b c10469b) {
        C11524b c11524bM20530a;
        if (c10469b.m19757e() != null && AbstractC6405j.m14274b(c10469b.m19758f().m19776b(), "Container") && (c11524bM20530a = AbstractC11250pg.m20530a((C8055d) this.f42934b, c10469b, (C9243e) this.f42939s)) != null) {
            LinkedHashSet linkedHashSet = AbstractC7661a.f32107a;
            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            Class klass = c11524bM20530a.f44556a;
            AbstractC6405j.m14278f(klass, "klass");
            Annotation[] declaredAnnotations = klass.getDeclaredAnnotations();
            AbstractC6405j.m14277e(declaredAnnotations, "getDeclaredAnnotations(...)");
            for (Annotation annotation : declaredAnnotations) {
                AbstractC6405j.m14275c(annotation);
                if (AbstractC12109d.m21542a(AbstractC12670uf.m22192b(AbstractC12670uf.m22191a(annotation))).equals(AbstractC4335v.f21641b)) {
                    ref$BooleanRef.f28135a = true;
                }
            }
            if (ref$BooleanRef.f28135a) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: G */
    public C1219i m20092G(C10469b c10469b, InterfaceC9216o0 interfaceC9216o0, List result) {
        AbstractC6405j.m14278f(result, "result");
        return new C1219i(this, AbstractC9231w.m18479f((C10467z) this.f42936d, c10469b, (C0726b0) this.f42937e), c10469b, result, interfaceC9216o0);
    }

    /* JADX INFO: renamed from: H */
    public C1219i m20093H(C10469b c10469b, C11523a c11523a, List result) {
        AbstractC6405j.m14278f(result, "result");
        if (AbstractC7661a.f32107a.contains(c10469b)) {
            return null;
        }
        return m20092G(c10469b, c11523a, result);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0038  */
    /* JADX INFO: renamed from: I */
    public Object m20094I(AbstractC1500l abstractC1500l, C8314j0 c8314j0, EnumC5487b enumC5487b, AbstractC7022x abstractC7022x, Function2 function2) {
        Object objInvoke;
        C11524b c11524bM20448a = AbstractC11155kg.m20448a(abstractC1500l, true, true, AbstractC9242d.f38119B.mo337d(c8314j0.f35105d), C9900h.m19133d(c8314j0), (C8055d) this.f42934b, (C9243e) this.f42939s);
        if (c11524bM20448a == null) {
            if (abstractC1500l instanceof C5512w) {
                InterfaceC9216o0 interfaceC9216o0 = (InterfaceC9216o0) ((C5512w) abstractC1500l).f6034d;
                C7678q c7678q = interfaceC9216o0 instanceof C7678q ? (C7678q) interfaceC9216o0 : null;
                if (c7678q != null) {
                    c11524bM20448a = c7678q.f32140a;
                } else {
                    c11524bM20448a = null;
                }
            } else {
                c11524bM20448a = null;
            }
        }
        if (c11524bM20448a != null) {
            C9243e c9243e = (C9243e) c11524bM20448a.f44557b.f5164d;
            C9243e version = C7667f.f32120e;
            AbstractC6405j.m14278f(version, "version");
            C7679r c7679rM20085D = m20085D(c8314j0, (InterfaceC9244f) abstractC1500l.f6032b, (C0178c) abstractC1500l.f6033c, enumC5487b, c9243e.m18484a(version.f38113b, version.f38114c, version.f38115d));
            if (c7679rM20085D != null && (objInvoke = function2.invoke(((C6445e) this.f42935c).invoke(c11524bM20448a), c7679rM20085D)) != null) {
                if (AbstractC8051u.m17116a(abstractC7022x)) {
                    objInvoke = (AbstractC13195g) objInvoke;
                    if (objInvoke instanceof C13192d) {
                        return new C13189a0(((Number) ((C13192d) objInvoke).f48430a).byteValue());
                    }
                    if (objInvoke instanceof C13212x) {
                        return new C13189a0(((Number) ((C13212x) objInvoke).f48430a).shortValue());
                    }
                    if (objInvoke instanceof C13199k) {
                        return new C13189a0(((Number) ((C13199k) objInvoke).f48430a).intValue());
                    }
                    if (objInvoke instanceof C13210v) {
                        return new C13189a0(((Number) ((C13210v) objInvoke).f48430a).longValue());
                    }
                }
                return objInvoke;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: J */
    public List m20095J(AbstractC1500l abstractC1500l, AbstractC10811a abstractC10811a, EnumC5487b enumC5487b, int i11) {
        C7679r c7679rM20085D = m20085D(abstractC10811a, (InterfaceC9244f) abstractC1500l.f6032b, (C0178c) abstractC1500l.f6033c, enumC5487b, false);
        if (c7679rM20085D == null) {
            return C7339v.f30921a;
        }
        return m20084C(this, abstractC1500l, new C7679r(c7679rM20085D.f32141a + '@' + i11), null, false, 60);
    }

    /* JADX INFO: renamed from: K */
    public List m20096K(AbstractC1500l abstractC1500l, C8314j0 c8314j0, EnumC7663b enumC7663b) {
        C0178c c0178c = (C0178c) abstractC1500l.f6033c;
        InterfaceC9244f interfaceC9244f = (InterfaceC9244f) abstractC1500l.f6032b;
        Boolean boolMo337d = AbstractC9242d.f38119B.mo337d(c8314j0.f35105d);
        boolean zM19133d = C9900h.m19133d(c8314j0);
        if (enumC7663b == EnumC7663b.PROPERTY) {
            C7679r c7679rM20475a = AbstractC11174lg.m20475a(c8314j0, interfaceC9244f, c0178c, (40 & 8) == 0, (40 & 16) == 0, true);
            if (c7679rM20475a != null) {
                return m20084C(this, abstractC1500l, c7679rM20475a, boolMo337d, zM19133d, 8);
            }
        } else {
            C7679r c7679rM20475a2 = AbstractC11174lg.m20475a(c8314j0, interfaceC9244f, c0178c, (40 & 8) == 0, (40 & 16) == 0, true);
            if (c7679rM20475a2 != null) {
                if (AbstractC12165o.m21672s(c7679rM20475a2.f32141a, "$delegate", false) == (enumC7663b == EnumC7663b.DELEGATE_FIELD)) {
                    return m20090B(abstractC1500l, c7679rM20475a2, true, true, boolMo337d, zM19133d);
                }
            }
        }
        return C7339v.f30921a;
    }

    /* JADX INFO: renamed from: L */
    public C0179d m20097L() {
        C0179d c0179d = new C0179d(false);
        c0179d.f527f = new LinkedHashMap();
        c0179d.f523b = (C10882u) this.f42935c;
        c0179d.f524c = (String) this.f42934b;
        c0179d.f526e = (AbstractC10860e0) this.f42937e;
        Map map = (Map) this.f42938f;
        c0179d.f527f = map.isEmpty() ? new LinkedHashMap() : AbstractC7313b0.m15646m(map);
        c0179d.f525d = ((C10880s) this.f42936d).m20263j();
        return c0179d;
    }

    /* JADX INFO: renamed from: M */
    public InterfaceC8870k m20098M(Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr2, "methodAnnotations == null");
        List list = (List) this.f42937e;
        int iIndexOf = list.indexOf(null) + 1;
        int size = list.size();
        for (int i11 = iIndexOf; i11 < size; i11++) {
            InterfaceC8870k interfaceC8870kMo18135a = ((AbstractC8868j) list.get(i11)).mo18135a(type);
            if (interfaceC8870kMo18135a != null) {
                return interfaceC8870kMo18135a;
            }
        }
        StringBuilder sb2 = new StringBuilder("Could not locate RequestBody converter for ");
        sb2.append(type);
        sb2.append(".\n  Tried:");
        int size2 = list.size();
        while (iIndexOf < size2) {
            sb2.append("\n   * ");
            sb2.append(((AbstractC8868j) list.get(iIndexOf)).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb2.toString());
    }

    /* JADX INFO: renamed from: N */
    public InterfaceC8870k m20099N(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        List list = (List) this.f42937e;
        int iIndexOf = list.indexOf(null) + 1;
        int size = list.size();
        for (int i11 = iIndexOf; i11 < size; i11++) {
            InterfaceC8870k interfaceC8870kMo18136b = ((AbstractC8868j) list.get(i11)).mo18136b(type, annotationArr, this);
            if (interfaceC8870kMo18136b != null) {
                return interfaceC8870kMo18136b;
            }
        }
        StringBuilder sb2 = new StringBuilder("Could not locate ResponseBody converter for ");
        sb2.append(type);
        sb2.append(".\n  Tried:");
        int size2 = list.size();
        while (iIndexOf < size2) {
            sb2.append("\n   * ");
            sb2.append(((AbstractC8868j) list.get(iIndexOf)).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb2.toString());
    }

    /* JADX INFO: renamed from: O */
    public void m20100O(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        List list = (List) this.f42937e;
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((AbstractC8868j) list.get(i11)).getClass();
        }
    }

    @Override // tn.InterfaceC9813d
    /* JADX INFO: renamed from: a */
    public void mo19049a(C9811b c9811b, InterfaceC9812c interfaceC9812c) throws C7886d {
        synchronized (this.f42939s) {
        }
        m20089A(c9811b, new C7441d(24), interfaceC9812c);
    }

    @Override // p108e0.InterfaceC4157x0
    /* JADX INFO: renamed from: b */
    public boolean mo10865b() {
        return ((Boolean) ((C9619a1) this.f42937e).getValue()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003c  */
    @Override // p202hx.InterfaceC5493e
    /* JADX INFO: renamed from: c */
    public List mo12144c(AbstractC1500l abstractC1500l, AbstractC10811a callableProto, EnumC5487b kind, int i11, C8292b1 c8292b1) {
        int size;
        AbstractC6405j.m14278f(callableProto, "callableProto");
        AbstractC6405j.m14278f(kind, "kind");
        boolean z9 = callableProto instanceof C8291b0;
        int i12 = 0;
        if (z9) {
            size = ((C8291b0) callableProto).f34907V1.size();
        } else {
            size = callableProto instanceof C8314j0 ? ((C8314j0) callableProto).f35099V1.size() : 0;
        }
        if (z9) {
            int i13 = ((C8291b0) callableProto).f34912c;
            if ((i13 & 32) == 32 || (i13 & 64) == 64) {
                i12 = 1;
            }
        } else if (callableProto instanceof C8314j0) {
            int i14 = ((C8314j0) callableProto).f35104c;
            if ((i14 & 32) == 32 || (i14 & 64) == 64) {
                i12 = 1;
            }
        } else {
            if (!(callableProto instanceof C8321n)) {
                throw new UnsupportedOperationException("Unsupported message: " + callableProto.getClass());
            }
            C5512w c5512w = (C5512w) abstractC1500l;
            if (c5512w.f25346h == EnumC8313j.ENUM_CLASS) {
                i12 = 2;
            } else if (c5512w.f25347i) {
                i12 = 1;
            }
        }
        return m20095J(abstractC1500l, callableProto, kind, size + i12 + i11);
    }

    @Override // p202hx.InterfaceC5493e
    /* JADX INFO: renamed from: d */
    public List mo12145d(AbstractC1500l abstractC1500l, AbstractC10811a callableProto, EnumC5487b kind, int i11, C8292b1 c8292b1) {
        AbstractC6405j.m14278f(callableProto, "callableProto");
        AbstractC6405j.m14278f(kind, "kind");
        return m20095J(abstractC1500l, callableProto, kind, i11);
    }

    @Override // p202hx.InterfaceC5493e
    /* JADX INFO: renamed from: e */
    public List mo12146e(AbstractC1500l abstractC1500l, AbstractC10811a proto, EnumC5487b kind) {
        AbstractC6405j.m14278f(proto, "proto");
        AbstractC6405j.m14278f(kind, "kind");
        if (kind == EnumC5487b.PROPERTY) {
            return m20096K(abstractC1500l, (C8314j0) proto, EnumC7663b.PROPERTY);
        }
        C7679r c7679rM20085D = m20085D(proto, (InterfaceC9244f) abstractC1500l.f6032b, (C0178c) abstractC1500l.f6033c, kind, false);
        return c7679rM20085D == null ? C7339v.f30921a : m20084C(this, abstractC1500l, c7679rM20085D, null, false, 60);
    }

    @Override // p108e0.InterfaceC4157x0
    /* JADX INFO: renamed from: f */
    public Object mo10866f(EnumC3670s0 enumC3670s0, Function2 function2, AbstractC9529c abstractC9529c) {
        Object objM2372n = AbstractC0878d0.m2372n(new C0154r0(this, enumC3670s0, function2, null, 12), abstractC9529c);
        return objM2372n == EnumC9174a.COROUTINE_SUSPENDED ? objM2372n : Unit.f28134a;
    }

    @Override // tn.InterfaceC9813d
    /* JADX INFO: renamed from: g */
    public void mo19050g(C9811b c9811b, InterfaceC9812c interfaceC9812c) throws C7886d {
        synchronized (this.f42939s) {
        }
        m20089A(c9811b, new C10384a(c9811b), interfaceC9812c);
    }

    @Override // p202hx.InterfaceC5493e
    /* JADX INFO: renamed from: h */
    public ArrayList mo12147h(C5512w container) {
        AbstractC6405j.m14278f(container, "container");
        InterfaceC9216o0 interfaceC9216o0 = (InterfaceC9216o0) container.f6034d;
        C7678q c7678q = interfaceC9216o0 instanceof C7678q ? (C7678q) interfaceC9216o0 : null;
        C11524b c11524b = c7678q != null ? c7678q.f32140a : null;
        if (c11524b == null) {
            throw new IllegalStateException(("Class for loading annotations is not found: " + container.f25345g.m19754a()).toString());
        }
        ArrayList arrayList = new ArrayList(1);
        Class klass = c11524b.f44556a;
        AbstractC6405j.m14278f(klass, "klass");
        Annotation[] declaredAnnotations = klass.getDeclaredAnnotations();
        AbstractC6405j.m14277e(declaredAnnotations, "getDeclaredAnnotations(...)");
        for (Annotation annotation : declaredAnnotations) {
            AbstractC6405j.m14275c(annotation);
            Class clsM22192b = AbstractC12670uf.m22192b(AbstractC12670uf.m22191a(annotation));
            C1219i c1219iM20093H = m20093H(AbstractC12109d.m21542a(clsM22192b), new C11523a(annotation), arrayList);
            if (c1219iM20093H != null) {
                AbstractC12505lc.m22020c(c1219iM20093H, annotation, clsM22192b);
            }
        }
        return arrayList;
    }

    @Override // p202hx.InterfaceC5493e
    /* JADX INFO: renamed from: i */
    public ArrayList mo12148i(C8344y0 proto, InterfaceC9244f nameResolver) {
        AbstractC6405j.m14278f(proto, "proto");
        AbstractC6405j.m14278f(nameResolver, "nameResolver");
        Object objM20213k = proto.m20213k(AbstractC9559j.f39256h);
        AbstractC6405j.m14277e(objM20213k, "getExtension(...)");
        Iterable<C8308h> iterable = (Iterable) objM20213k;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(iterable, 10));
        for (C8308h c8308h : iterable) {
            AbstractC6405j.m14275c(c8308h);
            arrayList.add(((C4679l) this.f42938f).m12129A(c8308h, nameResolver));
        }
        return arrayList;
    }

    @Override // p202hx.InterfaceC5493e
    /* JADX INFO: renamed from: j */
    public List mo12149j(AbstractC1500l abstractC1500l, AbstractC10811a proto, EnumC5487b kind) {
        int size;
        AbstractC6405j.m14278f(proto, "proto");
        AbstractC6405j.m14278f(kind, "kind");
        if (proto instanceof C8291b0) {
            size = ((C8291b0) proto).f34907V1.size();
        } else {
            size = proto instanceof C8314j0 ? ((C8314j0) proto).f35099V1.size() : 0;
        }
        return m20095J(abstractC1500l, proto, kind, size);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.k] */
    @Override // p108e0.InterfaceC4157x0
    /* JADX INFO: renamed from: m */
    public float mo10869m(float f11) {
        return ((Number) ((AbstractC6406k) this.f42934b).invoke(Float.valueOf(f11))).floatValue();
    }

    @Override // p202hx.InterfaceC5489c
    /* JADX INFO: renamed from: n */
    public Object mo12150n(AbstractC1500l abstractC1500l, C8314j0 proto, AbstractC7022x abstractC7022x) {
        AbstractC6405j.m14278f(proto, "proto");
        return m20094I(abstractC1500l, proto, EnumC5487b.PROPERTY_GETTER, abstractC7022x, C7662a.f32109b);
    }

    @Override // p202hx.InterfaceC5493e
    /* JADX INFO: renamed from: o */
    public List mo12151o(AbstractC1500l abstractC1500l, C8314j0 proto) {
        AbstractC6405j.m14278f(proto, "proto");
        return m20096K(abstractC1500l, proto, EnumC7663b.DELEGATE_FIELD);
    }

    @Override // io.grpc.stub.StreamObserver
    public void onCompleted() {
        ((AbstractC8618d) this.f42935c).mo12320y((C8668t1) this.f42939s, (Metadata) this.f42938f);
    }

    @Override // io.grpc.stub.StreamObserver
    public void onError(Throwable th2) {
        AbstractC4012c.m11452d("OhttpResponseObserver", "onError", th2);
        ((AbstractC8618d) this.f42935c).mo12320y(C8668t1.m17836e(th2), (Metadata) this.f42938f);
    }

    @Override // io.grpc.stub.StreamObserver
    public void onNext(Object obj) {
        C5436f value = (C5436f) obj;
        C7480a c7480a = (C7480a) this.f42936d;
        AbstractC8618d abstractC8618d = (AbstractC8618d) this.f42935c;
        AbstractC6405j.m14278f(value, "value");
        boolean z9 = false;
        if (value.m12973C()) {
            byte[] bArrM10584v = value.m12979x().m10584v();
            C4206c c4206c = (C4206c) this.f42934b;
            c4206c.getClass();
            C9809a c9809a = new C9809a(15, z9);
            C8822e c8822e = (C8822e) c4206c.f21320b;
            byte[] bArrM2647h = AbstractC1064d.m2647h(c8822e.f36786f);
            AbstractC6405j.m14277e(bArrM2647h, "getEncapsulation(...)");
            int length = bArrM10584v.length;
            Charset charset = StandardCharsets.UTF_8;
            byte[] bArrM18067a = ((C8820c) c8822e.f3520c).m18067a(length, "sec", (byte[]) c8822e.f3521d, (byte[]) c8822e.f3522e, AbstractC8471a.m17564y(charset, "UTF_8", "application/ohttp-arcane", charset, "getBytes(...)"));
            byte[] bArr = new byte[bArrM2647h.length + length];
            System.arraycopy(bArrM2647h, 0, bArr, 0, bArrM2647h.length);
            System.arraycopy(bArrM10584v, 0, bArr, bArrM2647h.length, length);
            byte[] bArrM17599b = ((C8820c) c8822e.f3520c).f36780a.m17599b(bArr, bArrM18067a);
            byte[] bytes = "key".getBytes(charset);
            AbstractC6405j.m14277e(bytes, "getBytes(...)");
            byte[] bArrM2229O = c8822e.m2229O(16, bArrM17599b, bytes);
            byte[] bytes2 = "nonce".getBytes(charset);
            AbstractC6405j.m14277e(bytes2, "getBytes(...)");
            c9809a.f40245b = new C8818a(bArrM2229O, c8822e.m2229O(12, bArrM17599b, bytes2));
            this.f42937e = c9809a;
            return;
        }
        if (value.m12971A()) {
            byte[] bArrM10584v2 = value.m12977v().m10584v();
            try {
                C9809a c9809a2 = (C9809a) this.f42937e;
                if (c9809a2 == null) {
                    throw new C8243b("StreamingResponseDecapsulator is not initialized", 800300, 4);
                }
                abstractC8618d.mo12318A(((InterfaceC8620d1) c7480a.f31300g).mo12325a(new ByteArrayInputStream(c9809a2.m19045w(bArrM10584v2))));
                return;
            } catch (C5265x e2) {
                String message = e2.getMessage();
                throw new C8243b(800008, message != null ? message : "", e2);
            }
        }
        if (value.m12981z()) {
            abstractC8618d.mo12318A(((InterfaceC8620d1) c7480a.f31300g).mo12325a(new ByteArrayInputStream(value.m12976u().m10584v())));
            return;
        }
        if (value.m12972B()) {
            byte[] bArrM10584v3 = value.m12978w().m10584v();
            try {
                C9809a c9809a3 = (C9809a) this.f42937e;
                if (c9809a3 == null) {
                    throw new C8243b("StreamingResponseDecapsulator is not initialized", 800300, 4);
                }
                Map mapM12994s = C5447q.m12993t(c9809a3.m19045w(bArrM10584v3)).m12994s();
                AbstractC6405j.m14277e(mapM12994s, "getOriginResponseHeaderMap(...)");
                Metadata metadata = new Metadata();
                for (Map.Entry entry : mapM12994s.entrySet()) {
                    String str = (String) entry.getKey();
                    String str2 = (String) entry.getValue();
                    C8633i c8633i = Metadata.f25846e;
                    BitSet bitSet = AbstractC8608a1.f36298d;
                    metadata.m13231h(new C8676w0(str, c8633i), str2);
                }
                abstractC8618d.mo12321z(metadata);
                return;
            } catch (C3499s0 e11) {
                String message2 = e11.getMessage();
                throw new C8245d(800009, message2 != null ? message2 : "", e11);
            } catch (C5265x e12) {
                String message3 = e12.getMessage();
                throw new C8243b(800008, message3 != null ? message3 : "", e12);
            }
        }
        if (!value.m12974D()) {
            throw new C8243b(800300, 7, "Unexpected response type", false);
        }
        byte[] bArrM10584v4 = value.m12980y().m10584v();
        try {
            C9809a c9809a4 = (C9809a) this.f42937e;
            if (c9809a4 == null) {
                throw new C8243b("StreamingResponseDecapsulator is not initialized", 800300, 4);
            }
            C5450t c5450tM12995v = C5450t.m12995v(c9809a4.m19045w(bArrM10584v4));
            int iM12997t = c5450tM12995v.m12997t();
            this.f42938f = AbstractC11117ig.m20414a(c5450tM12995v.m12998u());
            try {
                C8668t1 c8668t1M17835d = C8668t1.m17835d(iM12997t);
                String strM12996s = c5450tM12995v.m12996s();
                if (strM12996s != null && strM12996s.length() != 0) {
                    c8668t1M17835d = c8668t1M17835d.m17841h(c5450tM12995v.m12996s());
                }
                this.f42939s = c8668t1M17835d;
            } catch (IllegalArgumentException e13) {
                AbstractC4012c.m11454f("OhttpResponseObserver", "Could not parse gRPC status trailer.", e13);
                this.f42939s = C8668t1.f36451g.m17841h("Invalid gRPC status received").m17840g(e13);
            }
        } catch (C3499s0 e14) {
            String message4 = e14.getMessage();
            throw new C8245d(800009, message4 != null ? message4 : "", e14);
        } catch (C5265x e15) {
            String message5 = e15.getMessage();
            throw new C8243b(800008, message5 != null ? message5 : "", e15);
        }
    }

    /* JADX INFO: renamed from: p */
    public C1154f m20101p(Attestation attestation) {
        byte[] bArrM10216b;
        AbstractC6405j.m14278f(attestation, "attestation");
        AttestationPublicKey attestationPublicKeyM10284b = attestation.getBundle().getReportData().getEncapsulationKey();
        if (attestationPublicKeyM10284b == null || (bArrM10216b = attestationPublicKeyM10284b.getKeyBytes()) == null) {
            bArrM10216b = new byte[0];
        }
        if (bArrM10216b.length == 0) {
            byte[] bytes = attestation.getKeyId();
            AbstractC6405j.m14278f(bytes, "bytes");
            AbstractC2834b.m8480A("HPKE public key is empty in AttestationBundle for node ID: ", AbstractC7329l.m15670D(bytes, "", new C12033a(2), 30), "E2EEHelper", null);
            return null;
        }
        C8114d c8114d = (C8114d) this.f42937e;
        byte b9 = attestation.getKeyId()[0];
        byte[] data = (byte[]) this.f42938f;
        c8114d.getClass();
        AbstractC6405j.m14278f(data, "data");
        C8821d c8821d = (C8821d) c8114d.f34309b;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(7);
        byteBufferAllocate.put(b9);
        byteBufferAllocate.putShort((short) 16);
        byteBufferAllocate.putShort((short) 1);
        byteBufferAllocate.putShort((short) 1);
        byte[] bArrArray = byteBufferAllocate.array();
        AbstractC6405j.m14277e(bArrArray, "array(...)");
        Charset charset = AbstractC12151a.f46090a;
        byte[] bytes2 = "message/protobuf chunked request".getBytes(charset);
        AbstractC6405j.m14277e(bytes2, "getBytes(...)");
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(bytes2.length + bArrArray.length + 1);
        byte[] bytes3 = "message/protobuf chunked request".getBytes(charset);
        AbstractC6405j.m14277e(bytes3, "getBytes(...)");
        byteBufferAllocate2.put(bytes3);
        byteBufferAllocate2.put((byte) 0);
        byteBufferAllocate2.put(bArrArray);
        byte[] bArrArray2 = byteBufferAllocate2.array();
        AbstractC6405j.m14277e(bArrArray2, "array(...)");
        C8822e c8822eM18070b = c8821d.m18070b(c8821d.m18069a(bArrM10216b), bArrArray2);
        byte[] bytes4 = "final".getBytes(charset);
        AbstractC6405j.m14277e(bytes4, "getBytes(...)");
        byte[] bArrM18064c = ((C8818a) c8822eM18070b.f3519b).m18064c(true, bytes4, data, data.length);
        byte[] bArrM2647h = AbstractC1064d.m2647h(c8822eM18070b.f36786f);
        AbstractC6405j.m14277e(bArrM2647h, "getEncapsulation(...)");
        ByteBuffer byteBufferAllocate3 = ByteBuffer.allocate(bArrM2647h.length + 7 + bArrM18064c.length);
        byteBufferAllocate3.put(b9);
        byteBufferAllocate3.putShort((short) 16);
        byteBufferAllocate3.putShort((short) 1);
        byteBufferAllocate3.putShort((short) 1);
        byteBufferAllocate3.put(bArrM2647h);
        byteBufferAllocate3.put(bArrM18064c);
        byte[] bArrArray3 = byteBufferAllocate3.array();
        AbstractC6405j.m14277e(bArrArray3, "array(...)");
        byte[] bytes5 = attestation.getKeyId();
        AbstractC6405j.m14278f(bytes5, "bytes");
        String strM15670D = AbstractC7329l.m15670D(bytes5, "", new C12033a(2), 30);
        EncryptionHeader encryptionHeader = new EncryptionHeader(attestation.getKeyId(), attestation.getNodeId(), bArrArray3, c8822eM18070b);
        ((HashMap) this.f42939s).put(strM15670D, encryptionHeader);
        return m20087u(new C12188a(1, strM15670D, encryptionHeader));
    }

    @Override // p202hx.InterfaceC5493e
    /* JADX INFO: renamed from: q */
    public ArrayList mo12152q(C8334t0 proto, InterfaceC9244f nameResolver) {
        AbstractC6405j.m14278f(proto, "proto");
        AbstractC6405j.m14278f(nameResolver, "nameResolver");
        Object objM20213k = proto.m20213k(AbstractC9559j.f39254f);
        AbstractC6405j.m14277e(objM20213k, "getExtension(...)");
        Iterable<C8308h> iterable = (Iterable) objM20213k;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(iterable, 10));
        for (C8308h c8308h : iterable) {
            AbstractC6405j.m14275c(c8308h);
            arrayList.add(((C4679l) this.f42938f).m12129A(c8308h, nameResolver));
        }
        return arrayList;
    }

    @Override // p202hx.InterfaceC5493e
    /* JADX INFO: renamed from: r */
    public List mo12153r(AbstractC1500l container, C8339w c8339w) {
        AbstractC6405j.m14278f(container, "container");
        String string = ((InterfaceC9244f) container.f6032b).getString(c8339w.f35315d);
        String desc = AbstractC9894b.m19128b(((C5512w) container).f25345g.m19755b());
        AbstractC6405j.m14278f(desc, "desc");
        return m20084C(this, container, new C7679r(string + '#' + desc), null, false, 60);
    }

    @Override // p202hx.InterfaceC5493e
    /* JADX INFO: renamed from: s */
    public List mo12154s(AbstractC1500l abstractC1500l, C8314j0 proto) {
        AbstractC6405j.m14278f(proto, "proto");
        return m20096K(abstractC1500l, proto, EnumC7663b.BACKING_FIELD);
    }

    @Override // p202hx.InterfaceC5489c
    /* JADX INFO: renamed from: t */
    public Object mo12155t(AbstractC1500l abstractC1500l, C8314j0 proto, AbstractC7022x abstractC7022x) {
        AbstractC6405j.m14278f(proto, "proto");
        return m20094I(abstractC1500l, proto, EnumC5487b.PROPERTY, abstractC7022x, C7662a.f32110c);
    }

    public String toString() {
        switch (this.f42933a) {
            case 9:
                Map map = (Map) this.f42938f;
                StringBuilder sb2 = new StringBuilder("Request{method=");
                sb2.append((String) this.f42934b);
                sb2.append(", url=");
                sb2.append((C10882u) this.f42935c);
                C10880s c10880s = (C10880s) this.f42936d;
                if (c10880s.size() != 0) {
                    sb2.append(", headers=[");
                    int i11 = 0;
                    for (Object obj : c10880s) {
                        int i12 = i11 + 1;
                        if (i11 < 0) {
                            AbstractC7333p.m15785o();
                            throw null;
                        }
                        Pair pair = (Pair) obj;
                        String str = (String) pair.f28131a;
                        String str2 = (String) pair.f28132b;
                        if (i11 > 0) {
                            sb2.append(ArcCommonLog.TAG_COMMA);
                        }
                        sb2.append(str);
                        sb2.append(':');
                        sb2.append(str2);
                        i11 = i12;
                    }
                    sb2.append(']');
                }
                if (!map.isEmpty()) {
                    sb2.append(", tags=");
                    sb2.append(map);
                }
                sb2.append('}');
                String string = sb2.toString();
                AbstractC6405j.m14277e(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            default:
                return super.toString();
        }
    }

    /* JADX INFO: renamed from: w */
    public void m20102w(String str, String str2) {
        HashMap map = (HashMap) this.f42939s;
        if (map == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map.put(str, str2);
    }

    /* JADX INFO: renamed from: x */
    public C8540a m20103x() {
        String strM19441g = ((String) this.f42934b) == null ? " transportName" : "";
        if (((C8544e) this.f42936d) == null) {
            strM19441g = strM19441g.concat(" encodedPayload");
        }
        if (((Long) this.f42937e) == null) {
            strM19441g = AbstractC10177l0.m19441g(strM19441g, " eventMillis");
        }
        if (((Long) this.f42938f) == null) {
            strM19441g = AbstractC10177l0.m19441g(strM19441g, " uptimeMillis");
        }
        if (((HashMap) this.f42939s) == null) {
            strM19441g = AbstractC10177l0.m19441g(strM19441g, " autoMetadata");
        }
        if (strM19441g.isEmpty()) {
            return new C8540a((String) this.f42934b, (Integer) this.f42935c, (C8544e) this.f42936d, ((Long) this.f42937e).longValue(), ((Long) this.f42938f).longValue(), (HashMap) this.f42939s);
        }
        throw new IllegalStateException("Missing required properties:".concat(strM19441g));
    }

    /* JADX INFO: renamed from: y */
    public InterfaceC8860f m20104y(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "returnType == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        List list = (List) this.f42938f;
        int iIndexOf = list.indexOf(null) + 1;
        int size = list.size();
        for (int i11 = iIndexOf; i11 < size; i11++) {
            InterfaceC8860f interfaceC8860fMo18139a = ((AbstractC8858e) list.get(i11)).mo18139a(type, annotationArr);
            if (interfaceC8860fMo18139a != null) {
                return interfaceC8860fMo18139a;
            }
        }
        StringBuilder sb2 = new StringBuilder("Could not locate call adapter for ");
        sb2.append(type);
        sb2.append(".\n  Tried:");
        int size2 = list.size();
        while (iIndexOf < size2) {
            sb2.append("\n   * ");
            sb2.append(((AbstractC8858e) list.get(iIndexOf)).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb2.toString());
    }

    /* JADX INFO: renamed from: z */
    public C13224i m20105z(C9811b c9811b, C10762a c10762a) {
        C10852a0 c10852a0 = (C10852a0) this.f42937e;
        int i11 = c9811b.f40256b;
        if (i11 == 60000) {
            return c10852a0.m20227b(c10762a);
        }
        C10887z c10887zM20226a = c10852a0.m20226a();
        long j11 = i11;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c10887zM20226a.m20280a(j11, timeUnit);
        c10887zM20226a.m20281b(j11, timeUnit);
        c10887zM20226a.m20282c(j11, timeUnit);
        return new C10852a0(c10887zM20226a).m20227b(c10762a);
    }

    public C10762a(C4206c hpkeSenderCipherSuite, AbstractC8618d responseListener, C7480a method) {
        this.f42933a = 4;
        AbstractC6405j.m14278f(hpkeSenderCipherSuite, "hpkeSenderCipherSuite");
        AbstractC6405j.m14278f(responseListener, "responseListener");
        AbstractC6405j.m14278f(method, "method");
        this.f42934b = hpkeSenderCipherSuite;
        this.f42935c = responseListener;
        this.f42936d = method;
    }

    public C10762a(List attestations) {
        this.f42933a = 12;
        AbstractC6405j.m14278f(attestations, "attestations");
        byte[] bArr = new byte[16];
        new SecureRandom().nextBytes(bArr);
        this.f42938f = bArr;
        this.f42934b = "";
        this.f42939s = new HashMap();
        AbstractC4012c.m11453e("E2EEHelper", "Init E2EEHelper");
        C12820a c12820a = new C12820a(1);
        byte[] bArr2 = new byte[12];
        new SecureRandom().nextBytes(bArr2);
        c12820a.f47409c = bArr2;
        c12820a.f47410d = new SecretKeySpec(bArr, "AES");
        this.f42935c = c12820a;
        this.f42937e = new C8114d(20);
        Iterator it = attestations.iterator();
        while (it.hasNext()) {
            m20101p((Attestation) it.next());
        }
    }

    public C10762a(Set set, String str, String str2) {
        this.f42933a = 3;
        Set setUnmodifiableSet = set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
        this.f42936d = setUnmodifiableSet;
        Map map = Collections.EMPTY_MAP;
        this.f42934b = str;
        this.f42935c = str2;
        this.f42938f = C0185a.f557b;
        HashSet hashSet = new HashSet(setUnmodifiableSet);
        Iterator it = map.values().iterator();
        if (!it.hasNext()) {
            this.f42937e = Collections.unmodifiableSet(hashSet);
            return;
        }
        throw AbstractC2834b.m8490g(it);
    }

    public C10762a(Context context) {
        String simOperator;
        this.f42933a = 0;
        this.f42938f = "";
        this.f42939s = "";
        this.f42934b = context.getResources().getConfiguration().locale.getLanguage();
        this.f42935c = Build.VERSION.RELEASE;
        this.f42936d = Build.MODEL;
        this.f42937e = Build.VERSION.INCREMENTAL;
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(EternalContract.DEVICE_TYPE_PHONE);
        if (telephonyManager == null || telephonyManager.getSimState() != 5 || (simOperator = telephonyManager.getSimOperator()) == null || simOperator.length() < 3) {
            return;
        }
        this.f42938f = simOperator.substring(0, 3);
        this.f42939s = simOperator.substring(3);
    }

    public C10762a(C10467z c10467z, C0726b0 c0726b0, C6452l c6452l, C8055d c8055d) {
        this.f42933a = 5;
        this.f42933a = 5;
        this.f42934b = c8055d;
        this.f42935c = c6452l.m14338b(new C4075x(19, this));
        this.f42936d = c10467z;
        this.f42937e = c0726b0;
        this.f42938f = new C4679l(c10467z, c0726b0);
        this.f42939s = C9243e.f38160g;
    }

    public C10762a(C10882u url, String method, C10880s c10880s, AbstractC10860e0 abstractC10860e0, Map map) {
        this.f42933a = 9;
        AbstractC6405j.m14278f(url, "url");
        AbstractC6405j.m14278f(method, "method");
        this.f42935c = url;
        this.f42934b = method;
        this.f42936d = c10880s;
        this.f42937e = abstractC10860e0;
        this.f42938f = map;
    }

    public C10762a(Predicate predicate) {
        this.f42933a = 8;
        this.f42934b = new C1106b("OkHttpNetworkImpl");
        this.f42936d = new C3977g(14);
        C10887z c10887z = new C10887z();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c10887z.m20280a(60000L, timeUnit);
        c10887z.m20281b(60000L, timeUnit);
        c10887z.m20282c(60000L, timeUnit);
        c10887z.f43363f = false;
        this.f42937e = new C10852a0(c10887z);
        this.f42938f = new ConcurrentLinkedQueue();
        this.f42939s = new Object();
        this.f42935c = predicate;
    }

    public C10762a(InterfaceC10859e interfaceC10859e, C10882u c10882u, List list, List list2, Executor executor) {
        this.f42933a = 7;
        this.f42934b = new ConcurrentHashMap();
        this.f42935c = interfaceC10859e;
        this.f42936d = c10882u;
        this.f42937e = list;
        this.f42938f = list2;
        this.f42939s = executor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C10762a(Function1 function1) {
        this.f42933a = 2;
        this.f42934b = (AbstractC6406k) function1;
        this.f42935c = new C4132n(this);
        this.f42936d = new C3676v0();
        Boolean bool = Boolean.FALSE;
        C9664o0 c9664o0 = C9664o0.f39924f;
        this.f42937e = C9629d.m18748F(bool, c9664o0);
        this.f42938f = C9629d.m18748F(bool, c9664o0);
        this.f42939s = C9629d.m18748F(bool, c9664o0);
    }

    public C10762a(C12901c taskRunner) {
        this.f42933a = 1;
        AbstractC6405j.m14278f(taskRunner, "taskRunner");
        this.f42935c = taskRunner;
        this.f42939s = AbstractC3601j.f19477a;
    }
}
