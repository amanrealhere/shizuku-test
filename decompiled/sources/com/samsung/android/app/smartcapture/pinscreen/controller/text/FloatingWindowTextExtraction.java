package com.samsung.android.app.smartcapture.pinscreen.controller.text;

import af.C0254l;
import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.pinscreen.util.PinLogger;
import com.samsung.android.app.smartcapture.pinscreen.util.PinLoggerImpl;
import com.samsung.android.app.smartcapture.pinscreen.view.ThumbnailView;
import com.samsung.android.app.smartcapture.toolbar.view.textextraction.FloatingWindowTextExtractionCustomView;
import com.samsung.android.sdk.scs.p071ai.translation.C3058g;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p008a7.RunnableC0129f;
import p174gj.RunnableC5137a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/controller/text/FloatingWindowTextExtraction;", "", "Companion", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class FloatingWindowTextExtraction {

    /* JADX INFO: renamed from: a */
    public FloatingWindowTextExtractionCustomView f13667a;

    /* JADX INFO: renamed from: b */
    public TextExtractionDrawHelper f13668b;

    /* JADX INFO: renamed from: c */
    public final Uri f13669c;

    /* JADX INFO: renamed from: d */
    public final TextData f13670d;

    /* JADX INFO: renamed from: e */
    public final String f13671e;

    /* JADX INFO: renamed from: f */
    public final View f13672f;

    /* JADX INFO: renamed from: g */
    public C3058g f13673g;

    /* JADX INFO: renamed from: h */
    public TextExtractionHelper$toggleTextExtraction$4 f13674h;

    /* JADX INFO: renamed from: i */
    public C0254l f13675i;

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.pinscreen.controller.text.FloatingWindowTextExtraction$1 */
    @Metadata(m14255d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"com/samsung/android/app/smartcapture/pinscreen/controller/text/FloatingWindowTextExtraction$1", "Lcom/samsung/android/app/smartcapture/toolbar/view/textextraction/FloatingWindowTextExtractionCustomView$OnSelectionHandleListener;", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public final class C23671 implements FloatingWindowTextExtractionCustomView.OnSelectionHandleListener {
        public C23671() {
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/controller/text/FloatingWindowTextExtraction$Companion;", "", "<init>", "()V", "TAG", "", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public FloatingWindowTextExtraction(Context context, Uri uri, TextData textData, String str, ThumbnailView thumbnailView, RunnableC5137a runnableC5137a) {
        AbstractC6405j.m14278f(thumbnailView, "thumbnailView");
        PinLogger.f13827a.getClass();
        PinLoggerImpl pinLoggerImplM6994a = PinLogger.Companion.m6994a("FloatingWindowTextExtraction");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.vision_text_layout_pinui, (ViewGroup) thumbnailView.findViewById(R.id.pin_ui_floating_image_container));
        AbstractC6405j.m14277e(viewInflate, "inflate(...)");
        this.f13672f = viewInflate;
        pinLoggerImplM6994a.mo6511c("onCreate", new Object[0]);
        if (uri == null || textData == null) {
            pinLoggerImplM6994a.mo6510b("Failed to analyze text extraction, reason : Image data is null? = " + (uri == null) + " or Text data is null? = " + (textData == null), new Object[0]);
            return;
        }
        this.f13669c = uri;
        this.f13670d = textData;
        this.f13671e = str;
        FloatingWindowTextExtractionCustomView floatingWindowTextExtractionCustomView = (FloatingWindowTextExtractionCustomView) thumbnailView.findViewById(R.id.visionTextView);
        this.f13667a = floatingWindowTextExtractionCustomView;
        AbstractC6405j.m14275c(floatingWindowTextExtractionCustomView);
        floatingWindowTextExtractionCustomView.setImageURI(uri);
        FloatingWindowTextExtractionCustomView floatingWindowTextExtractionCustomView2 = this.f13667a;
        AbstractC6405j.m14275c(floatingWindowTextExtractionCustomView2);
        floatingWindowTextExtractionCustomView2.setHostContext(context);
        FloatingWindowTextExtractionCustomView floatingWindowTextExtractionCustomView3 = this.f13667a;
        AbstractC6405j.m14275c(floatingWindowTextExtractionCustomView3);
        floatingWindowTextExtractionCustomView3.setImportantForAccessibility(1);
        FloatingWindowTextExtractionCustomView floatingWindowTextExtractionCustomView4 = this.f13667a;
        AbstractC6405j.m14275c(floatingWindowTextExtractionCustomView4);
        floatingWindowTextExtractionCustomView4.setFocusable(true);
        FloatingWindowTextExtractionCustomView floatingWindowTextExtractionCustomView5 = this.f13667a;
        AbstractC6405j.m14275c(floatingWindowTextExtractionCustomView5);
        floatingWindowTextExtractionCustomView5.setScreenReaderFocusable(true);
        FloatingWindowTextExtractionCustomView floatingWindowTextExtractionCustomView6 = this.f13667a;
        AbstractC6405j.m14275c(floatingWindowTextExtractionCustomView6);
        floatingWindowTextExtractionCustomView6.setSelectionHandleListener(new C23671());
        FloatingWindowTextExtractionCustomView floatingWindowTextExtractionCustomView7 = this.f13667a;
        AbstractC6405j.m14275c(floatingWindowTextExtractionCustomView7);
        floatingWindowTextExtractionCustomView7.setOnTouchUpListener(new C0254l(26, this));
        FloatingWindowTextExtractionCustomView floatingWindowTextExtractionCustomView8 = this.f13667a;
        AbstractC6405j.m14275c(floatingWindowTextExtractionCustomView8);
        floatingWindowTextExtractionCustomView8.post(new RunnableC0129f(19, this, runnableC5137a));
    }
}
