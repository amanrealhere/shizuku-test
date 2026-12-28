package fk;

import com.samsung.android.app.smartcapture.screenwriter.toolbar.ToolbarController;

/* JADX INFO: renamed from: fk.d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC4755d implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f23130a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ToolbarController f23131b;

    public /* synthetic */ RunnableC4755d(ToolbarController toolbarController, int i11) {
        this.f23130a = i11;
        this.f23131b = toolbarController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f23130a) {
            case 0:
                ToolbarController toolbarController = this.f23131b;
                toolbarController.f15610X = true;
                toolbarController.f15605H = 0;
                toolbarController.m7577t(false);
                break;
            case 1:
                ToolbarController toolbarController2 = this.f23131b;
                toolbarController2.f15629r2.setVisibility(8);
                toolbarController2.f15631s2.setVisibility(8);
                toolbarController2.f15628q2.setVisibility(8);
                break;
            default:
                ToolbarController toolbarController3 = this.f23131b;
                toolbarController3.m7557B(!toolbarController3.m7571l());
                break;
        }
    }
}
