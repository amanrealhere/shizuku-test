package net.zetetic.database;

/* JADX INFO: loaded from: classes2.dex */
public class Logger {
    public static final int ASSERT = 7;
    public static final int DEBUG = 3;
    public static final int ERROR = 6;
    public static final int INFO = 4;
    public static final int VERBOSE = 2;
    public static final int WARN = 5;
    private static LogTarget target;

    static {
        setTarget(new LogcatTarget());
    }

    /* JADX INFO: renamed from: d */
    public static void m16082d(String str, String str2) {
        getTarget().log(3, str, str2, null);
    }

    /* JADX INFO: renamed from: e */
    public static void m16084e(String str, String str2) {
        getTarget().log(6, str, str2, null);
    }

    private static LogTarget getTarget() {
        if (target == null) {
            setTarget(new NoopTarget());
        }
        return target;
    }

    /* JADX INFO: renamed from: i */
    public static void m16086i(String str, String str2) {
        getTarget().log(4, str, str2, null);
    }

    public static boolean isLoggable(String str, int i11) {
        return getTarget().isLoggable(str, i11);
    }

    public static void setTarget(LogTarget logTarget) {
        target = logTarget;
    }

    /* JADX INFO: renamed from: v */
    public static void m16088v(String str, String str2) {
        getTarget().log(2, str, str2, null);
    }

    /* JADX INFO: renamed from: w */
    public static void m16090w(String str, String str2) {
        getTarget().log(5, str, str2, null);
    }

    public static void wtf(String str, String str2) {
        getTarget().log(7, str, str2, null);
    }

    /* JADX INFO: renamed from: d */
    public static void m16083d(String str, String str2, Throwable th2) {
        getTarget().log(3, str, str2, th2);
    }

    /* JADX INFO: renamed from: e */
    public static void m16085e(String str, String str2, Throwable th2) {
        getTarget().log(6, str, str2, th2);
    }

    /* JADX INFO: renamed from: i */
    public static void m16087i(String str, String str2, Throwable th2) {
        getTarget().log(4, str, str2, th2);
    }

    /* JADX INFO: renamed from: v */
    public static void m16089v(String str, String str2, Throwable th2) {
        getTarget().log(2, str, str2, th2);
    }

    /* JADX INFO: renamed from: w */
    public static void m16091w(String str, String str2, Throwable th2) {
        getTarget().log(5, str, str2, th2);
    }

    public static void wtf(String str, String str2, Throwable th2) {
        getTarget().log(7, str, str2, th2);
    }
}
