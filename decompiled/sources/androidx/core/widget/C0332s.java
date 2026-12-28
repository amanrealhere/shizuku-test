package androidx.core.widget;

import android.R;
import android.animation.ValueAnimator;
import android.graphics.BlendMode;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.graphics.drawable.SeslRecoilDrawable;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.ObjectCapturePopup;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.ObjectCaptureView;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.ParticleLayerView;
import com.samsung.android.app.smartcapture.aiassist.controller.objectcapture.ObjectCaptureAnimator;
import com.samsung.android.app.smartcapture.aiassist.p061vi.SingleStateValueAnimator;
import com.samsung.android.app.smartcapture.aiassist.p061vi.renderer.BackgroundRenderer;
import com.samsung.android.app.smartcapture.aiassist.p061vi.renderer.ProcessingRenderer;
import com.samsung.android.app.smartcapture.aiassist.util.ToolbarAnimator;
import com.samsung.android.app.smartcapture.aiassist.view.GuideTextView;
import com.samsung.android.app.smartcapture.screenrecorder.view.CountdownView;
import com.samsung.android.app.smartcapture.screenshot.ScrollCaptureUiAnimation;
import com.samsung.android.app.smartcapture.smartselect.view.ResizableCropView;
import com.samsung.android.sesl.visualeffect.surfaceeffects.ripple.RippleView;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import lb.C6676i;
import p087d8.C3959e;
import p205i.C5543b;
import p474u9.AbstractC10177l0;
import p491v.C10496a3;
import p491v.C10619y2;
import p498v7.AbstractC10693d;
import p498v7.C10718w;
import p498v7.EnumC10687a;
import p546xa.C12009w0;

