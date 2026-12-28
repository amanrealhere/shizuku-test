package p305m7;

import androidx.fragment.app.AbstractActivityC0464l0;
import androidx.room.C0665o;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedChannelException;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C6415t;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;
import np.C7608l1;
import p008a7.C0154r0;
import p012ab.C0204p;
import p021ay.AbstractC0878d0;
import p021ay.C0919r;
import p040c0.C1275f;
import p042c2.AbstractC1426f;
import p079d0.C3674u0;
import p079d0.C3676v0;
import p079d0.EnumC3670s0;
import p106dy.C4061j;
import p106dy.InterfaceC4077z;
import p115e8.C4208e;
import p131ey.C4371d1;
import p134f0.C4462i;
import p134f0.C4464k;
import p316n5.ExecutorC7483d;
import p326nt.InterfaceC7650g;
import p356ot.C8004a0;
import p356ot.C8017n;
import p356ot.C8020q;
import p356ot.C8027x;
import p363p0.C8075a;
import p363p0.C8077c;
import p363p0.C8084j;
import p382q0.C8414l2;
import p382q0.C8418m2;
import p447sq.C9481a;
import p450t0.C9619a1;
import p450t0.C9650j1;
import p450t0.InterfaceC9667p0;
import p461tq.AbstractC9875z0;
import p461tq.C9847l0;
import p461tq.EnumC9856q;
import p471u6.C10037b;
import p474u9.AbstractC10074b7;
import p497v6.InterfaceC10686a;
import p522w9.AbstractC11267qe;
import p569y.InterfaceC12187a;
import p578y9.AbstractC12741ye;
import p600z.C12957x;
import p602z2.C12972h;
import p602z2.C12975k;
import p602z2.C12978n;
import p605z5.C13017t;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: m7.m */
/* JADX INFO: loaded from: classes.dex */
public final class C7224m extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public Object f30662H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ Object f30663L;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f30664e;

    /* JADX INFO: renamed from: f */
    public int f30665f;

    /* JADX INFO: renamed from: s */
    public Object f30666s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C7224m(C0919r c0919r, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.f30664e = 11;
        this.f30662H = c0919r;
        this.f30663L = (AbstractC9534h) function2;
    }

    /* JADX WARN: Type inference failed for: r1v8, types: [kotlin.jvm.functions.Function2, su.h] */
    /* JADX WARN: Type inference failed for: r9v21, types: [kotlin.jvm.functions.Function2, su.h] */
    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f30664e) {
            case 0:
                return new C7224m((InterfaceC12187a) this.f30662H, (C12978n) this.f30663L, continuation, 0);
            case 1:
                C7224m c7224m = new C7224m((C7608l1) this.f30662H, (List) this.f30663L, continuation, 1);
                c7224m.f30666s = obj;
                return c7224m;
            case 2:
                return new C7224m((InterfaceC7650g) this.f30662H, (C8027x) this.f30663L, continuation, 2);
            case 3:
                return new C7224m((C8004a0) this.f30663L, continuation);
            case 4:
                return new C7224m((C8084j) this.f30666s, (C8077c) this.f30662H, (C4464k) this.f30663L, continuation, 4);
            case 5:
                C7224m c7224m2 = new C7224m((C4462i) this.f30662H, (C8075a) this.f30663L, continuation, 5);
                c7224m2.f30666s = obj;
                return c7224m2;
            case 6:
                return new C7224m((C8418m2) this.f30666s, (EnumC3670s0) this.f30662H, (C0154r0) this.f30663L, continuation, 6);
            case 7:
                C7224m c7224m3 = new C7224m((C9650j1) this.f30662H, (InterfaceC9667p0) this.f30663L, continuation, 7);
                c7224m3.f30666s = obj;
                return c7224m3;
            case 8:
                C7224m c7224m4 = new C7224m((C10037b) this.f30662H, (AbstractActivityC0464l0) this.f30663L, continuation, 8);
                c7224m4.f30666s = obj;
                return c7224m4;
            case 9:
                return new C7224m((C9847l0) this.f30666s, (String) this.f30662H, (EnumC9856q) this.f30663L, continuation, 9);
            case 10:
                return new C7224m((C6415t) this.f30662H, (C13017t) this.f30663L, continuation, 10);
            case 11:
                C7224m c7224m5 = new C7224m((C0919r) this.f30662H, (Function2) this.f30663L, continuation);
                c7224m5.f30666s = obj;
                return c7224m5;
            default:
                C7224m c7224m6 = new C7224m((Function2) this.f30662H, (C12972h) this.f30663L, continuation);
                c7224m6.f30666s = obj;
                return c7224m6;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f30664e) {
            case 0:
                return ((C7224m) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 1:
                return ((C7224m) create((String) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 2:
                return ((C7224m) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 3:
                return ((C7224m) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 4:
                return ((C7224m) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 5:
                return ((C7224m) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 6:
                return ((C7224m) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 7:
                return ((C7224m) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 8:
                return ((C7224m) create((InterfaceC4077z) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 9:
                return ((C7224m) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 10:
                return ((C7224m) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 11:
                return ((C7224m) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            default:
                return ((C7224m) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:181:0x02f4, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:?, code lost:
    
        throw r0;
     */
    /* JADX WARN: Type inference failed for: r4v16, types: [kotlin.jvm.functions.Function2, su.h] */
    /* JADX WARN: Type inference failed for: r4v18, types: [kotlin.jvm.functions.Function2, su.h] */
    @Override // su.AbstractC9527a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM22251a;
        InterfaceC12187a interfaceC12187a;
        ByteBuffer byteBuffer;
        InterfaceC7650g interfaceC7650g;
        Object obj2;
        Object objM22525a;
        C6415t c6415t;
        CompletableDeferred completableDeferred;
        CompletableDeferred completableDeferred2;
        Object objInvoke;
        Object objInvoke2;
        switch (this.f30664e) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i11 = this.f30665f;
                if (i11 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    InterfaceC12187a interfaceC12187a2 = (InterfaceC12187a) this.f30662H;
                    C12978n c12978n = (C12978n) this.f30663L;
                    this.f30666s = interfaceC12187a2;
                    this.f30665f = 1;
                    objM22251a = AbstractC12741ye.m22251a(c12978n, this);
                    if (objM22251a == enumC9174a) {
                        return enumC9174a;
                    }
                    interfaceC12187a = interfaceC12187a2;
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC12187a = (InterfaceC12187a) this.f30666s;
                    AbstractC11267qe.m20542b(obj);
                    objM22251a = obj;
                }
                return interfaceC12187a.apply(objM22251a);
            case 1:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f30665f;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return obj;
                }
                AbstractC11267qe.m20542b(obj);
                String str = (String) this.f30666s;
                C4208e c4208e = ((C7608l1) this.f30662H).f31862b;
                List list = (List) this.f30663L;
                this.f30665f = 1;
                Serializable serializableM11676w = c4208e.m11676w(list, str, this);
                return serializableM11676w == enumC9174a2 ? enumC9174a2 : serializableM11676w;
            case 2:
                InterfaceC7650g interfaceC7650g2 = (InterfaceC7650g) this.f30662H;
                C8027x c8027x = (C8027x) this.f30663L;
                C4061j c4061j = c8027x.f33984s;
                EnumC9174a enumC9174a3 = EnumC9174a.COROUTINE_SUSPENDED;
                int i13 = this.f30665f;
                try {
                    if (i13 == 0) {
                        AbstractC11267qe.m20542b(obj);
                        ByteBuffer byteBuffer2 = (ByteBuffer) interfaceC7650g2.mo13350k();
                        try {
                            this.f30666s = byteBuffer2;
                            this.f30665f = 1;
                            if (C8027x.m17063a(c8027x, byteBuffer2, this) == enumC9174a3) {
                                return enumC9174a3;
                            }
                        } catch (ClosedChannelException | CancellationException unused) {
                        } catch (C8017n e2) {
                            e = e2;
                            byteBuffer = byteBuffer2;
                            c4061j.m11493l(e, false);
                            interfaceC7650g2.mo13349R(byteBuffer);
                            c4061j.mo11472b(null);
                            return Unit.f28134a;
                        } catch (C8020q e11) {
                            e = e11;
                            byteBuffer = byteBuffer2;
                            c4061j.m11493l(e, false);
                            interfaceC7650g2.mo13349R(byteBuffer);
                            c4061j.mo11472b(null);
                            return Unit.f28134a;
                        }
                        byteBuffer = byteBuffer2;
                    } else {
                        if (i13 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        byteBuffer = (ByteBuffer) this.f30666s;
                        try {
                            AbstractC11267qe.m20542b(obj);
                            break;
                        } catch (ClosedChannelException | CancellationException unused2) {
                        } catch (C8017n e12) {
                            e = e12;
                            c4061j.m11493l(e, false);
                        } catch (C8020q e13) {
                            e = e13;
                            c4061j.m11493l(e, false);
                        }
                    }
                    interfaceC7650g2.mo13349R(byteBuffer);
                    c4061j.mo11472b(null);
                    return Unit.f28134a;
                } catch (Throwable th2) {
                    interfaceC7650g2.mo13349R(enumC9174a3);
                    c4061j.mo11472b(null);
                    throw th2;
                }
            case 3:
                EnumC9174a enumC9174a4 = EnumC9174a.COROUTINE_SUSPENDED;
                int i14 = this.f30665f;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj2 = this.f30662H;
                    interfaceC7650g = (InterfaceC7650g) this.f30666s;
                    try {
                        AbstractC11267qe.m20542b(obj);
                        interfaceC7650g.mo13349R(obj2);
                        return Unit.f28134a;
                    } catch (Throwable th3) {
                        th = th3;
                        interfaceC7650g.mo13349R(obj2);
                        throw th;
                    }
                }
                AbstractC11267qe.m20542b(obj);
                C8004a0 c8004a0 = (C8004a0) this.f30663L;
                InterfaceC7650g interfaceC7650g3 = c8004a0.f33931d;
                Object objMo13350k = interfaceC7650g3.mo13350k();
                try {
                    this.f30666s = interfaceC7650g3;
                    this.f30662H = objMo13350k;
                    this.f30665f = 1;
                    if (C8004a0.m17054a(c8004a0, (ByteBuffer) objMo13350k, this) == enumC9174a4) {
                        return enumC9174a4;
                    }
                    interfaceC7650g = interfaceC7650g3;
                    obj2 = objMo13350k;
                    interfaceC7650g.mo13349R(obj2);
                    return Unit.f28134a;
                } catch (Throwable th4) {
                    th = th4;
                    interfaceC7650g = interfaceC7650g3;
                    obj2 = objMo13350k;
                    interfaceC7650g.mo13349R(obj2);
                    throw th;
                }
            case 4:
                C4464k c4464k = (C4464k) this.f30663L;
                C8077c c8077c = (C8077c) this.f30662H;
                C12957x c12957x = c8077c.f34158p2;
                EnumC9174a enumC9174a5 = EnumC9174a.COROUTINE_SUSPENDED;
                int i15 = this.f30665f;
                try {
                    if (i15 == 0) {
                        AbstractC11267qe.m20542b(obj);
                        C8084j c8084j = (C8084j) this.f30666s;
                        this.f30665f = 1;
                        if (c8084j.m17169a(this) == enumC9174a5) {
                            return enumC9174a5;
                        }
                    } else {
                        if (i15 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC11267qe.m20542b(obj);
                    }
                    c12957x.m22492g(c4464k);
                    AbstractC1426f.m3129n(c8077c);
                    return Unit.f28134a;
                } catch (Throwable th5) {
                    c12957x.m22492g(c4464k);
                    AbstractC1426f.m3129n(c8077c);
                    throw th5;
                }
            case 5:
                EnumC9174a enumC9174a6 = EnumC9174a.COROUTINE_SUSPENDED;
                int i16 = this.f30665f;
                if (i16 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    CoroutineScope coroutineScope = (CoroutineScope) this.f30666s;
                    C4371d1 c4371d1 = ((C4462i) this.f30662H).f21987a;
                    C0665o c0665o = new C0665o(5, (C8075a) this.f30663L, coroutineScope);
                    this.f30665f = 1;
                    c4371d1.getClass();
                    if (C4371d1.m11818n(c4371d1, c0665o, this) == enumC9174a6) {
                        return enumC9174a6;
                    }
                } else {
                    if (i16 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return Unit.f28134a;
            case 6:
                C8418m2 c8418m2 = (C8418m2) this.f30666s;
                C9619a1 c9619a1 = c8418m2.f35705i;
                EnumC9174a enumC9174a7 = EnumC9174a.COROUTINE_SUSPENDED;
                int i17 = this.f30665f;
                if (i17 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    c9619a1.setValue(Boolean.TRUE);
                    C3676v0 c3676v0 = c8418m2.f35710n;
                    C8414l2 c8414l2 = c8418m2.f35709m;
                    EnumC3670s0 enumC3670s0 = (EnumC3670s0) this.f30662H;
                    C0154r0 c0154r0 = (C0154r0) this.f30663L;
                    this.f30665f = 1;
                    c3676v0.getClass();
                    if (AbstractC0878d0.m2372n(new C3674u0(enumC3670s0, c3676v0, c0154r0, c8414l2, null), this) == enumC9174a7) {
                        return enumC9174a7;
                    }
                } else {
                    if (i17 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                c9619a1.setValue(Boolean.FALSE);
                return Unit.f28134a;
            case 7:
                EnumC9174a enumC9174a8 = EnumC9174a.COROUTINE_SUSPENDED;
                int i18 = this.f30665f;
                if (i18 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    CoroutineScope coroutineScope2 = (CoroutineScope) this.f30666s;
                    C9650j1 c9650j1 = (C9650j1) this.f30662H;
                    InterfaceC9667p0 interfaceC9667p0 = (InterfaceC9667p0) this.f30663L;
                    this.f30665f = 1;
                    if (c9650j1.invoke(coroutineScope2, interfaceC9667p0, this) == enumC9174a8) {
                        return enumC9174a8;
                    }
                } else {
                    if (i18 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return Unit.f28134a;
            case 8:
                C10037b c10037b = (C10037b) this.f30662H;
                EnumC9174a enumC9174a9 = EnumC9174a.COROUTINE_SUSPENDED;
                int i19 = this.f30665f;
                if (i19 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    InterfaceC4077z interfaceC4077z = (InterfaceC4077z) this.f30666s;
                    C0204p c0204p = new C0204p(3, interfaceC4077z);
                    ((InterfaceC10686a) c10037b.f41070c).mo20020a((AbstractActivityC0464l0) this.f30663L, new ExecutorC7483d(0), c0204p);
                    C1275f c1275f = new C1275f(11, c10037b, c0204p);
                    this.f30665f = 1;
                    if (AbstractC10074b7.m19329a(interfaceC4077z, c1275f, this) == enumC9174a9) {
                        return enumC9174a9;
                    }
                } else {
                    if (i19 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return Unit.f28134a;
            case 9:
                EnumC9174a enumC9174a10 = EnumC9174a.COROUTINE_SUSPENDED;
                int i21 = this.f30665f;
                if (i21 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    C9847l0 c9847l0 = (C9847l0) this.f30666s;
                    String str2 = (String) this.f30662H;
                    EnumC9856q enumC9856q = (EnumC9856q) this.f30663L;
                    this.f30665f = 1;
                    if (AbstractC9875z0.m19086e(c9847l0, str2, C9481a.f38938a, System.currentTimeMillis(), enumC9856q, this) == enumC9174a10) {
                        return enumC9174a10;
                    }
                } else {
                    if (i21 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return Unit.f28134a;
            case 10:
                EnumC9174a enumC9174a11 = EnumC9174a.COROUTINE_SUSPENDED;
                int i22 = this.f30665f;
                if (i22 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    C6415t c6415t2 = (C6415t) this.f30662H;
                    C13017t c13017t = (C13017t) this.f30663L;
                    this.f30666s = c6415t2;
                    this.f30665f = 1;
                    objM22525a = c13017t.m22525a(this);
                    if (objM22525a == enumC9174a11) {
                        return enumC9174a11;
                    }
                    c6415t = c6415t2;
                } else {
                    if (i22 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c6415t = (C6415t) this.f30666s;
                    AbstractC11267qe.m20542b(obj);
                    objM22525a = obj;
                }
                c6415t.f28155a = objM22525a;
                return Unit.f28134a;
            case 11:
                EnumC9174a enumC9174a12 = EnumC9174a.COROUTINE_SUSPENDED;
                int i23 = this.f30665f;
                if (i23 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    CoroutineScope coroutineScope3 = (CoroutineScope) this.f30666s;
                    completableDeferred = (C0919r) this.f30662H;
                    ?? r5 = (AbstractC9534h) this.f30663L;
                    try {
                        this.f30666s = completableDeferred;
                        this.f30665f = 1;
                        objInvoke = r5.invoke(coroutineScope3, this);
                        if (objInvoke == enumC9174a12) {
                            return enumC9174a12;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        completableDeferred2 = completableDeferred;
                        completableDeferred = completableDeferred2;
                        objInvoke = AbstractC11267qe.m20541a(th);
                    }
                } else {
                    if (i23 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    completableDeferred2 = (CompletableDeferred) this.f30666s;
                    try {
                        AbstractC11267qe.m20542b(obj);
                        completableDeferred = completableDeferred2;
                        objInvoke = obj;
                    } catch (Throwable th7) {
                        th = th7;
                        completableDeferred = completableDeferred2;
                        objInvoke = AbstractC11267qe.m20541a(th);
                    }
                }
                Throwable thM14262a = Result.m14262a(objInvoke);
                if (thM14262a == null) {
                    completableDeferred.m14306M(objInvoke);
                } else {
                    completableDeferred.mo2465L(thM14262a);
                }
                return Unit.f28134a;
            default:
                C12972h c12972h = (C12972h) this.f30663L;
                EnumC9174a enumC9174a13 = EnumC9174a.COROUTINE_SUSPENDED;
                int i24 = this.f30665f;
                try {
                    if (i24 == 0) {
                        AbstractC11267qe.m20542b(obj);
                        CoroutineScope coroutineScope4 = (CoroutineScope) this.f30666s;
                        ?? r11 = (AbstractC9534h) this.f30662H;
                        this.f30665f = 1;
                        objInvoke2 = r11.invoke(coroutineScope4, this);
                        if (objInvoke2 == enumC9174a13) {
                            return enumC9174a13;
                        }
                    } else {
                        if (i24 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC11267qe.m20542b(obj);
                        objInvoke2 = obj;
                    }
                    c12972h.m22514a(objInvoke2);
                    break;
                } catch (CancellationException unused3) {
                    c12972h.f47976d = true;
                    C12975k c12975k = c12972h.f47974b;
                    if (c12975k != null && c12975k.f47979b.cancel(true)) {
                        c12972h.f47973a = null;
                        c12972h.f47974b = null;
                        c12972h.f47975c = null;
                    }
                } catch (Throwable th8) {
                    c12972h.m22515b(th8);
                }
                return Unit.f28134a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7224m(Object obj, Object obj2, Object obj3, Continuation continuation, int i11) {
        super(2, continuation);
        this.f30664e = i11;
        this.f30666s = obj;
        this.f30662H = obj2;
        this.f30663L = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7224m(Object obj, Object obj2, Continuation continuation, int i11) {
        super(2, continuation);
        this.f30664e = i11;
        this.f30662H = obj;
        this.f30663L = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C7224m(Function2 function2, C12972h c12972h, Continuation continuation) {
        super(2, continuation);
        this.f30664e = 12;
        this.f30662H = (AbstractC9534h) function2;
        this.f30663L = c12972h;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7224m(C8004a0 c8004a0, Continuation continuation) {
        super(2, continuation);
        this.f30664e = 3;
        this.f30663L = c8004a0;
    }
}
