package com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewModel;
import com.samsung.android.app.smartcapture.aiassist.logging.SALoggingHelper;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.CapsuleAction;
import com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics.UserInteractionIAManager;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.textextraction.OcrDataUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/toolbar/command/button/ToolbarTextCopyButton;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/toolbar/command/button/BasicTextButton;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ToolbarTextCopyButton extends BasicTextButton {

    /* JADX INFO: renamed from: b */
    public final Context f11208b;

    /* JADX INFO: renamed from: c */
    public final int f11209c = R.drawable.ai_select_copy;

    /* JADX INFO: renamed from: d */
    public final int f11210d = R.string.copy;

    /* JADX INFO: renamed from: e */
    public final CapsuleAction f11211e = CapsuleAction.COPY;

    /* JADX INFO: renamed from: f */
    public TextExtractionViewModel f11212f;

    /* JADX INFO: renamed from: g */
    public Function0 f11213g;

    /* JADX INFO: renamed from: h */
    public TextData f11214h;

    public ToolbarTextCopyButton(Context context) {
        this.f11208b = context;
        Logger.f13199a.getClass();
        Logger.Companion.m6513b("TextCopyButton");
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: a */
    public final Integer mo5783a(boolean z9) {
        return Integer.valueOf(R.color.text_toolbar_copy_capsule_background);
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: d, reason: from getter */
    public final CapsuleAction getF11172e() {
        return this.f11211e;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getF11170c() {
        return this.f11209c;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getF11171d() {
        return this.f11210d;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: h */
    public final void mo5790h() {
        TextExtractionViewModel textExtractionViewModel = this.f11212f;
        if (textExtractionViewModel == null) {
            AbstractC6405j.m14283k("textExtractionViewModel");
            throw null;
        }
        String strM5937h = textExtractionViewModel.m5937h();
        OcrDataUtils ocrDataUtils = OcrDataUtils.f13439a;
        TextData textData = this.f11214h;
        if (textData == null) {
            AbstractC6405j.m14283k("textData");
            throw null;
        }
        ocrDataUtils.getClass();
        ClipData clipDataNewPlainText = ClipData.newPlainText(null, OcrDataUtils.m6710d(textData, strM5937h));
        AbstractC6405j.m14275c(clipDataNewPlainText);
        Object systemService = this.f11208b.getSystemService("clipboard");
        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        try {
            ((ClipboardManager) systemService).setPrimaryClip(clipDataNewPlainText);
        } catch (Throwable unused) {
        }
        SALoggingHelper sALoggingHelper = SALoggingHelper.f11980a;
        CapsuleAction capsuleAction = CapsuleAction.COPY;
        sALoggingHelper.getClass();
        SALoggingHelper.m5962b(capsuleAction);
        UserInteractionIAManager.f12865g.getClass();
        UserInteractionIAManager userInteractionIAManager = UserInteractionIAManager.f12866h;
        if (userInteractionIAManager != null) {
            userInteractionIAManager.m6208c("TOOLBAR");
            userInteractionIAManager.m6209d(capsuleAction.getLoggingDetail());
        }
        Function0 function0 = this.f11213g;
        if (function0 != null) {
            function0.invoke();
        } else {
            AbstractC6405j.m14283k("finishToolbarOperationCallback");
            throw null;
        }
    }
}
