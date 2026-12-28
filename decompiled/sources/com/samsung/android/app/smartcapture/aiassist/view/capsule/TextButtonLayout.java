package com.samsung.android.app.smartcapture.aiassist.view.capsule;

import af.ViewOnClickListenerC0248f;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.util.OutGlowCapsuleHelper;
import com.samsung.android.app.smartcapture.aiassist.util.FocusStrokeUtil;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.view.ListSeparatorUtil;
import com.samsung.android.app.smartcapture.baseutil.view.ViewHelper;
import com.samsung.android.sesl.AIPresenceView.AIPresenceViewPreset;
import com.samsung.android.sesl.AIPresenceView.PresetType;
import com.samsung.android.sesl.widget.AIPresenceView;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p008a7.RunnableC0129f;
import p522w9.AbstractC11227oc;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\"\u0010\u0014\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0019\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R$\u0010\"\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010&\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001d\u001a\u0004\b$\u0010\u001f\"\u0004\b%\u0010!¨\u0006'"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/view/capsule/TextButtonLayout;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "getTextButtonLayoutWidth", "()I", "Lcom/airbnb/lottie/LottieAnimationView;", "c", "Lcom/airbnb/lottie/LottieAnimationView;", "getAnimationView", "()Lcom/airbnb/lottie/LottieAnimationView;", "animationView", "", "d", "Z", "isDisplayed", "()Z", "setDisplayed", "(Z)V", "e", "isChecked", "setChecked", "Landroid/view/View$OnClickListener;", "f", "Landroid/view/View$OnClickListener;", "getOnListener", "()Landroid/view/View$OnClickListener;", "setOnListener", "(Landroid/view/View$OnClickListener;)V", "onListener", "s", "getOffListener", "setOffListener", "offListener", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TextButtonLayout extends LinearLayout {

    /* JADX INFO: renamed from: a */
    public final LinearLayout f12818a;

    /* JADX INFO: renamed from: b */
    public final ImageView f12819b;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final LottieAnimationView animationView;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean isDisplayed;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean isChecked;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public View.OnClickListener onListener;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public View.OnClickListener offListener;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TextButtonLayout(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        AbstractC6405j.m14278f(context, "context");
    }

    /* JADX INFO: renamed from: a */
    public final void m6181a(int i11, int i12) {
        this.f12818a.setBackgroundDrawable(AbstractC11227oc.m20516a(getContext(), i11));
        ImageView imageView = this.f12819b;
        imageView.setImageTintList(ColorStateList.valueOf(imageView.getContext().getColor(i12)));
        if (!Rune.f13068j0) {
            this.f12818a.setElevation(getResources().getDimension(R.dimen.ai_select_capsule_elevation));
            return;
        }
        if (this.f12818a.getVisibility() == 0) {
            if (this.isChecked) {
                OutGlowCapsuleHelper.f11277a.m5810b(this.f12818a);
                this.f12818a.setElevation(getResources().getDimension(R.dimen.ai_select_capsule_elevation));
                return;
            }
            OutGlowCapsuleHelper outGlowCapsuleHelper = OutGlowCapsuleHelper.f11277a;
            LinearLayout view = this.f12818a;
            synchronized (outGlowCapsuleHelper) {
                AbstractC6405j.m14278f(view, "view");
                view.post(new RunnableC0129f(22, view, view));
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m6182b() {
        if (this.isChecked) {
            m6181a(R.drawable.ai_select_button_toggle_on_background, R.color.ai_select_checked_text_tint);
        } else if (Rune.f13068j0) {
            this.f12818a.setBackgroundDrawable(new ColorDrawable(0));
            this.f12819b.setImageTintList(ColorStateList.valueOf(getContext().getColor(R.color.ai_select_text_tint_unchecked)));
            AIPresenceView aIPresenceView = (AIPresenceView) findViewById(R.id.nudgeView);
            if (aIPresenceView != null) {
                AIPresenceView.Preset preset = AIPresenceViewPreset.INSTANCE.getPreset(PresetType.NUDGE);
                if (preset != null) {
                    aIPresenceView.setLightsViewData(preset.getLights(), preset.getViewData());
                }
                aIPresenceView.setClipToOutline(true);
                TypedValue typedValue = new TypedValue();
                aIPresenceView.getContext().getTheme().resolveAttribute(R.attr.seslSmallTouchAnimator, typedValue, true);
                aIPresenceView.setStateListAnimator(AnimatorInflater.loadStateListAnimator(aIPresenceView.getContext(), typedValue.resourceId));
            }
        } else {
            m6181a(R.drawable.ai_select_awesome_capsule_background, R.color.ai_select_text_tint_unchecked);
        }
        Context context = getContext();
        if (context != null) {
            String string = context.getString(R.string.vision_text_extract_text);
            AbstractC6405j.m14277e(string, "getString(...)");
            String string2 = this.isChecked ? context.getString(R.string.acc_opt_selected) : context.getString(R.string.acc_opt_not_selected);
            AbstractC6405j.m14275c(string2);
            String strM6734a = ListSeparatorUtil.m6734a(ListSeparatorUtil.f13462a);
            setTooltipText(string + strM6734a + string2);
            setContentDescription(string + strM6734a + string2);
            ViewHelper.m6754a(this);
        }
    }

    public final LottieAnimationView getAnimationView() {
        return this.animationView;
    }

    public final View.OnClickListener getOffListener() {
        return this.offListener;
    }

    public final View.OnClickListener getOnListener() {
        return this.onListener;
    }

    public final int getTextButtonLayoutWidth() {
        if (!this.isDisplayed) {
            return 0;
        }
        return (getContext().getResources().getDimensionPixelSize(R.dimen.ai_select_capsule_margin_for_glow_effect) * 2) + getContext().getResources().getDimensionPixelSize(R.dimen.ai_select_capsule_height_width);
    }

    public final void setChecked(boolean z9) {
        this.isChecked = z9;
    }

    public final void setDisplayed(boolean z9) {
        this.isDisplayed = z9;
    }

    public final void setOffListener(View.OnClickListener onClickListener) {
        this.offListener = onClickListener;
    }

    public final void setOnListener(View.OnClickListener onClickListener) {
        this.onListener = onClickListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextButtonLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractC6405j.m14278f(context, "context");
        View viewInflate = View.inflate(context, Rune.f13068j0 ? R.layout.ai_select_capsule_text_button_nudge : R.layout.ai_select_capsule_text_button_basic, this);
        View viewFindViewById = viewInflate.findViewById(R.id.text_button);
        AbstractC6405j.m14277e(viewFindViewById, "findViewById(...)");
        this.f12818a = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.text_icon);
        AbstractC6405j.m14277e(viewFindViewById2, "findViewById(...)");
        this.f12819b = (ImageView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.ai_select_t_button_lottie);
        AbstractC6405j.m14277e(viewFindViewById3, "findViewById(...)");
        this.animationView = (LottieAnimationView) viewFindViewById3;
        Rune.f13043a.getClass();
        m6182b();
        FocusStrokeUtil.f12431a.getClass();
        FocusStrokeUtil.m6087a(viewInflate, false);
        viewInflate.setOnClickListener(new ViewOnClickListenerC0248f(14, this));
    }

    public /* synthetic */ TextButtonLayout(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }
}
