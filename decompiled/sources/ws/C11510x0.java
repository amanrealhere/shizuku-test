package ws;

import io.ktor.network.util.AbstractC5734a;
import io.ktor.utils.p222io.C5743c0;
import io.ktor.utils.p222io.C5795l0;
import io.ktor.utils.p222io.InterfaceC5753h0;
import java.io.IOException;
import java.nio.ByteBuffer;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import lt.C6845c;
import p021ay.C0868a0;
import p106dy.C4071t;
import p106dy.InterfaceC4051b0;
import p106dy.InterfaceC4053c0;
import p326nt.InterfaceC7650g;
import p508vs.InterfaceC10798m;
import p522w9.AbstractC11134je;
import p522w9.AbstractC11267qe;
import p522w9.AbstractC11373wa;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ws.x0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C11510x0 implements CoroutineScope, InterfaceC10798m {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4051b0 f44539a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC4053c0 f44540b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC10798m f44541c;

    /* JADX INFO: renamed from: d */
    public final CoroutineContext f44542d;

    public C11510x0(InterfaceC4051b0 input, InterfaceC4053c0 output, InterfaceC10798m socket, CoroutineContext coroutineContext) {
        AbstractC6405j.m14278f(input, "input");
        AbstractC6405j.m14278f(output, "output");
        AbstractC6405j.m14278f(socket, "socket");
        AbstractC6405j.m14278f(coroutineContext, "coroutineContext");
        this.f44539a = input;
        this.f44540b = output;
        this.f44541c = socket;
        this.f44542d = coroutineContext;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0061  */
    /* JADX WARN: Code duplicated, block: B:31:0x006e A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:13:0x002c, B:29:0x0066, B:31:0x006e, B:33:0x0086, B:40:0x00a8, B:41:0x00cc, B:20:0x0045), top: B:56:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0086 A[Catch: all -> 0x0034, TRY_LEAVE, TryCatch #0 {all -> 0x0034, blocks: (B:13:0x002c, B:29:0x0066, B:31:0x006e, B:33:0x0086, B:40:0x00a8, B:41:0x00cc, B:20:0x0045), top: B:56:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x009a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11, types: [dy.b0] */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v4, types: [dy.b0] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r12v0, types: [io.ktor.utils.io.c0] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [io.ktor.utils.io.k0] */
    /* JADX WARN: Type inference failed for: r12v4, types: [dy.b0] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7, types: [dy.b0] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9, types: [io.ktor.utils.io.k0] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [io.ktor.utils.io.k0] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x009a -> B:37:0x009d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: j */
    public static final java.lang.Object m20727j(ws.C11510x0 r11, io.ktor.utils.p222io.C5743c0 r12, su.AbstractC9529c r13) {
        /*
            Method dump skipped, instruction units count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ws.C11510x0.m20727j(ws.x0, io.ktor.utils.io.c0, su.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0077  */
    /* JADX WARN: Code duplicated, block: B:30:0x0087 A[Catch: all -> 0x003a, t -> 0x00b7, TRY_LEAVE, TryCatch #6 {t -> 0x00b7, all -> 0x003a, blocks: (B:13:0x0031, B:28:0x007e, B:30:0x0087, B:32:0x009a, B:36:0x00b3, B:37:0x00b6, B:20:0x004f), top: B:57:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00af, code lost:
    
        if (r14.mo11474k(r10, r0) == r1) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [io.ktor.utils.io.c0] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v4, types: [io.ktor.utils.io.h0] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v11, types: [nt.g] */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [nt.g] */
    /* JADX WARN: Type inference failed for: r14v5, types: [nt.e, nt.f] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v4, types: [nt.g] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6, types: [nt.g] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00af -> B:14:0x0034). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m20728l(C11510x0 c11510x0, C5743c0 c5743c0, AbstractC9529c abstractC9529c) throws Throwable {
        C11506v0 c11506v0;
        ?? r14;
        ?? Mo13350k;
        C11510x0 c11510x1;
        ByteBuffer byteBuffer;
        ByteBuffer byteBuffer2;
        InterfaceC5753h0 interfaceC5753h0;
        C6845c c6845c;
        ?? r15;
        ?? r13;
        ?? r5;
        C5743c0 c5743c1;
        Object objM13281E;
        ?? r16;
        ?? r11;
        if (abstractC9529c instanceof C11506v0) {
            c11506v0 = (C11506v0) abstractC9529c;
            int i11 = c11506v0.f44515X;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c11506v0.f44515X = i11 - Integer.MIN_VALUE;
            } else {
                c11506v0 = new C11506v0(c11510x0, abstractC9529c);
            }
        } else {
            c11506v0 = new C11506v0(c11510x0, abstractC9529c);
        }
        Object obj = c11506v0.f44513M;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        ?? r12 = c11506v0.f44515X;
        try {
            try {
                try {
                    if (r12 == 0) {
                        AbstractC11267qe.m20542b(obj);
                        r14 = AbstractC5734a.f26009a;
                        Mo13350k = r14.mo13350k();
                        try {
                            byteBuffer = (ByteBuffer) Mo13350k;
                            r5 = Mo13350k;
                            r13 = c5743c0;
                            r15 = r14;
                            byteBuffer.clear();
                            c11506v0.f44516e = c11510x0;
                            c11506v0.f44517f = r13;
                            c11506v0.f44518s = r15;
                            c11506v0.f44511H = r5;
                            c11506v0.f44512L = byteBuffer;
                            c11506v0.f44515X = 1;
                            c5743c1 = (C5743c0) r13;
                            objM13281E = c5743c1.m13281E(byteBuffer, c11506v0);
                            if (objM13281E != enumC9174a) {
                                c11510x1 = c11510x0;
                                byteBuffer2 = byteBuffer;
                                interfaceC5753h0 = c5743c1;
                                c5743c0 = r5;
                                r12 = r15;
                                obj = objM13281E;
                                if (((Number) obj).intValue() != -1) {
                                    byteBuffer2.flip();
                                    InterfaceC4053c0 interfaceC4053c0 = c11510x1.f44540b;
                                    EnumC11496q0 enumC11496q0 = EnumC11496q0.ApplicationData;
                                    c6845c = new C6845c();
                                    AbstractC11134je.m20431a(c6845c, byteBuffer2);
                                    C11492o0 c11492o0 = new C11492o0(enumC11496q0, c6845c.m15032r());
                                    c11506v0.f44516e = c11510x1;
                                    c11506v0.f44517f = interfaceC5753h0;
                                    c11506v0.f44518s = r12;
                                    c11506v0.f44511H = c5743c0;
                                    c11506v0.f44512L = byteBuffer2;
                                    c11506v0.f44515X = 2;
                                    r11 = r12;
                                    r16 = c5743c0;
                                }
                                c11510x1.f44540b.mo11472b(null);
                                r12.mo13349R(c5743c0);
                                return Unit.f28134a;
                            }
                            return enumC9174a;
                        } catch (Throwable th2) {
                            th = th2;
                            r14.mo13349R(Mo13350k);
                            throw th;
                        }
                    }
                    if (r12 == 1) {
                        byteBuffer2 = c11506v0.f44512L;
                        Object obj2 = c11506v0.f44511H;
                        InterfaceC7650g interfaceC7650g = c11506v0.f44518s;
                        interfaceC5753h0 = c11506v0.f44517f;
                        c11510x1 = c11506v0.f44516e;
                        AbstractC11267qe.m20542b(obj);
                        r12 = interfaceC7650g;
                        c5743c0 = obj2;
                        if (((Number) obj).intValue() != -1) {
                            try {
                                byteBuffer2.flip();
                                InterfaceC4053c0 interfaceC4053c1 = c11510x1.f44540b;
                                EnumC11496q0 enumC11496q1 = EnumC11496q0.ApplicationData;
                                c6845c = new C6845c();
                                AbstractC11134je.m20431a(c6845c, byteBuffer2);
                                C11492o0 c11492o1 = new C11492o0(enumC11496q1, c6845c.m15032r());
                                c11506v0.f44516e = c11510x1;
                                c11506v0.f44517f = interfaceC5753h0;
                                c11506v0.f44518s = r12;
                                c11506v0.f44511H = c5743c0;
                                c11506v0.f44512L = byteBuffer2;
                                c11506v0.f44515X = 2;
                                r11 = r12;
                                r16 = c5743c0;
                            } catch (Throwable th3) {
                                c6845c.close();
                                throw th3;
                            }
                        }
                        c11510x1.f44540b.mo11472b(null);
                        r12.mo13349R(c5743c0);
                        return Unit.f28134a;
                    }
                    if (r12 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    byteBuffer2 = c11506v0.f44512L;
                    Object obj3 = c11506v0.f44511H;
                    InterfaceC7650g interfaceC7650g2 = c11506v0.f44518s;
                    interfaceC5753h0 = c11506v0.f44517f;
                    c11510x1 = c11506v0.f44516e;
                    AbstractC11267qe.m20542b(obj);
                    r11 = interfaceC7650g2;
                    r16 = obj3;
                    r15 = r11;
                    r5 = r16;
                    r13 = interfaceC5753h0;
                    byteBuffer = byteBuffer2;
                    c11510x0 = c11510x1;
                    byteBuffer.clear();
                    c11506v0.f44516e = c11510x0;
                    c11506v0.f44517f = r13;
                    c11506v0.f44518s = r15;
                    c11506v0.f44511H = r5;
                    c11506v0.f44512L = byteBuffer;
                    c11506v0.f44515X = 1;
                    c5743c1 = (C5743c0) r13;
                    objM13281E = c5743c1.m13281E(byteBuffer, c11506v0);
                    if (objM13281E != enumC9174a) {
                        c11510x1 = c11510x0;
                        byteBuffer2 = byteBuffer;
                        interfaceC5753h0 = c5743c1;
                        c5743c0 = r5;
                        r12 = r15;
                        obj = objM13281E;
                        if (((Number) obj).intValue() != -1) {
                            byteBuffer2.flip();
                            InterfaceC4053c0 interfaceC4053c2 = c11510x1.f44540b;
                            EnumC11496q0 enumC11496q2 = EnumC11496q0.ApplicationData;
                            c6845c = new C6845c();
                            AbstractC11134je.m20431a(c6845c, byteBuffer2);
                            C11492o0 c11492o2 = new C11492o0(enumC11496q2, c6845c.m15032r());
                            c11506v0.f44516e = c11510x1;
                            c11506v0.f44517f = interfaceC5753h0;
                            c11506v0.f44518s = r12;
                            c11506v0.f44511H = c5743c0;
                            c11506v0.f44512L = byteBuffer2;
                            c11506v0.f44515X = 2;
                            r11 = r12;
                            r16 = c5743c0;
                        }
                        c11510x1.f44540b.mo11472b(null);
                        r12.mo13349R(c5743c0);
                        return Unit.f28134a;
                    }
                    return enumC9174a;
                } catch (C4071t unused) {
                    c11510x1 = c11510x0;
                    c5743c0 = r5;
                    r12 = r15;
                } catch (Throwable th4) {
                    c11510x1 = c11510x0;
                    th = th4;
                    c11510x1.f44540b.mo11472b(null);
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
                r14 = r12;
                Mo13350k = c5743c0;
            }
        } catch (C4071t unused2) {
        } catch (Throwable th6) {
            th = th6;
        }
    }

    @Override // p508vs.InterfaceC10788c
    /* JADX INFO: renamed from: a */
    public final C5795l0 mo20135a(C5743c0 c5743c0) {
        CoroutineContext coroutineContext = this.f44542d.mo2091j(new C0868a0("cio-tls-output-loop"));
        C11508w0 c11508w0 = new C11508w0(this, null, 1);
        AbstractC6405j.m14278f(coroutineContext, "coroutineContext");
        return AbstractC11373wa.m20613a(this, coroutineContext, c5743c0, false, c11508w0);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f44541c.close();
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: d */
    public final CoroutineContext mo1514d() {
        return this.f44542d;
    }

    @Override // p508vs.InterfaceC10787b, p021ay.InterfaceC0905m0
    public final void dispose() {
        this.f44541c.dispose();
    }

    @Override // p508vs.InterfaceC10786a
    /* JADX INFO: renamed from: h */
    public final C5795l0 mo20134h(C5743c0 c5743c0) {
        CoroutineContext coroutineContext = this.f44542d.mo2091j(new C0868a0("cio-tls-input-loop"));
        C11508w0 c11508w0 = new C11508w0(this, null, 0);
        AbstractC6405j.m14278f(coroutineContext, "coroutineContext");
        return AbstractC11373wa.m20613a(this, coroutineContext, c5743c0, false, c11508w0);
    }
}
