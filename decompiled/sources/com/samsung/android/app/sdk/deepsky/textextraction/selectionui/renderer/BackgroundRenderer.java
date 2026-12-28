package com.samsung.android.app.sdk.deepsky.textextraction.selectionui.renderer;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import com.samsung.android.app.sdk.deepsky.textextraction.R$color;
import com.samsung.android.app.sdk.deepsky.textextraction.R$dimen;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p522w9.AbstractC11346v1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 &2\u00020\u0001:\u0001&B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\nJ\u001d\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u000eJ)\u0010\u0015\u001a\u00020\b2\u0012\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00112\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\"\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010#R\u0014\u0010%\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010#¨\u0006'"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/renderer/BackgroundRenderer;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/graphics/Canvas;", "canvas", "", "drawDimForSelectableBlocks", "(Landroid/graphics/Canvas;)V", "Landroid/graphics/RectF;", "imageRect", "drawDimForTranslation", "(Landroid/graphics/Canvas;Landroid/graphics/RectF;)V", "drawSelectionBackground", "drawTranslationBackground", "", "", "Landroid/graphics/Point;", "highlightPolyList", "updateHighlightPath", "(Ljava/util/List;Landroid/graphics/RectF;)V", "Landroid/content/Context;", "", "isDimEnabled", "Z", "()Z", "setDimEnabled", "(Z)V", "Landroid/graphics/Path;", "highlightPath", "Landroid/graphics/Path;", "Landroid/graphics/Paint;", "clearPaint", "Landroid/graphics/Paint;", "highlightPaint", "transparentPaint", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class BackgroundRenderer {
    private final Paint clearPaint;
    private final Context context;
    private final Paint highlightPaint;
    private Path highlightPath;
    private boolean isDimEnabled;
    private final Paint transparentPaint;

    public BackgroundRenderer(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.context = context;
        this.highlightPath = new Path();
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        paint.setStyle(style);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint.setPathEffect(new CornerPathEffect(context.getResources().getDimensionPixelSize(R$dimen.textextraction_bg_corner_radius)));
        this.clearPaint = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setStyle(style);
        paint2.setColor(context.getResources().getColor(R$color.textextraction_clear_color, null));
        paint2.setPathEffect(new CornerPathEffect(context.getResources().getDimensionPixelSize(R$dimen.textextraction_bg_corner_radius)));
        this.highlightPaint = paint2;
        Paint paint3 = new Paint();
        paint3.setStyle(Paint.Style.FILL);
        paint3.setColor(0);
        this.transparentPaint = paint3;
    }

    private final void drawDimForSelectableBlocks(Canvas canvas) {
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null);
        canvas.drawColor(this.context.getColor(R$color.textextraction_dim_color));
        canvas.drawPath(this.highlightPath, this.clearPaint);
        canvas.drawPath(this.highlightPath, this.highlightPaint);
        canvas.restoreToCount(iSaveLayer);
    }

    private final void drawDimForTranslation(Canvas canvas, RectF imageRect) {
        canvas.drawColor(this.context.getColor(R$color.textextraction_dim_color));
        canvas.drawRect(imageRect, this.transparentPaint);
    }

    public final void drawSelectionBackground(Canvas canvas) {
        AbstractC6405j.m14278f(canvas, "canvas");
        canvas.drawColor(0);
        if (this.isDimEnabled) {
            drawDimForSelectableBlocks(canvas);
        }
    }

    public final void drawTranslationBackground(Canvas canvas, RectF imageRect) {
        AbstractC6405j.m14278f(canvas, "canvas");
        AbstractC6405j.m14278f(imageRect, "imageRect");
        canvas.drawColor(0);
        if (this.isDimEnabled) {
            drawDimForTranslation(canvas, imageRect);
        }
    }

    public final void setDimEnabled(boolean z9) {
        this.isDimEnabled = z9;
    }

    public final void updateHighlightPath(List<Point[]> highlightPolyList, RectF imageRect) {
        AbstractC6405j.m14278f(highlightPolyList, "highlightPolyList");
        AbstractC6405j.m14278f(imageRect, "imageRect");
        float fMin = Math.min(imageRect.left + 1.0f, imageRect.right - 1.0f);
        float f11 = imageRect.left;
        if (fMin < f11) {
            fMin = f11;
        }
        float fMax = Math.max(f11 + 1.0f, imageRect.right - 1.0f);
        float f12 = imageRect.right;
        if (fMax > f12) {
            fMax = f12;
        }
        float fMin2 = Math.min(imageRect.top + 1.0f, imageRect.bottom - 1.0f);
        float f13 = imageRect.top;
        if (fMin2 < f13) {
            fMin2 = f13;
        }
        float fMax2 = Math.max(f13 + 1.0f, imageRect.bottom - 1.0f);
        float f14 = imageRect.bottom;
        if (fMax2 > f14) {
            fMax2 = f14;
        }
        this.highlightPath.reset();
        for (Point[] pointArr : highlightPolyList) {
            Path path = new Path();
            path.moveTo(AbstractC11346v1.m20595b(pointArr[0].x, fMin, fMax), AbstractC11346v1.m20595b(pointArr[0].y, fMin2, fMax2));
            path.lineTo(AbstractC11346v1.m20595b(pointArr[1].x, fMin, fMax), AbstractC11346v1.m20595b(pointArr[1].y, fMin2, fMax2));
            path.lineTo(AbstractC11346v1.m20595b(pointArr[2].x, fMin, fMax), AbstractC11346v1.m20595b(pointArr[2].y, fMin2, fMax2));
            path.lineTo(AbstractC11346v1.m20595b(pointArr[3].x, fMin, fMax), AbstractC11346v1.m20595b(pointArr[3].y, fMin2, fMax2));
            path.lineTo(AbstractC11346v1.m20595b(pointArr[0].x, fMin, fMax), AbstractC11346v1.m20595b(pointArr[0].y, fMin2, fMax2));
            path.close();
            this.highlightPath.addPath(path);
        }
    }
}
