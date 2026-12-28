package p169g6;

import android.database.sqlite.SQLiteStatement;
import androidx.room.C0681v0;
import androidx.sqlite.p018db.SupportSQLiteStatement;

/* JADX INFO: renamed from: g6.k */
/* JADX INFO: loaded from: classes.dex */
public final class C5088k extends C0681v0 implements SupportSQLiteStatement {

    /* JADX INFO: renamed from: c */
    public final SQLiteStatement f23925c;

    public C5088k(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.f23925c = sQLiteStatement;
    }

    @Override // androidx.sqlite.p018db.SupportSQLiteStatement
    public final void execute() {
        this.f23925c.execute();
    }

    @Override // androidx.sqlite.p018db.SupportSQLiteStatement
    public final long executeInsert() {
        return this.f23925c.executeInsert();
    }
}
