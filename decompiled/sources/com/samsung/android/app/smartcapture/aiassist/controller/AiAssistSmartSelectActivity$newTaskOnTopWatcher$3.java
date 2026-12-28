package com.samsung.android.app.smartcapture.aiassist.controller;

import android.view.View;
import android.widget.FrameLayout;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.LiveScrollWindow;
import com.samsung.android.app.smartcapture.aiassist.databinding.AiSelectMainLayoutBinding;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6403h;
import kotlin.jvm.internal.AbstractC6405j;
import p261kb.RunnableC6343c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* synthetic */ class AiAssistSmartSelectActivity$newTaskOnTopWatcher$3 extends AbstractC6403h implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AiAssistSmartSelectActivity aiAssistSmartSelectActivity = (AiAssistSmartSelectActivity) this.receiver;
        aiAssistSmartSelectActivity.f10412x2.mo6511c("Finish Ai Select behind a newly opened task", new Object[0]);
        aiAssistSmartSelectActivity.overrideActivityTransition(1, 0, 0);
        LiveScrollWindow liveScrollWindow = aiAssistSmartSelectActivity.f10335I2;
        if (liveScrollWindow != null) {
            liveScrollWindow.m5853x(false);
        }
        FrameLayout frameLayout = aiAssistSmartSelectActivity.f10331G2;
        if (frameLayout != null) {
            frameLayout.setVisibility(4);
        }
        AiSelectMainLayoutBinding aiSelectMainLayoutBinding = aiAssistSmartSelectActivity.f10377d3;
        View decorView = aiSelectMainLayoutBinding != null ? aiSelectMainLayoutBinding.f25716e : aiAssistSmartSelectActivity.getWindow().getDecorView();
        AbstractC6405j.m14275c(decorView);
        decorView.setVisibility(4);
        decorView.postOnAnimation(new RunnableC6343c(28, decorView, aiAssistSmartSelectActivity));
        return Unit.f28134a;
    }
}
