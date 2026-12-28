package com.samsung.android.aidrawing.settings;

import af.ViewTreeObserverOnScrollChangedListenerC0243a;
import android.app.AlertDialog;
import android.content.Intent;
import com.samsung.android.aidrawing.base.p054sa.AiDrawingSamsungAnalyticsUtils;
import com.samsung.android.aidrawing.base.p054sa.Event;
import com.samsung.android.aidrawing.base.p054sa.SaEvent;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.common.utils.DeviceUtils;
import com.samsung.android.aidrawing.databinding.AiDrawingFtuDialogBinding;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p012ab.ViewOnTouchListenerC0203o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/settings/AiDrawingFtuDialog;", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AiDrawingFtuDialog {

    /* JADX INFO: renamed from: a */
    public final AiDrawingFtuDialogActivity f9455a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f9456b;

    /* JADX INFO: renamed from: c */
    public AlertDialog f9457c;

    /* JADX INFO: renamed from: d */
    public AiDrawingFtuDialogBinding f9458d;

    /* JADX INFO: renamed from: e */
    public final ViewOnTouchListenerC0203o f9459e;

    /* JADX INFO: renamed from: f */
    public final ViewTreeObserverOnScrollChangedListenerC0243a f9460f;

    public AiDrawingFtuDialog(AiDrawingFtuDialogActivity aiDrawingFtuDialogActivity) {
        this.f9455a = aiDrawingFtuDialogActivity;
        Logger.f8663a.getClass();
        this.f9456b = Logger.Companion.m4849a("AiDrawingFtuDialog");
        this.f9459e = new ViewOnTouchListenerC0203o(1, this);
        this.f9460f = new ViewTreeObserverOnScrollChangedListenerC0243a(0, this);
    }

    /* JADX INFO: renamed from: a */
    public final String m5026a() {
        DeviceUtils.f8709a.getClass();
        boolean zEqualsIgnoreCase = "KOREA".equalsIgnoreCase(DeviceUtils.f8710b);
        AiDrawingFtuDialogActivity aiDrawingFtuDialogActivity = this.f9455a;
        if (zEqualsIgnoreCase) {
            String string = aiDrawingFtuDialogActivity.getString(R.string.ai_drawing_continue);
            AbstractC6405j.m14275c(string);
            return string;
        }
        String string2 = aiDrawingFtuDialogActivity.getString(R.string.ok);
        AbstractC6405j.m14275c(string2);
        return string2;
    }

    /* JADX INFO: renamed from: b */
    public final void m5027b() {
        AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
        Event.f8423a.getClass();
        SaEvent saEvent = Event.f8420R;
        AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4791a(AiDrawingSamsungAnalyticsUtils.f8402c, saEvent.f8449a, saEvent.f8450b));
        AiDrawingFtuDialogActivity aiDrawingFtuDialogActivity = this.f9455a;
        new AiDrawingSettingsProvider(aiDrawingFtuDialogActivity).m5038d(true);
        AiDrawingSettingsProvider aiDrawingSettingsProvider = new AiDrawingSettingsProvider(aiDrawingFtuDialogActivity);
        aiDrawingSettingsProvider.m5038d(true);
        aiDrawingSettingsProvider.f9482c.edit().putBoolean("PREF_KEY_NEED_FTU_DIALOG", false).apply();
        Intent intent = aiDrawingFtuDialogActivity.getIntent();
        if (intent != null ? intent.getBooleanExtra("launchDrawingPanel", false) : false) {
            Intent intent2 = new Intent();
            intent2.setPackage("com.samsung.android.app.smartcapture");
            intent2.addCategory("android.intent.category.DEFAULT");
            intent2.setAction("com.samsung.android.drawing.START_DRAWING_PANEL");
            intent2.setFlags(268468224);
            FlowFactory.f8474a.getClass();
            String str = (String) FlowFactory.f8475b.f8632Q.f8585F.f21943a.getValue();
            intent2.putExtra("drawingMode", str);
            this.f9456b.m4853d(AbstractC2834b.m8492i("Start Panel from FTU. drawingMode=", str), new Object[0]);
            aiDrawingFtuDialogActivity.startActivity(intent2);
        }
    }
}
