package org.bouncycastle.jcajce.provider.drbg;

import java.util.LinkedList;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
class EntropyDaemon implements Runnable {

    /* JADX INFO: renamed from: b */
    public static final Logger f33450b = Logger.getLogger(EntropyDaemon.class.getName());

    /* JADX INFO: renamed from: a */
    public final LinkedList f33451a = new LinkedList();

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable;
        while (!Thread.currentThread().isInterrupted()) {
            synchronized (this.f33451a) {
                runnable = (Runnable) this.f33451a.poll();
            }
            if (runnable != null) {
                runnable.run();
            } else {
                try {
                    Thread.sleep(5000L);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
        Logger logger = f33450b;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine("entropy thread interrupted - exiting");
        }
    }
}
