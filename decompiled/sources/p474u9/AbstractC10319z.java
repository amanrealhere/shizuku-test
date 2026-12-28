package p474u9;

import androidx.lifecycle.C0548l0;
import androidx.room.C0663n0;
import androidx.room.C0689z0;
import androidx.room.RoomDatabase;
import androidx.sqlite.SQLiteConnection;
import com.sec.spac.core.data.local.p075db.dao.C3361v;
import java.util.ListIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import nu.C7653c;
import nu.C7654d;
import p021ay.AbstractC0878d0;
import p046c6.C1562b;
import p046c6.C1563c;
import p046c6.C1564d;
import p046c6.C1565e;
import p046c6.C1566f;
import p046c6.C1567g;
import p113e6.InterfaceC4197a;
import p243jn.AbstractC6161j;
import p405qu.C8703g;
import p522w9.AbstractC11267qe;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12329bf;
import p578y9.AbstractC12489ke;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: u9.z */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10319z {
    /* JADX INFO: renamed from: a */
    public static final void m19573a(SQLiteConnection connection) {
        AbstractC6405j.m14278f(connection, "connection");
        C7654d c7654dM15775e = AbstractC7333p.m15775e();
        InterfaceC4197a interfaceC4197aMo2099d0 = connection.mo2099d0("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (interfaceC4197aMo2099d0.step()) {
            try {
                c7654dM15775e.add(interfaceC4197aMo2099d0.mo2055H(0));
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, th2);
                    throw th3;
                }
            }
        }
        AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, null);
        ListIterator listIterator = AbstractC7333p.m15773c(c7654dM15775e).listIterator(0);
        while (true) {
            C7653c c7653c = (C7653c) listIterator;
            if (!c7653c.hasNext()) {
                return;
            }
            String str = (String) c7653c.next();
            if (AbstractC12172v.m21694o(str, "room_fts_content_sync_", false)) {
                AbstractC10184l7.m19463a("DROP TRIGGER IF EXISTS ".concat(str), connection);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static final CoroutineContext m19574b(RoomDatabase roomDatabase, boolean z9, AbstractC9529c abstractC9529c) {
        C0689z0 c0689z0 = (C0689z0) abstractC9529c.getContext().mo2090U(C0689z0.f3325b);
        CoroutineContext coroutineContext = c0689z0 != null ? c0689z0.f3326a : null;
        if (roomDatabase.inCompatibilityMode()) {
            if (coroutineContext != null) {
                return roomDatabase.getQueryContext().mo2091j(coroutineContext);
            }
            return z9 ? roomDatabase.getTransactionContext$room_runtime() : roomDatabase.getQueryContext();
        }
        CoroutineContext queryContext = roomDatabase.getQueryContext();
        if (coroutineContext == null) {
            coroutineContext = C8703g.f36530a;
        }
        return queryContext.mo2091j(coroutineContext);
    }

    /* JADX INFO: renamed from: c */
    public static final Object m19575c(RoomDatabase db2, boolean z9, boolean z11, Function1 function1) {
        AbstractC6405j.m14278f(db2, "db");
        db2.assertNotMainThread();
        db2.assertNotSuspendingTransaction();
        CoroutineContext coroutineContext = db2.getSuspendingTransactionContext().get();
        if (coroutineContext == null) {
            coroutineContext = C8703g.f36530a;
        }
        return AbstractC12329bf.m21859a(new C1564d(coroutineContext, db2, z11, z9, function1, (Continuation) null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public static final Object m19576d(RoomDatabase roomDatabase, C3361v c3361v, Continuation continuation) throws Throwable {
        C1565e c1565e;
        if (continuation instanceof C1565e) {
            c1565e = (C1565e) continuation;
            int i11 = c1565e.f6396H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c1565e.f6396H = i11 - Integer.MIN_VALUE;
            } else {
                c1565e = new C1565e(continuation);
            }
        } else {
            c1565e = new C1565e(continuation);
        }
        Object objM19574b = c1565e.f6399s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c1565e.f6396H;
        Continuation continuation2 = null;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM19574b);
            if (roomDatabase.inCompatibilityMode()) {
                C0663n0 c0663n0 = new C0663n0(roomDatabase, c3361v, continuation2, 1);
                c1565e.f6396H = 1;
                Object objM13954b = AbstractC6161j.m13954b(roomDatabase, c1565e, c0663n0);
                if (objM13954b != enumC9174a) {
                    return objM13954b;
                }
            } else if (roomDatabase.inCompatibilityMode() && roomDatabase.isOpenInternal$room_runtime() && roomDatabase.inTransaction()) {
                C1566f c1566f = new C1566f(roomDatabase, continuation2, c3361v, 1);
                c1565e.f6396H = 2;
                Object objUseConnection = roomDatabase.useConnection(false, c1566f, c1565e);
                if (objUseConnection != enumC9174a) {
                    return objUseConnection;
                }
            } else {
                c1565e.f6397e = roomDatabase;
                c1565e.f6398f = c3361v;
                c1565e.f6396H = 3;
                objM19574b = m19574b(roomDatabase, true, c1565e);
                if (objM19574b != enumC9174a) {
                }
            }
        }
        if (i12 == 1) {
            AbstractC11267qe.m20542b(objM19574b);
            return objM19574b;
        }
        if (i12 == 2) {
            AbstractC11267qe.m20542b(objM19574b);
            return objM19574b;
        }
        if (i12 != 3) {
            if (i12 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objM19574b);
            return objM19574b;
        }
        c3361v = c1565e.f6398f;
        roomDatabase = c1565e.f6397e;
        AbstractC11267qe.m20542b(objM19574b);
        C0548l0 c0548l0 = new C0548l0(roomDatabase, (Continuation) null, c3361v);
        c1565e.f6397e = null;
        c1565e.f6398f = null;
        c1565e.f6396H = 4;
        Object objM2355M = AbstractC0878d0.m2355M((CoroutineContext) objM19574b, c0548l0, c1565e);
        return objM2355M == enumC9174a ? enumC9174a : objM2355M;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX INFO: renamed from: e */
    public static final Object m19577e(RoomDatabase roomDatabase, boolean z9, boolean z11, Function1 function1, Continuation continuation) throws Throwable {
        C1567g c1567g;
        boolean z12;
        RoomDatabase roomDatabase2;
        boolean z13;
        Function1 function2;
        if (continuation instanceof C1567g) {
            c1567g = (C1567g) continuation;
            int i11 = c1567g.f6408M;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c1567g.f6408M = i11 - Integer.MIN_VALUE;
            } else {
                c1567g = new C1567g(continuation);
            }
        } else {
            c1567g = new C1567g(continuation);
        }
        C1567g c1567g2 = c1567g;
        Object obj = c1567g2.f6407L;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c1567g2.f6408M;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            if (roomDatabase.inCompatibilityMode() && roomDatabase.isOpenInternal$room_runtime() && roomDatabase.inTransaction()) {
                C1562b c1562b = new C1562b(z11, z9, roomDatabase, null, function1, 1);
                c1567g2.f6408M = 1;
                Object objUseConnection = roomDatabase.useConnection(z9, c1562b, c1567g2);
                if (objUseConnection != enumC9174a) {
                    return objUseConnection;
                }
            } else {
                z12 = z9;
                c1567g2.f6409e = roomDatabase;
                c1567g2.f6410f = function1;
                c1567g2.f6411s = z12;
                c1567g2.f6406H = z11;
                c1567g2.f6408M = 2;
                CoroutineContext coroutineContextM19574b = m19574b(roomDatabase, z11, c1567g2);
                if (coroutineContextM19574b != enumC9174a) {
                    roomDatabase2 = roomDatabase;
                    obj = coroutineContextM19574b;
                    z13 = z11;
                    function2 = function1;
                }
            }
        }
        if (i12 == 1) {
            AbstractC11267qe.m20542b(obj);
            return obj;
        }
        if (i12 != 2) {
            if (i12 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            return obj;
        }
        boolean z14 = c1567g2.f6406H;
        z12 = c1567g2.f6411s;
        Function1 function3 = c1567g2.f6410f;
        RoomDatabase roomDatabase3 = c1567g2.f6409e;
        AbstractC11267qe.m20542b(obj);
        z13 = z14;
        function2 = function3;
        roomDatabase2 = roomDatabase3;
        C1563c c1563c = new C1563c((Continuation) null, roomDatabase2, z12, z13, function2);
        c1567g2.f6409e = null;
        c1567g2.f6410f = null;
        c1567g2.f6408M = 3;
        Object objM2355M = AbstractC0878d0.m2355M((CoroutineContext) obj, c1563c, c1567g2);
        return objM2355M == enumC9174a ? enumC9174a : objM2355M;
    }
}
