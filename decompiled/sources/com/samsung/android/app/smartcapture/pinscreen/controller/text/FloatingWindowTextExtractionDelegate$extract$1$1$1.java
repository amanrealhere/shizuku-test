package com.samsung.android.app.smartcapture.pinscreen.controller.text;

import af.ViewOnClickListenerC0248f;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.airbnb.lottie.LottieAnimationView;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.view.ViewHelper;
import com.samsung.android.app.smartcapture.pinscreen.view.ThumbnailView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.CoroutineScope;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.pinscreen.controller.text.FloatingWindowTextExtractionDelegate$extract$1$1$1", m18691f = "FloatingWindowTextExtractionDelegate.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class FloatingWindowTextExtractionDelegate$extract$1$1$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Ref$BooleanRef f13702e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ TextExtractionHelper$executeTextExtractionAsyncTask$1 f13703f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatingWindowTextExtractionDelegate$extract$1$1$1(Ref$BooleanRef ref$BooleanRef, TextExtractionHelper$executeTextExtractionAsyncTask$1 textExtractionHelper$executeTextExtractionAsyncTask$1, Continuation continuation) {
        super(2, continuation);
        this.f13702e = ref$BooleanRef;
        this.f13703f = textExtractionHelper$executeTextExtractionAsyncTask$1;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new FloatingWindowTextExtractionDelegate$extract$1$1$1(this.f13702e, this.f13703f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        FloatingWindowTextExtractionDelegate$extract$1$1$1 floatingWindowTextExtractionDelegate$extract$1$1$1 = (FloatingWindowTextExtractionDelegate$extract$1$1$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        floatingWindowTextExtractionDelegate$extract$1$1$1.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        this.f13702e.f28135a = true;
        final TextExtractionHelper textExtractionHelper = this.f13703f.f13738a;
        FloatingWindowTextExtractionDelegate floatingWindowTextExtractionDelegate = textExtractionHelper.f13728l;
        ImageView imageView = textExtractionHelper.f13723g;
        ThumbnailView thumbnailView = textExtractionHelper.f13719c;
        Context context = textExtractionHelper.f13717a;
        View view = textExtractionHelper.f13730n;
        AbstractC6405j.m14275c(floatingWindowTextExtractionDelegate);
        if (!floatingWindowTextExtractionDelegate.m6980a()) {
            textExtractionHelper.f13733q = true;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.pin_ui_container_width);
            View viewFindViewById = thumbnailView.findViewById(R.id.floating_menu_container);
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            AbstractC6405j.m14276d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.width = dimensionPixelSize;
            viewFindViewById.setLayoutParams(layoutParams2);
            View view2 = textExtractionHelper.f13724h;
            AbstractC6405j.m14275c(view2);
            if (view2.getVisibility() == 0) {
                view.setVisibility(0);
                imageView.setColorFilter(context.getColor(R.color.pin_to_screen_text_extraction_unchecked_color));
            }
            final LottieAnimationView lottieAnimationView = (LottieAnimationView) thumbnailView.findViewById(R.id.animation_view);
            ViewHelper.m6758e(0L).setAnimationListener(new Animation.AnimationListener() { // from class: com.samsung.android.app.smartcapture.pinscreen.controller.text.TextExtractionHelper$executeTextExtractionAsyncTask$1$onTextDetected$1
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    lottieAnimationView.m3558d();
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation) {
                    if (textExtractionHelper.f13726j) {
                        lottieAnimationView.setAnimation("ic_text_scan_dark.json");
                    }
                }
            });
            lottieAnimationView.f6763e.f42764b.addListener(new AnimatorListenerAdapter() { // from class: com.samsung.android.app.smartcapture.pinscreen.controller.text.TextExtractionHelper$executeTextExtractionAsyncTask$1$onTextDetected$2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    AbstractC6405j.m14278f(animation, "animation");
                    lottieAnimationView.setVisibility(8);
                    textExtractionHelper.f13730n.setVisibility(0);
                }
            });
            imageView.setVisibility(0);
            view.setVisibility(0);
            view.setOnClickListener(new ViewOnClickListenerC0248f(11, textExtractionHelper));
        }
        return Unit.f28134a;
    }
}
