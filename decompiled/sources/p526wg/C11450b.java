package p526wg;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity;
import com.samsung.android.app.smartcapture.aiassist.controller.HeroHighlighter;
import com.samsung.android.app.smartcapture.aiassist.controller.event.ActivityEvent;
import com.samsung.android.app.smartcapture.aiassist.controller.gesture.GestureState;
import com.samsung.android.app.smartcapture.aiassist.controller.launchvalidation.LaunchValidatorParams;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.LiveScrollWindow;
import com.samsung.android.app.smartcapture.aiassist.controller.selection.SelectionHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.TextHandlerTouchListenerCallbackContext;
import com.samsung.android.app.smartcapture.aiassist.databinding.AiSelectMainLayoutBinding;
import com.samsung.android.app.smartcapture.aiassist.logging.SALoggingHelper;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayView;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayViewController;
import com.samsung.android.app.smartcapture.baseutil.analytics.SamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.solution.model.CategorizableScreenEntity;
import com.samsung.android.app.smartcapture.solution.model.Classification;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import com.samsung.android.app.smartcapture.solution.model.NamedTextEntity;
import com.samsung.android.app.smartcapture.solution.model.OnScreenEntity;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: wg.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C11450b implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f44366a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AiAssistSmartSelectActivity f44367b;

    public /* synthetic */ C11450b(int i11, AiAssistSmartSelectActivity aiAssistSmartSelectActivity) {
        this.f44366a = i11;
        this.f44367b = aiAssistSmartSelectActivity;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x011b  */
    /* JADX WARN: Code duplicated, block: B:51:0x011f  */
    /* JADX WARN: Code duplicated, block: B:53:0x012f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0145  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String strMo7868b;
        Context context;
        int i11 = this.f44366a;
        Unit unit = Unit.f28134a;
        AiAssistSmartSelectActivity aiAssistSmartSelectActivity = this.f44367b;
        switch (i11) {
            case 0:
                MotionEvent it = (MotionEvent) obj;
                AiAssistSmartSelectActivity.Companion companion = AiAssistSmartSelectActivity.f10317q4;
                AbstractC6405j.m14278f(it, "it");
                ((GestureDetector) aiAssistSmartSelectActivity.f10400o4.getValue()).onTouchEvent(it);
                return unit;
            case 1:
                LaunchValidatorParams params = (LaunchValidatorParams) obj;
                AiAssistSmartSelectActivity.Companion companion2 = AiAssistSmartSelectActivity.f10317q4;
                AbstractC6405j.m14278f(params, "params");
                aiAssistSmartSelectActivity.m5589F(params.f11402b, params.f11401a, false);
                return unit;
            case 2:
                AiAssistSmartSelectActivity.m5583G(aiAssistSmartSelectActivity, false, null, ((Boolean) obj).booleanValue(), 2);
                return unit;
            case 3:
                AiAssistSmartSelectActivity.m5583G(aiAssistSmartSelectActivity, ((Boolean) obj).booleanValue(), null, false, 6);
                return unit;
            case 4:
                MotionEvent event = (MotionEvent) obj;
                AiAssistSmartSelectActivity.Companion companion3 = AiAssistSmartSelectActivity.f10317q4;
                AbstractC6405j.m14278f(event, "event");
                aiAssistSmartSelectActivity.m5604V(event);
                return unit;
            case 5:
                ActivityEvent activityEvent = (ActivityEvent) obj;
                AiAssistSmartSelectActivity.Companion companion4 = AiAssistSmartSelectActivity.f10317q4;
                AbstractC6405j.m14278f(activityEvent, "activityEvent");
                if (activityEvent instanceof ActivityEvent.ShowDotPreview) {
                    aiAssistSmartSelectActivity.m5590H().m5614f(false);
                } else if (activityEvent instanceof ActivityEvent.TapEntity) {
                    OnScreenEntity onScreenEntity = ((ActivityEvent.TapEntity) activityEvent).f11299a;
                    if (onScreenEntity instanceof NamedTextEntity) {
                        SALoggingHelper sALoggingHelper = SALoggingHelper.f11980a;
                        String strMo7868b2 = ((NamedTextEntity) onScreenEntity).mo7868b();
                        sALoggingHelper.getClass();
                        Context context2 = SALoggingHelper.f11985f;
                        if (context2 == null) {
                            AbstractC6405j.m14283k(StateHandler.KEY_APP_STATE);
                            throw null;
                        }
                        SmartCaptureSamsungAnalyticsUtils.m6196b(SamsungAnalyticsUtils.m6194a(context2, 901), "9053", strMo7868b2);
                    } else if (onScreenEntity instanceof MultimodalEntity) {
                        MultimodalEntity multimodalEntity = (MultimodalEntity) onScreenEntity;
                        if (multimodalEntity.f16688c == Classification.MEDIA) {
                            SALoggingHelper sALoggingHelper2 = SALoggingHelper.f11980a;
                            String strMo7868b3 = multimodalEntity.mo7868b();
                            sALoggingHelper2.getClass();
                            Context context3 = SALoggingHelper.f11985f;
                            if (context3 == null) {
                                AbstractC6405j.m14283k(StateHandler.KEY_APP_STATE);
                                throw null;
                            }
                            SmartCaptureSamsungAnalyticsUtils.m6196b(SamsungAnalyticsUtils.m6194a(context3, 901), "9053", strMo7868b3);
                        } else if (onScreenEntity instanceof CategorizableScreenEntity) {
                            SALoggingHelper sALoggingHelper3 = SALoggingHelper.f11980a;
                            strMo7868b = ((CategorizableScreenEntity) onScreenEntity).mo7868b();
                            sALoggingHelper3.getClass();
                            context = SALoggingHelper.f11985f;
                            if (context != null) {
                                AbstractC6405j.m14283k(StateHandler.KEY_APP_STATE);
                                throw null;
                            }
                            HashMap map = SamsungAnalyticsUtils.f12841a;
                            new HashMap().put("Dot category", strMo7868b);
                            SmartCaptureSamsungAnalyticsUtils.m6196b(SamsungAnalyticsUtils.m6194a(context, 901), "9052", strMo7868b);
                        }
                    } else if (onScreenEntity instanceof CategorizableScreenEntity) {
                        SALoggingHelper sALoggingHelper4 = SALoggingHelper.f11980a;
                        strMo7868b = ((CategorizableScreenEntity) onScreenEntity).mo7868b();
                        sALoggingHelper4.getClass();
                        context = SALoggingHelper.f11985f;
                        if (context != null) {
                            AbstractC6405j.m14283k(StateHandler.KEY_APP_STATE);
                            throw null;
                        }
                        HashMap map2 = SamsungAnalyticsUtils.f12841a;
                        new HashMap().put("Dot category", strMo7868b);
                        SmartCaptureSamsungAnalyticsUtils.m6196b(SamsungAnalyticsUtils.m6194a(context, 901), "9052", strMo7868b);
                    }
                    HeroHighlighter heroHighlighter = aiAssistSmartSelectActivity.f10370Z3;
                    if (heroHighlighter == null) {
                        AbstractC6405j.m14283k("heroHighlighter");
                        throw null;
                    }
                    int i12 = HeroHighlighter.f10469d;
                    heroHighlighter.m5618a(onScreenEntity, false);
                }
                return unit;
            case 6:
                MotionEvent event2 = (MotionEvent) obj;
                AiAssistSmartSelectActivity.Companion companion5 = AiAssistSmartSelectActivity.f10317q4;
                AbstractC6405j.m14278f(event2, "event");
                LiveScrollWindow liveScrollWindow = aiAssistSmartSelectActivity.f10335I2;
                return Boolean.valueOf((liveScrollWindow == null || !liveScrollWindow.m5843m()) ? aiAssistSmartSelectActivity.dispatchTouchEvent(event2) : aiAssistSmartSelectActivity.onTouchEvent(event2));
            case 7:
                AiAssistSmartSelectActivity.m5583G(aiAssistSmartSelectActivity, true, null, ((Boolean) obj).booleanValue(), 2);
                return unit;
            case 8:
                RectF drawingRect = (RectF) obj;
                AiAssistSmartSelectActivity.Companion companion6 = AiAssistSmartSelectActivity.f10317q4;
                AbstractC6405j.m14278f(drawingRect, "drawingRect");
                OverlayViewController overlayViewController = aiAssistSmartSelectActivity.f10391k3;
                if (overlayViewController != null) {
                    int i13 = OverlayViewController.f12734l;
                    overlayViewController.m6148e(drawingRect, false);
                }
                return unit;
            case 9:
                TextHandlerTouchListenerCallbackContext callbackContext = (TextHandlerTouchListenerCallbackContext) obj;
                AiAssistSmartSelectActivity.Companion companion7 = AiAssistSmartSelectActivity.f10317q4;
                AbstractC6405j.m14278f(callbackContext, "callbackContext");
                SelectionHandler.m5883c(aiAssistSmartSelectActivity.m5602T(), callbackContext.f11725a, callbackContext.f11726b);
                aiAssistSmartSelectActivity.m5602T().f11632t = 4;
                aiAssistSmartSelectActivity.m5596N().f11341b = GestureState.SelectedState.f11339a;
                aiAssistSmartSelectActivity.m5603U().f11890j2 = true;
                aiAssistSmartSelectActivity.m5591I().f10821b.f10854a = 1;
                aiAssistSmartSelectActivity.m5592J().m5907f();
                return unit;
            case 10:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                AiSelectMainLayoutBinding aiSelectMainLayoutBinding = aiAssistSmartSelectActivity.f10377d3;
                if (aiSelectMainLayoutBinding != null) {
                    aiSelectMainLayoutBinding.f11950q2.setLiveScrollIndicatorMirrored(zBooleanValue);
                }
                return unit;
            default:
                Canvas canvas = (Canvas) obj;
                AiAssistSmartSelectActivity.Companion companion8 = AiAssistSmartSelectActivity.f10317q4;
                AbstractC6405j.m14278f(canvas, "canvas");
                AiSelectMainLayoutBinding aiSelectMainLayoutBinding2 = aiAssistSmartSelectActivity.f10377d3;
                if (aiSelectMainLayoutBinding2 != null) {
                    OverlayView overlayView = aiSelectMainLayoutBinding2.f11950q2;
                    overlayView.getClass();
                    overlayView.f12713c.m6119a(canvas);
                    overlayView.f12715e.m6127c(canvas);
                }
                return unit;
        }
    }
}
