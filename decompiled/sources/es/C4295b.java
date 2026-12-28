package es;

import java.net.SocketTimeoutException;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: es.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4295b extends SocketTimeoutException {

    /* JADX INFO: renamed from: a */
    public final Throwable f21556a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4295b(String message, Throwable th2) {
        super(message);
        AbstractC6405j.m14278f(message, "message");
        this.f21556a = th2;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f21556a;
    }
}
