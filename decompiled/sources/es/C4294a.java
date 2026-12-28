package es;

import java.net.ConnectException;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: es.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4294a extends ConnectException {

    /* JADX INFO: renamed from: a */
    public final Throwable f21555a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4294a(String message, Throwable th2) {
        super(message);
        AbstractC6405j.m14278f(message, "message");
        this.f21555a = th2;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f21555a;
    }
}
