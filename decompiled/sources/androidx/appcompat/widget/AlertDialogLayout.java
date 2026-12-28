package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.samsung.android.app.smartcapture.R;
import java.util.WeakHashMap;
import p083d4.AbstractC3898n0;
import p474u9.AbstractC10177l0;
import p491v.AbstractC10578q1;
import p491v.C10573p1;

/* JADX INFO: loaded from: classes.dex */
public class AlertDialogLayout extends AbstractC10578q1 {
    public AlertDialogLayout(Context context) {
        super(context, null, 0);
    }

    /* JADX INFO: renamed from: n */
    public static int m663n(View view) {
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        int minimumHeight = view.getMinimumHeight();
        if (minimumHeight > 0) {
            return minimumHeight;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getChildCount() == 1) {
                return m663n(viewGroup.getChildAt(0));
            }
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x009d  */
    @Override // p491v.AbstractC10578q1, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
        int iM19435a;
        int i15;
        int i16;
        int paddingLeft = getPaddingLeft();
        int i17 = i13 - i11;
        int paddingRight = i17 - getPaddingRight();
        int paddingRight2 = (i17 - paddingLeft) - getPaddingRight();
        int measuredHeight = getMeasuredHeight();
        int childCount = getChildCount();
        int gravity = getGravity();
        int i18 = gravity & 112;
        int i19 = gravity & 8388615;
        int paddingTop = i18 != 16 ? i18 != 80 ? getPaddingTop() : ((getPaddingTop() + i14) - i12) - measuredHeight : (((i14 - i12) - measuredHeight) / 2) + getPaddingTop();
        Drawable dividerDrawable = getDividerDrawable();
        int intrinsicHeight = dividerDrawable == null ? 0 : dividerDrawable.getIntrinsicHeight();
        for (int i21 = 0; i21 < childCount; i21++) {
            View childAt = getChildAt(i21);
            if (childAt != null && childAt.getVisibility() != 8) {
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight2 = childAt.getMeasuredHeight();
                C10573p1 c10573p1 = (C10573p1) childAt.getLayoutParams();
                int i22 = ((LinearLayout.LayoutParams) c10573p1).gravity;
                if (i22 < 0) {
                    i22 = i19;
                }
                int absoluteGravity = Gravity.getAbsoluteGravity(i22, getLayoutDirection()) & 7;
                if (absoluteGravity != 1) {
                    if (absoluteGravity != 5) {
                        i16 = ((LinearLayout.LayoutParams) c10573p1).leftMargin + paddingLeft;
                    } else {
                        iM19435a = paddingRight - measuredWidth;
                        i15 = ((LinearLayout.LayoutParams) c10573p1).rightMargin;
                    }
                    if (m19873m(i21)) {
                        paddingTop += intrinsicHeight;
                    }
                    int i23 = paddingTop + ((LinearLayout.LayoutParams) c10573p1).topMargin;
                    childAt.layout(i16, i23, measuredWidth + i16, i23 + measuredHeight2);
                    paddingTop = measuredHeight2 + ((LinearLayout.LayoutParams) c10573p1).bottomMargin + i23;
                } else {
                    iM19435a = AbstractC10177l0.m19435a(paddingRight2, measuredWidth, 2, paddingLeft) + ((LinearLayout.LayoutParams) c10573p1).leftMargin;
                    i15 = ((LinearLayout.LayoutParams) c10573p1).rightMargin;
                }
                i16 = iM19435a - i15;
                if (m19873m(i21)) {
                    paddingTop += intrinsicHeight;
                }
                int i24 = paddingTop + ((LinearLayout.LayoutParams) c10573p1).topMargin;
                childAt.layout(i16, i24, measuredWidth + i16, i24 + measuredHeight2);
                paddingTop = measuredHeight2 + ((LinearLayout.LayoutParams) c10573p1).bottomMargin + i24;
            }
        }
    }

