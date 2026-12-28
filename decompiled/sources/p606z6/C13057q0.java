package p606z6;

import androidx.work.Worker;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: z6.q0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C13057q0 implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f48217a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Worker f48218b;

    public /* synthetic */ C13057q0(Worker worker, int i11) {
        this.f48217a = i11;
        this.f48218b = worker;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i11 = this.f48217a;
        Worker worker = this.f48218b;
        switch (i11) {
            case 0:
                worker.getClass();
                throw new IllegalStateException("Expedited WorkRequests require a Worker to provide an implementation for `getForegroundInfo()`");
            default:
                return worker.mo2136e();
        }
    }
}
