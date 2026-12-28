package com.samsung.android.app.smartcapture.screenwriter.toolbar;

import com.samsung.android.app.smartcapture.R;
import fk.RunnableC4755d;

/* JADX INFO: renamed from: com.samsung.android.app.smartcapture.screenwriter.toolbar.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2544a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15645a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ToolbarController f15646b;

    public /* synthetic */ RunnableC2544a(ToolbarController toolbarController, int i11) {
        this.f15645a = i11;
        this.f15646b = toolbarController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f15645a;
        ToolbarController toolbarController = this.f15646b;
        switch (i11) {
            case 0:
                toolbarController.m7575r(toolbarController.f15606L);
                toolbarController.f15617e = false;
                toolbarController.f15625n2.setScrollable(true);
                toolbarController.f15604C2.mo7551b(true);
                break;
            default:
                toolbarController.f15628q2.setActivated(true);
                toolbarController.f15628q2.setTooltipText(toolbarController.f15620i2.getText(R.string.eraser));
                toolbarController.f15628q2.setVisibility(0);
                toolbarController.f15629r2.setVisibility(0);
                toolbarController.f15631s2.setVisibility(0);
                toolbarController.m7582y(false);
                ScreenWriterToolbar screenWriterToolbar = toolbarController.f15604C2;
                screenWriterToolbar.getClass();
                if (screenWriterToolbar instanceof GifScreenWriterToolbar) {
                    toolbarController.m7558C(toolbarController.f15606L);
                    toolbarController.f15622k2.post(new RunnableC4755d(toolbarController, 0));
                }
                break;
        }
    }
}
