package p160fy;

import java.util.concurrent.CancellationException;
import p131ey.InterfaceC4390k;

/* JADX INFO: renamed from: fy.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4910a extends CancellationException {

    /* JADX INFO: renamed from: a */
    public final transient Object f23358a;

    public C4910a(InterfaceC4390k interfaceC4390k) {
        super("Flow was aborted, no more elements needed");
        this.f23358a = interfaceC4390k;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
