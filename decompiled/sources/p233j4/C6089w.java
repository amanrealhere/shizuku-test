package p233j4;

import a20.C0072c;
import androidx.lifecycle.C0548l0;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6413r;
import kotlin.jvm.internal.C6415t;
import p021ay.AbstractC0878d0;
import p522w9.AbstractC11267qe;
import p522w9.AbstractC11283rb;
import p578y9.AbstractC12417gd;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: j4.w */
/* JADX INFO: loaded from: classes.dex */
public final class C6089w extends AbstractC9534h implements Function1 {

    /* JADX INFO: renamed from: H */
    public Object f27146H;

    /* JADX INFO: renamed from: L */
    public Object f27147L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ Object f27148M;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f27149e = 2;

    /* JADX INFO: renamed from: f */
    public int f27150f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f27151s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C6089w(C6093y c6093y, CoroutineContext coroutineContext, Function2 function2, Continuation continuation) {
        super(1, continuation);
        this.f27151s = c6093y;
        this.f27147L = coroutineContext;
        this.f27148M = (AbstractC9534h) function2;
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [kotlin.jvm.functions.Function2, su.h] */
    @Override // su.AbstractC9527a
    public final Continuation create(Continuation continuation) {
        switch (this.f27149e) {
            case 0:
                return new C6089w((C6415t) this.f27147L, (C6093y) this.f27151s, (C6413r) this.f27148M, continuation);
            case 1:
                return new C6089w((C6093y) this.f27151s, (CoroutineContext) this.f27147L, (Function2) this.f27148M, continuation);
            default:
                return new C6089w((C6058g0) this.f27151s, this.f27148M, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.f27149e) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((C6089w) create(continuation)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code duplicated, block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ed  */
    /* JADX WARN: Type inference failed for: r7v2, types: [kotlin.jvm.functions.Function2, su.h] */
    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws Exception {
        C6415t c6415t;
        C6413r c6413r;
        C6048d c6048d;
        Object obj2;
        int iHashCode;
        Throwable th2;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        switch (this.f27149e) {
            case 0:
                C6413r c6413r2 = (C6413r) this.f27148M;
                C6415t c6415t2 = (C6415t) this.f27147L;
                C6093y c6093y = (C6093y) this.f27151s;
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i11 = this.f27150f;
                try {
                    if (i11 != 0) {
                        if (i11 == 1) {
                            c6415t = (C6415t) ((Serializable) this.f27146H);
                            AbstractC11267qe.m20542b(obj);
                        } else {
                            if (i11 != 2) {
                                if (i11 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                c6413r2 = (C6413r) ((Serializable) this.f27146H);
                                AbstractC11267qe.m20542b(obj);
                                c6413r2.f28153a = ((Number) obj).intValue();
                                return Unit.f28134a;
                            }
                            c6413r = (C6413r) ((Serializable) this.f27146H);
                            AbstractC11267qe.m20542b(obj);
                        }
                        c6413r.f28153a = ((Number) obj).intValue();
                        return Unit.f28134a;
                    }
                    AbstractC11267qe.m20542b(obj);
                    this.f27146H = c6415t2;
                    this.f27150f = 1;
                    obj = c6093y.m13872i(this);
                    if (obj == enumC9174a) {
                        return enumC9174a;
                    }
                    c6415t = c6415t2;
                    c6415t.f28155a = obj;
                    InterfaceC6062i0 interfaceC6062i0M13871h = c6093y.m13871h();
                    this.f27146H = c6413r2;
                    this.f27150f = 2;
                    obj = interfaceC6062i0M13871h.mo13854d(this);
                    if (obj == enumC9174a) {
                        return enumC9174a;
                    }
                    c6413r = c6413r2;
                    c6413r.f28153a = ((Number) obj).intValue();
                    return Unit.f28134a;
                } catch (C6042b unused) {
                    Object obj3 = c6415t2.f28155a;
                    this.f27146H = c6413r2;
                    this.f27150f = 3;
                    obj = c6093y.m13873j(obj3, true, this);
                    if (obj == enumC9174a) {
                        return enumC9174a;
                    }
                }
            case 1:
                C6093y c6093y2 = (C6093y) this.f27151s;
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f27150f;
                if (i12 != 0) {
                    if (i12 == 1) {
                        AbstractC11267qe.m20542b(obj);
                    } else {
                        if (i12 != 2) {
                            if (i12 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            Object obj4 = this.f27146H;
                            AbstractC11267qe.m20542b(obj);
                            return obj4;
                        }
                        c6048d = (C6048d) this.f27146H;
                        AbstractC11267qe.m20542b(obj);
                    }
                    obj2 = c6048d.f27004b;
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    if (iHashCode == c6048d.f27005c) {
                        throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
                    }
                    if (!AbstractC6405j.m14274b(c6048d.f27004b, obj)) {
                        this.f27146H = obj;
                        this.f27150f = 3;
                        if (c6093y2.m13873j(obj, true, this) == enumC9174a2) {
                            return enumC9174a2;
                        }
                    }
                    return obj;
                }
                AbstractC11267qe.m20542b(obj);
                this.f27150f = 1;
                obj = C6093y.m13870g(c6093y2, true, this);
                if (obj == enumC9174a2) {
                    return enumC9174a2;
                }
                c6048d = (C6048d) obj;
                CoroutineContext coroutineContext = (CoroutineContext) this.f27147L;
                C0548l0 c0548l0 = new C0548l0((Function2) this.f27148M, c6048d, (Continuation) null);
                this.f27146H = c6048d;
                this.f27150f = 2;
                obj = AbstractC0878d0.m2355M(coroutineContext, c0548l0, this);
                if (obj == enumC9174a2) {
                    return enumC9174a2;
                }
                obj2 = c6048d.f27004b;
                if (obj2 != null) {
                    iHashCode = obj2.hashCode();
                } else {
                    iHashCode = 0;
                }
                if (iHashCode == c6048d.f27005c) {
                    throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
                }
                if (!AbstractC6405j.m14274b(c6048d.f27004b, obj)) {
                    this.f27146H = obj;
                    this.f27150f = 3;
                    if (c6093y2.m13873j(obj, true, this) == enumC9174a2) {
                        return enumC9174a2;
                    }
                }
                return obj;
            default:
                C6058g0 c6058g0 = (C6058g0) this.f27151s;
                File file = c6058g0.f26982a;
                EnumC9174a enumC9174a3 = EnumC9174a.COROUTINE_SUSPENDED;
                int i13 = this.f27150f;
                Unit unit = Unit.f28134a;
                if (i13 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    try {
                        FileOutputStream fileOutputStream3 = new FileOutputStream(file);
                        Object obj5 = this.f27148M;
                        try {
                            InterfaceC6088v0 interfaceC6088v0 = c6058g0.f26983b;
                            C0072c c0072c = new C0072c(fileOutputStream3, 2, false);
                            this.f27146H = fileOutputStream3;
                            this.f27147L = fileOutputStream3;
                            this.f27150f = 1;
                            interfaceC6088v0.mo6275c(obj5, c0072c);
                            if (unit == enumC9174a3) {
                                return enumC9174a3;
                            }
                            fileOutputStream = fileOutputStream3;
                            fileOutputStream2 = fileOutputStream;
                        } catch (Throwable th3) {
                            th2 = th3;
                            fileOutputStream = fileOutputStream3;
                            throw th2;
                        }
                    } catch (Exception e2) {
                        if (e2 instanceof FileNotFoundException) {
                            throw AbstractC11283rb.m20546a(file.getParent(), (FileNotFoundException) e2);
                        }
                        throw e2;
                    }
                } else {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fileOutputStream2 = (FileOutputStream) this.f27147L;
                    fileOutputStream = (FileOutputStream) this.f27146H;
                    try {
                        AbstractC11267qe.m20542b(obj);
                    } catch (Throwable th4) {
                        th2 = th4;
                        try {
                            throw th2;
                        } catch (Throwable th5) {
                            AbstractC12417gd.m21935a(fileOutputStream, th2);
                            throw th5;
                        }
                    }
                }
                fileOutputStream2.getFD().sync();
                AbstractC12417gd.m21935a(fileOutputStream, null);
                return unit;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6089w(C6058g0 c6058g0, Object obj, Continuation continuation) {
        super(1, continuation);
        this.f27151s = c6058g0;
        this.f27148M = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6089w(C6415t c6415t, C6093y c6093y, C6413r c6413r, Continuation continuation) {
        super(1, continuation);
        this.f27147L = c6415t;
        this.f27151s = c6093y;
        this.f27148M = c6413r;
    }
}
