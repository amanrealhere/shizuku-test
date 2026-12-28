package com.samsung.android.app;

import androidx.work.WorkerExceptionInfo;
import p044c4.InterfaceC1530a;

/* JADX INFO: renamed from: com.samsung.android.app.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2114a implements InterfaceC1530a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9886a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ SmartCaptureApplication f9887b;

    public /* synthetic */ C2114a(SmartCaptureApplication smartCaptureApplication, int i11) {
        this.f9886a = i11;
        this.f9887b = smartCaptureApplication;
    }

    @Override // p044c4.InterfaceC1530a
    public final void accept(Object obj) {
        int i11 = this.f9886a;
        SmartCaptureApplication smartCaptureApplication = this.f9887b;
        switch (i11) {
            case 0:
                SmartCaptureApplication._get_workManagerConfiguration_$lambda$0(smartCaptureApplication, (WorkerExceptionInfo) obj);
                break;
            case 1:
                SmartCaptureApplication._get_workManagerConfiguration_$lambda$1(smartCaptureApplication, (WorkerExceptionInfo) obj);
                break;
            case 2:
                SmartCaptureApplication._get_workManagerConfiguration_$lambda$2(smartCaptureApplication, (Throwable) obj);
                break;
            default:
                SmartCaptureApplication._get_workManagerConfiguration_$lambda$3(smartCaptureApplication, (Throwable) obj);
                break;
        }
    }
}
