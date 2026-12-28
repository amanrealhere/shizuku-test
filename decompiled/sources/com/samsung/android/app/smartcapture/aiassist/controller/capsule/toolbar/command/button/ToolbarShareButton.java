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
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.image.C2paEmbedder;
import com.samsung.android.app.smartcapture.baseutil.image.C2paProvenance;
import com.samsung.android.app.smartcapture.baseutil.kotlin.CoroutineSwitcher;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/toolbar/command/button/ToolbarShareButton;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/toolbar/command/button/BasicButton;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ToolbarShareButton extends BasicButton {

    /* JADX INFO: renamed from: b */
    public final Context f11191b;

    /* JADX INFO: renamed from: c */
    public final int f11192c = R.drawable.ai_select_share;

    /* JADX INFO: renamed from: d */
    public final int f11193d = R.string.share;

    /* JADX INFO: renamed from: e */
    public final CapsuleAction f11194e = CapsuleAction.SHARE;

    /* JADX INFO: renamed from: f */
    public final LoggerBase f11195f;

    /* JADX INFO: renamed from: g */
    public Bitmap f11196g;

    /* JADX INFO: renamed from: h */
    public boolean f11197h;

    /* JADX INFO: renamed from: i */
    public TextExtractionViewModel f11198i;

    public ToolbarShareButton(Context context) {
        this.f11191b = context;
        Logger.f13199a.getClass();
        this.f11195f = Logger.Companion.m6513b("ToolbarShareButton");
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: a */
    public final Integer mo5783a(boolean z9) {
        return Integer.valueOf(R.color.toolbar_share_capsule_background);
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: d, reason: from getter */
    public final CapsuleAction getF11194e() {
        return this.f11194e;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getF11192c() {
        return this.f11192c;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getF11193d() {
        return this.f11193d;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: h */
    public final void mo5790h() {
        Bitmap bitmapCopy;
        Context context = this.f11191b;
        ImageFileRepositoryImpl imageFileRepositoryImplM6012a = RepositoryInjector.m6012a(context);
        String strM6015c = imageFileRepositoryImplM6012a.m6015c(this.f11197h);
        TextExtractionViewModel textExtractionViewModel = this.f11198i;
        if (textExtractionViewModel == null) {
            AbstractC6405j.m14283k("textExtractionViewModel");
            throw null;
        }
        boolean z9 = textExtractionViewModel.f11889i2;
        C2paProvenance c2paProvenance = z9 ? C2paProvenance.AI_TRANSLATED : C2paProvenance.AI_SELECT;
        if (z9) {
            if (textExtractionViewModel == null) {
                AbstractC6405j.m14283k("textExtractionViewModel");
                throw null;
            }
            Bitmap bitmap = textExtractionViewModel.f11891k2;
            if (bitmap == null && (bitmap = this.f11196g) == null) {
                AbstractC6405j.m14283k("cropBitmap");
                throw null;
            }
            this.f11196g = bitmap;
        }
        Rune.f13043a.getClass();
        if (((Boolean) Rune.f13082q0.getValue()).booleanValue() && z9) {
            Bitmap bitmap2 = this.f11196g;
            if (bitmap2 == null) {
                AbstractC6405j.m14283k("cropBitmap");
                throw null;
            }
            bitmapCopy = bitmap2.copy(Bitmap.Config.ARGB_8888, false);
        } else {
            bitmapCopy = null;
        }
        if (bitmapCopy != null) {
            C2paEmbedder.m6456l(context);
        }
        CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6490b(new ToolbarShareButton$invoke$1(bitmapCopy, this, imageFileRepositoryImplM6012a, strM6015c, null)).m6492d(new ToolbarShareButton$invoke$2(this, strM6015c, c2paProvenance, null)), null, null, 15);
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
