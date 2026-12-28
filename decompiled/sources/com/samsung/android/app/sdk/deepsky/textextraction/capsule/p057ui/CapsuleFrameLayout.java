package com.samsung.android.app.sdk.deepsky.textextraction.capsule.p057ui;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.samsung.android.app.sdk.deepsky.textextraction.R$id;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p083d4.C3905q0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/ui/CapsuleFrameLayout;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "isTouchStartFromOutside", "", "isTouchPointFromOutside", "rawX", "", "rawY", "onInterceptTouchEvent", "ev", "Landroid/view/MotionEvent;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class CapsuleFrameLayout extends FrameLayout {
    private boolean isTouchStartFromOutside;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CapsuleFrameLayout(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        AbstractC6405j.m14278f(context, "context");
    }

    private final boolean isTouchPointFromOutside(int rawX, int rawY) {
        boolean z9;
        View view;
        int[] iArr;
        int i11;
        LinearLayout linearLayout = (LinearLayout) findViewById(R$id.capsule_parent);
        AbstractC6405j.m14275c(linearLayout);
        C3905q0 c3905q0 = new C3905q0(0, linearLayout);
        do {
            z9 = false;
            if (c3905q0.hasNext()) {
                view = (View) c3905q0.next();
                iArr = new int[2];
                view.getLocationOnScreen(iArr);
                i11 = iArr[0];
            }
            return !z9;
        } while (!new Rect(i11, iArr[1], view.getWidth() + i11, view.getHeight() + iArr[1]).contains(rawX, rawY));
        z9 = true;
        return !z9;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        AbstractC6405j.m14278f(ev2, "ev");
        if (ev2.getActionMasked() == 0) {
            this.isTouchStartFromOutside = isTouchPointFromOutside((int) ev2.getRawX(), (int) ev2.getRawY());
        }
        return this.isTouchStartFromOutside;
    }

    public /* synthetic */ CapsuleFrameLayout(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CapsuleFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractC6405j.m14278f(context, "context");
    }
}
