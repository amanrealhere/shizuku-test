package com.samsung.android.app.smartcapture.aiassist.translate.contextual;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import bh.ViewOnClickListenerC1132b;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageOverlayHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.LayoutState;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.databinding.ActivityContextualTranslationBinding;
import com.samsung.android.app.smartcapture.aiassist.databinding.AiSelectLiveTranslateTipBinding;
import com.samsung.android.app.smartcapture.aiassist.util.PreferenceUtil;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import p083d4.AbstractC3883i0;
import p083d4.AbstractC3898n0;
import p083d4.C3896m1;
import p083d4.ViewTreeObserverOnPreDrawListenerC3897n;
import p301m3.C7141d;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11821o;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: renamed from: com.samsung.android.app.smartcapture.aiassist.translate.contextual.ContextualTranslationActivity$prepareOverlay$1$imageOverlayCallback$1$onSuccess$1 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.translate.contextual.ContextualTranslationActivity$prepareOverlay$1$imageOverlayCallback$1$onSuccess$1", m18691f = "ContextualTranslationActivity.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class C2313xc9b78ccd extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ ImageOverlayHelper f12392H;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f12393e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ContextualTranslationActivity f12394f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Bitmap f12395s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2313xc9b78ccd(int i11, ContextualTranslationActivity contextualTranslationActivity, Bitmap bitmap, ImageOverlayHelper imageOverlayHelper, Continuation continuation) {
        super(2, continuation);
        this.f12393e = i11;
        this.f12394f = contextualTranslationActivity;
        this.f12395s = bitmap;
        this.f12392H = imageOverlayHelper;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new C2313xc9b78ccd(this.f12393e, this.f12394f, this.f12395s, this.f12392H, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C2313xc9b78ccd c2313xc9b78ccd = (C2313xc9b78ccd) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        c2313xc9b78ccd.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        Unit unit = Unit.f28134a;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        if (this.f12393e != this.f12394f.f12363K2) {
            return unit;
        }
        Toast toast = this.f12394f.f12365M2;
        if (toast != null) {
            toast.cancel();
        }
        ContextualTranslationActivity contextualTranslationActivity = this.f12394f;
        contextualTranslationActivity.f12365M2 = null;
        Bitmap bitmap = this.f12395s;
        contextualTranslationActivity.m6061D();
        contextualTranslationActivity.f12356D2.m6065a();
        ActivityContextualTranslationBinding activityContextualTranslationBinding = contextualTranslationActivity.f12377u2;
        if (activityContextualTranslationBinding == null) {
            AbstractC6405j.m14283k("binding");
            throw null;
        }
        activityContextualTranslationBinding.f11940d.setVisibility(0);
        ActivityContextualTranslationBinding activityContextualTranslationBinding2 = contextualTranslationActivity.f12377u2;
        if (activityContextualTranslationBinding2 == null) {
            AbstractC6405j.m14283k("binding");
            throw null;
        }
        ImageView imageView = activityContextualTranslationBinding2.f11939c;
        imageView.setImageBitmap(bitmap);
        if (imageView.getVisibility() != 0 || imageView.getAlpha() != 1.0f) {
            ActivityContextualTranslationBinding activityContextualTranslationBinding3 = contextualTranslationActivity.f12377u2;
            if (activityContextualTranslationBinding3 == null) {
                AbstractC6405j.m14283k("binding");
                throw null;
            }
            contextualTranslationActivity.f12380x2 = activityContextualTranslationBinding3.f11939c;
            imageView.setAlpha(0.0f);
            imageView.setVisibility(0);
            imageView.animate().alpha(1.0f).setDuration(500L).start();
        }
        Rune.f13043a.getClass();
        if (Rune.m6390i()) {
            LiveTranslateFtuTooltip liveTranslateFtuTooltip = LiveTranslateFtuTooltip.f12415a;
            ActivityContextualTranslationBinding activityContextualTranslationBinding4 = contextualTranslationActivity.f12377u2;
            if (activityContextualTranslationBinding4 == null) {
                AbstractC6405j.m14283k("binding");
                throw null;
            }
            final FrameLayout frameLayout = activityContextualTranslationBinding4.f11937a;
            AbstractC6405j.m14277e(frameLayout, "getRoot(...)");
            liveTranslateFtuTooltip.getClass();
            if (((Boolean) Rune.f13042Z0.getValue()).booleanValue()) {
                Context context = frameLayout.getContext();
                PreferenceUtil preferenceUtil = PreferenceUtil.f12448a;
                AbstractC6405j.m14275c(context);
                preferenceUtil.getClass();
                if (!PreferenceUtil.m6100a(context).getBoolean("live_translate_tip_displayed", false) && frameLayout.findViewById(R.id.live_translate_tip) == null) {
                    View viewInflate = LayoutInflater.from(context).inflate(R.layout.ai_select_live_translate_tip, (ViewGroup) frameLayout, false);
                    final FrameLayout frameLayout2 = (FrameLayout) viewInflate;
                    int i11 = R.id.live_translate_tip_close;
                    FrameLayout frameLayout3 = (FrameLayout) AbstractC11821o.m21127a(viewInflate, R.id.live_translate_tip_close);
                    if (frameLayout3 != null) {
                        i11 = R.id.live_translate_tip_illustration;
                        ImageView imageView2 = (ImageView) AbstractC11821o.m21127a(viewInflate, R.id.live_translate_tip_illustration);
                        if (imageView2 != null) {
                            i11 = R.id.live_translate_tip_message;
                            if (((TextView) AbstractC11821o.m21127a(viewInflate, R.id.live_translate_tip_message)) != null) {
                                i11 = R.id.live_translate_tip_scroll;
                                if (((ScrollView) AbstractC11821o.m21127a(viewInflate, R.id.live_translate_tip_scroll)) != null) {
                                    i11 = R.id.live_translate_tip_title;
                                    if (((TextView) AbstractC11821o.m21127a(viewInflate, R.id.live_translate_tip_title)) != null) {
                                        frameLayout3.setOnClickListener(new ViewOnClickListenerC1132b(2, frameLayout, new AiSelectLiveTranslateTipBinding(frameLayout2, frameLayout3, imageView2)));
                                        frameLayout2.setAlpha(0.0f);
                                        frameLayout2.setVisibility(0);
                                        frameLayout.addView(frameLayout2);
                                        if (ValueAnimator.areAnimatorsEnabled()) {
                                            Drawable drawable = imageView2.getDrawable();
                                            final AnimatedVectorDrawable animatedVectorDrawable = drawable instanceof AnimatedVectorDrawable ? (AnimatedVectorDrawable) drawable : null;
                                            if (animatedVectorDrawable != null) {
                                                animatedVectorDrawable.registerAnimationCallback(new Animatable2.AnimationCallback() { // from class: com.samsung.android.app.smartcapture.aiassist.translate.contextual.LiveTranslateFtuTooltip$startIllustrationAnimation$1
                                                    @Override // android.graphics.drawable.Animatable2.AnimationCallback
                                                    public final void onAnimationEnd(Drawable drawable2) {
                                                        AbstractC6405j.m14278f(drawable2, "drawable");
                                                        animatedVectorDrawable.start();
                                                    }
                                                });
                                                imageView2.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.samsung.android.app.smartcapture.aiassist.translate.contextual.LiveTranslateFtuTooltip$startIllustrationAnimation$2
                                                    @Override // android.view.View.OnAttachStateChangeListener
                                                    public final void onViewAttachedToWindow(View view) {
                                                        AbstractC6405j.m14278f(view, "view");
                                                    }

                                                    @Override // android.view.View.OnAttachStateChangeListener
                                                    public final void onViewDetachedFromWindow(View view) {
                                                        AbstractC6405j.m14278f(view, "view");
                                                        AnimatedVectorDrawable animatedVectorDrawable2 = animatedVectorDrawable;
                                                        animatedVectorDrawable2.clearAnimationCallbacks();
                                                        animatedVectorDrawable2.stop();
                                                    }
                                                });
                                                animatedVectorDrawable.start();
                                            }
                                        }
                                        ViewTreeObserverOnPreDrawListenerC3897n.m11314a(frameLayout2, new Runnable(frameLayout2, frameLayout, frameLayout2) { // from class: com.samsung.android.app.smartcapture.aiassist.translate.contextual.LiveTranslateFtuTooltip$centerVerticallyExcludingSystemBars$$inlined$doOnPreDraw$1

                                            /* JADX INFO: renamed from: a */
                                            public final /* synthetic */ FrameLayout f12416a;

                                            /* JADX INFO: renamed from: b */
                                            public final /* synthetic */ FrameLayout f12417b;

                                            {
                                                this.f12416a = frameLayout;
                                                this.f12417b = frameLayout2;
                                            }

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                                                FrameLayout frameLayout4 = this.f12416a;
                                                C3896m1 c3896m1M11290a = AbstractC3883i0.m11290a(frameLayout4);
                                                C7141d c7141dMo11295g = c3896m1M11290a != null ? c3896m1M11290a.f20458a.mo11295g(519) : null;
                                                int i12 = c7141dMo11295g != null ? c7141dMo11295g.f30401b : 0;
                                                int i13 = c7141dMo11295g != null ? c7141dMo11295g.f30403d : 0;
                                                int height = (frameLayout4.getHeight() - i12) - i13;
                                                FrameLayout frameLayout5 = this.f12417b;
                                                ViewGroup.LayoutParams layoutParams = frameLayout5.getLayoutParams();
                                                AbstractC6405j.m14276d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                                                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                                                int height2 = (height - frameLayout5.getHeight()) / 2;
                                                layoutParams2.topMargin = i12 + (height2 >= 0 ? height2 : 0);
                                                layoutParams2.bottomMargin = i13;
                                                frameLayout5.setLayoutParams(layoutParams2);
                                            }
                                        });
                                        if (!PreferenceUtil.m6100a(context).getBoolean("live_translate_tip_displayed", false)) {
                                            SharedPreferences.Editor editorEdit = PreferenceUtil.m6100a(context).edit();
                                            editorEdit.putBoolean("live_translate_tip_displayed", true).apply();
                                            editorEdit.apply();
                                        }
                                        frameLayout2.animate().alpha(1.0f).setDuration(200L).start();
                                    }
                                }
                            }
                        }
                    }
                    throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i11)));
                }
            }
        }
        ImageOverlayHelper imageOverlayHelper = this.f12392H;
        LayoutState layoutState = this.f12394f.f12366N2;
        if (layoutState == null) {
            layoutState = LayoutState.LANGUAGE_CHANGE_LAYOUT;
        }
        imageOverlayHelper.invalidateLangManageLayout(layoutState);
        this.f12394f.f12366N2 = null;
        return unit;
    }
}
