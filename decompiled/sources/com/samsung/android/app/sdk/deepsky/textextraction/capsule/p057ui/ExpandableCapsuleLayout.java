package com.samsung.android.app.sdk.deepsky.textextraction.capsule.p057ui;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.text.BidiFormatter;
import android.text.TextDirectionHeuristics;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.C0436e0;
import bh.ViewOnClickListenerC1132b;
import com.samsung.android.app.sdk.deepsky.textextraction.R$dimen;
import com.samsung.android.app.sdk.deepsky.textextraction.R$id;
import com.samsung.android.app.sdk.deepsky.textextraction.R$layout;
import com.samsung.android.app.sdk.deepsky.textextraction.R$string;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.data.CapsuleActionType;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.state.ExpandState;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.ExpandableCapsule;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.p057ui.ExpandableCapsuleLayout;
import com.samsung.android.app.sdk.deepsky.textextraction.util.RoleDescriptionAccessibilityDelegate;
import eg.ViewOnClickListenerC4263a;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import p083d4.AbstractC3898n0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 12\u00020\u0001:\u00011B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0016\u001a\u00020\u0017H\u0014J\u0016\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cJ\u0010\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0018\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0018\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J0\u0010 \u001a\u00020\u00012\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\n\u0010(\u001a\u0004\u0018\u00010)H\u0002J\b\u0010*\u001a\u00020\u0013H\u0002J\u0010\u0010+\u001a\u00020\u00172\u0006\u0010,\u001a\u00020\u0015H\u0002J\u0016\u0010-\u001a\u00020\u00172\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u0013R\u000e\u0010\n\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n \u0011*\u0004\u0018\u00010\u00100\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00062"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/ui/ExpandableCapsuleLayout;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "layout", "iconView", "Landroid/widget/ImageView;", "singleItemView", "multipleItemView", "inflater", "Landroid/view/LayoutInflater;", "kotlin.jvm.PlatformType", "hasSingleItem", "", "currentAnimator", "Landroid/animation/AnimatorSet;", "onDetachedFromWindow", "", "bind", "capsule", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/types/ExpandableCapsule;", "capsuleColor", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/ui/CapsuleColor;", "bindIconView", "bindSingleItemView", "bindMultipleItemView", "createItemView", "type", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/data/CapsuleActionType;", "icon", "Landroid/net/Uri;", "text", "", "parentLayout", "findScrollView", "Landroid/widget/HorizontalScrollView;", "isClippedByScrollView", "keepVisibleWhileExpanding", "animator", "handleExpandedEvent", "state", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/state/ExpandState;", "isCollapsingAnimationNeeded", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ExpandableCapsuleLayout extends LinearLayout {
    private AnimatorSet currentAnimator;
    private boolean hasSingleItem;
    private final ImageView iconView;
    private final LayoutInflater inflater;
    private final LinearLayout layout;
    private final LinearLayout multipleItemView;
    private final LinearLayout singleItemView;

    public /* synthetic */ ExpandableCapsuleLayout(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    private final void bindIconView(ExpandableCapsule capsule) {
        this.iconView.setImageURI(capsule.getIcon());
        this.iconView.setTooltipText(capsule.getTitle());
        ViewOnClickListenerC1132b viewOnClickListenerC1132b = new ViewOnClickListenerC1132b(12, this, capsule);
        this.layout.setOnClickListener(viewOnClickListenerC1132b);
        this.iconView.setOnClickListener(viewOnClickListenerC1132b);
        this.layout.setContentDescription(capsule.getTitle());
        LinearLayout linearLayout = this.layout;
        String string = getContext().getResources().getString(R$string.capsule_role_button);
        AbstractC6405j.m14277e(string, "getString(...)");
        AbstractC3898n0.m11322h(linearLayout, new RoleDescriptionAccessibilityDelegate(string));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindIconView$lambda$2(ExpandableCapsuleLayout expandableCapsuleLayout, ExpandableCapsule expandableCapsule, View view) {
        if (expandableCapsuleLayout.hasSingleItem && expandableCapsuleLayout.isClippedByScrollView()) {
            expandableCapsule.clickItem((String) AbstractC7332o.m15719G(expandableCapsule.getContents().keySet()));
        } else {
            expandableCapsule.expand();
        }
    }

    private final void bindMultipleItemView(ExpandableCapsule capsule, CapsuleColor capsuleColor) {
        LinearLayout linearLayout = (LinearLayout) findViewById(R$id.expandable_capsule_multiple_item_view);
        for (Map.Entry entry : AbstractC7332o.m15747i0(capsule.getContents().entrySet())) {
            String str = (String) entry.getKey();
            Pair pair = (Pair) entry.getValue();
            CapsuleActionType actionType = capsule.getActionType();
            Uri icon = capsule.getIcon();
            String str2 = (String) pair.f28131a;
            AbstractC6405j.m14275c(linearLayout);
            ExpandableCapsuleLayout expandableCapsuleLayout = this;
            CapsuleColor capsuleColor2 = capsuleColor;
            LinearLayout linearLayoutCreateItemView = expandableCapsuleLayout.createItemView(actionType, icon, str2, linearLayout, capsuleColor2);
            linearLayoutCreateItemView.setOnClickListener(new ViewOnClickListenerC1132b(13, capsule, str));
            linearLayout.addView(linearLayoutCreateItemView, 0);
            linearLayoutCreateItemView.setTooltipText(capsule.getTitle());
            linearLayoutCreateItemView.setContentDescription(capsule.getTitle());
            this = expandableCapsuleLayout;
            capsuleColor = capsuleColor2;
        }
        ExpandableCapsuleLayout expandableCapsuleLayout2 = this;
        LinearLayout linearLayout2 = (LinearLayout) expandableCapsuleLayout2.multipleItemView.findViewById(R$id.expandable_capsule_collapse_layout);
        linearLayout2.setOnClickListener(new ViewOnClickListenerC4263a(expandableCapsuleLayout2, linearLayout2, capsule, 4));
        ImageView imageView = (ImageView) expandableCapsuleLayout2.multipleItemView.findViewById(R$id.expandable_capsule_collapse_icon);
        if (imageView.getResources().getConfiguration().getLayoutDirection() == 1) {
            imageView.setScaleX(-1.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindMultipleItemView$lambda$15$lambda$14(final ExpandableCapsuleLayout expandableCapsuleLayout, LinearLayout linearLayout, ExpandableCapsule expandableCapsule, View view) {
        AnimatorSet animatorSet = expandableCapsuleLayout.currentAnimator;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        TextCapsuleAnimator textCapsuleAnimator = TextCapsuleAnimator.INSTANCE;
        Context context = linearLayout.getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        AnimatorSet animatorSetHideMoreCapsuleListAnimation = textCapsuleAnimator.hideMoreCapsuleListAnimation(context, expandableCapsuleLayout.multipleItemView);
        expandableCapsuleLayout.currentAnimator = animatorSetHideMoreCapsuleListAnimation;
        if (animatorSetHideMoreCapsuleListAnimation != null) {
            animatorSetHideMoreCapsuleListAnimation.start();
        }
        AnimatorSet animatorSet2 = expandableCapsuleLayout.currentAnimator;
        if (animatorSet2 != null) {
            animatorSet2.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.capsule.ui.ExpandableCapsuleLayout$bindMultipleItemView$lambda$15$lambda$14$$inlined$doOnEnd$1
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    this.this$0.multipleItemView.setVisibility(8);
                    this.this$0.multipleItemView.setAlpha(1.0f);
                    this.this$0.singleItemView.setVisibility(0);
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                }
            });
        }
        expandableCapsule.getOnClickBack().invoke(expandableCapsule.getActionType());
    }

    private final void bindSingleItemView(ExpandableCapsule capsule, CapsuleColor capsuleColor) {
        Unit unit;
        Iterator<Map.Entry<String, Pair>> it = capsule.getContents().entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry<String, Pair> next = it.next();
            String key = next.getKey();
            Pair value = next.getValue();
            ImageView imageView = (ImageView) this.singleItemView.findViewById(R$id.expandable_capsule_item_icon);
            imageView.setImageTintList(ColorStateList.valueOf(capsuleColor.getEntityTintColor()));
            imageView.setImageURI(capsule.getIcon());
            TextView textView = (TextView) this.singleItemView.findViewById(R$id.expandable_capsule_item_text);
            textView.setText(AbstractC7329l.m15683Q(new CapsuleActionType[]{CapsuleActionType.ENTITY_CALL, CapsuleActionType.ENTITY_SEND_MESSAGE, CapsuleActionType.ENTITY_ADD_CONTACT}).contains(capsule.getActionType()) ? BidiFormatter.getInstance().unicodeWrap((String) value.f28131a, TextDirectionHeuristics.LTR) : (CharSequence) value.f28131a);
            textView.setTextColor(capsuleColor.getEntityTintColor());
            this.singleItemView.setOnClickListener(new ViewOnClickListenerC4263a(this, capsule, key, 3));
            this.singleItemView.setTooltipText(capsule.getTitle());
            this.singleItemView.setContentDescription(capsule.getTitle());
            ImageView imageView2 = (ImageView) this.singleItemView.findViewById(R$id.expandable_capsule_more_icon);
            if (imageView2.getResources().getConfiguration().getLayoutDirection() == 1) {
                imageView2.setScaleX(-1.0f);
            }
            LinearLayout linearLayout = this.singleItemView;
            String string = getContext().getResources().getString(R$string.capsule_role_button);
            AbstractC6405j.m14277e(string, "getString(...)");
            AbstractC3898n0.m11322h(linearLayout, new RoleDescriptionAccessibilityDelegate(string));
            unit = Unit.f28134a;
        } else {
            unit = null;
        }
        if (unit == null) {
            throw new NoSuchElementException("No element of the map was transformed to a non-null value.");
        }
        if (this.hasSingleItem) {
            return;
        }
        ((LinearLayout) this.singleItemView.findViewById(R$id.expandable_capsule_more_icon_layout)).setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindSingleItemView$lambda$8$lambda$6(ExpandableCapsuleLayout expandableCapsuleLayout, ExpandableCapsule expandableCapsule, String str, View view) {
        if (expandableCapsuleLayout.hasSingleItem) {
            expandableCapsule.clickItem(str);
            return;
        }
        if (AbstractC6405j.m14274b(expandableCapsule.getCurrentState(), ExpandState.Expanded.INSTANCE)) {
            AnimatorSet animatorSet = expandableCapsuleLayout.currentAnimator;
            if (animatorSet != null) {
                animatorSet.end();
            }
            Integer numValueOf = Integer.valueOf(expandableCapsuleLayout.singleItemView.getLayoutParams().width);
            if (numValueOf.intValue() <= 0) {
                numValueOf = null;
            }
            int iIntValue = numValueOf != null ? numValueOf.intValue() : expandableCapsuleLayout.singleItemView.getWidth();
            expandableCapsuleLayout.singleItemView.setVisibility(8);
            expandableCapsuleLayout.multipleItemView.setVisibility(0);
            int dimensionPixelSize = expandableCapsule.getContents().size() > 5 ? expandableCapsuleLayout.getContext().getResources().getDimensionPixelSize(R$dimen.capsule_extract_text_action_view_height) * 6 : 0;
            TextCapsuleAnimator textCapsuleAnimator = TextCapsuleAnimator.INSTANCE;
            Context context = expandableCapsuleLayout.getContext();
            AbstractC6405j.m14277e(context, "getContext(...)");
            AnimatorSet animatorSetShowMoreCapsuleListAnimation = textCapsuleAnimator.showMoreCapsuleListAnimation(context, iIntValue, expandableCapsuleLayout.multipleItemView, dimensionPixelSize, expandableCapsule.getContents().size());
            expandableCapsuleLayout.currentAnimator = animatorSetShowMoreCapsuleListAnimation;
            if (animatorSetShowMoreCapsuleListAnimation != null) {
                animatorSetShowMoreCapsuleListAnimation.start();
            }
            expandableCapsule.getOnClickNext().invoke(expandableCapsule.getActionType());
        }
    }

    private final LinearLayout createItemView(CapsuleActionType type, Uri icon, String text, LinearLayout parentLayout, CapsuleColor capsuleColor) {
        View viewInflate = this.inflater.inflate(R$layout.expandable_capsule_item, (ViewGroup) parentLayout, false);
        AbstractC6405j.m14276d(viewInflate, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) viewInflate;
        ImageView imageView = (ImageView) linearLayout.findViewById(R$id.expandable_capsule_list_item_icon);
        TextView textView = (TextView) linearLayout.findViewById(R$id.expandable_capsule_list_item_text);
        imageView.setImageURI(icon);
        if (AbstractC7329l.m15683Q(new CapsuleActionType[]{CapsuleActionType.ENTITY_CALL, CapsuleActionType.ENTITY_SEND_MESSAGE, CapsuleActionType.ENTITY_ADD_CONTACT}).contains(type)) {
            text = BidiFormatter.getInstance().unicodeWrap(text, TextDirectionHeuristics.LTR);
        }
        textView.setText(text);
        imageView.setImageTintList(ColorStateList.valueOf(capsuleColor.getEntityTintColor()));
        textView.setTextColor(capsuleColor.getEntityTintColor());
        linearLayout.setClickable(true);
        linearLayout.setFocusable(true);
        String string = getContext().getResources().getString(R$string.capsule_role_button);
        AbstractC6405j.m14277e(string, "getString(...)");
        AbstractC3898n0.m11322h(linearLayout, new RoleDescriptionAccessibilityDelegate(string));
        return linearLayout;
    }

    private final HorizontalScrollView findScrollView() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof HorizontalScrollView) {
                return (HorizontalScrollView) parent;
            }
        }
        return null;
    }

    private final boolean isClippedByScrollView() {
        HorizontalScrollView horizontalScrollViewFindScrollView = findScrollView();
        if (horizontalScrollViewFindScrollView == null) {
            return false;
        }
        if (getLeft() >= horizontalScrollViewFindScrollView.getScrollX()) {
            return getRight() > horizontalScrollViewFindScrollView.getWidth() + horizontalScrollViewFindScrollView.getScrollX();
        }
        return true;
    }

    private final void keepVisibleWhileExpanding(AnimatorSet animator) {
        final HorizontalScrollView horizontalScrollViewFindScrollView = findScrollView();
        if (horizontalScrollViewFindScrollView == null) {
            return;
        }
        final int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.capsule_layout_margin_end);
        final View.OnLayoutChangeListener onLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: yf.a
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
                ExpandableCapsuleLayout.keepVisibleWhileExpanding$lambda$17(this.f47370a, dimensionPixelSize, horizontalScrollViewFindScrollView, view, i11, i12, i13, i14, i15, i16, i17, i18);
            }
        };
        addOnLayoutChangeListener(onLayoutChangeListener);
        animator.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.capsule.ui.ExpandableCapsuleLayout$keepVisibleWhileExpanding$$inlined$doOnEnd$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                this.this$0.removeOnLayoutChangeListener(onLayoutChangeListener);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator2) {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void keepVisibleWhileExpanding$lambda$17(ExpandableCapsuleLayout expandableCapsuleLayout, int i11, HorizontalScrollView horizontalScrollView, View view, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
        int right = (expandableCapsuleLayout.getRight() + i11) - (horizontalScrollView.getWidth() + horizontalScrollView.getScrollX());
        int scrollX = horizontalScrollView.getScrollX() - (expandableCapsuleLayout.getLeft() - i11);
        if (right > 0) {
            horizontalScrollView.scrollBy(right, 0);
        } else if (scrollX > 0) {
            horizontalScrollView.scrollBy(-scrollX, 0);
        }
    }

    public final void bind(ExpandableCapsule capsule, CapsuleColor capsuleColor) {
        AbstractC6405j.m14278f(capsule, "capsule");
        AbstractC6405j.m14278f(capsuleColor, "capsuleColor");
        this.layout.setTooltipText(capsule.getTitle());
        this.layout.setImportantForAccessibility(2);
        LinearLayout linearLayout = this.layout;
        Drawable drawableMutate = linearLayout.getBackground().mutate();
        AbstractC6405j.m14276d(drawableMutate, "null cannot be cast to non-null type android.graphics.drawable.RippleDrawable");
        RippleDrawable rippleDrawable = (RippleDrawable) drawableMutate;
        rippleDrawable.setTint(capsuleColor.getEntityBackgroundColor());
        rippleDrawable.setColor(ColorStateList.valueOf(capsuleColor.getRippleColor()));
        linearLayout.setBackground(rippleDrawable);
        bindIconView(capsule);
        this.hasSingleItem = capsule.getContents().size() == 1;
        bindSingleItemView(capsule, capsuleColor);
        if (capsule.getContents().size() > 1) {
            bindMultipleItemView(capsule, capsuleColor);
        }
        handleExpandedEvent(capsule.getCurrentState(), true);
    }

    public final void handleExpandedEvent(ExpandState state, boolean isCollapsingAnimationNeeded) {
        AbstractC6405j.m14278f(state, "state");
        TextView textView = (TextView) this.singleItemView.findViewById(R$id.expandable_capsule_item_text);
        this.singleItemView.setVisibility(0);
        this.multipleItemView.setVisibility(8);
        boolean z9 = state instanceof ExpandState.Collapsed;
        this.layout.setFocusable(z9);
        this.layout.setImportantForAccessibility(z9 ? 1 : 2);
        AnimatorSet animatorSet = this.currentAnimator;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (state instanceof ExpandState.Expanded) {
            this.iconView.setVisibility(8);
            TextCapsuleAnimator textCapsuleAnimator = TextCapsuleAnimator.INSTANCE;
            Context context = getContext();
            AbstractC6405j.m14277e(context, "getContext(...)");
            LinearLayout linearLayout = this.singleItemView;
            AbstractC6405j.m14275c(textView);
            AnimatorSet showAnimation = textCapsuleAnimator.getShowAnimation(context, linearLayout, textView, this.hasSingleItem);
            this.currentAnimator = showAnimation;
            if (showAnimation != null) {
                keepVisibleWhileExpanding(showAnimation);
            }
        } else {
            if (!z9) {
                throw new C0436e0(7);
            }
            if (isCollapsingAnimationNeeded) {
                this.iconView.setVisibility(0);
                this.singleItemView.setVisibility(8);
                this.multipleItemView.setVisibility(8);
                return;
            } else {
                this.iconView.setVisibility(8);
                TextCapsuleAnimator textCapsuleAnimator2 = TextCapsuleAnimator.INSTANCE;
                Context context2 = getContext();
                AbstractC6405j.m14277e(context2, "getContext(...)");
                LinearLayout linearLayout2 = this.singleItemView;
                AbstractC6405j.m14275c(textView);
                this.currentAnimator = textCapsuleAnimator2.getHideAnimation(context2, linearLayout2, textView, this.iconView, this.hasSingleItem);
            }
        }
        AnimatorSet animatorSet2 = this.currentAnimator;
        if (animatorSet2 != null) {
            animatorSet2.start();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AnimatorSet animatorSet = this.currentAnimator;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.currentAnimator = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpandableCapsuleLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        AbstractC6405j.m14278f(context, "context");
        this.inflater = LayoutInflater.from(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 80;
        setLayoutParams(layoutParams);
        LayoutInflater.from(context).inflate(R$layout.expandable_capsule_view, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R$id.expandable_capsule_root);
        AbstractC6405j.m14277e(viewFindViewById, "findViewById(...)");
        this.layout = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.expandable_capsule_single_icon);
        AbstractC6405j.m14277e(viewFindViewById2, "findViewById(...)");
        this.iconView = (ImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.expandable_capsule_single_item);
        AbstractC6405j.m14277e(viewFindViewById3, "findViewById(...)");
        this.singleItemView = (LinearLayout) viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.expandable_capsule_multiple_item);
        AbstractC6405j.m14277e(viewFindViewById4, "findViewById(...)");
        this.multipleItemView = (LinearLayout) viewFindViewById4;
    }
}
