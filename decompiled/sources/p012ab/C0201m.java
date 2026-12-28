package p012ab;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.PathInterpolator;
import android.widget.LinearLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.samsung.android.aidrawing.view.anim.AiDrawingAnimator;
import com.samsung.android.aidrawing.view.body.BodyLayout;
import com.samsung.android.aidrawing.view.util.BlurViewUtil;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.capsule.GenerateStickersCapsule;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleAnimationHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.util.OutGlowCapsuleHelper;
import com.samsung.android.app.smartcapture.aiassist.p061vi.renderer.BackgroundRenderer;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayView;
import com.samsung.android.app.smartcapture.baseutil.view.RevealImageView;
import com.samsung.android.app.smartcapture.screenshot.toolbar.VisionTextBackgroundView;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sesl.visualeffect.lighteffects.guidinglight.GuidingLightEffect;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC6405j;
import p115e8.C4208e;
import p191hb.C5377i;
import p228j.C5961r0;
import p474u9.AbstractC10177l0;
import p578y9.AbstractC12308ac;

/* JADX INFO: renamed from: ab.m */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0201m implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f583a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f584b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f585c;

    public /* synthetic */ C0201m(int i11, Object obj, Object obj2) {
        this.f583a = i11;
        this.f584b = obj;
        this.f585c = obj2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        int i11 = this.f583a;
        Object obj = this.f585c;
        Object obj2 = this.f584b;
        switch (i11) {
            case 0:
                C0214z c0214z = (C0214z) obj;
                float fFloatValue = ((Float) AbstractC10177l0.m19437c(it, "animation", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                Rect rectEvaluate = C0214z.f608T2.evaluate((Rect) obj2, c0214z.f629Q, fFloatValue);
                AbstractC6405j.m14275c(rectEvaluate);
                AbstractC12308ac.m21839c(rectEvaluate, c0214z);
                return;
            case 1:
                GenerateStickersCapsule.animateWindowAlpha$lambda$8$lambda$7((WindowManager.LayoutParams) obj2, (GenerateStickersCapsule) obj, it);
                return;
            case 2:
                ((View) ((C5961r0) ((C4208e) obj2).f21324b).f26758d.getParent()).invalidate();
                return;
            case 3:
                View view = (View) obj;
                int i12 = AiDrawingAnimator.f9560c;
                AbstractC6405j.m14278f(it, "it");
                BlurViewUtil blurViewUtil = new BlurViewUtil();
                Object animatedValue = it.getAnimatedValue();
                AbstractC6405j.m14276d(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                BlurViewUtil.m5167b(blurViewUtil, (Context) obj2, view, ((Integer) animatedValue).intValue(), 0, 0, 56);
                view.invalidate();
                return;
            case 4:
                RevealImageView revealImageView = (RevealImageView) obj2;
                RectF rectF = (RectF) obj;
                int i13 = RevealImageView.f13464P2;
                revealImageView.getClass();
                ((Float) it.getAnimatedValue()).getClass();
                float fFloatValue2 = ((Float) it.getAnimatedValue()).floatValue();
                revealImageView.f13469E2 = fFloatValue2;
                float fWidth = (rectF.width() - (rectF.width() * fFloatValue2)) / 2.0f;
                float fHeight = (rectF.height() - (rectF.height() * fFloatValue2)) / 2.0f;
                revealImageView.f13485a.set(rectF.left + fWidth, rectF.top + fHeight, rectF.right - fWidth, rectF.bottom - fHeight);
                revealImageView.m6747g();
                revealImageView.invalidate();
                return;
            case 5:
                AppBarLayout appBarLayout = (AppBarLayout) obj2;
                int i14 = AppBarLayout.f6851U2;
                float fFloatValue3 = ((Float) it.getAnimatedValue()).floatValue();
                ((C5377i) obj).m12881i(fFloatValue3);
                Drawable drawable = appBarLayout.f6895s2;
                if (drawable instanceof C5377i) {
                    ((C5377i) drawable).m12881i(fFloatValue3);
                }
                Iterator it2 = appBarLayout.f6888m2.iterator();
                if (it2.hasNext()) {
                    throw AbstractC2834b.m8490g(it2);
                }
                Iterator it3 = appBarLayout.f6889n2.iterator();
                if (it3.hasNext()) {
                    throw AbstractC2834b.m8490g(it3);
                }
                return;
            case 6:
                int i15 = BodyLayout.f9660y2;
                AbstractC6405j.m14278f(it, "it");
                Object animatedValue2 = ((ValueAnimator) obj).getAnimatedValue();
                AbstractC6405j.m14276d(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                ((View) obj2).setTranslationX(((Float) animatedValue2).floatValue());
                return;
            case 7:
                OutGlowCapsuleHelper outGlowCapsuleHelper = OutGlowCapsuleHelper.f11277a;
                ((GuidingLightEffect) obj2).setGlobalLuminance(((Float) AbstractC10177l0.m19437c(it, "animator", "null cannot be cast to non-null type kotlin.Float")).floatValue());
                ((View) obj).invalidate();
                return;
            case 8:
                BackgroundRenderer backgroundRenderer = (BackgroundRenderer) obj2;
                OverlayView overlayView = (OverlayView) obj;
                backgroundRenderer.f12535d = ((Float) AbstractC10177l0.m19437c(it, "it", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                View view2 = (View) backgroundRenderer.f12532a.get();
                if (view2 != null) {
                    view2.invalidate();
                }
                overlayView.invalidate();
                return;
            case 9:
                LinearLayout linearLayout = (LinearLayout) obj;
                PathInterpolator pathInterpolator = CapsuleAnimationHandler.f10729h;
                int iIntValue = ((Integer) AbstractC10177l0.m19437c(it, "animation", "null cannot be cast to non-null type kotlin.Int")).intValue();
                ((CapsuleAnimationHandler) obj2).f10734e = iIntValue;
                ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
                layoutParams.width = iIntValue;
                linearLayout.setLayoutParams(layoutParams);
                return;
            default:
                VisionTextBackgroundView visionTextBackgroundView = (VisionTextBackgroundView) obj2;
                int i16 = VisionTextBackgroundView.f15221H;
                float fFloatValue4 = ((Float) AbstractC10177l0.m19437c(it, "animator", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                visionTextBackgroundView.setScaleX(fFloatValue4);
                visionTextBackgroundView.setScaleY(fFloatValue4);
                ((VisionTextBackgroundView) obj).invalidate();
                return;
        }
    }
}
