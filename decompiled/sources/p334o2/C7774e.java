package p334o2;

import a10.C0009b;
import at.C0776a;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import kotlinx.coroutines.Job;
import lt.C6845c;
import lt.C6846d;
import p010a9.C0179d;
import p021ay.AbstractC0878d0;
import p021ay.C0904m;
import p076cs.InterfaceC3530d;
import p077ct.C3542c;
import p077ct.C3548i;
import p081d2.ChoreographerFrameCallbackC3803u0;
import p131ey.C4410q1;
import p154fs.AbstractC4876v;
import p154fs.InterfaceC4875u;
import p299m1.InterfaceC7042c0;
import p306m8.C7238b;
import p333o1.InterfaceC7765d;
import p355os.AbstractC7972b;
import p364p1.C8100b;
import p450t0.C9653k1;
import p450t0.C9675s;
import p450t0.C9693y;
import p450t0.EnumC9644h1;
import p508vs.C10800o;
import p517w1.C10916u;
import p522w9.AbstractC11153ke;
import p522w9.AbstractC11172le;
import p522w9.AbstractC11210ne;
import p561xs.C12085a;
import p566xx.AbstractC12151a;
import p595ys.AbstractC12881f;
import p595ys.AbstractC12883h;
import p595ys.AbstractC12886k;
import p595ys.C12878c;
import p595ys.EnumC12880e;
import p595ys.EnumC12882g;
import p595ys.EnumC12889n;
import p619zr.C13177c;
import p619zr.C13178d;
import ws.C11467c;
import ws.C11478h0;
import ws.EnumC11514z0;

