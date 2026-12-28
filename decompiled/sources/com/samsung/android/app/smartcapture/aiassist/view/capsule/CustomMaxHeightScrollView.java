package com.samsung.android.app.smartcapture.aiassist.view.capsule;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ScrollView;
import com.samsung.android.app.smartcapture.aiassist.R$styleable;
import com.samsung.android.app.smartcapture.aiassist.p061vi.util.DimensionUtilsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000b¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/view/capsule/CustomMaxHeightScrollView;", "Landroid/widget/ScrollView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CustomMaxHeightScrollView extends ScrollView {

    /* JADX INFO: renamed from: a */
    public final int f12807a;

    public CustomMaxHeightScrollView(Context context) {
        super(context);
        DimensionUtilsKt.m6137b(168);
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i11, int i12) {
        super.onMeasure(i11, View.MeasureSpec.makeMeasureSpec(this.f12807a, Integer.MIN_VALUE));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomMaxHeightScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractC6405j.m14278f(context, "context");
        int iM6137b = DimensionUtilsKt.m6137b(168);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.f10198a);
            AbstractC6405j.m14277e(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.f12807a = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, iM6137b);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomMaxHeightScrollView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        AbstractC6405j.m14278f(context, "context");
        int iM6137b = DimensionUtilsKt.m6137b(168);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.f10198a);
            AbstractC6405j.m14277e(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.f12807a = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, iM6137b);
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
