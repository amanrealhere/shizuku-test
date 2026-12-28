package p521w8;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import p319n8.C7514b;
import p389q8.C8541b;
import p544x8.C11650a;
import p544x8.InterfaceC11651b;
import p544x8.InterfaceC11652c;
import p577y8.InterfaceC12294a;
import p608z8.AbstractC13069a;

/* JADX INFO: renamed from: w8.g */
/* JADX INFO: loaded from: classes.dex */
public final class C10945g implements InterfaceC10941c, InterfaceC11652c {

    /* JADX INFO: renamed from: e */
    public static final C7514b f43588e = new C7514b("proto");

    /* JADX INFO: renamed from: a */
    public final C10948j f43589a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12294a f43590b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12294a f43591c;

    /* JADX INFO: renamed from: d */
    public final C10939a f43592d;

    public C10945g(InterfaceC12294a interfaceC12294a, InterfaceC12294a interfaceC12294a2, C10939a c10939a, C10948j c10948j) {
        this.f43589a = c10948j;
        this.f43590b = interfaceC12294a;
        this.f43591c = interfaceC12294a2;
        this.f43592d = c10939a;
    }

    /* JADX INFO: renamed from: d */
    public static Long m20317d(SQLiteDatabase sQLiteDatabase, C8541b c8541b) {
        StringBuilder sb2 = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(c8541b.f36128a, String.valueOf(AbstractC13069a.m22555a(c8541b.f36130c))));
        byte[] bArr = c8541b.f36129b;
        if (bArr != null) {
            sb2.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(bArr, 0));
        } else {
            sb2.append(" and extras is null");
        }
        Cursor cursorQuery = sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb2.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null);
        try {
            return !cursorQuery.moveToNext() ? null : Long.valueOf(cursorQuery.getLong(0));
        } finally {
            cursorQuery.close();
        }
    }

    /* JADX INFO: renamed from: j */
    public static String m20318j(Iterable iterable) {
        StringBuilder sb2 = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb2.append(((C10940b) it.next()).f43582a);
            if (it.hasNext()) {
                sb2.append(',');
            }
        }
        sb2.append(')');
        return sb2.toString();
    }

    /* JADX INFO: renamed from: l */
    public static Object m20319l(Cursor cursor, InterfaceC10943e interfaceC10943e) {
        try {
            return interfaceC10943e.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    /* JADX INFO: renamed from: a */
    public final SQLiteDatabase m20320a() {
        C10948j c10948j = this.f43589a;
        c10948j.getClass();
        InterfaceC12294a interfaceC12294a = this.f43591c;
        long jMo12872a = interfaceC12294a.mo12872a();
        while (true) {
            try {
                return c10948j.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e2) {
                if (interfaceC12294a.mo12872a() >= ((long) this.f43592d.f43579c) + jMo12872a) {
                    throw new C11650a("Timed out while trying to open db.", e2);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f43589a.close();
    }

    /* JADX INFO: renamed from: e */
    public final Object m20321e(InterfaceC10943e interfaceC10943e) {
        SQLiteDatabase sQLiteDatabaseM20320a = m20320a();
        sQLiteDatabaseM20320a.beginTransaction();
        try {
            Object objApply = interfaceC10943e.apply(sQLiteDatabaseM20320a);
            sQLiteDatabaseM20320a.setTransactionSuccessful();
            return objApply;
        } finally {
            sQLiteDatabaseM20320a.endTransaction();
        }
    }

    /* JADX INFO: renamed from: h */
    public final Object m20322h(InterfaceC11651b interfaceC11651b) {
        SQLiteDatabase sQLiteDatabaseM20320a = m20320a();
        InterfaceC12294a interfaceC12294a = this.f43591c;
        long jMo12872a = interfaceC12294a.mo12872a();
        while (true) {
            try {
                sQLiteDatabaseM20320a.beginTransaction();
                try {
                    Object objExecute = interfaceC11651b.execute();
                    sQLiteDatabaseM20320a.setTransactionSuccessful();
                    return objExecute;
                } finally {
                    sQLiteDatabaseM20320a.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e2) {
                if (interfaceC12294a.mo12872a() >= ((long) this.f43592d.f43579c) + jMo12872a) {
                    throw new C11650a("Timed out while trying to acquire the lock.", e2);
                }
                SystemClock.sleep(50L);
            }
        }
    }
}
