package com.samsung.android.app.smartcapture.aiassist.p061vi.renderer;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Shader;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.p061vi.shader.CircleShader;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.view.animation.SineInOut90;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import p195hi.C5421a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/vi/renderer/CircleRenderer;", "", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CircleRenderer {

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ int f12549l = 0;

    /* JADX INFO: renamed from: a */
    public final WeakReference f12550a;

    /* JADX INFO: renamed from: b */
    public final CircleShader f12551b;

    /* JADX INFO: renamed from: c */
    public final Paint f12552c;

    /* JADX INFO: renamed from: d */
    public final Bitmap f12553d;

    /* JADX INFO: renamed from: e */
    public final Bitmap f12554e;

    /* JADX INFO: renamed from: f */
    public final AnimatorSet f12555f;

    /* JADX INFO: renamed from: g */
    public final Bitmap f12556g;

    /* JADX INFO: renamed from: h */
    public final int f12557h;

    /* JADX INFO: renamed from: i */
    public float f12558i;

    /* JADX INFO: renamed from: j */
    public float f12559j;

    /* JADX INFO: renamed from: k */
    public boolean f12560k;

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/vi/renderer/CircleRenderer$Companion;", "", "<init>", "()V", "START_SCALE", "", "START_OPACITY", "TRAVEL_MOVE_DURATION", "", "TRAVEL_FADE_DURATION", "TRAVEL_FADE_DELAY", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public CircleRenderer(View view) {
        WeakReference weakReference = new WeakReference(view);
        this.f12550a = weakReference;
        CircleShader circleShader = new CircleShader();
        this.f12551b = circleShader;
        Paint paint = new Paint();
        paint.setColor(-65536);
        paint.setShader(circleShader);
        this.f12552c = paint;
        View view2 = (View) weakReference.get();
        Resources resources = view2 != null ? view2.getResources() : null;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = false;
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(resources, R.drawable.circle_background, options);
        AbstractC6405j.m14277e(bitmapDecodeResource, "decodeResource(...)");
        this.f12553d = bitmapDecodeResource;
        Resources resources2 = view.getResources();
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inScaled = false;
        Bitmap gradientBitmap = BitmapFactory.decodeResource(resources2, R.drawable.circle_gradient, options2);
        this.f12554e = gradientBitmap;
        this.f12555f = new AnimatorSet();
        this.f12558i = 0.1f;
        this.f12559j = 1.0f;
        AbstractC6405j.m14277e(gradientBitmap, "gradientBitmap");
        Shader.TileMode tileMode = Shader.TileMode.DECAL;
        circleShader.setInputBuffer("spotLightMapShader", new BitmapShader(gradientBitmap, tileMode, tileMode));
        circleShader.setFloatUniform("uLightMapSize", gradientBitmap.getWidth(), gradientBitmap.getHeight());
        Context context = view.getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        Rect rectM6336r = DeviceUtils.m6336r(context);
        this.f12557h = rectM6336r.width();
        int iHeight = rectM6336r.height();
        if (this.f12556g == null) {
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeResource, this.f12557h, iHeight, true);
            AbstractC6405j.m14275c(bitmapCreateScaledBitmap);
            circleShader.setInputBuffer("imageGradientShader", new BitmapShader(bitmapCreateScaledBitmap, tileMode, tileMode));
            this.f12556g = bitmapCreateScaledBitmap;
        }
        circleShader.setFloatUniform("uOpacity", this.f12559j);
        circleShader.setFloatUniform("uScale", this.f12558i);
    }

    /* JADX INFO: renamed from: a */
    public final void m6120a() {
        Bitmap bitmap = this.f12556g;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.f12553d.recycle();
        this.f12554e.recycle();
        AnimatorSet animatorSet = this.f12555f;
        animatorSet.end();
        ArrayList<Animator> childAnimations = animatorSet.getChildAnimations();
        AbstractC6405j.m14277e(childAnimations, "getChildAnimations(...)");
        Iterator<T> it = childAnimations.iterator();
        while (it.hasNext()) {
            ((Animator) it.next()).removeAllListeners();
        }
        animatorSet.removeAllListeners();
    }

    /* JADX INFO: renamed from: b */
    public final void m6121b(Canvas canvas) {
        if (this.f12560k) {
            this.f12551b.setFloatUniform("uResolution", canvas.getWidth(), canvas.getHeight());
            canvas.drawRect(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), this.f12552c);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m6122c(Point point, final BackgroundRenderer backgroundRenderer, final Function0 function0) {
        AbstractC6405j.m14278f(point, "point");
        AbstractC6405j.m14278f(backgroundRenderer, "backgroundRenderer");
        this.f12551b.setFloatUniform("uStartPoint", point.x, point.y);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.1f, 1.0f);
        valueAnimatorOfFloat.setDuration(850L);
        valueAnimatorOfFloat.addUpdateListener(new C5421a(this, 3));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.1f, 2.0f);
        valueAnimatorOfFloat2.setInterpolator(new SineInOut90());
        valueAnimatorOfFloat2.setDuration(300L);
        valueAnimatorOfFloat2.addUpdateListener(new C5421a(this, 4));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat3.setStartDelay(150L);
        valueAnimatorOfFloat3.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat3.setDuration(700L);
        valueAnimatorOfFloat3.addUpdateListener(new C5421a(this, 5));
        valueAnimatorOfFloat3.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.aiassist.vi.renderer.CircleRenderer$startAnimation$lambda$2$$inlined$doOnStart$1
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
        valueAnimatorOfFloat3.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.aiassist.vi.renderer.CircleRenderer$startAnimation$lambda$2$$inlined$doOnEnd$1
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                function0.invoke();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }
        });
        AnimatorSet animatorSet = this.f12555f;
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfFloat3);
        animatorSet.start();
    }
}
