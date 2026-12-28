package com.samsung.android.app.sdk.deepsky.textextraction.selectionui.util;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RotateDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.util.TypedValue;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.sdk.deepsky.textextraction.R$color;
import com.samsung.android.app.sdk.deepsky.textextraction.R$drawable;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.textextraction.result.EntityData;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.sdk.deepsky.textextraction.util.PointUtil;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import im.C5685a;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import lu.InterfaceC6854c;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.C7339v;
import p200hv.C5479h;
import p276l3.AbstractC6559k;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001>B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001f\u001a\u00020\u001e2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b¢\u0006\u0004\b\u001f\u0010 J7\u0010(\u001a\u00020'2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020#2\b\u0010&\u001a\u0004\u0018\u00010%¢\u0006\u0004\b(\u0010)J7\u0010*\u001a\u00020'2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020#2\b\u0010&\u001a\u0004\u0018\u00010%¢\u0006\u0004\b*\u0010)J\u0015\u0010+\u001a\u00020'2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b+\u0010,J\u0015\u0010-\u001a\u00020'2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b-\u0010,J%\u00102\u001a\u00020.2\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020.2\u0006\u00101\u001a\u00020\u0016¢\u0006\u0004\b2\u00103J%\u00104\u001a\u00020\u00182\u0006\u0010/\u001a\u00020\u00182\u0006\u00100\u001a\u00020\u00182\u0006\u00101\u001a\u00020\u0016¢\u0006\u0004\b4\u00105R\u001a\u00106\u001a\u00020#8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001a\u0010:\u001a\u00020%8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=¨\u0006?"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/util/DrawUtil;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/graphics/drawable/Drawable;", "createShadowDrawable", "(Landroid/content/Context;)Landroid/graphics/drawable/Drawable;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData;", "ocrData", "", "logOcrData", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/OcrData;)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/EntityData;", "entityData", "logEntityData", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/EntityData;)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/TextData;", "textData", "logTextData", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/TextData;)V", "", "dp", "", "convertDpToPx", "(Landroid/content/Context;Ljava/lang/Float;)I", "", "Landroid/graphics/Point;", "poly", "", "isLeftToRightText", "([Landroid/graphics/Point;)Z", WiggleAnimationConfig.KEY_COLORINT, "isGradientEnabled", "", "gradientColors", "", "gradientPositions", "Landroid/graphics/drawable/RotateDrawable;", "createLeftHandleDrawable", "(Landroid/content/Context;IZ[I[F)Landroid/graphics/drawable/RotateDrawable;", "createRightHandleDrawable", "createLeftHandleShadowDrawable", "(Landroid/content/Context;)Landroid/graphics/drawable/RotateDrawable;", "createRightHandleShadowDrawable", "Landroid/graphics/Rect;", "start", "end", "fraction", "interpolateRect", "(Landroid/graphics/Rect;Landroid/graphics/Rect;F)Landroid/graphics/Rect;", "interpolateInt", "(IIF)I", "DEFAULT_GRADIENT_COLORS", "[I", "getDEFAULT_GRADIENT_COLORS$deepsky_sdk_textextraction_9_5_40_release", "()[I", "DEFAULT_GRADIENT_POSITIONS", "[F", "getDEFAULT_GRADIENT_POSITIONS$deepsky_sdk_textextraction_9_5_40_release", "()[F", "GradientOverlayDrawable", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class DrawUtil {
    public static final DrawUtil INSTANCE = new DrawUtil();
    private static final int[] DEFAULT_GRADIENT_COLORS = {-7619073, -7805213, -4326747};
    private static final float[] DEFAULT_GRADIENT_POSITIONS = {0.0f, 0.774f, 1.0f};

    @Metadata(m14255d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0014J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0013H\u0016J\u0010\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0013H\u0016J\u0012\u0010\u0017\u001a\u00020\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0013H\u0017R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/util/DrawUtil$GradientOverlayDrawable;", "Landroid/graphics/drawable/Drawable;", "base", "colors", "", "positions", "", "<init>", "(Landroid/graphics/drawable/Drawable;[I[F)V", "gradientPaint", "Landroid/graphics/Paint;", "onBoundsChange", "", "bounds", "Landroid/graphics/Rect;", "draw", "canvas", "Landroid/graphics/Canvas;", "getIntrinsicWidth", "", "getIntrinsicHeight", "setAlpha", "alpha", "setColorFilter", "colorFilter", "Landroid/graphics/ColorFilter;", "getOpacity", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class GradientOverlayDrawable extends Drawable {
        private final Drawable base;
        private final int[] colors;
        private final Paint gradientPaint;
        private final float[] positions;

        public GradientOverlayDrawable(Drawable base, int[] colors, float[] fArr) {
            AbstractC6405j.m14278f(base, "base");
            AbstractC6405j.m14278f(colors, "colors");
            this.base = base;
            this.colors = colors;
            this.positions = fArr;
            Paint paint = new Paint(1);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            this.gradientPaint = paint;
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            AbstractC6405j.m14278f(canvas, "canvas");
            int iSaveLayer = canvas.saveLayer(getBounds().left, getBounds().top, getBounds().right, getBounds().bottom, null);
            this.base.draw(canvas);
            canvas.drawRect(getBounds(), this.gradientPaint);
            canvas.restoreToCount(iSaveLayer);
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicHeight() {
            return this.base.getIntrinsicHeight();
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return this.base.getIntrinsicWidth();
        }

        @Override // android.graphics.drawable.Drawable
        @InterfaceC6854c
        public int getOpacity() {
            return -3;
        }

        @Override // android.graphics.drawable.Drawable
        public void onBoundsChange(Rect bounds) {
            AbstractC6405j.m14278f(bounds, "bounds");
            super.onBoundsChange(bounds);
            this.base.setBounds(bounds);
            this.gradientPaint.setShader(new LinearGradient(0.0f, bounds.top, 0.0f, bounds.bottom, this.colors, this.positions, Shader.TileMode.CLAMP));
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int alpha) {
            this.base.setAlpha(alpha);
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
        }
    }

    private DrawUtil() {
    }

    private final Drawable createShadowDrawable(Context context) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.getPaint().setFlags(1);
        shapeDrawable.getPaint().setColor(0);
        shapeDrawable.getPaint().setShadowLayer(10.0f, 0.0f, 5.0f, context.getColor(R$color.textextraction_handle_shadow_color));
        return shapeDrawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence logEntityData$lambda$0(Point[] it) {
        AbstractC6405j.m14278f(it, "it");
        return PointUtil.INSTANCE.polyToString(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence logEntityData$lambda$1(Rect it) {
        AbstractC6405j.m14278f(it, "it");
        String string = it.toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        return string;
    }

    public final int convertDpToPx(Context context, Float dp2) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14275c(dp2);
        return (int) (TypedValue.applyDimension(1, dp2.floatValue(), context.getResources().getDisplayMetrics()) + 0.5f);
    }

    public final RotateDrawable createLeftHandleDrawable(Context context, int color, boolean isGradientEnabled, int[] gradientColors, float[] gradientPositions) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(gradientColors, "gradientColors");
        RotateDrawable rotateDrawable = new RotateDrawable();
        if (isGradientEnabled) {
            Resources resources = context.getResources();
            int i11 = R$drawable.copypaste_text_select_handle_mtrl_01;
            ThreadLocal threadLocal = AbstractC6559k.f28705a;
            Drawable drawable = resources.getDrawable(i11, null);
            rotateDrawable.setDrawable(drawable != null ? new GradientOverlayDrawable(drawable, gradientColors, gradientPositions) : null);
        } else {
            Resources resources2 = context.getResources();
            int i12 = R$drawable.copypaste_text_select_handle_mtrl_01;
            ThreadLocal threadLocal2 = AbstractC6559k.f28705a;
            rotateDrawable.setDrawable(resources2.getDrawable(i12, null));
            rotateDrawable.setTint(color);
        }
        rotateDrawable.setPivotX(1.0f);
        rotateDrawable.setPivotY(0.0f);
        return rotateDrawable;
    }

    public final RotateDrawable createLeftHandleShadowDrawable(Context context) {
        AbstractC6405j.m14278f(context, "context");
        RotateDrawable rotateDrawable = new RotateDrawable();
        rotateDrawable.setDrawable(INSTANCE.createShadowDrawable(context));
        rotateDrawable.setPivotX(1.0f);
        rotateDrawable.setPivotY(0.0f);
        return rotateDrawable;
    }

    public final RotateDrawable createRightHandleDrawable(Context context, int color, boolean isGradientEnabled, int[] gradientColors, float[] gradientPositions) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(gradientColors, "gradientColors");
        RotateDrawable rotateDrawable = new RotateDrawable();
        if (isGradientEnabled) {
            Resources resources = context.getResources();
            int i11 = R$drawable.copypaste_text_select_handle_mtrl_02;
            ThreadLocal threadLocal = AbstractC6559k.f28705a;
            Drawable drawable = resources.getDrawable(i11, null);
            rotateDrawable.setDrawable(drawable != null ? new GradientOverlayDrawable(drawable, gradientColors, gradientPositions) : null);
        } else {
            Resources resources2 = context.getResources();
            int i12 = R$drawable.copypaste_text_select_handle_mtrl_02;
            ThreadLocal threadLocal2 = AbstractC6559k.f28705a;
            rotateDrawable.setDrawable(resources2.getDrawable(i12, null));
            rotateDrawable.setTint(color);
        }
        rotateDrawable.setPivotX(0.0f);
        rotateDrawable.setPivotY(0.0f);
        return rotateDrawable;
    }

    public final RotateDrawable createRightHandleShadowDrawable(Context context) {
        AbstractC6405j.m14278f(context, "context");
        RotateDrawable rotateDrawable = new RotateDrawable();
        rotateDrawable.setDrawable(INSTANCE.createShadowDrawable(context));
        rotateDrawable.setPivotX(0.0f);
        rotateDrawable.setPivotY(0.0f);
        return rotateDrawable;
    }

    /* JADX INFO: renamed from: getDEFAULT_GRADIENT_COLORS$deepsky_sdk_textextraction_9_5_40_release */
    public final int[] m5394xd9cc8c17() {
        return DEFAULT_GRADIENT_COLORS;
    }

    /* JADX INFO: renamed from: getDEFAULT_GRADIENT_POSITIONS$deepsky_sdk_textextraction_9_5_40_release */
    public final float[] m5395x7cdd289b() {
        return DEFAULT_GRADIENT_POSITIONS;
    }

    public final int interpolateInt(int start, int end, float fraction) {
        return (int) (((end - start) * fraction) + start);
    }

    public final Rect interpolateRect(Rect start, Rect end, float fraction) {
        AbstractC6405j.m14278f(start, "start");
        AbstractC6405j.m14278f(end, "end");
        int i11 = start.left;
        int i12 = (int) (((end.left - i11) * fraction) + i11);
        int i13 = start.top;
        int i14 = (int) (((end.top - i13) * fraction) + i13);
        int i15 = start.right;
        int i16 = (int) (((end.right - i15) * fraction) + i15);
        int i17 = start.bottom;
        return new Rect(i12, i14, i16, (int) (((end.bottom - i17) * fraction) + i17));
    }

    public final boolean isLeftToRightText(Point[] poly) {
        AbstractC6405j.m14278f(poly, "poly");
        C5479h c5479h = new C5479h(0, 2, 1);
        List listM15686c = c5479h.isEmpty() ? C7339v.f30921a : AbstractC7329l.m15686c(AbstractC7329l.m15698o(0, c5479h.f25223b + 1, poly));
        Point point = (Point) listM15686c.get(0);
        Point point2 = (Point) listM15686c.get(1);
        Point point3 = (Point) listM15686c.get(2);
        int i11 = point2.y;
        int i12 = i11 - point.y;
        int i13 = point3.x;
        int i14 = point2.x;
        return ((i13 - i14) * i12) - ((point3.y - i11) * (i14 - point.x)) < 0;
    }

    public final void logEntityData(EntityData entityData) {
        AbstractC6405j.m14278f(entityData, "entityData");
        StringBuilder sb2 = new StringBuilder();
        for (EntityData.EntityInfo entityInfo : entityData.getEntityList()) {
            String strM15727O = AbstractC7332o.m15727O(entityInfo.getPolyList(), null, null, null, new C5685a(3), 31);
            String strM15727O2 = AbstractC7332o.m15727O(entityInfo.getRectList(), null, null, null, new C5685a(4), 31);
            String text = entityInfo.getText();
            String type = entityInfo.getType();
            StringBuilder sbM17555p = AbstractC8471a.m17555p("entityInfo ", strM15727O, " ", strM15727O2, " ");
            sbM17555p.append(text);
            sbM17555p.append(" ");
            sbM17555p.append(type);
            sb2.append(sbM17555p.toString());
            sb2.append('\n');
        }
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        LibLogger.m5344i("DrawUtil", string);
    }

    public final void logOcrData(OcrData ocrData) {
        AbstractC6405j.m14278f(ocrData, "ocrData");
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        for (OcrData.BlockInfo blockInfo : ocrData.getBlockList()) {
            int i12 = i11 + 1;
            String strPolyToString = PointUtil.INSTANCE.polyToString(blockInfo.getPoly());
            Rect rect = blockInfo.getRect();
            StringBuilder sbM8499p = AbstractC2834b.m8499p("blockInfo", i11, " ", strPolyToString, " ");
            sbM8499p.append(rect);
            sbM8499p.append(" ");
            sbM8499p.append(blockInfo);
            sb2.append(sbM8499p.toString());
            sb2.append('\n');
            int i13 = 0;
            for (OcrData.LineInfo lineInfo : blockInfo.getLineList()) {
                int i14 = i13 + 1;
                String strPolyToString2 = PointUtil.INSTANCE.polyToString(lineInfo.getPoly());
                Rect rect2 = lineInfo.getRect();
                StringBuilder sbM8499p2 = AbstractC2834b.m8499p("    lineInfo", i13, " ", strPolyToString2, " ");
                sbM8499p2.append(rect2);
                sbM8499p2.append(" ");
                sbM8499p2.append(lineInfo);
                sb2.append(sbM8499p2.toString());
                sb2.append('\n');
                int i15 = 0;
                for (OcrData.WordInfo wordInfo : lineInfo.getWordList()) {
                    int i16 = i15 + 1;
                    String strPolyToString3 = PointUtil.INSTANCE.polyToString(wordInfo.getPoly());
                    Rect rect3 = wordInfo.getRect();
                    StringBuilder sbM8499p3 = AbstractC2834b.m8499p("        wordInfo", i15, ArcCommonLog.TAG_COMMA, strPolyToString3, " ");
                    sbM8499p3.append(rect3);
                    sbM8499p3.append(" ");
                    sbM8499p3.append(wordInfo);
                    sb2.append(sbM8499p3.toString());
                    sb2.append('\n');
                    i15 = i16;
                }
                i13 = i14;
            }
            i11 = i12;
        }
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        LibLogger.m5344i("DrawUtil", string);
    }

    public final void logTextData(TextData textData) {
        AbstractC6405j.m14278f(textData, "textData");
        logOcrData(textData.getOcrData());
        EntityData entityData = textData.getEntityData();
        if (entityData != null) {
            INSTANCE.logEntityData(entityData);
        }
    }
}
