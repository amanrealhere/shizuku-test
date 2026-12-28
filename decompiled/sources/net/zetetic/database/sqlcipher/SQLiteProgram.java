package net.zetetic.database.sqlcipher;

import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteException;
import android.os.CancellationSignal;
import java.util.Arrays;
import p140f6.InterfaceC4622a;
import p257k3.AbstractC6317a;
import p474u9.AbstractC10177l0;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
public abstract class SQLiteProgram extends SQLiteClosable implements InterfaceC4622a {
    private static final String[] EMPTY_STRING_ARRAY = new String[0];
    private final Object[] mBindArgs;
    private final String[] mColumnNames;
    private final SQLiteDatabase mDatabase;
    private final int mNumParameters;
    private final boolean mReadOnly;
    private final String mSql;

    public SQLiteProgram(SQLiteDatabase sQLiteDatabase, String str, Object[] objArr, CancellationSignal cancellationSignal) {
        this.mDatabase = sQLiteDatabase;
        String strTrim = str.trim();
        this.mSql = strTrim;
        int sqlStatementType = DatabaseUtils.getSqlStatementType(strTrim);
        if (sqlStatementType == 4 || sqlStatementType == 5 || sqlStatementType == 6) {
            this.mReadOnly = false;
            this.mColumnNames = EMPTY_STRING_ARRAY;
            this.mNumParameters = 0;
        } else {
            boolean z9 = sqlStatementType == 1;
            SQLiteStatementInfo sQLiteStatementInfo = new SQLiteStatementInfo();
            sQLiteDatabase.getThreadSession().prepare(strTrim, sQLiteDatabase.getThreadDefaultConnectionFlags(z9), cancellationSignal, sQLiteStatementInfo);
            this.mReadOnly = sQLiteStatementInfo.readOnly;
            this.mColumnNames = sQLiteStatementInfo.columnNames;
            this.mNumParameters = sQLiteStatementInfo.numParameters;
        }
        if (objArr != null && objArr.length > this.mNumParameters) {
            StringBuilder sb2 = new StringBuilder("Too many bind arguments.  ");
            sb2.append(objArr.length);
            sb2.append(" arguments were provided but the statement needs ");
            throw new IllegalArgumentException(AbstractC6317a.m14169m(sb2, this.mNumParameters, " arguments."));
        }
        int i11 = this.mNumParameters;
        if (i11 == 0) {
            this.mBindArgs = null;
            return;
        }
        Object[] objArr2 = new Object[i11];
        this.mBindArgs = objArr2;
        if (objArr != null) {
            System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
        }
    }

    private void bind(int i11, Object obj) {
        if (i11 < 1 || i11 > this.mNumParameters) {
            throw new IllegalArgumentException(AbstractC6317a.m14169m(AbstractC10177l0.m19444j(i11, "Cannot bind argument at index ", " because the index is out of range.  The statement has "), this.mNumParameters, " parameters."));
        }
        this.mBindArgs[i11 - 1] = obj;
    }

    public void bindAllArgs(Object... objArr) {
        if (objArr != null) {
            for (int length = objArr.length; length != 0; length--) {
                bind(length, objArr[length - 1]);
            }
        }
    }

    public void bindAllArgsAsStrings(String[] strArr) {
        if (strArr != null) {
            for (int length = strArr.length; length != 0; length--) {
                bindString(length, strArr[length - 1]);
            }
        }
    }

    @Override // p140f6.InterfaceC4622a
    public void bindBlob(int i11, byte[] bArr) {
        if (bArr == null) {
            throw new IllegalArgumentException(AbstractC8471a.m17546g(i11, "the bind value at index ", " is null"));
        }
        bind(i11, bArr);
    }

    @Override // p140f6.InterfaceC4622a
    public void bindDouble(int i11, double d11) {
        bind(i11, Double.valueOf(d11));
    }

    @Override // p140f6.InterfaceC4622a
    public void bindLong(int i11, long j11) {
        bind(i11, Long.valueOf(j11));
    }

    @Override // p140f6.InterfaceC4622a
    public void bindNull(int i11) {
        bind(i11, null);
    }

    @Override // p140f6.InterfaceC4622a
    public void bindString(int i11, String str) {
        if (str == null) {
            throw new IllegalArgumentException(AbstractC8471a.m17546g(i11, "the bind value at index ", " is null"));
        }
        bind(i11, str);
    }

    @Override // p140f6.InterfaceC4622a
    public void clearBindings() {
        Object[] objArr = this.mBindArgs;
        if (objArr != null) {
            Arrays.fill(objArr, (Object) null);
        }
    }

    public final Object[] getBindArgs() {
        return this.mBindArgs;
    }

    public final String[] getColumnNames() {
        return this.mColumnNames;
    }

    public final int getConnectionFlags() {
        return this.mDatabase.getThreadDefaultConnectionFlags(this.mReadOnly);
    }

    public final SQLiteDatabase getDatabase() {
        return this.mDatabase;
    }

    public final SQLiteSession getSession() {
        return this.mDatabase.getThreadSession();
    }

    public String getSql() {
        return this.mSql;
    }

    @Deprecated
    public final int getUniqueId() {
        return -1;
    }

    @Override // net.zetetic.database.sqlcipher.SQLiteClosable
    public void onAllReferencesReleased() {
        clearBindings();
    }

    public final void onCorruption(SQLiteException sQLiteException) {
        this.mDatabase.onCorruption(sQLiteException);
    }
}
