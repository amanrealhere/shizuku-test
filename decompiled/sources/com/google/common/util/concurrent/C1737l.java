package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import java.util.logging.Level;
import p004a3.C0076d;

/* JADX INFO: renamed from: com.google.common.util.concurrent.l */
/* JADX INFO: loaded from: classes.dex */
public final class C1737l {

    /* JADX INFO: renamed from: d */
    public static final LazyLogger f7363d = new LazyLogger(C1737l.class);

    /* JADX INFO: renamed from: a */
    public final Object f7364a = new Object();

    /* JADX INFO: renamed from: b */
    public C0076d f7365b;

    /* JADX INFO: renamed from: c */
    public boolean f7366c;

    /* JADX INFO: renamed from: a */
    public static void m3811a(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e2) {
            f7363d.m3809a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e2);
        }
    }
}
