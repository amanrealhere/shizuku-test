package com.samsung.android.app.smartcapture.aiassist.p061vi.renderer;

import android.content.Context;
import android.graphics.Color;
import android.graphics.CornerPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.view.View;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.p061vi.OverlayConfigs;
import com.samsung.android.app.smartcapture.aiassist.p061vi.SingleStateValueAnimator;
import com.samsung.android.app.smartcapture.aiassist.p061vi.renderer.PolygonRenderer;
import com.samsung.android.app.smartcapture.aiassist.p061vi.shader.GalaxyShader;
import com.samsung.android.app.smartcapture.aiassist.p061vi.util.PaintUtil;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayView;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p157fv.AbstractC4891a;
import p157fv.AbstractC4894d;
import p200hv.C5479h;
import p522w9.AbstractC11346v1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/vi/renderer/PolygonRenderer;", "", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PolygonRenderer {

    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ int f12626o = 0;

    /* JADX INFO: renamed from: a */
    public final WeakReference f12627a;

    /* JADX INFO: renamed from: b */
    public final int f12628b = -1;

    /* JADX INFO: renamed from: c */
    public float f12629c;

    /* JADX INFO: renamed from: d */
    public final int[] f12630d;

    /* JADX INFO: renamed from: e */
    public final float[] f12631e;

    /* JADX INFO: renamed from: f */
    public float f12632f;

    /* JADX INFO: renamed from: g */
    public final Paint f12633g;

    /* JADX INFO: renamed from: h */
    public final Paint f12634h;

    /* JADX INFO: renamed from: i */
    public final Paint f12635i;

    /* JADX INFO: renamed from: j */
    public final Paint f12636j;

    /* JADX INFO: renamed from: k */
    public final Paint f12637k;

    /* JADX INFO: renamed from: l */
    public float f12638l;

    /* JADX INFO: renamed from: m */
    public final SingleStateValueAnimator f12639m;

    /* JADX INFO: renamed from: n */
    public final SingleStateValueAnimator f12640n;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/vi/renderer/PolygonRenderer$Companion;", "", "<init>", "()V", "TAG", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public PolygonRenderer(OverlayView overlayView) {
        this.f12627a = new WeakReference(overlayView);
        OverlayConfigs.f12500a.getClass();
        float f11 = OverlayConfigs.f12506g;
        float f12 = OverlayConfigs.f12517r;
        this.f12629c = OverlayConfigs.f12507h;
        Context context = overlayView.getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        GalaxyShader galaxyShader = new GalaxyShader(context);
        final int i11 = 0;
        final int i12 = 1;
        C5479h c5479h = new C5479h(0, 50, 1);
        AbstractC4891a abstractC4891a = AbstractC4894d.f23327a;
        AbstractC11346v1.m20598e(c5479h);
        int[] iArr = {overlayView.getContext().getResources().getColor(R.color.ai_select_outline_renderer_color_with_opacity_1), overlayView.getContext().getResources().getColor(R.color.ai_select_outline_renderer_color_with_opacity_2), overlayView.getContext().getResources().getColor(R.color.ai_select_outline_renderer_color_with_opacity_3), overlayView.getContext().getResources().getColor(R.color.ai_select_outline_renderer_color_with_opacity_4)};
        this.f12630d = iArr;
        float[] fArr = {0.0f, 0.5f, 0.75f, 1.0f};
        this.f12631e = fArr;
        this.f12632f = f11;
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setColor(0);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint.setPathEffect(new CornerPathEffect(this.f12632f));
        this.f12633g = paint;
        Paint paint2 = new Paint(1);
        Paint.Style style2 = Paint.Style.STROKE;
        paint2.setStyle(style2);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        paint2.setStrokeWidth(OverlayConfigs.f12505f);
        paint2.setColor(-1);
        paint2.setShadowLayer(f12, 0.0f, 0.0f, -1);
        paint2.setPathEffect(new CornerPathEffect(this.f12632f));
        this.f12634h = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(style);
        paint3.setColor(-1);
        paint3.setShadowLayer(this.f12629c, 0.0f, 0.0f, -1);
        paint3.setPathEffect(new CornerPathEffect(this.f12632f));
        this.f12635i = paint3;
        Paint paint4 = new Paint(1);
        paint4.setStyle(style2);
        paint4.setStrokeCap(cap);
        paint4.setStrokeWidth(OverlayConfigs.f12508i * 2);
        paint4.setShadowLayer(OverlayConfigs.f12509j, 0.0f, 0.0f, -1);
        paint4.setPathEffect(new CornerPathEffect(this.f12632f));
        paint4.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, 0.0f, iArr, fArr, Shader.TileMode.MIRROR));
        this.f12636j = paint4;
        Paint paint5 = new Paint(1);
        paint5.setStyle(style2);
        paint5.setStrokeCap(cap);
        paint5.setStrokeWidth(OverlayConfigs.f12509j);
        paint5.setShadowLayer(OverlayConfigs.f12509j, 0.0f, 0.0f, -1);
        paint5.setPathEffect(new CornerPathEffect(this.f12632f));
        paint5.setShader(galaxyShader);
        this.f12637k = paint5;
        this.f12639m = new SingleStateValueAnimator(this.f12638l, new Function1(this) { // from class: hi.f

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ PolygonRenderer f25124b;

            {
                this.f25124b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i13 = i11;
                Unit unit = Unit.f28134a;
                PolygonRenderer polygonRenderer = this.f25124b;
                float fFloatValue = ((Float) obj).floatValue();
                switch (i13) {
                    case 0:
                        int i14 = PolygonRenderer.f12626o;
                        polygonRenderer.m6133a(fFloatValue);
                        break;
                    default:
                        int i15 = PolygonRenderer.f12626o;
                        polygonRenderer.m6134b(fFloatValue);
                        break;
                }
                return unit;
            }
        });
        this.f12640n = new SingleStateValueAnimator(this.f12632f, new Function1(this) { // from class: hi.f

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ PolygonRenderer f25124b;

            {
                this.f25124b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i13 = i12;
                Unit unit = Unit.f28134a;
                PolygonRenderer polygonRenderer = this.f25124b;
                float fFloatValue = ((Float) obj).floatValue();
                switch (i13) {
                    case 0:
                        int i14 = PolygonRenderer.f12626o;
                        polygonRenderer.m6133a(fFloatValue);
                        break;
                    default:
                        int i15 = PolygonRenderer.f12626o;
                        polygonRenderer.m6134b(fFloatValue);
                        break;
                }
                return unit;
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m6133a(float f11) {
        this.f12638l = f11;
        PaintUtil.f12664a.getClass();
        int iM6138a = PaintUtil.m6138a(f11);
        int i11 = this.f12628b;
        int iArgb = Color.argb(iM6138a, Color.red(i11), Color.green(i11), Color.blue(i11));
        float f12 = this.f12629c;
        Paint paint = this.f12634h;
        paint.setShadowLayer(f12, 0.0f, 0.0f, iArgb);
        float f13 = this.f12629c;
        Paint paint2 = this.f12635i;
        paint2.setShadowLayer(f13, 0.0f, 0.0f, iArgb);
        paint.setAlpha(iM6138a);
        paint2.setAlpha(iM6138a);
        float f14 = this.f12629c;
        Paint paint3 = this.f12637k;
        paint3.setShadowLayer(f14, 0.0f, 0.0f, iArgb);
        paint3.setAlpha(iM6138a);
        float f15 = this.f12629c;
        Paint paint4 = this.f12636j;
        paint4.setShadowLayer(f15, 0.0f, 0.0f, iArgb);
        paint4.setAlpha(iM6138a);
        View view = (View) this.f12627a.get();
        if (view != null) {
            view.invalidate();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m6134b(float f11) {
        this.f12633g.setPathEffect(new CornerPathEffect(f11));
        this.f12634h.setPathEffect(new CornerPathEffect(f11));
        this.f12635i.setPathEffect(new CornerPathEffect(f11));
        this.f12637k.setPathEffect(new CornerPathEffect(f11));
        this.f12636j.setPathEffect(new CornerPathEffect(f11));
        this.f12640n.f12523d = f11;
        View view = (View) this.f12627a.get();
        if (view != null) {
            view.invalidate();
        }
        this.f12632f = f11;
    }
}
