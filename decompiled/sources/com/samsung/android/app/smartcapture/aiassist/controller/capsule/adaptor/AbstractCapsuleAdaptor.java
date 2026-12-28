package com.samsung.android.app.smartcapture.aiassist.controller.capsule.adaptor;

import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleAnimationHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleColor;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.usage.CapsuleUsageManager;
import com.samsung.android.app.smartcapture.aiassist.p061vi.AiSelectAnimator;
import com.samsung.android.app.smartcapture.aiassist.util.CapsuleAnimator;
import com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics.UserInteractionIAManager;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sesl.AIPresenceView.AIPresenceViewPreset;
import com.samsung.android.sesl.AIPresenceView.PresetType;
import com.samsung.android.sesl.widget.AIPresenceView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p527wj.RunnableC11458c;
import p552xg.RunnableC12025b;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/adaptor/AbstractCapsuleAdaptor;", "", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class AbstractCapsuleAdaptor {

    /* JADX INFO: renamed from: a */
    public final Context f10860a;

    /* JADX INFO: renamed from: b */
    public final Runnable f10861b;

    /* JADX INFO: renamed from: c */
    public final Function1 f10862c;

    /* JADX INFO: renamed from: d */
    public long f10863d;

    /* JADX INFO: renamed from: e */
    public CapsuleAnimationHandler f10864e;

    /* JADX INFO: renamed from: f */
    public final CapsuleUsageManager f10865f;

    /* JADX INFO: renamed from: g */
    public boolean f10866g;

    /* JADX INFO: renamed from: h */
    public final CapsuleColor f10867h;

    /* JADX INFO: renamed from: i */
    public BasicCapsuleView f10868i;

    /* JADX INFO: renamed from: j */
    public float f10869j;

    /* JADX INFO: renamed from: k */
    public float f10870k;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/adaptor/AbstractCapsuleAdaptor$Companion;", "", "<init>", "()V", "PIXEL_CORRECTION", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public AbstractCapsuleAdaptor(Context context, Runnable onServiceCloseCallback, Function1 onCapsuleExecuteCallback) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(onServiceCloseCallback, "onServiceCloseCallback");
        AbstractC6405j.m14278f(onCapsuleExecuteCallback, "onCapsuleExecuteCallback");
        this.f10860a = context;
        this.f10861b = onServiceCloseCallback;
        this.f10862c = onCapsuleExecuteCallback;
        this.f10865f = new CapsuleUsageManager(context);
        this.f10867h = new CapsuleColor(context.getColor(R.color.capsule_background), context.getColor(R.color.capsule_tint_color), context.getColor(R.color.capsule_toggle_on_background), context.getColor(R.color.capsule_toggle_on_tint_color), context.getColor(R.color.capsule_ripple_background_color));
        this.f10869j = Float.MAX_VALUE;
        this.f10870k = Float.MAX_VALUE;
    }

    /* JADX INFO: renamed from: e */
    public static void m5708e(BasicCapsuleView basicCapsuleView) {
        AIPresenceView aIPresenceView;
        if (!Rune.f13068j0 || (aIPresenceView = (AIPresenceView) basicCapsuleView.findViewById(R.id.nudgeView)) == null) {
            return;
        }
        AIPresenceView.Preset preset = AIPresenceViewPreset.INSTANCE.getPreset(PresetType.NUDGE);
        if (preset != null) {
            aIPresenceView.setLightsViewData(preset.getLights(), preset.getViewData());
        }
        aIPresenceView.setClipToOutline(true);
        TypedValue typedValue = new TypedValue();
        aIPresenceView.getContext().getTheme().resolveAttribute(R.attr.seslSmallTouchAnimator, typedValue, true);
        aIPresenceView.setStateListAnimator(AnimatorInflater.loadStateListAnimator(aIPresenceView.getContext(), typedValue.resourceId));
    }

    /* JADX INFO: renamed from: i */
    public static Rect m5709i(BasicCapsuleView basicCapsuleView, Rect rect) {
        ViewGroup.LayoutParams layoutParams = basicCapsuleView.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return new Rect(rect);
        }
        int i11 = layoutParams2.leftMargin;
        return new Rect(i11, layoutParams2.topMargin, rect.width() + i11, rect.height() + layoutParams2.topMargin);
    }

    /* JADX INFO: renamed from: d */
    public final void m5710d(ViewGroup capsuleView, TextView textView) {
        AbstractC6405j.m14278f(capsuleView, "capsuleView");
        if (textView != null) {
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.semSetHoverPopupType(0);
            textView.setMaxWidth((int) (this.f10869j - mo5714o(capsuleView)));
        }
    }

    /* JADX INFO: renamed from: f */
    public void mo5711f(FrameLayout capsuleLayout, BasicCapsuleView basicCapsuleView, Rect rect) {
        AbstractC6405j.m14278f(capsuleLayout, "capsuleLayout");
        capsuleLayout.addView(basicCapsuleView);
        ViewGroup.LayoutParams layoutParams = basicCapsuleView.getLayoutParams();
        AbstractC6405j.m14276d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.leftMargin = rect.left;
        layoutParams2.topMargin = rect.top;
        basicCapsuleView.setLayoutParams(layoutParams2);
        if (capsuleLayout.getWidth() != 0 && capsuleLayout.getHeight() != 0) {
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            basicCapsuleView.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            ViewGroup.LayoutParams layoutParams3 = basicCapsuleView.getLayoutParams();
            AbstractC6405j.m14276d(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
            int i11 = layoutParams4.leftMargin;
            int width = capsuleLayout.getWidth() - basicCapsuleView.getMeasuredWidth();
            if (i11 > width) {
                i11 = width;
            }
            if (i11 < 0) {
                i11 = 0;
            }
            layoutParams4.leftMargin = i11;
            int i12 = layoutParams4.topMargin;
            int height = capsuleLayout.getHeight() - basicCapsuleView.getMeasuredHeight();
            if (i12 > height) {
                i12 = height;
            }
            layoutParams4.topMargin = i12 >= 0 ? i12 : 0;
            basicCapsuleView.setLayoutParams(layoutParams4);
        }
        this.f10864e = new CapsuleAnimationHandler(this.f10860a, basicCapsuleView, mo5716q());
        this.f10866g = true;
        m5719v(basicCapsuleView);
    }

    /* JADX INFO: renamed from: g */
    public void mo5712g(LinearLayout capsuleLayout, BasicCapsuleView basicCapsuleView, int i11) {
        AbstractC6405j.m14278f(capsuleLayout, "capsuleLayout");
        capsuleLayout.addView(basicCapsuleView, i11);
        this.f10864e = new CapsuleAnimationHandler(this.f10860a, basicCapsuleView, mo5716q());
        this.f10866g = true;
        m5719v(basicCapsuleView);
    }

    /* JADX INFO: renamed from: h */
    public abstract BasicCapsuleView mo5546h(LinearLayout linearLayout, int i11);

    /* JADX INFO: renamed from: j */
    public abstract String mo5547j();

    /* JADX INFO: renamed from: k */
    public abstract Runnable mo5548k();

    /* JADX INFO: renamed from: l */
    public abstract String mo5549l();

    /* JADX INFO: renamed from: m */
    public int mo5713m(View capsuleView) {
        LinearLayout linearLayout;
        AbstractC6405j.m14278f(capsuleView, "capsuleView");
        if (Rune.f12992A0 && (linearLayout = (LinearLayout) capsuleView.findViewById(R.id.capture_ai_capsule_expand_layout)) != null && linearLayout.getVisibility() == 0) {
            return this.f10860a.getResources().getDimensionPixelSize(R.dimen.ai_select_capsule_expand_icon_size);
        }
        return 0;
    }

    /* JADX INFO: renamed from: n */
    public abstract Uri mo5550n();

    /* JADX INFO: renamed from: o */
    public int mo5714o(View capsuleView) {
        AbstractC6405j.m14278f(capsuleView, "capsuleView");
        int iMo5716q = mo5716q();
        int iMo5713m = mo5713m(capsuleView);
        Context context = this.f10860a;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.ai_select_capsule_margin_between_image_text);
        return iMo5716q + iMo5713m + dimensionPixelSize + context.getResources().getDimensionPixelSize(R.dimen.ai_select_capsule_margin_end) + (context.getResources().getDimensionPixelSize(R.dimen.ai_select_capsule_margin_for_glow_effect) * 2) + 1;
    }

    /* JADX INFO: renamed from: p */
    public final float m5715p(View capsuleView) {
        TextPaint paint;
        AbstractC6405j.m14278f(capsuleView, "capsuleView");
        TextView textView = (TextView) capsuleView.findViewById(R.id.capture_ai_bottom_action_text);
        return ((textView == null || (paint = textView.getPaint()) == null) ? 0.0f : paint.measureText(textView.getText().toString())) + mo5714o(capsuleView);
    }

    /* JADX INFO: renamed from: q */
    public int mo5716q() {
        return this.f10860a.getResources().getDimensionPixelSize(R.dimen.ai_select_capsule_height_width);
    }

    /* JADX INFO: renamed from: r */
    public final float m5717r(BasicCapsuleView capsuleView) {
        AbstractC6405j.m14278f(capsuleView, "capsuleView");
        float fM5715p = m5715p(capsuleView);
        float f11 = this.f10869j;
        return f11 == Float.MAX_VALUE ? fM5715p : Math.min(fM5715p, f11);
    }

    /* JADX INFO: renamed from: s */
    public abstract String mo5551s();

    /* JADX INFO: renamed from: t */
    public abstract void mo5552t();

    /* JADX INFO: renamed from: u */
    public void mo5718u() {
        UserInteractionIAManager.f12865g.getClass();
        Context context = this.f10860a;
        UserInteractionIAManager.Companion.m6210a(context).m6208c(mo5549l());
        UserInteractionIAManager.Companion.m6210a(context).m6209d(mo5547j());
        mo5552t();
    }

    /* JADX INFO: renamed from: v */
    public final void m5719v(BasicCapsuleView basicCapsuleView) {
        if (m5715p(basicCapsuleView) > this.f10869j) {
            m5710d(basicCapsuleView, (TextView) basicCapsuleView.findViewById(R.id.capture_ai_bottom_action_text));
        }
        CapsuleAnimationHandler capsuleAnimationHandler = this.f10864e;
        if (capsuleAnimationHandler == null) {
            AbstractC6405j.m14283k("capsuleAnimationHandler");
            throw null;
        }
        TextView textView = capsuleAnimationHandler.f10732c;
        View viewFindViewById = basicCapsuleView.findViewById(R.id.capture_ai_bottom_action);
        AbstractC6405j.m14277e(viewFindViewById, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById;
        float fM5717r = m5717r(basicCapsuleView) - (this.f10860a.getResources().getDimensionPixelSize(R.dimen.ai_select_capsule_margin_for_glow_effect) * 2);
        View view = capsuleAnimationHandler.f10730a;
        if (view instanceof EntityCapsuleView) {
            CapsuleAnimator.f12423a.getClass();
            CapsuleAnimator.f12424b.m6514d(AbstractC2834b.m8492i("start show animation, entity's content title = ", ((EntityCapsuleView) view).getContentTitle()), new Object[0]);
        } else if (textView != null) {
            CapsuleAnimator.f12423a.getClass();
            CapsuleAnimator.f12424b.m6514d("start show animation, title = " + ((Object) textView.getText()), new Object[0]);
        }
        linearLayout.setAlpha(0.0f);
        if (textView != null) {
            textView.setAlpha(0.0f);
        }
        capsuleAnimationHandler.f10733d = new AnimatorSet();
        AiSelectAnimator.f12476a.getClass();
        if (AiSelectAnimator.f12480e) {
            if (textView != null) {
                textView.setAlpha(1.0f);
            }
            linearLayout.post(new RunnableC11458c(3, capsuleAnimationHandler, linearLayout));
        } else {
            int i11 = (int) fM5717r;
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            layoutParams.width = capsuleAnimationHandler.f10731b;
            linearLayout.setLayoutParams(layoutParams);
            linearLayout.post(new RunnableC12025b(capsuleAnimationHandler, false, i11, linearLayout));
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m5720w(LinearLayout linearLayout) {
        float fM5715p = m5715p(linearLayout);
        float f11 = this.f10870k;
        float f12 = this.f10869j;
        if (f11 > f12 || fM5715p > f12) {
            m5710d(linearLayout, (TextView) linearLayout.findViewById(R.id.capture_ai_bottom_action_text));
        }
        CapsuleAnimationHandler capsuleAnimationHandler = this.f10864e;
        if (capsuleAnimationHandler == null) {
            AbstractC6405j.m14283k("capsuleAnimationHandler");
            throw null;
        }
        TextView textView = capsuleAnimationHandler.f10732c;
        float fMin = Math.min(fM5715p, this.f10869j) - (this.f10860a.getResources().getDimensionPixelSize(R.dimen.ai_select_capsule_margin_for_glow_effect) * 2);
        AnimatorSet animatorSet = capsuleAnimationHandler.f10733d;
        if (animatorSet == null) {
            AbstractC6405j.m14283k("animationSet");
            throw null;
        }
        animatorSet.cancel();
        linearLayout.setAlpha(0.0f);
        if (textView != null) {
            textView.setAlpha(0.0f);
        }
        AiSelectAnimator.f12476a.getClass();
        boolean z9 = AiSelectAnimator.f12480e;
        CapsuleAnimator.f12423a.getClass();
        LoggerBase loggerBase = CapsuleAnimator.f12424b;
        boolean z11 = linearLayout.getVisibility() == 0;
        loggerBase.m6514d("updateAnimation : start, visibility = " + z11 + ", suggested width = " + capsuleAnimationHandler.f10730a + ", animation reduced = " + z9, new Object[0]);
        if (!z9) {
            linearLayout.post(new RunnableC12025b(capsuleAnimationHandler, true, (int) fMin, linearLayout));
            return;
        }
        if (textView != null) {
            textView.setAlpha(1.0f);
        }
        linearLayout.post(new RunnableC11458c(3, capsuleAnimationHandler, linearLayout));
    }
}
