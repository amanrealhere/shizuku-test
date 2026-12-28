package ws;

import io.ktor.utils.p222io.InterfaceC5793k0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import lt.C6845c;
import p106dy.AbstractC4065n;
import p106dy.C4056e;
import p106dy.C4061j;
import p106dy.InterfaceC4050b;
import p522w9.AbstractC11267qe;
import p522w9.AbstractC11355va;
import p561xs.InterfaceC12091g;
import p578y9.AbstractC12416gc;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: ws.a0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C11464a0 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f44396H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C11478h0 f44397L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ InterfaceC5793k0 f44398M;

    /* JADX INFO: renamed from: e */
    public C4056e f44399e;

    /* JADX INFO: renamed from: f */
    public int f44400f;

    /* JADX INFO: renamed from: s */
    public int f44401s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11464a0(C11478h0 c11478h0, InterfaceC5793k0 interfaceC5793k0, Continuation continuation) {
        super(2, continuation);
        this.f44397L = c11478h0;
        this.f44398M = interfaceC5793k0;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        C11464a0 c11464a0 = new C11464a0(this.f44397L, this.f44398M, continuation);
        c11464a0.f44396H = obj;
        return c11464a0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C11464a0) create((InterfaceC4050b) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0070  */
    /* JADX WARN: Code duplicated, block: B:27:0x0072  */
    /* JADX WARN: Code duplicated, block: B:30:0x007d A[Catch: all -> 0x0047, TRY_LEAVE, TryCatch #0 {all -> 0x0047, blocks: (B:24:0x0062, B:28:0x0075, B:30:0x007d, B:40:0x00ac, B:18:0x0043, B:23:0x0051, B:13:0x0033, B:32:0x0085, B:34:0x0095, B:37:0x009c), top: B:63:0x000b, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0085 A[Catch: all -> 0x0038, TRY_ENTER, TryCatch #1 {all -> 0x0038, blocks: (B:13:0x0033, B:32:0x0085, B:34:0x0095, B:37:0x009c), top: B:65:0x0033, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0094  */
    /* JADX WARN: Code duplicated, block: B:36:0x009b  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b7  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a8, code lost:
    
        if (p578y9.AbstractC12416gc.m21933e(r5, r10, r13) == r0) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00e5, code lost:
    
        if (p578y9.AbstractC12416gc.m21933e(r5, r2, r13) == r0) goto L56;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00a8 -> B:41:0x00b5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00ac -> B:41:0x00b5). Please report as a decompilation issue!!! */
    @Override // su.AbstractC9527a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th2;
        Object obj2;
        C4056e c4056e;
        int i11;
        Object obj3;
        C6845c c6845c;
        C11492o0 c11492o0;
        C11492o0 c11492o0Mo21524a;
        Object objM11475a;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = this.f44401s;
        InterfaceC5793k0 interfaceC5793k0 = this.f44398M;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(obj);
                obj2 = (InterfaceC4050b) this.f44396H;
                AbstractC4065n abstractC4065n = (AbstractC4065n) obj2;
                abstractC4065n.getClass();
                C4061j c4061j = abstractC4065n.f20954d;
                c4061j.getClass();
                c4056e = new C4056e(c4061j);
                i11 = 0;
                this.f44396H = obj2;
                this.f44399e = c4056e;
                this.f44400f = i11;
                this.f44401s = 1;
                objM11475a = c4056e.m11475a(this);
                if (objM11475a == enumC9174a) {
                    obj3 = obj2;
                    obj = objM11475a;
                    if (((Boolean) obj).booleanValue()) {
                        c11492o0 = (C11492o0) c4056e.m11476c();
                        if (i11 != 0) {
                            c11492o0Mo21524a = ((InterfaceC12091g) this.f44397L.f44460f.getValue()).mo21524a(c11492o0);
                        } else {
                            c11492o0Mo21524a = c11492o0;
                        }
                        if (c11492o0.f44492a == EnumC11496q0.ChangeCipherSpec) {
                            i11 = 1;
                        }
                        this.f44396H = obj3;
                        this.f44399e = c4056e;
                        this.f44400f = i11;
                        this.f44401s = 2;
                    } else {
                        EnumC11496q0 enumC11496q0 = EnumC11496q0.Alert;
                        c6845c = new C6845c();
                        c6845c.m15035x((byte) EnumC11497r.WARNING.m20724b());
                        c6845c.m15035x((byte) EnumC11501t.CloseNotify.m20726b());
                        C11492o0 c11492o1 = new C11492o0(enumC11496q0, c6845c.m15032r());
                        this.f44396H = null;
                        this.f44399e = null;
                        this.f44401s = 3;
                    }
                }
                return enumC9174a;
            }
            if (i12 == 1) {
                i11 = this.f44400f;
                c4056e = this.f44399e;
                obj3 = (InterfaceC4050b) this.f44396H;
                AbstractC11267qe.m20542b(obj);
                if (((Boolean) obj).booleanValue()) {
                    c11492o0 = (C11492o0) c4056e.m11476c();
                    if (i11 != 0) {
                        c11492o0Mo21524a = ((InterfaceC12091g) this.f44397L.f44460f.getValue()).mo21524a(c11492o0);
                    } else {
                        c11492o0Mo21524a = c11492o0;
                    }
                    if (c11492o0.f44492a == EnumC11496q0.ChangeCipherSpec) {
                        i11 = 1;
                    }
                    this.f44396H = obj3;
                    this.f44399e = c4056e;
                    this.f44400f = i11;
                    this.f44401s = 2;
                } else {
                    EnumC11496q0 enumC11496q1 = EnumC11496q0.Alert;
                    c6845c = new C6845c();
                    c6845c.m15035x((byte) EnumC11497r.WARNING.m20724b());
                    c6845c.m15035x((byte) EnumC11501t.CloseNotify.m20726b());
                    C11492o0 c11492o2 = new C11492o0(enumC11496q1, c6845c.m15032r());
                    this.f44396H = null;
                    this.f44399e = null;
                    this.f44401s = 3;
                }
                return enumC9174a;
            }
            if (i12 == 2) {
                i11 = this.f44400f;
                c4056e = this.f44399e;
                obj3 = (InterfaceC4050b) this.f44396H;
                try {
                    AbstractC11267qe.m20542b(obj);
                } catch (Throwable th3) {
                    AbstractC4065n abstractC4065n2 = (AbstractC4065n) obj3;
                    abstractC4065n2.getClass();
                    abstractC4065n2.mo11472b(th3);
                }
                obj2 = obj3;
                this.f44396H = obj2;
                this.f44399e = c4056e;
                this.f44400f = i11;
                this.f44401s = 1;
                objM11475a = c4056e.m11475a(this);
                if (objM11475a == enumC9174a) {
                    obj3 = obj2;
                    obj = objM11475a;
                    if (((Boolean) obj).booleanValue()) {
                        c11492o0 = (C11492o0) c4056e.m11476c();
                        if (i11 != 0) {
                            c11492o0Mo21524a = ((InterfaceC12091g) this.f44397L.f44460f.getValue()).mo21524a(c11492o0);
                        } else {
                            c11492o0Mo21524a = c11492o0;
                        }
                        if (c11492o0.f44492a == EnumC11496q0.ChangeCipherSpec) {
                            i11 = 1;
                        }
                        this.f44396H = obj3;
                        this.f44399e = c4056e;
                        this.f44400f = i11;
                        this.f44401s = 2;
                    } else {
                        EnumC11496q0 enumC11496q2 = EnumC11496q0.Alert;
                        c6845c = new C6845c();
                        try {
                            c6845c.m15035x((byte) EnumC11497r.WARNING.m20724b());
                            c6845c.m15035x((byte) EnumC11501t.CloseNotify.m20726b());
                            C11492o0 c11492o3 = new C11492o0(enumC11496q2, c6845c.m15032r());
                            this.f44396H = null;
                            this.f44399e = null;
                            this.f44401s = 3;
                        } catch (Throwable th4) {
                            c6845c.close();
                            throw th4;
                        }
                    }
                }
                return enumC9174a;
            }
            if (i12 == 3) {
                AbstractC11267qe.m20542b(obj);
            } else {
                if (i12 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th2 = (Throwable) this.f44396H;
                AbstractC11267qe.m20542b(obj);
            }
            AbstractC11355va.m20601a(interfaceC5793k0);
            return Unit.f28134a;
        } catch (Throwable th5) {
            EnumC11496q0 enumC11496q3 = EnumC11496q0.Alert;
            C6845c c6845c2 = new C6845c();
            try {
                c6845c2.m15035x((byte) EnumC11497r.WARNING.m20724b());
                c6845c2.m15035x((byte) EnumC11501t.CloseNotify.m20726b());
                C11492o0 c11492o4 = new C11492o0(enumC11496q3, c6845c2.m15032r());
                this.f44396H = th5;
                this.f44399e = null;
                this.f44401s = 4;
                if (AbstractC12416gc.m21933e(interfaceC5793k0, c11492o4, this) != enumC9174a) {
                    th2 = th5;
                }
                return enumC9174a;
            } catch (Throwable th6) {
                c6845c2.close();
                throw th6;
            }
        }
        AbstractC11355va.m20601a(interfaceC5793k0);
        throw th2;
    }
}
