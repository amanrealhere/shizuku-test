package p552xg;

import android.animation.AnimatorSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.aicraft.support.IaStatus;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.ActionLayoutManager;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleController;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.layout.ToolbarLayoutManager;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.container.AddToMyCollectionFtuTooltip;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.container.ToolbarButtonEnum;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.container.ToolbarContainer;
import com.samsung.android.app.smartcapture.aiassist.logging.AiCraftLoggingManager;
import com.samsung.android.app.smartcapture.aiassist.logging.aicraft.AiCraftLogger;
import com.samsung.android.app.smartcapture.aiassist.util.AiSelectUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.FeatureUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p484uq.C10397c;

/* JADX INFO: renamed from: xg.e */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C12028e implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45823a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ CapsuleController f45824b;

    public /* synthetic */ C12028e(CapsuleController capsuleController, int i11) {
        this.f45823a = i11;
        this.f45824b = capsuleController;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        BasicButton basicButton;
        boolean z9;
        switch (this.f45823a) {
            case 0:
                CapsuleController capsuleController = this.f45824b;
                ActionLayoutManager actionLayoutManager = capsuleController.f10780k;
                ToolbarContainer toolbarContainer = capsuleController.f10781l;
                if (toolbarContainer != null) {
                    ToolbarLayoutManager toolbarLayoutManager = actionLayoutManager.f10726l;
                    if (toolbarLayoutManager.m5780c().getChildCount() > 0) {
                        Rune.f13043a.getClass();
                        if (((Boolean) Rune.f13048b1.getValue()).booleanValue() && toolbarContainer.f11260e == ToolbarContainer.f11254h && (basicButton = (BasicButton) toolbarContainer.f11259d.get(Integer.valueOf(ToolbarButtonEnum.EDIT_BUTTON.getPosition()))) != null && basicButton.f11102a != (z9 = !toolbarContainer.m5805c())) {
                            basicButton.f11102a = z9;
                            AnimatorSet animatorSet = actionLayoutManager.f10725k;
                            if (animatorSet != null) {
                                animatorSet.end();
                            }
                            ToolbarLayoutManager toolbarLayoutManager2 = actionLayoutManager.f10726l;
                            FrameLayout frameLayout = toolbarLayoutManager2.f11083c;
                            if (frameLayout != null) {
                                AddToMyCollectionFtuTooltip.f11233a.getClass();
                                AddToMyCollectionFtuTooltip.m5796b(frameLayout);
                            }
                            toolbarLayoutManager2.m5780c().removeAllViews();
                            actionLayoutManager.m5660a(toolbarContainer);
                            ViewGroup.LayoutParams layoutParams = toolbarLayoutManager.m5780c().getLayoutParams();
                            AbstractC6405j.m14276d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                            layoutParams2.width = toolbarLayoutManager.m5779b();
                            toolbarLayoutManager.m5780c().setLayoutParams(layoutParams2);
                            actionLayoutManager.m5662c(capsuleController.f10790u, capsuleController.f10769A);
                            toolbarLayoutManager.m5781d(actionLayoutManager.f10715a);
                        }
                    }
                }
                break;
            default:
                CapsuleController capsuleController2 = this.f45824b;
                AiCraftLoggingManager aiCraftLoggingManager = capsuleController2.f10792w;
                if (aiCraftLoggingManager.m5957a()) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(capsuleController2.f10789t);
                    arrayList.addAll(capsuleController2.f10784o.f10852c);
                    String suggestedCapsuleListLog = AbstractC7332o.m15727O(arrayList, ArcCommonLog.TAG_COMMA, null, null, new C10397c(25), 30);
                    aiCraftLoggingManager.getClass();
                    AbstractC6405j.m14278f(suggestedCapsuleListLog, "suggestedCapsuleListLog");
                    AiCraftLogger aiCraftLogger = aiCraftLoggingManager.f11965b;
                    aiCraftLogger.getClass();
                    if (aiCraftLogger.f11987b.getStatus() == IaStatus.UNAVAILABLE) {
                        aiCraftLogger.f11986a.mo6511c("AiCraftLogger", "putSuggestedCapsuleList - Unavailable");
                    } else if (FeatureUtils.m6378b()) {
                        Log.m6504d("AiCraftLogger", "Test mode is enabled ! save capsule info");
                        AiSelectUtils.m6071b(suggestedCapsuleListLog, "CapsuleLog.txt");
                    } else {
                        aiCraftLogger.f11988c.putLog("suggested_capsule_list", suggestedCapsuleListLog);
                    }
                }
                break;
        }
        return Unit.f28134a;
    }
}
