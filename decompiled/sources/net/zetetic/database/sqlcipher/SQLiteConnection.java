package net.zetetic.database.sqlcipher;

import android.database.sqlite.SQLiteBindOrColumnIndexOutOfRangeException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.os.SystemClock;
import android.util.LruCache;
import android.util.Printer;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.ocr.AbstractC2834b;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Map;
import net.zetetic.database.CursorWindow;
import net.zetetic.database.DatabaseUtils;
import net.zetetic.database.Logger;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import p474u9.AbstractC10177l0;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
public final class SQLiteConnection implements CancellationSignal.OnCancelListener {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final boolean DEBUG = false;
    private static final String TAG = "SQLiteConnection";
    private int mCancellationSignalAttachCount;
    private final CloseGuard mCloseGuard;
    private final SQLiteDatabaseConfiguration mConfiguration;
    private final int mConnectionId;
    private long mConnectionPtr;
    private final boolean mIsPrimaryConnection;
    private final boolean mIsReadOnlyConnection;
    private boolean mOnlyAllowReadOnlyOperations;
    private final SQLiteConnectionPool mPool;
    private final PreparedStatementCache mPreparedStatementCache;
    private PreparedStatement mPreparedStatementPool;
    private final OperationLog mRecentOperations;
    private static final String[] EMPTY_STRING_ARRAY = new String[0];
    private static final byte[] EMPTY_BYTE_ARRAY = new byte[0];

    public static final class Operation {
        private static final int MAX_TRACE_METHOD_NAME_LEN = 256;
        public ArrayList<Object> mBindArgs;
        public int mCookie;
        public long mEndTime;
        public Exception mException;
        public boolean mFinished;
        public String mKind;
        public String mSql;
        public long mStartTime;
        public long mStartWallTime;

        public /* synthetic */ Operation(int i11) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String getFormattedStartTime() {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(new Date(this.mStartWallTime));
        }

        private String getStatus() {
            if (this.mFinished) {
                return this.mException != null ? "failed" : "succeeded";
            }
            return "running";
        }

        private String getTraceMethodName() {
            String str = this.mKind + " " + this.mSql;
            return str.length() > 256 ? str.substring(0, 256) : str;
        }

        public void describe(StringBuilder sb2, boolean z9) {
            ArrayList<Object> arrayList;
            sb2.append(this.mKind);
            if (this.mFinished) {
                sb2.append(" took ");
                sb2.append(this.mEndTime - this.mStartTime);
                sb2.append("ms");
            } else {
                sb2.append(" started ");
                sb2.append(System.currentTimeMillis() - this.mStartWallTime);
                sb2.append("ms ago");
            }
            sb2.append(" - ");
            sb2.append(getStatus());
            if (this.mSql != null) {
                sb2.append(", sql=\"");
                sb2.append(SQLiteConnection.trimSqlForDisplay(this.mSql));
                sb2.append("\"");
            }
            if (z9 && (arrayList = this.mBindArgs) != null && arrayList.size() != 0) {
                sb2.append(", bindArgs=[");
                int size = this.mBindArgs.size();
                for (int i11 = 0; i11 < size; i11++) {
                    Object obj = this.mBindArgs.get(i11);
                    if (i11 != 0) {
                        sb2.append(ArcCommonLog.TAG_COMMA);
                    }
                    if (obj == null) {
                        sb2.append("null");
                    } else if (obj instanceof byte[]) {
                        sb2.append("<byte[]>");
                    } else if (obj instanceof String) {
                        sb2.append("\"");
                        sb2.append((String) obj);
                        sb2.append("\"");
                    } else {
                        sb2.append(obj);
                    }
                }
                sb2.append("]");
            }
            if (this.mException != null) {
                sb2.append(", exception=\"");
                sb2.append(this.mException.getMessage());
                sb2.append("\"");
            }
        }

        private Operation() {
        }
    }

    public static final class OperationLog {
        private static final int COOKIE_GENERATION_SHIFT = 8;
        private static final int COOKIE_INDEX_MASK = 255;
        private static final int MAX_RECENT_OPERATIONS = 20;
        private int mGeneration;
        private int mIndex;
        private final Operation[] mOperations;

        public /* synthetic */ OperationLog(int i11) {
            this();
        }

        private boolean endOperationDeferLogLocked(int i11) {
            Operation operationLocked = getOperationLocked(i11);
            if (operationLocked != null) {
                operationLocked.mEndTime = SystemClock.uptimeMillis();
                operationLocked.mFinished = true;
            }
            return false;
        }

        private Operation getOperationLocked(int i11) {
            Operation operation = this.mOperations[i11 & 255];
            if (operation.mCookie == i11) {
                return operation;
            }
            return null;
        }

        private void logOperationLocked(int i11, String str) {
            Operation operationLocked = getOperationLocked(i11);
            StringBuilder sb2 = new StringBuilder();
            operationLocked.describe(sb2, false);
            if (str != null) {
                sb2.append(ArcCommonLog.TAG_COMMA);
                sb2.append(str);
            }
            Logger.m16082d(SQLiteConnection.TAG, sb2.toString());
        }

        private int newOperationCookieLocked(int i11) {
            int i12 = this.mGeneration;
            this.mGeneration = i12 + 1;
            return (i12 << 8) | i11;
        }

