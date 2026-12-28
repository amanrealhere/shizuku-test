package th;

import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleUiViewModel;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: th.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC9794b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40202a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Function1 f40203b;

    public /* synthetic */ RunnableC9794b(int i11, Function1 function1) {
        this.f40202a = i11;
        this.f40203b = function1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f40202a;
        Function1 function1 = this.f40203b;
        switch (i11) {
            case 0:
                function1.invoke(Boolean.FALSE);
                break;
            default:
                int i12 = CapsuleUiViewModel.f10813V1;
                function1.invoke(Boolean.FALSE);
                break;
        }
    }
}
