package com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button;

import android.content.Context;
import android.graphics.Bitmap;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewModel;
import com.samsung.android.app.smartcapture.aiassist.logging.SALoggingHelper;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.CapsuleAction;
import com.samsung.android.app.smartcapture.aiassist.repository.RepositoryInjector;
import com.samsung.android.app.smartcapture.aiassist.repository.image.ImageFileRepositoryImpl;
import com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics.UserInteractionIAManager;
import com.samsung.android.app.smartcapture.baseutil.image.C2paEmbedder;
import com.samsung.android.app.smartcapture.baseutil.image.C2paProvenance;
import com.samsung.android.app.smartcapture.baseutil.kotlin.CoroutineSwitcher;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/toolbar/command/button/ToolbarCopyButton;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/toolbar/command/button/BasicButton;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ToolbarCopyButton extends BasicButton {

    /* JADX INFO: renamed from: b */
    public final Context f11119b;

    /* JADX INFO: renamed from: c */
    public final int f11120c = R.drawable.ai_select_copy;

    /* JADX INFO: renamed from: d */
    public final int f11121d = R.string.copy;

    /* JADX INFO: renamed from: e */
    public final CapsuleAction f11122e = CapsuleAction.COPY;

    /* JADX INFO: renamed from: f */
    public Bitmap f11123f;

    /* JADX INFO: renamed from: g */
    public Function0 f11124g;

    /* JADX INFO: renamed from: h */
    public boolean f11125h;

    /* JADX INFO: renamed from: i */
    public TextExtractionViewModel f11126i;

    public ToolbarCopyButton(Context context) {
        this.f11119b = context;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: a */
    public final Integer mo5783a(boolean z9) {
        return Integer.valueOf(R.color.toolbar_copy_capsule_background);
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: d, reason: from getter */
    public final CapsuleAction getF11122e() {
        return this.f11122e;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getF11120c() {
        return this.f11120c;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getF11121d() {
        return this.f11121d;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: h */
    public final void mo5790h() {
        Context context = this.f11119b;
        ImageFileRepositoryImpl imageFileRepositoryImplM6012a = RepositoryInjector.m6012a(context);
        String strM6015c = imageFileRepositoryImplM6012a.m6015c(this.f11125h);
        TextExtractionViewModel textExtractionViewModel = this.f11126i;
        if (textExtractionViewModel == null) {
            AbstractC6405j.m14283k("textExtractionViewModel");
            throw null;
        }
        boolean z9 = textExtractionViewModel.f11889i2;
        if (z9) {
            if (textExtractionViewModel == null) {
                AbstractC6405j.m14283k("textExtractionViewModel");
                throw null;
            }
            Bitmap bitmap = textExtractionViewModel.f11891k2;
            if (bitmap == null && (bitmap = this.f11123f) == null) {
                AbstractC6405j.m14283k("cropBitmap");
                throw null;
            }
            this.f11123f = bitmap;
        }
        if (textExtractionViewModel == null) {
            AbstractC6405j.m14283k("textExtractionViewModel");
            throw null;
        }
        C2paProvenance c2paProvenance = z9 ? C2paProvenance.AI_TRANSLATED : C2paProvenance.AI_SELECT;
        C2paEmbedder.m6456l(context);
        CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6490b(new ToolbarCopyButton$invoke$1(imageFileRepositoryImplM6012a, this, strM6015c, c2paProvenance, null)).m6492d(new ToolbarCopyButton$invoke$2(this, strM6015c, null)), null, null, 15);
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
        Function0 function0 = this.f11124g;
        if (function0 != null) {
            function0.invoke();
        } else {
            AbstractC6405j.m14283k("finishToolbarOperationCallback");
            throw null;
        }
    }
}
