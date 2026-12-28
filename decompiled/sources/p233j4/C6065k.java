package p233j4;

import aq.C0741k;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6415t;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.sync.Mutex;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: j4.k */
/* JADX INFO: loaded from: classes.dex */
public final class C6065k {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Mutex f27049a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Ref$BooleanRef f27050b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C6415t f27051c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C6093y f27052d;

    public C6065k(Mutex mutex, Ref$BooleanRef ref$BooleanRef, C6415t c6415t, C6093y c6093y) {
        this.f27049a = mutex;
        this.f27050b = ref$BooleanRef;
        this.f27051c = c6415t;
        this.f27052d = c6093y;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b2 A[Catch: all -> 0x0054, TRY_LEAVE, TryCatch #0 {all -> 0x0054, blocks: (B:21:0x0050, B:35:0x00aa, B:37:0x00b2), top: B:52:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m13862a(C0741k c0741k, AbstractC9529c abstractC9529c) throws Throwable {
        C6063j c6063j;
        Mutex mutex;
        Ref$BooleanRef ref$BooleanRef;
        C6415t c6415t;
        C6093y c6093y;
        Function2 function2;
        Mutex mutex2;
        Mutex mutex3;
        C6415t c6415t2;
        Object obj;
        if (abstractC9529c instanceof C6063j) {
            c6063j = (C6063j) abstractC9529c;
            int i11 = c6063j.f27041X;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6063j.f27041X = i11 - Integer.MIN_VALUE;
            } else {
                c6063j = new C6063j(this, abstractC9529c);
            }
        } else {
            c6063j = new C6063j(this, abstractC9529c);
        }
        Object obj2 = c6063j.f27039M;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c6063j.f27041X;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(obj2);
                c6063j.f27042e = c0741k;
                mutex = this.f27049a;
                c6063j.f27043f = mutex;
                ref$BooleanRef = this.f27050b;
                c6063j.f27044s = ref$BooleanRef;
                c6415t = this.f27051c;
                c6063j.f27037H = c6415t;
                c6093y = this.f27052d;
                c6063j.f27038L = c6093y;
                c6063j.f27041X = 1;
                function2 = c0741k;
                if (mutex.mo14314a(c6063j) != enumC9174a) {
                }
                return enumC9174a;
            }
            if (i12 != 1) {
                if (i12 != 2) {
                    if (i12 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj = c6063j.f27044s;
                    c6415t2 = (C6415t) c6063j.f27043f;
                    mutex2 = (Mutex) c6063j.f27042e;
                    try {
                        AbstractC11267qe.m20542b(obj2);
                        c6415t2.f28155a = obj;
                        Object obj3 = c6415t2.f28155a;
                        mutex2.mo14315d(null);
                        return obj3;
                    } catch (Throwable th2) {
                        th = th2;
                        mutex2.mo14315d(null);
                        throw th;
                    }
                }
                c6093y = (C6093y) c6063j.f27044s;
                c6415t2 = (C6415t) c6063j.f27043f;
                mutex3 = (Mutex) c6063j.f27042e;
                try {
                    AbstractC11267qe.m20542b(obj2);
                    if (!AbstractC6405j.m14274b(obj2, c6415t2.f28155a)) {
                        c6063j.f27042e = mutex3;
                        c6063j.f27043f = c6415t2;
                        c6063j.f27044s = obj2;
                        c6063j.f27041X = 3;
                        if (c6093y.m13873j(obj2, false, c6063j) != enumC9174a) {
                            obj = obj2;
                            mutex2 = mutex3;
                            c6415t2.f28155a = obj;
                        }
                        return enumC9174a;
                    }
                    mutex2 = mutex3;
                    Object obj4 = c6415t2.f28155a;
                    mutex2.mo14315d(null);
                    return obj4;
                } catch (Throwable th3) {
                    th = th3;
                    mutex2 = mutex3;
                    mutex2.mo14315d(null);
                    throw th;
                }
            }
            c6093y = c6063j.f27038L;
            C6415t c6415t3 = c6063j.f27037H;
            ref$BooleanRef = (Ref$BooleanRef) c6063j.f27044s;
            Mutex mutex4 = (Mutex) c6063j.f27043f;
            Function2 function3 = (Function2) c6063j.f27042e;
            AbstractC11267qe.m20542b(obj2);
            c6415t = c6415t3;
            function2 = function3;
            mutex = mutex4;
            if (ref$BooleanRef.f28135a) {
                throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
            }
            Object obj5 = c6415t.f28155a;
            c6063j.f27042e = mutex;
            c6063j.f27043f = c6415t;
            c6063j.f27044s = c6093y;
            c6063j.f27037H = null;
            c6063j.f27038L = null;
            c6063j.f27041X = 2;
            Object objInvoke = function2.invoke(obj5, c6063j);
            if (objInvoke != enumC9174a) {
                mutex3 = mutex;
                obj2 = objInvoke;
                c6415t2 = c6415t;
                if (!AbstractC6405j.m14274b(obj2, c6415t2.f28155a)) {
                    c6063j.f27042e = mutex3;
                    c6063j.f27043f = c6415t2;
                    c6063j.f27044s = obj2;
                    c6063j.f27041X = 3;
                    if (c6093y.m13873j(obj2, false, c6063j) != enumC9174a) {
                        obj = obj2;
                        mutex2 = mutex3;
                        c6415t2.f28155a = obj;
                    }
                } else {
                    mutex2 = mutex3;
                }
                Object obj6 = c6415t2.f28155a;
                mutex2.mo14315d(null);
                return obj6;
            }
            return enumC9174a;
        } catch (Throwable th4) {
            th = th4;
            mutex2 = mutex;
            mutex2.mo14315d(null);
            throw th;
        }
    }
}
