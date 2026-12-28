package p081d2;

import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.ScrollInjector;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: d2.q */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC3786q implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20149a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Function0 f20150b;

    public /* synthetic */ RunnableC3786q(int i11, Function0 function0) {
        this.f20149a = i11;
        this.f20150b = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f20149a;
        Function0 function0 = this.f20150b;
        switch (i11) {
            case 0:
                function0.invoke();
                break;
            default:
                int i12 = ScrollInjector.f11497m;
                function0.invoke();
                break;
        }
    }
}
