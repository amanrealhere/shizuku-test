package com.samsung.android.app.sdk.deepsky.textextraction.selectionui.handle.draw;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.RotateDrawable;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.data.SelectableCharacter;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.data.SelectableOcrResult;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.util.DrawUtil;
import com.samsung.android.app.sdk.deepsky.textextraction.util.PointUtil;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 &2\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J \u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\tH\u0016J#\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u0012H\u0016¢\u0006\u0002\u0010\u001bJ \u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\t2\u0006\u0010 \u001a\u00020\tH\u0016J \u0010!\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\t2\u0006\u0010 \u001a\u00020\tH\u0016J \u0010\"\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\t2\u0006\u0010 \u001a\u00020\tH\u0016J+\u0010\u001c\u001a\u00020\u00122\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u001f\u001a\u00020\t2\u0006\u0010 \u001a\u00020\tH\u0002¢\u0006\u0002\u0010%¨\u0006'"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/handle/draw/RtlStartHandle;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/handle/draw/HandleDrawStrategy;", "<init>", "()V", "getRotateDrawable", "Landroid/graphics/drawable/RotateDrawable;", "context", "Landroid/content/Context;", WiggleAnimationConfig.KEY_COLORINT, "", "isGradientEnabled", "", "gradientColors", "", "gradientPositions", "", "getShadowDrawable", "getTouchableAreaRect", "Landroid/graphics/Rect;", "drawAreaRect", "touchableArea", "rotationAngle", "getRotatedDefaultRect", "", "Landroid/graphics/Point;", "angle", "defaultRect", "(ILandroid/graphics/Rect;)[Landroid/graphics/Point;", "getDefaultRect", "handleDrawInfo", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/handle/draw/HandleDrawInfo;", "drawableWidth", "drawableHeight", "getDefaultRectForAnimation", "getEffectiveTouchPoint", "touchPoint", "targetPoly", "([Landroid/graphics/Point;II)Landroid/graphics/Rect;", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class RtlStartHandle implements HandleDrawStrategy {
    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.handle.draw.HandleDrawStrategy
    public Rect getDefaultRect(HandleDrawInfo handleDrawInfo, int drawableWidth, int drawableHeight) {
        AbstractC6405j.m14278f(handleDrawInfo, "handleDrawInfo");
        return getDefaultRect(handleDrawInfo.getSelectedChar().getPoly(), drawableWidth, drawableHeight);
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.handle.draw.HandleDrawStrategy
    public Rect getDefaultRectForAnimation(HandleDrawInfo handleDrawInfo, int drawableWidth, int drawableHeight) {
        Point[] poly;
        AbstractC6405j.m14278f(handleDrawInfo, "handleDrawInfo");
        SelectableCharacter charForAnimation = handleDrawInfo.getCharForAnimation();
        if (charForAnimation == null || (poly = charForAnimation.getPoly()) == null) {
            poly = SelectableOcrResult.INSTANCE.getEMPTY_CHARACTER().getPoly();
        }
        return getDefaultRect(poly, drawableWidth, drawableHeight);
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.handle.draw.HandleDrawStrategy
    public Point getEffectiveTouchPoint(Point touchPoint, int drawableWidth, int drawableHeight) {
        AbstractC6405j.m14278f(touchPoint, "touchPoint");
        int i11 = drawableWidth / 2;
        return new Point(touchPoint.x - i11, touchPoint.y - i11);
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.handle.draw.HandleDrawStrategy
    public RotateDrawable getRotateDrawable(Context context, int color, boolean isGradientEnabled, int[] gradientColors, float[] gradientPositions) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(gradientColors, "gradientColors");
        return DrawUtil.INSTANCE.createRightHandleDrawable(context, color, isGradientEnabled, gradientColors, gradientPositions);
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.handle.draw.HandleDrawStrategy
    public Point[] getRotatedDefaultRect(int angle, Rect defaultRect) {
        AbstractC6405j.m14278f(defaultRect, "defaultRect");
        return PointUtil.INSTANCE.getRotatedRect(defaultRect, angle, new Point(defaultRect.left, defaultRect.top));
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.handle.draw.HandleDrawStrategy
    public RotateDrawable getShadowDrawable(Context context) {
        AbstractC6405j.m14278f(context, "context");
        return DrawUtil.INSTANCE.createRightHandleShadowDrawable(context);
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.handle.draw.HandleDrawStrategy
    public Rect getTouchableAreaRect(Rect drawAreaRect, Rect touchableArea, int rotationAngle) {
        AbstractC6405j.m14278f(drawAreaRect, "drawAreaRect");
        AbstractC6405j.m14278f(touchableArea, "touchableArea");
        PointUtil pointUtil = PointUtil.INSTANCE;
        return pointUtil.getRectContainingPoly(pointUtil.getRotatedRect(touchableArea, rotationAngle, new Point(drawAreaRect.left, drawAreaRect.top)));
    }

    private final Rect getDefaultRect(Point[] targetPoly, int drawableWidth, int drawableHeight) {
        Point point = targetPoly[3];
        int i11 = point.x;
        int i12 = point.y;
        return new Rect(i11, i12, drawableWidth + i11, drawableHeight + i12);
    }
}
