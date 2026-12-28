package com.samsung.android.app.smartcapture.aiassist.p061vi.renderer;

import android.graphics.Paint;
import com.samsung.android.app.sdk.deepsky.textextraction.R$color;
import com.samsung.android.app.sdk.deepsky.textextraction.R$dimen;
import com.samsung.android.app.smartcapture.aiassist.p061vi.SingleStateValueAnimator;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.logging.Logger;
import kotlin.Metadata;
import p195hi.C5422b;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/vi/renderer/UnderlineRenderer;", "", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class UnderlineRenderer {

    /* JADX INFO: renamed from: a */
    public final WeakReference f12657a;

    /* JADX INFO: renamed from: b */
    public final Logger f12658b = Logger.getLogger("UnderlineRenderer");

    /* JADX INFO: renamed from: c */
    public final Paint f12659c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f12660d;

    /* JADX INFO: renamed from: e */
    public float f12661e;

    /* JADX INFO: renamed from: f */
    public final SingleStateValueAnimator f12662f;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/vi/renderer/UnderlineRenderer$Companion;", "", "<init>", "()V", "TAG", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public UnderlineRenderer(OverlayView overlayView) {
        this.f12657a = new WeakReference(overlayView);
        Paint paint = new Paint();
        paint.setFlags(1);
        paint.setColor(overlayView.getResources().getColor(R$color.textextraction_entity_underline_color, null));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(overlayView.getResources().getDimensionPixelSize(R$dimen.textextraction_entity_underline_width));
        this.f12659c = paint;
        this.f12660d = new ArrayList();
        this.f12661e = 1.0f;
        this.f12662f = new SingleStateValueAnimator(1.0f, new C5422b(2, this));
    }
}
