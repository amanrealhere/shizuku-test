package com.samsung.android.app.smartcapture.smartselect.preview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Message;
import android.provider.Settings;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.media.vision.SemSegmentation;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class SegmentImageView extends ImageView {

    /* JADX INFO: renamed from: H */
    public final Point f16001H;

    /* JADX INFO: renamed from: L */
    public final Point f16002L;

    /* JADX INFO: renamed from: M */
    public DashPathEffect[] f16003M;

    /* JADX INFO: renamed from: Q */
    public int f16004Q;

    /* JADX INFO: renamed from: V1 */
    public Paint f16005V1;

    /* JADX INFO: renamed from: a */
    public final ArrayList f16006a;

    /* JADX INFO: renamed from: b */
    public final Path f16007b;

    /* JADX INFO: renamed from: c */
    public SemSegmentation.Mode f16008c;

    /* JADX INFO: renamed from: d */
    public boolean f16009d;

    /* JADX INFO: renamed from: e */
    public boolean f16010e;

    /* JADX INFO: renamed from: f */
    public boolean f16011f;

    /* JADX INFO: renamed from: h2 */
    public Paint f16012h2;

    /* JADX INFO: renamed from: i2 */
    public Paint f16013i2;

    /* JADX INFO: renamed from: j2 */
    public Paint f16014j2;

    /* JADX INFO: renamed from: k2 */
    public Paint f16015k2;

    /* JADX INFO: renamed from: l2 */
    public Paint f16016l2;

    /* JADX INFO: renamed from: m2 */
    public Canvas f16017m2;

    /* JADX INFO: renamed from: n2 */
    public boolean f16018n2;

    /* JADX INFO: renamed from: o2 */
    public boolean f16019o2;

    /* JADX INFO: renamed from: p2 */
    public final Handler f16020p2;

    /* JADX INFO: renamed from: s */
    public boolean f16021s;

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.smartselect.preview.SegmentImageView$2 */
    public static /* synthetic */ class C25822 {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f16023a;

        static {
            int[] iArr = new int[SemSegmentation.Mode.values().length];
            f16023a = iArr;
            try {
                iArr[SemSegmentation.Mode.MANUAL_WITH_BG_STROKE_MARKER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16023a[SemSegmentation.Mode.MANUAL_WITH_FG_STROKE_MARKER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16023a[SemSegmentation.Mode.AUTO_WITH_FG_LOOP_MARKER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public SegmentImageView(Context context) {
        super(context);
        ArrayList arrayList = new ArrayList();
        this.f16006a = arrayList;
        this.f16007b = new Path();
        this.f16009d = false;
        this.f16010e = false;
        this.f16011f = false;
        this.f16021s = true;
        this.f16001H = new Point(0, 0);
        this.f16002L = new Point(0, 0);
        this.f16003M = null;
        this.f16004Q = 0;
        this.f16018n2 = true;
        this.f16019o2 = false;
        this.f16020p2 = new Handler() { // from class: com.samsung.android.app.smartcapture.smartselect.preview.SegmentImageView.1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                if (message.what != 103) {
                    return;
                }
                SegmentImageView segmentImageView = SegmentImageView.this;
                segmentImageView.invalidate();
                segmentImageView.f16004Q++;
            }
        };
        synchronized (this) {
            arrayList.clear();
            m7711d();
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m7708a() {
        this.f16006a.clear();
    }

    /* JADX INFO: renamed from: b */
    public final MoveAnimationSet m7709b(Context context, int i11, int i12) {
        MoveAnimationSet moveAnimationSet = new MoveAnimationSet(context);
        moveAnimationSet.m6698b(this);
        moveAnimationSet.m6700d(this, i11, i12);
        moveAnimationSet.m6699c(this.f16021s ? 330L : 0L);
        return moveAnimationSet;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m7710c(boolean z9) {
        try {
            if (this.f16015k2 != null) {
                for (Path path : this.f16006a) {
                    if (this.f16004Q >= 4) {
                        this.f16004Q = 0;
                    }
                    this.f16015k2.setPathEffect(this.f16003M[this.f16004Q]);
                    this.f16017m2.drawPath(path, this.f16016l2);
                    this.f16017m2.drawPath(path, this.f16015k2);
                }
            }
            if (z9) {
                Handler handler = this.f16020p2;
                if (this.f16018n2 && this.f16019o2) {
                    handler.removeMessages(Configuration.ScreenAiEngineConfiguration.FORCEAIVERSIONOVER20271_FIELD_NUMBER);
                    handler.sendEmptyMessageDelayed(Configuration.ScreenAiEngineConfiguration.FORCEAIVERSIONOVER20271_FIELD_NUMBER, 50L);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m7711d() {
        int dimension = (int) getResources().getDimension(R.dimen.estimate_stroke_width);
        DashPathEffect dashPathEffect = new DashPathEffect(new float[]{dimension * 4, dimension * 2}, 0.0f);
        Paint paint = new Paint();
        this.f16005V1 = paint;
        paint.setAntiAlias(true);
        this.f16005V1.setColor(-1);
        Paint paint2 = this.f16005V1;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        float f11 = dimension;
        this.f16005V1.setStrokeWidth(f11);
        this.f16005V1.setPathEffect(dashPathEffect);
        Paint paint3 = new Paint();
        this.f16012h2 = paint3;
        paint3.setAntiAlias(true);
        this.f16012h2.setColor(-16777216);
        this.f16012h2.setStyle(style);
        float f12 = dimension + 2;
        this.f16012h2.setStrokeWidth(f12);
        this.f16012h2.setPathEffect(dashPathEffect);
        Paint paint4 = new Paint();
        this.f16013i2 = paint4;
        paint4.setAntiAlias(true);
        this.f16013i2.setColor(-1);
        this.f16013i2.setStyle(style);
        this.f16013i2.setStrokeWidth(3.0f);
        this.f16013i2.setShadowLayer(1.0f, 0.0f, 1.0f, -16777216);
        Paint paint5 = new Paint();
        this.f16014j2 = paint5;
        paint5.setAntiAlias(true);
        this.f16014j2.setColor(-16777216);
        this.f16003M = new DashPathEffect[4];
        for (int i11 = 0; i11 < 4; i11++) {
            this.f16003M[i11] = new DashPathEffect(new float[]{8.0f, 8.0f}, i11 * 4);
        }
        Paint paint6 = new Paint();
        this.f16015k2 = paint6;
        paint6.setAntiAlias(true);
        this.f16015k2.setColor(-1);
        Paint paint7 = this.f16015k2;
        Paint.Style style2 = Paint.Style.STROKE;
        paint7.setStyle(style2);
        this.f16015k2.setStrokeWidth(f11);
        Paint paint8 = new Paint();
        this.f16016l2 = paint8;
        paint8.setAntiAlias(true);
        this.f16016l2.setColor(-16777216);
        this.f16016l2.setStyle(style2);
        this.f16016l2.setStrokeWidth(f12);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003d  */
    /* JADX WARN: Code duplicated, block: B:17:0x0043  */
    /* JADX WARN: Code duplicated, block: B:19:0x0046  */
    /* JADX INFO: renamed from: e */
    public final MoveAnimationSet m7712e(ShapePreviewActivity shapePreviewActivity, int i11, int i12, int i13, Rect rect) {
        int i14;
        int i15;
        int i16;
        int i17;
        Rect rectM6285J = DeviceUtils.m6285J(shapePreviewActivity, this.f16021s);
        int iWidth = rectM6285J.width();
        int iHeight = rectM6285J.height();
        int i18 = iWidth - ((this.f16021s && DeviceUtils.m6287L(shapePreviewActivity)) ? Settings.System.getInt(shapePreviewActivity.getContentResolver(), "pinned_edge_width", 0) : 0);
        if (i13 != 0) {
            if (i13 == 2) {
                int i19 = rect.right;
                i16 = rect.left;
                i15 = i19;
                i14 = 0;
            } else {
                i14 = 0;
                i15 = 0;
            }
            if (i11 < i18) {
                i17 = ((((i18 - i11) + i14) - i15) / 2) + i16;
            } else {
                i17 = 0;
            }
            return m7709b(shapePreviewActivity, i17, i12 < iHeight ? (iHeight - i12) / 2 : 0);
        }
        i14 = rect.left;
        i15 = 0;
        i16 = i15;
        if (i11 < i18) {
            i17 = ((((i18 - i11) + i14) - i15) / 2) + i16;
        } else {
            i17 = 0;
        }
        return m7709b(shapePreviewActivity, i17, i12 < iHeight ? (iHeight - i12) / 2 : 0);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        SemSegmentation.Mode mode = this.f16008c;
        if (mode == null || mode == SemSegmentation.Mode.NONE) {
            return;
        }
        if (mode == SemSegmentation.Mode.AUTO_WITH_FG_LOOP_MARKER || this.f16009d) {
            this.f16017m2 = canvas;
            m7710c(true);
            return;
        }
        int i11 = C25822.f16023a[mode.ordinal()];
        Path path = this.f16007b;
        if (i11 != 1) {
            if (i11 == 2 && !this.f16010e) {
                canvas.drawPath(path, this.f16012h2);
                canvas.drawPath(path, this.f16005V1);
                m7710c(false);
                return;
            }
            return;
        }
        if (this.f16010e) {
            return;
        }
        if (this.f16011f) {
            Point point = this.f16001H;
            canvas.drawCircle(point.x, point.y, 4.0f, this.f16013i2);
        }
        canvas.drawPath(path, this.f16012h2);
        canvas.drawPath(path, this.f16005V1);
        if (this.f16011f) {
            Point point2 = this.f16002L;
            canvas.drawCircle(point2.x, point2.y, 4.0f, this.f16014j2);
        }
        m7710c(false);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i11, int i12, int i13, int i14) {
        float f11 = i11 / i13;
        float f12 = i12 / i14;
        synchronized (this) {
            if (f11 != 1.0f || f12 != 1.0f) {
                Matrix matrix = new Matrix();
                matrix.setScale(f11, f12);
                Iterator it = this.f16006a.iterator();
                while (it.hasNext()) {
                    ((Path) it.next()).transform(matrix);
                }
            }
        }
        super.onSizeChanged(i11, i12, i13, i14);
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z9) {
        this.f16019o2 = z9;
    }

    public synchronized void setDrawResultPath(Path path) {
        this.f16006a.add(path);
        invalidate();
    }

    public void setDrawStroke(boolean z9) {
        this.f16010e = z9;
    }

    public void setIsFullScreenActivity(boolean z9) {
        this.f16021s = z9;
    }

    public void setSegmentMode(SemSegmentation.Mode mode) {
        this.f16008c = mode;
    }

    public SegmentImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        ArrayList arrayList = new ArrayList();
        this.f16006a = arrayList;
        this.f16007b = new Path();
        this.f16009d = false;
        this.f16010e = false;
        this.f16011f = false;
        this.f16021s = true;
        this.f16001H = new Point(0, 0);
        this.f16002L = new Point(0, 0);
        this.f16003M = null;
        this.f16004Q = 0;
        this.f16018n2 = true;
        this.f16019o2 = false;
        this.f16020p2 = new Handler() { // from class: com.samsung.android.app.smartcapture.smartselect.preview.SegmentImageView.1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                if (message.what != 103) {
                    return;
                }
                SegmentImageView segmentImageView = SegmentImageView.this;
                segmentImageView.invalidate();
                segmentImageView.f16004Q++;
            }
        };
        synchronized (this) {
            arrayList.clear();
            m7711d();
        }
    }
}
