package p007a6;

import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.p018db.SupportSQLiteDatabase;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6862k;
import p186h6.C5325a;

/* JADX INFO: renamed from: a6.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0118a {

    /* JADX INFO: renamed from: a */
    public final int f305a;

    /* JADX INFO: renamed from: b */
    public final int f306b;

    public AbstractC0118a(int i11, int i12) {
        this.f305a = i11;
        this.f306b = i12;
    }

    /* JADX INFO: renamed from: a */
    public void mo338a(SQLiteConnection connection) {
        AbstractC6405j.m14278f(connection, "connection");
        if (!(connection instanceof C5325a)) {
            throw new C6862k("Migration functionality with a provided SQLiteDriver requires overriding the migrate(SQLiteConnection) function.");
        }
        mo339b(((C5325a) connection).f24704a);
    }

    /* JADX INFO: renamed from: b */
    public void mo339b(SupportSQLiteDatabase db2) {
        AbstractC6405j.m14278f(db2, "db");
        throw new C6862k("Migration functionality with a SupportSQLiteDatabase (without a provided SQLiteDriver) requires overriding the migrate(SupportSQLiteDatabase) function.");
    }
}
