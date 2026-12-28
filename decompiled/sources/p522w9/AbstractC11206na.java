package p522w9;

import io.ktor.client.engine.cio.C5729q;
import io.ktor.client.engine.cio.C5730r;
import io.ktor.client.engine.cio.C5731s;
import io.ktor.client.engine.cio.C5732t;
import io.ktor.client.engine.cio.C5733u;
import io.ktor.utils.p222io.C5743c0;
import io.ktor.utils.p222io.C5795l0;
import io.ktor.utils.p222io.InterfaceC5753h0;
import io.ktor.utils.p222io.InterfaceC5793k0;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.Job;
import lt.AbstractC6848f;
import lt.C6845c;
import lt.C6846d;
import ms.C7306c;
import p003a2.C0056t;
import p021ay.AbstractC0878d0;
import p021ay.C0868a0;
import p021ay.C0932v0;
import p021ay.C0940y;
import p023b0.C0960d;
import p076cs.AbstractC3539m;
import p267ks.C6432e;
import p355os.AbstractC7994r;
import p355os.C7973b0;
import p355os.C7983g0;
import p355os.C7991o;
import p355os.C7997u;
import p355os.C7998v;
import p404qs.C8690d;
import p405qu.InterfaceC8701e;
import p545x9.AbstractC11666b0;
import p545x9.AbstractC11690d0;
import ps.AbstractC8259e;
import ps.AbstractC8268n;
import ps.C8255a;
import ps.C8263i;
import ps.C8269o;
import ps.C8270p;
import rs.AbstractC9154f;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: w9.na */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11206na {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC5793k0 m20497a(InterfaceC5793k0 interfaceC5793k0, CoroutineContext coroutineContext) {
        AbstractC6405j.m14278f(coroutineContext, "coroutineContext");
        InterfaceC8701e interfaceC8701eMo2090U = coroutineContext.mo2090U(C0940y.f3999b);
        AbstractC6405j.m14275c(interfaceC8701eMo2090U);
        ((Job) interfaceC8701eMo2090U).mo2405J(new C0960d(27, interfaceC5793k0));
        C5730r c5730r = new C5730r(interfaceC5793k0, null, 0);
        return AbstractC11373wa.m20613a(C0932v0.f3988a, coroutineContext, new C5743c0(true), true, c5730r).f26206b;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0101 A[Catch: all -> 0x0044, TRY_ENTER, TryCatch #3 {all -> 0x0044, blocks: (B:14:0x003f, B:57:0x012a, B:50:0x0101, B:52:0x0107, B:54:0x0113, B:63:0x0143, B:64:0x014a), top: B:76:0x002d, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0107 A[Catch: all -> 0x0044, TryCatch #3 {all -> 0x0044, blocks: (B:14:0x003f, B:57:0x012a, B:50:0x0101, B:52:0x0107, B:54:0x0113, B:63:0x0143, B:64:0x014a), top: B:76:0x002d, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0113 A[Catch: all -> 0x0044, TryCatch #3 {all -> 0x0044, blocks: (B:14:0x003f, B:57:0x012a, B:50:0x0101, B:52:0x0107, B:54:0x0113, B:63:0x0143, B:64:0x014a), top: B:76:0x002d, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0143 A[Catch: all -> 0x0044, TRY_ENTER, TryCatch #3 {all -> 0x0044, blocks: (B:14:0x003f, B:57:0x012a, B:50:0x0101, B:52:0x0107, B:54:0x0113, B:63:0x0143, B:64:0x014a), top: B:76:0x002d, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0156 A[Catch: all -> 0x0140, TryCatch #0 {all -> 0x0140, blocks: (B:58:0x0135, B:71:0x0155, B:48:0x00fc, B:72:0x0156, B:73:0x015d, B:69:0x0153, B:68:0x0150, B:14:0x003f, B:57:0x012a, B:50:0x0101, B:52:0x0107, B:54:0x0113, B:63:0x0143, B:64:0x014a, B:65:0x014b), top: B:76:0x002d, inners: #2, #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0127, code lost:
    
        if (r2 == r7) goto L56;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [io.ktor.utils.io.c0, java.io.Closeable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v3, types: [ps.o] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m20498b(C6432e c6432e, C5743c0 c5743c0, C5743c0 c5743c1, AbstractC9529c abstractC9529c) throws Throwable {
        C5729q c5729q;
        InterfaceC5753h0 interfaceC5753h0;
        C8269o c8269o;
        ?? r1;
        C8269o c8269o2;
        Closeable closeable;
        Closeable closeable2;
        C8270p c8270p;
        C8690d c8690dM17356a;
        ?? r5 = c5743c0;
        if (abstractC9529c instanceof C5729q) {
            c5729q = (C5729q) abstractC9529c;
            int i11 = c5729q.f25982L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c5729q.f25982L = i11 - Integer.MIN_VALUE;
            } else {
                c5729q = new C5729q(abstractC9529c);
            }
        } else {
            c5729q = new C5729q(abstractC9529c);
        }
        Object objM13328p = c5729q.f25981H;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c5729q.f25982L;
        try {
            try {
                if (i12 == 0) {
                    AbstractC11267qe.m20542b(objM13328p);
                    c8269o = new C8269o();
                    C6845c c6845c = c8269o.f34837a;
                    try {
                        C7983g0 c7983g0 = c6432e.f28192a;
                        C7991o c7991o = c6432e.f28194c;
                        String strM20971c = AbstractC11690d0.m20971c(c7983g0);
                        c8269o.m17369b(new C7997u("CONNECT"), strM20971c, C7998v.f33908e.toString());
                        List list = AbstractC7994r.f33901a;
                        c8269o.m17368a("Host", strM20971c);
                        c8269o.m17368a("Proxy-Connection", "Keep-Alive");
                        String strMo10783n = c7991o.mo10783n("User-Agent");
                        if (strMo10783n != null) {
                            c8269o.m17368a("User-Agent", strMo10783n);
                        }
                        String strMo10783n2 = c7991o.mo10783n("Proxy-Authenticate");
                        if (strMo10783n2 != null) {
                            c8269o.m17368a("Proxy-Authenticate", strMo10783n2);
                        }
                        String strMo10783n3 = c7991o.mo10783n("Proxy-Authorization");
                        if (strMo10783n3 != null) {
                            c8269o.m17368a("Proxy-Authorization", strMo10783n3);
                        }
                        c6845c.m15035x((byte) 13);
                        c6845c.m15035x((byte) 10);
                        C6846d c6846dM15032r = c6845c.m15032r();
                        c5729q.f25983e = r5;
                        c5729q.f25984f = c5743c1;
                        c5729q.f25985s = c8269o;
                        c5729q.f25982L = 1;
                        if (r5.m13333r0(c6846dM15032r, c5729q) != enumC9174a) {
                            interfaceC5753h0 = c5743c1;
                            r1 = r5;
                        }
                        return enumC9174a;
                    } catch (Throwable th2) {
                        th = th2;
                        r5 = c8269o;
                        r5.f34837a.close();
                        throw th;
                    }
                }
                try {
                    if (i12 == 1) {
                        C8269o c8269o3 = c5729q.f25985s;
                        interfaceC5753h0 = (InterfaceC5753h0) c5729q.f25984f;
                        InterfaceC5793k0 interfaceC5793k0 = (InterfaceC5793k0) c5729q.f25983e;
                        AbstractC11267qe.m20542b(objM13328p);
                        c8269o = c8269o3;
                        r1 = interfaceC5793k0;
                    } else {
                        if (i12 == 2) {
                            C8269o c8269o4 = (C8269o) c5729q.f25984f;
                            interfaceC5753h0 = (InterfaceC5753h0) c5729q.f25983e;
                            AbstractC11267qe.m20542b(objM13328p);
                            c8269o2 = c8269o4;
                            c8270p = (C8270p) objM13328p;
                            if (c8270p != null) {
                                throw new EOFException("Failed to parse CONNECT response: unexpected EOF");
                            }
                            if (c8270p.f34841d / 200 == 1) {
                                throw new IOException("Can not establish tunnel connection");
                            }
                            C8263i c8263i = c8270p.f34838a;
                            List list2 = AbstractC7994r.f33901a;
                            c8690dM17356a = c8263i.m17356a("Content-Length");
                            closeable = c8270p;
                            if (c8690dM17356a != null) {
                                long j11 = Long.parseLong(c8690dM17356a.toString());
                                c5729q.f25983e = c8269o2;
                                c5729q.f25984f = c8270p;
                                c5729q.f25982L = 3;
                                objM13328p = ((C5743c0) interfaceC5753h0).m13328p(j11, c5729q);
                                closeable2 = c8270p;
                            }
                            closeable.close();
                            c8269o2.f34837a.close();
                            return Unit.f28134a;
                        }
                        if (i12 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Closeable closeable3 = (Closeable) c5729q.f25984f;
                        c8269o2 = (C8269o) c5729q.f25983e;
                        AbstractC11267qe.m20542b(objM13328p);
                        closeable2 = closeable3;
                    }
                    new Long(((Number) objM13328p).longValue());
                    closeable = closeable2;
                    closeable.close();
                    c8269o2.f34837a.close();
                    return Unit.f28134a;
                } catch (Throwable th3) {
                    th = th3;
                    r5.f34837a.close();
                    throw th;
                }
                ((C5743c0) r1).m13334s(1);
                c5729q.f25983e = interfaceC5753h0;
                c5729q.f25984f = c8269o;
                c5729q.f25985s = null;
                c5729q.f25982L = 2;
                Object objM17364d = AbstractC8268n.m17364d(interfaceC5753h0, c5729q);
                if (objM17364d != enumC9174a) {
                    c8269o2 = c8269o;
                    objM13328p = objM17364d;
                    c8270p = (C8270p) objM13328p;
                    if (c8270p != null) {
                        throw new EOFException("Failed to parse CONNECT response: unexpected EOF");
                    }
                    if (c8270p.f34841d / 200 == 1) {
                        throw new IOException("Can not establish tunnel connection");
                    }
                    C8263i c8263i2 = c8270p.f34838a;
                    List list3 = AbstractC7994r.f33901a;
                    c8690dM17356a = c8263i2.m17356a("Content-Length");
                    closeable = c8270p;
                    if (c8690dM17356a != null) {
                        long j12 = Long.parseLong(c8690dM17356a.toString());
                        c5729q.f25983e = c8269o2;
                        c5729q.f25984f = c8270p;
                        c5729q.f25982L = 3;
                        objM13328p = ((C5743c0) interfaceC5753h0).m13328p(j12, c5729q);
                        closeable2 = c8270p;
                    }
                    closeable.close();
                    c8269o2.f34837a.close();
                    return Unit.f28134a;
                }
                return enumC9174a;
            } catch (Throwable th4) {
                th = th4;
                r5 = "Proxy-Authorization";
            }
        } catch (Throwable th5) {
            try {
                r5.close();
                throw th5;
            } catch (Throwable th6) {
                try {
                    AbstractC6848f.m15038a(th5, th6);
                    throw th5;
                } catch (Throwable th7) {
                    throw th7;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX INFO: renamed from: c */
    public static final Object m20499c(C6432e c6432e, InterfaceC5793k0 interfaceC5793k0, CoroutineContext coroutineContext, boolean z9, AbstractC9529c abstractC9529c) {
        C5731s c5731s;
        C5795l0 c5795l0;
        InterfaceC5793k0 interfaceC5793k1;
        InterfaceC5793k0 interfaceC5793k2;
        C6432e c6432e2 = c6432e;
        InterfaceC5793k0 interfaceC5793k3 = interfaceC5793k0;
        CoroutineContext coroutineContext2 = coroutineContext;
        boolean z11 = z9;
        if (abstractC9529c instanceof C5731s) {
            c5731s = (C5731s) abstractC9529c;
            int i11 = c5731s.f25992M;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c5731s.f25992M = i11 - Integer.MIN_VALUE;
            } else {
                c5731s = new C5731s(abstractC9529c);
            }
        } else {
            c5731s = new C5731s(abstractC9529c);
        }
        Object objM20613a = c5731s.f25991L;
        Object obj = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c5731s.f25992M;
        Unit unit = Unit.f28134a;
        int i13 = 1;
        Continuation continuation = null;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM20613a);
            AbstractC9154f abstractC9154f = c6432e2.f28195d;
            C7991o c7991o = c6432e2.f28194c;
            if (abstractC9154f instanceof C7306c) {
                if (z11) {
                    AbstractC11355va.m20601a(interfaceC5793k3);
                }
                return unit;
            }
            List list = AbstractC7994r.f33901a;
            String strMo10783n = c7991o.mo10783n("Content-Length");
            if (strMo10783n == null) {
                Long lMo2899a = abstractC9154f.mo2899a();
                strMo10783n = lMo2899a != null ? lMo2899a.toString() : null;
            }
            String strMo10783n2 = c7991o.mo10783n("Transfer-Encoding");
            String strMo10783n3 = abstractC9154f.mo2901c().mo10783n("Transfer-Encoding");
            if (strMo10783n == null || AbstractC6405j.m14274b(strMo10783n3, "chunked") || AbstractC6405j.m14274b(strMo10783n2, "chunked")) {
                c5731s.f25993e = c6432e2;
                c5731s.f25994f = interfaceC5793k3;
                c5731s.f25995s = coroutineContext2;
                c5731s.f25990H = z11;
                c5731s.f25992M = 1;
                C8255a c8255a = AbstractC8259e.f34803a;
                C5730r c5730r = new C5730r(interfaceC5793k3, continuation, i13);
                AbstractC6405j.m14278f(coroutineContext2, "coroutineContext");
                objM20613a = AbstractC11373wa.m20613a(C0932v0.f3988a, coroutineContext2, new C5743c0(false), true, c5730r);
                if (objM20613a == obj) {
                    return obj;
                }
            } else {
                c5795l0 = null;
            }
            C6432e c6432e3 = c6432e2;
            interfaceC5793k1 = interfaceC5793k3;
            boolean z12 = z11;
            if (c5795l0 != null) {
                interfaceC5793k2 = c5795l0.f26206b;
            } else {
                interfaceC5793k2 = interfaceC5793k1;
            }
            AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(coroutineContext2.mo2091j(new C0868a0("Request body writer"))), null, null, new C5732t(c6432e3, interfaceC5793k2, c5795l0, interfaceC5793k1, z12, null), 3);
            return unit;
        }
        if (i12 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        boolean z13 = c5731s.f25990H;
        CoroutineContext coroutineContext3 = c5731s.f25995s;
        InterfaceC5793k0 interfaceC5793k4 = c5731s.f25994f;
        C6432e c6432e4 = c5731s.f25993e;
        AbstractC11267qe.m20542b(objM20613a);
        z11 = z13;
        c6432e2 = c6432e4;
        coroutineContext2 = coroutineContext3;
        interfaceC5793k3 = interfaceC5793k4;
        c5795l0 = (C5795l0) objM20613a;
        C6432e c6432e5 = c6432e2;
        interfaceC5793k1 = interfaceC5793k3;
        boolean z14 = z11;
        if (c5795l0 != null) {
            interfaceC5793k2 = c5795l0.f26206b;
        } else {
            interfaceC5793k2 = interfaceC5793k1;
        }
        AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(coroutineContext2.mo2091j(new C0868a0("Request body writer"))), null, null, new C5732t(c6432e5, interfaceC5793k2, c5795l0, interfaceC5793k1, z14, null), 3);
        return unit;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0175 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX INFO: renamed from: d */
    public static final Object m20500d(C6432e c6432e, InterfaceC5793k0 interfaceC5793k0, boolean z9, boolean z11, AbstractC9529c abstractC9529c) {
        C5733u c5733u;
        C8269o c8269o;
        InterfaceC5793k0 interfaceC5793k1;
        boolean z12;
        C7983g0 c7983g0M17046b;
        int i11;
        boolean z13;
        InterfaceC5793k0 interfaceC5793k2;
        C8269o c8269o2;
        if (abstractC9529c instanceof C5733u) {
            c5733u = (C5733u) abstractC9529c;
            int i12 = c5733u.f26005L;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c5733u.f26005L = i12 - Integer.MIN_VALUE;
            } else {
                c5733u = new C5733u(abstractC9529c);
            }
        } else {
            c5733u = new C5733u(abstractC9529c);
        }
        Object obj = c5733u.f26004H;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i13 = c5733u.f26005L;
        if (i13 == 0) {
            AbstractC11267qe.m20542b(obj);
            c8269o = new C8269o();
            C6845c c6845c = c8269o.f34837a;
            C7997u c7997u = c6432e.f28193b;
            C7983g0 c7983g0 = c6432e.f28192a;
            C7991o c7991o = c6432e.f28194c;
            AbstractC9154f abstractC9154f = c6432e.f28195d;
            List list = AbstractC7994r.f33901a;
            String strMo10783n = c7991o.mo10783n("Content-Length");
            if (strMo10783n == null) {
                Long lMo2899a = abstractC9154f.mo2899a();
                strMo10783n = lMo2899a != null ? lMo2899a.toString() : null;
            }
            String strMo10783n2 = c7991o.mo10783n("Transfer-Encoding");
            String strMo10783n3 = abstractC9154f.mo2901c().mo10783n("Transfer-Encoding");
            boolean z14 = false;
            boolean z15 = strMo10783n == null || AbstractC6405j.m14274b(strMo10783n3, "chunked") || AbstractC6405j.m14274b(strMo10783n2, "chunked");
            String strMo10783n4 = c7991o.mo10783n("Expect");
            try {
                if (c7983g0.f33877d.isEmpty()) {
                    C7973b0 c7973b0 = new C7973b0();
                    AbstractC11690d0.m20973e(c7973b0, c7983g0);
                    AbstractC11666b0.m20956d(c7973b0, "/");
                    c7983g0M17046b = c7973b0.m17046b();
                } else {
                    c7983g0M17046b = c7983g0;
                }
                c8269o.m17369b(c7997u, z9 ? c7983g0M17046b.f33881h : AbstractC11690d0.m20970b(c7983g0M17046b), C7998v.f33908e.toString());
                if (!(((List) c7991o.f19392c.get("Host")) != null)) {
                    c8269o.m17368a("Host", c7983g0.f33874a.f33866b == c7983g0.m17052a() ? c7983g0.f33875b : AbstractC11690d0.m20971c(c7983g0));
                }
                if (strMo10783n != null && ((!c7997u.equals(C7997u.f33902b) && !c7997u.equals(C7997u.f33904d)) || !(abstractC9154f instanceof C7306c))) {
                    c8269o.m17368a("Content-Length", strMo10783n);
                }
                AbstractC3539m.m10771a(c7991o, abstractC9154f, new C0056t(11, c8269o));
                if (z15 && strMo10783n2 == null && strMo10783n3 == null && !(abstractC9154f instanceof C7306c)) {
                    c8269o.m17368a("Transfer-Encoding", "chunked");
                }
                if (strMo10783n4 != null && !(abstractC9154f instanceof C7306c)) {
                    z14 = true;
                }
                if (z14) {
                    AbstractC6405j.m14275c(strMo10783n4);
                    c8269o.m17368a("Expect", strMo10783n4);
                }
                c6845c.m15035x((byte) 13);
                c6845c.m15035x((byte) 10);
                C6846d c6846dM15032r = c6845c.m15032r();
                interfaceC5793k1 = interfaceC5793k0;
                try {
                    c5733u.f26006e = interfaceC5793k1;
                    c5733u.f26007f = c8269o;
                    z12 = z11;
                    try {
                        c5733u.f26008s = z12;
                        i11 = 1;
                        c5733u.f26005L = 1;
                        C5743c0 c5743c0 = (C5743c0) interfaceC5793k1;
                        if (c5743c0.m13333r0(c6846dM15032r, c5733u) == enumC9174a) {
                            return enumC9174a;
                        }
                        z13 = z12;
                        interfaceC5793k2 = c5743c0;
                        c8269o2 = c8269o;
                    } catch (Throwable th2) {
                        th = th2;
                        if (z12) {
                            AbstractC11355va.m20601a(interfaceC5793k1);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    z12 = z11;
                    if (z12) {
                        AbstractC11355va.m20601a(interfaceC5793k1);
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                interfaceC5793k1 = interfaceC5793k0;
            }
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z13 = c5733u.f26008s;
            c8269o2 = c5733u.f26007f;
            interfaceC5793k2 = c5733u.f26006e;
            try {
                AbstractC11267qe.m20542b(obj);
                i11 = 1;
            } catch (Throwable th5) {
                th = th5;
                c8269o = c8269o2;
                z12 = z13;
                interfaceC5793k1 = interfaceC5793k2;
                if (z12) {
                    try {
                        AbstractC11355va.m20601a(interfaceC5793k1);
                    } catch (Throwable th6) {
                        c8269o.f34837a.close();
                        throw th6;
                    }
                }
                throw th;
            }
        }
        ((C5743c0) interfaceC5793k2).m13334s(i11);
        c8269o2.f34837a.close();
        return Unit.f28134a;
    }
}
