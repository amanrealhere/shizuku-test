package p275l2;

import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.DrawFilter;
import android.graphics.Matrix;
import android.graphics.NinePatch;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Picture;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.RenderNode;
import android.graphics.fonts.Font;
import android.graphics.text.MeasuredText;
import com.google.protobuf.EnumC1814f0;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: l2.t */
/* JADX INFO: loaded from: classes.dex */
public final class C6543t extends Canvas {

    /* JADX INFO: renamed from: a */
    public Canvas f28652a;

    @Override // android.graphics.Canvas
    public final boolean clipOutPath(Path path) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            return C6526c.f28616a.m14551a(canvas, path);
        }
        AbstractC6405j.m14283k("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutRect(RectF rectF) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            return C6526c.f28616a.m14555e(canvas, rectF);
        }
        AbstractC6405j.m14283k("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipPath(Path path, Region.Op op2) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            return canvas.clipPath(path, op2);
        }
        AbstractC6405j.m14283k("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(RectF rectF, Region.Op op2) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            return canvas.clipRect(rectF, op2);
        }
        AbstractC6405j.m14283k("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void concat(Matrix matrix) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.concat(matrix);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void disableZ() {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            C6527d.f28617a.m14556a(canvas);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawARGB(int i11, int i12, int i13, int i14) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.drawARGB(i11, i12, i13, i14);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawArc(RectF rectF, float f11, float f12, boolean z9, Paint paint) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.drawArc(rectF, f11, f12, z9, paint);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(Bitmap bitmap, float f11, float f12, Paint paint) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.drawBitmap(bitmap, f11, f12, paint);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawBitmapMesh(Bitmap bitmap, int i11, int i12, float[] fArr, int i13, int[] iArr, int i14, Paint paint) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.drawBitmapMesh(bitmap, i11, i12, fArr, i13, iArr, i14, paint);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawCircle(float f11, float f12, float f13, Paint paint) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.drawCircle(f11, f12, f13, paint);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawColor(int i11) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.drawColor(i11);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawDoubleRoundRect(RectF rectF, float f11, float f12, RectF rectF2, float f13, float f14, Paint paint) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            C6527d.f28617a.m14560e(canvas, rectF, f11, f12, rectF2, f13, f14, paint);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawGlyphs(int[] iArr, int i11, float[] fArr, int i12, int i13, Font font, Paint paint) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            C6529f.f28619a.m14568a(canvas, iArr, i11, fArr, i12, i13, font, paint);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawLine(float f11, float f12, float f13, float f14, Paint paint) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.drawLine(f11, f12, f13, f14, paint);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawLines(float[] fArr, int i11, int i12, Paint paint) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.drawLines(fArr, i11, i12, paint);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawOval(RectF rectF, Paint paint) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.drawOval(rectF, paint);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPaint(Paint paint) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.drawPaint(paint);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPatch(NinePatch ninePatch, Rect rect, Paint paint) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            C6529f.f28619a.m14569b(canvas, ninePatch, rect, paint);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPath(Path path, Paint paint) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.drawPath(path, paint);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPicture(Picture picture) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.drawPicture(picture);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPoint(float f11, float f12, Paint paint) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.drawPoint(f11, f12, paint);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPoints(float[] fArr, int i11, int i12, Paint paint) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.drawPoints(fArr, i11, i12, paint);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPosText(char[] cArr, int i11, int i12, float[] fArr, Paint paint) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.drawPosText(cArr, i11, i12, fArr, paint);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawRGB(int i11, int i12, int i13) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.drawRGB(i11, i12, i13);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawRect(RectF rectF, Paint paint) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.drawRect(rectF, paint);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawRenderNode(RenderNode renderNode) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            C6527d.f28617a.m14562g(canvas, renderNode);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawRoundRect(RectF rectF, float f11, float f12, Paint paint) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.drawRoundRect(rectF, f11, f12, paint);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawText(char[] cArr, int i11, int i12, float f11, float f12, Paint paint) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.drawText(cArr, i11, i12, f11, f12, paint);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawTextOnPath(char[] cArr, int i11, int i12, Path path, float f11, float f12, Paint paint) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.drawTextOnPath(cArr, i11, i12, path, f11, f12, paint);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawTextRun(char[] cArr, int i11, int i12, int i13, int i14, float f11, float f12, boolean z9, Paint paint) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            C6525b.f28615a.m14550b(canvas, cArr, i11, i12, i13, i14, f11, f12, z9, paint);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawVertices(Canvas.VertexMode vertexMode, int i11, float[] fArr, int i12, float[] fArr2, int i13, int[] iArr, int i14, short[] sArr, int i15, int i16, Paint paint) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.drawVertices(vertexMode, i11, fArr, i12, fArr2, i13, iArr, i14, sArr, i15, i16, paint);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void enableZ() {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            C6527d.f28617a.m14564i(canvas);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final boolean getClipBounds(Rect rect) {
        Canvas canvas = this.f28652a;
        if (canvas == null) {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
        boolean clipBounds = canvas.getClipBounds(rect);
        if (clipBounds) {
            rect.set(0, 0, rect.width(), EnumC1814f0.EDITION_MAX_VALUE);
        }
        return clipBounds;
    }

    @Override // android.graphics.Canvas
    public final int getDensity() {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            return canvas.getDensity();
        }
        AbstractC6405j.m14283k("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final DrawFilter getDrawFilter() {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            return canvas.getDrawFilter();
        }
        AbstractC6405j.m14283k("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int getHeight() {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            return canvas.getHeight();
        }
        AbstractC6405j.m14283k("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void getMatrix(Matrix matrix) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.getMatrix(matrix);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final int getMaximumBitmapHeight() {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            return canvas.getMaximumBitmapHeight();
        }
        AbstractC6405j.m14283k("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int getMaximumBitmapWidth() {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            return canvas.getMaximumBitmapWidth();
        }
        AbstractC6405j.m14283k("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int getSaveCount() {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            return canvas.getSaveCount();
        }
        AbstractC6405j.m14283k("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int getWidth() {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            return canvas.getWidth();
        }
        AbstractC6405j.m14283k("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean isOpaque() {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            return canvas.isOpaque();
        }
        AbstractC6405j.m14283k("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(RectF rectF, Canvas.EdgeType edgeType) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            return canvas.quickReject(rectF, edgeType);
        }
        AbstractC6405j.m14283k("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void restore() {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.restore();
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void restoreToCount(int i11) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.restoreToCount(i11);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void rotate(float f11) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.rotate(f11);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final int save() {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            return canvas.save();
        }
        AbstractC6405j.m14283k("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayer(RectF rectF, Paint paint, int i11) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            return canvas.saveLayer(rectF, paint, i11);
        }
        AbstractC6405j.m14283k("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayerAlpha(RectF rectF, int i11, int i12) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            return canvas.saveLayerAlpha(rectF, i11, i12);
        }
        AbstractC6405j.m14283k("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void scale(float f11, float f12) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.scale(f11, f12);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void setBitmap(Bitmap bitmap) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.setBitmap(bitmap);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void setDensity(int i11) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.setDensity(i11);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void setDrawFilter(DrawFilter drawFilter) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.setDrawFilter(drawFilter);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void setMatrix(Matrix matrix) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.setMatrix(matrix);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void skew(float f11, float f12) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.skew(f11, f12);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void translate(float f11, float f12) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.translate(f11, f12);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutRect(Rect rect) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            return C6526c.f28616a.m14554d(canvas, rect);
        }
        AbstractC6405j.m14283k("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipPath(Path path) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            return canvas.clipPath(path);
        }
        AbstractC6405j.m14283k("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(Rect rect, Region.Op op2) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            return canvas.clipRect(rect, op2);
        }
        AbstractC6405j.m14283k("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawArc(float f11, float f12, float f13, float f14, float f15, float f16, boolean z9, Paint paint) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.drawArc(f11, f12, f13, f14, f15, f16, z9, paint);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(Bitmap bitmap, Rect rect, RectF rectF, Paint paint) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.drawBitmap(bitmap, rect, rectF, paint);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawColor(long j11) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            C6527d.f28617a.m14558c(canvas, j11);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawLines(float[] fArr, Paint paint) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.drawLines(fArr, paint);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawOval(float f11, float f12, float f13, float f14, Paint paint) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.drawOval(f11, f12, f13, f14, paint);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPatch(NinePatch ninePatch, RectF rectF, Paint paint) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            C6529f.f28619a.m14570c(canvas, ninePatch, rectF, paint);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPicture(Picture picture, RectF rectF) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.drawPicture(picture, rectF);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPoints(float[] fArr, Paint paint) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.drawPoints(fArr, paint);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPosText(String str, float[] fArr, Paint paint) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.drawPosText(str, fArr, paint);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawRect(Rect rect, Paint paint) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.drawRect(rect, paint);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawRoundRect(float f11, float f12, float f13, float f14, float f15, float f16, Paint paint) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.drawRoundRect(f11, f12, f13, f14, f15, f16, paint);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawText(String str, float f11, float f12, Paint paint) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.drawText(str, f11, f12, paint);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawTextOnPath(String str, Path path, float f11, float f12, Paint paint) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.drawTextOnPath(str, path, f11, f12, paint);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(RectF rectF) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            return C6528e.f28618a.m14567c(canvas, rectF);
        }
        AbstractC6405j.m14283k("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayer(RectF rectF, Paint paint) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            return canvas.saveLayer(rectF, paint);
        }
        AbstractC6405j.m14283k("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayerAlpha(RectF rectF, int i11) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            return canvas.saveLayerAlpha(rectF, i11);
        }
        AbstractC6405j.m14283k("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutRect(float f11, float f12, float f13, float f14) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            return C6526c.f28616a.m14552b(canvas, f11, f12, f13, f14);
        }
        AbstractC6405j.m14283k("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(RectF rectF) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            return canvas.clipRect(rectF);
        }
        AbstractC6405j.m14283k("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(Bitmap bitmap, Rect rect, Rect rect2, Paint paint) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.drawBitmap(bitmap, rect, rect2, paint);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawColor(int i11, PorterDuff.Mode mode) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.drawColor(i11, mode);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPicture(Picture picture, Rect rect) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.drawPicture(picture, rect);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawRect(float f11, float f12, float f13, float f14, Paint paint) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.drawRect(f11, f12, f13, f14, paint);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawText(String str, int i11, int i12, float f11, float f12, Paint paint) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.drawText(str, i11, i12, f11, f12, paint);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(Path path, Canvas.EdgeType edgeType) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            return canvas.quickReject(path, edgeType);
        }
        AbstractC6405j.m14283k("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayer(float f11, float f12, float f13, float f14, Paint paint, int i11) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            return canvas.saveLayer(f11, f12, f13, f14, paint, i11);
        }
        AbstractC6405j.m14283k("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayerAlpha(float f11, float f12, float f13, float f14, int i11, int i12) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            return canvas.saveLayerAlpha(f11, f12, f13, f14, i11, i12);
        }
        AbstractC6405j.m14283k("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutRect(int i11, int i12, int i13, int i14) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            return C6526c.f28616a.m14553c(canvas, i11, i12, i13, i14);
        }
        AbstractC6405j.m14283k("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(Rect rect) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            return canvas.clipRect(rect);
        }
        AbstractC6405j.m14283k("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(int[] iArr, int i11, int i12, float f11, float f12, int i13, int i14, boolean z9, Paint paint) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.drawBitmap(iArr, i11, i12, f11, f12, i13, i14, z9, paint);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawColor(int i11, BlendMode blendMode) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            C6527d.f28617a.m14557b(canvas, i11, blendMode);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawDoubleRoundRect(RectF rectF, float[] fArr, RectF rectF2, float[] fArr2, Paint paint) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            C6527d.f28617a.m14561f(canvas, rectF, fArr, rectF2, fArr2, paint);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawText(CharSequence charSequence, int i11, int i12, float f11, float f12, Paint paint) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.drawText(charSequence, i11, i12, f11, f12, paint);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawTextRun(CharSequence charSequence, int i11, int i12, int i13, int i14, float f11, float f12, boolean z9, Paint paint) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            C6525b.f28615a.m14549a(canvas, charSequence, i11, i12, i13, i14, f11, f12, z9, paint);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(Path path) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            return C6528e.f28618a.m14566b(canvas, path);
        }
        AbstractC6405j.m14283k("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayer(float f11, float f12, float f13, float f14, Paint paint) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            return canvas.saveLayer(f11, f12, f13, f14, paint);
        }
        AbstractC6405j.m14283k("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayerAlpha(float f11, float f12, float f13, float f14, int i11) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            return canvas.saveLayerAlpha(f11, f12, f13, f14, i11);
        }
        AbstractC6405j.m14283k("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(float f11, float f12, float f13, float f14, Region.Op op2) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            return canvas.clipRect(f11, f12, f13, f14, op2);
        }
        AbstractC6405j.m14283k("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(int[] iArr, int i11, int i12, int i13, int i14, int i15, int i16, boolean z9, Paint paint) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.drawBitmap(iArr, i11, i12, i13, i14, i15, i16, z9, paint);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawColor(long j11, BlendMode blendMode) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            C6527d.f28617a.m14559d(canvas, j11, blendMode);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(float f11, float f12, float f13, float f14, Canvas.EdgeType edgeType) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            return canvas.quickReject(f11, f12, f13, f14, edgeType);
        }
        AbstractC6405j.m14283k("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(float f11, float f12, float f13, float f14) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            return canvas.clipRect(f11, f12, f13, f14);
        }
        AbstractC6405j.m14283k("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(Bitmap bitmap, Matrix matrix, Paint paint) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            canvas.drawBitmap(bitmap, matrix, paint);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(float f11, float f12, float f13, float f14) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            return C6528e.f28618a.m14565a(canvas, f11, f12, f13, f14);
        }
        AbstractC6405j.m14283k("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(int i11, int i12, int i13, int i14) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            return canvas.clipRect(i11, i12, i13, i14);
        }
        AbstractC6405j.m14283k("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawTextRun(MeasuredText measuredText, int i11, int i12, int i13, int i14, float f11, float f12, boolean z9, Paint paint) {
        Canvas canvas = this.f28652a;
        if (canvas != null) {
            C6527d.f28617a.m14563h(canvas, measuredText, i11, i12, i13, i14, f11, f12, z9, paint);
        } else {
            AbstractC6405j.m14283k("nativeCanvas");
            throw null;
        }
    }
}
