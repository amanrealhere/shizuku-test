package io.ktor.utils.p222io.internal;

import p040c0.C1276f0;

/* JADX INFO: renamed from: io.ktor.utils.io.internal.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5758c {

    /* JADX INFO: renamed from: b */
    public static final C5758c f26116b = new C5758c(null);

    /* JADX INFO: renamed from: a */
    public final Throwable f26117a;

    public C5758c(Throwable th2) {
        this.f26117a = th2;
    }

    /* JADX INFO: renamed from: a */
    public final Throwable m13348a() {
        Throwable th2 = this.f26117a;
        return th2 == null ? new C1276f0("The channel was closed", 3) : th2;
    }

    public final String toString() {
        return "Closed[" + m13348a() + ']';
    }
}
