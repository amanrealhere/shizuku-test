package p233j4;

import aq.C0726b0;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C6415t;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.sync.Mutex;
import my.C7414b;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: j4.l */
/* JADX INFO: loaded from: classes.dex */
public final class C6067l extends AbstractC9534h implements Function1 {

    /* JADX INFO: renamed from: H */
    public Object f27055H;

    /* JADX INFO: renamed from: L */
    public Iterator f27056L;

    /* JADX INFO: renamed from: M */
    public int f27057M;

    /* JADX INFO: renamed from: Q */
    public int f27058Q;

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ C6093y f27059X;

    /* JADX INFO: renamed from: Y */
    public final /* synthetic */ C0726b0 f27060Y;

    /* JADX INFO: renamed from: e */
    public Object f27061e;

    /* JADX INFO: renamed from: f */
    public Serializable f27062f;

    /* JADX INFO: renamed from: s */
    public Object f27063s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6067l(C6093y c6093y, C0726b0 c0726b0, Continuation continuation) {
        super(1, continuation);
        this.f27059X = c6093y;
        this.f27060Y = c0726b0;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Continuation continuation) {
        return new C6067l(this.f27059X, this.f27060Y, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C6067l) create((Continuation) obj)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:31:0x00da  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:40:0x0100  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:? A[LOOP:0: B:21:0x00a1->B:51:?, LOOP_END, SYNTHETIC] */
    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        Mutex c7414b;
        Ref$BooleanRef ref$BooleanRef;
        C6415t c6415t;
        C6415t c6415t2;
        Mutex mutex;
        Iterator it;
        Mutex mutex2;
        Ref$BooleanRef ref$BooleanRef2;
        C6415t c6415t3;
        C6065k c6065k;
        C6415t c6415t4;
        Ref$BooleanRef ref$BooleanRef3;
        Function2 function2;
        Object obj2;
        int iHashCode;
        Object objMo13854d;
        Object obj3;
        int i11;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = this.f27058Q;
        C0726b0 c0726b0 = this.f27060Y;
        C6093y c6093y = this.f27059X;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            c7414b = new C7414b();
            ref$BooleanRef = new Ref$BooleanRef();
            c6415t = new C6415t();
            this.f27061e = c7414b;
            this.f27062f = ref$BooleanRef;
            this.f27063s = c6415t;
            this.f27055H = c6415t;
            this.f27058Q = 1;
            obj = C6093y.m13870g(c6093y, true, this);
            if (obj != enumC9174a) {
                c6415t2 = c6415t;
            }
            return enumC9174a;
        }
        if (i12 == 1) {
            c6415t = (C6415t) this.f27055H;
            c6415t2 = (C6415t) this.f27063s;
            ref$BooleanRef = (Ref$BooleanRef) this.f27062f;
            c7414b = (Mutex) this.f27061e;
            AbstractC11267qe.m20542b(obj);
        } else {
            if (i12 == 2) {
                it = this.f27056L;
                c6065k = (C6065k) this.f27055H;
                c6415t3 = (C6415t) this.f27063s;
                ref$BooleanRef2 = (Ref$BooleanRef) this.f27062f;
                mutex2 = (Mutex) this.f27061e;
                AbstractC11267qe.m20542b(obj);
                while (it.hasNext()) {
                    function2 = (Function2) it.next();
                    this.f27061e = mutex2;
                    this.f27062f = ref$BooleanRef2;
                    this.f27063s = c6415t3;
                    this.f27055H = c6065k;
                    this.f27056L = it;
                    this.f27058Q = 2;
                    if (function2.invoke(c6065k, this) == enumC9174a) {
                        return enumC9174a;
                    }
                }
                c6415t2 = c6415t3;
                ref$BooleanRef = ref$BooleanRef2;
                mutex = mutex2;
                c0726b0.f3521d = null;
                this.f27061e = ref$BooleanRef;
                this.f27062f = c6415t2;
                this.f27063s = mutex;
                this.f27055H = null;
                this.f27056L = null;
                this.f27058Q = 3;
                if (mutex.mo14314a(this) != enumC9174a) {
                    c6415t4 = c6415t2;
                    ref$BooleanRef3 = ref$BooleanRef;
                    ref$BooleanRef3.f28135a = true;
                    mutex.mo14315d(null);
                    obj2 = c6415t4.f28155a;
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    InterfaceC6062i0 interfaceC6062i0M13871h = c6093y.m13871h();
                    this.f27061e = obj2;
                    this.f27062f = null;
                    this.f27063s = null;
                    this.f27057M = iHashCode;
                    this.f27058Q = 4;
                    objMo13854d = interfaceC6062i0M13871h.mo13854d(this);
                    if (objMo13854d != enumC9174a) {
                        obj = objMo13854d;
                        obj3 = obj2;
                        i11 = iHashCode;
                    }
                }
                return enumC9174a;
            }
            if (i12 == 3) {
                mutex = (Mutex) this.f27063s;
                c6415t4 = (C6415t) this.f27062f;
                ref$BooleanRef3 = (Ref$BooleanRef) this.f27061e;
                AbstractC11267qe.m20542b(obj);
                try {
                    ref$BooleanRef3.f28135a = true;
                    mutex.mo14315d(null);
                    obj2 = c6415t4.f28155a;
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    InterfaceC6062i0 interfaceC6062i0M13871h2 = c6093y.m13871h();
                    this.f27061e = obj2;
                    this.f27062f = null;
                    this.f27063s = null;
                    this.f27057M = iHashCode;
                    this.f27058Q = 4;
                    objMo13854d = interfaceC6062i0M13871h2.mo13854d(this);
                    if (objMo13854d != enumC9174a) {
                        obj = objMo13854d;
                        obj3 = obj2;
                        i11 = iHashCode;
                    }
                    return enumC9174a;
                } catch (Throwable th2) {
                    mutex.mo14315d(null);
                    throw th2;
                }
            }
            if (i12 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i11 = this.f27057M;
            obj3 = this.f27061e;
            AbstractC11267qe.m20542b(obj);
        }
        return new C6048d(i11, ((Number) obj).intValue(), obj3);
        c6415t.f28155a = ((C6048d) obj).f27004b;
        C6065k c6065k2 = new C6065k(c7414b, ref$BooleanRef, c6415t2, c6093y);
        List list = (List) c0726b0.f3521d;
        if (list != null) {
            it = list.iterator();
            mutex2 = c7414b;
            ref$BooleanRef2 = ref$BooleanRef;
            c6415t3 = c6415t2;
            c6065k = c6065k2;
            while (it.hasNext()) {
                function2 = (Function2) it.next();
                this.f27061e = mutex2;
                this.f27062f = ref$BooleanRef2;
                this.f27063s = c6415t3;
                this.f27055H = c6065k;
                this.f27056L = it;
                this.f27058Q = 2;
                if (function2.invoke(c6065k, this) == enumC9174a) {
                    return enumC9174a;
                }
            }
            c6415t2 = c6415t3;
            ref$BooleanRef = ref$BooleanRef2;
            mutex = mutex2;
        } else {
            mutex = c7414b;
        }
        c0726b0.f3521d = null;
        this.f27061e = ref$BooleanRef;
        this.f27062f = c6415t2;
        this.f27063s = mutex;
        this.f27055H = null;
        this.f27056L = null;
        this.f27058Q = 3;
        if (mutex.mo14314a(this) != enumC9174a) {
            c6415t4 = c6415t2;
            ref$BooleanRef3 = ref$BooleanRef;
            ref$BooleanRef3.f28135a = true;
            mutex.mo14315d(null);
            obj2 = c6415t4.f28155a;
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            } else {
                iHashCode = 0;
            }
            InterfaceC6062i0 interfaceC6062i0M13871h3 = c6093y.m13871h();
            this.f27061e = obj2;
            this.f27062f = null;
            this.f27063s = null;
            this.f27057M = iHashCode;
            this.f27058Q = 4;
            objMo13854d = interfaceC6062i0M13871h3.mo13854d(this);
            if (objMo13854d != enumC9174a) {
                obj = objMo13854d;
                obj3 = obj2;
                i11 = iHashCode;
                return new C6048d(i11, ((Number) obj).intValue(), obj3);
            }
        }
        return enumC9174a;
    }
}
