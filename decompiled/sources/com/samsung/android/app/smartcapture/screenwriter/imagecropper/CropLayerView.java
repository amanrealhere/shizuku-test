package com.samsung.android.app.smartcapture.screenwriter.imagecropper;

import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.widget.ImageView;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.aliveshot.helper.AdjustCropHandlerInterface;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.view.ViewHelper;
import com.samsung.android.app.smartcapture.screenwriter.ScreenWriterActivity;
import com.samsung.android.app.smartcapture.screenwriter.imagecropper.CropLayerView;
import com.samsung.android.app.smartcapture.screenwriter.utils.SamsungAnalyticsUtils;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.spen.pen.engine.writingview.SpenWritingView;
import java.util.ArrayDeque;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class CropLayerView extends ImageView {

    /* JADX INFO: renamed from: K2 */
    public static final /* synthetic */ int f15524K2 = 0;

    /* JADX INFO: renamed from: A2 */
    public int f15525A2;

    /* JADX INFO: renamed from: B2 */
    public int f15526B2;

    /* JADX INFO: renamed from: C2 */
    public int f15527C2;

    /* JADX INFO: renamed from: D2 */
    public int f15528D2;

    /* JADX INFO: renamed from: E2 */
    public int f15529E2;

    /* JADX INFO: renamed from: F2 */
    public boolean f15530F2;

    /* JADX INFO: renamed from: G2 */
    public boolean f15531G2;

    /* JADX INFO: renamed from: H */
    public Paint f15532H;

    /* JADX INFO: renamed from: H2 */
    public RectF f15533H2;

    /* JADX INFO: renamed from: I2 */
    public RectF f15534I2;

    /* JADX INFO: renamed from: J2 */
    public ValueAnimator f15535J2;

    /* JADX INFO: renamed from: L */
    public Paint f15536L;

    /* JADX INFO: renamed from: M */
    public float f15537M;

    /* JADX INFO: renamed from: Q */
    public float f15538Q;

    /* JADX INFO: renamed from: V1 */
    public int f15539V1;

    /* JADX INFO: renamed from: a */
    public RectF f15540a;

    /* JADX INFO: renamed from: b */
    public Drawable[] f15541b;

    /* JADX INFO: renamed from: c */
    public Drawable[] f15542c;

    /* JADX INFO: renamed from: d */
    public int f15543d;

    /* JADX INFO: renamed from: e */
    public int f15544e;

    /* JADX INFO: renamed from: f */
    public int f15545f;

    /* JADX INFO: renamed from: h2 */
    public int f15546h2;

    /* JADX INFO: renamed from: i2 */
    public int f15547i2;

    /* JADX INFO: renamed from: j2 */
    public int f15548j2;

    /* JADX INFO: renamed from: k2 */
    public float f15549k2;

    /* JADX INFO: renamed from: l2 */
    public boolean f15550l2;

    /* JADX INFO: renamed from: m2 */
    public float f15551m2;

    /* JADX INFO: renamed from: n2 */
    public RectF f15552n2;

    /* JADX INFO: renamed from: o2 */
    public ArrayDeque f15553o2;

    /* JADX INFO: renamed from: p2 */
    public ArrayDeque f15554p2;

    /* JADX INFO: renamed from: q2 */
    public UndoRedoHelper f15555q2;

    /* JADX INFO: renamed from: r2 */
    public ScreenWriterActivity f15556r2;

    /* JADX INFO: renamed from: s */
    public int f15557s;

    /* JADX INFO: renamed from: s2 */
    public Point f15558s2;

    /* JADX INFO: renamed from: t2 */
    public RectF f15559t2;

    /* JADX INFO: renamed from: u2 */
    public float f15560u2;

    /* JADX INFO: renamed from: v2 */
    public PointF f15561v2;

    /* JADX INFO: renamed from: w2 */
    public boolean f15562w2;

    /* JADX INFO: renamed from: x2 */
    public AdjustCropHandlerInterface f15563x2;

    /* JADX INFO: renamed from: y2 */
    public RectF f15564y2;

    /* JADX INFO: renamed from: z2 */
    public Rect f15565z2;

    public CropLayerView(Context context) {
        super(context);
        this.f15550l2 = false;
        this.f15562w2 = false;
        this.f15565z2 = new Rect();
        this.f15530F2 = true;
    }

    private void setCropBoundaryStateSelected(boolean z9) {
        this.f15550l2 = z9;
        this.f15532H.setColor(z9 ? this.f15546h2 : this.f15547i2);
        ScreenWriterActivity screenWriterActivity = this.f15556r2;
        screenWriterActivity.f15324f.m7568i(z9);
        screenWriterActivity.f15324f.m7572m();
        if (screenWriterActivity.f15346q3.f17734N.mo8279i()) {
            screenWriterActivity.f15275D3 = true;
            screenWriterActivity.f15346q3.m8332j(Boolean.TRUE);
        }
    }

    private void setExcludeRect(RectF rectF) {
        int i11 = this.f15543d;
        ViewHelper.m6763j(new Rect(((int) rectF.left) - i11, ((int) rectF.top) - i11, ((int) rectF.right) + i11, ((int) rectF.bottom) + i11), this);
    }

    /* JADX INFO: renamed from: a */
    public final void m7524a(UndoRedoStateClass undoRedoStateClass) {
        RectF rectF = undoRedoStateClass.f15569a;
        ScreenWriterActivity screenWriterActivity = this.f15556r2;
        float width = (screenWriterActivity.f15282H.getWidth() - rectF.width()) / 2.0f;
        float height = (screenWriterActivity.f15282H.getHeight() - rectF.height()) / 2.0f;
        screenWriterActivity.m7477O(width, height, width, height);
        screenWriterActivity.f15311Y2.set(rectF.left, rectF.top);
        ScreenWriterActivity screenWriterActivity2 = this.f15556r2;
        float f11 = undoRedoStateClass.f15570b;
        PointF delta = screenWriterActivity2.f15282H.getDelta();
        if (delta != null) {
            screenWriterActivity2.f15282H.setZoomScale(f11, delta.x, delta.y);
        }
        m7539p(rectF.left, rectF.top, rectF.right, rectF.bottom, 1);
        ScreenWriterActivity screenWriterActivity3 = this.f15556r2;
        PointF pointF = undoRedoStateClass.f15571c;
        screenWriterActivity3.getClass();
        screenWriterActivity3.m7476N(pointF.x, pointF.y);
    }

    /* JADX INFO: renamed from: b */
    public final void m7525b(boolean z9, boolean z11) {
        RectF rectF = new RectF(this.f15540a);
        Context context = getContext();
        ScreenWriterActivity screenWriterActivity = this.f15556r2;
        this.f15565z2 = screenWriterActivity.f15360x2;
        if (z11) {
            float fM7493o = screenWriterActivity.m7493o();
            if (DeviceUtils.m6323k0(context) || z9 || DeviceUtils.m6299X(context)) {
                this.f15527C2 = 0;
                this.f15528D2 = 0;
                this.f15530F2 = false;
            }
            int i11 = this.f15527C2;
            int i12 = (int) (i11 * fM7493o);
            int i13 = this.f15528D2;
            int i14 = (int) (i13 * fM7493o);
            int i15 = (int) (this.f15529E2 * fM7493o);
            RectF rectF2 = this.f15552n2;
            rectF.top = rectF2.top + i12;
            int i16 = this.f15525A2;
            if (i16 == 1) {
                rectF.left = rectF2.left + i14;
                rectF.right = rectF2.right - i15;
                rectF.bottom = rectF2.bottom;
            } else if (i16 == 2) {
                rectF.left = rectF2.left + i15;
                rectF.right = rectF2.right - i14;
                rectF.bottom = rectF2.bottom;
            } else if (i16 == 0) {
                float f11 = rectF2.left;
                int i17 = this.f15526B2;
                rectF.left = f11 + (i17 == 1 ? i15 : 0);
                rectF.right = rectF2.right - (i17 == 3 ? i15 : 0);
                rectF.bottom = rectF2.bottom - i14;
            }
            if (!this.f15562w2) {
                if (i11 > 0 && i13 > 0) {
                    SamsungAnalyticsUtils samsungAnalyticsUtils = SamsungAnalyticsUtils.f15652a;
                    SmartCaptureSamsungAnalyticsUtils.m6196b("360", "3621", "Indicator and Navigation");
                } else if (i11 > 0) {
                    SamsungAnalyticsUtils samsungAnalyticsUtils2 = SamsungAnalyticsUtils.f15652a;
                    SmartCaptureSamsungAnalyticsUtils.m6196b("360", "3621", "Indicator");
                } else if (i13 > 0) {
                    SamsungAnalyticsUtils samsungAnalyticsUtils3 = SamsungAnalyticsUtils.f15652a;
                    SmartCaptureSamsungAnalyticsUtils.m6196b("360", "3621", "Navigation");
                } else {
                    SamsungAnalyticsUtils samsungAnalyticsUtils4 = SamsungAnalyticsUtils.f15652a;
                    SmartCaptureSamsungAnalyticsUtils.m6196b("360", "3621", "None");
                }
                this.f15562w2 = true;
            }
        } else {
            float fWidth = rectF.width();
            float fHeight = rectF.height();
            if (fWidth > this.f15552n2.width()) {
                RectF rectF3 = this.f15552n2;
                rectF.left = rectF3.left;
                rectF.right = rectF3.right;
            } else {
                float f12 = rectF.left;
                RectF rectF4 = this.f15552n2;
                float f13 = rectF4.left;
                if (f12 < f13) {
                    rectF.left = f13;
                    rectF.right = rectF4.left + fWidth;
                } else {
                    float f14 = rectF.right;
                    float f15 = rectF4.right;
                    if (f14 > f15) {
                        rectF.right = f15;
                        rectF.left = rectF4.right - fWidth;
                    }
                }
            }
            if (fHeight > this.f15552n2.height()) {
                RectF rectF5 = this.f15552n2;
                rectF.top = rectF5.top;
                rectF.bottom = rectF5.bottom;
            } else {
                float f16 = rectF.top;
                RectF rectF6 = this.f15552n2;
                float f17 = rectF6.top;
                if (f16 < f17) {
                    rectF.top = f17;
                    rectF.bottom = rectF6.top + fHeight;
                } else {
                    float f18 = rectF.bottom;
                    float f19 = rectF6.bottom;
                    if (f18 > f19) {
                        rectF.bottom = f19;
                        rectF.top = rectF6.bottom - fHeight;
                    }
                }
            }
            float fWidth2 = rectF.width();
            float f21 = this.f15551m2;
            if (fWidth2 < f21) {
                float fWidth3 = (f21 - rectF.width()) / 2.0f;
                float f22 = rectF.left - fWidth3;
                rectF.left = f22;
                float f23 = rectF.right + fWidth3;
                rectF.right = f23;
                RectF rectF7 = this.f15552n2;
                if (f22 < rectF7.left && f23 > rectF7.right) {
                    float fCenterX = rectF7.centerX();
                    float f24 = this.f15551m2;
                    float f25 = fCenterX - (f24 / 2.0f);
                    rectF.left = f25;
                    rectF.right = f25 + f24;
                }
            }
            float fHeight2 = rectF.height();
            float f26 = this.f15551m2;
            if (fHeight2 < f26) {
                float fHeight3 = (f26 - rectF.height()) / 2.0f;
                float f27 = rectF.top - fHeight3;
                rectF.top = f27;
                float f28 = rectF.bottom + fHeight3;
                rectF.bottom = f28;
                RectF rectF8 = this.f15552n2;
                if (f27 < rectF8.top && f28 > rectF8.bottom) {
                    float fCenterY = rectF8.centerY();
                    float f29 = this.f15551m2;
                    float f31 = fCenterY - (f29 / 2.0f);
                    rectF.top = f31;
                    rectF.bottom = f31 + f29;
                }
            }
            if (!this.f15562w2) {
                SamsungAnalyticsUtils samsungAnalyticsUtils5 = SamsungAnalyticsUtils.f15652a;
                SmartCaptureSamsungAnalyticsUtils.m6196b("360", "3621", "None");
                this.f15562w2 = true;
            }
        }
        this.f15556r2.m7504z(rectF);
        m7539p(rectF.left, rectF.top, rectF.right, rectF.bottom, -1);
        setExcludeRect(this.f15540a);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m7526c(MotionEvent motionEvent, float f11, float f12) {
        return motionEvent.getX() > this.f15540a.left + f12 && motionEvent.getX() < this.f15540a.right + f12 && motionEvent.getY() > this.f15540a.bottom - f11 && motionEvent.getY() < this.f15540a.bottom + f12;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m7527d(MotionEvent motionEvent, float f11, float f12) {
        return motionEvent.getX() > this.f15540a.left - f12 && motionEvent.getX() < this.f15540a.left + f11 && motionEvent.getY() > this.f15540a.top + f12 && motionEvent.getY() < this.f15540a.bottom + f12;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m7528e(MotionEvent motionEvent, float f11) {
        return motionEvent.getX() > this.f15540a.left - f11 && motionEvent.getX() < this.f15540a.left + f11 && motionEvent.getY() > this.f15540a.bottom - f11 && motionEvent.getY() < this.f15540a.bottom + f11;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m7529f(MotionEvent motionEvent, float f11) {
        return motionEvent.getX() > this.f15540a.left - f11 && motionEvent.getX() < this.f15540a.left + f11 && motionEvent.getY() > this.f15540a.top - f11 && motionEvent.getY() < this.f15540a.top + f11;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m7530g(MotionEvent motionEvent, float f11, float f12) {
        return motionEvent.getX() > this.f15540a.right - f11 && motionEvent.getX() < this.f15540a.right + f12 && motionEvent.getY() > this.f15540a.top + f12 && motionEvent.getY() < this.f15540a.bottom + f12;
    }

    public RectF getCropBoundary() {
        return this.f15552n2;
    }

    public RectF getRect() {
        if (this.f15540a == null) {
            this.f15540a = new RectF();
        }
        return this.f15540a;
    }

    public void getRedoState() {
        if (this.f15554p2.isEmpty()) {
            return;
        }
        m7538o(6);
        m7524a((UndoRedoStateClass) this.f15554p2.pop());
    }

    public RectF getTempCropRect() {
        return this.f15564y2;
    }

    public void getUndoState() {
        if (this.f15553o2.isEmpty()) {
            return;
        }
        UndoRedoStateClass undoRedoStateClass = new UndoRedoStateClass();
        undoRedoStateClass.f15569a = new RectF(this.f15540a);
        undoRedoStateClass.f15570b = this.f15556r2.m7493o();
        undoRedoStateClass.f15571c = this.f15556r2.f15282H.getDelta();
        this.f15554p2.push(undoRedoStateClass);
        this.f15555q2.m7541a(2, 6);
        m7524a((UndoRedoStateClass) this.f15553o2.pop());
    }

    /* JADX INFO: renamed from: h */
    public final boolean m7531h(MotionEvent motionEvent, float f11) {
        return motionEvent.getX() > this.f15540a.right - f11 && motionEvent.getX() < this.f15540a.right + f11 && motionEvent.getY() > this.f15540a.bottom - f11 && motionEvent.getY() < this.f15540a.bottom + f11;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m7532i(MotionEvent motionEvent, float f11) {
        return motionEvent.getX() > this.f15540a.right - f11 && motionEvent.getX() < this.f15540a.right + f11 && motionEvent.getY() > this.f15540a.top - f11 && motionEvent.getY() < this.f15540a.top + f11;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m7533j(MotionEvent motionEvent, float f11, float f12) {
        return motionEvent.getX() > this.f15540a.left + f12 && motionEvent.getX() < this.f15540a.right + f12 && motionEvent.getY() > this.f15540a.top - f12 && motionEvent.getY() < this.f15540a.top + f11;
    }

    /* JADX INFO: renamed from: k */
    public final void m7534k(RectF rectF, float f11, float f12, float f13) {
        float f14 = rectF.bottom + f13;
        this.f15537M = f11;
        this.f15538Q = f12;
        float height = (getHeight() - this.f15558s2.y) - this.f15565z2.bottom;
        if (f12 > height) {
            this.f15540a.bottom = height;
            if (this.f15556r2.m7483U(height - f12, 25)) {
                return;
            } else {
                f14 = height;
            }
        }
        float f15 = this.f15552n2.bottom;
        if (f14 > f15) {
            f14 = f15;
        }
        float f16 = rectF.top;
        float f17 = f14 - f16;
        float f18 = this.f15551m2;
        if (f17 < f18) {
            f14 = f16 + f18;
        }
        this.f15564y2.set(rectF.left, f16, rectF.right, f14);
        this.f15563x2.mo6187a(this.f15564y2);
    }

    /* JADX INFO: renamed from: l */
    public final void m7535l(RectF rectF, float f11, float f12, float f13) {
        float f14 = rectF.left + f13;
        this.f15537M = f11;
        this.f15538Q = f12;
        float f15 = this.f15558s2.x + this.f15565z2.left;
        if (f11 < f15) {
            this.f15540a.left = f15;
            if (this.f15556r2.m7483U(f15 - f11, 22)) {
                return;
            } else {
                f14 = f15;
            }
        }
        float f16 = this.f15552n2.left;
        if (f14 < f16) {
            f14 = f16;
        }
        float f17 = rectF.right;
        float f18 = f17 - f14;
        float f19 = this.f15551m2;
        if (f18 < f19) {
            f14 = f17 - f19;
        }
        this.f15564y2.set(f14, rectF.top, f17, rectF.bottom);
        this.f15563x2.mo6187a(this.f15564y2);
    }

    /* JADX INFO: renamed from: m */
    public final void m7536m(RectF rectF, float f11, float f12, float f13) {
        float f14 = rectF.right + f13;
        this.f15537M = f11;
        this.f15538Q = f12;
        float width = (getWidth() - this.f15558s2.x) - this.f15565z2.right;
        if (f11 > width) {
            this.f15540a.right = width;
            if (this.f15556r2.m7483U(width - f11, 24)) {
                return;
            } else {
                f14 = width;
            }
        }
        float f15 = this.f15552n2.right;
        if (f14 > f15) {
            f14 = f15;
        }
        float f16 = rectF.left;
        float f17 = f14 - f16;
        float f18 = this.f15551m2;
        if (f17 < f18) {
            f14 = f16 + f18;
        }
        this.f15564y2.set(f16, rectF.top, f14, rectF.bottom);
        this.f15563x2.mo6187a(this.f15564y2);
    }

    /* JADX INFO: renamed from: n */
    public final void m7537n(RectF rectF, float f11, float f12, float f13) {
        float f14 = rectF.top + f13;
        this.f15537M = f11;
        this.f15538Q = f12;
        float f15 = this.f15558s2.y + this.f15565z2.top;
        if (f12 < f15) {
            this.f15540a.top = f15;
            if (this.f15556r2.m7483U(f15 - f12, 23)) {
                return;
            } else {
                f14 = f15;
            }
        }
        float f16 = this.f15552n2.top;
        if (f14 < f16) {
            f14 = f16;
        }
        float f17 = rectF.bottom;
        float f18 = f17 - f14;
        float f19 = this.f15551m2;
        if (f18 < f19) {
            f14 = f17 - f19;
        }
        this.f15564y2.set(rectF.left, f14, rectF.right, f17);
        this.f15563x2.mo6187a(this.f15564y2);
    }

    /* JADX INFO: renamed from: o */
    public final void m7538o(int i11) {
        UndoRedoStateClass undoRedoStateClass = new UndoRedoStateClass();
        boolean z9 = i11 == 5;
        undoRedoStateClass.f15569a = z9 ? this.f15559t2 : new RectF(this.f15540a);
        undoRedoStateClass.f15570b = z9 ? this.f15560u2 : this.f15556r2.m7493o();
        undoRedoStateClass.f15571c = z9 ? this.f15561v2 : this.f15556r2.f15282H.getDelta();
        this.f15553o2.push(undoRedoStateClass);
        this.f15555q2.m7541a(1, i11);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.f15540a != null) {
            canvas.save();
            canvas.clipOutRect(this.f15540a);
            canvas.drawColor(getResources().getColor(this.f15550l2 ? R.color.crop_view_handler_press_background_color : R.color.crop_view_handler_release_background_color, null));
            canvas.restore();
            RectF rectF = this.f15540a;
            float f11 = rectF.left;
            float f12 = this.f15548j2;
            canvas2 = canvas;
            canvas2.drawRect(f11 - f12, rectF.top - f12, rectF.right + f12, rectF.bottom + f12, this.f15532H);
            canvas2.drawRect(this.f15540a, this.f15536L);
            if (!this.f15531G2) {
                int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.crop_paint_line_width) + getResources().getDimensionPixelSize(R.dimen.crop_paint_line_inner_width);
                int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.crop_handler_line_width);
                Drawable[] drawableArr = this.f15550l2 ? this.f15542c : this.f15541b;
                RectF rectF2 = this.f15540a;
                float f13 = dimensionPixelSize;
                float f14 = dimensionPixelSize2;
                int i11 = (int) ((rectF2.left - f13) - f14);
                int i12 = (int) ((rectF2.top - f14) - f13);
                drawableArr[0].setBounds(i11, i12, this.f15543d + i11, this.f15544e + i12);
                drawableArr[0].draw(canvas2);
                float f15 = this.f15540a.bottom + f14;
                int i13 = this.f15544e;
                int i14 = (int) ((f15 - i13) + f13);
                drawableArr[2].setBounds(i11, i14, this.f15543d + i11, i13 + i14);
                drawableArr[2].draw(canvas2);
                RectF rectF3 = this.f15540a;
                float f16 = rectF3.right + f14;
                int i15 = this.f15543d;
                int i16 = (int) ((f16 - i15) + f13);
                int i17 = (int) ((rectF3.top - f14) - f13);
                drawableArr[1].setBounds(i16, i17, i15 + i16, this.f15544e + i17);
                drawableArr[1].draw(canvas2);
                int i18 = (int) (((this.f15540a.bottom + f14) - this.f15544e) + f13);
                Drawable drawable = drawableArr[3];
                int i19 = this.f15543d;
                drawable.setBounds(i16, i18, i16 + i19, i19 + i18);
                drawableArr[3].draw(canvas2);
            }
        } else {
            canvas2 = canvas;
        }
        super.onDraw(canvas2);
    }

    @Override // android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i11) {
        int i12;
        if (this.f15540a == null || motionEvent.getToolType(i11) != 3) {
            return super.onResolvePointerIcon(motionEvent, i11);
        }
        if (m7529f(motionEvent, 5.0f) || m7531h(motionEvent, 5.0f)) {
            i12 = 1017;
        } else if (m7532i(motionEvent, 5.0f) || m7528e(motionEvent, 5.0f)) {
            i12 = 1016;
        } else if (m7527d(motionEvent, 5.0f, 5.0f) || m7530g(motionEvent, 5.0f, 5.0f)) {
            i12 = 1014;
        } else {
            i12 = (m7533j(motionEvent, 5.0f, 5.0f) || m7526c(motionEvent, 5.0f, 5.0f)) ? 1015 : 1000;
        }
        return PointerIcon.getSystemIcon(getContext(), i12);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float f11;
        float f12;
        int i11;
        if (this.f15531G2 || !((motionEvent.getAction() & ScoverState.TYPE_NFC_SMART_COVER) == 0 || this.f15550l2)) {
            return false;
        }
        if (this.f15540a == null) {
            Log.m6501a("CropLayerView", "CropView is not initialised in cropTouchEvent");
            return false;
        }
        int action = motionEvent.getAction() & ScoverState.TYPE_NFC_SMART_COVER;
        if (action == 0) {
            this.f15537M = motionEvent.getX();
            this.f15538Q = motionEvent.getY();
            float f13 = 40.0f;
            if (this.f15540a.width() <= this.f15551m2 + 40.0f || this.f15540a.height() <= this.f15551m2 + 40.0f) {
                f11 = 13.333333f;
                f12 = 3.3333333f;
            } else {
                f12 = 10.0f;
                f11 = 40.0f;
            }
            float dimension = getResources().getDimension(R.dimen.crop_finger_touch_margin);
            float f14 = this.f15543d;
            if (motionEvent.getToolType(0) == 2) {
                f11 = f12;
                dimension = 40.0f;
            } else if (motionEvent.getToolType(0) == 3) {
                f13 = 5.0f;
                f11 = 5.0f;
                dimension = 5.0f;
            } else {
                f13 = f14;
            }
            if (m7529f(motionEvent, f13)) {
                i11 = 26;
            } else if (m7532i(motionEvent, f13)) {
                i11 = 27;
            } else if (m7531h(motionEvent, f13)) {
                i11 = 28;
            } else if (m7528e(motionEvent, f13)) {
                i11 = 29;
            } else if (m7527d(motionEvent, f11, dimension)) {
                i11 = 22;
            } else if (m7533j(motionEvent, f11, dimension)) {
                i11 = 23;
            } else if (m7530g(motionEvent, f11, dimension)) {
                i11 = 24;
            } else {
                i11 = m7526c(motionEvent, f11, dimension) ? 25 : 0;
            }
            this.f15539V1 = i11;
            setCropBoundaryStateSelected(i11 != 0);
            this.f15559t2 = new RectF(this.f15540a);
            this.f15560u2 = this.f15556r2.m7493o();
            this.f15561v2 = this.f15556r2.f15282H.getDelta();
            this.f15564y2 = new RectF(this.f15540a);
            this.f15563x2.mo6188b();
        } else {
            if (action == 1) {
                setCropBoundaryStateSelected(false);
                m7538o(5);
                m7540q(this.f15556r2.m7493o());
                return true;
            }
            if (action == 2) {
                RectF rectF = this.f15564y2;
                float x2 = motionEvent.getX() - this.f15537M;
                float y6 = motionEvent.getY() - this.f15538Q;
                switch (this.f15539V1) {
                    case 22:
                        m7535l(rectF, motionEvent.getX(), motionEvent.getY(), x2);
                        break;
                    case 23:
                        m7537n(rectF, motionEvent.getX(), motionEvent.getY(), y6);
                        break;
                    case 24:
                        m7536m(rectF, motionEvent.getX(), motionEvent.getY(), x2);
                        break;
                    case 25:
                        m7534k(rectF, motionEvent.getX(), motionEvent.getY(), y6);
                        break;
                    case 26:
                        m7535l(rectF, motionEvent.getX(), motionEvent.getY(), x2);
                        m7537n(rectF, motionEvent.getX(), motionEvent.getY(), y6);
                        break;
                    case 27:
                        m7537n(rectF, motionEvent.getX(), motionEvent.getY(), y6);
                        m7536m(rectF, motionEvent.getX(), motionEvent.getY(), x2);
                        break;
                    case 28:
                        m7536m(rectF, motionEvent.getX(), motionEvent.getY(), x2);
                        m7534k(rectF, motionEvent.getX(), motionEvent.getY(), y6);
                        break;
                    case 29:
                        m7535l(rectF, motionEvent.getX(), motionEvent.getY(), x2);
                        m7534k(rectF, motionEvent.getX(), motionEvent.getY(), y6);
                        break;
                }
            } else if (action == 3) {
                setCropBoundaryStateSelected(false);
            }
        }
        return this.f15550l2;
    }

    /* JADX INFO: renamed from: p */
    public final void m7539p(float f11, float f12, float f13, float f14, int i11) {
        float f15 = this.f15558s2.x;
        if (f11 < f15) {
            f11 = f15;
        }
        if (f13 > getWidth() - this.f15558s2.x) {
            f13 = getWidth() - this.f15558s2.x;
        }
        float f16 = this.f15558s2.y;
        if (f12 < f16) {
            f12 = f16;
        }
        if (f14 > getHeight() - this.f15558s2.y) {
            f14 = getHeight() - this.f15558s2.y;
        }
        if (f13 > f11 && f14 > f12) {
            this.f15540a.set(f11, f12, f13, f14);
        }
        if (i11 != 1) {
            this.f15540a.intersect(this.f15552n2);
        }
        float fWidth = this.f15540a.width();
        int i12 = this.f15545f;
        if (fWidth < i12 * 2) {
            float f17 = fWidth / 2.0f;
            this.f15543d = (int) Math.max(i12 * 0.4f, f17);
            this.f15544e = (int) Math.max(this.f15557s * 0.4f, f17);
        } else if (this.f15543d < i12) {
            this.f15543d = i12;
            this.f15544e = this.f15557s;
        }
        postInvalidate();
    }

    /* JADX INFO: renamed from: q */
    public final void m7540q(final float f11) {
        RectF rectF;
        final int i11;
        ScreenWriterActivity screenWriterActivity = this.f15556r2;
        screenWriterActivity.f15309X2 = false;
        screenWriterActivity.f15324f.m7582y(false);
        if (getWidth() <= 0) {
            return;
        }
        this.f15565z2 = this.f15556r2.f15360x2;
        int width = getWidth() - (this.f15558s2.x * 2);
        Rect rect = this.f15565z2;
        float fWidth = (width - rect.left) - rect.right;
        int height = getHeight() - (this.f15558s2.y * 2);
        Rect rect2 = this.f15565z2;
        float fHeight = (height - rect2.top) - rect2.bottom;
        final RectF rectF2 = new RectF(this.f15540a);
        if (rectF2.height() / fHeight > rectF2.width() / fWidth) {
            float fHeight2 = (fHeight / rectF2.height()) * f11;
            float f12 = this.f15549k2;
            if (fHeight2 > f12) {
                fHeight = (rectF2.height() * f12) / f11;
            }
        } else {
            float fWidth2 = (fWidth / rectF2.width()) * f11;
            float f13 = this.f15549k2;
            if (fWidth2 > f13) {
                fWidth = (rectF2.width() * f13) / f11;
            }
        }
        float fHeight3 = rectF2.height() / fHeight;
        float fWidth3 = rectF2.width() / fWidth;
        if (fHeight3 > fWidth3) {
            float fMax = Math.max(rectF2.width() / fHeight3, this.f15551m2);
            float f14 = ((fWidth - fMax) / 2.0f) + this.f15558s2.x + this.f15565z2.left;
            float height2 = getHeight() - fHeight;
            Rect rect3 = this.f15565z2;
            float f15 = ((height2 + rect3.top) - rect3.bottom) / 2.0f;
            rectF = new RectF(f14, f15, fMax + f14, fHeight + f15);
            i11 = 1;
        } else {
            float fMax2 = Math.max(rectF2.height() / fWidth3, this.f15551m2);
            float width2 = getWidth() - fWidth;
            Rect rect4 = this.f15565z2;
            float f16 = ((width2 + rect4.left) - rect4.right) / 2.0f;
            float f17 = ((fHeight - fMax2) / 2.0f) + this.f15558s2.y + rect4.top;
            rectF = new RectF(f16, f17, fWidth + f16, fMax2 + f17);
            i11 = 0;
        }
        float width3 = (getWidth() - rectF.width()) / 2.0f;
        float height3 = (getHeight() - rectF.height()) / 2.0f;
        ScreenWriterActivity screenWriterActivity2 = this.f15556r2;
        PointF pointF = screenWriterActivity2.f15311Y2;
        float f18 = pointF.x;
        if (f18 > width3) {
            width3 = f18;
        }
        float f19 = pointF.y;
        if (f19 > height3) {
            height3 = f19;
        }
        PointF delta = screenWriterActivity2.f15282H.getDelta();
        if (delta != null) {
            screenWriterActivity2.f15313Z2 = new PointF(delta.x, delta.y);
        }
        screenWriterActivity2.m7477O(width3, height3, width3, height3);
        screenWriterActivity2.f15311Y2.set(width3, height3);
        setExcludeRect(rectF);
        PropertyValuesHolder[] propertyValuesHolderArr = {PropertyValuesHolder.ofFloat("leftVal", rectF2.left, rectF.left), PropertyValuesHolder.ofFloat("topVal", rectF2.top, rectF.top), PropertyValuesHolder.ofFloat("rightVal", rectF2.right, rectF.right), PropertyValuesHolder.ofFloat("bottomVal", rectF2.bottom, rectF.bottom)};
        ValueAnimator valueAnimator = new ValueAnimator();
        this.f15535J2 = valueAnimator;
        valueAnimator.setValues(propertyValuesHolderArr);
        this.f15535J2.setDuration(300L);
        this.f15534I2 = new RectF();
        this.f15533H2 = new RectF(rectF2);
        this.f15535J2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ek.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float fHeight4;
                float fHeight5;
                int i12 = CropLayerView.f15524K2;
                float fFloatValue = ((Float) valueAnimator2.getAnimatedValue("leftVal")).floatValue();
                float fFloatValue2 = ((Float) valueAnimator2.getAnimatedValue("topVal")).floatValue();
                float fFloatValue3 = ((Float) valueAnimator2.getAnimatedValue("rightVal")).floatValue();
                float fFloatValue4 = ((Float) valueAnimator2.getAnimatedValue("bottomVal")).floatValue();
                CropLayerView cropLayerView = this.f21530a;
                cropLayerView.f15534I2.set(fFloatValue, fFloatValue2, fFloatValue3, fFloatValue4);
                int i13 = i11;
                float f21 = f11;
                RectF rectF3 = rectF2;
                if (i13 == 0) {
                    fHeight4 = cropLayerView.f15534I2.width();
                    fHeight5 = rectF3.width();
                } else {
                    fHeight4 = cropLayerView.f15534I2.height();
                    fHeight5 = rectF3.height();
                }
                float f22 = (fHeight4 / fHeight5) * f21;
                ScreenWriterActivity screenWriterActivity3 = cropLayerView.f15556r2;
                RectF rectF4 = cropLayerView.f15533H2;
                RectF rectF5 = cropLayerView.f15534I2;
                SpenWritingView spenWritingView = screenWriterActivity3.f15282H;
                if (spenWritingView == null) {
                    Log.m6501a("ScreenWriterActivity", "onCropRectUpdated, SpenView is null or not created");
                } else {
                    float zoomScale = spenWritingView.getZoomScale();
                    screenWriterActivity3.f15282H.setZoomScale(f22, rectF4.left, rectF4.top);
                    float f23 = rectF4.left;
                    PointF pointF2 = screenWriterActivity3.f15313Z2;
                    float f24 = pointF2.x;
                    float f25 = rectF4.top;
                    float f26 = pointF2.y;
                    pointF2.set(f24 - (((((f23 - f24) / zoomScale) * f22) + f24) - rectF5.left), f26 - (((((f25 - f26) / zoomScale) * f22) + f26) - rectF5.top));
                    PointF pointF3 = screenWriterActivity3.f15313Z2;
                    screenWriterActivity3.m7476N(pointF3.x, pointF3.y);
                }
                cropLayerView.m7539p(fFloatValue, fFloatValue2, fFloatValue3, fFloatValue4, -1);
                cropLayerView.f15533H2.set(cropLayerView.f15534I2);
            }
        });
        this.f15556r2.m7504z(rectF);
        int i12 = this.f15543d;
        Rect rect5 = new Rect(((int) rectF.left) - i12, ((int) rectF.top) - i12, ((int) rectF.right) + i12, ((int) rectF.bottom) + i12);
        ViewHelper.m6764k(this, new ArrayList());
        ViewHelper.m6763j(rect5, this);
        this.f15535J2.start();
    }

    public void setCropBoundary(RectF rectF) {
        this.f15552n2.set(rectF);
        this.f15540a.intersect(rectF);
        postInvalidate();
    }

    public void setLetterBoxWidth(int i11) {
        this.f15529E2 = i11;
    }

    public void setNavigationBarHeight(int i11) {
        this.f15528D2 = i11;
    }

    public void setNavigationBarLocation(int i11) {
        this.f15525A2 = i11;
    }

    public void setScreenshotRotation(int i11) {
        this.f15526B2 = i11;
    }

    public void setStatusBarHeight(int i11) {
        this.f15527C2 = i11;
    }

    public void setTempCropRect(RectF rectF) {
        this.f15564y2.set(rectF);
    }

    public CropLayerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15550l2 = false;
        this.f15562w2 = false;
        this.f15565z2 = new Rect();
        this.f15530F2 = true;
    }
}