        public int beginOperation(String str, String str2, Object[] objArr) {
            int iNewOperationCookieLocked;
            synchronized (this.mOperations) {
                try {
                    int i11 = (this.mIndex + 1) % 20;
                    Operation operation = this.mOperations[i11];
                    int i12 = 0;
                    if (operation == null) {
                        operation = new Operation(i12);
                        this.mOperations[i11] = operation;
                    } else {
                        operation.mFinished = false;
                        operation.mException = null;
                        ArrayList<Object> arrayList = operation.mBindArgs;
                        if (arrayList != null) {
                            arrayList.clear();
                        }
                    }
                    operation.mStartWallTime = System.currentTimeMillis();
                    operation.mStartTime = SystemClock.uptimeMillis();
                    operation.mKind = str;
                    operation.mSql = str2;
                    if (objArr != null) {
                        ArrayList<Object> arrayList2 = operation.mBindArgs;
                        if (arrayList2 == null) {
                            operation.mBindArgs = new ArrayList<>();
                        } else {
                            arrayList2.clear();
                        }
                        while (i12 < objArr.length) {
                            Object obj = objArr[i12];
                            if (obj == null || !(obj instanceof byte[])) {
                                operation.mBindArgs.add(obj);
                            } else {
                                operation.mBindArgs.add(SQLiteConnection.EMPTY_BYTE_ARRAY);
                            }
                            i12++;
                        }
                    }
                    iNewOperationCookieLocked = newOperationCookieLocked(i11);
                    operation.mCookie = iNewOperationCookieLocked;
                    this.mIndex = i11;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return iNewOperationCookieLocked;
        }

        public String describeCurrentOperation() {
            synchronized (this.mOperations) {
                try {
                    Operation operation = this.mOperations[this.mIndex];
                    if (operation == null || operation.mFinished) {
                        return null;
                    }
                    StringBuilder sb2 = new StringBuilder();
                    operation.describe(sb2, false);
                    return sb2.toString();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public void dump(Printer printer, boolean z9) {
            synchronized (this.mOperations) {
                try {
                    printer.println("  Most recently executed operations:");
                    int i11 = this.mIndex;
                    Operation operation = this.mOperations[i11];
                    if (operation != null) {
                        int i12 = 0;
                        do {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("    ");
                            sb2.append(i12);
                            sb2.append(": [");
                            sb2.append(operation.getFormattedStartTime());
                            sb2.append("] ");
                            operation.describe(sb2, z9);
                            printer.println(sb2.toString());
                            i11 = i11 > 0 ? i11 - 1 : 19;
                            i12++;
                            operation = this.mOperations[i11];
                            if (operation == null) {
                                break;
                            }
                        } while (i12 < 20);
                    } else {
                        printer.println("    <none>");
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public void endOperation(int i11) {
            synchronized (this.mOperations) {
                try {
                    if (endOperationDeferLogLocked(i11)) {
                        logOperationLocked(i11, null);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public boolean endOperationDeferLog(int i11) {
            boolean zEndOperationDeferLogLocked;
            synchronized (this.mOperations) {
                zEndOperationDeferLogLocked = endOperationDeferLogLocked(i11);
            }
            return zEndOperationDeferLogLocked;
        }

        public void failOperation(int i11, Exception exc) {
            synchronized (this.mOperations) {
                try {
                    Operation operationLocked = getOperationLocked(i11);
                    if (operationLocked != null) {
                        operationLocked.mException = exc;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public void logOperation(int i11, String str) {
            synchronized (this.mOperations) {
                logOperationLocked(i11, str);
            }
        }

        private OperationLog() {
            this.mOperations = new Operation[20];
        }
    }

    public static final class PreparedStatement {
        public boolean mInCache;
        public boolean mInUse;
        public int mNumParameters;
        public PreparedStatement mPoolNext;
        public boolean mReadOnly;
        public String mSql;
        public long mStatementPtr;
        public int mType;

        public /* synthetic */ PreparedStatement(int i11) {
            this();
        }

        private PreparedStatement() {
        }
    }

    public final class PreparedStatementCache extends LruCache<String, PreparedStatement> {
        public PreparedStatementCache(int i11) {
            super(i11);
        }

        public void dump(Printer printer) {
            printer.println("  Prepared statement cache:");
            Map<String, PreparedStatement> mapSnapshot = snapshot();
            if (mapSnapshot.isEmpty()) {
                printer.println("    <none>");
                return;
            }
            int i11 = 0;
            for (Map.Entry<String, PreparedStatement> entry : mapSnapshot.entrySet()) {
                PreparedStatement value = entry.getValue();
                if (value.mInCache) {
                    String key = entry.getKey();
                    StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "    ", ": statementPtr=0x");
                    sbM19444j.append(Long.toHexString(value.mStatementPtr));
                    sbM19444j.append(", numParameters=");
                    sbM19444j.append(value.mNumParameters);
                    sbM19444j.append(", type=");
                    sbM19444j.append(value.mType);
                    sbM19444j.append(", readOnly=");
                    sbM19444j.append(value.mReadOnly);
                    sbM19444j.append(", sql=\"");
                    sbM19444j.append(SQLiteConnection.trimSqlForDisplay(key));
                    sbM19444j.append("\"");
                    printer.println(sbM19444j.toString());
                }
                i11++;
            }
        }

        @Override // android.util.LruCache
        public void entryRemoved(boolean z9, String str, PreparedStatement preparedStatement, PreparedStatement preparedStatement2) {
            preparedStatement.mInCache = false;
            if (preparedStatement.mInUse) {
                return;
            }
            SQLiteConnection.this.finalizePreparedStatement(preparedStatement);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private SQLiteConnection(SQLiteConnectionPool sQLiteConnectionPool, SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration, int i11, boolean z9) {
        CloseGuard closeGuard = CloseGuard.get();
        this.mCloseGuard = closeGuard;
        this.mRecentOperations = new OperationLog(0 == true ? 1 : 0);
        this.mPool = sQLiteConnectionPool;
        SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration2 = new SQLiteDatabaseConfiguration(sQLiteDatabaseConfiguration);
        this.mConfiguration = sQLiteDatabaseConfiguration2;
        this.mConnectionId = i11;
        this.mIsPrimaryConnection = z9;
        this.mIsReadOnlyConnection = (sQLiteDatabaseConfiguration.openFlags & 1) != 0;
        this.mPreparedStatementCache = new PreparedStatementCache(sQLiteDatabaseConfiguration2.maxSqlCacheSize);
        closeGuard.open(ExtensionConst.VALUE_SCS_OP_CLOSE);
    }

    private PreparedStatement acquirePreparedStatement(String str) {
        boolean z9;
        SQLiteConnection sQLiteConnection;
        PreparedStatement preparedStatementObtainPreparedStatement = this.mPreparedStatementCache.get(str);
        if (preparedStatementObtainPreparedStatement == null) {
            z9 = false;
        } else {
            if (!preparedStatementObtainPreparedStatement.mInUse) {
                return preparedStatementObtainPreparedStatement;
            }
            z9 = true;
        }
        long jNativePrepareStatement = nativePrepareStatement(this.mConnectionPtr, str);
        try {
            int iNativeGetParameterCount = nativeGetParameterCount(this.mConnectionPtr, jNativePrepareStatement);
            int sqlStatementType = DatabaseUtils.getSqlStatementType(str);
            sQLiteConnection = this;
            try {
                preparedStatementObtainPreparedStatement = sQLiteConnection.obtainPreparedStatement(str, jNativePrepareStatement, iNativeGetParameterCount, sqlStatementType, nativeIsReadOnly(this.mConnectionPtr, jNativePrepareStatement));
                if (!z9 && isCacheable(sqlStatementType)) {
                    sQLiteConnection.mPreparedStatementCache.put(str, preparedStatementObtainPreparedStatement);
                    preparedStatementObtainPreparedStatement.mInCache = true;
                }
                preparedStatementObtainPreparedStatement.mInUse = true;
                return preparedStatementObtainPreparedStatement;
            } catch (RuntimeException e2) {
                e = e2;
                RuntimeException runtimeException = e;
                if (preparedStatementObtainPreparedStatement != null && preparedStatementObtainPreparedStatement.mInCache) {
                    throw runtimeException;
                }
                nativeFinalizeStatement(sQLiteConnection.mConnectionPtr, jNativePrepareStatement);
                throw runtimeException;
            }
        } catch (RuntimeException e11) {
            e = e11;
            sQLiteConnection = this;
        }
    }

    private void applyBlockGuardPolicy(PreparedStatement preparedStatement) {
    }

    private void attachCancellationSignal(CancellationSignal cancellationSignal) {
        if (cancellationSignal != null) {
            cancellationSignal.throwIfCanceled();
            int i11 = this.mCancellationSignalAttachCount + 1;
            this.mCancellationSignalAttachCount = i11;
            if (i11 == 1) {
                nativeResetCancel(this.mConnectionPtr, true);
                cancellationSignal.setOnCancelListener(this);
            }
        }
    }

    private void bindArguments(PreparedStatement preparedStatement, Object[] objArr) {
        int length = objArr != null ? objArr.length : 0;
        if (length != preparedStatement.mNumParameters) {
            throw new SQLiteBindOrColumnIndexOutOfRangeException("Expected " + preparedStatement.mNumParameters + " bind arguments but " + length + " were provided.");
        }
        if (length == 0) {
            return;
        }
        long j11 = preparedStatement.mStatementPtr;
        for (int i11 = 0; i11 < length; i11++) {
            Object obj = objArr[i11];
            int typeOfObject = DatabaseUtils.getTypeOfObject(obj);
            if (typeOfObject == 0) {
                nativeBindNull(this.mConnectionPtr, j11, i11 + 1);
            } else if (typeOfObject == 1) {
                nativeBindLong(this.mConnectionPtr, j11, i11 + 1, ((Number) obj).longValue());
            } else if (typeOfObject == 2) {
                nativeBindDouble(this.mConnectionPtr, j11, i11 + 1, ((Number) obj).doubleValue());
            } else if (typeOfObject == 4) {
                nativeBindBlob(this.mConnectionPtr, j11, i11 + 1, (byte[]) obj);
            } else if (obj instanceof Boolean) {
                nativeBindLong(this.mConnectionPtr, j11, i11 + 1, ((Boolean) obj).booleanValue() ? 1L : 0L);
            } else {
                nativeBindString(this.mConnectionPtr, j11, i11 + 1, obj.toString());
            }
        }
    }

    private static String canonicalizeSyncMode(String str) {
        if (str.equals("0")) {
            return "OFF";
        }
        if (str.equals("1")) {
            return "NORMAL";
        }
        return str.equals("2") ? "FULL" : str;
    }

    private void detachCancellationSignal(CancellationSignal cancellationSignal) {
        if (cancellationSignal != null) {
            int i11 = this.mCancellationSignalAttachCount - 1;
            this.mCancellationSignalAttachCount = i11;
            if (i11 == 0) {
                cancellationSignal.setOnCancelListener(null);
                nativeResetCancel(this.mConnectionPtr, false);
            }
        }
    }

    private void dispose(boolean z9) {
        CloseGuard closeGuard = this.mCloseGuard;
        if (closeGuard != null) {
            if (z9) {
                closeGuard.warnIfOpen();
            }
            this.mCloseGuard.close();
        }
        if (this.mConnectionPtr != 0) {
            int iBeginOperation = this.mRecentOperations.beginOperation(ExtensionConst.VALUE_SCS_OP_CLOSE, null, null);
            try {
                this.mPreparedStatementCache.evictAll();
                nativeClose(this.mConnectionPtr);
                this.mConnectionPtr = 0L;
            } finally {
                this.mRecentOperations.endOperation(iBeginOperation);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finalizePreparedStatement(PreparedStatement preparedStatement) {
        nativeFinalizeStatement(this.mConnectionPtr, preparedStatement.mStatementPtr);
        recyclePreparedStatement(preparedStatement);
    }

    private SQLiteDebug.DbStats getMainDbStatsUnsafe(int i11, long j11, long j12) {
        String strM14169m = this.mConfiguration.path;
        if (!this.mIsPrimaryConnection) {
            strM14169m = AbstractC6317a.m14169m(AbstractC2834b.m8500q(strM14169m, " ("), this.mConnectionId, ")");
        }
        return new SQLiteDebug.DbStats(strM14169m, j11, j12, i11, this.mPreparedStatementCache.hitCount(), this.mPreparedStatementCache.missCount(), this.mPreparedStatementCache.size());
    }

    public static boolean hasCodec() {
        return nativeHasCodec();
    }

    private static boolean isCacheable(int i11) {
        return i11 == 2 || i11 == 1;
    }

    private static native void nativeBindBlob(long j11, long j12, int i11, byte[] bArr);

    private static native void nativeBindDouble(long j11, long j12, int i11, double d11);

    private static native void nativeBindLong(long j11, long j12, int i11, long j13);

    private static native void nativeBindNull(long j11, long j12, int i11);

    private static native void nativeBindString(long j11, long j12, int i11, String str);

    private static native void nativeCancel(long j11);

    private static native void nativeClose(long j11);

    private static native void nativeExecute(long j11, long j12);

    private static native int nativeExecuteForBlobFileDescriptor(long j11, long j12);

    private static native int nativeExecuteForChangedRowCount(long j11, long j12);

    private static native long nativeExecuteForCursorWindow(long j11, long j12, long j13, int i11, int i12, boolean z9);

    private static native long nativeExecuteForLastInsertedRowId(long j11, long j12);

    private static native long nativeExecuteForLong(long j11, long j12);

    private static native String nativeExecuteForString(long j11, long j12);

    private static native void nativeExecuteRaw(long j11, long j12);

    private static native void nativeFinalizeStatement(long j11, long j12);

    private static native int nativeGetColumnCount(long j11, long j12);

    private static native String nativeGetColumnName(long j11, long j12, int i11);

    private static native int nativeGetDbLookaside(long j11);

    private static native int nativeGetParameterCount(long j11, long j12);

    private static native boolean nativeHasCodec();

    private static native boolean nativeIsReadOnly(long j11, long j12);

    private static native int nativeKey(long j11, byte[] bArr);

    private static native long nativeOpen(String str, int i11, String str2, boolean z9, boolean z11);

    private static native long nativePrepareStatement(long j11, String str);

    private static native int nativeReKey(long j11, byte[] bArr);

    private static native void nativeRegisterCustomFunction(long j11, SQLiteCustomFunction sQLiteCustomFunction);

    private static native void nativeRegisterLocalizedCollators(long j11, String str);

    private static native void nativeResetCancel(long j11, boolean z9);

    private static native void nativeResetStatementAndClearBindings(long j11, long j12);

    private PreparedStatement obtainPreparedStatement(String str, long j11, int i11, int i12, boolean z9) {
        PreparedStatement preparedStatement = this.mPreparedStatementPool;
        int i13 = 0;
        if (preparedStatement != null) {
            this.mPreparedStatementPool = preparedStatement.mPoolNext;
            preparedStatement.mPoolNext = null;
            preparedStatement.mInCache = false;
        } else {
            preparedStatement = new PreparedStatement(i13);
        }
        preparedStatement.mSql = str;
        preparedStatement.mStatementPtr = j11;
        preparedStatement.mNumParameters = i11;
        preparedStatement.mType = i12;
        preparedStatement.mReadOnly = z9;
        return preparedStatement;
    }

    public static SQLiteConnection open(SQLiteConnectionPool sQLiteConnectionPool, SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration, int i11, boolean z9) {
        SQLiteConnection sQLiteConnection = new SQLiteConnection(sQLiteConnectionPool, sQLiteDatabaseConfiguration, i11, z9);
        try {
            sQLiteConnection.open();
            return sQLiteConnection;
        } catch (SQLiteException e2) {
            sQLiteConnection.dispose(false);
            throw e2;
        }
    }

    private void recyclePreparedStatement(PreparedStatement preparedStatement) {
        preparedStatement.mSql = null;
        preparedStatement.mPoolNext = this.mPreparedStatementPool;
        this.mPreparedStatementPool = preparedStatement;
    }

    private void releasePreparedStatement(PreparedStatement preparedStatement) {
        preparedStatement.mInUse = false;
        if (!preparedStatement.mInCache) {
            finalizePreparedStatement(preparedStatement);
            return;
        }
        try {
            nativeResetStatementAndClearBindings(this.mConnectionPtr, preparedStatement.mStatementPtr);
        } catch (SQLiteException unused) {
            this.mPreparedStatementCache.remove(preparedStatement.mSql);
        }
    }

    private void setAutoCheckpointInterval() {
        if (this.mConfiguration.isInMemoryDb() || this.mIsReadOnlyConnection) {
            return;
        }
        long wALAutoCheckpoint = SQLiteGlobal.getWALAutoCheckpoint();
        if (executeForLong("PRAGMA wal_autocheckpoint", null, null) != wALAutoCheckpoint) {
            executeForLong(AbstractC8471a.m17547h(wALAutoCheckpoint, "PRAGMA wal_autocheckpoint="), null, null);
        }
    }

    private void setForeignKeyModeFromConfiguration() {
        if (this.mIsReadOnlyConnection) {
            return;
        }
        long j11 = this.mConfiguration.foreignKeyConstraintsEnabled ? 1L : 0L;
        if (executeForLong("PRAGMA foreign_keys", null, null) != j11) {
            execute(AbstractC8471a.m17547h(j11, "PRAGMA foreign_keys="), null, null);
        }
    }

    private void setJournalMode(String str) {
        String strExecuteForString = executeForString("PRAGMA journal_mode", null, null);
        if (strExecuteForString.equalsIgnoreCase(str)) {
            return;
        }
        try {
            if (executeForString("PRAGMA journal_mode=" + str, null, null).equalsIgnoreCase(str)) {
                return;
            }
        } catch (SQLiteDatabaseLockedException unused) {
        }
        StringBuilder sb2 = new StringBuilder("Could not change the database journal mode of '");
        AbstractC0073a.m146B(sb2, this.mConfiguration.label, "' from '", strExecuteForString, "' to '");
        sb2.append(str);
        sb2.append("' because the database is locked.  This usually means that there are other open connections to the database which prevents the database from enabling or disabling write-ahead logging mode.  Proceeding without changing the journal mode.");
        Logger.m16090w(TAG, sb2.toString());
    }

    private void setJournalSizeLimit() {
        if (this.mConfiguration.isInMemoryDb() || this.mIsReadOnlyConnection) {
            return;
        }
        long journalSizeLimit = SQLiteGlobal.getJournalSizeLimit();
        if (executeForLong("PRAGMA journal_size_limit", null, null) != journalSizeLimit) {
            executeForLong(AbstractC8471a.m17547h(journalSizeLimit, "PRAGMA journal_size_limit="), null, null);
        }
    }

    private void setLocaleFromConfiguration() {
        SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration = this.mConfiguration;
        if ((sQLiteDatabaseConfiguration.openFlags & 16) != 0) {
            return;
        }
        String string = sQLiteDatabaseConfiguration.locale.toString();
        nativeRegisterLocalizedCollators(this.mConnectionPtr, string);
        if (this.mIsReadOnlyConnection) {
            return;
        }
        try {
            execute("CREATE TABLE IF NOT EXISTS android_metadata (locale TEXT)", null, null);
            String strExecuteForString = executeForString("SELECT locale FROM android_metadata UNION SELECT NULL ORDER BY locale DESC LIMIT 1", null, null);
            if (strExecuteForString == null || !strExecuteForString.equals(string)) {
                execute("BEGIN", null, null);
                try {
                    execute("DELETE FROM android_metadata", null, null);
                    execute("INSERT INTO android_metadata (locale) VALUES(?)", new Object[]{string}, null);
                    execute("REINDEX LOCALIZED", null, null);
                    execute("COMMIT", null, null);
                } catch (Throwable th2) {
                    execute("ROLLBACK", null, null);
                    throw th2;
                }
            }
        } catch (RuntimeException e2) {
            throw new SQLiteException(AbstractC0073a.m168t(new StringBuilder("Failed to change locale for db '"), this.mConfiguration.label, "' to '", string, "'."), e2);
        }
    }

    private void setPageSize() {
        if (this.mConfiguration.isInMemoryDb() || this.mIsReadOnlyConnection || SQLiteDatabase.hasCodec()) {
            return;
        }
        long defaultPageSize = SQLiteGlobal.getDefaultPageSize();
        if (executeForLong("PRAGMA page_size", null, null) != defaultPageSize) {
            execute(AbstractC8471a.m17547h(defaultPageSize, "PRAGMA page_size="), null, null);
        }
    }

    private void setSyncMode(String str) {
        if (canonicalizeSyncMode(executeForString("PRAGMA synchronous", null, null)).equalsIgnoreCase(canonicalizeSyncMode(str))) {
            return;
        }
        execute("PRAGMA synchronous=" + str, null, null);
    }

    private void setWalModeFromConfiguration() {
        if (this.mConfiguration.isInMemoryDb() || this.mIsReadOnlyConnection) {
            return;
        }
        if ((this.mConfiguration.openFlags & SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING) != 0) {
            setJournalMode("WAL");
            setSyncMode(SQLiteGlobal.getWALSyncMode());
        } else {
            setJournalMode(SQLiteGlobal.getDefaultJournalMode());
            setSyncMode(SQLiteGlobal.getDefaultSyncMode());
        }
    }

    private void throwIfStatementForbidden(PreparedStatement preparedStatement) {
        if (this.mOnlyAllowReadOnlyOperations && !preparedStatement.mReadOnly) {
            throw new SQLiteException("Cannot execute this statement because it might modify the database but the connection is read-only.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String trimSqlForDisplay(String str) {
        return str.replaceAll("[\\s]*\\n+[\\s]*", " ");
    }

    public void changePassword(byte[] bArr) {
        int iNativeReKey = nativeReKey(this.mConnectionPtr, bArr);
        Logger.m16086i(TAG, "Database rekey operation returned:" + iNativeReKey);
        if (iNativeReKey != 0) {
            throw new SQLiteException(AbstractC8471a.m17545f(iNativeReKey, "Failed to rekey database, result code:"));
        }
    }

    public void close() {
        dispose(false);
    }

    public void collectDbStats(ArrayList<SQLiteDebug.DbStats> arrayList) {
        long jExecuteForLong;
        long jExecuteForLong2;
        long jExecuteForLong3;
        long jExecuteForLong4;
        int iNativeGetDbLookaside = nativeGetDbLookaside(this.mConnectionPtr);
        try {
            jExecuteForLong = executeForLong("PRAGMA page_count;", null, null);
            try {
                jExecuteForLong2 = executeForLong("PRAGMA page_size;", null, null);
            } catch (SQLiteException unused) {
                jExecuteForLong2 = 0;
            }
        } catch (SQLiteException unused2) {
            jExecuteForLong = 0;
        }
        arrayList.add(getMainDbStatsUnsafe(iNativeGetDbLookaside, jExecuteForLong, jExecuteForLong2));
        CursorWindow cursorWindow = new CursorWindow("collectDbStats");
        try {
            try {
                executeForCursorWindow("PRAGMA database_list;", null, cursorWindow, 0, 0, false, null);
                for (int i11 = 1; i11 < cursorWindow.getNumRows(); i11++) {
                    String string = cursorWindow.getString(i11, 1);
                    String string2 = cursorWindow.getString(i11, 2);
                    try {
                        jExecuteForLong3 = executeForLong("PRAGMA " + string + ".page_count;", null, null);
                        try {
                            jExecuteForLong4 = executeForLong("PRAGMA " + string + ".page_size;", null, null);
                        } catch (SQLiteException unused3) {
                            jExecuteForLong4 = 0;
                        }
                    } catch (SQLiteException unused4) {
                        jExecuteForLong3 = 0;
                    }
                    long j11 = jExecuteForLong3;
                    String str = "  (attached) " + string;
                    if (!string2.isEmpty()) {
                        str = str + ": " + string2;
                    }
                    arrayList.add(new SQLiteDebug.DbStats(str, j11, jExecuteForLong4, 0, 0, 0, 0));
                }
            } catch (SQLiteException unused5) {
            }
        } finally {
            cursorWindow.close();
        }
    }

    public void collectDbStatsUnsafe(ArrayList<SQLiteDebug.DbStats> arrayList) {
        arrayList.add(getMainDbStatsUnsafe(0, 0L, 0L));
    }

    public String describeCurrentOperationUnsafe() {
        return this.mRecentOperations.describeCurrentOperation();
    }

    public void dump(Printer printer, boolean z9) {
        dumpUnsafe(printer, z9);
    }

    public void dumpUnsafe(Printer printer, boolean z9) {
        printer.println("Connection #" + this.mConnectionId + ":");
        if (z9) {
            printer.println("  connectionPtr: 0x" + Long.toHexString(this.mConnectionPtr));
        }
        printer.println("  isPrimaryConnection: " + this.mIsPrimaryConnection);
        printer.println("  onlyAllowReadOnlyOperations: " + this.mOnlyAllowReadOnlyOperations);
        this.mRecentOperations.dump(printer, z9);
        if (z9) {
            this.mPreparedStatementCache.dump(printer);
        }
    }

    public void enableLocalizedCollators() {
        if (nativeHasCodec()) {
            setLocaleFromConfiguration();
        }
    }

    public void execute(String str, Object[] objArr, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        int iBeginOperation = this.mRecentOperations.beginOperation("execute", str, objArr);
        try {
            try {
                PreparedStatement preparedStatementAcquirePreparedStatement = acquirePreparedStatement(str);
                try {
                    throwIfStatementForbidden(preparedStatementAcquirePreparedStatement);
                    bindArguments(preparedStatementAcquirePreparedStatement, objArr);
                    applyBlockGuardPolicy(preparedStatementAcquirePreparedStatement);
                    attachCancellationSignal(cancellationSignal);
                    try {
                        nativeExecute(this.mConnectionPtr, preparedStatementAcquirePreparedStatement.mStatementPtr);
                        detachCancellationSignal(cancellationSignal);
                        releasePreparedStatement(preparedStatementAcquirePreparedStatement);
                        this.mRecentOperations.endOperation(iBeginOperation);
                    } catch (Throwable th2) {
                        detachCancellationSignal(cancellationSignal);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    releasePreparedStatement(preparedStatementAcquirePreparedStatement);
                    throw th3;
                }
            } catch (RuntimeException e2) {
                this.mRecentOperations.failOperation(iBeginOperation, e2);
                throw e2;
            }
        } catch (Throwable th4) {
            this.mRecentOperations.endOperation(iBeginOperation);
            throw th4;
        }
    }

    public ParcelFileDescriptor executeForBlobFileDescriptor(String str, Object[] objArr, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        int iBeginOperation = this.mRecentOperations.beginOperation("executeForBlobFileDescriptor", str, objArr);
        try {
            try {
                PreparedStatement preparedStatementAcquirePreparedStatement = acquirePreparedStatement(str);
                try {
                    throwIfStatementForbidden(preparedStatementAcquirePreparedStatement);
                    bindArguments(preparedStatementAcquirePreparedStatement, objArr);
                    applyBlockGuardPolicy(preparedStatementAcquirePreparedStatement);
                    attachCancellationSignal(cancellationSignal);
                    try {
                        int iNativeExecuteForBlobFileDescriptor = nativeExecuteForBlobFileDescriptor(this.mConnectionPtr, preparedStatementAcquirePreparedStatement.mStatementPtr);
                        ParcelFileDescriptor parcelFileDescriptorAdoptFd = iNativeExecuteForBlobFileDescriptor >= 0 ? ParcelFileDescriptor.adoptFd(iNativeExecuteForBlobFileDescriptor) : null;
                        detachCancellationSignal(cancellationSignal);
                        releasePreparedStatement(preparedStatementAcquirePreparedStatement);
                        this.mRecentOperations.endOperation(iBeginOperation);
                        return parcelFileDescriptorAdoptFd;
                    } catch (Throwable th2) {
                        detachCancellationSignal(cancellationSignal);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    releasePreparedStatement(preparedStatementAcquirePreparedStatement);
                    throw th3;
                }
            } catch (Throwable th4) {
                this.mRecentOperations.endOperation(iBeginOperation);
                throw th4;
            }
        } catch (RuntimeException e2) {
            this.mRecentOperations.failOperation(iBeginOperation, e2);
            throw e2;
        }
    }

    public int executeForChangedRowCount(String str, Object[] objArr, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        int iBeginOperation = this.mRecentOperations.beginOperation("executeForChangedRowCount", str, objArr);
        try {
            try {
                PreparedStatement preparedStatementAcquirePreparedStatement = acquirePreparedStatement(str);
                try {
                    throwIfStatementForbidden(preparedStatementAcquirePreparedStatement);
                    bindArguments(preparedStatementAcquirePreparedStatement, objArr);
                    applyBlockGuardPolicy(preparedStatementAcquirePreparedStatement);
                    attachCancellationSignal(cancellationSignal);
                    try {
                        int iNativeExecuteForChangedRowCount = nativeExecuteForChangedRowCount(this.mConnectionPtr, preparedStatementAcquirePreparedStatement.mStatementPtr);
                        detachCancellationSignal(cancellationSignal);
                        releasePreparedStatement(preparedStatementAcquirePreparedStatement);
                        if (this.mRecentOperations.endOperationDeferLog(iBeginOperation)) {
                            this.mRecentOperations.logOperation(iBeginOperation, AbstractC8471a.m17545f(iNativeExecuteForChangedRowCount, "changedRows="));
                        }
                        return iNativeExecuteForChangedRowCount;
                    } catch (Throwable th2) {
                        detachCancellationSignal(cancellationSignal);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    releasePreparedStatement(preparedStatementAcquirePreparedStatement);
                    throw th3;
                }
            } catch (RuntimeException e2) {
                this.mRecentOperations.failOperation(iBeginOperation, e2);
                throw e2;
            }
        } catch (Throwable th4) {
            if (this.mRecentOperations.endOperationDeferLog(iBeginOperation)) {
                this.mRecentOperations.logOperation(iBeginOperation, AbstractC8471a.m17545f(0, "changedRows="));
            }
            throw th4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:72:0x015b A[Catch: all -> 0x00a7, TryCatch #3 {all -> 0x00a7, blocks: (B:6:0x001b, B:23:0x006d, B:25:0x0075, B:70:0x0153, B:72:0x015b, B:73:0x0184), top: B:86:0x001b }] */
    /* JADX WARN: Instruction removed from duplicated block: B:72:0x015b, please report this as an issue */
    public int executeForCursorWindow(String str, Object[] objArr, CursorWindow cursorWindow, int i11, int i12, boolean z9, CancellationSignal cancellationSignal) {
        int i13;
        String str2;
        int i14;
        String str3;
        String str4;
        int i15;
        int numRows;
        int i16;
        PreparedStatement preparedStatement;
        String str5 = ", countedRows=";
        String str6 = ", filledRows=";
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        if (cursorWindow == null) {
            throw new IllegalArgumentException("window must not be null.");
        }
        cursorWindow.acquireReference();
        try {
            int iBeginOperation = this.mRecentOperations.beginOperation("executeForCursorWindow", str, objArr);
            int i17 = -1;
            try {
                PreparedStatement preparedStatementAcquirePreparedStatement = acquirePreparedStatement(str);
                try {
                    throwIfStatementForbidden(preparedStatementAcquirePreparedStatement);
                    bindArguments(preparedStatementAcquirePreparedStatement, objArr);
                    applyBlockGuardPolicy(preparedStatementAcquirePreparedStatement);
                    attachCancellationSignal(cancellationSignal);
                    str3 = ", actualPos=";
                    str2 = "', startPos=";
                    try {
                        i14 = iBeginOperation;
                        try {
                            try {
                                str5 = ", countedRows=";
                                preparedStatement = preparedStatementAcquirePreparedStatement;
                                str3 = str3;
                                i14 = i14;
                                str2 = str2;
                                str6 = ", filledRows=";
                                str4 = "window='";
                                i13 = i11;
                                try {
                                    long jNativeExecuteForCursorWindow = nativeExecuteForCursorWindow(this.mConnectionPtr, preparedStatementAcquirePreparedStatement.mStatementPtr, cursorWindow.mWindowPtr, i13, i12, z9);
                                    i16 = (int) (jNativeExecuteForCursorWindow >> 32);
                                    i15 = (int) jNativeExecuteForCursorWindow;
                                    try {
                                        numRows = cursorWindow.getNumRows();
                                        try {
                                            cursorWindow.setStartPosition(i16);
                                            try {
                                                detachCancellationSignal(cancellationSignal);
                                                try {
                                                    releasePreparedStatement(preparedStatement);
                                                    if (this.mRecentOperations.endOperationDeferLog(i14)) {
                                                        this.mRecentOperations.logOperation(i14, str4 + cursorWindow + str2 + i13 + str3 + i16 + str6 + numRows + str5 + i15);
                                                    }
                                                    cursorWindow.releaseReference();
                                                    return i15;
                                                } catch (RuntimeException e2) {
                                                    e = e2;
                                                    str3 = str3;
                                                    str2 = str2;
                                                    str5 = str5;
                                                    str6 = str6;
                                                    i17 = i16;
                                                    this.mRecentOperations.failOperation(i14, e);
                                                    throw e;
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    str3 = str3;
                                                    str2 = str2;
                                                    str5 = str5;
                                                    str6 = str6;
                                                    if (this.mRecentOperations.endOperationDeferLog(i14)) {
                                                        this.mRecentOperations.logOperation(i14, str4 + cursorWindow + str2 + i13 + str3 + i16 + str6 + numRows + str5 + i15);
                                                    }
                                                    throw th;
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                str3 = str3;
                                                str2 = str2;
                                                str5 = str5;
                                                str6 = str6;
                                                i17 = i16;
                                                try {
                                                    try {
                                                        releasePreparedStatement(preparedStatement);
                                                        throw th;
                                                    } catch (RuntimeException e11) {
                                                        e = e11;
                                                        this.mRecentOperations.failOperation(i14, e);
                                                        throw e;
                                                    }
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    i16 = i17;
                                                    if (this.mRecentOperations.endOperationDeferLog(i14)) {
                                                        this.mRecentOperations.logOperation(i14, str4 + cursorWindow + str2 + i13 + str3 + i16 + str6 + numRows + str5 + i15);
                                                    }
                                                    throw th;
                                                }
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            i17 = i16;
                                            try {
                                                detachCancellationSignal(cancellationSignal);
                                                throw th;
                                            } catch (Throwable th6) {
                                                th = th6;
                                                releasePreparedStatement(preparedStatement);
                                                throw th;
                                            }
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                        numRows = -1;
                                    }
                                } catch (Throwable th8) {
                                    th = th8;
                                    str3 = str3;
                                    str2 = str2;
                                    str5 = str5;
                                    str6 = str6;
                                    i15 = -1;
                                    numRows = -1;
                                    detachCancellationSignal(cancellationSignal);
                                    throw th;
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                str2 = str2;
                                preparedStatement = preparedStatementAcquirePreparedStatement;
                                str4 = "window='";
                                i13 = i11;
                                i15 = -1;
                                numRows = -1;
                                detachCancellationSignal(cancellationSignal);
                                throw th;
                            }
                        } catch (Throwable th10) {
                            th = th10;
                            preparedStatement = preparedStatementAcquirePreparedStatement;
                        }
                    } catch (Throwable th11) {
                        th = th11;
                        str3 = str3;
                        i14 = iBeginOperation;
                        i13 = i11;
                        str5 = ", countedRows=";
                        preparedStatement = preparedStatementAcquirePreparedStatement;
                        str6 = ", filledRows=";
                        str4 = "window='";
                    }
                } catch (Throwable th12) {
                    th = th12;
                    i13 = i11;
                    str2 = "', startPos=";
                    i14 = iBeginOperation;
                    str5 = ", countedRows=";
                    str3 = ", actualPos=";
                    preparedStatement = preparedStatementAcquirePreparedStatement;
                    str6 = ", filledRows=";
                    str4 = "window='";
                    i15 = -1;
                    numRows = -1;
                }
            } catch (RuntimeException e12) {
                e = e12;
                i13 = i11;
                str2 = "', startPos=";
                i14 = iBeginOperation;
                str5 = ", countedRows=";
                str6 = ", filledRows=";
                str3 = ", actualPos=";
                str4 = "window='";
                i15 = -1;
                numRows = -1;
            } catch (Throwable th13) {
                th = th13;
                i13 = i11;
                str2 = "', startPos=";
                i14 = iBeginOperation;
                str5 = ", countedRows=";
                str6 = ", filledRows=";
                str3 = ", actualPos=";
                str4 = "window='";
                i15 = -1;
                numRows = -1;
                i16 = -1;
            }
        } catch (Throwable th14) {
            cursorWindow.releaseReference();
            throw th14;
        }
    }

    public long executeForLastInsertedRowId(String str, Object[] objArr, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        int iBeginOperation = this.mRecentOperations.beginOperation("executeForLastInsertedRowId", str, objArr);
        try {
            try {
                PreparedStatement preparedStatementAcquirePreparedStatement = acquirePreparedStatement(str);
                try {
                    throwIfStatementForbidden(preparedStatementAcquirePreparedStatement);
                    bindArguments(preparedStatementAcquirePreparedStatement, objArr);
                    applyBlockGuardPolicy(preparedStatementAcquirePreparedStatement);
                    attachCancellationSignal(cancellationSignal);
                    try {
                        long jNativeExecuteForLastInsertedRowId = nativeExecuteForLastInsertedRowId(this.mConnectionPtr, preparedStatementAcquirePreparedStatement.mStatementPtr);
                        detachCancellationSignal(cancellationSignal);
                        releasePreparedStatement(preparedStatementAcquirePreparedStatement);
                        this.mRecentOperations.endOperation(iBeginOperation);
                        return jNativeExecuteForLastInsertedRowId;
                    } catch (Throwable th2) {
                        detachCancellationSignal(cancellationSignal);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    releasePreparedStatement(preparedStatementAcquirePreparedStatement);
                    throw th3;
                }
            } catch (RuntimeException e2) {
                this.mRecentOperations.failOperation(iBeginOperation, e2);
                throw e2;
            }
        } catch (Throwable th4) {
            this.mRecentOperations.endOperation(iBeginOperation);
            throw th4;
        }
    }

    public long executeForLong(String str, Object[] objArr, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        int iBeginOperation = this.mRecentOperations.beginOperation("executeForLong", str, objArr);
        try {
            try {
                PreparedStatement preparedStatementAcquirePreparedStatement = acquirePreparedStatement(str);
                try {
                    throwIfStatementForbidden(preparedStatementAcquirePreparedStatement);
                    bindArguments(preparedStatementAcquirePreparedStatement, objArr);
                    applyBlockGuardPolicy(preparedStatementAcquirePreparedStatement);
                    attachCancellationSignal(cancellationSignal);
                    try {
                        long jNativeExecuteForLong = nativeExecuteForLong(this.mConnectionPtr, preparedStatementAcquirePreparedStatement.mStatementPtr);
                        detachCancellationSignal(cancellationSignal);
                        releasePreparedStatement(preparedStatementAcquirePreparedStatement);
                        this.mRecentOperations.endOperation(iBeginOperation);
                        return jNativeExecuteForLong;
                    } catch (Throwable th2) {
                        detachCancellationSignal(cancellationSignal);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    releasePreparedStatement(preparedStatementAcquirePreparedStatement);
                    throw th3;
                }
            } catch (RuntimeException e2) {
                this.mRecentOperations.failOperation(iBeginOperation, e2);
                throw e2;
            }
        } catch (Throwable th4) {
            this.mRecentOperations.endOperation(iBeginOperation);
            throw th4;
        }
    }

    public String executeForString(String str, Object[] objArr, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        int iBeginOperation = this.mRecentOperations.beginOperation("executeForString", str, objArr);
        try {
            try {
                PreparedStatement preparedStatementAcquirePreparedStatement = acquirePreparedStatement(str);
                try {
                    throwIfStatementForbidden(preparedStatementAcquirePreparedStatement);
                    bindArguments(preparedStatementAcquirePreparedStatement, objArr);
                    applyBlockGuardPolicy(preparedStatementAcquirePreparedStatement);
                    attachCancellationSignal(cancellationSignal);
                    try {
                        String strNativeExecuteForString = nativeExecuteForString(this.mConnectionPtr, preparedStatementAcquirePreparedStatement.mStatementPtr);
                        detachCancellationSignal(cancellationSignal);
                        releasePreparedStatement(preparedStatementAcquirePreparedStatement);
                        this.mRecentOperations.endOperation(iBeginOperation);
                        return strNativeExecuteForString;
                    } catch (Throwable th2) {
                        detachCancellationSignal(cancellationSignal);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    releasePreparedStatement(preparedStatementAcquirePreparedStatement);
                    throw th3;
                }
            } catch (RuntimeException e2) {
                this.mRecentOperations.failOperation(iBeginOperation, e2);
                throw e2;
            }
        } catch (Throwable th4) {
            this.mRecentOperations.endOperation(iBeginOperation);
            throw th4;
        }
    }

    public void executeRaw(String str, Object[] objArr, CancellationSignal cancellationSignal) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        int iBeginOperation = this.mRecentOperations.beginOperation("executeRaw", str, objArr);
        try {
            try {
                PreparedStatement preparedStatementAcquirePreparedStatement = acquirePreparedStatement(str);
                try {
                    throwIfStatementForbidden(preparedStatementAcquirePreparedStatement);
                    bindArguments(preparedStatementAcquirePreparedStatement, objArr);
                    applyBlockGuardPolicy(preparedStatementAcquirePreparedStatement);
                    attachCancellationSignal(cancellationSignal);
                    try {
                        nativeExecuteRaw(this.mConnectionPtr, preparedStatementAcquirePreparedStatement.mStatementPtr);
                        detachCancellationSignal(cancellationSignal);
                        releasePreparedStatement(preparedStatementAcquirePreparedStatement);
                        if (this.mRecentOperations.endOperationDeferLog(iBeginOperation)) {
                            this.mRecentOperations.logOperation(iBeginOperation, "");
                        }
                    } catch (Throwable th2) {
                        detachCancellationSignal(cancellationSignal);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    releasePreparedStatement(preparedStatementAcquirePreparedStatement);
                    throw th3;
                }
            } catch (Throwable th4) {
                if (this.mRecentOperations.endOperationDeferLog(iBeginOperation)) {
                    this.mRecentOperations.logOperation(iBeginOperation, "");
                }
                throw th4;
            }
        } catch (RuntimeException e2) {
            this.mRecentOperations.failOperation(iBeginOperation, e2);
            throw e2;
        }
    }

    public void finalize() throws Throwable {
        try {
            SQLiteConnectionPool sQLiteConnectionPool = this.mPool;
            if (sQLiteConnectionPool != null && this.mConnectionPtr != 0) {
                sQLiteConnectionPool.onConnectionLeaked();
            }
            dispose(true);
        } finally {
            super.finalize();
        }
    }

    public int getConnectionId() {
        return this.mConnectionId;
    }

    public boolean isPreparedStatementInCache(String str) {
        return this.mPreparedStatementCache.get(str) != null;
    }

    public boolean isPrimaryConnection() {
        return this.mIsPrimaryConnection;
    }

    @Override // android.os.CancellationSignal.OnCancelListener
    public void onCancel() {
        nativeCancel(this.mConnectionPtr);
    }

    public void prepare(String str, SQLiteStatementInfo sQLiteStatementInfo) {
        if (str == null) {
            throw new IllegalArgumentException("sql must not be null.");
        }
        int iBeginOperation = this.mRecentOperations.beginOperation("prepare", str, null);
        try {
            try {
                PreparedStatement preparedStatementAcquirePreparedStatement = acquirePreparedStatement(str);
                if (sQLiteStatementInfo != null) {
                    try {
                        sQLiteStatementInfo.numParameters = preparedStatementAcquirePreparedStatement.mNumParameters;
                        sQLiteStatementInfo.readOnly = preparedStatementAcquirePreparedStatement.mReadOnly;
                        int iNativeGetColumnCount = nativeGetColumnCount(this.mConnectionPtr, preparedStatementAcquirePreparedStatement.mStatementPtr);
                        if (iNativeGetColumnCount == 0) {
                            sQLiteStatementInfo.columnNames = EMPTY_STRING_ARRAY;
                        } else {
                            sQLiteStatementInfo.columnNames = new String[iNativeGetColumnCount];
                            for (int i11 = 0; i11 < iNativeGetColumnCount; i11++) {
                                sQLiteStatementInfo.columnNames[i11] = nativeGetColumnName(this.mConnectionPtr, preparedStatementAcquirePreparedStatement.mStatementPtr, i11);
                            }
                        }
                    } catch (Throwable th2) {
                        releasePreparedStatement(preparedStatementAcquirePreparedStatement);
                        throw th2;
                    }
                }
                releasePreparedStatement(preparedStatementAcquirePreparedStatement);
                this.mRecentOperations.endOperation(iBeginOperation);
            } catch (RuntimeException e2) {
                this.mRecentOperations.failOperation(iBeginOperation, e2);
                throw e2;
            }
        } catch (Throwable th3) {
            this.mRecentOperations.endOperation(iBeginOperation);
            throw th3;
        }
    }

    public void reconfigure(SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration) {
        this.mOnlyAllowReadOnlyOperations = false;
        int size = sQLiteDatabaseConfiguration.customFunctions.size();
        for (int i11 = 0; i11 < size; i11++) {
            SQLiteCustomFunction sQLiteCustomFunction = sQLiteDatabaseConfiguration.customFunctions.get(i11);
            if (!this.mConfiguration.customFunctions.contains(sQLiteCustomFunction)) {
                nativeRegisterCustomFunction(this.mConnectionPtr, sQLiteCustomFunction);
            }
        }
        boolean z9 = sQLiteDatabaseConfiguration.foreignKeyConstraintsEnabled;
        SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration2 = this.mConfiguration;
        boolean z11 = z9 != sQLiteDatabaseConfiguration2.foreignKeyConstraintsEnabled;
        boolean z12 = ((sQLiteDatabaseConfiguration.openFlags ^ sQLiteDatabaseConfiguration2.openFlags) & SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING) != 0;
        boolean zEquals = sQLiteDatabaseConfiguration.locale.equals(sQLiteDatabaseConfiguration2.locale);
        this.mConfiguration.updateParametersFrom(sQLiteDatabaseConfiguration);
        if (z11) {
            setForeignKeyModeFromConfiguration();
        }
        if (z12) {
            setWalModeFromConfiguration();
        }
        if (zEquals) {
            return;
        }
        setLocaleFromConfiguration();
    }

    public void setOnlyAllowReadOnlyOperations(boolean z9) {
        this.mOnlyAllowReadOnlyOperations = z9;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("SQLiteConnection: ");
        sb2.append(this.mConfiguration.path);
        sb2.append(" (");
        return AbstractC6317a.m14169m(sb2, this.mConnectionId, ")");
    }

    private void open() {
        SQLiteDatabaseConfiguration sQLiteDatabaseConfiguration = this.mConfiguration;
        this.mConnectionPtr = nativeOpen(sQLiteDatabaseConfiguration.path, sQLiteDatabaseConfiguration.openFlags, sQLiteDatabaseConfiguration.label, SQLiteDebug.DEBUG_SQL_STATEMENTS, SQLiteDebug.DEBUG_SQL_TIME);
        SQLiteDatabaseHook sQLiteDatabaseHook = this.mConfiguration.databaseHook;
        if (sQLiteDatabaseHook != null) {
            sQLiteDatabaseHook.preKey(this);
        }
        byte[] bArr = this.mConfiguration.password;
        if (bArr != null && bArr.length > 0) {
            Logger.m16086i(TAG, "Database keying operation returned:" + nativeKey(this.mConnectionPtr, bArr));
        }
        SQLiteDatabaseHook sQLiteDatabaseHook2 = this.mConfiguration.databaseHook;
        if (sQLiteDatabaseHook2 != null) {
            sQLiteDatabaseHook2.postKey(this);
        }
        byte[] bArr2 = this.mConfiguration.password;
        if (bArr2 != null && bArr2.length > 0) {
            executeForLong("SELECT COUNT(*) FROM sqlite_schema;", null, null);
        }
        setPageSize();
        setForeignKeyModeFromConfiguration();
        setJournalSizeLimit();
        setAutoCheckpointInterval();
        setWalModeFromConfiguration();
        if (!nativeHasCodec()) {
            setLocaleFromConfiguration();
        }
        int size = this.mConfiguration.customFunctions.size();
        for (int i11 = 0; i11 < size; i11++) {
            nativeRegisterCustomFunction(this.mConnectionPtr, this.mConfiguration.customFunctions.get(i11));
        }
    }
}
