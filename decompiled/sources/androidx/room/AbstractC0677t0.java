package androidx.room;

import androidx.sqlite.p018db.SupportSQLiteDatabase;
import kotlin.jvm.internal.AbstractC6405j;
import lu.InterfaceC6854c;

/* JADX INFO: renamed from: androidx.room.t0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0677t0 {
    public final int version;

    public AbstractC0677t0(int i11) {
        this.version = i11;
    }

    public abstract void createAllTables(SupportSQLiteDatabase supportSQLiteDatabase);

    public abstract void dropAllTables(SupportSQLiteDatabase supportSQLiteDatabase);

    public abstract void onCreate(SupportSQLiteDatabase supportSQLiteDatabase);

    public abstract void onOpen(SupportSQLiteDatabase supportSQLiteDatabase);

    public abstract void onPostMigrate(SupportSQLiteDatabase supportSQLiteDatabase);

    public abstract void onPreMigrate(SupportSQLiteDatabase supportSQLiteDatabase);

    public abstract RoomOpenHelper$ValidationResult onValidateSchema(SupportSQLiteDatabase supportSQLiteDatabase);

    @InterfaceC6854c
    public void validateMigration(SupportSQLiteDatabase db2) {
        AbstractC6405j.m14278f(db2, "db");
        throw new UnsupportedOperationException("validateMigration is deprecated");
    }
}
