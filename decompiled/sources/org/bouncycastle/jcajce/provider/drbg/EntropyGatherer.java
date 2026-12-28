package org.bouncycastle.jcajce.provider.drbg;

import b50.AbstractC1068h;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
class EntropyGatherer implements Runnable {

    /* JADX INFO: renamed from: e */
    public static final Logger f33452e = Logger.getLogger(EntropyGatherer.class.getName());

    /* JADX INFO: renamed from: a */
    public final long f33453a;

    /* JADX INFO: renamed from: b */
    public final AtomicBoolean f33454b;

    /* JADX INFO: renamed from: c */
    public final AtomicReference f33455c;

    /* JADX INFO: renamed from: d */
    public final IncrementalEntropySource f33456d;

    public EntropyGatherer(IncrementalEntropySource incrementalEntropySource, AtomicBoolean atomicBoolean, AtomicReference atomicReference) {
        this.f33456d = incrementalEntropySource;
        this.f33454b = atomicBoolean;
        this.f33455c = atomicReference;
        String strM2668b = AbstractC1068h.m2668b("org.bouncycastle.drbg.gather_pause_secs");
        long j11 = 5000;
        if (strM2668b != null) {
            try {
                j11 = Long.parseLong(strM2668b) * 1000;
            } catch (Exception unused) {
            }
        }
        this.f33453a = j11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f33455c.set(this.f33456d.mo16823a(this.f33453a));
            this.f33454b.set(true);
        } catch (InterruptedException unused) {
            Level level = Level.FINE;
            Logger logger = f33452e;
            if (logger.isLoggable(level)) {
                logger.fine("entropy request interrupted - exiting");
            }
            Thread.currentThread().interrupt();
        }
    }
}