/* JADX INFO: renamed from: o2.e */
/* JADX INFO: loaded from: classes.dex */
public final class C7774e extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f32529b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f32530c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7774e(int i11, Object obj) {
        super(1);
        this.f32529b = i11;
        this.f32530c = obj;
    }

    /* JADX WARN: Type inference failed for: r7v10, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.k] */
    /* JADX WARN: Type inference failed for: r7v12, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.k] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws IOException, C0776a {
        int iM15046l = 0;
        switch (this.f32529b) {
            case 0:
                C7787r c7787r = (C7787r) obj;
                return ((C7775f) this.f32530c).m16453a(new C7787r(null, c7787r.f32551b, c7787r.f32552c, c7787r.f32553d, c7787r.f32554e)).f32555a;
            case 1:
                byte bByteValue = ((Number) obj).byteValue();
                StringBuilder sb2 = (StringBuilder) this.f32530c;
                if (bByteValue == 32) {
                    sb2.append("%20");
                } else if (AbstractC7972b.f33844a.contains(Byte.valueOf(bByteValue)) || AbstractC7972b.f33846c.contains(Byte.valueOf(bByteValue))) {
                    sb2.append((char) bByteValue);
                } else {
                    sb2.append(AbstractC7972b.m17038a(bByteValue));
                }
                return Unit.f28134a;
            case 2:
                InterfaceC7765d interfaceC7765d = (InterfaceC7765d) obj;
                C8100b c8100b = (C8100b) this.f32530c;
                InterfaceC7042c0 interfaceC7042c0 = c8100b.f34239l;
                if (c8100b.f34241n && c8100b.f34249v && interfaceC7042c0 != null) {
                    ?? r11 = c8100b.f34231d;
                    C7238b c7238bMo3201Q = interfaceC7765d.mo3201Q();
                    long jM15570w = c7238bMo3201Q.m15570w();
                    c7238bMo3201Q.m15564q().save();
                    try {
                        ((C7238b) ((C0009b) c7238bMo3201Q.f30697b).f33b).m15564q().mo15245c(interfaceC7042c0);
                        r11.invoke(interfaceC7765d);
                    } finally {
                        c7238bMo3201Q.m15564q().mo15256n();
                        c7238bMo3201Q.m15550K(jM15570w);
                    }
                } else {
                    c8100b.f34231d.invoke(interfaceC7765d);
                }
                return Unit.f28134a;
            case 3:
                C9693y.f40014b.removeFrameCallback((ChoreographerFrameCallbackC3803u0) this.f32530c);
                return Unit.f28134a;
            case 4:
                Throwable th2 = (Throwable) obj;
                CancellationException cancellationExceptionM2359a = AbstractC0878d0.m2359a("Recomposer effect job completed", th2);
                C9653k1 c9653k1 = (C9653k1) this.f32530c;
                synchronized (c9653k1.f39838b) {
                    try {
                        Job job = c9653k1.f39839c;
                        if (job != null) {
                            c9653k1.f39854r.setValue(EnumC9644h1.ShuttingDown);
                            C4410q1 c4410q1 = C9653k1.f39835v;
                            job.mo2419e(cancellationExceptionM2359a);
                            c9653k1.f39851o = null;
                            job.mo2405J(new C3542c(26, c9653k1, th2));
                        } else {
                            c9653k1.f39840d = cancellationExceptionM2359a;
                            c9653k1.f39854r.setValue(EnumC9644h1.ShutDown);
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return Unit.f28134a;
            case 5:
                ((C9675s) this.f32530c).m18961v(obj);
                return Unit.f28134a;
            case 6:
                ((C10800o) this.f32530c).m20138t();
                return Unit.f28134a;
            case 7:
                Throwable th4 = (Throwable) obj;
                C10916u c10916u = (C10916u) this.f32530c;
                C0904m c0904m = c10916u.f43506c;
                if (c0904m != null) {
                    c0904m.mo2443w(th4);
                }
                c10916u.f43506c = null;
                return Unit.f28134a;
            case 8:
                C6845c sendHandshakeRecord = (C6845c) obj;
                AbstractC6405j.m14278f(sendHandshakeRecord, "$this$sendHandshakeRecord");
                EnumC11514z0 version = EnumC11514z0.TLS12;
                C11478h0 c11478h0 = (C11478h0) this.f32530c;
                C0179d c0179d = c11478h0.f44455a;
                List suites = (List) c0179d.f526e;
                byte[] random = c11478h0.f44458d;
                String str = (String) c0179d.f527f;
                AbstractC6405j.m14278f(version, "version");
                AbstractC6405j.m14278f(suites, "suites");
                AbstractC6405j.m14278f(random, "random");
                AbstractC11172le.m20472a(sendHandshakeRecord, (short) version.m20731b());
                AbstractC11153ke.m20446a(sendHandshakeRecord, random, 0, random.length);
                sendHandshakeRecord.m15035x((byte) 32);
                AbstractC11153ke.m20446a(sendHandshakeRecord, new byte[32], 0, 32);
                AbstractC11172le.m20472a(sendHandshakeRecord, (short) (suites.size() * 2));
                Iterator it = suites.iterator();
                while (it.hasNext()) {
                    AbstractC11172le.m20472a(sendHandshakeRecord, ((C11467c) it.next()).f44406a);
                }
                sendHandshakeRecord.m15035x((byte) 1);
                sendHandshakeRecord.m15035x((byte) 0);
                ArrayList<C6846d> arrayList = new ArrayList();
                List<C12878c> list = AbstractC12886k.f47649a;
                C6845c c6845c = new C6845c();
                try {
                    AbstractC11172le.m20472a(c6845c, EnumC12889n.SIGNATURE_ALGORITHMS.m22376a());
                    int size = list.size() * 2;
                    AbstractC11172le.m20472a(c6845c, (short) (size + 2));
                    AbstractC11172le.m20472a(c6845c, (short) size);
                    for (C12878c c12878c : list) {
                        c6845c.m15035x(c12878c.f47643a.m22368a());
                        c6845c.m15035x(c12878c.f47644b.m22374a());
                    }
                    arrayList.add(c6845c.m15032r());
                    List list2 = AbstractC12881f.f47647a;
                    C6845c c6845c2 = new C6845c();
                    try {
                        if (list2.size() > 16382) {
                            throw new IllegalArgumentException("Too many named curves provided: at most 16382 could be provided");
                        }
                        AbstractC11172le.m20472a(c6845c2, EnumC12889n.ELLIPTIC_CURVES.m22376a());
                        int size2 = list2.size() * 2;
                        AbstractC11172le.m20472a(c6845c2, (short) (size2 + 2));
                        AbstractC11172le.m20472a(c6845c2, (short) size2);
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            AbstractC11172le.m20472a(c6845c2, ((EnumC12880e) it2.next()).m22371a());
                        }
                        arrayList.add(c6845c2.m15032r());
                        List list3 = AbstractC12883h.f47648a;
                        C6845c c6845c3 = new C6845c();
                        try {
                            AbstractC11172le.m20472a(c6845c3, EnumC12889n.EC_POINT_FORMAT.m22376a());
                            int size3 = list3.size();
                            AbstractC11172le.m20472a(c6845c3, (short) (size3 + 1));
                            c6845c3.m15035x((byte) size3);
                            Iterator it3 = list3.iterator();
                            while (it3.hasNext()) {
                                c6845c3.m15035x(((EnumC12882g) it3.next()).m22373a());
                            }
                            arrayList.add(c6845c3.m15032r());
                            if (str != null) {
                                C6845c c6845c4 = new C6845c();
                                try {
                                    if (str.length() >= 32762) {
                                        throw new IllegalArgumentException("Server name length limit exceeded: at most 32762 characters allowed");
                                    }
                                    AbstractC11172le.m20472a(c6845c4, EnumC12889n.SERVER_NAME.m22376a());
                                    AbstractC11172le.m20472a(c6845c4, (short) (str.length() + 5));
                                    AbstractC11172le.m20472a(c6845c4, (short) (str.length() + 3));
                                    c6845c4.m15035x((byte) 0);
                                    AbstractC11172le.m20472a(c6845c4, (short) str.length());
                                    AbstractC11210ne.m20509e(c6845c4, str, 0, str.length(), AbstractC12151a.f46090a);
                                    arrayList.add(c6845c4.m15032r());
                                } catch (Throwable th5) {
                                    c6845c4.close();
                                    throw th5;
                                }
                            }
                            Iterator it4 = arrayList.iterator();
                            while (it4.hasNext()) {
                                iM15046l += (int) ((C6846d) it4.next()).m15046l();
                            }
                            AbstractC11172le.m20472a(sendHandshakeRecord, (short) iM15046l);
                            for (C6846d e2 : arrayList) {
                                AbstractC6405j.m14277e(e2, "e");
                                sendHandshakeRecord.m15036y(e2);
                            }
                            return Unit.f28134a;
                        } catch (Throwable th6) {
                            c6845c3.close();
                            throw th6;
                        }
                    } catch (Throwable th7) {
                        c6845c2.close();
                        throw th7;
                    }
                } catch (Throwable th8) {
                    c6845c.close();
                    throw th8;
                }
            case 9:
                C6845c cipherLoop = (C6845c) obj;
                AbstractC6405j.m14278f(cipherLoop, "$this$cipherLoop");
                byte[] iv2 = ((C12085a) this.f32530c).f45998c.getIV();
                AbstractC6405j.m14277e(iv2, "sendCipher.iv");
                AbstractC11153ke.m20446a(cipherLoop, iv2, 0, iv2.length);
                return Unit.f28134a;
            case 10:
                ((ListenableFuture) this.f32530c).cancel(false);
                return Unit.f28134a;
            case 11:
                C13177c scope = (C13177c) obj;
                AbstractC6405j.m14278f(scope, "scope");
                C3548i c3548i = (C3548i) scope.f48400L.m10773a(AbstractC4876v.f23284a, C13178d.f48410b);
                LinkedHashMap linkedHashMap = scope.f48402Q.f48412b;
                InterfaceC4875u interfaceC4875u = (InterfaceC4875u) this.f32530c;
                Object obj2 = linkedHashMap.get(interfaceC4875u.getKey());
                AbstractC6405j.m14275c(obj2);
                Object objMo12329b = interfaceC4875u.mo12329b((Function1) obj2);
                interfaceC4875u.mo12328a(objMo12329b, scope);
                c3548i.m10778f(interfaceC4875u.getKey(), objMo12329b);
                return Unit.f28134a;
            default:
                ((InterfaceC3530d) this.f32530c).close();
                return Unit.f28134a;
        }
    }
}
