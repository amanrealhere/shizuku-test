package com.samsung.android.app.sdk.deepsky.textextraction.capsule.p057ui;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.app.sdk.deepsky.textextraction.R$dimen;
import com.samsung.android.app.sdk.deepsky.textextraction.R$id;
import com.samsung.android.app.sdk.deepsky.textextraction.util.AnimationUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J7\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u001a\u0010\u001bJ7\u0010 \u001a\u0004\u0018\u00010\u00152\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\f¢\u0006\u0004\b \u0010!J\u001d\u0010\"\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u0004¢\u0006\u0004\b\"\u0010#¨\u0006$"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/ui/TextCapsuleAnimator;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/util/AnimationUtil;", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/animation/ObjectAnimator;", "getShowAlphaAnimator", "(Landroid/view/View;)Landroid/animation/ObjectAnimator;", "getHideAlphaAnimator", "Landroid/content/Context;", "context", "", "resId", "getPixelSize", "(Landroid/content/Context;I)I", "capsuleView", "Landroid/widget/TextView;", "titleView", "", "hasSingleItemOnly", "Landroid/animation/AnimatorSet;", "getShowAnimation", "(Landroid/content/Context;Landroid/view/View;Landroid/widget/TextView;Z)Landroid/animation/AnimatorSet;", "Landroid/widget/ImageView;", "iconView", "getHideAnimation", "(Landroid/content/Context;Landroid/view/View;Landroid/widget/TextView;Landroid/widget/ImageView;Z)Landroid/animation/AnimatorSet;", "capsuleListViewWidth", "capsuleListView", "maxHeight", CaptureRoutineContract.Tool.PARAM_SIZE, "showMoreCapsuleListAnimation", "(Landroid/content/Context;ILandroid/view/View;II)Landroid/animation/AnimatorSet;", "hideMoreCapsuleListAnimation", "(Landroid/content/Context;Landroid/view/View;)Landroid/animation/AnimatorSet;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class TextCapsuleAnimator extends AnimationUtil {
    public static final TextCapsuleAnimator INSTANCE = new TextCapsuleAnimator();

    private TextCapsuleAnimator() {
    }

    private final ObjectAnimator getHideAlphaAnimator(View view) {
        return AnimationUtil.getViewAlphaAnimator$default(this, view, 1.0f, 0.0f, 200L, 0L, null, null, 112, null);
    }

    private final int getPixelSize(Context context, int resId) {
        return context.getResources().getDimensionPixelSize(resId);
    }

    private final ObjectAnimator getShowAlphaAnimator(View view) {
        return AnimationUtil.getViewAlphaAnimator$default(this, view, 0.0f, 1.0f, 200L, 0L, null, null, 112, null);
    }

    public final AnimatorSet getHideAnimation(Context context, final View capsuleView, TextView titleView, final ImageView iconView, boolean hasSingleItemOnly) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(capsuleView, "capsuleView");
        AbstractC6405j.m14278f(titleView, "titleView");
        AbstractC6405j.m14278f(iconView, "iconView");
        Log.d("TextCapsuleAnimator", "Building hide collapse animation for capsule");
        int iMin = Math.min(((int) titleView.getPaint().measureText(titleView.getText().toString())) + 1, getPixelSize(context, R$dimen.capsule_extract_text_action_expanded_max_width));
        int pixelSize = getPixelSize(context, R$dimen.capsule_extract_text_action_view_expanded_margin_start);
        int pixelSize2 = getPixelSize(context, R$dimen.capsule_extract_text_action_view_height);
        int pixelSize3 = iMin + pixelSize + pixelSize2 + (!hasSingleItemOnly ? getPixelSize(context, R$dimen.capsule_extract_text_action_icon_width_height) + getPixelSize(context, R$dimen.capsule_extract_text_action_margin_between_text_more_icon) : 0) + 1;
        AbstractC10177l0.m19454t(pixelSize3, "Final capsule width: ", "TextCapsuleAnimator");
        LinearLayout linearLayout = (LinearLayout) capsuleView.findViewById(R$id.expandable_capsule_more_icon_layout);
        linearLayout.setAlpha(1.0f);
        ObjectAnimator viewAlphaAnimator$default = AnimationUtil.getViewAlphaAnimator$default(this, linearLayout, 1.0f, 0.0f, 100L, 0L, null, null, 112, null);
        ObjectAnimator textViewAlphaAnimator$default = AnimationUtil.getTextViewAlphaAnimator$default(this, titleView, 1.0f, 0.0f, 100L, 0L, null, 48, null);
        float translationX = capsuleView.getTranslationX();
        float pixelSize4 = (pixelSize - getPixelSize(context, R$dimen.capsule_extract_text_action_view_icon_margin)) + 1;
        View viewFindViewById = capsuleView.findViewById(R$id.expandable_capsule_item_icon);
        AbstractC6405j.m14277e(viewFindViewById, "findViewById(...)");
        ObjectAnimator moveXByAnimator$default = AnimationUtil.getMoveXByAnimator$default(this, viewFindViewById, translationX, translationX - pixelSize4, 200L, null, 16, null);
        ValueAnimator valueAnimatorAlongWidth$default = AnimationUtil.getValueAnimatorAlongWidth$default(this, capsuleView, pixelSize3, pixelSize2, 400L, 0L, null, 48, null);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(valueAnimatorAlongWidth$default).with(viewAlphaAnimator$default);
        animatorSet.play(textViewAlphaAnimator$default);
        animatorSet.play(moveXByAnimator$default);
        Animator.AnimatorListener animatorListener = new Animator.AnimatorListener() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.capsule.ui.TextCapsuleAnimator$getHideAnimation$lambda$2$$inlined$doOnEnd$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                iconView.setVisibility(0);
                capsuleView.setVisibility(8);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        };
        animatorSet.addListener(animatorListener);
        animatorSet.addListener(animatorListener);
        return animatorSet;
    }

    public final AnimatorSet getShowAnimation(Context context, View capsuleView, TextView titleView, boolean hasSingleItemOnly) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(capsuleView, "capsuleView");
        AbstractC6405j.m14278f(titleView, "titleView");
        Log.d("TextCapsuleAnimator", "Building show expand animation for capsule");
        int iMin = Math.min(((int) titleView.getPaint().measureText(titleView.getText().toString())) + 1, getPixelSize(context, R$dimen.capsule_extract_text_action_expanded_max_width));
        int pixelSize = getPixelSize(context, R$dimen.capsule_extract_text_action_view_expanded_margin_start);
        int pixelSize2 = getPixelSize(context, R$dimen.capsule_extract_text_action_view_icon_margin);
        int pixelSize3 = getPixelSize(context, R$dimen.capsule_extract_text_action_view_height);
        int pixelSize4 = iMin + pixelSize + pixelSize3 + (!hasSingleItemOnly ? getPixelSize(context, R$dimen.capsule_extract_text_action_icon_width_height) + getPixelSize(context, R$dimen.capsule_extract_text_action_margin_between_text_more_icon) : 0) + 1;
        Log.d("TextCapsuleAnimator", "Final capsule width: " + pixelSize4);
        titleView.getLayoutParams().width = iMin;
        LinearLayout linearLayout = (LinearLayout) capsuleView.findViewById(R$id.expandable_capsule_more_icon_layout);
        linearLayout.setAlpha(0.0f);
        ObjectAnimator viewAlphaAnimator$default = AnimationUtil.getViewAlphaAnimator$default(this, linearLayout, 0.0f, 1.0f, 200L, 100L, null, null, 96, null);
        ObjectAnimator textViewAlphaAnimator$default = AnimationUtil.getTextViewAlphaAnimator$default(this, titleView, 0.0f, 1.0f, 200L, 0L, null, 48, null);
        float translationX = capsuleView.getTranslationX();
        View viewFindViewById = capsuleView.findViewById(R$id.expandable_capsule_item_icon);
        AbstractC6405j.m14277e(viewFindViewById, "findViewById(...)");
        ObjectAnimator moveXByAnimator$default = AnimationUtil.getMoveXByAnimator$default(this, viewFindViewById, translationX - ((pixelSize - pixelSize2) + 1), translationX, 200L, null, 16, null);
        ValueAnimator valueAnimatorAlongWidth$default = AnimationUtil.getValueAnimatorAlongWidth$default(this, capsuleView, pixelSize3, pixelSize4, 400L, 0L, null, 48, null);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(textViewAlphaAnimator$default).with(viewAlphaAnimator$default);
        animatorSet.play(moveXByAnimator$default);
        animatorSet.play(valueAnimatorAlongWidth$default);
        return animatorSet;
    }

    public final AnimatorSet hideMoreCapsuleListAnimation(Context context, View capsuleListView) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(capsuleListView, "capsuleListView");
        Log.d("TextCapsuleAnimator", "Building hide animation for capsule list");
        int pixelSize = getPixelSize(context, R$dimen.capsule_extract_text_action_view_height);
        capsuleListView.findViewById(R$id.expandable_capsule_multiple_item_scroll_container).setVerticalScrollBarEnabled(false);
        AnimatorSet animatorSet = new AnimatorSet();
        TextCapsuleAnimator textCapsuleAnimator = INSTANCE;
        animatorSet.playTogether(AnimationUtil.getValueAnimatorAlongHeight$default(textCapsuleAnimator, capsuleListView, capsuleListView.getHeight(), pixelSize, 400L, 0L, null, 48, null), textCapsuleAnimator.getHideAlphaAnimator(capsuleListView));
        return animatorSet;
    }

    public final AnimatorSet showMoreCapsuleListAnimation(Context context, int capsuleListViewWidth, View capsuleListView, int maxHeight, int size) {
        int i11 = maxHeight;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(capsuleListView, "capsuleListView");
        Log.d("TextCapsuleAnimator", "Building show animation for capsule list");
        int pixelSize = getPixelSize(context, R$dimen.capsule_extract_text_action_icon_width_height) + getPixelSize(context, R$dimen.capsule_extract_text_action_margin_between_text_more_icon);
        int pixelSize2 = getPixelSize(context, R$dimen.capsule_extract_text_action_expanded_max_width);
        TextView textView = (TextView) capsuleListView.findViewById(R$id.expandable_capsule_list_item_text);
        textView.getLayoutParams().width = Math.max(textView.getWidth() - pixelSize, pixelSize2);
        capsuleListView.getLayoutParams().width = capsuleListViewWidth;
        int pixelSize3 = getPixelSize(context, R$dimen.capsule_extract_text_action_view_height);
        capsuleListView.getLayoutParams().height = pixelSize3;
        if (i11 == 0 || (size + 1) * pixelSize3 <= i11) {
            i11 = (size + 1) * pixelSize3;
        }
        final View viewFindViewById = capsuleListView.findViewById(R$id.expandable_capsule_multiple_item_scroll_container);
        if (isRemoveAnimationOn(context)) {
            capsuleListView.getLayoutParams().height = i11;
            capsuleListView.setAlpha(1.0f);
            viewFindViewById.setVerticalScrollBarEnabled(true);
            return null;
        }
        capsuleListView.setAlpha(0.0f);
        viewFindViewById.setVerticalScrollBarEnabled(false);
        AnimatorSet animatorSet = new AnimatorSet();
        int i12 = i11;
        TextCapsuleAnimator textCapsuleAnimator = INSTANCE;
        animatorSet.playTogether(textCapsuleAnimator.getShowAlphaAnimator(capsuleListView), AnimationUtil.getValueAnimatorAlongHeight$default(textCapsuleAnimator, capsuleListView, pixelSize3, i12, 400L, 0L, null, 48, null));
        animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.capsule.ui.TextCapsuleAnimator$showMoreCapsuleListAnimation$lambda$4$$inlined$doOnEnd$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                viewFindViewById.setVerticalScrollBarEnabled(true);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        return animatorSet;
    }
}
