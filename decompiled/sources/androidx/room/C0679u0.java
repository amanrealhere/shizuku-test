package androidx.room;

import android.database.Cursor;
import androidx.sqlite.p018db.SupportSQLiteDatabase;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import nu.C7653c;
import nu.C7654d;
import p004a3.C0080h;
import p007a6.AbstractC0118a;
import p008a7.C0119a;
import p083d4.AbstractC3915v0;
import p186h6.C5325a;
import p257k3.AbstractC6317a;
import p474u9.AbstractC10056a0;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12417gd;

/* JADX INFO: renamed from: androidx.room.u0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0679u0 extends AbstractC3915v0 {

    /* JADX INFO: renamed from: b */
    public DatabaseConfiguration f3298b;

    /* JADX INFO: renamed from: c */
    public final List f3299c;

    /* JADX INFO: renamed from: d */
    public final AbstractC0677t0 f3300d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0679u0(DatabaseConfiguration configuration, AbstractC0677t0 abstractC0677t0) {
        super(abstractC0677t0.version);
        AbstractC6405j.m14278f(configuration, "configuration");
        this.f3299c = configuration.f3083e;
        this.f3298b = configuration;
        this.f3300d = abstractC0677t0;
    }

    @Override // p083d4.AbstractC3915v0
    /* JADX INFO: renamed from: g */
    public final void mo2093g(SupportSQLiteDatabase db2) {
        AbstractC6405j.m14278f(db2, "db");
    }

    @Override // p083d4.AbstractC3915v0
    /* JADX INFO: renamed from: h */
    public final void mo2058h(SupportSQLiteDatabase db2) throws IOException {
        AbstractC6405j.m14278f(db2, "db");
        Cursor cursorQuery = db2.query("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z9 = false;
            if (cursorQuery.moveToFirst() && cursorQuery.getInt(0) == 0) {
                z9 = true;
            }
            cursorQuery.close();
            AbstractC0677t0 abstractC0677t0 = this.f3300d;
            abstractC0677t0.createAllTables(db2);
            if (!z9) {
                RoomOpenHelper$ValidationResult roomOpenHelper$ValidationResultOnValidateSchema = abstractC0677t0.onValidateSchema(db2);
                if (!roomOpenHelper$ValidationResultOnValidateSchema.f3121a) {
                    throw new IllegalStateException("Pre-packaged database has an invalid schema: " + roomOpenHelper$ValidationResultOnValidateSchema.f3122b);
                }
            }
            db2.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            db2.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '35958d29aa62f06c3261ded4586ed55b')");
            abstractC0677t0.onCreate(db2);
            List list = this.f3299c;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((C0119a) it.next()).getClass();
                }
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12417gd.m21935a(cursorQuery, th2);
                throw th3;
            }
        }
    }

    @Override // p083d4.AbstractC3915v0
    /* JADX INFO: renamed from: i */
    public final void mo2059i(SupportSQLiteDatabase db2, int i11, int i12) throws IOException {
        AbstractC6405j.m14278f(db2, "db");
        mo2061o(db2, i11, i12);
    }

    @Override // p083d4.AbstractC3915v0
    /* JADX INFO: renamed from: k */
    public final void mo2060k(SupportSQLiteDatabase db2) throws IOException {
        AbstractC6405j.m14278f(db2, "db");
        Cursor cursorQuery = db2.query("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
        try {
            boolean z9 = cursorQuery.moveToFirst() && cursorQuery.getInt(0) != 0;
            cursorQuery.close();
            AbstractC0677t0 abstractC0677t0 = this.f3300d;
            if (z9) {
                Cursor cursorQuery2 = db2.query(new C0080h("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1", 28));
                try {
                    String string = cursorQuery2.moveToFirst() ? cursorQuery2.getString(0) : null;
                    cursorQuery2.close();
                    if (!"35958d29aa62f06c3261ded4586ed55b".equals(string) && !"730cb3bc257ec8ac7454c660306dd566".equals(string)) {
                        throw new IllegalStateException(AbstractC2834b.m8492i("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: 35958d29aa62f06c3261ded4586ed55b, found: ", string));
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        AbstractC12417gd.m21935a(cursorQuery2, th2);
                        throw th3;
                    }
                }
            } else {
                RoomOpenHelper$ValidationResult roomOpenHelper$ValidationResultOnValidateSchema = abstractC0677t0.onValidateSchema(db2);
                if (!roomOpenHelper$ValidationResultOnValidateSchema.f3121a) {
                    throw new IllegalStateException("Pre-packaged database has an invalid schema: " + roomOpenHelper$ValidationResultOnValidateSchema.f3122b);
                }
                abstractC0677t0.onPostMigrate(db2);
                db2.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                db2.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '35958d29aa62f06c3261ded4586ed55b')");
            }
            abstractC0677t0.onOpen(db2);
            List list = this.f3299c;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((C0119a) it.next()).m340a(db2);
                }
            }
            this.f3298b = null;
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                AbstractC12417gd.m21935a(cursorQuery, th4);
                throw th5;
            }
        }
    }

    @Override // p083d4.AbstractC3915v0
    /* JADX INFO: renamed from: o */
    public final void mo2061o(SupportSQLiteDatabase db2, int i11, int i12) throws IOException {
        AbstractC6405j.m14278f(db2, "db");
        DatabaseConfiguration databaseConfiguration = this.f3298b;
        AbstractC0677t0 abstractC0677t0 = this.f3300d;
        if (databaseConfiguration != null) {
            C0645h0 c0645h0 = databaseConfiguration.f3082d;
            c0645h0.getClass();
            List listM19321a = AbstractC10056a0.m19321a(c0645h0, i11, i12);
            if (listM19321a != null) {
                abstractC0677t0.onPreMigrate(db2);
                Iterator it = listM19321a.iterator();
                while (it.hasNext()) {
                    ((AbstractC0118a) it.next()).mo338a(new C5325a(db2));
                }
                RoomOpenHelper$ValidationResult roomOpenHelper$ValidationResultOnValidateSchema = abstractC0677t0.onValidateSchema(db2);
                if (!roomOpenHelper$ValidationResultOnValidateSchema.f3121a) {
                    throw new IllegalStateException("Migration didn't properly handle: " + roomOpenHelper$ValidationResultOnValidateSchema.f3122b);
                }
                abstractC0677t0.onPostMigrate(db2);
                db2.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                db2.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '35958d29aa62f06c3261ded4586ed55b')");
                return;
            }
        }
        DatabaseConfiguration databaseConfiguration2 = this.f3298b;
        if (databaseConfiguration2 == null || AbstractC10056a0.m19322b(databaseConfiguration2, i11, i12)) {
            throw new IllegalStateException(AbstractC6317a.m14167k("A migration from ", " to ", " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.", i11, i12));
        }
        if (databaseConfiguration2.f3097s) {
            Cursor cursorQuery = db2.query("SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'");
            try {
                C7654d c7654dM15775e = AbstractC7333p.m15775e();
                while (cursorQuery.moveToNext()) {
                    String string = cursorQuery.getString(0);
                    AbstractC6405j.m14275c(string);
                    if (!AbstractC12172v.m21694o(string, "sqlite_", false) && !string.equals("android_metadata")) {
                        c7654dM15775e.add(new Pair(string, Boolean.valueOf(AbstractC6405j.m14274b(cursorQuery.getString(1), "view"))));
                    }
                }
                C7654d c7654dM15773c = AbstractC7333p.m15773c(c7654dM15775e);
                cursorQuery.close();
                ListIterator listIterator = c7654dM15773c.listIterator(0);
                while (true) {
                    C7653c c7653c = (C7653c) listIterator;
                    if (!c7653c.hasNext()) {
                        break;
                    }
                    Pair pair = (Pair) c7653c.next();
                    String str = (String) pair.f28131a;
                    if (((Boolean) pair.f28132b).booleanValue()) {
                        db2.execSQL("DROP VIEW IF EXISTS " + str);
                    } else {
                        db2.execSQL("DROP TABLE IF EXISTS " + str);
                    }
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC12417gd.m21935a(cursorQuery, th2);
                    throw th3;
                }
            }
        } else {
            abstractC0677t0.dropAllTables(db2);
        }
        List list = this.f3299c;
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ((C0119a) it2.next()).getClass();
            }
        }
        abstractC0677t0.createAllTables(db2);
    }
}
