package p221ik;

import com.samsung.android.app.smartcapture.smartselect.SmartClipMainService;

/* JADX INFO: renamed from: ik.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC5680a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25823a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ SmartClipMainService f25824b;

    public /* synthetic */ RunnableC5680a(SmartClipMainService smartClipMainService, int i11) {
        this.f25823a = i11;
        this.f25824b = smartClipMainService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f25823a;
        SmartClipMainService smartClipMainService = this.f25824b;
        switch (i11) {
            case 0:
                SmartClipMainService.m7610c(smartClipMainService);
                break;
            case 1:
                String[] strArr = SmartClipMainService.f15702D2;
                if (smartClipMainService.m7623p()) {
                    smartClipMainService.m7632y();
                }
                break;
            default:
                String[] strArr2 = SmartClipMainService.f15702D2;
                smartClipMainService.m7629v(4);
                break;
        }
    }
}
