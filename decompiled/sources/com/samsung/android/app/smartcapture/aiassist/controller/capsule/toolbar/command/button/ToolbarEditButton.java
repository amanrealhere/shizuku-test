package com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewModel;
import com.samsung.android.app.smartcapture.aiassist.logging.SALoggingHelper;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.CapsuleAction;
import com.samsung.android.app.smartcapture.aiassist.repository.RepositoryInjector;
import com.samsung.android.app.smartcapture.aiassist.repository.image.ImageFileRepositoryImpl;
import com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics.UserInteractionIAManager;
import com.samsung.android.app.smartcapture.baseutil.kotlin.CoroutineSwitcher;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/toolbar/command/button/ToolbarEditButton;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/toolbar/command/button/BasicButton;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ToolbarEditButton extends BasicButton {

    /* JADX INFO: renamed from: b */
    public final Context f11133b;

    /* JADX INFO: renamed from: c */
    public final int f11134c = R.drawable.ai_select_toolbar_edit_icon;

    /* JADX INFO: renamed from: d */
    public final int f11135d = R.string.preview_edit;

    /* JADX INFO: renamed from: e */
    public final CapsuleAction f11136e = CapsuleAction.EDIT;

    /* JADX INFO: renamed from: f */
    public final boolean f11137f = true;

    /* JADX INFO: renamed from: g */
    public final LoggerBase f11138g;

    /* JADX INFO: renamed from: h */
    public Bitmap f11139h;

    /* JADX INFO: renamed from: i */
    public RectF f11140i;

    /* JADX INFO: renamed from: j */
    public Function0 f11141j;

    /* JADX INFO: renamed from: k */
    public TextExtractionViewModel f11142k;

    public ToolbarEditButton(Context context) {
        this.f11133b = context;
        Logger.f13199a.getClass();
        this.f11138g = Logger.Companion.m6513b("EditButton");
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: a */
    public final Integer mo5783a(boolean z9) {
        return Integer.valueOf(R.color.toolbar_edit_capsule_background);
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: d, reason: from getter */
    public final CapsuleAction getF11136e() {
        return this.f11136e;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getF11137f() {
        return this.f11137f;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getF11134c() {
        return this.f11134c;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getF11135d() {
        return this.f11135d;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: h */
    public final void mo5790h() {
        ImageFileRepositoryImpl imageFileRepositoryImplM6012a = RepositoryInjector.m6012a(this.f11133b);
        String strM6015c = imageFileRepositoryImplM6012a.m6015c(false);
        TextExtractionViewModel textExtractionViewModel = this.f11142k;
        if (textExtractionViewModel == null) {
            AbstractC6405j.m14283k("textExtractionViewModel");
            throw null;
        }
        if (textExtractionViewModel.f11889i2) {
            Bitmap bitmap = textExtractionViewModel.f11891k2;
            if (bitmap == null && (bitmap = this.f11139h) == null) {
                AbstractC6405j.m14283k("targetBitmap");
                throw null;
            }
            this.f11139h = bitmap;
        }
        CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6490b(new ToolbarEditButton$invoke$1(imageFileRepositoryImplM6012a, this, strM6015c, null)).m6492d(new ToolbarEditButton$invoke$2(this, strM6015c, null)), null, null, 15);
        SALoggingHelper sALoggingHelper = SALoggingHelper.f11980a;
        CapsuleAction capsuleAction = CapsuleAction.EDIT;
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
