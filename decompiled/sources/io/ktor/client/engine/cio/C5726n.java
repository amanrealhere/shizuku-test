package io.ktor.client.engine.cio;

import aq.C0741k;
import es.C4296c;
import h50.InterfaceC5323a;
import io.ktor.utils.p222io.C5743c0;
import io.ktor.utils.p222io.C5747e0;
import io.ktor.utils.p222io.InterfaceC5753h0;
import io.ktor.utils.p222io.InterfaceC5793k0;
import java.io.Closeable;
import java.net.SocketTimeoutException;
import java.util.List;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import ms.C7306c;
import p004a3.C0076d;
import p021ay.AbstractC0878d0;
import p021ay.C0868a0;
import p021ay.C0915p1;
import p021ay.C0932v0;
import p021ay.C0940y;
import p023b0.C0960d;
import p040c0.C1275f;
import p046c6.C1564d;
import p077ct.AbstractC3558s;
import p078d.C3620c;
import p106dy.C4061j;
import p154fs.AbstractC4866m0;
import p154fs.C4860j0;
import p154fs.C4862k0;
import p154fs.C4864l0;
import p155ft.AbstractC4881a;
import p155ft.C4882b;
import p191hb.C5374f;
import p267ks.C6432e;
import p267ks.C6434g;
import p355os.AbstractC7994r;
import p355os.C7977d0;
import p355os.C7991o;
import p405qu.C8703g;
import p405qu.InterfaceC8701e;
import p474u9.AbstractC10326z6;
import p508vs.C10794i;
import p508vs.C10795j;
import p522w9.AbstractC11206na;
import p522w9.AbstractC11267qe;
import p522w9.AbstractC11373wa;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: io.ktor.client.engine.cio.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C5726n implements CoroutineScope, Closeable {

    /* JADX INFO: renamed from: Q */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f25961Q = AtomicIntegerFieldUpdater.newUpdater(C5726n.class, "connections");

    /* JADX INFO: renamed from: H */
    public final C4061j f25962H;

    /* JADX INFO: renamed from: L */
    public final long f25963L;

    /* JADX INFO: renamed from: M */
    public final C0915p1 f25964M;

    /* JADX INFO: renamed from: a */
    public final String f25965a;

    /* JADX INFO: renamed from: b */
    public final int f25966b;

    /* JADX INFO: renamed from: c */
    public final boolean f25967c;
    private volatile /* synthetic */ int connections;

    /* JADX INFO: renamed from: d */
    public final C5716d f25968d;

    /* JADX INFO: renamed from: e */
    public final C0076d f25969e;

    /* JADX INFO: renamed from: f */
    public final CoroutineContext f25970f;
    volatile /* synthetic */ long lastActivity;

    /* JADX INFO: renamed from: s */
    public final C1275f f25971s;

    public C5726n(String host, int i11, boolean z9, C5716d config, C0076d connectionFactory, CoroutineContext coroutineContext, C1275f c1275f) {
        AbstractC6405j.m14278f(host, "host");
        AbstractC6405j.m14278f(config, "config");
        AbstractC6405j.m14278f(connectionFactory, "connectionFactory");
        AbstractC6405j.m14278f(coroutineContext, "coroutineContext");
        this.f25965a = host;
        this.f25966b = i11;
        this.f25967c = z9;
        this.f25968d = config;
        this.f25969e = connectionFactory;
        this.f25970f = coroutineContext;
        this.f25971s = c1275f;
        TimeZone timeZone = AbstractC4881a.f23307a;
        this.lastActivity = System.currentTimeMillis();
        this.connections = 0;
        this.f25962H = AbstractC10326z6.m19579a(0, 7, null);
        this.f25963L = ((long) 2) * 5000;
        this.f25964M = AbstractC0878d0.m2345C(this, coroutineContext.mo2091j(new C0868a0("Endpoint timeout(" + host + ':' + i11 + ')')), null, new C5725m(this, null, 0), 2);
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0110 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x012c A[Catch: all -> 0x014b, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x014b, blocks: (B:47:0x0110, B:52:0x012c, B:61:0x014f), top: B:121:0x0110 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x013f  */
    /* JADX WARN: Code duplicated, block: B:61:0x014f A[Catch: all -> 0x014b, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x014b, blocks: (B:47:0x0110, B:52:0x012c, B:61:0x014f), top: B:121:0x0110 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x016a  */
    /* JADX WARN: Code duplicated, block: B:67:0x0175 A[Catch: all -> 0x0094, TRY_LEAVE, TryCatch #1 {all -> 0x0094, blocks: (B:27:0x0089, B:65:0x0171, B:67:0x0175, B:56:0x0144, B:32:0x00a1), top: B:109:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r2v10, types: [io.ktor.client.engine.cio.n] */
    /* JADX WARN: Type inference failed for: r2v13, types: [io.ktor.client.engine.cio.n, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [io.ktor.client.engine.cio.n] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20, types: [io.ktor.client.engine.cio.n] */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x016a -> B:65:0x0171). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: a */
    public final java.io.Serializable m13264a(p267ks.C6432e r27, su.AbstractC9529c r28) {
        /*
            Method dump skipped, instruction units count: 578
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.engine.cio.C5726n.m13264a(ks.e, su.c):java.io.Serializable");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f25964M.mo2419e(null);
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: d */
    public final CoroutineContext mo1514d() {
        return this.f25970f;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m13265e(C6432e c6432e, CoroutineContext coroutineContext, AbstractC9529c abstractC9529c) throws Throwable {
        C5722j c5722j;
        if (abstractC9529c instanceof C5722j) {
            c5722j = (C5722j) abstractC9529c;
            int i11 = c5722j.f25941s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c5722j.f25941s = i11 - Integer.MIN_VALUE;
            } else {
                c5722j = new C5722j(this, abstractC9529c);
            }
        } else {
            c5722j = new C5722j(this, abstractC9529c);
        }
        Object obj = c5722j.f25939e;
        Object obj2 = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c5722j.f25941s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            TimeZone timeZone = AbstractC4881a.f23307a;
            this.lastActivity = System.currentTimeMillis();
            this.f25968d.getClass();
            c5722j.f25941s = 1;
            Object objM13266h = m13266h(c6432e, coroutineContext, c5722j);
            return objM13266h == obj2 ? obj2 : objM13266h;
        }
        if (i12 == 1) {
            AbstractC11267qe.m20542b(obj);
            return obj;
        }
        try {
            if (i12 == 2) {
                AbstractC11267qe.m20542b(obj);
                c5722j.f25941s = 3;
                throw null;
            }
            if (i12 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            return obj;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0233 A[DONT_INVERT, LOOP:0: B:111:0x0233->B:115:0x023d, LOOP_START, PHI: r1
      0x0233: PHI (r1v7 java.lang.Throwable) = (r1v1 java.lang.Throwable), (r1v8 java.lang.Throwable) binds: [B:110:0x0231, B:115:0x023d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:112:0x0235  */
    /* JADX WARN: Code duplicated, block: B:113:0x023a  */
    /* JADX WARN: Code duplicated, block: B:115:0x023d A[LOOP:0: B:111:0x0233->B:115:0x023d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:119:0x0247  */
    /* JADX WARN: Code duplicated, block: B:120:0x0250  */
    /* JADX WARN: Code duplicated, block: B:123:0x0257  */
    /* JADX WARN: Code duplicated, block: B:137:0x0242 A[EDGE_INSN: B:137:0x0242->B:116:0x0242 BREAK  A[LOOP:0: B:111:0x0233->B:115:0x023d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:99:0x021a  */
    /* JADX INFO: renamed from: h */
    public final Object m13266h(C6432e c6432e, CoroutineContext coroutineContext, AbstractC9529c abstractC9529c) throws Throwable {
        C5723k c5723k;
        C6432e request;
        Throwable cause;
        Throwable cause2;
        Throwable cause3;
        CoroutineContext coroutineContext2;
        Object objM13264a;
        InterfaceC5793k0 interfaceC5793k0;
        CoroutineContext coroutineContext3;
        boolean z9;
        InterfaceC5753h0 interfaceC5753h0;
        CoroutineContext coroutineContext4;
        C4882b c4882b;
        InterfaceC5793k0 interfaceC5793k1;
        C6432e c6432e2;
        C5726n c5726n = this;
        C6432e request2 = c6432e;
        if (abstractC9529c instanceof C5723k) {
            c5723k = (C5723k) abstractC9529c;
            int i11 = c5723k.f25946X;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c5723k.f25946X = i11 - Integer.MIN_VALUE;
            } else {
                c5723k = new C5723k(c5726n, abstractC9529c);
            }
        } else {
            c5723k = new C5723k(c5726n, abstractC9529c);
        }
        Object objM2355M = c5723k.f25944M;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c5723k.f25946X;
        Throwable th2 = null;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(objM2355M);
                c5723k.f25947e = c5726n;
                c5723k.f25948f = request2;
                coroutineContext2 = coroutineContext;
                c5723k.f25949s = coroutineContext2;
                c5723k.f25946X = 1;
                objM13264a = c5726n.m13264a(request2, c5723k);
                if (objM13264a == enumC9174a) {
                }
                return enumC9174a;
            }
            if (i12 != 1) {
                if (i12 == 2) {
                    AbstractC11267qe.m20542b(objM2355M);
                    return (C6434g) objM2355M;
                }
                if (i12 == 3) {
                    C4882b c4882b2 = c5723k.f25943L;
                    InterfaceC5793k0 interfaceC5793k2 = c5723k.f25942H;
                    interfaceC5753h0 = (InterfaceC5753h0) c5723k.f25949s;
                    CoroutineContext coroutineContext5 = (CoroutineContext) c5723k.f25948f;
                    C6432e c6432e3 = (C6432e) c5723k.f25947e;
                    try {
                        AbstractC11267qe.m20542b(objM2355M);
                        c4882b = c4882b2;
                        interfaceC5793k1 = interfaceC5793k2;
                        coroutineContext4 = coroutineContext5;
                        request = c6432e3;
                        InterfaceC5753h0 interfaceC5753h1 = interfaceC5753h0;
                        try {
                            c5723k.f25947e = request;
                            c5723k.f25948f = null;
                            c5723k.f25949s = null;
                            c5723k.f25942H = null;
                            c5723k.f25943L = null;
                            c5723k.f25946X = 4;
                            try {
                                c6432e2 = request;
                                try {
                                    objM2355M = AbstractC0878d0.m2355M(coroutineContext4, new C0741k(interfaceC5753h1, interfaceC5793k1, coroutineContext4, c4882b, c6432e2, (Continuation) null), c5723k);
                                    if (objM2355M != enumC9174a) {
                                    }
                                    return enumC9174a;
                                } catch (Throwable th3) {
                                    th = th3;
                                    request = c6432e2;
                                    AbstractC6405j.m14278f(request, "request");
                                    cause = th.getCause();
                                    if (cause != null) {
                                        while (true) {
                                            if (cause != null) {
                                                cause3 = cause.getCause();
                                            } else {
                                                cause3 = null;
                                            }
                                            if (cause3 == null) {
                                                break;
                                            }
                                            cause = cause.getCause();
                                        }
                                        th2 = cause;
                                    }
                                    if (th2 instanceof SocketTimeoutException) {
                                        cause2 = AbstractC4866m0.m12337b(request, th.getCause());
                                    } else {
                                        cause2 = th.getCause();
                                    }
                                    if (cause2 == null) {
                                        throw th;
                                    }
                                    throw cause2;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                c6432e2 = request;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        request = c6432e3;
                        AbstractC6405j.m14278f(request, "request");
                        cause = th.getCause();
                        if (cause != null) {
                            while (true) {
                                if (cause != null) {
                                    cause3 = cause.getCause();
                                } else {
                                    cause3 = null;
                                }
                                if (cause3 == null) {
                                    break;
                                    break;
                                }
                                cause = cause.getCause();
                            }
                            th2 = cause;
                        }
                        if (th2 instanceof SocketTimeoutException) {
                            cause2 = AbstractC4866m0.m12337b(request, th.getCause());
                        } else {
                            cause2 = th.getCause();
                        }
                        if (cause2 == null) {
                            throw th;
                        }
                        throw cause2;
                    }
                } else {
                    if (i12 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(objM2355M);
                }
                return (C6434g) objM2355M;
            }
            CoroutineContext coroutineContext6 = (CoroutineContext) c5723k.f25949s;
            request2 = (C6432e) c5723k.f25948f;
            C5726n c5726n2 = (C5726n) c5723k.f25947e;
            AbstractC11267qe.m20542b(objM2355M);
            coroutineContext2 = coroutineContext6;
            c5726n = c5726n2;
            objM13264a = objM2355M;
            Pair pair = (Pair) objM13264a;
            C10795j c10795j = (C10795j) pair.f28131a;
            C10794i c10794i = (C10794i) pair.f28132b;
            C5743c0 c5743c0 = c10794i.f43086b;
            AbstractC6405j.m14278f(c5726n, "<this>");
            C5716d engineConfig = c5726n.f25968d;
            AbstractC6405j.m14278f(request2, "request");
            boolean z11 = AbstractC3558s.f19390b;
            int i13 = 16;
            C8703g c8703g = C8703g.f36530a;
            if (!z11) {
                C5747e0 c5747e0 = new C5747e0(new C0960d(i13, request2));
                AbstractC11373wa.m20614b(c5726n, c8703g, c5747e0, new C4296c(c5743c0, c5747e0, (Continuation) null));
                c5743c0 = c5747e0;
            }
            C5743c0 c5743c1 = c10794i.f43087c;
            if (z11) {
                interfaceC5793k0 = c5743c1;
            } else {
                C5747e0 c5747e1 = new C5747e0(new C0960d(i13, request2));
                AbstractC11373wa.m20614b(c5726n, c8703g, c5747e1, new C4296c(c5747e1, c5743c1, (Continuation) null));
                interfaceC5793k0 = c5747e1;
            }
            C5374f c5374f = engineConfig.f25909a;
            InterfaceC5793k0 interfaceC5793k0M20497a = AbstractC11206na.m20497a(interfaceC5793k0, coroutineContext2);
            InterfaceC8701e interfaceC8701eMo2090U = coroutineContext2.mo2090U(C0940y.f3999b);
            AbstractC6405j.m14275c(interfaceC8701eMo2090U);
            C5743c0 c5743c2 = c5743c0;
            InterfaceC5793k0 interfaceC5793k3 = interfaceC5793k0;
            ((Job) interfaceC8701eMo2090U).mo2405J(new C3620c(c5743c2, interfaceC5793k0, c10794i, c5726n, c10795j, 1));
            InterfaceC5323a interfaceC5323a = AbstractC5727o.f25972a;
            AbstractC6405j.m14278f(engineConfig, "engineConfig");
            C7977d0 c7977d0 = request2.f28192a.f33874a;
            AbstractC6405j.m14278f(c7977d0, "<this>");
            String str = c7977d0.f33865a;
            boolean z12 = AbstractC6405j.m14274b(str, "ws") || AbstractC6405j.m14274b(str, "wss");
            C4862k0 c4862k0 = C4864l0.f23253d;
            long j11 = (request2.m14319a() != null || z12) ? Long.MAX_VALUE : engineConfig.f25912d;
            if (j11 == Long.MAX_VALUE || j11 == 0) {
                request = request2;
                coroutineContext3 = coroutineContext2;
                z9 = true;
            } else {
                C6432e c6432e4 = request2;
                coroutineContext3 = coroutineContext2;
                try {
                    request = c6432e4;
                    try {
                        z9 = true;
                        AbstractC0878d0.m2379u(coroutineContext3).mo2405J(new C4860j0(AbstractC0878d0.m2345C(C0932v0.f3988a, null, null, new C5721i(j11, coroutineContext3, c6432e4, (Continuation) null), 3), 1));
                    } catch (Throwable th7) {
                        th = th7;
                        AbstractC6405j.m14278f(request, "request");
                        cause = th.getCause();
                        if (cause != null) {
                            while (true) {
                                if (cause != null) {
                                    cause3 = cause.getCause();
                                } else {
                                    cause3 = null;
                                }
                                if (cause3 == null) {
                                    break;
                                    break;
                                }
                                cause = cause.getCause();
                            }
                            th2 = cause;
                        }
                        if (th2 instanceof SocketTimeoutException) {
                            cause2 = AbstractC4866m0.m12337b(request, th.getCause());
                        } else {
                            cause2 = th.getCause();
                        }
                        if (cause2 == null) {
                            throw th;
                        }
                        throw cause2;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    request = c6432e4;
                }
            }
            C4882b c4882bM12342a = AbstractC4881a.m12342a(null);
            C7991o c7991o = request.f28194c;
            List list = AbstractC7994r.f33901a;
            CoroutineContext coroutineContext7 = coroutineContext3;
            if ((c7991o.mo10783n("Expect") == null || (request.f28195d instanceof C7306c)) ? false : z9) {
                c5723k.f25947e = request;
                c5723k.f25948f = null;
                c5723k.f25949s = null;
                c5723k.f25946X = 2;
                objM2355M = AbstractC0878d0.m2355M(coroutineContext7, new C5724l(request, interfaceC5793k0M20497a, false, c4882bM12342a, c5743c2, interfaceC5793k3, coroutineContext7, null), c5723k);
                if (objM2355M == enumC9174a) {
                }
                return (C6434g) objM2355M;
            }
            interfaceC5753h0 = c5743c2;
            c5723k.f25947e = request;
            c5723k.f25948f = coroutineContext7;
            c5723k.f25949s = interfaceC5753h0;
            c5723k.f25942H = interfaceC5793k3;
            c5723k.f25943L = c4882bM12342a;
            c5723k.f25946X = 3;
            Object objM2355M2 = AbstractC0878d0.m2355M(coroutineContext7, new C1564d(request, interfaceC5793k0M20497a, false, true, coroutineContext7, (Continuation) null), c5723k);
            if (objM2355M2 != enumC9174a) {
                objM2355M2 = Unit.f28134a;
            }
            if (objM2355M2 != enumC9174a) {
                coroutineContext4 = coroutineContext7;
                c4882b = c4882bM12342a;
                interfaceC5793k1 = interfaceC5793k3;
                InterfaceC5753h0 interfaceC5753h2 = interfaceC5753h0;
                c5723k.f25947e = request;
                c5723k.f25948f = null;
                c5723k.f25949s = null;
                c5723k.f25942H = null;
                c5723k.f25943L = null;
                c5723k.f25946X = 4;
                c6432e2 = request;
                objM2355M = AbstractC0878d0.m2355M(coroutineContext4, new C0741k(interfaceC5753h2, interfaceC5793k1, coroutineContext4, c4882b, c6432e2, (Continuation) null), c5723k);
                if (objM2355M != enumC9174a) {
                    return (C6434g) objM2355M;
                }
            }
            return enumC9174a;
        } catch (Throwable th9) {
            th = th9;
            request = request2;
        }
    }
}
