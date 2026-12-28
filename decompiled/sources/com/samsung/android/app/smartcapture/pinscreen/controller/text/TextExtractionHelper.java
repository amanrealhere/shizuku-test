package com.samsung.android.app.smartcapture.pinscreen.controller.text;

import af.C0254l;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.room.C0624a0;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.FeatureUtils;
import com.samsung.android.app.smartcapture.baseutil.file.MediaUtils;
import com.samsung.android.app.smartcapture.baseutil.view.ListSeparatorUtil;
import com.samsung.android.app.smartcapture.baseutil.view.ViewHelper;
import com.samsung.android.app.smartcapture.pinscreen.model.PinData;
import com.samsung.android.app.smartcapture.pinscreen.util.PinLogger;
import com.samsung.android.app.smartcapture.pinscreen.util.PinLoggerImpl;
import com.samsung.android.app.smartcapture.pinscreen.util.PinScreenSamsungAnalyticsUtil;
import com.samsung.android.app.smartcapture.pinscreen.util.PinScreenUtils;
import com.samsung.android.app.smartcapture.pinscreen.view.ThumbnailView;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiFeature;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiSubFeature;
import com.samsung.android.app.smartcapture.toolbar.view.textextraction.FloatingWindowTextExtractionCustomView;
import com.samsung.android.sdk.scs.p071ai.translation.C3058g;
import fj.C4744b;
import java.io.File;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.AbstractC0878d0;
import p021ay.C0915p1;
import p174gj.RunnableC5137a;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/controller/text/TextExtractionHelper;", "", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TextExtractionHelper {

    /* JADX INFO: renamed from: a */
    public final Context f13717a;

    /* JADX INFO: renamed from: b */
    public final PinData f13718b;

    /* JADX INFO: renamed from: c */
    public final ThumbnailView f13719c;

    /* JADX INFO: renamed from: d */
    public final C4744b f13720d;

    /* JADX INFO: renamed from: e */
    public final C0624a0 f13721e;

    /* JADX INFO: renamed from: f */
    public final PinLoggerImpl f13722f;

    /* JADX INFO: renamed from: g */
    public final ImageView f13723g;

    /* JADX INFO: renamed from: h */
    public final View f13724h;

    /* JADX INFO: renamed from: i */
    public final Handler f13725i;

    /* JADX INFO: renamed from: j */
    public boolean f13726j;

    /* JADX INFO: renamed from: k */
    public Rect f13727k;

    /* JADX INFO: renamed from: l */
    public final FloatingWindowTextExtractionDelegate f13728l;

    /* JADX INFO: renamed from: m */
    public FloatingWindowTextExtraction f13729m;

    /* JADX INFO: renamed from: n */
    public final View f13730n;

    /* JADX INFO: renamed from: o */
    public boolean f13731o;

    /* JADX INFO: renamed from: p */
    public boolean f13732p;

    /* JADX INFO: renamed from: q */
    public boolean f13733q;

    /* JADX INFO: renamed from: r */
    public boolean f13734r;

    /* JADX INFO: renamed from: s */
    public boolean f13735s;

    /* JADX INFO: renamed from: t */
    public TextData f13736t;

    /* JADX INFO: renamed from: u */
    public boolean f13737u;

    public TextExtractionHelper(Context context, PinData pinData, ThumbnailView thumbnailView, C4744b c4744b, C0624a0 c0624a0) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(thumbnailView, "thumbnailView");
        this.f13717a = context;
        this.f13718b = pinData;
        this.f13719c = thumbnailView;
        this.f13720d = c4744b;
        this.f13721e = c0624a0;
        PinLogger.f13827a.getClass();
        PinLoggerImpl pinLoggerImplM6994a = PinLogger.Companion.m6994a("TextExtractionHelper");
        this.f13722f = pinLoggerImplM6994a;
        this.f13723g = (ImageView) thumbnailView.findViewById(R.id.vision_text_icon);
        this.f13724h = thumbnailView.findViewById(R.id.floating_menu_container);
        this.f13725i = new Handler(Looper.getMainLooper());
        this.f13726j = DeviceUtils.m6321j0(context);
        View viewFindViewById = thumbnailView.findViewById(R.id.vision_text_button);
        AbstractC6405j.m14277e(viewFindViewById, "findViewById(...)");
        this.f13730n = viewFindViewById;
        if (pinData.f13773f) {
            pinLoggerImplM6994a.mo6511c("Cannot start TextExtraction. Floating view have Gif", new Object[0]);
            return;
        }
        if (!FeatureUtils.m6381e(context)) {
            pinLoggerImplM6994a.mo6511c("TextExtraction is not supported", new Object[0]);
            return;
        }
        final FloatingWindowTextExtractionDelegate floatingWindowTextExtractionDelegate = new FloatingWindowTextExtractionDelegate(context, pinData.f13768a);
        this.f13728l = floatingWindowTextExtractionDelegate;
        TextExtractionHelper$executeTextExtractionAsyncTask$1 textExtractionHelper$executeTextExtractionAsyncTask$1 = new TextExtractionHelper$executeTextExtractionAsyncTask$1(this);
        floatingWindowTextExtractionDelegate.f13680b.mo6511c("start FullExtraction", new Object[0]);
        C0915p1 c0915p1M2345C = AbstractC0878d0.m2345C(floatingWindowTextExtractionDelegate.f13681c, null, null, new FloatingWindowTextExtractionDelegate$extract$1(floatingWindowTextExtractionDelegate, new ScreenAiOption(ScreenAiFeature.TEXT_EXTRACTION, ScreenAiSubFeature.MULTILINGUAL, true), new ScreenAiOption(ScreenAiFeature.NAMED_TEXT_EXTRACTION), new ScreenAiOption(ScreenAiFeature.BARCODE_DETECTION, ScreenAiSubFeature.DEFAULT, true), textExtractionHelper$executeTextExtractionAsyncTask$1, null), 3);
        c0915p1M2345C.mo2405J(new Function1() { // from class: com.samsung.android.app.smartcapture.pinscreen.controller.text.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                FloatingWindowTextExtractionDelegate floatingWindowTextExtractionDelegate2 = floatingWindowTextExtractionDelegate;
                AbstractC0878d0.m2345C(floatingWindowTextExtractionDelegate2.f13681c, null, null, new FloatingWindowTextExtractionDelegate$releaseScreenAnalysis$1(floatingWindowTextExtractionDelegate2, null), 3);
                Bitmap bitmap = floatingWindowTextExtractionDelegate2.f13684f;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                return Unit.f28134a;
            }
        });
        floatingWindowTextExtractionDelegate.f13682d = c0915p1M2345C;
        m6981a();
    }

    /* JADX INFO: renamed from: a */
    public final void m6981a() {
        boolean z9 = this.f13734r;
        Context context = this.f13717a;
        String string = z9 ? context.getResources().getString(R.string.acc_opt_selected) : context.getResources().getString(R.string.acc_opt_not_selected);
        AbstractC6405j.m14275c(string);
        String strM6734a = ListSeparatorUtil.m6734a(ListSeparatorUtil.f13462a);
        String str = context.getString(R.string.vision_text_extract_text) + strM6734a + string;
        View view = this.f13730n;
        view.setContentDescription(str);
        ViewHelper.m6755b(view, this.f13734r);
        view.setTooltipText(DeviceUtils.m6345v0(context) ? null : AbstractC10177l0.m19442h(context.getString(R.string.vision_text_extract_text), strM6734a, string));
    }

    /* JADX INFO: renamed from: b */
    public final void m6982b() {
        boolean z9 = this.f13732p;
        ThumbnailView thumbnailView = this.f13719c;
        if (z9) {
            this.f13722f.mo6511c("TextExtraction pending tap cancelled", new Object[0]);
            this.f13732p = false;
            thumbnailView.findViewById(R.id.progress_dialog_pin).setVisibility(4);
        }
        this.f13731o = false;
        if (this.f13734r) {
            this.f13734r = false;
        }
        thumbnailView.getThumbImageContainerView().setImportantForAccessibility(1);
        FloatingWindowTextExtraction floatingWindowTextExtraction = this.f13729m;
        if (floatingWindowTextExtraction != null) {
            View view = floatingWindowTextExtraction.f13672f;
            TextExtractionDrawHelper textExtractionDrawHelper = floatingWindowTextExtraction.f13668b;
            if (textExtractionDrawHelper != null) {
                textExtractionDrawHelper.clearAllSelection();
                textExtractionDrawHelper.dismissPopupMenu();
                textExtractionDrawHelper.finishTextSelection();
            }
            FloatingWindowTextExtractionCustomView floatingWindowTextExtractionCustomView = floatingWindowTextExtraction.f13667a;
            AbstractC6405j.m14275c(floatingWindowTextExtractionCustomView);
            TextExtractionDrawHelper textExtractionDrawHelper2 = floatingWindowTextExtractionCustomView.f17789b;
            if (textExtractionDrawHelper2 != null) {
                textExtractionDrawHelper2.clearAllSelection();
            }
            AbstractC6405j.m14276d(view, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) view).removeView(view.findViewById(R.id.visionTextLayout));
            floatingWindowTextExtraction.f13667a = null;
            this.f13729m = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m6983c(View view, FrameLayout.LayoutParams layoutParams) {
        FloatingWindowTextExtraction floatingWindowTextExtraction = this.f13729m;
        AbstractC6405j.m14275c(floatingWindowTextExtraction);
        TextExtractionDrawHelper textExtractionDrawHelper = floatingWindowTextExtraction.f13668b;
        AbstractC6405j.m14275c(textExtractionDrawHelper);
        Pair selectionHandlePositions = textExtractionDrawHelper.getSelectionHandlePositions();
        Rect rect = selectionHandlePositions != null ? (Rect) selectionHandlePositions.f28131a : null;
        Rect rect2 = selectionHandlePositions != null ? (Rect) selectionHandlePositions.f28132b : null;
        if (rect != null) {
            rect.inset(-40, 0);
        }
        if (rect2 != null) {
            rect2.inset(-40, 0);
        }
        FrameLayout thumbFrameView = this.f13719c.getThumbFrameView();
        int x2 = (int) view.getX();
        int bottom = (thumbFrameView.getBottom() - layoutParams.bottomMargin) - (layoutParams.height * 2);
        Rect rect3 = new Rect(x2, bottom, layoutParams.width + x2, layoutParams.height + bottom);
        if (rect != null && rect3.intersect(rect)) {
            this.f13727k = rect;
            return true;
        }
        if (rect2 == null || !rect3.intersect(rect2)) {
            return false;
        }
        this.f13727k = rect2;
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final void m6984d() {
        String str = this.f13718b.f13768a;
        TextData textData = this.f13736t;
        if (textData == null) {
            return;
        }
        File file = new File(str);
        Context context = this.f13717a;
        Uri uriM6434d = MediaUtils.m6434d(context, file);
        ThumbnailView thumbnailView = this.f13719c;
        View viewFindViewById = thumbnailView.findViewById(R.id.floating_menu_container);
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        AbstractC6405j.m14276d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        int i11 = 0;
        this.f13722f.mo6511c("TextExtraction icon clicked", new Object[0]);
        boolean z9 = this.f13734r;
        this.f13734r = !z9;
        int i12 = 1;
        this.f13731o = true;
        View view = this.f13730n;
        if (z9) {
            m6982b();
            PinScreenUtils.m6996b(context);
            this.f13725i.post(new RunnableC5137a(this, i12));
        } else {
            int i13 = PinScreenSamsungAnalyticsUtil.f13829a;
            SmartCaptureSamsungAnalyticsUtils.m6195a("326", "3264");
            view.setBackground(context.getResources().getDrawable(R.drawable.pin_ui_textextraction_background_color, null));
            this.f13723g.setColorFilter(context.getColor(R.color.pin_to_screen_text_extraction_checked_color));
            int i14 = 2;
            thumbnailView.getThumbImageContainerView().setImportantForAccessibility(2);
            if (!this.f13737u) {
                str = null;
            }
            this.f13729m = new FloatingWindowTextExtraction(this.f13717a, uriM6434d, textData, str, this.f13719c, new RunnableC5137a(this, i11));
            ImageView thumbImageView = thumbnailView.getThumbImageView();
            FloatingWindowTextExtraction floatingWindowTextExtraction = this.f13729m;
            AbstractC6405j.m14275c(floatingWindowTextExtraction);
            int height = thumbImageView.getHeight();
            int width = thumbImageView.getWidth();
            FloatingWindowTextExtractionCustomView floatingWindowTextExtractionCustomView = floatingWindowTextExtraction.f13667a;
            AbstractC6405j.m14275c(floatingWindowTextExtractionCustomView);
            ViewGroup.LayoutParams layoutParams3 = floatingWindowTextExtractionCustomView.getLayoutParams();
            AbstractC6405j.m14276d(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
            layoutParams4.height = height;
            layoutParams4.width = width;
            FloatingWindowTextExtraction floatingWindowTextExtraction2 = this.f13729m;
            AbstractC6405j.m14275c(floatingWindowTextExtraction2);
            floatingWindowTextExtraction2.f13673g = new C3058g(this, viewFindViewById, layoutParams2, i14);
            FloatingWindowTextExtraction floatingWindowTextExtraction3 = this.f13729m;
            AbstractC6405j.m14275c(floatingWindowTextExtraction3);
            floatingWindowTextExtraction3.f13675i = new C0254l(27, this);
            FloatingWindowTextExtraction floatingWindowTextExtraction4 = this.f13729m;
            AbstractC6405j.m14275c(floatingWindowTextExtraction4);
            floatingWindowTextExtraction4.f13674h = new TextExtractionHelper$toggleTextExtraction$4(this, viewFindViewById, layoutParams2);
        }
        m6981a();
        view.announceForAccessibility(view.getContentDescription());
    }
}
