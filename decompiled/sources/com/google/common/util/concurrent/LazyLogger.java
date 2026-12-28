package com.google.common.util.concurrent;

import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class LazyLogger {

    /* JADX INFO: renamed from: a */
    public final Object f7340a = new Object();

    /* JADX INFO: renamed from: b */
    public final String f7341b;

    /* JADX INFO: renamed from: c */
    public volatile Logger f7342c;

    public LazyLogger(Class cls) {
        this.f7341b = cls.getName();
    }

    /* JADX INFO: renamed from: a */
    public final Logger m3809a() {
        Logger logger = this.f7342c;
        if (logger != null) {
            return logger;
        }
        synchronized (this.f7340a) {
            try {
                Logger logger2 = this.f7342c;
                if (logger2 != null) {
                    return logger2;
                }
                Logger logger3 = Logger.getLogger(this.f7341b);
                this.f7342c = logger3;
                return logger3;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
