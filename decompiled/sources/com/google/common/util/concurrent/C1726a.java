package com.google.common.util.concurrent;

/* JADX INFO: renamed from: com.google.common.util.concurrent.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1726a {

    /* JADX INFO: renamed from: c */
    public static final C1726a f7343c;

    /* JADX INFO: renamed from: d */
    public static final C1726a f7344d;

    /* JADX INFO: renamed from: a */
    public final boolean f7345a;

    /* JADX INFO: renamed from: b */
    public final Throwable f7346b;

    static {
        if (AbstractFutureState.GENERATE_CANCELLATION_CAUSES) {
            f7344d = null;
            f7343c = null;
        } else {
            f7344d = new C1726a(null, false);
            f7343c = new C1726a(null, true);
        }
    }

    public C1726a(Throwable th2, boolean z9) {
        this.f7345a = z9;
        this.f7346b = th2;
    }
}
