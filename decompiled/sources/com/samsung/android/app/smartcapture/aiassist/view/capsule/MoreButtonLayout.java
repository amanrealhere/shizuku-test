package com.samsung.android.app.smartcapture.aiassist.view.capsule;

import af.ViewOnClickListenerC0248f;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.util.Supplier;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleColor;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.dialog.MoreMenuDrawHelper;
import com.samsung.android.app.smartcapture.aiassist.util.FocusStrokeUtil;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.view.ViewHelper;
import com.samsung.android.livetranslation.text.RunnableC2794a;
import com.samsung.android.sesl.AIPresenceView.AIPresenceViewPreset;
import com.samsung.android.sesl.AIPresenceView.PresetType;
import com.samsung.android.sesl.widget.AIPresenceView;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p112e5.C4193a;
import p522w9.AbstractC11227oc;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0017\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001f\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR.\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010-\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010\u0012\u001a\u0004\b+\u0010\u0014\"\u0004\b,\u0010\u0016R\u0017\u00103\u001a\u00020.8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102¨\u00064"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/view/capsule/MoreButtonLayout;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/view/View$OnTouchListener;", "l", "", "setOnTouchListener", "(Landroid/view/View$OnTouchListener;)V", "", "getMoreButtonWidth", "()I", "Ljava/lang/Runnable;", "a", "Ljava/lang/Runnable;", "getDismissCapsuleDialogCallback", "()Ljava/lang/Runnable;", "setDismissCapsuleDialogCallback", "(Ljava/lang/Runnable;)V", "dismissCapsuleDialogCallback", "Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/CapsuleColor;", "b", "Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/CapsuleColor;", "getDefaultCapsuleColor", "()Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/CapsuleColor;", "setDefaultCapsuleColor", "(Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/CapsuleColor;)V", "defaultCapsuleColor", "Landroidx/core/util/Supplier;", "", "Lcom/samsung/android/app/smartcapture/aiassist/model/capsule/Capsule;", "c", "Landroidx/core/util/Supplier;", "getCapsuleListSupplier", "()Landroidx/core/util/Supplier;", "setCapsuleListSupplier", "(Landroidx/core/util/Supplier;)V", "capsuleListSupplier", "d", "getOnServiceCloseCallback", "setOnServiceCloseCallback", "onServiceCloseCallback", "Lcom/samsung/android/app/smartcapture/baseutil/log/Logger;", "f", "Lcom/samsung/android/app/smartcapture/baseutil/log/Logger;", "getLog", "()Lcom/samsung/android/app/smartcapture/baseutil/log/Logger;", "log", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class MoreButtonLayout extends LinearLayout {

    /* JADX INFO: renamed from: s */
    public static final /* synthetic */ int f12811s = 0;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public Runnable dismissCapsuleDialogCallback;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public CapsuleColor defaultCapsuleColor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Supplier capsuleListSupplier;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Runnable onServiceCloseCallback;

    /* JADX INFO: renamed from: e */
    public MoreMenuDrawHelper f12816e;

    /* JADX INFO: renamed from: f */
    public final LoggerBase f12817f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MoreButtonLayout(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        AbstractC6405j.m14278f(context, "context");
    }

    public final Supplier getCapsuleListSupplier() {
        return this.capsuleListSupplier;
    }

    public final CapsuleColor getDefaultCapsuleColor() {
        return this.defaultCapsuleColor;
    }

    public final Runnable getDismissCapsuleDialogCallback() {
        return this.dismissCapsuleDialogCallback;
    }

    public final Logger getLog() {
        return this.f12817f;
    }

    public final int getMoreButtonWidth() {
        if (getVisibility() != 0) {
            return 0;
        }
        Resources resources = getResources();
        return (resources.getDimensionPixelSize(R.dimen.ai_select_capsule_margin_for_glow_effect) * 2) + resources.getDimensionPixelSize(R.dimen.ai_select_capsule_height_width);
    }

    public final Runnable getOnServiceCloseCallback() {
        return this.onServiceCloseCallback;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        ImageView imageView = (ImageView) findViewById(R.id.capture_ai_bottom_overflow_menu_icon);
        if (imageView != null) {
            imageView.setImageTintList(ColorStateList.valueOf(this.defaultCapsuleColor.f10764b));
        }
        setTooltipText(getContext().getString(R.string.ai_select_more_option_button));
    }

    public final void setCapsuleListSupplier(Supplier supplier) {
        AbstractC6405j.m14278f(supplier, "<set-?>");
        this.capsuleListSupplier = supplier;
    }

    public final void setDefaultCapsuleColor(CapsuleColor capsuleColor) {
        AbstractC6405j.m14278f(capsuleColor, "<set-?>");
        this.defaultCapsuleColor = capsuleColor;
    }

    public final void setDismissCapsuleDialogCallback(Runnable runnable) {
        AbstractC6405j.m14278f(runnable, "<set-?>");
        this.dismissCapsuleDialogCallback = runnable;
    }

    public final void setOnServiceCloseCallback(Runnable runnable) {
        AbstractC6405j.m14278f(runnable, "<set-?>");
        this.onServiceCloseCallback = runnable;
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener l11) {
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.capture_ai_bottom_overflow_menu);
        if (linearLayout != null) {
            linearLayout.setOnTouchListener(l11);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MoreButtonLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractC6405j.m14278f(context, "context");
        this.dismissCapsuleDialogCallback = new RunnableC2794a(5);
        this.defaultCapsuleColor = new CapsuleColor(context.getColor(R.color.capsule_background), context.getColor(R.color.capsule_tint_color), context.getColor(R.color.capsule_toggle_on_background), context.getColor(R.color.capsule_toggle_on_tint_color), context.getColor(R.color.capsule_ripple_background_color));
        this.capsuleListSupplier = new C4193a(16);
        this.onServiceCloseCallback = new RunnableC2794a(5);
        Logger.f13199a.getClass();
        this.f12817f = Logger.Companion.m6513b("MoreButtonLayout");
        setLayoutParams(new LinearLayout.LayoutParams(context.getResources().getDimensionPixelSize(R.dimen.ai_select_capsule_container_height), context.getResources().getDimensionPixelSize(R.dimen.ai_select_capsule_container_height)));
        boolean z9 = Rune.f13068j0;
        View viewInflate = View.inflate(context, z9 ? R.layout.ai_select_capsule_more_button_nudge : R.layout.ai_select_capsule_more_button_basic, this);
        if (z9) {
            AIPresenceView aIPresenceView = (AIPresenceView) viewInflate.findViewById(R.id.nudgeView);
            if (aIPresenceView != null) {
                AIPresenceView.Preset preset = AIPresenceViewPreset.INSTANCE.getPreset(PresetType.NUDGE);
                if (preset != null) {
                    aIPresenceView.setLightsViewData(preset.getLights(), preset.getViewData());
                }
                aIPresenceView.setClipToOutline(true);
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(R.attr.seslSmallTouchAnimator, typedValue, true);
                aIPresenceView.setStateListAnimator(AnimatorInflater.loadStateListAnimator(context, typedValue.resourceId));
            }
        } else {
            LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.capture_ai_bottom_overflow_menu);
            if (linearLayout != null) {
                linearLayout.setBackgroundDrawable(AbstractC11227oc.m20516a(context, R.drawable.ai_select_awesome_capsule_background));
            }
        }
        FocusStrokeUtil.f12431a.getClass();
        FocusStrokeUtil.m6087a(this, false);
        setOnClickListener(new ViewOnClickListenerC0248f(13, this));
        setContentDescription(context.getString(R.string.ai_select_more_option_button));
        ViewHelper.m6754a(this);
    }

    public /* synthetic */ MoreButtonLayout(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }
}
