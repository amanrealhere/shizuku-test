package p169g6;

import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import androidx.room.C0681v0;
import androidx.sqlite.p018db.SupportSQLiteQuery;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: g6.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5078a implements SQLiteDatabase.CursorFactory {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f23897a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f23898b;

    public /* synthetic */ C5078a(int i11, Object obj) {
        this.f23897a = i11;
        this.f23898b = obj;
    }

    @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
    public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        int i11 = this.f23897a;
        Object obj = this.f23898b;
        switch (i11) {
            case 0:
                AbstractC6405j.m14275c(sQLiteQuery);
                ((SupportSQLiteQuery) obj).mo274h(new C0681v0(sQLiteQuery));
                return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
            default:
                return (Cursor) ((C5079b) obj).mo373f(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
        }
    }
}
