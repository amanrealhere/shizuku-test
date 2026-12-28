package p605z5;

import android.database.SQLException;
import androidx.fragment.app.C0436e0;
import androidx.room.EnumC0628b1;
import androidx.room.InterfaceC0631c1;
import androidx.sqlite.SQLiteConnection;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6403h;
import kotlin.jvm.internal.AbstractC6405j;
import p113e6.InterfaceC4197a;
import p292lp.C6831y;
import p474u9.AbstractC10184l7;
import p522w9.AbstractC11229oe;
import p522w9.AbstractC11267qe;
import p578y9.AbstractC12489ke;
import ru.EnumC9174a;
import su.AbstractC9529c;
import su.AbstractC9534h;

/* JADX INFO: renamed from: z5.o */
/* JADX INFO: loaded from: classes.dex */
public final class C13012o implements InterfaceC0631c1, InterfaceC13000c0 {

    /* JADX INFO: renamed from: a */
    public final AbstractC6403h f48109a;

    /* JADX INFO: renamed from: b */
    public final SQLiteConnection f48110b;

    /* JADX INFO: renamed from: c */
    public final AtomicInteger f48111c;

    /* JADX INFO: renamed from: d */
    public EnumC0628b1 f48112d;

    /* JADX WARN: Multi-variable type inference failed */
    public C13012o(Function2 function2, SQLiteConnection delegate) {
        AbstractC6405j.m14278f(delegate, "delegate");
        this.f48109a = (AbstractC6403h) function2;
        this.f48110b = delegate;
        this.f48111c = new AtomicInteger(0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v3, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.h] */
    @Override // androidx.room.InterfaceC0688z
    /* JADX INFO: renamed from: a */
    public final Object mo2098a(String str, Function1 function1, AbstractC9529c abstractC9529c) {
        C13010m c13010m;
        if (abstractC9529c instanceof C13010m) {
            c13010m = (C13010m) abstractC9529c;
            int i11 = c13010m.f48102L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c13010m.f48102L = i11 - Integer.MIN_VALUE;
            } else {
                c13010m = new C13010m(this, abstractC9529c);
            }
        } else {
            c13010m = new C13010m(this, abstractC9529c);
        }
        Object objMo2063c = c13010m.f48105s;
        Object obj = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c13010m.f48102L;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objMo2063c);
            c13010m.f48103e = str;
            c13010m.f48104f = function1;
            c13010m.f48102L = 1;
            objMo2063c = mo2063c(c13010m);
            if (objMo2063c != obj) {
            }
        }
        if (i12 != 1) {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objMo2063c);
            return objMo2063c;
        }
        function1 = c13010m.f48104f;
        str = c13010m.f48103e;
        AbstractC11267qe.m20542b(objMo2063c);
        if (((Boolean) objMo2063c).booleanValue()) {
            C13011n c13011n = new C13011n(this, str, function1, null);
            c13010m.f48103e = null;
            c13010m.f48104f = null;
            c13010m.f48102L = 2;
            Object objInvoke = this.f48109a.invoke(c13011n, c13010m);
            return objInvoke == obj ? obj : objInvoke;
        }
        InterfaceC4197a interfaceC4197aMo2099d0 = this.f48110b.mo2099d0(str);
        try {
            Object objInvoke2 = function1.invoke(interfaceC4197aMo2099d0);
            AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, null);
            return objInvoke2;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, th2);
                throw th3;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.h] */
    @Override // androidx.room.InterfaceC0631c1
    /* JADX INFO: renamed from: b */
    public final Object mo2062b(EnumC0628b1 enumC0628b1, Function2 function2, AbstractC9534h abstractC9534h) {
        Object objInvoke = this.f48109a.invoke(new C6831y(this, enumC0628b1, function2, (Continuation) null), abstractC9534h);
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        return objInvoke;
    }

    @Override // androidx.room.InterfaceC0631c1
    /* JADX INFO: renamed from: c */
    public final Boolean mo2063c(Continuation continuation) {
        return Boolean.valueOf(this.f48112d != null || this.f48110b.inTransaction());
    }

    @Override // p605z5.InterfaceC13000c0
    /* JADX INFO: renamed from: d */
    public final SQLiteConnection mo22519d() {
        return this.f48110b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m22524e(EnumC0628b1 enumC0628b1, Function2 function2, AbstractC9529c abstractC9529c) {
        C13009l c13009l;
        if (abstractC9529c instanceof C13009l) {
            c13009l = (C13009l) abstractC9529c;
            int i11 = c13009l.f48097H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c13009l.f48097H = i11 - Integer.MIN_VALUE;
            } else {
                c13009l = new C13009l(this, abstractC9529c);
            }
        } else {
            c13009l = new C13009l(this, abstractC9529c);
        }
        Object objInvoke = c13009l.f48099f;
        Object obj = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c13009l.f48097H;
        AtomicInteger atomicInteger = this.f48111c;
        int i13 = 1;
        SQLiteConnection sQLiteConnection = this.f48110b;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(objInvoke);
                int i14 = AbstractC13008k.f48096a[enumC0628b1.ordinal()];
                if (i14 == 1) {
                    AbstractC10184l7.m19463a("BEGIN DEFERRED TRANSACTION", sQLiteConnection);
                } else if (i14 == 2) {
                    AbstractC10184l7.m19463a("BEGIN IMMEDIATE TRANSACTION", sQLiteConnection);
                } else {
                    if (i14 != 3) {
                        throw new C0436e0(7);
                    }
                    AbstractC10184l7.m19463a("BEGIN EXCLUSIVE TRANSACTION", sQLiteConnection);
                }
                if (atomicInteger.incrementAndGet() > 0) {
                    this.f48112d = enumC0628b1;
                }
                Object c13007j = new C13007j(0, this);
                c13009l.f48098e = 1;
                c13009l.f48097H = 1;
                objInvoke = function2.invoke(c13007j, c13009l);
                if (objInvoke == obj) {
                    return obj;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i13 = c13009l.f48098e;
                AbstractC11267qe.m20542b(objInvoke);
            }
            if (atomicInteger.decrementAndGet() == 0) {
                this.f48112d = null;
            }
            if (i13 != 0) {
                AbstractC10184l7.m19463a("END TRANSACTION", sQLiteConnection);
                return objInvoke;
            }
            AbstractC10184l7.m19463a("ROLLBACK TRANSACTION", sQLiteConnection);
            return objInvoke;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                try {
                    if (atomicInteger.decrementAndGet() == 0) {
                        this.f48112d = null;
                    }
                    AbstractC10184l7.m19463a("ROLLBACK TRANSACTION", sQLiteConnection);
                } catch (SQLException e2) {
                    AbstractC11229oe.m20518a(th2, e2);
                }
                throw th3;
            }
        }
    }
}
