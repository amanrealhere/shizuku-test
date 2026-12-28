package p144fa;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.samsung.android.app.smartcapture.R;
import ga.AbstractC5124a;
import java.util.WeakHashMap;
import p083d4.AbstractC3898n0;
import p083d4.C3896m1;
import p545x9.AbstractC11660a6;

/* JADX INFO: renamed from: fa.q */
/* JADX INFO: loaded from: classes.dex */
public final class C4710q implements InterfaceC4707n {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ CollapsingToolbarLayout f23009a;

    public C4710q(CollapsingToolbarLayout collapsingToolbarLayout) {
        this.f23009a = collapsingToolbarLayout;
        int i11 = CollapsingToolbarLayout.f6922U2;
        collapsingToolbarLayout.m3664c();
    }

    /* JADX WARN: Code duplicated, block: B:82:0x0162  */
    /* JADX WARN: Code duplicated, block: B:84:0x0168  */
    /* JADX WARN: Code duplicated, block: B:87:0x0171  */
    @Override // p144fa.InterfaceC4707n
    /* JADX INFO: renamed from: a */
    public final void mo12182a(AppBarLayout appBarLayout, int i11) {
        int i12;
        float f11;
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        Drawable background;
        View viewFindViewById;
        CollapsingToolbarLayout collapsingToolbarLayout = this.f23009a;
        collapsingToolbarLayout.f6970w2 = i11;
        FrameLayout frameLayout = (FrameLayout) collapsingToolbarLayout.f6929G2.f22897b;
        int i13 = -i11;
        float f12 = i13;
        frameLayout.setTranslationY(f12 / 3.0f);
        if ((collapsingToolbarLayout.getParent() instanceof AppBarLayout) && (viewFindViewById = frameLayout.findViewById(R.id.app_bar_viewpager_layout_root)) != null && (viewFindViewById.getParent() instanceof AbstractC5124a)) {
            ViewGroup viewGroup = (ViewGroup) viewFindViewById.getParent();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams();
            AppBarLayout appBarLayout2 = (AppBarLayout) collapsingToolbarLayout.getParent();
            if (appBarLayout2 != null && marginLayoutParams != null) {
                int i14 = marginLayoutParams.topMargin;
                int i15 = appBarLayout2.f6862J2;
                if (i14 != i15) {
                    marginLayoutParams.topMargin = i15;
                    viewGroup.setLayoutParams(marginLayoutParams);
                }
            }
        }
        C3896m1 c3896m1 = collapsingToolbarLayout.f6973z2;
        int iM11312d = c3896m1 != null ? c3896m1.m11312d() : 0;
        int childCount = collapsingToolbarLayout.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = collapsingToolbarLayout.getChildAt(i16);
            C4709p c4709p = (C4709p) childAt.getLayoutParams();
            C4718y c4718yM3662b = CollapsingToolbarLayout.m3662b(childAt);
            if (collapsingToolbarLayout.f6950c != null && (childAt instanceof ActionBarContextView)) {
                if (((ActionBarContextView) childAt).getIsActionModeAccessibilityOn()) {
                    collapsingToolbarLayout.f6950c.setImportantForAccessibility(4);
                } else {
                    collapsingToolbarLayout.f6950c.setImportantForAccessibility(1);
                }
            }
            int i17 = c4709p.f23006a;
            if (i17 == 1) {
                c4718yM3662b.m12199b(AbstractC11660a6.m20947b(i13, 0, ((collapsingToolbarLayout.getHeight() - CollapsingToolbarLayout.m3662b(childAt).f23031b) - childAt.getHeight()) - ((FrameLayout.LayoutParams) ((C4709p) childAt.getLayoutParams())).bottomMargin));
            } else if (i17 == 2) {
                c4718yM3662b.m12199b(Math.round(c4709p.f23007b * f12));
            }
        }
        collapsingToolbarLayout.m3667f();
        if (collapsingToolbarLayout.f6960n2 != null && iM11312d > 0) {
            collapsingToolbarLayout.postInvalidateOnAnimation();
        }
        if (!collapsingToolbarLayout.f6940O2) {
            if (collapsingToolbarLayout.f6956j2) {
                int height = collapsingToolbarLayout.getHeight();
                WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                collapsingToolbarLayout.f6947V1.m18200A(Math.abs(i11) / ((height - collapsingToolbarLayout.getMinimumHeight()) - iM11312d));
                return;
            }
            return;
        }
        appBarLayout.getWindowVisibleDisplayFrame(new Rect());
        int iAbs = Math.abs(appBarLayout.getTop());
        float height2 = collapsingToolbarLayout.getHeight() * 0.143f;
        float f13 = iAbs;
        float f14 = 0.0f;
        float f15 = 255.0f - ((f13 - 0.0f) * (100.0f / height2));
        if (f15 < 0.0f) {
            f15 = 0.0f;
        } else if (f15 > 255.0f || (i11 == 0 && f15 < 255.0f)) {
            f15 = 255.0f;
        }
        float f16 = f15 / 255.0f;
        boolean z9 = appBarLayout.getBottom() <= ((int) collapsingToolbarLayout.f6944R2) || appBarLayout.m3620k();
        frameLayout.setAlpha(z9 ? 0.0f : f16);
        ViewGroup viewGroup2 = collapsingToolbarLayout.f6950c;
        if (viewGroup2 instanceof Toolbar) {
            Toolbar toolbar = (Toolbar) viewGroup2;
            if (f16 == 1.0f) {
                toolbar.setTitleAccessibilityEnabled(false);
            } else if (f16 == 0.0f) {
                toolbar.setTitleAccessibilityEnabled(true);
            }
            if (!z9) {
                float height3 = (f13 - (collapsingToolbarLayout.getHeight() * 0.35f)) * (150.0f / height2);
                if (height3 >= 0.0f) {
                    if (height3 <= 255.0f) {
                        f14 = height3;
                    }
                }
                i12 = (int) f14;
                f11 = f14 / 255.0f;
                if (collapsingToolbarLayout.f6946T2) {
                    toolbar.f1193U2 = f11;
                    appCompatTextView2 = toolbar.f1198b;
                    if (appCompatTextView2 != null) {
                        appCompatTextView2.setAlpha(f11);
                    }
                    background = toolbar.getBackground();
                    if (background != null) {
                        background.mutate().setAlpha(i12);
                    }
                }
                if (!TextUtils.isEmpty(toolbar.getSubtitle()) || (appCompatTextView = toolbar.f1199c) == null) {
                }
                appCompatTextView.setAlpha(f11);
                return;
            }
            toolbar.setTitleAccessibilityEnabled(true);
            f14 = 255.0f;
            i12 = (int) f14;
            f11 = f14 / 255.0f;
            if (collapsingToolbarLayout.f6946T2) {
                toolbar.f1193U2 = f11;
                appCompatTextView2 = toolbar.f1198b;
                if (appCompatTextView2 != null) {
                    appCompatTextView2.setAlpha(f11);
                }
                background = toolbar.getBackground();
                if (background != null) {
                    background.mutate().setAlpha(i12);
                }
            }
            if (TextUtils.isEmpty(toolbar.getSubtitle())) {
            }
        }
    }
}
