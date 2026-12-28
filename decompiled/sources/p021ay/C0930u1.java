package p021ay;

import java.util.concurrent.CancellationException;
import kotlinx.coroutines.Job;

/* JADX INFO: renamed from: ay.u1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0930u1 extends CancellationException implements InterfaceC0931v {

    /* JADX INFO: renamed from: a */
    public final transient Job f3987a;

    public C0930u1(String str, Job job) {
        super(str);
        this.f3987a = job;
    }

    @Override // p021ay.InterfaceC0931v
    /* JADX INFO: renamed from: a */
    public final Throwable mo2332a() {
        String message = getMessage();
        if (message == null) {
            message = "";
        }
        C0930u1 c0930u1 = new C0930u1(message, this.f3987a);
        c0930u1.initCause(this);
        return c0930u1;
    }
}
