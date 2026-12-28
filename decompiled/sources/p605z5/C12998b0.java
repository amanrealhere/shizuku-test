package p605z5;

import android.database.SQLException;
import androidx.fragment.app.C0436e0;
import androidx.room.EnumC0628b1;
import androidx.room.InterfaceC0631c1;
import androidx.sqlite.SQLiteConnection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7337t;
import mu.C7328k;
import p457t9.C9781v;
import p474u9.AbstractC10184l7;
import p522w9.AbstractC11229oe;
import p522w9.AbstractC11267qe;
import p578y9.AbstractC12489ke;
import ru.EnumC9174a;
import su.AbstractC9529c;
import su.AbstractC9534h;

/* JADX INFO: renamed from: z5.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class C12998b0 implements InterfaceC0631c1, InterfaceC13000c0 {

    /* JADX INFO: renamed from: a */
    public final C9781v f48056a;

    /* JADX INFO: renamed from: b */
    public final C13004g f48057b;

    /* JADX INFO: renamed from: c */
    public final boolean f48058c;

    /* JADX INFO: renamed from: d */
    public final C7328k f48059d;

    /* JADX INFO: renamed from: e */
    public volatile boolean f48060e;

    public C12998b0(C9781v connectionElementKey, C13004g c13004g, boolean z9) {
        AbstractC6405j.m14278f(connectionElementKey, "connectionElementKey");
        this.f48056a = connectionElementKey;
        this.f48057b = c13004g;
        this.f48058c = z9;
        this.f48059d = new C7328k();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.room.InterfaceC0688z
    /* JADX INFO: renamed from: a */
    public final Object mo2098a(String str, Function1 function1, AbstractC9529c abstractC9529c) {
        C12996a0 c12996a0;
        C13004g c13004g;
        if (abstractC9529c instanceof C12996a0) {
            c12996a0 = (C12996a0) abstractC9529c;
            int i11 = c12996a0.f48052M;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c12996a0.f48052M = i11 - Integer.MIN_VALUE;
            } else {
                c12996a0 = new C12996a0(this, abstractC9529c);
            }
        } else {
            c12996a0 = new C12996a0(this, abstractC9529c);
        }
        Object obj = c12996a0.f48050H;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c12996a0.f48052M;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            if (this.f48060e) {
                AbstractC10184l7.m19464b(21, "Connection is recycled");
                throw null;
            }
            C12995a c12995a = (C12995a) c12996a0.getContext().mo2090U(this.f48056a);
            if (c12995a == null || c12995a.f48049b != this) {
                AbstractC10184l7.m19464b(21, "Attempted to use connection on a different coroutine");
                throw null;
            }
            c13004g = this.f48057b;
            c12996a0.f48053e = str;
            c12996a0.f48054f = function1;
            c12996a0.f48055s = c13004g;
            c12996a0.f48052M = 1;
            if (c13004g.f48083b.mo14314a(c12996a0) == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13004g c13004g2 = c12996a0.f48055s;
            function1 = c12996a0.f48054f;
            String str2 = c12996a0.f48053e;
            AbstractC11267qe.m20542b(obj);
            c13004g = c13004g2;
            str = str2;
        }
        try {
            C13018u c13018u = new C13018u(this, this.f48057b.mo2099d0(str));
            try {
                Object objInvoke = function1.invoke(c13018u);
                AbstractC12489ke.m21999a(c13018u, null);
                c13004g.mo14315d(null);
                return objInvoke;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC12489ke.m21999a(c13018u, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            c13004g.mo14315d(null);
            throw th4;
        }
    }

    @Override // androidx.room.InterfaceC0631c1
    /* JADX INFO: renamed from: b */
    public final Object mo2062b(EnumC0628b1 enumC0628b1, Function2 function2, AbstractC9534h abstractC9534h) {
        if (this.f48060e) {
            AbstractC10184l7.m19464b(21, "Connection is recycled");
            throw null;
        }
        C12995a c12995a = (C12995a) abstractC9534h.getContext().mo2090U(this.f48056a);
        if (c12995a != null && c12995a.f48049b == this) {
            return m22522g(enumC0628b1, function2, abstractC9534h);
        }
        AbstractC10184l7.m19464b(21, "Attempted to use connection on a different coroutine");
        throw null;
    }

    @Override // androidx.room.InterfaceC0631c1
    /* JADX INFO: renamed from: c */
    public final Boolean mo2063c(Continuation continuation) {
        if (this.f48060e) {
            AbstractC10184l7.m19464b(21, "Connection is recycled");
            throw null;
        }
        C12995a c12995a = (C12995a) continuation.getContext().mo2090U(this.f48056a);
        if (c12995a != null && c12995a.f48049b == this) {
            return Boolean.valueOf(!this.f48059d.isEmpty() || this.f48057b.f48082a.inTransaction());
        }
        AbstractC10184l7.m19464b(21, "Attempted to use connection on a different coroutine");
        throw null;
    }

    @Override // p605z5.InterfaceC13000c0
    /* JADX INFO: renamed from: d */
    public final SQLiteConnection mo22519d() {
        return this.f48057b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: e */
    public final Object m22520e(EnumC0628b1 enumC0628b1, AbstractC9529c abstractC9529c) {
        C13021x c13021x;
        C13004g c13004g;
        C7328k c7328k = this.f48059d;
        if (abstractC9529c instanceof C13021x) {
            c13021x = (C13021x) abstractC9529c;
            int i11 = c13021x.f48142L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c13021x.f48142L = i11 - Integer.MIN_VALUE;
            } else {
                c13021x = new C13021x(this, abstractC9529c);
            }
        } else {
            c13021x = new C13021x(this, abstractC9529c);
        }
        Object obj = c13021x.f48145s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c13021x.f48142L;
        C13004g c13004g2 = this.f48057b;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            c13021x.f48143e = enumC0628b1;
            c13021x.f48144f = c13004g2;
            c13021x.f48142L = 1;
            if (c13004g2.f48083b.mo14314a(c13021x) == enumC9174a) {
                return enumC9174a;
            }
            c13004g = c13004g2;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13004g c13004g3 = c13021x.f48144f;
            EnumC0628b1 enumC0628b2 = c13021x.f48143e;
            AbstractC11267qe.m20542b(obj);
            c13004g = c13004g3;
            enumC0628b1 = enumC0628b2;
        }
        try {
            int i13 = c7328k.f30916c;
            if (c7328k.isEmpty()) {
                int i14 = AbstractC13020w.f48140a[enumC0628b1.ordinal()];
                if (i14 == 1) {
                    AbstractC10184l7.m19463a("BEGIN DEFERRED TRANSACTION", c13004g2);
                } else if (i14 == 2) {
                    AbstractC10184l7.m19463a("BEGIN IMMEDIATE TRANSACTION", c13004g2);
                } else {
                    if (i14 != 3) {
                        throw new C0436e0(7);
                    }
                    AbstractC10184l7.m19463a("BEGIN EXCLUSIVE TRANSACTION", c13004g2);
                }
            } else {
                AbstractC10184l7.m19463a("SAVEPOINT '" + i13 + '\'', c13004g2);
            }
            c7328k.addLast(new C13019v(i13));
            Unit unit = Unit.f28134a;
            c13004g.mo14315d(null);
            return unit;
        } catch (Throwable th2) {
            c13004g.mo14315d(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX INFO: renamed from: f */
    public final Object m22521f(boolean z9, AbstractC9529c abstractC9529c) {
        C13022y c13022y;
        C13004g c13004g;
        C7328k c7328k = this.f48059d;
        if (abstractC9529c instanceof C13022y) {
            c13022y = (C13022y) abstractC9529c;
            int i11 = c13022y.f48147L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c13022y.f48147L = i11 - Integer.MIN_VALUE;
            } else {
                c13022y = new C13022y(this, abstractC9529c);
            }
        } else {
            c13022y = new C13022y(this, abstractC9529c);
        }
        Object obj = c13022y.f48150s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c13022y.f48147L;
        C13004g c13004g2 = this.f48057b;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            c13022y.f48149f = c13004g2;
            c13022y.f48148e = z9;
            c13022y.f48147L = 1;
            if (c13004g2.f48083b.mo14314a(c13022y) == enumC9174a) {
                return enumC9174a;
            }
            c13004g = c13004g2;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z9 = c13022y.f48148e;
            c13004g = c13022y.f48149f;
            AbstractC11267qe.m20542b(obj);
        }
        try {
            if (c7328k.isEmpty()) {
                throw new IllegalStateException("Not in a transaction");
            }
            C13019v c13019v = (C13019v) AbstractC7337t.m15790t(c7328k);
            if (z9) {
                c13019v.getClass();
                if (c7328k.isEmpty()) {
                    AbstractC10184l7.m19463a("END TRANSACTION", c13004g2);
                } else {
                    AbstractC10184l7.m19463a("RELEASE SAVEPOINT '" + c13019v.f48139a + '\'', c13004g2);
                }
            } else if (c7328k.isEmpty()) {
                AbstractC10184l7.m19463a("ROLLBACK TRANSACTION", c13004g2);
            } else {
                AbstractC10184l7.m19463a("ROLLBACK TRANSACTION TO SAVEPOINT '" + c13019v.f48139a + '\'', c13004g2);
            }
            Unit unit = Unit.f28134a;
            c13004g.mo14315d(null);
            return unit;
        } catch (Throwable th2) {
            c13004g.mo14315d(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0086  */
    /* JADX WARN: Code duplicated, block: B:46:0x0092 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public final Object m22522g(EnumC0628b1 enumC0628b1, Function2 function2, AbstractC9529c abstractC9529c) throws Throwable {
        C13023z c13023z;
        SQLException e2;
        Throwable th2;
        int i11;
        boolean z9;
        if (abstractC9529c instanceof C13023z) {
            c13023z = (C13023z) abstractC9529c;
            int i12 = c13023z.f48153M;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c13023z.f48153M = i12 - Integer.MIN_VALUE;
            } else {
                c13023z = new C13023z(this, abstractC9529c);
            }
        } else {
            c13023z = new C13023z(this, abstractC9529c);
        }
        Object objInvoke = c13023z.f48151H;
        Object obj = EnumC9174a.COROUTINE_SUSPENDED;
        int i13 = c13023z.f48153M;
        try {
            if (i13 == 0) {
                AbstractC11267qe.m20542b(objInvoke);
                if (enumC0628b1 == null) {
                    enumC0628b1 = EnumC0628b1.DEFERRED;
                }
                c13023z.f48154e = function2;
                c13023z.f48153M = 1;
                if (m22520e(enumC0628b1, c13023z) != obj) {
                }
                return obj;
            }
            if (i13 == 1) {
                function2 = (Function2) c13023z.f48154e;
                AbstractC11267qe.m20542b(objInvoke);
            } else {
                if (i13 != 2) {
                    if (i13 == 3 || i13 == 4) {
                        Object obj2 = c13023z.f48154e;
                        AbstractC11267qe.m20542b(objInvoke);
                        return obj2;
                    }
                    if (i13 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th2 = c13023z.f48155f;
                    th = (Throwable) c13023z.f48154e;
                    try {
                        AbstractC11267qe.m20542b(objInvoke);
                        throw th2;
                    } catch (SQLException e11) {
                        e2 = e11;
                        if (th != null) {
                            throw e2;
                        }
                        AbstractC11229oe.m20518a(th, e2);
                        throw th2;
                    }
                }
                i11 = c13023z.f48156s;
                AbstractC11267qe.m20542b(objInvoke);
            }
            z9 = i11 != 0;
            c13023z.f48154e = objInvoke;
            c13023z.f48153M = 3;
            if (m22521f(z9, c13023z) != obj) {
                return obj;
            }
            return objInvoke;
            C13007j c13007j = new C13007j(1, this);
            c13023z.f48154e = null;
            c13023z.f48156s = 1;
            c13023z.f48153M = 2;
            objInvoke = function2.invoke(c13007j, c13023z);
            if (objInvoke != obj) {
                i11 = 1;
                if (i11 != 0) {
                }
                c13023z.f48154e = objInvoke;
                c13023z.f48153M = 3;
                if (m22521f(z9, c13023z) != obj) {
                    return objInvoke;
                }
            }
            return obj;
        } catch (Throwable th3) {
            th = th3;
            try {
                throw th;
            } catch (Throwable th4) {
                try {
                    c13023z.f48154e = th;
                    c13023z.f48155f = th4;
                    c13023z.f48153M = 5;
                    if (m22521f(false, c13023z) != obj) {
                        throw th4;
                    }
                } catch (SQLException e12) {
                    e2 = e12;
                    th2 = th4;
                    if (th != null) {
                        throw e2;
                    }
                    AbstractC11229oe.m20518a(th, e2);
                    throw th2;
                }
            }
        }
    }
}
