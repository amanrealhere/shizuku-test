package androidx.room;

import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.p018db.SupportSQLiteDatabase;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import mu.AbstractC7333p;
import nu.C7653c;
import nu.C7654d;
import p007a6.AbstractC0118a;
import p008a7.C0119a;
import p113e6.InterfaceC4197a;
import p186h6.C5325a;
import p474u9.AbstractC10056a0;
import p474u9.AbstractC10184l7;
import p522w9.AbstractC11267qe;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12489ke;

/* JADX INFO: renamed from: androidx.room.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0626b {

    /* JADX INFO: renamed from: a */
    public boolean f3131a;

    /* JADX INFO: renamed from: b */
    public boolean f3132b;

    /* JADX INFO: renamed from: a */
    public static final void m2049a(RoomConnectionManager roomConnectionManager, SQLiteConnection sQLiteConnection) throws Throwable {
        Object objM20541a;
        AbstractC0675s0 abstractC0675s0 = roomConnectionManager.f3116d;
        m2050b(sQLiteConnection);
        DatabaseConfiguration databaseConfiguration = roomConnectionManager.f3115c;
        EnumC0642g0 enumC0642g0 = databaseConfiguration.f3085g;
        EnumC0642g0 enumC0642g1 = EnumC0642g0.WRITE_AHEAD_LOGGING;
        if (enumC0642g0 == enumC0642g1) {
            AbstractC10184l7.m19463a("PRAGMA journal_mode = WAL", sQLiteConnection);
        } else {
            AbstractC10184l7.m19463a("PRAGMA journal_mode = TRUNCATE", sQLiteConnection);
        }
        if (databaseConfiguration.f3085g == enumC0642g1) {
            AbstractC10184l7.m19463a("PRAGMA synchronous = NORMAL", sQLiteConnection);
        } else {
            AbstractC10184l7.m19463a("PRAGMA synchronous = FULL", sQLiteConnection);
        }
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("PRAGMA user_version");
        try {
            interfaceC4197aMo2099d0.step();
            int i11 = (int) interfaceC4197aMo2099d0.getLong(0);
            AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, null);
            if (i11 != abstractC0675s0.f3292a) {
                AbstractC10184l7.m19463a("BEGIN EXCLUSIVE TRANSACTION", sQLiteConnection);
                try {
                    if (i11 == 0) {
                        roomConnectionManager.m2051c(sQLiteConnection);
                    } else {
                        roomConnectionManager.m2052d(sQLiteConnection, i11, abstractC0675s0.f3292a);
                    }
                    AbstractC10184l7.m19463a("PRAGMA user_version = " + abstractC0675s0.f3292a, sQLiteConnection);
                    objM20541a = Unit.f28134a;
                } catch (Throwable th2) {
                    objM20541a = AbstractC11267qe.m20541a(th2);
                }
                if (!(objM20541a instanceof C6864m)) {
                    AbstractC10184l7.m19463a("END TRANSACTION", sQLiteConnection);
                }
                Throwable thM14262a = Result.m14262a(objM20541a);
                if (thM14262a != null) {
                    AbstractC10184l7.m19463a("ROLLBACK TRANSACTION", sQLiteConnection);
                    throw thM14262a;
                }
            }
            roomConnectionManager.m2053e(sQLiteConnection);
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, th3);
                throw th4;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m2050b(SQLiteConnection sQLiteConnection) {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("PRAGMA busy_timeout");
        try {
            interfaceC4197aMo2099d0.step();
            long j11 = interfaceC4197aMo2099d0.getLong(0);
            AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, null);
            if (j11 < 3000) {
                AbstractC10184l7.m19463a("PRAGMA busy_timeout = 3000", sQLiteConnection);
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m2051c(SQLiteConnection connection) {
        AbstractC6405j.m14278f(connection, "connection");
        InterfaceC4197a interfaceC4197aMo2099d0 = connection.mo2099d0("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z9 = false;
            if (interfaceC4197aMo2099d0.step() && interfaceC4197aMo2099d0.getLong(0) == 0) {
                z9 = true;
            }
            AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, null);
            RoomConnectionManager roomConnectionManager = (RoomConnectionManager) this;
            AbstractC0675s0 abstractC0675s0 = roomConnectionManager.f3116d;
            abstractC0675s0.mo393a(connection);
            if (!z9) {
                C0673r0 c0673r0Mo399g = abstractC0675s0.mo399g(connection);
                if (!c0673r0Mo399g.f3280b) {
                    throw new IllegalStateException(("Pre-packaged database has an invalid schema: " + c0673r0Mo399g.f3279a).toString());
                }
            }
            m2054f(connection);
            abstractC0675s0.mo395c(connection);
            Iterator it = roomConnectionManager.f3117e.iterator();
            while (it.hasNext()) {
                ((C0119a) it.next()).getClass();
                if (connection instanceof C5325a) {
                    SupportSQLiteDatabase db2 = ((C5325a) connection).f24704a;
                    AbstractC6405j.m14278f(db2, "db");
                }
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m2052d(SQLiteConnection connection, int i11, int i12) {
        AbstractC6405j.m14278f(connection, "connection");
        RoomConnectionManager roomConnectionManager = (RoomConnectionManager) this;
        DatabaseConfiguration databaseConfiguration = roomConnectionManager.f3115c;
        List listM19321a = AbstractC10056a0.m19321a(databaseConfiguration.f3082d, i11, i12);
        AbstractC0675s0 abstractC0675s0 = roomConnectionManager.f3116d;
        if (listM19321a != null) {
            abstractC0675s0.mo398f(connection);
            Iterator it = listM19321a.iterator();
            while (it.hasNext()) {
                ((AbstractC0118a) it.next()).mo338a(connection);
            }
            C0673r0 c0673r0Mo399g = abstractC0675s0.mo399g(connection);
            if (c0673r0Mo399g.f3280b) {
                abstractC0675s0.mo397e(connection);
                m2054f(connection);
                return;
            } else {
                throw new IllegalStateException(("Migration didn't properly handle: " + c0673r0Mo399g.f3279a).toString());
            }
        }
        if (AbstractC10056a0.m19322b(databaseConfiguration, i11, i12)) {
            throw new IllegalStateException(("A migration from " + i11 + " to " + i12 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* functions.").toString());
        }
        if (databaseConfiguration.f3097s) {
            InterfaceC4197a interfaceC4197aMo2099d0 = connection.mo2099d0("SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'");
            try {
                C7654d c7654dM15775e = AbstractC7333p.m15775e();
                while (interfaceC4197aMo2099d0.step()) {
                    String strMo2055H = interfaceC4197aMo2099d0.mo2055H(0);
                    if (!AbstractC12172v.m21694o(strMo2055H, "sqlite_", false) && !strMo2055H.equals("android_metadata")) {
                        c7654dM15775e.add(new Pair(strMo2055H, Boolean.valueOf(AbstractC6405j.m14274b(interfaceC4197aMo2099d0.mo2055H(1), "view"))));
                    }
                }
                C7654d c7654dM15773c = AbstractC7333p.m15773c(c7654dM15775e);
                AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, null);
                ListIterator listIterator = c7654dM15773c.listIterator(0);
                while (true) {
                    C7653c c7653c = (C7653c) listIterator;
                    if (!c7653c.hasNext()) {
                        break;
                    }
                    Pair pair = (Pair) c7653c.next();
                    String str = (String) pair.f28131a;
                    if (((Boolean) pair.f28132b).booleanValue()) {
                        AbstractC10184l7.m19463a("DROP VIEW IF EXISTS `" + str + '`', connection);
                    } else {
                        AbstractC10184l7.m19463a("DROP TABLE IF EXISTS `" + str + '`', connection);
                    }
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, th2);
                    throw th3;
                }
            }
        } else {
            abstractC0675s0.mo394b(connection);
        }
        Iterator it2 = roomConnectionManager.f3117e.iterator();
        while (it2.hasNext()) {
            ((C0119a) it2.next()).getClass();
            if (connection instanceof C5325a) {
                SupportSQLiteDatabase db2 = ((C5325a) connection).f24704a;
                AbstractC6405j.m14278f(db2, "db");
            }
        }
        abstractC0675s0.mo393a(connection);
    }

    /* JADX INFO: renamed from: e */
    public final void m2053e(SQLiteConnection connection) throws Throwable {
        Object objM20541a;
        AbstractC6405j.m14278f(connection, "connection");
        InterfaceC4197a interfaceC4197aMo2099d0 = connection.mo2099d0("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name = 'room_master_table'");
        try {
            boolean z9 = interfaceC4197aMo2099d0.step() && interfaceC4197aMo2099d0.getLong(0) != 0;
            AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, null);
            if (z9) {
                InterfaceC4197a interfaceC4197aMo2099d1 = connection.mo2099d0("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1");
                try {
                    String strMo2055H = interfaceC4197aMo2099d1.step() ? interfaceC4197aMo2099d1.mo2055H(0) : null;
                    AbstractC12489ke.m21999a(interfaceC4197aMo2099d1, null);
                    AbstractC0675s0 abstractC0675s0 = ((RoomConnectionManager) this).f3116d;
                    if (!abstractC0675s0.f3293b.equals(strMo2055H) && !abstractC0675s0.f3294c.equals(strMo2055H)) {
                        throw new IllegalStateException(("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: " + abstractC0675s0.f3293b + ", found: " + strMo2055H).toString());
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        AbstractC12489ke.m21999a(interfaceC4197aMo2099d1, th2);
                        throw th3;
                    }
                }
            } else {
                AbstractC10184l7.m19463a("BEGIN EXCLUSIVE TRANSACTION", connection);
                try {
                    C0673r0 c0673r0Mo399g = ((RoomConnectionManager) this).f3116d.mo399g(connection);
                    if (!c0673r0Mo399g.f3280b) {
                        throw new IllegalStateException(("Pre-packaged database has an invalid schema: " + c0673r0Mo399g.f3279a).toString());
                    }
                    ((RoomConnectionManager) this).f3116d.mo397e(connection);
                    m2054f(connection);
                    objM20541a = Unit.f28134a;
                    if (!(objM20541a instanceof C6864m)) {
                        AbstractC10184l7.m19463a("END TRANSACTION", connection);
                    }
                    Throwable thM14262a = Result.m14262a(objM20541a);
                    if (thM14262a != null) {
                        AbstractC10184l7.m19463a("ROLLBACK TRANSACTION", connection);
                        throw thM14262a;
                    }
                } catch (Throwable th4) {
                    objM20541a = AbstractC11267qe.m20541a(th4);
                }
            }
            RoomConnectionManager roomConnectionManager = (RoomConnectionManager) this;
            roomConnectionManager.f3116d.mo396d(connection);
            for (C0119a c0119a : roomConnectionManager.f3117e) {
                c0119a.getClass();
                if (connection instanceof C5325a) {
                    c0119a.m340a(((C5325a) connection).f24704a);
                }
            }
            this.f3131a = true;
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                AbstractC12489ke.m21999a(interfaceC4197aMo2099d0, th5);
                throw th6;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m2054f(SQLiteConnection sQLiteConnection) {
        AbstractC10184l7.m19463a("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)", sQLiteConnection);
        AbstractC10184l7.m19463a("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + ((RoomConnectionManager) this).f3116d.f3293b + "')", sQLiteConnection);
    }
}
