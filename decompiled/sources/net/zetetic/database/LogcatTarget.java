package net.zetetic.database;

import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public class LogcatTarget implements LogTarget {
    @Override // net.zetetic.database.LogTarget
    public boolean isLoggable(String str, int i11) {
        return Log.isLoggable(str, i11);
    }

    @Override // net.zetetic.database.LogTarget
    public void log(int i11, String str, String str2, Throwable th2) {
        switch (i11) {
            case 2:
                Log.v(str, str2, th2);
                break;
            case 3:
                Log.d(str, str2, th2);
                break;
            case 4:
                Log.i(str, str2, th2);
                break;
            case 5:
                Log.w(str, str2, th2);
                break;
            case 6:
                Log.e(str, str2, th2);
                break;
            case 7:
                Log.wtf(str, str2, th2);
                break;
        }
    }
}
