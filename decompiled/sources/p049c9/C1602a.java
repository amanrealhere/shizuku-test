package p049c9;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: c9.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1602a {

    /* JADX INFO: renamed from: c */
    public static final ReentrantLock f6529c = new ReentrantLock();

    /* JADX INFO: renamed from: d */
    public static C1602a f6530d;

    /* JADX INFO: renamed from: a */
    public final ReentrantLock f6531a = new ReentrantLock();

    /* JADX INFO: renamed from: b */
    public final SharedPreferences f6532b;

    public C1602a(Context context) {
        this.f6532b = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    /* JADX INFO: renamed from: a */
    public final String m3452a(String str) {
        ReentrantLock reentrantLock = this.f6531a;
        reentrantLock.lock();
        try {
            return this.f6532b.getString(str, null);
        } finally {
            reentrantLock.unlock();
        }
    }
}
