package p219ii;

import com.samsung.android.app.smartcapture.aiassist.view.PreInteractionView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: ii.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC5677b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25816a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ PreInteractionView f25817b;

    public /* synthetic */ RunnableC5677b(PreInteractionView preInteractionView, int i11) {
        this.f25816a = i11;
        this.f25817b = preInteractionView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f25816a;
        PreInteractionView preInteractionView = this.f25817b;
        switch (i11) {
            case 0:
                Function0 function0 = preInteractionView.f12777t2;
                if (function0 != null) {
                    function0.invoke();
                }
                break;
            default:
                Function0 function1 = preInteractionView.f12777t2;
                if (function1 != null) {
                    function1.invoke();
                }
                break;
        }
    }
}
