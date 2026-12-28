package net.zetetic.database;

/* JADX INFO: loaded from: classes2.dex */
public interface LogTarget {
    boolean isLoggable(String str, int i11);

    void log(int i11, String str, String str2, Throwable th2);
}
