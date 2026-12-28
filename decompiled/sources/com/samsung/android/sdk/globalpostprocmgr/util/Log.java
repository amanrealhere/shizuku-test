package com.samsung.android.sdk.globalpostprocmgr.util;

import com.samsung.android.ocr.AbstractC2834b;
import java.io.PrintWriter;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes2.dex */
public final class Log {
    private static final boolean smProfileLogs = false;
    private static final boolean smVLoggingEnabled = true;
    private static final boolean smWLoggingEnabled = true;
    private static final ConcurrentHashMap<String, Table> smLogCount = new ConcurrentHashMap<>();
    private static String COMMONPREFIX = "[#GPPM PPSDK#]";
    private static volatile boolean smDLoggingEnabled = true;
    private static volatile boolean smILoggingEnabled = true;
    private static volatile boolean smELoggingEnabled = true;

    public static class Table {
        AtomicInteger dLogs = new AtomicInteger(0);
        AtomicInteger eLogs = new AtomicInteger(0);
        AtomicInteger iLogs = new AtomicInteger(0);
        AtomicInteger vLogs = new AtomicInteger(0);
        AtomicInteger wLogs = new AtomicInteger(0);
        AtomicInteger tLogs = new AtomicInteger(0);

        public static Table getInstance() {
            return new Table();
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m8545d(String str, String str2, Object... objArr) {
        if (smDLoggingEnabled) {
            StringBuffer stringBuffer = new StringBuffer();
            if (objArr != null) {
                for (Object obj : objArr) {
                    stringBuffer.append(obj);
                }
            }
            StringBuilder sb2 = new StringBuilder();
            AbstractC0073a.m146B(sb2, COMMONPREFIX, " ", str2, " ");
            sb2.append((Object) stringBuffer);
            android.util.Log.d(str, sb2.toString());
        }
    }

    public static void dumpStats(PrintWriter printWriter) {
    }

    /* JADX INFO: renamed from: e */
    public static void m8546e(String str, String str2, Object... objArr) {
        if (smELoggingEnabled) {
            StringBuffer stringBuffer = new StringBuffer();
            if (objArr != null) {
                for (Object obj : objArr) {
                    stringBuffer.append(obj);
                }
            }
            StringBuilder sb2 = new StringBuilder();
            AbstractC0073a.m146B(sb2, COMMONPREFIX, " ", str2, " ");
            sb2.append((Object) stringBuffer);
            android.util.Log.e(str, sb2.toString());
        }
    }

    public static boolean getDebugFlag() {
        return smDLoggingEnabled;
    }

    private static Table getEntry(String str) {
        Table tablePutIfAbsent;
        ConcurrentHashMap<String, Table> concurrentHashMap = smLogCount;
        Table table = concurrentHashMap.get(str);
        if (table == null) {
            table = Table.getInstance();
            tablePutIfAbsent = concurrentHashMap.putIfAbsent(str, table);
        } else {
            tablePutIfAbsent = null;
        }
        return tablePutIfAbsent != null ? tablePutIfAbsent : table;
    }

    /* JADX INFO: renamed from: i */
    public static void m8547i(String str, String str2, Object... objArr) {
        if (smILoggingEnabled) {
            StringBuffer stringBuffer = new StringBuffer();
            if (objArr != null) {
                for (Object obj : objArr) {
                    stringBuffer.append(obj);
                }
            }
            StringBuilder sb2 = new StringBuilder();
            AbstractC0073a.m146B(sb2, COMMONPREFIX, " ", str2, " ");
            sb2.append((Object) stringBuffer);
            android.util.Log.i(str, sb2.toString());
        }
    }

    public static void setCommonPrefix(String str) {
        COMMONPREFIX = str;
    }

    public static void setDebugLogging(boolean z9) {
        smDLoggingEnabled = z9;
    }

    public static void setErrorLogging(boolean z9) {
        smELoggingEnabled = z9;
    }

    public static void setInfoLogging(boolean z9) {
        smILoggingEnabled = z9;
    }

    public static void throwable(String str, String str2, Throwable th2) {
        StringBuilder sbM8500q = AbstractC2834b.m8500q(str2, ": ");
        sbM8500q.append(th2.toString());
        if (th2.getMessage() != null) {
            sbM8500q.append(" (");
            sbM8500q.append(th2.getMessage());
            sbM8500q.append(")");
        }
        sbM8500q.append("\n");
        for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
            sbM8500q.append("\tat ");
            sbM8500q.append(stackTraceElement.getClassName());
            sbM8500q.append(".");
            sbM8500q.append(stackTraceElement.getMethodName());
            sbM8500q.append(" (");
            sbM8500q.append(stackTraceElement.getFileName());
            sbM8500q.append(":");
            sbM8500q.append(stackTraceElement.getLineNumber());
            sbM8500q.append(")\n");
        }
        m8546e(str, sbM8500q.toString(), new Object[0]);
    }

    /* JADX INFO: renamed from: v */
    public static void m8548v(String str, String str2, Object... objArr) {
        StringBuffer stringBuffer = new StringBuffer();
        if (objArr != null) {
            for (Object obj : objArr) {
                stringBuffer.append(obj);
            }
        }
        StringBuilder sb2 = new StringBuilder();
        AbstractC0073a.m146B(sb2, COMMONPREFIX, " ", str2, " ");
        sb2.append((Object) stringBuffer);
        android.util.Log.v(str, sb2.toString());
    }

    /* JADX INFO: renamed from: w */
    public static void m8549w(String str, String str2, Object... objArr) {
        StringBuffer stringBuffer = new StringBuffer();
        if (objArr != null) {
            for (Object obj : objArr) {
                stringBuffer.append(obj);
            }
        }
        StringBuilder sb2 = new StringBuilder();
        AbstractC0073a.m146B(sb2, COMMONPREFIX, " ", str2, " ");
        sb2.append((Object) stringBuffer);
        android.util.Log.w(str, sb2.toString());
    }
}
