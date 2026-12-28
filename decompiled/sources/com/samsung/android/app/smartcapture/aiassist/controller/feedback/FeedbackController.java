package com.samsung.android.app.smartcapture.aiassist.controller.feedback;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.samsung.android.aicraft.support.IaStatus;
import com.samsung.android.aicraft.support.IntelligentAnalyticsHelper;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.feedback.FeedbackController;
import com.samsung.android.app.smartcapture.aiassist.logging.AiCraftLoggingManager;
import com.samsung.android.app.smartcapture.aiassist.logging.PathData;
import com.samsung.android.app.smartcapture.aiassist.logging.aicraft.AiCraftLogger;
import com.samsung.android.app.smartcapture.aiassist.p061vi.TouchTracker;
import com.samsung.android.app.smartcapture.aiassist.p061vi.util.DimensionUtilsKt;
import com.samsung.android.app.smartcapture.aiassist.util.FocusStrokeUtil;
import com.samsung.android.app.smartcapture.baseutil.feature.FeatureUtils;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.view.CaptureUtils;
import com.samsung.android.sdk.command.CommandContract;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p552xg.C12028e;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/feedback/FeedbackController;", "", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class FeedbackController {

    /* JADX INFO: renamed from: f */
    public static final float f11318f;

    /* JADX INFO: renamed from: a */
    public final LinearLayout f11319a;

    /* JADX INFO: renamed from: b */
    public final C12028e f11320b;

    /* JADX INFO: renamed from: c */
    public final WeakReference f11321c;

    /* JADX INFO: renamed from: d */
    public final AiCraftLoggingManager f11322d;

    /* JADX INFO: renamed from: e */
    public final TouchTracker f11323e;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/feedback/FeedbackController$Companion;", "", "<init>", "()V", "positionYOffset", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
        f11318f = DimensionUtilsKt.m6136a(20.0f);
    }

    public FeedbackController(Context context, LinearLayout linearLayout, C12028e c12028e) {
        this.f11319a = linearLayout;
        this.f11320b = c12028e;
        this.f11321c = new WeakReference(context);
        AiCraftLoggingManager.f11962c.getClass();
        this.f11322d = AiCraftLoggingManager.Companion.m5959a(context);
        this.f11323e = new TouchTracker(context);
        LinearLayout linearLayout2 = (LinearLayout) linearLayout.findViewById(R.id.feedback_button_positive);
        LinearLayout linearLayout3 = (LinearLayout) linearLayout.findViewById(R.id.feedback_button_negative);
        FocusStrokeUtil focusStrokeUtil = FocusStrokeUtil.f12431a;
        AbstractC6405j.m14275c(linearLayout2);
        focusStrokeUtil.getClass();
        final int i11 = 0;
        FocusStrokeUtil.m6087a(linearLayout2, false);
        linearLayout2.setOnTouchListener(new View.OnTouchListener(this) { // from class: kh.a

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ FeedbackController f28069b;

            {
                this.f28069b = this;
            }

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                switch (i11) {
                    case 0:
                        FeedbackController feedbackController = this.f28069b;
                        TouchTracker touchTracker = feedbackController.f11323e;
                        AbstractC6405j.m14275c(motionEvent);
                        touchTracker.m6118a(motionEvent);
                        int action = motionEvent.getAction();
                        if (action == 0) {
                            view.setPressed(true);
                        } else if (action == 1) {
                            view.setPressed(false);
                            feedbackController.m5820a(true);
                        }
                        break;
                    default:
                        FeedbackController feedbackController2 = this.f28069b;
                        TouchTracker touchTracker2 = feedbackController2.f11323e;
                        AbstractC6405j.m14275c(motionEvent);
                        touchTracker2.m6118a(motionEvent);
                        int action2 = motionEvent.getAction();
                        if (action2 == 0) {
                            view.setPressed(true);
                        } else if (action2 == 1) {
                            view.setPressed(false);
                            feedbackController2.m5820a(false);
                        }
                        break;
                }
                return true;
            }
        });
        AbstractC6405j.m14275c(linearLayout3);
        FocusStrokeUtil.m6087a(linearLayout3, false);
        final int i12 = 1;
        linearLayout3.setOnTouchListener(new View.OnTouchListener(this) { // from class: kh.a

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ FeedbackController f28069b;

            {
                this.f28069b = this;
            }

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                switch (i12) {
                    case 0:
                        FeedbackController feedbackController = this.f28069b;
                        TouchTracker touchTracker = feedbackController.f11323e;
                        AbstractC6405j.m14275c(motionEvent);
                        touchTracker.m6118a(motionEvent);
                        int action = motionEvent.getAction();
                        if (action == 0) {
                            view.setPressed(true);
                        } else if (action == 1) {
                            view.setPressed(false);
                            feedbackController.m5820a(true);
                        }
                        break;
                    default:
                        FeedbackController feedbackController2 = this.f28069b;
                        TouchTracker touchTracker2 = feedbackController2.f11323e;
                        AbstractC6405j.m14275c(motionEvent);
                        touchTracker2.m6118a(motionEvent);
                        int action2 = motionEvent.getAction();
                        if (action2 == 0) {
                            view.setPressed(true);
                        } else if (action2 == 1) {
                            view.setPressed(false);
                            feedbackController2.m5820a(false);
                        }
                        break;
                }
                return true;
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m5820a(boolean z9) {
        this.f11320b.invoke();
        if (FeatureUtils.m6378b()) {
            return;
        }
        AiCraftLoggingManager aiCraftLoggingManager = this.f11322d;
        boolean zM5957a = aiCraftLoggingManager.m5957a();
        AiCraftLogger aiCraftLogger = aiCraftLoggingManager.f11965b;
        if (zM5957a) {
            IaStatus status = aiCraftLogger.f11987b.getStatus();
            IaStatus iaStatus = IaStatus.UNAVAILABLE;
            if (status == iaStatus) {
                aiCraftLogger.f11986a.mo6511c("AiCraftLogger", "putFeedBackType - Unavailable");
            } else {
                aiCraftLogger.f11988c.putLog("feedback_type", z9 ? "positive" : "negative");
            }
            ArrayList<PathData> pathArray = this.f11323e.f12530c;
            AbstractC6405j.m14278f(pathArray, "pathArray");
            LoggerBase loggerBase = aiCraftLogger.f11986a;
            if (aiCraftLogger.f11987b.getStatus() == iaStatus) {
                loggerBase.mo6511c("AiCraftLogger", "putFeedbackPathArray - Unavailable");
            } else {
                JSONArray jSONArray = new JSONArray();
                try {
                    for (PathData pathData : pathArray) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("x", Float.valueOf(pathData.f11976a));
                        jSONObject.put("y", Float.valueOf(pathData.f11977b));
                        jSONObject.put(CommandContract.KEY_ACTION, pathData.f11978c);
                        jSONObject.put("event_time", pathData.f11979d);
                        jSONArray.put(jSONObject);
                    }
                } catch (JSONException e2) {
                    loggerBase.mo6510b("AiCraftLogger", "Generating putFeedbackPathArray result json failed : " + e2);
                }
                aiCraftLogger.f11988c.putLog("feedback_path", jSONArray.toString());
            }
            Bitmap bitmapM6720e = CaptureUtils.m6720e((Context) this.f11321c.get());
            AbstractC6405j.m14277e(bitmapM6720e, "captureScreen(...)");
            LoggerBase loggerBase2 = aiCraftLogger.f11986a;
            IaStatus status2 = aiCraftLogger.f11987b.getStatus();
            IaStatus iaStatus2 = IaStatus.UNAVAILABLE;
            if (status2 == iaStatus2) {
                loggerBase2.mo6511c("AiCraftLogger", "putFinalImage - Unavailable");
            } else {
                aiCraftLogger.f11988c.putBitmap("final_image", bitmapM6720e);
            }
            IntelligentAnalyticsHelper intelligentAnalyticsHelper = aiCraftLogger.f11987b;
            if (intelligentAnalyticsHelper.getStatus() == iaStatus2) {
                aiCraftLogger.f11986a.mo6511c("AiCraftLogger", "send - Unavailable");
            } else {
                intelligentAnalyticsHelper.sendUnstableToProvider(aiCraftLogger.f11988c.build());
            }
        }
    }
}
