package p040c0;

import java.util.concurrent.CancellationException;
import p135f1.AbstractC4520m;
import p517w1.AbstractC10914s;

/* JADX INFO: renamed from: c0.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1276f0 extends CancellationException {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5294a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1276f0(String str, int i11) {
        super(str);
        this.f5294a = i11;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        switch (this.f5294a) {
            case 0:
                setStackTrace(new StackTraceElement[0]);
                return this;
            case 1:
                setStackTrace(new StackTraceElement[0]);
                return this;
            case 2:
                setStackTrace(AbstractC4520m.f22181a);
                return this;
            case 3:
            case 5:
            case 6:
            default:
                return super.fillInStackTrace();
            case 4:
                setStackTrace(new StackTraceElement[0]);
                return this;
            case 7:
                setStackTrace(AbstractC10914s.f43499a);
                return this;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1276f0() {
        super("The coroutine scope left the composition");
        this.f5294a = 4;
    }
}