    @Override // p491v.AbstractC10578q1, android.view.View
    public final void onMeasure(int i11, int i12) {
        int iCombineMeasuredStates;
        int iM663n;
        int measuredHeight;
        int measuredHeight2;
        AlertDialogLayout alertDialogLayout = this;
        int childCount = alertDialogLayout.getChildCount();
        View view = null;
        View view2 = null;
        View view3 = null;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = alertDialogLayout.getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                int id2 = childAt.getId();
                if (id2 == R.id.topPanel) {
                    view = childAt;
                } else if (id2 == R.id.buttonPanel) {
                    view2 = childAt;
                } else {
                    if ((id2 != R.id.contentPanel && id2 != R.id.customPanel) || view3 != null) {
                        super.onMeasure(i11, i12);
                        return;
                    }
                    view3 = childAt;
                }
            }
        }
        int mode = View.MeasureSpec.getMode(i12);
        int size = View.MeasureSpec.getSize(i12);
        int mode2 = View.MeasureSpec.getMode(i11);
        int paddingBottom = alertDialogLayout.getPaddingBottom() + alertDialogLayout.getPaddingTop();
        if (view != null) {
            view.measure(i11, 0);
            paddingBottom += view.getMeasuredHeight();
            iCombineMeasuredStates = View.combineMeasuredStates(0, view.getMeasuredState());
        } else {
            iCombineMeasuredStates = 0;
        }
        if (view2 != null) {
            view2.measure(i11, 0);
            iM663n = m663n(view2);
            measuredHeight = view2.getMeasuredHeight() - iM663n;
            paddingBottom += iM663n;
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view2.getMeasuredState());
        } else {
            iM663n = 0;
            measuredHeight = 0;
        }
        if (view3 != null) {
            view3.measure(i11, mode == 0 ? 0 : View.MeasureSpec.makeMeasureSpec(Math.max(0, size - paddingBottom), mode));
            measuredHeight2 = view3.getMeasuredHeight();
            paddingBottom += measuredHeight2;
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view3.getMeasuredState());
        } else {
            measuredHeight2 = 0;
        }
        int i14 = size - paddingBottom;
        if (view2 != null) {
            int i15 = paddingBottom - iM663n;
            int iMin = Math.min(i14, measuredHeight);
            if (iMin > 0) {
                i14 -= iMin;
                iM663n += iMin;
            }
            view2.measure(i11, View.MeasureSpec.makeMeasureSpec(iM663n, 1073741824));
            paddingBottom = i15 + view2.getMeasuredHeight();
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view2.getMeasuredState());
        }
        if (view3 != null && i14 > 0) {
            view3.measure(i11, View.MeasureSpec.makeMeasureSpec(measuredHeight2 + i14, mode));
            paddingBottom = (paddingBottom - measuredHeight2) + view3.getMeasuredHeight();
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view3.getMeasuredState());
        }
        int iMax = 0;
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt2 = alertDialogLayout.getChildAt(i16);
            if (childAt2.getVisibility() != 8) {
                iMax = Math.max(iMax, childAt2.getMeasuredWidth());
            }
        }
        int i17 = i12;
        alertDialogLayout.setMeasuredDimension(View.resolveSizeAndState(alertDialogLayout.getPaddingRight() + alertDialogLayout.getPaddingLeft() + iMax, i11, iCombineMeasuredStates), View.resolveSizeAndState(paddingBottom, i17, 0));
        if (mode2 != 1073741824) {
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(alertDialogLayout.getMeasuredWidth(), 1073741824);
            int i18 = 0;
            while (i18 < childCount) {
                View childAt3 = alertDialogLayout.getChildAt(i18);
                if (childAt3.getVisibility() != 8) {
                    C10573p1 c10573p1 = (C10573p1) childAt3.getLayoutParams();
                    if (((LinearLayout.LayoutParams) c10573p1).width == -1) {
                        int i19 = ((LinearLayout.LayoutParams) c10573p1).height;
                        ((LinearLayout.LayoutParams) c10573p1).height = childAt3.getMeasuredHeight();
                        alertDialogLayout.measureChildWithMargins(childAt3, iMakeMeasureSpec, 0, i17, 0);
                        ((LinearLayout.LayoutParams) c10573p1).height = i19;
                    }
                }
                i18++;
                alertDialogLayout = this;
                i17 = i12;
            }
        }
    }

    public AlertDialogLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
    }
}
