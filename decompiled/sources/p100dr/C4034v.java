package p100dr;

import androidx.room.ExecutorC0625a1;
import androidx.work.impl.WorkDatabase;
import aq.C0726b0;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6414s;
import kotlinx.coroutines.CoroutineScope;
import lu.C6864m;
import p008a7.C0120a0;
import p015ak.C0270e;
import p187h7.C5351t;
import p302m4.C7149a;
import p302m4.C7154f;
import p522w9.AbstractC11267qe;
import p578y9.AbstractC12383ef;
import p606z6.C13049m0;
import p606z6.EnumC13047l0;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: dr.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C4034v extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ Object f20886H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ Object f20887L;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f20888e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f20889f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ long f20890s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4034v(int i11, long j11, Object obj, Object obj2, Continuation continuation) {
        super(2, continuation);
        this.f20888e = i11;
        this.f20886H = obj;
        this.f20887L = obj2;
        this.f20890s = j11;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f20888e) {
            case 0:
                int i11 = 0;
                C4034v c4034v = new C4034v(i11, this.f20890s, (C0120a0) this.f20886H, (String) this.f20887L, continuation);
                c4034v.f20889f = obj;
                return c4034v;
            case 1:
                int i12 = 1;
                C4034v c4034v2 = new C4034v(i12, this.f20890s, (C6414s) this.f20886H, (C7154f) this.f20887L, continuation);
                c4034v2.f20889f = obj;
                return c4034v2;
            default:
                C4034v c4034v3 = new C4034v((C7154f) this.f20886H, this.f20890s, (C7154f) this.f20887L, continuation);
                c4034v3.f20889f = obj;
                return c4034v3;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f20888e) {
            case 0:
                return ((C4034v) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 1:
                C4034v c4034v = (C4034v) create((C7149a) obj, (Continuation) obj2);
                Unit unit = Unit.f28134a;
                c4034v.invokeSuspend(unit);
                return unit;
            default:
                C4034v c4034v2 = (C4034v) create((C7149a) obj, (Continuation) obj2);
                Unit unit2 = Unit.f28134a;
                c4034v2.invokeSuspend(unit2);
                return unit2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:24:0x00bc A[Catch: all -> 0x00e2, TryCatch #0 {all -> 0x00e2, blocks: (B:12:0x005c, B:13:0x009e, B:15:0x00a4, B:17:0x00b1, B:21:0x00b7, B:33:0x00dd, B:24:0x00bc, B:29:0x00ce), top: B:41:0x005c }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:47:? A[RETURN, SYNTHETIC] */
    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        Object objM20541a;
        Boolean bool;
        Object next;
        C13049m0 c13049m0;
        long j11;
        boolean z9;
        EnumC13047l0 enumC13047l0;
        int i11 = this.f20888e;
        Unit unit = Unit.f28134a;
        Object obj2 = this.f20887L;
        long jLongValue = this.f20890s;
        Object obj3 = this.f20886H;
        switch (i11) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                C0120a0 c0120a0 = (C0120a0) obj3;
                String name = (String) obj2;
                try {
                    WorkDatabase workDatabase = c0120a0.f315c;
                    C0726b0 executor = c0120a0.f316d;
                    AbstractC6405j.m14278f(workDatabase, "<this>");
                    AbstractC6405j.m14278f(executor, "executor");
                    AbstractC6405j.m14278f(name, "name");
                    C5351t c5351t = new C5351t(name, 7);
                    ExecutorC0625a1 executorC0625a1 = (ExecutorC0625a1) executor.f3519b;
                    AbstractC6405j.m14277e(executorC0625a1, "getSerialTaskExecutor(...)");
                    List list = (List) AbstractC12383ef.m21905a(executorC0625a1, "loadStatusFuture", new C0270e(12, c5351t, workDatabase)).f47979b.get(3L, TimeUnit.SECONDS);
                    AbstractC6405j.m14275c(list);
                    Iterator it = list.iterator();
                    do {
                        if (it.hasNext()) {
                            next = it.next();
                            enumC13047l0 = ((C13049m0) next).f48193b;
                            if (enumC13047l0 != EnumC13047l0.ENQUEUED) {
                            }
                        } else {
                            next = null;
                        }
                        c13049m0 = (C13049m0) next;
                        if (c13049m0 == null) {
                            j11 = c13049m0.f48202k;
                            if (j11 == Long.MAX_VALUE && j11 > 0) {
                                z9 = j11 <= (jLongValue * 1000) + System.currentTimeMillis();
                            }
                            objM20541a = Boolean.valueOf(z9);
                            bool = Boolean.FALSE;
                            if (objM20541a instanceof C6864m) {
                                return bool;
                            }
                            return objM20541a;
                        }
                        objM20541a = Boolean.valueOf(z9);
                        bool = Boolean.FALSE;
                        if (objM20541a instanceof C6864m) {
                            return bool;
                        }
                        return objM20541a;
                    } while (enumC13047l0 != EnumC13047l0.BLOCKED);
                    c13049m0 = (C13049m0) next;
                    if (c13049m0 == null) {
                        j11 = c13049m0.f48202k;
                        if (j11 == Long.MAX_VALUE) {
                        }
                        objM20541a = Boolean.valueOf(z9);
                        bool = Boolean.FALSE;
                        if (objM20541a instanceof C6864m) {
                            return bool;
                        }
                        return objM20541a;
                    }
                    objM20541a = Boolean.valueOf(z9);
                    break;
                } catch (Throwable th2) {
                    objM20541a = AbstractC11267qe.m20541a(th2);
                }
                bool = Boolean.FALSE;
                if (objM20541a instanceof C6864m) {
                    return bool;
                }
                return objM20541a;
            case 1:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                C7149a c7149a = (C7149a) this.f20889f;
                C6414s c6414s = (C6414s) obj3;
                C7154f c7154f = (C7154f) obj2;
                Long l11 = (Long) c7149a.m15494c(c7154f);
                if (l11 != null) {
                    jLongValue = l11.longValue();
                }
                c6414s.f28154a = jLongValue;
                c7149a.m15496e(c7154f, new Long(c6414s.f28154a));
                return unit;
            default:
                EnumC9174a enumC9174a3 = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                C7149a c7149a2 = (C7149a) this.f20889f;
                Long l12 = new Long(jLongValue);
                c7149a2.getClass();
                c7149a2.m15497f((C7154f) obj3, l12);
                c7149a2.m15495d((C7154f) obj2);
                return unit;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4034v(C7154f c7154f, long j11, C7154f c7154f2, Continuation continuation) {
        super(2, continuation);
        this.f20888e = 2;
        this.f20886H = c7154f;
        this.f20890s = j11;
        this.f20887L = c7154f2;
    }
}
