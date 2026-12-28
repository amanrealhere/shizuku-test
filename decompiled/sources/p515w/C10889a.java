package p515w;

import p316n5.ExecutorC7483d;
import p578y9.AbstractC12361db;

/* JADX INFO: renamed from: w.a */
/* JADX INFO: loaded from: classes.dex */
public final class C10889a extends AbstractC12361db {

    /* JADX INFO: renamed from: b */
    public static volatile C10889a f43421b;

    /* JADX INFO: renamed from: c */
    public static final ExecutorC7483d f43422c = new ExecutorC7483d(1);

    /* JADX INFO: renamed from: a */
    public final C10891c f43423a = new C10891c();

    /* JADX INFO: renamed from: a */
    public static C10889a m20283a() {
        if (f43421b != null) {
            return f43421b;
        }
        synchronized (C10889a.class) {
            try {
                if (f43421b == null) {
                    f43421b = new C10889a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f43421b;
    }
}
