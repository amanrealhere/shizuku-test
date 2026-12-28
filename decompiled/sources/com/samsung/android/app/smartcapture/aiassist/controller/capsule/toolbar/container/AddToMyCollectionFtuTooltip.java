package com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.container;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Insets;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.util.PreferenceUtil;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p004a3.AbstractC0073a;
import p522w9.AbstractC11346v1;
import p545x9.AbstractC11726g0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/toolbar/container/AddToMyCollectionFtuTooltip;", "", "<init>", "()V", "TooltipPlacement", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AddToMyCollectionFtuTooltip {

    /* JADX INFO: renamed from: a */
    public static final AddToMyCollectionFtuTooltip f11233a = new AddToMyCollectionFtuTooltip();

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/toolbar/container/AddToMyCollectionFtuTooltip$TooltipPlacement;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class TooltipPlacement {

        /* JADX INFO: renamed from: a */
        public final int f11234a;

        /* JADX INFO: renamed from: b */
        public final int f11235b;

        /* JADX INFO: renamed from: c */
        public final boolean f11236c;

        /* JADX INFO: renamed from: d */
        public final int f11237d;

        /* JADX INFO: renamed from: e */
        public final boolean f11238e;

        /* JADX INFO: renamed from: f */
        public final float f11239f;

        public TooltipPlacement(int i11, int i12, boolean z9, int i13, boolean z11, float f11) {
            this.f11234a = i11;
            this.f11235b = i12;
            this.f11236c = z9;
            this.f11237d = i13;
            this.f11238e = z11;
            this.f11239f = f11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TooltipPlacement)) {
                return false;
            }
            TooltipPlacement tooltipPlacement = (TooltipPlacement) obj;
            return this.f11234a == tooltipPlacement.f11234a && this.f11235b == tooltipPlacement.f11235b && this.f11236c == tooltipPlacement.f11236c && this.f11237d == tooltipPlacement.f11237d && this.f11238e == tooltipPlacement.f11238e && Float.compare(this.f11239f, tooltipPlacement.f11239f) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f11239f) + AbstractC0073a.m151c(AbstractC2834b.m8485b(this.f11237d, AbstractC0073a.m151c(AbstractC2834b.m8485b(this.f11235b, Integer.hashCode(this.f11234a) * 31, 31), 31, this.f11236c), 31), 31, this.f11238e);
        }

        public final String toString() {
            StringBuilder sbM8502s = AbstractC2834b.m8502s("TooltipPlacement(x=", ", y=", ", isBelow=", this.f11234a, this.f11235b);
            sbM8502s.append(this.f11236c);
            sbM8502s.append(", anchorCenterX=");
            sbM8502s.append(this.f11237d);
            sbM8502s.append(", fitsSafeBounds=");
            sbM8502s.append(this.f11238e);
            sbM8502s.append(", overlapArea=");
            sbM8502s.append(this.f11239f);
            sbM8502s.append(")");
            return sbM8502s.toString();
        }
    }

    private AddToMyCollectionFtuTooltip() {
    }

    /* JADX INFO: renamed from: a */
    public static TooltipPlacement m5795a(FrameLayout frameLayout, View view, View view2, RectF rectF, int i11, int i12) {
        Insets insets;
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        int[] iArr3 = new int[2];
        frameLayout.getLocationOnScreen(iArr);
        view.getLocationOnScreen(iArr2);
        view2.getLocationOnScreen(iArr3);
        WindowInsets rootWindowInsets = frameLayout.getRootWindowInsets();
        Rect rect = (rootWindowInsets == null || (insets = rootWindowInsets.getInsets(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout())) == null) ? new Rect(0, 0, frameLayout.getResources().getDisplayMetrics().widthPixels, frameLayout.getHeight()) : new Rect(insets.left, insets.top, frameLayout.getResources().getDisplayMetrics().widthPixels - insets.right, frameLayout.getHeight() - insets.bottom);
        int width = (view.getWidth() / 2) + (iArr2[0] - iArr[0]);
        int width2 = (view2.getWidth() / 2) + (iArr3[0] - iArr[0]);
        int i13 = iArr3[1] - iArr[1];
        int height = view2.getHeight() + i13;
        int dimensionPixelSize = view.getResources().getDimensionPixelSize(R.dimen.ai_select_add_to_my_collection_ftu_toolbar_margin);
        int i14 = width2 - (i11 / 2);
        int i15 = rect.left;
        int i16 = rect.right - i11;
        if (i16 < i15) {
            i16 = i15;
        }
        int iM20596c = AbstractC11346v1.m20596c(i14, i15, i16);
        RectF rectF2 = rectF == null ? new RectF() : rectF;
        int i17 = rect.top;
        int i18 = rect.bottom - i12;
        int i19 = i18 < i17 ? i17 : i18;
        List listM15780j = AbstractC7333p.m15780j(m5798d(i17, i19, iM20596c, i11, i12, width, rectF2, height + dimensionPixelSize, true), m5798d(i17, i19, iM20596c, i11, i12, width, rectF2, (i13 - i12) - dimensionPixelSize, false));
        final AddToMyCollectionFtuTooltip$selectPlacement$$inlined$thenBy$1 addToMyCollectionFtuTooltip$selectPlacement$$inlined$thenBy$1 = new AddToMyCollectionFtuTooltip$selectPlacement$$inlined$thenBy$1(new AddToMyCollectionFtuTooltip$selectPlacement$$inlined$compareBy$1());
        return (TooltipPlacement) AbstractC7332o.m15739a0(listM15780j, new Comparator() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.container.AddToMyCollectionFtuTooltip$selectPlacement$$inlined$thenBy$2
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                Integer num = 1;
                int iCompare = addToMyCollectionFtuTooltip$selectPlacement$$inlined$thenBy$1.compare(obj, obj2);
                if (iCompare != 0) {
                    return iCompare;
                }
                return AbstractC11726g0.m21021b(((AddToMyCollectionFtuTooltip.TooltipPlacement) obj).f11236c ? 0 : num, ((AddToMyCollectionFtuTooltip.TooltipPlacement) obj2).f11236c ? 0 : 1);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public static boolean m5796b(FrameLayout frameLayout) {
        View viewFindViewById = frameLayout.findViewById(R.id.add_to_my_collection_ftu_tooltip);
        if (viewFindViewById == null) {
            return false;
        }
        m5797c(viewFindViewById, frameLayout);
        PreferenceUtil preferenceUtil = PreferenceUtil.f12448a;
        Context context = frameLayout.getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        preferenceUtil.getClass();
        if (!PreferenceUtil.m6100a(context).getBoolean("add_to_my_collection_ftu_displayed", false)) {
            SharedPreferences.Editor editorEdit = PreferenceUtil.m6100a(context).edit();
            editorEdit.putBoolean("add_to_my_collection_ftu_displayed", true).apply();
            editorEdit.apply();
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static void m5797c(View view, FrameLayout frameLayout) {
        Object tag = view.getTag(R.id.add_to_my_collection_ftu_tooltip);
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = tag instanceof ViewTreeObserver.OnPreDrawListener ? (ViewTreeObserver.OnPreDrawListener) tag : null;
        ViewTreeObserver viewTreeObserver = frameLayout.getViewTreeObserver();
        if (!viewTreeObserver.isAlive()) {
            viewTreeObserver = null;
        }
        if (viewTreeObserver != null && onPreDrawListener != null) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
        }
        view.setTag(R.id.add_to_my_collection_ftu_tooltip, null);
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final TooltipPlacement m5798d(int i11, int i12, int i13, int i14, int i15, int i16, RectF rectF, int i17, boolean z9) {
        int iM20596c = AbstractC11346v1.m20596c(i17, i11, i12);
        RectF rectF2 = new RectF(i13, iM20596c, i14 + i13, i15 + iM20596c);
        boolean z11 = iM20596c == i17;
        f11233a.getClass();
        float fMin = Math.min(rectF2.right, rectF.right) - Math.max(rectF2.left, rectF.left);
        float fMin2 = Math.min(rectF2.bottom, rectF.bottom) - Math.max(rectF2.top, rectF.top);
        float f11 = 0.0f;
        if (fMin > 0.0f && fMin2 > 0.0f) {
            f11 = fMin * fMin2;
        }
        return new TooltipPlacement(i13, iM20596c, z9, i16, z11, f11);
    }

    /* JADX INFO: renamed from: e */
    public static void m5799e(View view, FrameLayout frameLayout, View view2, View view3, RectF rectF) {
        TooltipPlacement tooltipPlacementM5795a = m5795a(frameLayout, view2, view3, rectF, view.getMeasuredWidth(), view.getMeasuredHeight());
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        AbstractC6405j.m14276d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        int i11 = layoutParams2.leftMargin;
        int i12 = tooltipPlacementM5795a.f11234a;
        int i13 = tooltipPlacementM5795a.f11235b;
        if (i11 != i12 || layoutParams2.topMargin != i13) {
            layoutParams2.leftMargin = i12;
            layoutParams2.topMargin = i13;
            view.setLayoutParams(layoutParams2);
        }
        View viewFindViewById = view.findViewById(R.id.add_to_my_collection_ftu_tooltip_tail);
        int measuredWidth = (tooltipPlacementM5795a.f11237d - tooltipPlacementM5795a.f11234a) - (viewFindViewById.getMeasuredWidth() / 2);
        int measuredWidth2 = view.getMeasuredWidth() - viewFindViewById.getMeasuredWidth();
        if (measuredWidth2 < 0) {
            measuredWidth2 = 0;
        }
        int iM20596c = AbstractC11346v1.m20596c(measuredWidth, 0, measuredWidth2);
        ViewGroup.LayoutParams layoutParams3 = viewFindViewById.getLayoutParams();
        AbstractC6405j.m14276d(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
        if (layoutParams4.leftMargin == iM20596c) {
            layoutParams4 = null;
        }
        if (layoutParams4 != null) {
            layoutParams4.leftMargin = iM20596c;
            viewFindViewById.setLayoutParams(layoutParams4);
        }
        viewFindViewById.setTranslationY(-view.getResources().getDisplayMetrics().density);
    }
}
