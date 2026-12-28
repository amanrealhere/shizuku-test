package eg;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.SeslProgressBar;
import com.samsung.android.app.sdk.deepsky.textextraction.action.ActionManager;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.ExpandableCapsule;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.p057ui.ExpandableCapsuleLayout;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.actionmode.TextActionModeCallback;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.contextual.ContextualCapsuleView;
import com.samsung.android.app.smartcapture.aiassist.logging.SALoggingHelper;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.ActionType;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.MultimodalEntityCapsule;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.TranslateCapsule;
import com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics.IntelligentAnalyticsHelperWrapper;
import com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics.UserInteractionIAManager;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.screenshot.toolbar.controller.ScreenshotToolbarContainerController;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import com.samsung.android.p064ia.support.IaLog;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p033bk.RunnableC1137a;

/* JADX INFO: renamed from: eg.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC4263a implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f21503a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f21504b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f21505c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f21506d;

    public /* synthetic */ ViewOnClickListenerC4263a(Object obj, Object obj2, Object obj3, int i11) {
        this.f21503a = i11;
        this.f21504b = obj;
        this.f21505c = obj2;
        this.f21506d = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        int i11 = this.f21503a;
        Object obj = this.f21506d;
        Object obj2 = this.f21505c;
        Object obj3 = this.f21504b;
        switch (i11) {
            case 0:
                TextActionModeCallback.createIntentOnClickListener$lambda$7((PendingIntent) obj3, (TextActionModeCallback) obj2, (Intent) obj, view);
                break;
            case 1:
                ContextualCapsuleView contextualCapsuleView = (ContextualCapsuleView) obj3;
                MultimodalEntityCapsule multimodalEntityCapsule = (MultimodalEntityCapsule) obj2;
                MultimodalEntity multimodalEntity = (MultimodalEntity) obj;
                int i12 = ContextualCapsuleView.f10247s;
                Context context = contextualCapsuleView.getContext();
                AbstractC6405j.m14276d(context, "null cannot be cast to non-null type android.app.Activity");
                SeslProgressBar seslProgressBar = (SeslProgressBar) ((Activity) context).findViewById(R.id.progress_default);
                if (seslProgressBar != null) {
                    seslProgressBar.setVisibility(0);
                    seslProgressBar.bringToFront();
                }
                Function0 function0 = multimodalEntityCapsule.f12053i;
                ActionType actionType = multimodalEntityCapsule.f12050f;
                function0.invoke();
                contextualCapsuleView.f10249c.m5808a(multimodalEntityCapsule.f12024a, actionType);
                UserInteractionIAManager.Companion companion = UserInteractionIAManager.f12865g;
                Context context2 = contextualCapsuleView.getContext();
                AbstractC6405j.m14277e(context2, "getContext(...)");
                companion.getClass();
                UserInteractionIAManager userInteractionIAManagerM6210a = UserInteractionIAManager.Companion.m6210a(context2);
                ActionType.INSTANCE.getClass();
                int i13 = ActionType.Companion.WhenMappings.f12012b[actionType.ordinal()];
                if (i13 == 1) {
                    str = "music";
                } else if (i13 != 2) {
                    str = i13 != 3 ? "OTHERS" : "event";
                } else {
                    str = "reminder";
                }
                IntelligentAnalyticsHelperWrapper intelligentAnalyticsHelperWrapperM6206a = userInteractionIAManagerM6210a.m6206a();
                IaLog iaLogBuild = new IaLog.Builder("screen_ai_ui_select_contextual_action").putLog("user_selected_contextual_capsule", str).build();
                AbstractC6405j.m14277e(iaLogBuild, "build(...)");
                intelligentAnalyticsHelperWrapperM6206a.mo6205b(iaLogBuild);
                SALoggingHelper sALoggingHelper = SALoggingHelper.f11980a;
                String contextualActionName = contextualCapsuleView.getContextualActionName();
                String key = multimodalEntity.f16688c.getKey();
                String str2 = (String) AbstractC7332o.m15722J(multimodalEntity.f16693h);
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = multimodalEntity.f16694i;
                sALoggingHelper.getClass();
                SALoggingHelper.m5967g(contextualActionName, key, str2, str3);
                break;
            case 2:
                ContextualCapsuleView contextualCapsuleView2 = (ContextualCapsuleView) obj3;
                TranslateCapsule translateCapsule = (TranslateCapsule) obj2;
                Runnable runnable = (Runnable) obj;
                contextualCapsuleView2.f10249c.m5808a(translateCapsule.f12020f, translateCapsule.f12026c);
                Rune.f13043a.getClass();
                if (Rune.f13012K0) {
                    runnable.run();
                } else {
                    TranslateCapsule translateCapsule2 = translateCapsule.f12075o.f12076a;
                    translateCapsule2.f12073m.m6514d("On", new Object[0]);
                    translateCapsule2.f12071k.invoke();
                }
                SALoggingHelper.m5968h(SALoggingHelper.f11980a, contextualCapsuleView2.getContextualActionName());
                break;
            case 3:
                ExpandableCapsuleLayout.bindSingleItemView$lambda$8$lambda$6((ExpandableCapsuleLayout) obj3, (ExpandableCapsule) obj2, (String) obj, view);
                break;
            case 4:
                ExpandableCapsuleLayout.bindMultipleItemView$lambda$15$lambda$14((ExpandableCapsuleLayout) obj3, (LinearLayout) obj2, (ExpandableCapsule) obj, view);
                break;
            default:
                ScreenshotToolbarContainerController screenshotToolbarContainerController = (ScreenshotToolbarContainerController) obj3;
                screenshotToolbarContainerController.getClass();
                Log.m6504d("ScreenshotToolbarContainerController", "Capture AI action button clicked");
                ((RunnableC1137a) obj2).run();
                ((ActionManager) obj).runAction();
                screenshotToolbarContainerController.f15251o.mo7311a(true);
                break;
        }
    }
}
