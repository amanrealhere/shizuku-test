package p261kb;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.tabs.TabLayout;
import com.samsung.android.app.smartcapture.R;
import p420ra.AbstractC8939k;

/* JADX INFO: renamed from: kb.h */
/* JADX INFO: loaded from: classes.dex */
public final class C6348h extends LinearLayout {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f27982b = 0;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ TabLayout f27983a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6348h(Context context, TabLayout tabLayout) {
        super(context);
        this.f27983a = tabLayout;
        setWillNotDraw(false);
        setClipToPadding(false);
        setClipChildren(false);
    }

    /* JADX INFO: renamed from: a */
    public final void m14191a(int i11) {
        TabLayout tabLayout = this.f27983a;
        Rect bounds = tabLayout.f7228n2.getBounds();
        tabLayout.f7228n2.setBounds(bounds.left, 0, bounds.right, i11);
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
        super.onLayout(z9, i11, i12, i13, i14);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i11, int i12) {
        boolean z9;
        int dimensionPixelSize;
        TabLayout tabLayout = this.f27983a;
        Typeface typeface = tabLayout.f7196U2;
        Typeface typeface2 = tabLayout.f7195T2;
        int i13 = tabLayout.f7199W2;
        int i14 = tabLayout.f7251y2;
        int i15 = Integer.MIN_VALUE;
        if (i14 == 13) {
            int childCount = getChildCount();
            int size = View.MeasureSpec.getSize(i11);
            int i16 = 0;
            for (int i17 = 0; i17 < childCount; i17++) {
                View childAt = getChildAt(i17);
                if (childAt.getVisibility() == 0) {
                    i16++;
                    if (childAt instanceof C6352l) {
                    }
                }
            }
            if (tabLayout.f7231o3) {
                dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.sesl_tablayout_small_screen_icon_only_width);
            } else {
                dimensionPixelSize = getResources().getDimensionPixelSize(i16 != 1 ? i16 != 2 ? R.dimen.sesl_tablayout_maintab_floating_icon_only_min_width_count_over_3 : R.dimen.sesl_tablayout_maintab_floating_icon_only_min_width_count_2 : R.dimen.sesl_tablayout_maintab_floating_icon_only_min_width_count_1);
            }
            for (int i18 = 0; i18 < childCount; i18++) {
                View childAt2 = getChildAt(i18);
                if (childAt2.getVisibility() == 0) {
                    childAt2.setMinimumWidth(dimensionPixelSize);
                    if (childAt2 instanceof C6352l) {
                        ((C6352l) childAt2).f28001b.setTypeface(typeface2);
                    }
                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), i12);
                }
            }
            int iMax = 0;
            for (int i19 = 0; i19 < childCount; i19++) {
                View childAt3 = getChildAt(i19);
                if (childAt3.getVisibility() == 0) {
                    iMax = Math.max(iMax, childAt3.getMeasuredWidth());
                    if (childAt3 instanceof C6352l) {
                        C6352l c6352l = (C6352l) childAt3;
                        c6352l.f28001b.setTypeface(c6352l.isSelected() ? typeface2 : typeface);
                    }
                }
            }
            if (iMax == 0) {
                super.onMeasure(i11, i12);
                return;
            }
            int i21 = iMax * childCount;
            int iMin = Math.min(size, getResources().getDimensionPixelSize(R.dimen.sesl_tablayout_maintab_container_max_width));
            if (i21 <= ((iMin - ((tabLayout.f7208c3 * 2) + ((childCount - 1) * tabLayout.f7206b3))) - getPaddingLeft()) - getPaddingRight()) {
                for (int i22 = 0; i22 < childCount; i22++) {
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i22).getLayoutParams();
                    if (layoutParams.width != iMax || layoutParams.weight != 0.0f) {
                        layoutParams.width = iMax;
                        layoutParams.weight = 0.0f;
                    }
                }
                if (tabLayout.f7245v2 == 0 && i13 == 1) {
                    tabLayout.f7245v2 = 1;
                }
            } else {
                tabLayout.f7245v2 = 0;
                tabLayout.m3745J(false);
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, tabLayout.f7245v2 == 0 ? 1073741824 : Integer.MIN_VALUE), i12);
            return;
        }
        boolean z11 = i14 == 14 && tabLayout.f7245v2 == 0 && tabLayout.f7200X2 == 0 && i13 != 1;
        if (z11) {
            for (int i23 = 0; i23 < getChildCount(); i23++) {
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) getChildAt(i23).getLayoutParams();
                layoutParams2.width = -2;
                layoutParams2.weight = 0.0f;
            }
        }
        super.onMeasure(i11, i12);
        if (View.MeasureSpec.getMode(i11) != 1073741824) {
            return;
        }
        if (z11) {
            int size2 = View.MeasureSpec.getSize(i11);
            int childCount2 = getChildCount();
            int[] iArr = new int[childCount2];
            int i24 = 0;
            int i25 = 0;
            int i26 = 0;
            int i27 = 0;
            int i28 = 0;
            while (i24 < childCount2) {
                View childAt4 = getChildAt(i24);
                if (childAt4.getVisibility() != 8) {
                    i26++;
                    LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) childAt4.getLayoutParams();
                    int marginEnd = layoutParams3.getMarginEnd() + layoutParams3.getMarginStart() + i25;
                    TextView textView = childAt4 instanceof C6352l ? ((C6352l) childAt4).f28001b : null;
                    if (textView != null) {
                        textView.setTypeface(typeface2);
                    }
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec(size2, i15), ViewGroup.getChildMeasureSpec(i12, getPaddingBottom() + getPaddingTop() + layoutParams3.topMargin + layoutParams3.bottomMargin, layoutParams3.height));
                    int measuredWidth = childAt4.getMeasuredWidth();
                    iArr[i24] = measuredWidth;
                    i28 += measuredWidth;
                    int iMax2 = Math.max(i27, measuredWidth);
                    if (textView != null) {
                        textView.setTypeface(childAt4.isSelected() ? typeface2 : typeface);
                    }
                    i27 = iMax2;
                    i25 = marginEnd;
                }
                i24++;
                i15 = Integer.MIN_VALUE;
            }
            int paddingLeft = ((size2 - getPaddingLeft()) - getPaddingRight()) - i25;
            if (i26 != 0 && i27 != 0 && i28 <= paddingLeft) {
                int i29 = paddingLeft / i26;
                boolean z12 = i27 <= i29;
                int i31 = z12 ? 0 : (paddingLeft - i28) / i26;
                int i32 = paddingLeft - (z12 ? i26 * i29 : (i26 * i31) + i28);
                for (int i33 = 0; i33 < childCount2; i33++) {
                    View childAt5 = getChildAt(i33);
                    if (childAt5.getVisibility() != 8) {
                        ((LinearLayout.LayoutParams) childAt5.getLayoutParams()).width = (z12 ? i29 : iArr[i33] + i31) + (i32 > 0 ? 1 : 0);
                        i32--;
                    }
                }
            }
            super.onMeasure(i11, i12);
            return;
        }
        int i34 = tabLayout.f7251y2;
        if (i34 == 11 || i34 == 12) {
            boolean z13 = true;
            tabLayout.m3755q();
            int size3 = tabLayout.f7210d3 ? tabLayout.f7212e3 : View.MeasureSpec.getSize(i11);
            int childCount3 = getChildCount();
            int[] iArr2 = new int[childCount3];
            int i35 = 0;
            for (int i36 = 0; i36 < childCount3; i36++) {
                View childAt6 = getChildAt(i36);
                if (childAt6.getVisibility() == 0) {
                    childAt6.measure(View.MeasureSpec.makeMeasureSpec(tabLayout.f7239s2, 0), i12);
                    int measuredWidth2 = (tabLayout.f7204a3 * 2) + childAt6.getMeasuredWidth();
                    iArr2[i36] = measuredWidth2;
                    i35 += measuredWidth2;
                }
            }
            int i37 = size3 / childCount3;
            if (i35 > size3) {
                for (int i38 = 0; i38 < childCount3; i38++) {
                    ((LinearLayout.LayoutParams) getChildAt(i38).getLayoutParams()).width = iArr2[i38];
                }
            } else {
                if (tabLayout.f7251y2 == 11) {
                    int i39 = 0;
                    while (true) {
                        if (i39 >= childCount3) {
                            z13 = false;
                            break;
                        } else if (iArr2[i39] > i37) {
                            break;
                        } else {
                            i39++;
                        }
                    }
                }
                if (z13) {
                    int i41 = (size3 - i35) / childCount3;
                    for (int i42 = 0; i42 < childCount3; i42++) {
                        ((LinearLayout.LayoutParams) getChildAt(i42).getLayoutParams()).width = iArr2[i42] + i41;
                    }
                } else {
                    for (int i43 = 0; i43 < childCount3; i43++) {
                        ((LinearLayout.LayoutParams) getChildAt(i43).getLayoutParams()).width = i37;
                    }
                }
            }
            if (i35 > size3) {
                size3 = i35;
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size3, 1073741824), i12);
            return;
        }
        if (tabLayout.f7245v2 == 1 || i34 == 2 || i13 == 1) {
            int childCount4 = getChildCount();
            if (tabLayout.f7245v2 == 0 && i13 == 1) {
                for (int i44 = 0; i44 < childCount4; i44++) {
                    View childAt7 = getChildAt(i44);
                    LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) childAt7.getLayoutParams();
                    layoutParams4.width = -2;
                    layoutParams4.weight = 0.0f;
                    childAt7.measure(View.MeasureSpec.makeMeasureSpec(0, 0), i12);
                }
            }
            int iMax3 = 0;
            for (int i45 = 0; i45 < childCount4; i45++) {
                View childAt8 = getChildAt(i45);
                if (childAt8.getVisibility() == 0) {
                    iMax3 = Math.max(iMax3, childAt8.getMeasuredWidth());
                }
            }
            if (iMax3 <= 0) {
                return;
            }
            if (iMax3 * childCount4 <= getMeasuredWidth() - (((int) AbstractC8939k.m18234d(getContext(), 16)) * 2)) {
                boolean z14 = false;
                for (int i46 = 0; i46 < childCount4; i46++) {
                    LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) getChildAt(i46).getLayoutParams();
                    if (layoutParams5.width != iMax3 || layoutParams5.weight != 0.0f) {
                        layoutParams5.width = iMax3;
                        layoutParams5.weight = 0.0f;
                        z14 = true;
                    }
                }
                if (tabLayout.f7245v2 == 0 && i13 == 1) {
                    tabLayout.f7245v2 = 1;
                }
                z9 = z14;
            } else {
                tabLayout.f7245v2 = 0;
                tabLayout.m3745J(false);
                z9 = true;
            }
            if (z9) {
                super.onMeasure(i11, i12);
            }
        }
    }
}
