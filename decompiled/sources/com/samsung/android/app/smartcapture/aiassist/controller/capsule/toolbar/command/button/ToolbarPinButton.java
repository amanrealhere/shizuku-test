package com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewModel;
import com.samsung.android.app.smartcapture.aiassist.logging.SALoggingHelper;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.CapsuleAction;
import com.samsung.android.app.smartcapture.aiassist.repository.RepositoryInjector;
import com.samsung.android.app.smartcapture.aiassist.repository.image.ImageFileRepositoryImpl;
import com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics.UserInteractionIAManager;
import com.samsung.android.app.smartcapture.baseutil.content.SmartClipDataExtractor;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.image.ImageUtils;
import com.samsung.android.app.smartcapture.baseutil.kotlin.CoroutineSwitcher;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.view.CaptureUtils;
import com.samsung.android.app.smartcapture.baseutil.view.NavigationBarUtils;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/toolbar/command/button/ToolbarPinButton;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/toolbar/command/button/BasicButton;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ToolbarPinButton extends BasicButton {

    /* JADX INFO: renamed from: b */
    public final Context f11149b;

    /* JADX INFO: renamed from: c */
    public final int f11150c = R.drawable.ai_select_pin;

    /* JADX INFO: renamed from: d */
    public final int f11151d = R.string.preview_pin;

    /* JADX INFO: renamed from: e */
    public final CapsuleAction f11152e = CapsuleAction.PIN;

    /* JADX INFO: renamed from: f */
    public final int f11153f = R.string.toolbar_menu_pin;

    /* JADX INFO: renamed from: g */
    public RectF f11154g;

    /* JADX INFO: renamed from: h */
    public boolean f11155h;

    /* JADX INFO: renamed from: i */
    public Bitmap f11156i;

    /* JADX INFO: renamed from: j */
    public Rect f11157j;

    /* JADX INFO: renamed from: k */
    public Function0 f11158k;

    /* JADX INFO: renamed from: l */
    public final LoggerBase f11159l;

    /* JADX INFO: renamed from: m */
    public TextExtractionViewModel f11160m;

    /* JADX INFO: renamed from: n */
    public SmartClipDataExtractor.WebData f11161n;

    public ToolbarPinButton(Context context) {
        this.f11149b = context;
        Logger.f13199a.getClass();
        this.f11159l = Logger.Companion.m6513b("PinButton");
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: a */
    public final Integer mo5783a(boolean z9) {
        return Integer.valueOf(z9 ? R.color.text_toolbar_pin_capsule_background : R.color.toolbar_pin_capsule_background);
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: c */
    public final Integer mo5785c() {
        return Integer.valueOf(this.f11153f);
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: d, reason: from getter */
    public final CapsuleAction getF11152e() {
        return this.f11152e;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getF11150c() {
        return this.f11150c;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getF11151d() {
        return this.f11151d;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00da  */
    /* JADX WARN: Code duplicated, block: B:27:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:28:0x00f0  */
    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: h */
    public final void mo5790h() {
        float fHeight;
        float f11;
        Rect rectM19436b = AbstractC10177l0.m19436b(m5793i());
        Context context = this.f11149b;
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.pin_ui_floating_mini_size) - (resources.getDimensionPixelSize(R.dimen.pin_ui_thumbnail_frame_padding) * 2);
        float integer = resources.getInteger(R.integer.pin_resize_scale_rate) / 100.0f;
        if (DeviceUtils.m6342u(context).y * 0.85f < rectM19436b.height()) {
            integer = resources.getInteger(R.integer.pin_resize_scale_rate_big_height) / 100.0f;
        }
        float f12 = dimensionPixelSize;
        if (rectM19436b.width() * integer < f12 || rectM19436b.height() * integer < f12) {
            Point pointM6342u = DeviceUtils.m6342u(context);
            if (rectM19436b.width() > pointM6342u.x || rectM19436b.height() > pointM6342u.y) {
                int i11 = pointM6342u.x;
                pointM6342u.x = pointM6342u.y;
                pointM6342u.y = i11;
            }
            int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.pin_ui_floating_right_margin);
            int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.pin_ui_floating_top_margin);
            int dimensionPixelSize4 = resources.getDimensionPixelSize(R.dimen.pin_ui_floating_menu_container_height);
            int iM6735a = NavigationBarUtils.m6735a(context);
            pointM6342u.x -= dimensionPixelSize2 * 2;
            pointM6342u.y -= ((dimensionPixelSize4 * 2) + dimensionPixelSize3) + iM6735a;
            float fWidth = f12 / (rectM19436b.width() < rectM19436b.height() ? rectM19436b.width() : rectM19436b.height());
            if (rectM19436b.width() > rectM19436b.height()) {
                float fWidth2 = rectM19436b.width() * fWidth;
                float f13 = pointM6342u.x;
                if (fWidth2 > f13) {
                    integer = (f13 / (rectM19436b.width() * fWidth)) * fWidth;
                } else {
                    fHeight = rectM19436b.height() * fWidth;
                    f11 = pointM6342u.y;
                    if (fHeight > f11) {
                        integer = (f11 / (rectM19436b.height() * fWidth)) * fWidth;
                    } else {
                        integer = fWidth;
                    }
                }
            } else {
                fHeight = rectM19436b.height() * fWidth;
                f11 = pointM6342u.y;
                if (fHeight > f11) {
                    integer = (f11 / (rectM19436b.height() * fWidth)) * fWidth;
                } else {
                    integer = fWidth;
                }
            }
        }
        ImageFileRepositoryImpl imageFileRepositoryImplM6012a = RepositoryInjector.m6012a(context);
        boolean z9 = this.f11155h;
        Context context2 = imageFileRepositoryImplM6012a.f12158a;
        String strM6280E = DeviceUtils.m6280E(context2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = (ImageUtils.m6478o(context2) || z9) ? "png" : "jpg";
        String strM6726k = CaptureUtils.m6726k(context2);
        String strM6413o = FileUtils.m6413o(jCurrentTimeMillis, strM6280E, str);
        StringBuilder sbM170v = AbstractC0073a.m170v(strM6726k);
        sbM170v.append(File.separator);
        sbM170v.append(strM6413o);
        String string = sbM170v.toString();
        AbstractC6405j.m14277e(string, "createFilePathNameUnderFilesDir(...)");
        TextExtractionViewModel textExtractionViewModel = this.f11160m;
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
            if (bitmap == null && (bitmap = this.f11156i) == null) {
                AbstractC6405j.m14283k("targetBitmap");
                throw null;
            }
            this.f11156i = bitmap;
        }
        CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6490b(new ToolbarPinButton$invoke$1(imageFileRepositoryImplM6012a, this, string, null)).m6492d(new ToolbarPinButton$invoke$2(this, string, integer, null)), null, null, 15);
        SALoggingHelper sALoggingHelper = SALoggingHelper.f11980a;
        CapsuleAction capsuleAction = CapsuleAction.PIN;
        sALoggingHelper.getClass();
        SALoggingHelper.m5962b(capsuleAction);
        UserInteractionIAManager.f12865g.getClass();
        UserInteractionIAManager userInteractionIAManager = UserInteractionIAManager.f12866h;
        if (userInteractionIAManager != null) {
            userInteractionIAManager.m6208c("TOOLBAR");
            userInteractionIAManager.m6209d(capsuleAction.getLoggingDetail());
        }
    }

    /* JADX INFO: renamed from: i */
    public final RectF m5793i() {
        RectF rectF = this.f11154g;
        if (rectF != null) {
            return rectF;
        }
        AbstractC6405j.m14283k(ImageConst.KEY_BOUNDARY_RECT);
        throw null;
    }

    /* JADX INFO: renamed from: j */
    public final void m5794j(Bitmap targetBitmap, boolean z9, RectF boundaryRect, RectF rectF, Function0 function0, TextExtractionViewModel textExtractionViewModel, SmartClipDataExtractor.WebData webData) {
        AbstractC6405j.m14278f(targetBitmap, "targetBitmap");
        AbstractC6405j.m14278f(boundaryRect, "boundaryRect");
        this.f11102a = true;
        this.f11154g = boundaryRect;
        this.f11155h = z9;
        this.f11156i = targetBitmap;
        this.f11157j = AbstractC10177l0.m19436b(rectF);
        this.f11158k = function0;
        this.f11160m = textExtractionViewModel;
        this.f11161n = webData;
    }
}
