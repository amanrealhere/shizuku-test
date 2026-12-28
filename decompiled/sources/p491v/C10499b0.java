package p491v;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.hardware.display.DisplayManager;
import android.transition.Transition;
import android.transition.TransitionInflater;
import android.transition.TransitionSet;
import android.util.AttributeSet;
import android.view.Display;
import android.view.KeyCharacterMap;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.PopupWindow;
import com.samsung.android.app.smartcapture.R;
import java.lang.reflect.Method;
import p179h.AbstractC5200a;
import p306m8.C7238b;
import p545x9.AbstractC11804m6;
import p578y9.AbstractC12504lb;
import p578y9.AbstractC12540nb;
import p578y9.AbstractC12673v0;

/* JADX INFO: renamed from: v.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class C10499b0 extends PopupWindow {

    /* JADX INFO: renamed from: f */
    public static final boolean f41998f;

    /* JADX INFO: renamed from: g */
    public static final int[] f41999g;

    /* JADX INFO: renamed from: a */
    public final Context f42000a;

    /* JADX INFO: renamed from: b */
    public final Rect f42001b;

    /* JADX INFO: renamed from: c */
    public final boolean f42002c;

    /* JADX INFO: renamed from: d */
    public final int f42003d;

    /* JADX INFO: renamed from: e */
    public boolean f42004e;

    static {
        f41998f = AbstractC12673v0.m22196a() >= 140500;
        f41999g = new int[]{R.drawable.sesl_menu_popup_background, R.drawable.sesl_menu_popup_background_dark};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10499b0(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11, 0);
        boolean z9 = false;
        this.f42001b = new Rect();
        C7238b c7238bM15540C = C7238b.m15540C(context, attributeSet, AbstractC5200a.f24275s, i11);
        TypedArray typedArray = (TypedArray) c7238bM15540C.f30698c;
        if (typedArray.hasValue(2)) {
            setOverlapAnchor(typedArray.getBoolean(2, false));
        }
        this.f42000a = context;
        Transition transitionM19793a = m19793a(typedArray.getResourceId(3, 0));
        Transition transitionM19793a2 = m19793a(typedArray.getResourceId(4, 0));
        setEnterTransition(transitionM19793a);
        setExitTransition(transitionM19793a2);
        int resourceId = typedArray.getResourceId(0, -1);
        boolean z11 = false;
        for (int i12 : f41999g) {
            if (i12 == resourceId) {
                z11 = true;
            }
        }
        setBackgroundDrawable(c7238bM15540C.m15566s(0));
        this.f42004e = !z11;
        c7238bM15540C.m15545F();
        if (!ViewConfiguration.get(context).hasPermanentMenuKey() && !KeyCharacterMap.deviceHasKey(4)) {
            z9 = true;
        }
        this.f42002c = z9;
        this.f42003d = this.f42000a.getResources().getDimensionPixelSize(R.dimen.sesl_navigation_bar_height);
    }

    /* JADX INFO: renamed from: a */
    public final Transition m19793a(int i11) {
        Transition transitionInflateTransition;
        if (i11 == 0 || i11 == 17760256 || (transitionInflateTransition = TransitionInflater.from(this.f42000a).inflateTransition(i11)) == null) {
            return null;
        }
        if ((transitionInflateTransition instanceof TransitionSet) && ((TransitionSet) transitionInflateTransition).getTransitionCount() == 0) {
            return null;
        }
        return transitionInflateTransition;
    }

    @Override // android.widget.PopupWindow
    public final int getMaxAvailableHeight(View view, int i11, boolean z9) {
        Context context;
        DisplayManager displayManager;
        Display display;
        Activity activity;
        Rect rect = new Rect();
        if (z9) {
            Method methodM21105d = AbstractC11804m6.m21105d(View.class, "getWindowDisplayFrame", Rect.class);
            if (methodM21105d != null) {
                AbstractC11804m6.m21109h(view, methodM21105d, rect);
            }
            if (this.f42002c && this.f42000a.getResources().getConfiguration().orientation != 2) {
                rect.bottom -= this.f42003d;
            }
        } else {
            view.getWindowVisibleDisplayFrame(rect);
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i12 = 0;
        if (f41998f && (context = this.f42000a) != null && (displayManager = (DisplayManager) context.getSystemService("display")) != null && (display = displayManager.getDisplay(0)) != null && AbstractC12504lb.m22017a()) {
            Context baseContext = this.f42000a;
            while (true) {
                if (!(baseContext instanceof ContextWrapper)) {
                    activity = null;
                    break;
                }
                if (baseContext instanceof Activity) {
                    activity = (Activity) baseContext;
                    break;
                }
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
            }
            if (activity == null || !activity.isInMultiWindowMode()) {
                Point point = new Point();
                display.getRealSize(point);
                if (AbstractC12540nb.m22061b()) {
                    if (this.f42000a.getResources().getConfiguration().orientation == 2) {
                        int i13 = point.y;
                        int i14 = point.x;
                        i12 = i13 > i14 ? i14 / 2 : i13 / 2;
                    }
                } else if (AbstractC12540nb.m22062c() && this.f42000a.getResources().getConfiguration().orientation == 1) {
                    int i15 = point.y;
                    int i16 = point.x;
                    i12 = i15 > i16 ? i15 / 2 : i16 / 2;
                }
            }
        }
        int height = (((i12 == 0 || iArr[1] >= i12) ? rect.bottom : i12) - (getOverlapAnchor() ? iArr[1] : view.getHeight() + iArr[1])) - i11;
        int i17 = iArr[1];
        if (i12 == 0 || i17 < i12) {
            i12 = rect.top;
        }
        int iMax = Math.max(height, (i17 - i12) + i11);
        if (getBackground() == null) {
            return iMax;
        }
        Drawable background = getBackground();
        Rect rect2 = this.f42001b;
        background.getPadding(rect2);
        return iMax - (rect2.top + rect2.bottom);
    }

    @Override // android.widget.PopupWindow
    public final void setBackgroundDrawable(Drawable drawable) {
        this.f42004e = true;
        super.setBackgroundDrawable(drawable);
    }
}
