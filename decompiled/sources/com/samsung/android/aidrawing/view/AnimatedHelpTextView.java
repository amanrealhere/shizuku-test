package com.samsung.android.aidrawing.view;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.PathInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.TextSwitcher;
import com.samsung.android.app.smartcapture.R;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u000bB\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/AnimatedHelpTextView;", "Landroid/widget/TextSwitcher;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "getOffset", "()F", "Companion", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AnimatedHelpTextView extends TextSwitcher {

    /* JADX INFO: renamed from: a */
    public final Handler f9513a;

    /* JADX INFO: renamed from: b */
    public final String[] f9514b;

    /* JADX INFO: renamed from: c */
    public int f9515c;

    /* JADX INFO: renamed from: d */
    public boolean f9516d;

    /* JADX INFO: renamed from: e */
    public boolean f9517e;

    /* JADX INFO: renamed from: f */
    public final AnimatedHelpTextView$textSwitcherRunnable$1 f9518f;

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/AnimatedHelpTextView$Companion;", "", "<init>", "()V", "TEXT_ANIMATION_DELAY", "", "OFFSET_DP", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AnimatedHelpTextView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        AbstractC6405j.m14278f(context, "context");
    }

    private final float getOffset() {
        return TypedValue.applyDimension(1, 25.0f, getContext().getResources().getDisplayMetrics());
    }

    /* JADX INFO: renamed from: a */
    public final AnimationSet m5045a() {
        AnimationSet animationSet = new AnimationSet(true);
        TranslateAnimation translateAnimation = new TranslateAnimation(0, -getOffset(), 0, 0.0f, 0, 0.0f, 0, 0.0f);
        translateAnimation.setDuration(500L);
        translateAnimation.setInterpolator(new PathInterpolator(0.17f, 0.17f, 0.67f, 1.0f));
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(300L);
        alphaAnimation.setStartOffset(150L);
        alphaAnimation.setInterpolator(new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f));
        animationSet.addAnimation(translateAnimation);
        animationSet.addAnimation(alphaAnimation);
        return animationSet;
    }

    /* JADX INFO: renamed from: b */
    public final AnimationSet m5046b() {
        AnimationSet animationSet = new AnimationSet(true);
        TranslateAnimation translateAnimation = new TranslateAnimation(0, 0.0f, 0, getOffset(), 0, 0.0f, 0, 0.0f);
        translateAnimation.setDuration(500L);
        translateAnimation.setInterpolator(new PathInterpolator(0.17f, 0.17f, 0.67f, 1.0f));
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(200L);
        alphaAnimation.setInterpolator(new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f));
        animationSet.addAnimation(translateAnimation);
        animationSet.addAnimation(alphaAnimation);
        return animationSet;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f9516d = false;
        this.f9513a.removeCallbacks(this.f9518f);
        setText("");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.samsung.android.aidrawing.view.AnimatedHelpTextView$textSwitcherRunnable$1] */
    public AnimatedHelpTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractC6405j.m14278f(context, "context");
        this.f9513a = new Handler(Looper.getMainLooper());
        this.f9514b = new String[0];
        this.f9517e = true;
        setClipChildren(false);
        setClipToPadding(false);
        setInAnimation(m5045a());
        setOutAnimation(m5046b());
        String[] stringArray = context.getResources().getStringArray(R.array.ai_drawing_loading_text_view_list);
        AbstractC6405j.m14277e(stringArray, "getStringArray(...)");
        this.f9514b = stringArray;
        this.f9515c = 0;
        this.f9516d = false;
        this.f9517e = true;
        this.f9518f = new Runnable() { // from class: com.samsung.android.aidrawing.view.AnimatedHelpTextView$textSwitcherRunnable$1
            @Override // java.lang.Runnable
            public final void run() {
                AnimatedHelpTextView animatedHelpTextView = this.f9519a;
                String[] strArr = animatedHelpTextView.f9514b;
                if (!animatedHelpTextView.f9516d || strArr.length == 0) {
                    return;
                }
                if (animatedHelpTextView.f9517e) {
                    animatedHelpTextView.f9517e = false;
                    animatedHelpTextView.setInAnimation(animatedHelpTextView.m5045a());
                }
                int length = (animatedHelpTextView.f9515c + 1) % strArr.length;
                animatedHelpTextView.f9515c = length;
                animatedHelpTextView.setText(strArr[length]);
                animatedHelpTextView.f9513a.postDelayed(this, 1950L);
            }
        };
    }

    public /* synthetic */ AnimatedHelpTextView(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }
}
