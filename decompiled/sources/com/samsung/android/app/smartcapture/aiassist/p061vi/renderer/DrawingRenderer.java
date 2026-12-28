package com.samsung.android.app.smartcapture.aiassist.p061vi.renderer;

import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Color;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import com.samsung.android.app.smartcapture.aiassist.p061vi.FrameRateStepper;
import com.samsung.android.app.smartcapture.aiassist.p061vi.OverlayConfigs;
import com.samsung.android.app.smartcapture.aiassist.p061vi.shader.GalaxyShader;
import com.samsung.android.app.smartcapture.aiassist.p061vi.util.DimensionUtilsKt;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayView;
import java.lang.ref.WeakReference;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p157fv.AbstractC4891a;
import p157fv.AbstractC4894d;
import p200hv.C5479h;
import p522w9.AbstractC11346v1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/vi/renderer/DrawingRenderer;", "", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class DrawingRenderer {

    /* JADX INFO: renamed from: a */
    public final WeakReference f12577a;

    /* JADX INFO: renamed from: b */
    public final Logger f12578b = Logger.getLogger("DrawingRenderer");

    /* JADX INFO: renamed from: c */
    public Path f12579c = new Path();

    /* JADX INFO: renamed from: d */
    public Path f12580d = new Path();

    /* JADX INFO: renamed from: e */
    public final int[] f12581e = {Color.parseColor("#AFA5FF"), Color.parseColor("#8DC7FF"), Color.parseColor("#7ED6FF"), Color.parseColor("#A5FFA8"), Color.parseColor("#FFFFAB")};

    /* JADX INFO: renamed from: f */
    public final GalaxyShader f12582f;

    /* JADX INFO: renamed from: g */
    public final FrameRateStepper f12583g;

    /* JADX INFO: renamed from: h */
    public final Paint f12584h;

    /* JADX INFO: renamed from: i */
    public final Paint f12585i;

    /* JADX INFO: renamed from: j */
    public final Paint f12586j;

    /* JADX INFO: renamed from: k */
    public final float f12587k;

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/vi/renderer/DrawingRenderer$Companion;", "", "<init>", "()V", "TAG", "", "DRAW_LINE_OFFSET", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public DrawingRenderer(OverlayView overlayView) {
        this.f12577a = new WeakReference(overlayView);
        Context context = overlayView.getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        GalaxyShader galaxyShader = new GalaxyShader(context);
        this.f12582f = galaxyShader;
        C5479h c5479h = new C5479h(0, 50, 1);
        AbstractC4891a abstractC4891a = AbstractC4894d.f23327a;
        float fM20598e = AbstractC11346v1.m20598e(c5479h);
        FrameRateStepper frameRateStepper = new FrameRateStepper();
        frameRateStepper.f12499b = fM20598e;
        this.f12583g = frameRateStepper;
        Paint paint = new Paint();
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        OverlayConfigs.f12500a.getClass();
        paint.setStrokeWidth(OverlayConfigs.f12516q);
        paint.setMaskFilter(new BlurMaskFilter(OverlayConfigs.f12512m, BlurMaskFilter.Blur.NORMAL));
        paint.setColor(-1);
        this.f12584h = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(OverlayConfigs.f12516q);
        paint2.setShadowLayer(DimensionUtilsKt.m6136a(50.0f), 0.0f, 0.0f, -1);
        paint2.setPathEffect(new CornerPathEffect(OverlayConfigs.f12507h));
        paint2.setShader(galaxyShader);
        this.f12585i = paint2;
        Paint paint3 = new Paint();
        paint3.setAntiAlias(true);
        paint3.setStyle(style);
        paint3.setStrokeJoin(Paint.Join.ROUND);
        paint3.setStrokeCap(cap);
        paint3.setStrokeWidth(OverlayConfigs.f12513n);
        paint3.setShadowLayer(OverlayConfigs.f12517r, 0.0f, 0.0f, -1);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint3.setColor(-1);
        this.f12586j = paint3;
        this.f12587k = 1.0f;
    }
}
