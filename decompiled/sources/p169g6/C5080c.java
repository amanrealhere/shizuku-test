package p169g6;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import android.text.TextUtils;
import androidx.sqlite.p018db.SupportSQLiteDatabase;
import androidx.sqlite.p018db.SupportSQLiteQuery;
import androidx.sqlite.p018db.SupportSQLiteStatement;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.internal.AbstractC6405j;
import lu.EnumC6861j;
import p004a3.C0080h;
import p127eq.C4291c;
import p474u9.AbstractC10207n8;
import p522w9.AbstractC11248pe;

/* JADX INFO: renamed from: g6.c */
/* JADX INFO: loaded from: classes.dex */
public final class C5080c implements SupportSQLiteDatabase {

    /* JADX INFO: renamed from: b */
    public static final String[] f23900b = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};

    /* JADX INFO: renamed from: c */
    public static final String[] f23901c = new String[0];

    /* JADX INFO: renamed from: d */
    public static final Object f23902d;

    /* JADX INFO: renamed from: e */
    public static final Object f23903e;

    /* JADX INFO: renamed from: a */
    public final SQLiteDatabase f23904a;

    static {
        EnumC6861j enumC6861j = EnumC6861j.PUBLICATION;
        f23902d = AbstractC11248pe.m20528a(enumC6861j, new C4291c(7));
        f23903e = AbstractC11248pe.m20528a(enumC6861j, new C4291c(8));
    }

    public C5080c(SQLiteDatabase sQLiteDatabase) {
        this.f23904a = sQLiteDatabase;
    }

    @Override // androidx.sqlite.p018db.SupportSQLiteDatabase
    public final void beginTransaction() {
        this.f23904a.beginTransaction();
    }

    @Override // androidx.sqlite.p018db.SupportSQLiteDatabase
    public final void beginTransactionNonExclusive() {
        this.f23904a.beginTransactionNonExclusive();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, kotlin.Lazy] */
    @Override // androidx.sqlite.p018db.SupportSQLiteDatabase
    public final void beginTransactionReadOnly() throws IllegalAccessException, InvocationTargetException {
        ?? r1 = f23903e;
        if (((Method) r1.getValue()) != null) {
            ?? r5 = f23902d;
            if (((Method) r5.getValue()) != null) {
                Method method = (Method) r1.getValue();
                AbstractC6405j.m14275c(method);
                Method method2 = (Method) r5.getValue();
                AbstractC6405j.m14275c(method2);
                Object objInvoke = method2.invoke(this.f23904a, null);
                if (objInvoke == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                method.invoke(objInvoke, 0, null, 0, null);
                return;
            }
        }
        beginTransaction();
    }

    @Override // androidx.sqlite.p018db.SupportSQLiteDatabase
    public final void beginTransactionWithListener(SQLiteTransactionListener sQLiteTransactionListener) {
        throw null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f23904a.close();
    }

    @Override // androidx.sqlite.p018db.SupportSQLiteDatabase
    public final SupportSQLiteStatement compileStatement(String sql) {
        AbstractC6405j.m14278f(sql, "sql");
        SQLiteStatement sQLiteStatementCompileStatement = this.f23904a.compileStatement(sql);
        AbstractC6405j.m14277e(sQLiteStatementCompileStatement, "compileStatement(...)");
        return new C5088k(sQLiteStatementCompileStatement);
    }

    @Override // androidx.sqlite.p018db.SupportSQLiteDatabase
    public final void disableWriteAheadLogging() {
        this.f23904a.disableWriteAheadLogging();
    }

    @Override // androidx.sqlite.p018db.SupportSQLiteDatabase
    public final boolean enableWriteAheadLogging() {
        return this.f23904a.enableWriteAheadLogging();
    }

    @Override // androidx.sqlite.p018db.SupportSQLiteDatabase
    public final void endTransaction() {
        this.f23904a.endTransaction();
    }

    @Override // androidx.sqlite.p018db.SupportSQLiteDatabase
    public final void execSQL(String sql) {
        AbstractC6405j.m14278f(sql, "sql");
        this.f23904a.execSQL(sql);
    }

    @Override // androidx.sqlite.p018db.SupportSQLiteDatabase
    public final boolean inTransaction() {
        return this.f23904a.inTransaction();
    }

    @Override // androidx.sqlite.p018db.SupportSQLiteDatabase
    public final boolean isOpen() {
        return this.f23904a.isOpen();
    }

    @Override // androidx.sqlite.p018db.SupportSQLiteDatabase
    public final boolean isWriteAheadLoggingEnabled() {
        return this.f23904a.isWriteAheadLoggingEnabled();
    }

    @Override // androidx.sqlite.p018db.SupportSQLiteDatabase
    public final Cursor query(String str) {
        return query(new C0080h(str, 28));
    }

    @Override // androidx.sqlite.p018db.SupportSQLiteDatabase
    public final void setTransactionSuccessful() {
        this.f23904a.setTransactionSuccessful();
    }

    @Override // androidx.sqlite.p018db.SupportSQLiteDatabase
    public final int update(String str, int i11, ContentValues contentValues, String str2, Object[] objArr) {
        if (contentValues.size() == 0) {
            throw new IllegalArgumentException("Empty values");
        }
        int size = contentValues.size();
        int length = objArr.length + size;
        Object[] objArr2 = new Object[length];
        StringBuilder sb2 = new StringBuilder("UPDATE ");
        sb2.append(f23900b[3]);
        sb2.append("WorkSpec SET ");
        int i12 = 0;
        for (String str3 : contentValues.keySet()) {
            sb2.append(i12 > 0 ? "," : "");
            sb2.append(str3);
            objArr2[i12] = contentValues.get(str3);
            sb2.append("=?");
            i12++;
        }
        for (int i13 = size; i13 < length; i13++) {
            objArr2[i13] = objArr[i13 - size];
        }
        if (!TextUtils.isEmpty("last_enqueue_time = 0 AND interval_duration <> 0 ")) {
            sb2.append(" WHERE last_enqueue_time = 0 AND interval_duration <> 0 ");
        }
        SupportSQLiteStatement supportSQLiteStatementCompileStatement = compileStatement(sb2.toString());
        AbstractC10207n8.m19474a(supportSQLiteStatementCompileStatement, objArr2);
        return ((C5088k) supportSQLiteStatementCompileStatement).f23925c.executeUpdateDelete();
    }

    @Override // androidx.sqlite.p018db.SupportSQLiteDatabase
    public final void execSQL(String str, Object[] objArr) {
        this.f23904a.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", objArr);
    }

    @Override // androidx.sqlite.p018db.SupportSQLiteDatabase
    public final Cursor query(SupportSQLiteQuery supportSQLiteQuery) {
        Cursor cursorRawQueryWithFactory = this.f23904a.rawQueryWithFactory(new C5078a(1, new C5079b(supportSQLiteQuery)), supportSQLiteQuery.mo278l(), f23901c, null);
        AbstractC6405j.m14277e(cursorRawQueryWithFactory, "rawQueryWithFactory(...)");
        return cursorRawQueryWithFactory;
    }

    @Override // androidx.sqlite.p018db.SupportSQLiteDatabase
    public final Cursor query(SupportSQLiteQuery supportSQLiteQuery, CancellationSignal cancellationSignal) {
        Cursor cursorRawQueryWithFactory = this.f23904a.rawQueryWithFactory(new C5078a(0, supportSQLiteQuery), supportSQLiteQuery.mo278l(), f23901c, null, cancellationSignal);
        AbstractC6405j.m14277e(cursorRawQueryWithFactory, "rawQueryWithFactory(...)");
        return cursorRawQueryWithFactory;
    }
}
