package com.samsung.android.app.smartcapture.aiassist.view;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.PathInterpolator;
import androidx.core.widget.C0332s;
import com.samsung.android.app.smartcapture.aiassist.model.ScreenBoundaryInfo;
import com.samsung.android.app.smartcapture.aiassist.model.selectionrect.CropBoundaryRectData;
import com.samsung.android.app.smartcapture.aiassist.p061vi.OverlayConfigs;
import com.samsung.android.app.smartcapture.aiassist.p061vi.SingleStateValueAnimatorWithDuration;
import com.samsung.android.app.smartcapture.aiassist.p061vi.TouchTracker;
import com.samsung.android.app.smartcapture.aiassist.p061vi.renderer.BackgroundRenderer;
import com.samsung.android.app.smartcapture.aiassist.p061vi.renderer.DimLayerRenderer;
import com.samsung.android.app.smartcapture.aiassist.p061vi.renderer.OutlineRenderer;
import com.samsung.android.app.smartcapture.aiassist.p061vi.renderer.PolygonRenderer;
import com.samsung.android.app.smartcapture.aiassist.p061vi.renderer.ProcessingRenderer;
import com.samsung.android.app.smartcapture.aiassist.p061vi.renderer.TextHighlightRenderer;
import com.samsung.android.app.smartcapture.aiassist.p061vi.renderer.UnderlineRenderer;
import com.samsung.android.app.smartcapture.aiassist.p061vi.util.DimensionUtils;
import com.samsung.android.app.smartcapture.aiassist.p061vi.util.PaintUtil;
import com.samsung.android.app.smartcapture.aiassist.util.CommonUtil;
import com.samsung.android.livetranslation.text.RunnableC2794a;
import ir.C5826a;
import java.util.List;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p131ey.AbstractC4374e1;
import p131ey.C4371d1;
import p131ey.C4426x0;
import p143f9.C4679l;
import p245jr.C6187b;
import p522w9.AbstractC11427za;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/view/OverlayViewController;", "", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class OverlayViewController {

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ int f12734l = 0;

    /* JADX INFO: renamed from: a */
    public final OverlayView f12735a;

    /* JADX INFO: renamed from: b */
    public final Logger f12736b;

    /* JADX INFO: renamed from: c */
    public final TouchTracker f12737c;

    /* JADX INFO: renamed from: d */
    public float f12738d;

    /* JADX INFO: renamed from: e */
    public float f12739e;

    /* JADX INFO: renamed from: f */
    public Point f12740f;

    /* JADX INFO: renamed from: g */
    public boolean f12741g;

    /* JADX INFO: renamed from: h */
    public final Path f12742h;

    /* JADX INFO: renamed from: i */
    public final Path f12743i;

    /* JADX INFO: renamed from: j */
    public final C4371d1 f12744j;

    /* JADX INFO: renamed from: k */
    public final C4426x0 f12745k;

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/view/OverlayViewController$Companion;", "", "<init>", "()V", "TAG", "", "MAX_CLICK_DISTANCE", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public OverlayViewController(OverlayView overlayView) {
        AbstractC6405j.m14278f(overlayView, "overlayView");
        this.f12735a = overlayView;
        this.f12736b = Logger.getLogger("OverlayViewController");
        Context context = overlayView.getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        this.f12737c = new TouchTracker(context);
        this.f12740f = new Point(-1, -1);
        this.f12742h = new Path();
        this.f12743i = new Path();
        C4371d1 c4371d1M11835b = AbstractC4374e1.m11835b(0, 0, null, 7);
        this.f12744j = c4371d1M11835b;
        this.f12745k = new C4426x0(c4371d1M11835b, null);
    }

    /* JADX INFO: renamed from: c */
    public static void m6144c(OverlayViewController overlayViewController, long j11, int i11) {
        if ((i11 & 1) != 0) {
            OverlayConfigs.f12500a.getClass();
            j11 = OverlayConfigs.f12518s;
        }
        RunnableC2794a runnableC2794a = new RunnableC2794a(3);
        overlayViewController.getClass();
        OverlayView overlayView = overlayViewController.f12735a;
        overlayView.getClass();
        OutlineRenderer outlineRenderer = overlayView.f12715e;
        outlineRenderer.getClass();
        SingleStateValueAnimatorWithDuration singleStateValueAnimatorWithDuration = outlineRenderer.f12597H;
        singleStateValueAnimatorWithDuration.getClass();
        singleStateValueAnimatorWithDuration.f12527g = runnableC2794a;
        singleStateValueAnimatorWithDuration.f12526f = j11;
        outlineRenderer.m6128d();
    }

    /* JADX INFO: renamed from: a */
    public final void m6145a(CropBoundaryRectData cropBoundaryRect) {
        AbstractC6405j.m14278f(cropBoundaryRect, "cropBoundaryRect");
        OverlayView overlayView = this.f12735a;
        overlayView.getClass();
        C4679l c4679l = overlayView.f12711a;
        RectF rectF = (RectF) c4679l.f22898c;
        RectF rectF2 = cropBoundaryRect.f12083b;
        if (rectF.equals(rectF2)) {
            return;
        }
        c4679l.m12142O(rectF2);
        C6187b c6187b = overlayView.f12725p2;
        C5826a c5826aM20687a = AbstractC11427za.m20687a((List) c4679l.f22897b);
        c5826aM20687a.m13397a(overlayView.f12721l2);
        c6187b.m14005c(c5826aM20687a);
        overlayView.invalidate();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0054  */
    /* JADX INFO: renamed from: b */
    public final void m6146b(MotionEvent event) {
        AbstractC6405j.m14278f(event, "event");
        OverlayView overlayView = this.f12735a;
        if (overlayView.getShouldDrawRenderer()) {
            this.f12737c.m6118a(event);
            int action = event.getAction();
            Path path = this.f12742h;
            if (action == 0) {
                path.reset();
                path.moveTo(event.getX(), event.getY());
            } else if (action == 1) {
                path.reset();
            } else if (action == 2) {
                overlayView.setStrokeWidth(event.getToolType(0) == 2);
                if (path.isEmpty()) {
                    path.moveTo(event.getX(), event.getY());
                }
                path.lineTo(event.getX(), event.getY());
            } else if (action == 3 || action == 10) {
                path.reset();
            }
            Path path2 = this.f12743i;
            path2.reset();
            PathMeasure pathMeasure = new PathMeasure(path, false);
            pathMeasure.getSegment(pathMeasure.getLength() * 0.5f, pathMeasure.getLength(), path2, true);
            overlayView.m6143b(path, path2);
            int actionMasked = event.getActionMasked();
            if (actionMasked == 0) {
                this.f12738d = event.getX();
                this.f12739e = event.getY();
                this.f12741g = true;
                return;
            }
            if (actionMasked == 2 && this.f12741g) {
                CommonUtil commonUtil = CommonUtil.f12429a;
                float f11 = this.f12738d;
                float f12 = this.f12739e;
                float x2 = event.getX();
                float y6 = event.getY();
                commonUtil.getClass();
                float f13 = f11 - x2;
                float f14 = f12 - y6;
                float fSqrt = (float) Math.sqrt((f14 * f14) + (f13 * f13));
                int i11 = DimensionUtils.f12663a;
                if (fSqrt / Resources.getSystem().getDisplayMetrics().density > 10.0f) {
                    this.f12741g = false;
                    overlayView.f12717h2 = false;
                    overlayView.f12706H.m6133a(0.0f);
                    overlayView.f12710V1.m6124a(0.0f);
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m6147d() {
        OutlineRenderer outlineRenderer = this.f12735a.f12715e;
        SingleStateValueAnimatorWithDuration singleStateValueAnimatorWithDuration = outlineRenderer.f12597H;
        if (outlineRenderer.f12599b != 2) {
            return;
        }
        ValueAnimator valueAnimator = singleStateValueAnimatorWithDuration.f12524e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        singleStateValueAnimatorWithDuration.f12524e = null;
        outlineRenderer.f12599b = 1;
        singleStateValueAnimatorWithDuration.f12523d = 1.0f;
        outlineRenderer.m6129e(1.0f);
        View view = (View) outlineRenderer.f12598a.get();
        if (view != null) {
            view.invalidate();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m6148e(RectF bounds, boolean z9) {
        AbstractC6405j.m14278f(bounds, "bounds");
        AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC0899k0.f3948a), null, null, new OverlayViewController$selectNewRect$1(this, null), 3);
        this.f12736b.info("selectNewRect starts");
        OverlayView overlayView = this.f12735a;
        ScreenBoundaryInfo screenBoundaryInfo = overlayView.f12721l2;
        C6187b c6187b = overlayView.f12725p2;
        overlayView.f12717h2 = false;
        C4679l c4679l = overlayView.f12711a;
        c4679l.m12142O(bounds);
        overlayView.f12715e.m6128d();
        overlayView.m6142a();
        RectF rectF = new RectF();
        RectF rectF2 = new RectF(bounds);
        PaintUtil.f12664a.getClass();
        float fCenterX = rectF2.centerX();
        float fCenterY = rectF2.centerY();
        rectF2.offset(-fCenterX, -fCenterY);
        rectF2.left *= 0.6f;
        rectF2.right *= 0.6f;
        rectF2.top *= 0.6f;
        rectF2.bottom *= 0.6f;
        rectF2.offset(fCenterX, fCenterY);
        rectF.set(rectF2);
        List listM15780j = AbstractC7333p.m15780j(new PointF(rectF2.left, rectF2.top), new PointF(rectF2.right, rectF2.top), new PointF(rectF2.right, rectF2.bottom), new PointF(rectF2.left, rectF2.bottom));
        PolygonRenderer polygonRenderer = overlayView.f12706H;
        polygonRenderer.m6134b(bounds.width() / 2);
        if (polygonRenderer.f12638l == 0.0f) {
            C5826a c5826aM20687a = AbstractC11427za.m20687a(listM15780j);
            c5826aM20687a.m13397a(screenBoundaryInfo);
            c6187b.m14005c(c5826aM20687a);
        } else {
            C5826a c5826aM20687a2 = AbstractC11427za.m20687a(listM15780j);
            c5826aM20687a2.m13397a(screenBoundaryInfo);
            c6187b.m14003a(c5826aM20687a2, z9);
        }
        final ProcessingRenderer processingRenderer = overlayView.f12716f;
        final BackgroundRenderer backgroundRenderer = overlayView.f12713c;
        processingRenderer.getClass();
        AbstractC6405j.m14278f(backgroundRenderer, "backgroundRenderer");
        if (!processingRenderer.f12646e) {
            processingRenderer.f12646e = true;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(3.5f, 0.0f);
            valueAnimatorOfFloat.setInterpolator(new PathInterpolator(0.0f, 0.0f, 1.0f, 1.0f));
            valueAnimatorOfFloat.setDuration(1000L);
            valueAnimatorOfFloat.addUpdateListener(new C0332s(9, processingRenderer));
            valueAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.aiassist.vi.renderer.ProcessingRenderer$startFadeOutAnimation$lambda$0$$inlined$doOnStart$1
                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    BackgroundRenderer backgroundRenderer2 = backgroundRenderer;
                    if (backgroundRenderer2.f12546o) {
                        return;
                    }
                    backgroundRenderer2.f12547p.start();
                }
            });
            valueAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.aiassist.vi.renderer.ProcessingRenderer$startFadeOutAnimation$lambda$0$$inlined$doOnEnd$1
                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    int i11 = ProcessingRenderer.f12641h;
                    ProcessingRenderer processingRenderer2 = processingRenderer;
                    Bitmap bitmap = processingRenderer2.f12648g;
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                    processingRenderer2.f12648g = null;
                    Bitmap bitmap2 = processingRenderer2.f12647f;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                    }
                    processingRenderer2.f12647f = null;
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                }
            });
            valueAnimatorOfFloat.start();
        }
        C5826a c5826aM20687a3 = AbstractC11427za.m20687a((List) c4679l.f22897b);
        c5826aM20687a3.m13397a(screenBoundaryInfo);
        c6187b.m14003a(c5826aM20687a3, z9);
        if (z9) {
            OverlayConfigs.f12500a.getClass();
            polygonRenderer.m6134b(OverlayConfigs.f12506g);
        } else {
            OverlayConfigs.f12500a.getClass();
            polygonRenderer.f12640n.mo6115a(OverlayConfigs.f12506g);
        }
        polygonRenderer.f12639m.mo6115a(1.0f);
        DimLayerRenderer dimLayerRenderer = overlayView.f12710V1;
        OverlayConfigs.f12500a.getClass();
        dimLayerRenderer.f12576d.mo6115a(OverlayConfigs.f12501b);
        overlayView.f12707L.f12662f.mo6115a(1.0f);
        Path path = this.f12742h;
        path.reset();
        Path path2 = this.f12743i;
        path2.reset();
        overlayView.m6143b(path, path2);
    }

    /* JADX INFO: renamed from: f */
    public final void m6149f(Bitmap bitmap) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        OverlayView overlayView = this.f12735a;
        overlayView.setLiveScrollMode(false);
        overlayView.setBackgroundDrawable(new BitmapDrawable(bitmap));
        overlayView.setVisibility(0);
    }

    /* JADX INFO: renamed from: g */
    public final void m6150g() {
        OverlayView overlayView = this.f12735a;
        overlayView.f12706H.m6133a(0.0f);
        overlayView.f12710V1.m6124a(0.0f);
        UnderlineRenderer underlineRenderer = overlayView.f12707L;
        underlineRenderer.f12662f.mo6115a(0.0f);
        underlineRenderer.f12660d.clear();
        overlayView.f12711a.m12142O(new RectF());
        TextHighlightRenderer textHighlightRenderer = overlayView.f12709Q;
        textHighlightRenderer.f12652b.clear();
        View view = (View) textHighlightRenderer.f12651a.get();
        if (view != null) {
            view.invalidate();
        }
        overlayView.f12717h2 = false;
    }

    /* JADX INFO: renamed from: h */
    public final void m6151h() {
        BackgroundRenderer backgroundRenderer = this.f12735a.f12713c;
        if (backgroundRenderer.f12533b) {
            return;
        }
        backgroundRenderer.f12533b = true;
        backgroundRenderer.f12545n.start();
    }

    /* JADX INFO: renamed from: i */
    public final void m6152i() {
        TouchTracker touchTracker = this.f12737c;
        touchTracker.f12529b.clear();
        touchTracker.f12530c.clear();
        Path path = this.f12742h;
        path.reset();
        Path path2 = this.f12743i;
        path2.reset();
        OverlayView overlayView = this.f12735a;
        overlayView.m6143b(path, path2);
        overlayView.shouldDrawRenderer = false;
        overlayView.invalidate();
    }
}
