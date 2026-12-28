package com.samsung.android.app.sdk.deepsky.textextraction.selectionui.helper;

import android.content.Context;
import android.graphics.Point;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Magnifier;
import com.samsung.android.app.sdk.deepsky.textextraction.R$dimen;
import com.samsung.android.app.sdk.deepsky.textextraction.util.VectorUtil;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0000\u0018\u0000 )2\u00020\u0001:\u0001)B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000e\u001a\u00020\r2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0015¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\"\u0010 \u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b \u0010\"\"\u0004\b#\u0010$R\"\u0010%\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010!\u001a\u0004\b%\u0010\"\"\u0004\b&\u0010$R\u0018\u0010'\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/helper/MagnifierHelper;", "", "Landroid/content/Context;", "context", "Landroid/view/View;", "teView", "<init>", "(Landroid/content/Context;Landroid/view/View;)V", "", "Landroid/graphics/Point;", "linePoly", "", ImageConst.ImageUpscaleConst.KEY_SCALE_FACTOR, "", "canShowMagnifier", "([Landroid/graphics/Point;F)Z", "", "lineHeight", "Landroid/widget/Magnifier;", "initMagnifier", "(I)Landroid/widget/Magnifier;", "", "setMagnifierZoom", "(IF)V", "Landroid/view/MotionEvent;", "event", "handleTouchEvent", "(Landroid/view/MotionEvent;[Landroid/graphics/Point;F)Z", "dismiss", "()V", "Landroid/content/Context;", "Landroid/view/View;", "isShowing", "Z", "()Z", "setShowing", "(Z)V", "isEnabled", "setEnabled", "magnifier", "Landroid/widget/Magnifier;", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class MagnifierHelper {
    private final Context context;
    private boolean isEnabled;
    private boolean isShowing;
    private Magnifier magnifier;
    private final View teView;

    public MagnifierHelper(Context context, View teView) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(teView, "teView");
        this.context = context;
        this.teView = teView;
        this.isEnabled = true;
    }

    private final boolean canShowMagnifier(Point[] linePoly, float scaleFactor) {
        return this.isEnabled && this.isShowing && scaleFactor == 1.0f && !VectorUtil.INSTANCE.isTilted(linePoly, 25.0f);
    }

    private final Magnifier initMagnifier(int lineHeight) {
        Magnifier magnifierBuild = new Magnifier.Builder(this.teView).setCornerRadius(this.context.getResources().getDimension(R$dimen.magnifier_corner_radius)).setDefaultSourceToMagnifierOffset(0, this.context.getResources().getDimensionPixelOffset(R$dimen.magnifier_vertical_offset) + (-lineHeight)).build();
        AbstractC6405j.m14277e(magnifierBuild, "build(...)");
        return magnifierBuild;
    }

    private final void setMagnifierZoom(int lineHeight, float scaleFactor) {
        Magnifier magnifier = this.magnifier;
        if (magnifier != null) {
            magnifier.setZoom(((magnifier.getHeight() / lineHeight) * 0.5f) / scaleFactor);
        }
    }

    public final void dismiss() {
        this.isShowing = false;
        Magnifier magnifier = this.magnifier;
        if (magnifier != null) {
            magnifier.dismiss();
        }
        this.magnifier = null;
    }

    public final boolean handleTouchEvent(MotionEvent event, Point[] linePoly, float scaleFactor) {
        AbstractC6405j.m14278f(event, "event");
        AbstractC6405j.m14278f(linePoly, "linePoly");
        if (!canShowMagnifier(linePoly, scaleFactor)) {
            dismiss();
            return false;
        }
        if (event.getAction() != 2) {
            return false;
        }
        int iCalcDistanceFromPointToPoint = VectorUtil.INSTANCE.calcDistanceFromPointToPoint(linePoly[0], linePoly[3]);
        if (this.magnifier == null) {
            this.magnifier = initMagnifier(iCalcDistanceFromPointToPoint);
        }
        setMagnifierZoom(iCalcDistanceFromPointToPoint, scaleFactor);
        int i11 = (linePoly[0].y + linePoly[2].y) / 2;
        int[] iArr = new int[2];
        this.teView.getLocationOnScreen(iArr);
        float rawX = ((event.getRawX() - iArr[0]) / scaleFactor) + this.context.getResources().getDimensionPixelOffset(R$dimen.magnifier_horizontal_offset);
        float f11 = i11 * scaleFactor;
        Magnifier magnifier = this.magnifier;
        if (magnifier == null) {
            return true;
        }
        magnifier.show(rawX, f11);
        return true;
    }

    public final void setEnabled(boolean z9) {
        this.isEnabled = z9;
    }

    public final void setShowing(boolean z9) {
        this.isShowing = z9;
    }
}
