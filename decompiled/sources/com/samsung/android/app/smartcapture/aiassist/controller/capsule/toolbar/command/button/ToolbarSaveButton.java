package com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.Toast;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.ScreenAiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.state.WebDataState;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewModel;
import com.samsung.android.app.smartcapture.aiassist.logging.SALoggingHelper;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.CapsuleAction;
import com.samsung.android.app.smartcapture.aiassist.util.CommonUtil;
import com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics.UserInteractionIAManager;
import com.samsung.android.app.smartcapture.baseutil.content.SmartClipDataExtractor;
import com.samsung.android.app.smartcapture.baseutil.developermenu.ConfigurationRepository;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.image.BitmapEncoder;
import com.samsung.android.app.smartcapture.baseutil.image.C2paEmbedder;
import com.samsung.android.app.smartcapture.baseutil.image.C2paProvenance;
import com.samsung.android.app.smartcapture.baseutil.image.ImageFileManager;
import com.samsung.android.app.smartcapture.baseutil.image.ImageUtils;
import com.samsung.android.app.smartcapture.baseutil.notification.SmartSelectNotification;
import com.samsung.android.app.smartcapture.baseutil.view.CaptureUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p131ey.C4428y0;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/toolbar/command/button/ToolbarSaveButton;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/toolbar/command/button/BasicButton;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ToolbarSaveButton extends BasicButton {

    /* JADX INFO: renamed from: b */
    public final Context f11169b;

    /* JADX INFO: renamed from: c */
    public final int f11170c = R.drawable.ai_select_save;

    /* JADX INFO: renamed from: d */
    public final int f11171d = R.string.save;

    /* JADX INFO: renamed from: e */
    public final CapsuleAction f11172e = CapsuleAction.SAVE;

    /* JADX INFO: renamed from: f */
    public Bitmap f11173f;

    /* JADX INFO: renamed from: g */
    public Function0 f11174g;

    /* JADX INFO: renamed from: h */
    public boolean f11175h;

    /* JADX INFO: renamed from: i */
    public ScreenAiViewModel f11176i;

    /* JADX INFO: renamed from: j */
    public TextExtractionViewModel f11177j;

    public ToolbarSaveButton(Context context) {
        this.f11169b = context;
        ConfigurationRepository.f12930a.getClass();
        ConfigurationRepository.m6266d().m6776Q();
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: a */
    public final Integer mo5783a(boolean z9) {
        return Integer.valueOf(R.color.toolbar_save_capsule_background);
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: d, reason: from getter */
    public final CapsuleAction getF11224e() {
        return this.f11172e;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getF11228c() {
        return this.f11170c;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getF11229d() {
        return this.f11171d;
    }

    /* JADX WARN: Type inference failed for: r9v0, types: [com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.a, com.samsung.android.app.smartcapture.baseutil.image.ImageFileManager$PrepareListener] */
    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: h */
    public final void mo5790h() {
        Bitmap bitmapCopy;
        C4428y0 c4428y0;
        boolean zM6399a = FileUtils.m6399a();
        Context context = this.f11169b;
        if (zM6399a) {
            TextExtractionViewModel textExtractionViewModel = this.f11177j;
            if (textExtractionViewModel == null) {
                AbstractC6405j.m14283k("textExtractionViewModel");
                throw null;
            }
            if (textExtractionViewModel.f11889i2) {
                if (textExtractionViewModel == null) {
                    AbstractC6405j.m14283k("textExtractionViewModel");
                    throw null;
                }
                Bitmap bitmap = textExtractionViewModel.f11891k2;
                if (bitmap == null && (bitmap = this.f11173f) == null) {
                    AbstractC6405j.m14283k("cropBitmap");
                    throw null;
                }
                this.f11173f = bitmap;
            }
            Toast.makeText(context, R.string.ai_assist_image_saved_in_gallery_toast, 1).show();
            TextExtractionViewModel textExtractionViewModel2 = this.f11177j;
            if (textExtractionViewModel2 == null) {
                AbstractC6405j.m14283k("textExtractionViewModel");
                throw null;
            }
            boolean z9 = textExtractionViewModel2.f11889i2;
            ?? r11 = new ImageFileManager.PrepareListener() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.a
                @Override // com.samsung.android.app.smartcapture.baseutil.image.ImageFileManager.PrepareListener
                /* JADX INFO: renamed from: g */
                public final void mo388g(BitmapEncoder.Result result, String str, Bitmap bitmap2) {
                    ToolbarSaveButton toolbarSaveButton = this.f11230a;
                    Context context2 = toolbarSaveButton.f11169b;
                    new SmartSelectNotification(context2).m6554d(bitmap2, ImageUtils.m6478o(context2) ? "image/png" : "image/jpeg", str);
                    CaptureUtils.m6722g(context2, str, true);
                    C6237f c6237f = AbstractC0899k0.f3948a;
                    AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(ExecutorC6236e.f27668c), null, null, new ToolbarSaveButton$classifyAndSaveScreenshot$1(toolbarSaveButton, str, null), 3);
                }
            };
            ScreenAiViewModel screenAiViewModel = this.f11176i;
            WebDataState webDataState = (screenAiViewModel == null || (c4428y0 = screenAiViewModel.f10557X) == null) ? null : (WebDataState) c4428y0.f21943a.getValue();
            SmartClipDataExtractor.WebData webData = webDataState instanceof WebDataState.Success ? ((WebDataState.Success) webDataState).f11833a : null;
            Rune.f13043a.getClass();
            if (((Boolean) Rune.f13082q0.getValue()).booleanValue() && z9) {
                Bitmap bitmap2 = this.f11173f;
                if (bitmap2 == null) {
                    AbstractC6405j.m14283k("cropBitmap");
                    throw null;
                }
                bitmapCopy = bitmap2.copy(Bitmap.Config.ARGB_8888, false);
            } else {
                bitmapCopy = null;
            }
            C2paProvenance c2paProvenance = z9 ? C2paProvenance.AI_TRANSLATED : C2paProvenance.AI_SELECT;
            if (bitmapCopy != null) {
                C2paEmbedder.m6456l(context);
                AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC0899k0.f3948a), null, null, new ToolbarSaveButton$invoke$1(this, bitmapCopy, r11, webData, c2paProvenance, null), 3);
            } else {
                Bitmap bitmap3 = this.f11173f;
                if (bitmap3 == null) {
                    AbstractC6405j.m14283k("cropBitmap");
                    throw null;
                }
                CommonUtil commonUtil = CommonUtil.f12429a;
                boolean z11 = this.f11175h;
                commonUtil.getClass();
                CommonUtil.m6085f(this.f11169b, bitmap3, r11, z11, webData, c2paProvenance);
            }
        } else {
            Toast.makeText(context, R.string.not_enough_storage, 1).show();
        }
        SALoggingHelper sALoggingHelper = SALoggingHelper.f11980a;
        CapsuleAction capsuleAction = CapsuleAction.SAVE;
        sALoggingHelper.getClass();
        SALoggingHelper.m5962b(capsuleAction);
        UserInteractionIAManager.f12865g.getClass();
        UserInteractionIAManager userInteractionIAManager = UserInteractionIAManager.f12866h;
        if (userInteractionIAManager != null) {
            userInteractionIAManager.m6208c("TOOLBAR");
            userInteractionIAManager.m6209d(capsuleAction.getLoggingDetail());
        }
        Function0 function0 = this.f11174g;
        if (function0 != null) {
            function0.invoke();
        } else {
            AbstractC6405j.m14283k("finishToolbarOperationCallback");
            throw null;
        }
    }
}
