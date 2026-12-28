package net.zetetic.database.sqlcipher;

import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteException;
import android.os.CancellationSignal;
import net.zetetic.database.CursorWindow;
import net.zetetic.database.Logger;

/* JADX INFO: loaded from: classes2.dex */
public final class SQLiteQuery extends SQLiteProgram {
    private static final String TAG = "SQLiteQuery";
    private final CancellationSignal mCancellationSignal;

    public SQLiteQuery(SQLiteDatabase sQLiteDatabase, String str, CancellationSignal cancellationSignal) {
        super(sQLiteDatabase, str, null, cancellationSignal);
        this.mCancellationSignal = cancellationSignal;
    }

    public int fillWindow(CursorWindow cursorWindow, int i11, int i12, boolean z9) {
        acquireReference();
        try {
            try {
                cursorWindow.acquireReference();
                try {
                    try {
                        int iExecuteForCursorWindow = getSession().executeForCursorWindow(getSql(), getBindArgs(), cursorWindow, i11, i12, z9, getConnectionFlags(), this.mCancellationSignal);
                        cursorWindow.releaseReference();
                        releaseReference();
                        return iExecuteForCursorWindow;
                    } catch (SQLiteDatabaseCorruptException e2) {
                        e = e2;
                        SQLiteDatabaseCorruptException sQLiteDatabaseCorruptException = e;
                        onCorruption(sQLiteDatabaseCorruptException);
                        throw sQLiteDatabaseCorruptException;
                    } catch (SQLiteException e11) {
                        e = e11;
                        SQLiteException sQLiteException = e;
                        Logger.m16084e(TAG, "exception: " + sQLiteException.getMessage() + "; query: " + getSql());
                        throw sQLiteException;
                    }
                } catch (SQLiteDatabaseCorruptException e12) {
                    e = e12;
                } catch (SQLiteException e13) {
                    e = e13;
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    cursorWindow.releaseReference();
                    throw th3;
                }
            } catch (Throwable th4) {
                releaseReference();
                throw th4;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    public String toString() {
        return "SQLiteQuery: " + getSql();
    }
}
