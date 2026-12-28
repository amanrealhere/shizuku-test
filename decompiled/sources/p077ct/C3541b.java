package p077ct;

import io.ktor.utils.p222io.C5743c0;
import io.ktor.utils.p222io.InterfaceC5753h0;
import io.ktor.utils.p222io.InterfaceC5793k0;
import java.io.Closeable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import lt.AbstractC6848f;
import lt.C6846d;
import p522w9.AbstractC11267qe;
import p522w9.AbstractC11355va;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: ct.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C3541b extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public InterfaceC5753h0 f19334H;

    /* JADX INFO: renamed from: L */
    public C6846d f19335L;

    /* JADX INFO: renamed from: M */
    public int f19336M;

    /* JADX INFO: renamed from: Q */
    public int f19337Q;

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ InterfaceC5753h0 f19338X;

    /* JADX INFO: renamed from: Y */
    public final /* synthetic */ InterfaceC5793k0 f19339Y;

    /* JADX INFO: renamed from: Z */
    public final /* synthetic */ C5743c0 f19340Z;

    /* JADX INFO: renamed from: e */
    public Closeable f19341e;

    /* JADX INFO: renamed from: f */
    public InterfaceC5793k0 f19342f;

    /* JADX INFO: renamed from: s */
    public InterfaceC5793k0 f19343s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3541b(InterfaceC5753h0 interfaceC5753h0, InterfaceC5793k0 interfaceC5793k0, C5743c0 c5743c0, Continuation continuation) {
        super(2, continuation);
        this.f19338X = interfaceC5753h0;
        this.f19339Y = interfaceC5793k0;
        this.f19340Z = c5743c0;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new C3541b(this.f19338X, this.f19339Y, this.f19340Z, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C3541b) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(3:38|82|39) */
    /* JADX WARN: Can't wrap try/catch for region: R(6:33|72|34|70|35|(3:38|82|39)) */
    /* JADX WARN: Code duplicated, block: B:26:0x005e A[Catch: all -> 0x004f, TryCatch #8 {all -> 0x004f, blocks: (B:49:0x00de, B:24:0x0055, B:26:0x005e, B:28:0x0067, B:30:0x006d, B:33:0x0085, B:58:0x00ee, B:59:0x00ef, B:62:0x00fe, B:19:0x004b, B:34:0x0088, B:48:0x00d3, B:56:0x00ec, B:55:0x00e9, B:52:0x00e4), top: B:85:0x004b, inners: #1, #7 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00fe A[Catch: all -> 0x004f, TRY_ENTER, TRY_LEAVE, TryCatch #8 {all -> 0x004f, blocks: (B:49:0x00de, B:24:0x0055, B:26:0x005e, B:28:0x0067, B:30:0x006d, B:33:0x0085, B:58:0x00ee, B:59:0x00ef, B:62:0x00fe, B:19:0x004b, B:34:0x0088, B:48:0x00d3, B:56:0x00ec, B:55:0x00e9, B:52:0x00e4), top: B:85:0x004b, inners: #1, #7 }] */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c6, code lost:
    
        if (((io.ktor.utils.p222io.C5743c0) r9).m13333r0(r10, r14) == r0) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00c9, code lost:
    
        r10 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00cb, code lost:
    
        r15 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00cd, code lost:
    
        r1 = r5;
        r9 = r7;
        r10 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00d1, code lost:
    
        r15 = th;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00c6 -> B:49:0x00de). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00d3 -> B:49:0x00de). Please report as a decompilation issue!!! */
    @Override // su.AbstractC9527a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Throwable th2;
        Closeable closeable;
        InterfaceC5793k0 interfaceC5793k0;
        InterfaceC5793k0 interfaceC5793k1;
        InterfaceC5753h0 interfaceC5753h0;
        int i11;
        InterfaceC5793k0 interfaceC5793k2;
        C6846d c6846d;
        C6846d c6846d2;
        C6846d c6846dM15037D;
        C5743c0 c5743c0;
        Throwable thM13337u;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = this.f19337Q;
        InterfaceC5753h0 interfaceC5753h1 = this.f19338X;
        C5743c0 c5743c1 = this.f19340Z;
        InterfaceC5793k0 interfaceC5793k3 = this.f19339Y;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            if (((C5743c0) interfaceC5753h1).m13339v()) {
            }
            thM13337u = ((C5743c0) interfaceC5753h1).m13337u();
            if (thM13337u != null) {
                throw thM13337u;
            }
            return Unit.f28134a;
        }
        if (i12 != 1) {
            if (i12 != 2) {
                if (i12 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC5753h0 = this.f19334H;
                interfaceC5793k1 = this.f19343s;
                interfaceC5793k0 = this.f19342f;
                closeable = this.f19341e;
                try {
                    AbstractC11267qe.m20542b(obj);
                } catch (Throwable th3) {
                    th2 = th3;
                    ((C5743c0) interfaceC5753h0).mo13305b(th2);
                    interfaceC5793k0.mo13305b(th2);
                    interfaceC5793k1.mo13305b(th2);
                }
                closeable.close();
                if (!((C5743c0) interfaceC5753h1).m13339v() || (((C5743c0) interfaceC5793k3).m13341w() && c5743c1.m13341w())) {
                    thM13337u = ((C5743c0) interfaceC5753h1).m13337u();
                    if (thM13337u != null) {
                        throw thM13337u;
                    }
                    return Unit.f28134a;
                }
                this.f19341e = null;
                this.f19342f = null;
                this.f19343s = null;
                this.f19334H = null;
                this.f19335L = null;
                this.f19337Q = 1;
                obj = ((C5743c0) interfaceC5753h1).m13292P(4096L, this);
                if (obj != enumC9174a) {
                    try {
                        closeable = (Closeable) obj;
                        c6846d2 = (C6846d) closeable;
                        c6846dM15037D = c6846d2.m15037D();
                        this.f19341e = closeable;
                        this.f19342f = interfaceC5793k3;
                        this.f19343s = c5743c1;
                        this.f19334H = interfaceC5753h1;
                        this.f19335L = c6846d2;
                        this.f19336M = 0;
                        this.f19337Q = 2;
                        c5743c0 = (C5743c0) interfaceC5793k3;
                        if (c5743c0.m13333r0(c6846dM15037D, this) != enumC9174a) {
                            i11 = 0;
                            interfaceC5753h0 = interfaceC5753h1;
                            interfaceC5793k2 = c5743c0;
                            c6846d = c6846d2;
                            interfaceC5793k1 = c5743c1;
                            C6846d c6846dM15037D2 = c6846d.m15037D();
                            this.f19341e = closeable;
                            this.f19342f = interfaceC5793k2;
                            this.f19343s = interfaceC5793k1;
                            this.f19334H = interfaceC5753h0;
                            this.f19335L = null;
                            this.f19336M = i11;
                            this.f19337Q = 3;
                        }
                    } catch (Throwable th4) {
                        try {
                            closeable.close();
                        } catch (Throwable th5) {
                            AbstractC6848f.m15038a(th4, th5);
                        }
                        throw th4;
                    }
                }
                return enumC9174a;
            }
            int i13 = this.f19336M;
            C6846d c6846d3 = this.f19335L;
            InterfaceC5753h0 interfaceC5753h2 = this.f19334H;
            InterfaceC5793k0 interfaceC5793k4 = this.f19343s;
            interfaceC5793k2 = this.f19342f;
            Closeable closeable2 = this.f19341e;
            try {
                AbstractC11267qe.m20542b(obj);
                i11 = i13;
                interfaceC5753h0 = interfaceC5753h2;
                c6846d = c6846d3;
                interfaceC5793k1 = interfaceC5793k4;
                closeable = closeable2;
            } catch (Throwable th6) {
                th2 = th6;
                interfaceC5753h0 = interfaceC5753h2;
                interfaceC5793k1 = interfaceC5793k4;
                interfaceC5793k0 = interfaceC5793k2;
                closeable = closeable2;
                ((C5743c0) interfaceC5753h0).mo13305b(th2);
                interfaceC5793k0.mo13305b(th2);
                interfaceC5793k1.mo13305b(th2);
                closeable.close();
                if (((C5743c0) interfaceC5753h1).m13339v()) {
                }
                thM13337u = ((C5743c0) interfaceC5753h1).m13337u();
                if (thM13337u != null) {
                    throw thM13337u;
                }
                return Unit.f28134a;
            }
            C6846d c6846dM15037D3 = c6846d.m15037D();
            this.f19341e = closeable;
            this.f19342f = interfaceC5793k2;
            this.f19343s = interfaceC5793k1;
            this.f19334H = interfaceC5753h0;
            this.f19335L = null;
            this.f19336M = i11;
            this.f19337Q = 3;
            ((C5743c0) interfaceC5753h0).mo13305b(th2);
            interfaceC5793k0.mo13305b(th2);
            interfaceC5793k1.mo13305b(th2);
            closeable.close();
            if (((C5743c0) interfaceC5753h1).m13339v()) {
            }
            thM13337u = ((C5743c0) interfaceC5753h1).m13337u();
            if (thM13337u != null) {
                throw thM13337u;
            }
            return Unit.f28134a;
        }
        try {
            AbstractC11267qe.m20542b(obj);
            closeable = (Closeable) obj;
            c6846d2 = (C6846d) closeable;
            c6846dM15037D = c6846d2.m15037D();
            this.f19341e = closeable;
            this.f19342f = interfaceC5793k3;
            this.f19343s = c5743c1;
            this.f19334H = interfaceC5753h1;
            this.f19335L = c6846d2;
            this.f19336M = 0;
            this.f19337Q = 2;
            c5743c0 = (C5743c0) interfaceC5793k3;
            if (c5743c0.m13333r0(c6846dM15037D, this) != enumC9174a) {
                i11 = 0;
                interfaceC5753h0 = interfaceC5753h1;
                interfaceC5793k2 = c5743c0;
                c6846d = c6846d2;
                interfaceC5793k1 = c5743c1;
                C6846d c6846dM15037D4 = c6846d.m15037D();
                this.f19341e = closeable;
                this.f19342f = interfaceC5793k2;
                this.f19343s = interfaceC5793k1;
                this.f19334H = interfaceC5753h0;
                this.f19335L = null;
                this.f19336M = i11;
                this.f19337Q = 3;
            }
            return enumC9174a;
        } catch (Throwable th7) {
            try {
                interfaceC5793k3.mo13305b(th7);
                c5743c1.mo13305b(th7);
            } finally {
                AbstractC11355va.m20601a(interfaceC5793k3);
                AbstractC11355va.m20601a(c5743c1);
            }
        }
    }
}
