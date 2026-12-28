package net.zetetic.database.sqlcipher;

import android.util.Printer;
import java.util.ArrayList;
import net.zetetic.database.Logger;

/* JADX INFO: loaded from: classes2.dex */
public final class SQLiteDebug {
    public static final boolean DEBUG_LOG_SLOW_QUERIES = false;
    public static final boolean DEBUG_SQL_LOG = Logger.isLoggable("SQLiteLog", 2);
    public static final boolean DEBUG_SQL_STATEMENTS = Logger.isLoggable("SQLiteStatements", 2);
    public static final boolean DEBUG_SQL_TIME = Logger.isLoggable("SQLiteTime", 2);

    public static class DbStats {
        public String cache;
        public String dbName;
        public long dbSize;
        public int lookaside;
        public long pageSize;

        public DbStats(String str, long j11, long j12, int i11, int i12, int i13, int i14) {
            this.dbName = str;
            this.pageSize = j12 / 1024;
            this.dbSize = (j11 * j12) / 1024;
            this.lookaside = i11;
            this.cache = i12 + "/" + i13 + "/" + i14;
        }
    }

    public static class PagerStats {
        public ArrayList<DbStats> dbStats;
        public int largestMemAlloc;
        public int memoryUsed;
        public int pageCacheOverflow;
    }

    private SQLiteDebug() {
    }

    public static void dump(Printer printer, String[] strArr) {
        boolean z9 = false;
        for (String str : strArr) {
            if (str.equals("-v")) {
                z9 = true;
            }
        }
        SQLiteDatabase.dumpAll(printer, z9);
    }

    public static PagerStats getDatabaseInfo() {
        PagerStats pagerStats = new PagerStats();
        nativeGetPagerStats(pagerStats);
        pagerStats.dbStats = SQLiteDatabase.getDbStats();
        return pagerStats;
    }

    private static native void nativeGetPagerStats(PagerStats pagerStats);

    public static final boolean shouldLogSlowQuery(long j11) {
        int i11 = Integer.parseInt(System.getProperty("db.log.slow_query_threshold", "10000"));
        return i11 >= 0 && j11 >= ((long) i11);
    }
}
