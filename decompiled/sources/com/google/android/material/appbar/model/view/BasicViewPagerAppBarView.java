package com.google.android.material.appbar.model.view;

import af.ViewOnClickListenerC0248f;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.scs.p069ai.sdkcommon.suggestion.SuggestionConst;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import ga.C5125b;
import ga.C5126c;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7333p;
import p139f5.RunnableC4570b0;
import p491v.C10589s2;
import p491v.C10594t2;
import p491v.C10599u2;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000Y\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0004*\u0001-\b'\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\fH\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u0010J\u001d\u0010\u0019\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u0019\u0010\u0010R\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001c\u0010#\u001a\n \"*\u0004\u0018\u00010!0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001c\u0010%\u001a\n \"*\u0004\u0018\u00010!0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010$R\u0016\u0010'\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010(R\u0016\u0010+\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00060"}, m14256d2 = {"Lcom/google/android/material/appbar/model/view/BasicViewPagerAppBarView;", "Lcom/google/android/material/appbar/model/view/ViewPagerAppBarView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroidx/viewpager2/widget/ViewPager2;", "viewPager", "", "index", "", "moveNextAndRemove", "(Landroidx/viewpager2/widget/ViewPager2;I)V", "internalRemoveItem", "(I)V", SuggestionConst.KEY_PARAM_COUNT, "initIndicator", "addIndicator", "()V", WiggleAnimationConfig.KEY_POSITION, "removeIndicator", "", "animate", "removeItem", "(IZ)V", "", "deleteScaleDuration", "J", "deleteAlphaDuration", "isDeleteAnimatorRunning", "Z", "Landroid/animation/PropertyValuesHolder;", "kotlin.jvm.PlatformType", "deleteScaleX", "Landroid/animation/PropertyValuesHolder;", "deleteScaleY", "Landroid/animation/ValueAnimator;", "deleteScaleAnimator", "Landroid/animation/ValueAnimator;", "deleteAlphaAnimator", "Landroid/animation/AnimatorSet;", "deleteAnimator", "Landroid/animation/AnimatorSet;", "ga/b", "pageChangeCallback", "Lga/b;", "material_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public abstract class BasicViewPagerAppBarView extends ViewPagerAppBarView {
    private final ValueAnimator deleteAlphaAnimator;
    private final long deleteAlphaDuration;
    private AnimatorSet deleteAnimator;
    private ValueAnimator deleteScaleAnimator;
    private final long deleteScaleDuration;
    private final PropertyValuesHolder deleteScaleX;
    private final PropertyValuesHolder deleteScaleY;
    private boolean isDeleteAnimatorRunning;
    private final C5125b pageChangeCallback;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BasicViewPagerAppBarView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        AbstractC6405j.m14278f(context, "context");
    }

    private final void internalRemoveItem(int index) {
        removeItem(index);
        removeIndicator(index);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void moveNextAndRemove(ViewPager2 viewPager, int index) {
        int i11;
        RecyclerView.Adapter adapter = viewPager.getAdapter();
        if (adapter == null || index < 0 || index >= adapter.getItemCount()) {
            return;
        }
        if (index != viewPager.getCurrentItem()) {
            removeItem(index);
            return;
        }
        int itemCount = adapter.getItemCount();
        if (index == itemCount - 1) {
            i11 = index - 1;
        } else {
            i11 = index < itemCount ? index + 1 : index;
        }
        this.isDeleteAnimatorRunning = true;
        viewPager.m2129f(i11, true);
        viewPager.postDelayed(new RunnableC4570b0(index, 3, this), 250L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void moveNextAndRemove$lambda$11$lambda$10(BasicViewPagerAppBarView basicViewPagerAppBarView, int i11) {
        basicViewPagerAppBarView.isDeleteAnimatorRunning = false;
        basicViewPagerAppBarView.removeItem(i11);
    }

    public final void addIndicator() {
        C10599u2 indicator = getIndicator();
        if (indicator != null) {
            int i11 = C10599u2.f42340f;
            Context context = indicator.getContext();
            AbstractC6405j.m14277e(context, "getContext(...)");
            C10589s2 c10589s2 = new C10589s2(context);
            c10589s2.f42325a = indicator.f42343c;
            c10589s2.m19892a(c10589s2.f42327c);
            c10589s2.f42326b = indicator.f42344d;
            c10589s2.m19892a(c10589s2.f42327c);
            c10589s2.setOnClickListener(new ViewOnClickListenerC0248f(22, indicator));
            indicator.f42341a.add(c10589s2);
            c10589s2.setAccessibilityDelegate(new C10594t2(indicator, c10589s2));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            int dimensionPixelSize = indicator.getContext().getResources().getDimensionPixelSize(R.dimen.sesl_viewpager_indicator_horizontal_padding_sm) / 2;
            layoutParams.setMargins(dimensionPixelSize, 0, dimensionPixelSize, 0);
            indicator.addView(c10589s2, layoutParams);
            if (indicator.f42345e == -1) {
                indicator.setSelectedPosition(0);
            }
        }
    }

    public final void initIndicator(int count) {
        ViewGroup bottomLayout = getBottomLayout();
        if (bottomLayout != null) {
            bottomLayout.setVisibility(count > 1 ? 0 : 8);
        }
        if (count > 1) {
            for (int i11 = 0; i11 < count; i11++) {
                addIndicator();
            }
        }
        ViewPager2 viewpager = getViewpager();
        if (viewpager != null) {
            ((ArrayList) viewpager.f3396c.f37088b).add(this.pageChangeCallback);
        }
    }

    public final void removeIndicator(int position) {
        RecyclerView.Adapter adapter;
        C10599u2 indicator = getIndicator();
        if (indicator != null) {
            indicator.m19908b(position);
            ViewPager2 viewpager = getViewpager();
            if (viewpager == null || (adapter = viewpager.getAdapter()) == null || adapter.getItemCount() != 1) {
                return;
            }
            indicator.m19908b(position);
        }
    }

    public abstract void removeItem(int index);

    public final void removeItem(int index, boolean animate) {
        RecyclerView.Adapter adapter;
        RecyclerView.ViewHolder viewHolderM1800R;
        View view;
        if (!animate) {
            internalRemoveItem(index);
            return;
        }
        ViewPager2 viewpager = getViewpager();
        if (viewpager == null || (adapter = viewpager.getAdapter()) == null || index < 0 || index >= adapter.getItemCount() || viewpager.getChildCount() < 0) {
            return;
        }
        View childAt = viewpager.getChildAt(0);
        if (childAt == null) {
            throw new IndexOutOfBoundsException("Index: 0, Size: " + viewpager.getChildCount());
        }
        RecyclerView recyclerView = childAt instanceof RecyclerView ? (RecyclerView) childAt : null;
        if (recyclerView == null || (viewHolderM1800R = recyclerView.m1800R(index)) == null || (view = viewHolderM1800R.f2861a) == null) {
            internalRemoveItem(index);
            return;
        }
        if (this.deleteAnimator == null) {
            if (this.deleteScaleAnimator == null) {
                ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, this.deleteScaleX, this.deleteScaleY);
                objectAnimatorOfPropertyValuesHolder.setDuration(this.deleteScaleDuration);
                objectAnimatorOfPropertyValuesHolder.setInterpolator(AnimationUtils.loadInterpolator(getContext(), R.interpolator.sesl_interpolator_22_25_0_1));
                this.deleteScaleAnimator = objectAnimatorOfPropertyValuesHolder;
            }
            AnimatorSet animatorSet = new AnimatorSet();
            ValueAnimator valueAnimator = this.deleteScaleAnimator;
            if (valueAnimator == null) {
                AbstractC6405j.m14283k("deleteScaleAnimator");
                throw null;
            }
            animatorSet.playTogether(AbstractC7333p.m15780j(valueAnimator, this.deleteAlphaAnimator));
            this.deleteAnimator = animatorSet;
        }
        ValueAnimator valueAnimator2 = this.deleteAlphaAnimator;
        valueAnimator2.removeAllListeners();
        valueAnimator2.addListener(new C5126c(this, viewpager, index));
        AnimatorSet animatorSet2 = this.deleteAnimator;
        if (animatorSet2 == null) {
            AbstractC6405j.m14283k("deleteAnimator");
            throw null;
        }
        animatorSet2.setTarget(view);
        animatorSet2.start();
    }

    public /* synthetic */ BasicViewPagerAppBarView(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicViewPagerAppBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractC6405j.m14278f(context, "context");
        this.deleteScaleDuration = 350L;
        this.deleteAlphaDuration = 150L;
        this.deleteScaleX = PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_X, 1.0f, 0.9f);
        this.deleteScaleY = PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_Y, 1.0f, 0.9f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat((Object) null, (Property<Object, Float>) View.ALPHA, 0.0f);
        objectAnimatorOfFloat.setDuration(150L);
        objectAnimatorOfFloat.setInterpolator(AnimationUtils.loadInterpolator(context, R.interpolator.sesl_interpolator_0_0_1_1));
        this.deleteAlphaAnimator = objectAnimatorOfFloat;
        this.pageChangeCallback = new C5125b(this);
    }
}
