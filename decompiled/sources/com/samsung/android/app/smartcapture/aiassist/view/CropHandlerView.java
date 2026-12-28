package com.samsung.android.app.smartcapture.aiassist.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.samsung.android.app.smartcapture.R;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7333p;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\bP\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001oB\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\r\u001a\u00020\b8\u0006X\u0086D¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0010\u001a\u00020\b8\u0006X\u0086D¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\fR\u001a\u0010\u0013\u001a\u00020\b8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0011\u0010\n\u001a\u0004\b\u0012\u0010\fR\u0017\u0010\u0019\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001c\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018R\u0017\u0010\u001f\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u001e\u0010\u0018R\u0017\u0010\"\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b \u0010\u0016\u001a\u0004\b!\u0010\u0018R\u0017\u0010%\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b#\u0010\u0016\u001a\u0004\b$\u0010\u0018R\u0017\u0010(\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b&\u0010\u0016\u001a\u0004\b'\u0010\u0018R\u0017\u0010+\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b)\u0010\u0016\u001a\u0004\b*\u0010\u0018R\u0017\u0010.\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b,\u0010\u0016\u001a\u0004\b-\u0010\u0018R\u0017\u00101\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b/\u0010\u0016\u001a\u0004\b0\u0010\u0018R\u0017\u00104\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b2\u0010\u0016\u001a\u0004\b3\u0010\u0018R\u0017\u00107\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b5\u0010\u0016\u001a\u0004\b6\u0010\u0018R\u0017\u0010:\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b8\u0010\u0016\u001a\u0004\b9\u0010\u0018R\u0017\u0010=\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b;\u0010\u0016\u001a\u0004\b<\u0010\u0018R\u0017\u0010@\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b>\u0010\u0016\u001a\u0004\b?\u0010\u0018R\u0017\u0010C\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\bA\u0010\u0016\u001a\u0004\bB\u0010\u0018R\u0017\u0010F\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\bD\u0010\u0016\u001a\u0004\bE\u0010\u0018R\u0017\u0010I\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\bG\u0010\u0016\u001a\u0004\bH\u0010\u0018R\u0017\u0010L\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\bJ\u0010\u0016\u001a\u0004\bK\u0010\u0018R\u0017\u0010O\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\bM\u0010\u0016\u001a\u0004\bN\u0010\u0018R\u0017\u0010R\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\bP\u0010\u0016\u001a\u0004\bQ\u0010\u0018R\u0017\u0010U\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\bS\u0010\u0016\u001a\u0004\bT\u0010\u0018R\u0017\u0010X\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\bV\u0010\u0016\u001a\u0004\bW\u0010\u0018R\u0017\u0010[\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\bY\u0010\u0016\u001a\u0004\bZ\u0010\u0018R\u0017\u0010^\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\\\u0010\u0016\u001a\u0004\b]\u0010\u0018R\u0017\u0010a\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b_\u0010\u0016\u001a\u0004\b`\u0010\u0018R\u0017\u0010d\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\bb\u0010\u0016\u001a\u0004\bc\u0010\u0018R'\u0010l\u001a\u0012\u0012\u0004\u0012\u00020f0ej\b\u0012\u0004\u0012\u00020f`g8\u0006¢\u0006\f\n\u0004\bh\u0010i\u001a\u0004\bj\u0010kR\u001a\u0010m\u001a\u00020\b8\u0006X\u0086D¢\u0006\f\n\u0004\bm\u0010\n\u001a\u0004\bn\u0010\f¨\u0006p"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/view/CropHandlerView;", "Landroid/widget/ImageView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "a", "I", "getRIGHT_TOP", "()I", "RIGHT_TOP", "b", "getLEFT_BOTTOM", "LEFT_BOTTOM", "c", "getRIGHT_BOTTOM", "RIGHT_BOTTOM", "", "d", "F", "getMinPoint", "()F", "minPoint", "e", "getMaxPoint", "maxPoint", "f", "getLeftTopHandlerStartPointX", "leftTopHandlerStartPointX", "s", "getLeftTopHandlerStartPointY", "leftTopHandlerStartPointY", "H", "getLeftTopHandlerMidPointX", "leftTopHandlerMidPointX", "L", "getLeftTopHandlerMidPointY", "leftTopHandlerMidPointY", "M", "getLeftTopHandlerEndPointX", "leftTopHandlerEndPointX", "Q", "getLeftTopHandlerEndPointY", "leftTopHandlerEndPointY", "V1", "getRightTopHandlerStartPointX", "rightTopHandlerStartPointX", "h2", "getRightTopHandlerStartPointY", "rightTopHandlerStartPointY", "i2", "getRightTopHandlerMidPointX", "rightTopHandlerMidPointX", "j2", "getRightTopHandlerMidPointY", "rightTopHandlerMidPointY", "k2", "getRightTopHandlerEndPointX", "rightTopHandlerEndPointX", "l2", "getRightTopHandlerEndPointY", "rightTopHandlerEndPointY", "m2", "getRightBottomHandlerStartPointX", "rightBottomHandlerStartPointX", "n2", "getRightBottomHandlerStartPointY", "rightBottomHandlerStartPointY", "o2", "getRightBottomHandlerMidPointX", "rightBottomHandlerMidPointX", "p2", "getRightBottomHandlerMidPointY", "rightBottomHandlerMidPointY", "q2", "getRightBottomHandlerEndPointX", "rightBottomHandlerEndPointX", "r2", "getRightBottomHandlerEndPointY", "rightBottomHandlerEndPointY", "s2", "getLeftBottomHandlerStartPointX", "leftBottomHandlerStartPointX", "t2", "getLeftBottomHandlerStartPointY", "leftBottomHandlerStartPointY", "u2", "getLeftBottomHandlerMidPointX", "leftBottomHandlerMidPointX", "v2", "getLeftBottomHandlerMidPointY", "leftBottomHandlerMidPointY", "w2", "getLeftBottomHandlerEndPointX", "leftBottomHandlerEndPointX", "x2", "getLeftBottomHandlerEndPointY", "leftBottomHandlerEndPointY", "Ljava/util/ArrayList;", "Lcom/samsung/android/app/smartcapture/aiassist/view/CropHandlerView$HandlerPoint;", "Lkotlin/collections/ArrayList;", "y2", "Ljava/util/ArrayList;", "getNormalHandlerPoint", "()Ljava/util/ArrayList;", "normalHandlerPoint", "LEFT_TOP", "getLEFT_TOP", "HandlerPoint", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CropHandlerView extends ImageView {

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final float leftTopHandlerMidPointX;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public final float leftTopHandlerMidPointY;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public final float leftTopHandlerEndPointX;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    public final float leftTopHandlerEndPointY;

    /* JADX INFO: renamed from: V1, reason: from kotlin metadata */
    public final float rightTopHandlerStartPointX;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int RIGHT_TOP;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int LEFT_BOTTOM;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int RIGHT_BOTTOM;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final float minPoint;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final float maxPoint;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final float leftTopHandlerStartPointX;

    /* JADX INFO: renamed from: h2, reason: from kotlin metadata */
    public final float rightTopHandlerStartPointY;

    /* JADX INFO: renamed from: i2, reason: from kotlin metadata */
    public final float rightTopHandlerMidPointX;

    /* JADX INFO: renamed from: j2, reason: from kotlin metadata */
    public final float rightTopHandlerMidPointY;

    /* JADX INFO: renamed from: k2, reason: from kotlin metadata */
    public final float rightTopHandlerEndPointX;

    /* JADX INFO: renamed from: l2, reason: from kotlin metadata */
    public final float rightTopHandlerEndPointY;

    /* JADX INFO: renamed from: m2, reason: from kotlin metadata */
    public final float rightBottomHandlerStartPointX;

    /* JADX INFO: renamed from: n2, reason: from kotlin metadata */
    public final float rightBottomHandlerStartPointY;

    /* JADX INFO: renamed from: o2, reason: from kotlin metadata */
    public final float rightBottomHandlerMidPointX;

    /* JADX INFO: renamed from: p2, reason: from kotlin metadata */
    public final float rightBottomHandlerMidPointY;

    /* JADX INFO: renamed from: q2, reason: from kotlin metadata */
    public final float rightBottomHandlerEndPointX;

    /* JADX INFO: renamed from: r2, reason: from kotlin metadata */
    public final float rightBottomHandlerEndPointY;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final float leftTopHandlerStartPointY;

    /* JADX INFO: renamed from: s2, reason: from kotlin metadata */
    public final float leftBottomHandlerStartPointX;

    /* JADX INFO: renamed from: t2, reason: from kotlin metadata */
    public final float leftBottomHandlerStartPointY;

    /* JADX INFO: renamed from: u2, reason: from kotlin metadata */
    public final float leftBottomHandlerMidPointX;

    /* JADX INFO: renamed from: v2, reason: from kotlin metadata */
    public final float leftBottomHandlerMidPointY;

    /* JADX INFO: renamed from: w2, reason: from kotlin metadata */
    public final float leftBottomHandlerEndPointX;

    /* JADX INFO: renamed from: x2, reason: from kotlin metadata */
    public final float leftBottomHandlerEndPointY;

    /* JADX INFO: renamed from: y2, reason: from kotlin metadata */
    public final ArrayList normalHandlerPoint;

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/view/CropHandlerView$HandlerPoint;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class HandlerPoint {

        /* JADX INFO: renamed from: a */
        public final PointF f12697a;

        /* JADX INFO: renamed from: b */
        public final PointF f12698b;

        /* JADX INFO: renamed from: c */
        public final PointF f12699c;

        public HandlerPoint(PointF pointF, PointF pointF2, PointF pointF3) {
            this.f12697a = pointF;
            this.f12698b = pointF2;
            this.f12699c = pointF3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof HandlerPoint)) {
                return false;
            }
            HandlerPoint handlerPoint = (HandlerPoint) obj;
            return AbstractC6405j.m14274b(this.f12697a, handlerPoint.f12697a) && AbstractC6405j.m14274b(this.f12698b, handlerPoint.f12698b) && AbstractC6405j.m14274b(this.f12699c, handlerPoint.f12699c);
        }

        public final int hashCode() {
            return this.f12699c.hashCode() + ((this.f12698b.hashCode() + (this.f12697a.hashCode() * 31)) * 31);
        }

        public final String toString() {
            return "HandlerPoint(start=" + this.f12697a + ", mid=" + this.f12698b + ", end=" + this.f12699c + ")";
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CropHandlerView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        AbstractC6405j.m14278f(context, "context");
    }

    /* JADX INFO: renamed from: a */
    public final void m6140a(int i11, int i12) {
        Object obj = this.normalHandlerPoint.get(i11);
        AbstractC6405j.m14277e(obj, "get(...)");
        HandlerPoint handlerPoint = (HandlerPoint) obj;
        PointF pointF = new PointF(handlerPoint.f12697a);
        PointF pointF2 = new PointF(handlerPoint.f12698b);
        PointF pointF3 = new PointF(handlerPoint.f12699c);
        if (i11 == 0) {
            float f11 = i12;
            pointF.y -= f11;
            pointF3.x -= f11;
        } else if (i11 == this.RIGHT_TOP) {
            float f12 = i12;
            pointF.x += f12;
            pointF3.y -= f12;
        } else if (i11 == this.RIGHT_BOTTOM) {
            float f13 = i12;
            pointF.y += f13;
            pointF3.x += f13;
        } else if (i11 == this.LEFT_BOTTOM) {
            float f14 = i12;
            pointF.x -= f14;
            pointF3.y += f14;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getContext().getResources().getDimensionPixelSize(R.dimen.ai_select_handler_dimen_size), getContext().getResources().getDimensionPixelSize(R.dimen.ai_select_handler_dimen_size), Bitmap.Config.ARGB_8888);
        AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setColor(-16776961);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(getContext().getResources().getDimension(R.dimen.ai_select_crop_handler_stroke_width));
        paint.setStrokeCap(Paint.Cap.ROUND);
        Path path = new Path();
        path.moveTo(pointF.x, pointF.y);
        path.quadTo(pointF2.x, pointF2.y, pointF3.x, pointF3.y);
        canvas.drawPath(path, paint);
        setImageBitmap(bitmapCreateBitmap);
    }

    public final int getLEFT_BOTTOM() {
        return this.LEFT_BOTTOM;
    }

    public final int getLEFT_TOP() {
        return 0;
    }

    public final float getLeftBottomHandlerEndPointX() {
        return this.leftBottomHandlerEndPointX;
    }

    public final float getLeftBottomHandlerEndPointY() {
        return this.leftBottomHandlerEndPointY;
    }

    public final float getLeftBottomHandlerMidPointX() {
        return this.leftBottomHandlerMidPointX;
    }

    public final float getLeftBottomHandlerMidPointY() {
        return this.leftBottomHandlerMidPointY;
    }

    public final float getLeftBottomHandlerStartPointX() {
        return this.leftBottomHandlerStartPointX;
    }

    public final float getLeftBottomHandlerStartPointY() {
        return this.leftBottomHandlerStartPointY;
    }

    public final float getLeftTopHandlerEndPointX() {
        return this.leftTopHandlerEndPointX;
    }

    public final float getLeftTopHandlerEndPointY() {
        return this.leftTopHandlerEndPointY;
    }

    public final float getLeftTopHandlerMidPointX() {
        return this.leftTopHandlerMidPointX;
    }

    public final float getLeftTopHandlerMidPointY() {
        return this.leftTopHandlerMidPointY;
    }

    public final float getLeftTopHandlerStartPointX() {
        return this.leftTopHandlerStartPointX;
    }

    public final float getLeftTopHandlerStartPointY() {
        return this.leftTopHandlerStartPointY;
    }

    public final float getMaxPoint() {
        return this.maxPoint;
    }

    public final float getMinPoint() {
        return this.minPoint;
    }

    public final ArrayList<HandlerPoint> getNormalHandlerPoint() {
        return this.normalHandlerPoint;
    }

    public final int getRIGHT_BOTTOM() {
        return this.RIGHT_BOTTOM;
    }

    public final int getRIGHT_TOP() {
        return this.RIGHT_TOP;
    }

    public final float getRightBottomHandlerEndPointX() {
        return this.rightBottomHandlerEndPointX;
    }

    public final float getRightBottomHandlerEndPointY() {
        return this.rightBottomHandlerEndPointY;
    }

    public final float getRightBottomHandlerMidPointX() {
        return this.rightBottomHandlerMidPointX;
    }

    public final float getRightBottomHandlerMidPointY() {
        return this.rightBottomHandlerMidPointY;
    }

    public final float getRightBottomHandlerStartPointX() {
        return this.rightBottomHandlerStartPointX;
    }

    public final float getRightBottomHandlerStartPointY() {
        return this.rightBottomHandlerStartPointY;
    }

    public final float getRightTopHandlerEndPointX() {
        return this.rightTopHandlerEndPointX;
    }

    public final float getRightTopHandlerEndPointY() {
        return this.rightTopHandlerEndPointY;
    }

    public final float getRightTopHandlerMidPointX() {
        return this.rightTopHandlerMidPointX;
    }

    public final float getRightTopHandlerMidPointY() {
        return this.rightTopHandlerMidPointY;
    }

    public final float getRightTopHandlerStartPointX() {
        return this.rightTopHandlerStartPointX;
    }

    public final float getRightTopHandlerStartPointY() {
        return this.rightTopHandlerStartPointY;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CropHandlerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractC6405j.m14278f(context, "context");
        this.RIGHT_TOP = 1;
        this.LEFT_BOTTOM = 2;
        this.RIGHT_BOTTOM = 3;
        float dimension = context.getResources().getDimension(R.dimen.ai_select_crop_handler_min_point_size);
        this.minPoint = dimension;
        float dimension2 = context.getResources().getDimension(R.dimen.ai_select_crop_handler_max_point_size);
        this.maxPoint = dimension2;
        this.leftTopHandlerStartPointX = dimension;
        this.leftTopHandlerStartPointY = dimension2;
        this.leftTopHandlerMidPointX = dimension;
        this.leftTopHandlerMidPointY = dimension;
        this.leftTopHandlerEndPointX = dimension2;
        this.leftTopHandlerEndPointY = dimension;
        this.rightTopHandlerStartPointX = dimension;
        this.rightTopHandlerStartPointY = dimension;
        this.rightTopHandlerMidPointX = dimension2;
        this.rightTopHandlerMidPointY = dimension;
        this.rightTopHandlerEndPointX = dimension2;
        this.rightTopHandlerEndPointY = dimension2;
        this.rightBottomHandlerStartPointX = dimension2;
        this.rightBottomHandlerStartPointY = dimension;
        this.rightBottomHandlerMidPointX = dimension2;
        this.rightBottomHandlerMidPointY = dimension2;
        this.rightBottomHandlerEndPointX = dimension;
        this.rightBottomHandlerEndPointY = dimension2;
        this.leftBottomHandlerStartPointX = dimension2;
        this.leftBottomHandlerStartPointY = dimension2;
        this.leftBottomHandlerMidPointX = dimension;
        this.leftBottomHandlerMidPointY = dimension2;
        this.leftBottomHandlerEndPointX = dimension;
        this.leftBottomHandlerEndPointY = dimension;
        this.normalHandlerPoint = AbstractC7333p.m15771a(new HandlerPoint(new PointF(dimension, dimension2), new PointF(dimension, dimension), new PointF(dimension2, dimension)), new HandlerPoint(new PointF(dimension, dimension), new PointF(dimension2, dimension), new PointF(dimension2, dimension2)), new HandlerPoint(new PointF(dimension2, dimension2), new PointF(dimension, dimension2), new PointF(dimension, dimension)), new HandlerPoint(new PointF(dimension2, dimension), new PointF(dimension2, dimension2), new PointF(dimension, dimension2)));
    }

    public /* synthetic */ CropHandlerView(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }
}
