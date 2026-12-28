package p021ay;

import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: ay.a1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0869a1 extends CancellationException implements InterfaceC0931v {

    /* JADX INFO: renamed from: a */
    public final transient C0891h1 f3894a;

    public C0869a1(String str, Throwable th2, C0891h1 c0891h1) {
        super(str);
        this.f3894a = c0891h1;
        if (th2 != null) {
            initCause(th2);
        }
    }

    @Override // p021ay.InterfaceC0931v
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Throwable mo2332a() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0869a1)) {
            return false;
        }
        C0869a1 c0869a1 = (C0869a1) obj;
        return AbstractC6405j.m14274b(c0869a1.getMessage(), getMessage()) && AbstractC6405j.m14274b(c0869a1.f3894a, this.f3894a) && AbstractC6405j.m14274b(c0869a1.getCause(), getCause());
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        String message = getMessage();
        AbstractC6405j.m14275c(message);
        int iHashCode = (this.f3894a.hashCode() + (message.hashCode() * 31)) * 31;
        Throwable cause = getCause();
        return iHashCode + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return super.toString() + "; job=" + this.f3894a;
    }
}
