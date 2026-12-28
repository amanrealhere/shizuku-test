package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import com.samsung.android.app.smartcapture.R;
import java.util.WeakHashMap;
import p083d4.AbstractC3892l0;
import p083d4.AbstractC3898n0;
import p179h.AbstractC5200a;

/* JADX INFO: loaded from: classes.dex */
public class ButtonBarLayout extends LinearLayout {

    /* JADX INFO: renamed from: a */
    public boolean f1013a;

    /* JADX INFO: renamed from: b */
    public boolean f1014b;

    /* JADX INFO: renamed from: c */
    public int f1015c;

    /* JADX INFO: renamed from: d */
    public final int f1016d;

    public ButtonBarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1015c = -1;
        int[] iArr = AbstractC5200a.f24267k;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        AbstractC3892l0.m11302b(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        this.f1013a = typedArrayObtainStyledAttributes.getBoolean(0, true);
        typedArrayObtainStyledAttributes.recycle();
        if (getOrientation() == 1) {
            setStacked(this.f1013a);
        }
        this.f1016d = (int) getResources().getDimension(R.dimen.sesl_dialog_button_bar_margin_bottom);
    }

    private void setDividerInvisible(int i11) {
        int childCount = getChildCount();
        while (i11 < childCount) {
            if (getChildAt(i11) != null && "isDivider".equals(getChildAt(i11).getTag())) {
                getChildAt(i11).setVisibility(8);
            }
            i11++;
        }
    }

    private void setDividerVisible(int i11) {
        int i12;
        int childCount = getChildCount();
        while (i11 < childCount) {
            if (getChildAt(i11) != null && "isDivider".equals(getChildAt(i11).getTag()) && (i12 = i11 + 1) < childCount && (getChildAt(i12) instanceof Button) && getChildAt(i12).getVisibility() == 0) {
                getChildAt(i11).setVisibility(0);
            }
            i11++;
        }
    }

    private void setStacked(boolean z9) {
        if (this.f1014b != z9) {
            if (!z9 || this.f1013a) {
                this.f1014b = z9;
                setOrientation(z9 ? 1 : 0);
                setGravity(z9 ? 8388613 : 80);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m665a(int i11) {
        int childCount = getChildCount();
        while (i11 < childCount) {
            if (getChildAt(i11).getVisibility() == 0 && (getChildAt(i11) instanceof Button)) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i11, int i12) {
        int iMakeMeasureSpec;
        boolean z9;
        int size = View.MeasureSpec.getSize(i11);
        int measuredHeight = 0;
        if (this.f1013a) {
            if (size > this.f1015c && this.f1014b) {
                setStacked(false);
                setDividerVisible(m665a(0));
            }
            this.f1015c = size;
        }
        if (this.f1014b || View.MeasureSpec.getMode(i11) != 1073741824) {
            iMakeMeasureSpec = i11;
            z9 = false;
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE);
            z9 = true;
        }
        super.onMeasure(iMakeMeasureSpec, i12);
        if (this.f1013a && !this.f1014b) {
            boolean z11 = (getMeasuredWidthAndState() & (-16777216)) == 16777216;
            if (z11) {
                setStacked(true);
                setDividerInvisible(0);
                setGravity(17);
                z9 = true;
            }
            if (z11) {
                int childCount = getChildCount();
                for (int i13 = 0; i13 < childCount; i13++) {
                    View childAt = getChildAt(i13);
                    if (childAt instanceof Button) {
                        ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                            layoutParams.width = -1;
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                            if (i13 < childCount - 1) {
                                marginLayoutParams.setMargins(0, 0, 0, this.f1016d);
                            }
                            childAt.setLayoutParams(marginLayoutParams);
                        }
                    }
                }
            } else {
                int childCount2 = getChildCount();
                for (int i14 = 0; i14 < childCount2; i14++) {
                    View childAt2 = getChildAt(i14);
                    if (childAt2 instanceof Button) {
                        ViewGroup.LayoutParams layoutParams2 = childAt2.getLayoutParams();
                        layoutParams2.width = -2;
                        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                            if (i14 < childCount2 - 1) {
                                marginLayoutParams2.setMargins(0, 0, 0, 0);
                            }
                            childAt2.setLayoutParams(marginLayoutParams2);
                        }
                    }
                }
            }
        }
        if (z9) {
            super.onMeasure(i11, i12);
        }
        int iM665a = m665a(0);
        if (iM665a >= 0) {
            View childAt3 = getChildAt(iM665a);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) childAt3.getLayoutParams();
            measuredHeight = childAt3.getMeasuredHeight() + getPaddingTop() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            if (this.f1014b) {
                int iM665a2 = m665a(iM665a + 1);
                if (iM665a2 >= 0) {
                    measuredHeight = getChildAt(iM665a2).getPaddingTop() + ((int) (getResources().getDisplayMetrics().density * 16.0f)) + measuredHeight;
                }
            } else {
                measuredHeight += getPaddingBottom();
            }
        }
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        if (getMinimumHeight() != measuredHeight) {
            setMinimumHeight(measuredHeight);
            if (i12 == 0 || z9) {
                super.onMeasure(i11, i12);
            }
        }
        if (z9) {
            super.onMeasure(i11, i12);
        }
    }

    public void setAllowStacking(boolean z9) {
        if (this.f1013a != z9) {
            this.f1013a = z9;
            if (!z9 && this.f1014b) {
                setStacked(false);
            }
            requestLayout();
        }
    }
}