/* JADX INFO: renamed from: androidx.core.widget.s */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0332s implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1584a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1585b;

    public /* synthetic */ C0332s(int i11, Object obj) {
        this.f1584a = i11;
        this.f1585b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator value) {
        int i11 = this.f1584a;
        Object obj = this.f1585b;
        switch (i11) {
            case 0:
                try {
                    ((C0318h0) obj).setAlpha(((Float) value.getAnimatedValue()).floatValue());
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 1:
                ObjectCapturePopup.shiftPopup$lambda$6((ObjectCapturePopup) obj, value);
                return;
            case 2:
                ObjectCaptureView.startScaleDownAnimation$lambda$3$lambda$2((ObjectCaptureView) obj, value);
                return;
            case 3:
                ParticleLayerView.startAnimation$lambda$4$lambda$3((ParticleLayerView) obj, value);
                return;
            case 4:
                RippleView.startRipple$lambda$1((RippleView) obj, value);
                return;
            case 5:
                com.samsung.android.uikit.visualeffect.surfaceeffects.ripple.RippleView.startRipple$lambda$1((com.samsung.android.uikit.visualeffect.surfaceeffects.ripple.RippleView) obj, value);
                return;
            case 6:
                ToolbarAnimator toolbarAnimator = ToolbarAnimator.f12471a;
                float fFloatValue = ((Float) AbstractC10177l0.m19437c(value, "animation", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    ((LinearLayout) it.next()).setAlpha(fFloatValue);
                }
                return;
            case 7:
                SingleStateValueAnimator singleStateValueAnimator = (SingleStateValueAnimator) obj;
                Float f11 = (Float) AbstractC10177l0.m19437c(value, "it", "null cannot be cast to non-null type kotlin.Float");
                singleStateValueAnimator.f12523d = f11.floatValue();
                Function1 function1 = singleStateValueAnimator.f12522c;
                if (function1 != null) {
                    function1.invoke(f11);
                    return;
                }
                return;
            case 8:
                BackgroundRenderer backgroundRenderer = (BackgroundRenderer) obj;
                float fFloatValue2 = ((Float) AbstractC10177l0.m19437c(value, "it", "null cannot be cast to non-null type kotlin.Float")).floatValue();
                backgroundRenderer.f12542k = fFloatValue2;
                backgroundRenderer.f12543l = backgroundRenderer.f12544m.getInterpolation(fFloatValue2);
                View view = (View) backgroundRenderer.f12532a.get();
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 9:
                ProcessingRenderer processingRenderer = (ProcessingRenderer) obj;
                int i12 = ProcessingRenderer.f12641h;
                processingRenderer.f12645d.setFloatUniform("uDistance", ((Float) AbstractC10177l0.m19437c(value, "animation", "null cannot be cast to non-null type kotlin.Float")).floatValue());
                View view2 = (View) processingRenderer.f12642a.get();
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            case 10:
                C5543b c5543b = (C5543b) obj;
                c5543b.getClass();
                c5543b.m13087a(((Float) value.getAnimatedValue()).floatValue());
                return;
            case 11:
                int i13 = GuideTextView.f12700e;
                ((GuideTextView) obj).setY(((Float) AbstractC10177l0.m19437c(value, "animator", "null cannot be cast to non-null type kotlin.Float")).floatValue());
                return;
            case 12:
                SeslRecoilDrawable seslRecoilDrawable = (SeslRecoilDrawable) obj;
                LinearInterpolator linearInterpolator = SeslRecoilDrawable.f856Q;
                int iM617a = seslRecoilDrawable.m617a();
                Drawable drawableFindDrawableByLayerId = seslRecoilDrawable.findDrawableByLayerId(R.id.mask);
                if (drawableFindDrawableByLayerId != null) {
                    drawableFindDrawableByLayerId.setTint(iM617a);
                } else {
                    seslRecoilDrawable.setTintBlendMode(BlendMode.HARD_LIGHT);
                    seslRecoilDrawable.setTint(iM617a);
                }
                seslRecoilDrawable.invalidateSelf();
                return;
            case 13:
                C6676i c6676i = (C6676i) obj;
                c6676i.getClass();
                c6676i.f29172d.setAlpha(((Float) value.getAnimatedValue()).floatValue());
                return;
            case 14:
                ObjectCaptureAnimator objectCaptureAnimator = ObjectCaptureAnimator.f11516a;
                ((ImageView) obj).setAlpha(((Float) AbstractC10177l0.m19437c(value, "animator", "null cannot be cast to non-null type kotlin.Float")).floatValue());
                return;
            case 15:
                ResizableCropView resizableCropView = (ResizableCropView) obj;
                int i14 = ResizableCropView.f16256F2;
                resizableCropView.getClass();
                resizableCropView.f16273k2 = ((Integer) value.getAnimatedValue()).intValue() << 24;
                resizableCropView.invalidate();
                return;
            case 16:
                int i15 = CountdownView.f14466q;
                int iIntValue = ((Integer) AbstractC10177l0.m19437c(value, "valueAnimator", "null cannot be cast to non-null type kotlin.Int")).intValue();
                TextView textView = ((CountdownView) obj).f14471e;
                if (textView == null) {
                    AbstractC6405j.m14283k("countdownText");
                    throw null;
                }
                float f12 = iIntValue;
                textView.setRenderEffect(RenderEffect.createBlurEffect(f12, f12, Shader.TileMode.DECAL));
                return;
            case 17:
                PathInterpolator pathInterpolator = ScrollCaptureUiAnimation.f14824b;
                ((Drawable) obj).setAlpha(((Integer) value.getAnimatedValue()).intValue());
                return;
            case 18:
                ((C10619y2) obj).invalidateSelf();
                return;
            case 19:
                ((C10496a3) obj).invalidateSelf();
                return;
            case 20:
                C10718w c10718w = (C10718w) obj;
                EnumC10687a enumC10687a = c10718w.f42751C2;
                if (enumC10687a == null) {
                    enumC10687a = AbstractC10693d.f42680a;
                }
                if (enumC10687a == EnumC10687a.ENABLED) {
                    c10718w.invalidateSelf();
                    return;
                }
                C3959e c3959e = c10718w.f42769h2;
                if (c3959e != null) {
                    c3959e.mo11396r(c10718w.f42764b.m12839a());
                    return;
                }
                return;
            case 21:
                C12009w0 c12009w0 = (C12009w0) obj;
                c12009w0.setAlpha(((Float) AbstractC10177l0.m19437c(value, "it", "null cannot be cast to non-null type kotlin.Float")).floatValue());
                Function0 function0 = c12009w0.f45771L;
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            default:
                PathInterpolator pathInterpolator2 = com.samsung.android.app.smartcapture.screenshot.toolbar.ToolbarAnimator.f15208a;
                AbstractC6405j.m14278f(value, "value");
                for (View view3 : (View[]) obj) {
                    Object animatedValue = value.getAnimatedValue();
                    AbstractC6405j.m14276d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    view3.setAlpha(((Float) animatedValue).floatValue());
                }
                return;
        }
    }
}
