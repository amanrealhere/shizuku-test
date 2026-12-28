package com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewModel;
import com.samsung.android.app.smartcapture.aiassist.logging.SALoggingHelper;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.CapsuleAction;
import com.samsung.android.app.smartcapture.aiassist.receiver.DeleteAfterSharingCheckboxReceiver;
import com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics.UserInteractionIAManager;
import com.samsung.android.app.smartcapture.baseutil.textextraction.OcrDataUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p099dq.C4010a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/toolbar/command/button/ToolbarTextShareButton;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/toolbar/command/button/BasicTextButton;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ToolbarTextShareButton extends BasicTextButton {

    /* JADX INFO: renamed from: b */
    public final Context f11221b;

    /* JADX INFO: renamed from: c */
    public final int f11222c = R.drawable.ai_select_share;

    /* JADX INFO: renamed from: d */
    public final int f11223d = R.string.share;

    /* JADX INFO: renamed from: e */
    public final CapsuleAction f11224e = CapsuleAction.SHARE;

    /* JADX INFO: renamed from: f */
    public TextExtractionViewModel f11225f;

    /* JADX INFO: renamed from: g */
    public TextData f11226g;

    public ToolbarTextShareButton(Context context) {
        this.f11221b = context;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: a */
    public final Integer mo5783a(boolean z9) {
        return Integer.valueOf(R.color.text_toolbar_share_capsule_background);
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: d, reason: from getter */
    public final CapsuleAction getF11211e() {
        return this.f11224e;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getF11209c() {
        return this.f11222c;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getF11210d() {
        return this.f11223d;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: h */
    public final void mo5790h() {
        String strM15727O;
        TextExtractionViewModel textExtractionViewModel = this.f11225f;
        if (textExtractionViewModel == null) {
            AbstractC6405j.m14283k("textExtractionViewModel");
            throw null;
        }
        if (textExtractionViewModel.f11890j2) {
            OcrDataUtils ocrDataUtils = OcrDataUtils.f13439a;
            TextData textData = this.f11226g;
            if (textData == null) {
                AbstractC6405j.m14283k("textData");
                throw null;
            }
            if (textExtractionViewModel == null) {
                AbstractC6405j.m14283k("textExtractionViewModel");
                throw null;
            }
            String strM5937h = textExtractionViewModel.m5937h();
            ocrDataUtils.getClass();
            strM15727O = OcrDataUtils.m6710d(textData, strM5937h);
        } else {
            TextData textData2 = this.f11226g;
            if (textData2 == null) {
                AbstractC6405j.m14283k("textData");
                throw null;
            }
            strM15727O = AbstractC7332o.m15727O(textData2.getOcrData().getBlockList(), null, null, null, new C4010a(4), 31);
        }
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", strM15727O);
        Intent intent2 = new Intent("com.android.intentresolver.action.DELETE_AFTER_SHARING");
        Context context = this.f11221b;
        intent2.setClass(context, DeleteAfterSharingCheckboxReceiver.class);
        intent2.putExtra("from", "smart_select_text_without_ocr");
        intent2.putExtra("share_text_only", true);
        Intent intentCreateChooser = Intent.createChooser(intent, null, PendingIntent.getBroadcast(context, 0, intent2, 167772160).getIntentSender());
        intentCreateChooser.setFlags(134217728);
        context.startActivity(intentCreateChooser);
        SALoggingHelper sALoggingHelper = SALoggingHelper.f11980a;
        CapsuleAction capsuleAction = CapsuleAction.SHARE;
        sALoggingHelper.getClass();
        SALoggingHelper.m5962b(capsuleAction);
        UserInteractionIAManager.f12865g.getClass();
        UserInteractionIAManager userInteractionIAManager = UserInteractionIAManager.f12866h;
        if (userInteractionIAManager != null) {
            userInteractionIAManager.m6208c("TOOLBAR");
            userInteractionIAManager.m6209d(capsuleAction.getLoggingDetail());
        }
    }
}
