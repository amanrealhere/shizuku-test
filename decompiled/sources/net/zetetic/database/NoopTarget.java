package net.zetetic.database;

/* JADX INFO: loaded from: classes2.dex */
public class NoopTarget implements LogTarget {
    @Override // net.zetetic.database.LogTarget
    public boolean isLoggable(String str, int i11) {
        return false;
    }

    @Override // net.zetetic.database.LogTarget
    public void log(int i11, String str, String str2, Throwable th2) {
    }
}
