package p403qr;

import androidx.fragment.app.C0468m0;
import g10.C5031p;
import java.net.UnknownServiceException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6419x;
import lu.AbstractC6852a;
import lu.C6853b;
import p036bq.C1194e;
import p357ou.C8030a;
import p463ty.AbstractC9913l;
import p463ty.C9919r;
import p513vy.C10865h;
import p513vy.C10867i;
import p513vy.C10871k;
import p522w9.AbstractC11267qe;
import p535wy.AbstractC11571b;
import p578y9.AbstractC12544nf;
import p578y9.AbstractC12580pf;
import ru.EnumC9174a;
import sy.AbstractC9563b0;
import sy.AbstractC9575m;
import sy.C9567e;
import sy.C9572j;
import sy.C9580r;
import sy.C9583u;
import sy.C9586x;

/* JADX INFO: renamed from: qr.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C8627g {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36357a = 2;

    /* JADX INFO: renamed from: b */
    public boolean f36358b;

    /* JADX INFO: renamed from: c */
    public boolean f36359c;

    /* JADX INFO: renamed from: d */
    public int f36360d;

    /* JADX INFO: renamed from: e */
    public final Object f36361e;

    public C8627g(C9572j c9572j, C5031p c5031p) {
        this.f36361e = c5031p;
        this.f36358b = c9572j.f39289c;
        this.f36359c = c9572j.f39296j;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0060  */
    /* JADX WARN: Code duplicated, block: B:21:0x0064  */
    /* JADX WARN: Code duplicated, block: B:22:0x0069  */
    /* JADX WARN: Code duplicated, block: B:25:0x0084 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0085  */
    /* JADX WARN: Code duplicated, block: B:29:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x009c  */
    /* JADX WARN: Code duplicated, block: B:31:0x009f  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0085 -> B:27:0x008b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: a */
    public static final java.lang.Object m17742a(p403qr.C8627g r12, lu.C6853b r13, su.AbstractC9527a r14) {
        /*
            Method dump skipped, instruction units count: 211
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p403qr.C8627g.m17742a(qr.g, lu.b, su.a):java.lang.Object");
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [java.io.Serializable, java.lang.String[]] */
    /* JADX INFO: renamed from: b */
    public C10871k m17743b(SSLSocket sSLSocket) throws UnknownServiceException {
        C10871k c10871k;
        int i11;
        boolean z9;
        String[] cipherSuitesIntersection;
        String[] tlsVersionsIntersection;
        int i12 = this.f36360d;
        List list = (List) this.f36361e;
        int size = list.size();
        while (true) {
            if (i12 >= size) {
                c10871k = null;
                break;
            }
            c10871k = (C10871k) list.get(i12);
            if (c10871k.m20252b(sSLSocket)) {
                this.f36360d = i12 + 1;
                break;
            }
            i12++;
        }
        if (c10871k == null) {
            StringBuilder sb2 = new StringBuilder("Unable to find acceptable protocols. isFallback=");
            sb2.append(this.f36359c);
            sb2.append(", modes=");
            sb2.append(list);
            sb2.append(", supported protocols=");
            String[] enabledProtocols = sSLSocket.getEnabledProtocols();
            AbstractC6405j.m14275c(enabledProtocols);
            String string = Arrays.toString(enabledProtocols);
            AbstractC6405j.m14277e(string, "toString(this)");
            sb2.append(string);
            throw new UnknownServiceException(sb2.toString());
        }
        int i13 = this.f36360d;
        int size2 = list.size();
        while (true) {
            i11 = 0;
            if (i13 >= size2) {
                z9 = false;
                break;
            }
            if (((C10871k) list.get(i13)).m20252b(sSLSocket)) {
                z9 = true;
                break;
            }
            i13++;
        }
        this.f36358b = z9;
        boolean z11 = this.f36359c;
        ?? r1 = c10871k.f43290d;
        String[] strArr = c10871k.f43289c;
        if (strArr != null) {
            String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
            AbstractC6405j.m14277e(enabledCipherSuites, "sslSocket.enabledCipherSuites");
            cipherSuitesIntersection = AbstractC11571b.m20836p(enabledCipherSuites, strArr, C10867i.f43262c);
        } else {
            cipherSuitesIntersection = sSLSocket.getEnabledCipherSuites();
        }
        if (r1 != 0) {
            String[] enabledProtocols2 = sSLSocket.getEnabledProtocols();
            AbstractC6405j.m14277e(enabledProtocols2, "sslSocket.enabledProtocols");
            tlsVersionsIntersection = AbstractC11571b.m20836p(enabledProtocols2, r1, C8030a.f33998b);
        } else {
            tlsVersionsIntersection = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        AbstractC6405j.m14277e(supportedCipherSuites, "supportedCipherSuites");
        C10865h c10865h = C10867i.f43262c;
        byte[] bArr = AbstractC11571b.f44690a;
        int length = supportedCipherSuites.length;
        while (true) {
            if (i11 >= length) {
                i11 = -1;
                break;
            }
            if (c10865h.compare(supportedCipherSuites[i11], "TLS_FALLBACK_SCSV") == 0) {
                break;
            }
            i11++;
        }
        if (z11 && i11 != -1) {
            AbstractC6405j.m14277e(cipherSuitesIntersection, "cipherSuitesIntersection");
            String str = supportedCipherSuites[i11];
            AbstractC6405j.m14277e(str, "supportedCipherSuites[indexOfFallbackScsv]");
            Object[] objArrCopyOf = Arrays.copyOf(cipherSuitesIntersection, cipherSuitesIntersection.length + 1);
            AbstractC6405j.m14277e(objArrCopyOf, "copyOf(this, newSize)");
            cipherSuitesIntersection = (String[]) objArrCopyOf;
            cipherSuitesIntersection[cipherSuitesIntersection.length - 1] = str;
        }
        C1194e c1194e = new C1194e();
        c1194e.f5078a = c10871k.f43287a;
        c1194e.f5080c = strArr;
        c1194e.f5081d = r1;
        c1194e.f5079b = c10871k.f43288b;
        AbstractC6405j.m14277e(cipherSuitesIntersection, "cipherSuitesIntersection");
        c1194e.m2895b((String[]) Arrays.copyOf(cipherSuitesIntersection, cipherSuitesIntersection.length));
        AbstractC6405j.m14277e(tlsVersionsIntersection, "tlsVersionsIntersection");
        c1194e.m2897d((String[]) Arrays.copyOf(tlsVersionsIntersection, tlsVersionsIntersection.length));
        C10871k c10871kM2894a = c1194e.m2894a();
        if (c10871kM2894a.m20253c() != null) {
            sSLSocket.setEnabledProtocols(c10871kM2894a.f43290d);
        }
        if (c10871kM2894a.m20251a() != null) {
            sSLSocket.setEnabledCipherSuites(c10871kM2894a.f43289c);
        }
        return c10871k;
    }

    /* JADX INFO: renamed from: c */
    public AbstractC9575m m17744c() {
        AbstractC9575m c9586x;
        Object obj;
        C5031p c5031p = (C5031p) this.f36361e;
        byte bM12486G = c5031p.m12486G();
        if (bM12486G == 1) {
            return m17746e(true);
        }
        if (bM12486G == 0) {
            return m17746e(false);
        }
        if (bM12486G != 6) {
            if (bM12486G == 8) {
                return m17745d();
            }
            C5031p.m12479z(c5031p, "Cannot read Json element because of unexpected ".concat(AbstractC9913l.m19175q(bM12486G)), 0, null, 6);
            throw null;
        }
        int i11 = this.f36360d + 1;
        this.f36360d = i11;
        if (i11 == 200) {
            C9919r c9919r = new C9919r(this, null);
            EnumC9174a enumC9174a = AbstractC6852a.f29822a;
            C6853b c6853b = new C6853b();
            c6853b.f29823a = c9919r;
            c6853b.f29824b = c6853b;
            EnumC9174a enumC9174a2 = AbstractC6852a.f29822a;
            c6853b.f29825c = enumC9174a2;
            while (true) {
                obj = c6853b.f29825c;
                Continuation continuation = c6853b.f29824b;
                if (continuation == null) {
                    break;
                }
                if (AbstractC6405j.m14274b(enumC9174a2, obj)) {
                    try {
                        C9919r c9919r2 = c6853b.f29823a;
                        Unit unit = Unit.f28134a;
                        AbstractC6419x.m14300e(3, c9919r2);
                        Object objInvoke = c9919r2.invoke(c6853b, unit, continuation);
                        if (objInvoke != EnumC9174a.COROUTINE_SUSPENDED) {
                            continuation.resumeWith(objInvoke);
                        }
                    } catch (Throwable th2) {
                        continuation.resumeWith(AbstractC11267qe.m20541a(th2));
                    }
                } else {
                    c6853b.f29825c = enumC9174a2;
                    continuation.resumeWith(obj);
                }
            }
            AbstractC11267qe.m20542b(obj);
            c9586x = (AbstractC9575m) obj;
        } else {
            byte bM12504p = c5031p.m12504p((byte) 6);
            if (c5031p.m12486G() == 4) {
                C5031p.m12479z(c5031p, "Unexpected leading comma", 0, null, 6);
                throw null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            while (c5031p.m12500l()) {
                String strM12508t = this.f36358b ? c5031p.m12508t() : c5031p.m12507s();
                c5031p.m12504p((byte) 5);
                linkedHashMap.put(strM12508t, m17744c());
                bM12504p = c5031p.m12503o();
                if (bM12504p != 4) {
                    if (bM12504p == 7) {
                        break;
                    }
                    C5031p.m12479z(c5031p, "Expected end of the object or comma", 0, null, 6);
                    throw null;
                }
            }
            if (bM12504p == 6) {
                c5031p.m12504p((byte) 7);
            } else if (bM12504p == 4) {
                if (!this.f36359c) {
                    AbstractC9913l.m19169k(c5031p, "object");
                    throw null;
                }
                c5031p.m12504p((byte) 7);
            }
            c9586x = new C9586x(linkedHashMap);
        }
        this.f36360d--;
        return c9586x;
    }

    /* JADX INFO: renamed from: d */
    public C9567e m17745d() {
        C5031p c5031p = (C5031p) this.f36361e;
        byte bM12503o = c5031p.m12503o();
        if (c5031p.m12486G() == 4) {
            C5031p.m12479z(c5031p, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        while (c5031p.m12500l()) {
            arrayList.add(m17744c());
            bM12503o = c5031p.m12503o();
            if (bM12503o != 4) {
                boolean z9 = bM12503o == 9;
                int i11 = c5031p.f23746b;
                if (!z9) {
                    C5031p.m12479z(c5031p, "Expected end of the array or comma", i11, null, 4);
                    throw null;
                }
            }
        }
        if (bM12503o == 8) {
            c5031p.m12504p((byte) 9);
        } else if (bM12503o == 4) {
            if (!this.f36359c) {
                AbstractC9913l.m19169k(c5031p, "array");
                throw null;
            }
            c5031p.m12504p((byte) 9);
        }
        return new C9567e(arrayList);
    }

    /* JADX INFO: renamed from: e */
    public AbstractC9563b0 m17746e(boolean z9) {
        C5031p c5031p = (C5031p) this.f36361e;
        String strM12508t = (this.f36358b || !z9) ? c5031p.m12508t() : c5031p.m12507s();
        return (z9 || !AbstractC6405j.m14274b(strM12508t, "null")) ? new C9580r(strM12508t, z9, null) : C9583u.INSTANCE;
    }

    public String toString() {
        switch (this.f36357a) {
            case 0:
                C0468m0 c0468m0M22073b = AbstractC12544nf.m22073b(this);
                c0468m0M22073b.m1372j((C8610b) this.f36361e, "callOptions");
                c0468m0M22073b.m1364b(this.f36360d, "previousAttempts");
                c0468m0M22073b.m1374l("isTransparentRetry", this.f36358b);
                c0468m0M22073b.m1374l("isHedging", this.f36359c);
                return c0468m0M22073b.toString();
            default:
                return super.toString();
        }
    }

    public C8627g(List connectionSpecs) {
        AbstractC6405j.m14278f(connectionSpecs, "connectionSpecs");
        this.f36361e = connectionSpecs;
    }

    public C8627g(C8610b c8610b, int i11, boolean z9, boolean z11) {
        AbstractC12580pf.m22112i(c8610b, "callOptions");
        this.f36361e = c8610b;
        this.f36360d = i11;
        this.f36358b = z9;
        this.f36359c = z11;
    }
}
