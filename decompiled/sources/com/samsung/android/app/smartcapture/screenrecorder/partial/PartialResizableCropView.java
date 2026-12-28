package com.samsung.android.app.smartcapture.screenrecorder.partial;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.magnifier.MagnifierViewController;
import com.samsung.android.app.smartcapture.baseutil.view.StatusBarUtils;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import mh.RunnableC7272e;
import p012ab.ViewOnTouchListenerC0203o;
import p322nj.ViewOnClickListenerC7553b;
import p474u9.AbstractC10177l0;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001IJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\r\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\n¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000e\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\n¢\u0006\u0004\b\u000e\u0010\rJ\u001b\u0010\u000f\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\n¢\u0006\u0004\b\u000f\u0010\rJ\u0015\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020#H\u0002¢\u0006\u0004\b&\u0010%R\u0017\u0010,\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010/\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b-\u0010)\u001a\u0004\b.\u0010+R\u0017\u00102\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b0\u0010)\u001a\u0004\b1\u0010+R\u0017\u00105\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b3\u0010)\u001a\u0004\b4\u0010+R\u0017\u00108\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b6\u0010)\u001a\u0004\b7\u0010+R\u0017\u0010;\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b9\u0010)\u001a\u0004\b:\u0010+R\u0017\u0010>\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b<\u0010)\u001a\u0004\b=\u0010+R8\u0010H\u001a\u0018\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020#\u0012\u0006\u0012\u0004\u0018\u00010A\u0018\u00010?8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010G¨\u0006J"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenrecorder/partial/PartialResizableCropView;", "Landroid/widget/FrameLayout;", "Landroid/graphics/RectF;", ImageConst.KEY_RECT, "", "setLimitRect", "(Landroid/graphics/RectF;)V", "setCropRect", "getCropRect", "()Landroid/graphics/RectF;", "Lkotlin/Function0;", "function", "setStopRunnable", "(Lkotlin/jvm/functions/Function0;)V", "setStartRunnable", "setPauseRunnable", "", "alpha", "setRecordingIndicatorAlpha", "(F)V", "Lcom/samsung/android/app/smartcapture/screenrecorder/partial/PartialAspectRatioTextController;", "controller", "setAspectRatioTextController", "(Lcom/samsung/android/app/smartcapture/screenrecorder/partial/PartialAspectRatioTextController;)V", "Lcom/samsung/android/app/smartcapture/baseutil/magnifier/MagnifierViewController;", "setMagnifierController", "(Lcom/samsung/android/app/smartcapture/baseutil/magnifier/MagnifierViewController;)V", "Landroid/view/View;", "moveHandler", "setMoveHandlerTouchListener", "(Landroid/view/View;)V", "", "isTouched", "setMovingHandlerEffect", "(Z)V", "", "getSelectionMinWidth", "()I", "getSelectionMinHeight", "Landroid/graphics/Rect;", "u2", "Landroid/graphics/Rect;", "getMoveHandlerBoundRect", "()Landroid/graphics/Rect;", "moveHandlerBoundRect", "v2", "getRecordCloseContainerBoundRect", "recordCloseContainerBoundRect", "w2", "getLeftTopHandlerBoundRect", "leftTopHandlerBoundRect", "x2", "getRightTopHandlerBoundRect", "rightTopHandlerBoundRect", "y2", "getLeftBottomHandlerBoundRect", "leftBottomHandlerBoundRect", "z2", "getRightBottomHandlerBoundRect", "rightBottomHandlerBoundRect", "A2", "getTimerTextBoundRect", "timerTextBoundRect", "Lkotlin/Function2;", "Landroid/view/MotionEvent;", "Landroid/view/PointerIcon;", "G2", "Lkotlin/jvm/functions/Function2;", "getPointerIconResolver", "()Lkotlin/jvm/functions/Function2;", "setPointerIconResolver", "(Lkotlin/jvm/functions/Function2;)V", "pointerIconResolver", "ResizeMode", "screenrecorder_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PartialResizableCropView extends FrameLayout {

    /* JADX INFO: renamed from: L2 */
    public static final /* synthetic */ int f14028L2 = 0;

    /* JADX INFO: renamed from: A2, reason: from kotlin metadata */
    public final Rect timerTextBoundRect;

    /* JADX INFO: renamed from: B2 */
    public ResizeMode f14030B2;

    /* JADX INFO: renamed from: C2 */
    public final Paint f14031C2;

    /* JADX INFO: renamed from: D2 */
    public final Paint f14032D2;

    /* JADX INFO: renamed from: E2 */
    public PartialAspectRatioTextController f14033E2;

    /* JADX INFO: renamed from: F2 */
    public MagnifierViewController f14034F2;

    /* JADX INFO: renamed from: G2, reason: from kotlin metadata */
    public Function2 pointerIconResolver;

    /* JADX INFO: renamed from: H */
    public final LinearLayout f14036H;

    /* JADX INFO: renamed from: H2 */
    public final RectF f14037H2;

    /* JADX INFO: renamed from: I2 */
    public final RectF f14038I2;

    /* JADX INFO: renamed from: J2 */
    public final RunnableC7272e f14039J2;

    /* JADX INFO: renamed from: K2 */
    public final Handler f14040K2;

    /* JADX INFO: renamed from: L */
    public final ImageView f14041L;

    /* JADX INFO: renamed from: M */
    public final TextView f14042M;

    /* JADX INFO: renamed from: Q */
    public final FrameLayout f14043Q;

    /* JADX INFO: renamed from: V1 */
    public LinearLayout f14044V1;

    /* JADX INFO: renamed from: a */
    public final ImageView f14045a;

    /* JADX INFO: renamed from: b */
    public final ImageView f14046b;

    /* JADX INFO: renamed from: c */
    public final ImageView f14047c;

    /* JADX INFO: renamed from: d */
    public final ImageView f14048d;

    /* JADX INFO: renamed from: e */
    public final FrameLayout f14049e;

    /* JADX INFO: renamed from: f */
    public final FrameLayout f14050f;

    /* JADX INFO: renamed from: h2 */
    public FrameLayout f14051h2;

    /* JADX INFO: renamed from: i2 */
    public FrameLayout f14052i2;

    /* JADX INFO: renamed from: j2 */
    public FrameLayout f14053j2;

    /* JADX INFO: renamed from: k2 */
    public ImageView f14054k2;

    /* JADX INFO: renamed from: l2 */
    public ImageView f14055l2;

    /* JADX INFO: renamed from: m2 */
    public final int f14056m2;

    /* JADX INFO: renamed from: n2 */
    public final int f14057n2;

    /* JADX INFO: renamed from: o2 */
    public final int f14058o2;

    /* JADX INFO: renamed from: p2 */
    public int f14059p2;

    /* JADX INFO: renamed from: q2 */
    public int f14060q2;

    /* JADX INFO: renamed from: r2 */
    public float f14061r2;

    /* JADX INFO: renamed from: s */
    public final ImageView f14062s;

    /* JADX INFO: renamed from: s2 */
    public float f14063s2;

    /* JADX INFO: renamed from: t2 */
    public int f14064t2;

    /* JADX INFO: renamed from: u2, reason: from kotlin metadata */
    public final Rect moveHandlerBoundRect;

    /* JADX INFO: renamed from: v2, reason: from kotlin metadata */
    public final Rect recordCloseContainerBoundRect;

    /* JADX INFO: renamed from: w2, reason: from kotlin metadata */
    public final Rect leftTopHandlerBoundRect;

    /* JADX INFO: renamed from: x2, reason: from kotlin metadata */
    public final Rect rightTopHandlerBoundRect;

    /* JADX INFO: renamed from: y2, reason: from kotlin metadata */
    public final Rect leftBottomHandlerBoundRect;

    /* JADX INFO: renamed from: z2, reason: from kotlin metadata */
    public final Rect rightBottomHandlerBoundRect;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenrecorder/partial/PartialResizableCropView$ResizeMode;", "", "CROP_RECT_RESIZE_LEFT_TOP", "CROP_RECT_RESIZE_MODE_NONE", "CROP_RECT_RESIZE_RIGHT_TOP", "CROP_RECT_RESIZE_RIGHT_BOTTOM", "CROP_RECT_RESIZE_LEFT_BOTTOM", "screenrecorder_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class ResizeMode {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ResizeMode[] $VALUES;
        public static final ResizeMode CROP_RECT_RESIZE_LEFT_BOTTOM;
        public static final ResizeMode CROP_RECT_RESIZE_LEFT_TOP;
        public static final ResizeMode CROP_RECT_RESIZE_MODE_NONE;
        public static final ResizeMode CROP_RECT_RESIZE_RIGHT_BOTTOM;
        public static final ResizeMode CROP_RECT_RESIZE_RIGHT_TOP;

        static {
            ResizeMode resizeMode = new ResizeMode("CROP_RECT_RESIZE_LEFT_TOP", 0);
            CROP_RECT_RESIZE_LEFT_TOP = resizeMode;
            ResizeMode resizeMode2 = new ResizeMode("CROP_RECT_RESIZE_MODE_NONE", 1);
            CROP_RECT_RESIZE_MODE_NONE = resizeMode2;
            ResizeMode resizeMode3 = new ResizeMode("CROP_RECT_RESIZE_RIGHT_TOP", 2);
            CROP_RECT_RESIZE_RIGHT_TOP = resizeMode3;
            ResizeMode resizeMode4 = new ResizeMode("CROP_RECT_RESIZE_RIGHT_BOTTOM", 3);
            CROP_RECT_RESIZE_RIGHT_BOTTOM = resizeMode4;
            ResizeMode resizeMode5 = new ResizeMode("CROP_RECT_RESIZE_LEFT_BOTTOM", 4);
            CROP_RECT_RESIZE_LEFT_BOTTOM = resizeMode5;
            ResizeMode[] resizeModeArr = {resizeMode, resizeMode2, resizeMode3, resizeMode4, resizeMode5};
            $VALUES = resizeModeArr;
            $ENTRIES = AbstractC11664aa.m20951a(resizeModeArr);
        }

        public static ResizeMode valueOf(String str) {
            return (ResizeMode) Enum.valueOf(ResizeMode.class, str);
        }

        public static ResizeMode[] values() {
            return (ResizeMode[]) $VALUES.clone();
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f14071a;

        static {
            int[] iArr = new int[ResizeMode.values().length];
            try {
                iArr[ResizeMode.CROP_RECT_RESIZE_LEFT_TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ResizeMode.CROP_RECT_RESIZE_RIGHT_TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ResizeMode.CROP_RECT_RESIZE_RIGHT_BOTTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ResizeMode.CROP_RECT_RESIZE_LEFT_BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f14071a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PartialResizableCropView(Context context) {
        super(context);
        AbstractC6405j.m14278f(context, "context");
        this.moveHandlerBoundRect = new Rect();
        this.recordCloseContainerBoundRect = new Rect();
        this.leftTopHandlerBoundRect = new Rect();
        this.rightTopHandlerBoundRect = new Rect();
        this.leftBottomHandlerBoundRect = new Rect();
        this.rightBottomHandlerBoundRect = new Rect();
        this.timerTextBoundRect = new Rect();
        this.f14037H2 = new RectF();
        this.f14038I2 = new RectF();
        this.f14039J2 = new RunnableC7272e(4, this);
        this.f14040K2 = new Handler(Looper.getMainLooper());
        Paint paint = new Paint();
        paint.setColor(getResources().getColor(R.color.crop_view_boundary_white_color, null));
        paint.setAntiAlias(true);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(getResources().getDimensionPixelSize(R.dimen.crop_view_boundary_white_stroke_size));
        this.f14031C2 = paint;
        Paint paint2 = new Paint();
        paint2.setColor(getResources().getColor(R.color.crop_view_boundary_black_color, null));
        paint2.setAntiAlias(true);
        paint2.setStyle(style);
        paint2.setStrokeWidth(getResources().getDimensionPixelSize(R.dimen.crop_view_boundary_black_stroke_size));
        this.f14032D2 = paint2;
        LayoutInflater.from(context).inflate(R.layout.partial_resizable_crop_view, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.partial_resizable_view_container);
        AbstractC6405j.m14277e(viewFindViewById, "findViewById(...)");
        this.f14043Q = (FrameLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.resizable_area_container_parent);
        AbstractC6405j.m14277e(viewFindViewById2, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewFindViewById2;
        this.f14049e = frameLayout;
        View viewFindViewById3 = findViewById(R.id.resizable_area_left_top);
        AbstractC6405j.m14277e(viewFindViewById3, "findViewById(...)");
        this.f14045a = (ImageView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.resizable_area_right_top);
        AbstractC6405j.m14277e(viewFindViewById4, "findViewById(...)");
        this.f14046b = (ImageView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.resizable_area_left_bottom);
        AbstractC6405j.m14277e(viewFindViewById5, "findViewById(...)");
        this.f14047c = (ImageView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.resizable_area_right_bottom);
        AbstractC6405j.m14277e(viewFindViewById6, "findViewById(...)");
        this.f14048d = (ImageView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.partial_move_handle_container);
        AbstractC6405j.m14277e(viewFindViewById7, "findViewById(...)");
        FrameLayout frameLayout2 = (FrameLayout) viewFindViewById7;
        this.f14050f = frameLayout2;
        View viewFindViewById8 = findViewById(R.id.record_area_moving_button);
        AbstractC6405j.m14277e(viewFindViewById8, "findViewById(...)");
        this.f14062s = (ImageView) viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id.timer_text_container);
        AbstractC6405j.m14277e(viewFindViewById9, "findViewById(...)");
        this.f14036H = (LinearLayout) viewFindViewById9;
        View viewFindViewById10 = findViewById(R.id.timer_text_recording_indicator);
        AbstractC6405j.m14277e(viewFindViewById10, "findViewById(...)");
        this.f14041L = (ImageView) viewFindViewById10;
        View viewFindViewById11 = findViewById(R.id.timer_text);
        AbstractC6405j.m14277e(viewFindViewById11, "findViewById(...)");
        this.f14042M = (TextView) viewFindViewById11;
        setMoveHandlerTouchListener(frameLayout2);
        frameLayout.setOnTouchListener(new View.OnTouchListener() { // from class: com.samsung.android.app.smartcapture.screenrecorder.partial.a
            /* JADX WARN: Code duplicated, block: B:25:0x0070  */
            /* JADX WARN: Code duplicated, block: B:27:0x0073  */
            /* JADX WARN: Code duplicated, block: B:30:0x007a  */
            /* JADX WARN: Code duplicated, block: B:33:0x007f  */
            /* JADX WARN: Code duplicated, block: B:44:0x00ab  */
            /* JADX WARN: Code duplicated, block: B:46:0x00ae  */
            /* JADX WARN: Code duplicated, block: B:49:0x00b5  */
            /* JADX WARN: Code duplicated, block: B:52:0x00ba  */
            /* JADX WARN: Code duplicated, block: B:63:0x00e6  */
            /* JADX WARN: Code duplicated, block: B:65:0x00ea  */
            /* JADX WARN: Code duplicated, block: B:68:0x00f1  */
            /* JADX WARN: Code duplicated, block: B:71:0x00f6  */
            /* JADX WARN: Code duplicated, block: B:81:0x0121  */
            /* JADX WARN: Code duplicated, block: B:83:0x0125  */
            /* JADX WARN: Code duplicated, block: B:86:0x012c  */
            /* JADX WARN: Code duplicated, block: B:89:0x0131  */
            /* JADX WARN: Code duplicated, block: B:96:0x0157  */
            /* JADX WARN: Code duplicated, block: B:98:0x016f  */
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent event) {
                PartialResizableCropView.ResizeMode resizeMode;
                MagnifierViewController magnifierViewController;
                MagnifierViewController magnifierViewController2;
                float f11;
                float rawY;
                float f12;
                float f13;
                MagnifierViewController magnifierViewController3;
                float f14;
                float rawY2;
                float f15;
                float f16;
                MagnifierViewController magnifierViewController4;
                float f17;
                float rawY3;
                float f18;
                float f19;
                MagnifierViewController magnifierViewController5;
                float f21;
                float rawY4;
                float f22;
                float f23;
                MagnifierViewController magnifierViewController6;
                PartialResizableCropView partialResizableCropView = this.f14072a;
                int i11 = partialResizableCropView.f14057n2;
                int i12 = partialResizableCropView.f14056m2;
                RectF rectF = partialResizableCropView.f14038I2;
                int i13 = PartialResizableCropView.f14028L2;
                AbstractC6405j.m14278f(event, "event");
                RectF rectF2 = partialResizableCropView.f14037H2;
                int action = event.getAction();
                if (action == 0) {
                    PartialResizableCropView.ResizeMode resizeMode2 = PartialResizableCropView.ResizeMode.CROP_RECT_RESIZE_MODE_NONE;
                    float dimensionPixelSize = partialResizableCropView.getResources().getDimensionPixelSize(R.dimen.partial_record_min_crop_size) / 2;
                    if (event.getX() > rectF2.left - dimensionPixelSize && event.getX() < rectF2.left + dimensionPixelSize && event.getY() > rectF2.top - dimensionPixelSize && event.getY() < rectF2.top + dimensionPixelSize) {
                        resizeMode = PartialResizableCropView.ResizeMode.CROP_RECT_RESIZE_LEFT_TOP;
                    } else if (event.getX() > rectF2.right - dimensionPixelSize && event.getX() < rectF2.right + dimensionPixelSize && event.getY() > rectF2.top - dimensionPixelSize && event.getY() < rectF2.top + dimensionPixelSize) {
                        resizeMode = PartialResizableCropView.ResizeMode.CROP_RECT_RESIZE_RIGHT_TOP;
                    } else if (event.getX() <= rectF2.right - dimensionPixelSize || event.getX() >= rectF2.right + dimensionPixelSize || event.getY() <= rectF2.bottom - dimensionPixelSize || event.getY() >= rectF2.bottom + dimensionPixelSize) {
                        resizeMode = (event.getX() <= rectF2.left - dimensionPixelSize || event.getX() >= rectF2.left + dimensionPixelSize || event.getY() <= rectF2.bottom - dimensionPixelSize || event.getY() >= rectF2.bottom + dimensionPixelSize) ? resizeMode2 : PartialResizableCropView.ResizeMode.CROP_RECT_RESIZE_LEFT_BOTTOM;
                    } else {
                        resizeMode = PartialResizableCropView.ResizeMode.CROP_RECT_RESIZE_RIGHT_BOTTOM;
                    }
                    partialResizableCropView.f14030B2 = resizeMode;
                    if (resizeMode == null) {
                        AbstractC6405j.m14283k("cropRectResizeMode");
                        throw null;
                    }
                    float rawX = event.getRawX();
                    float rawY5 = event.getRawY();
                    Point point = new Point();
                    int i14 = PartialResizableCropView.WhenMappings.f14071a[resizeMode.ordinal()];
                    if (i14 == 1) {
                        point.x = (int) (rectF2.left - rawX);
                        point.y = (int) (rectF2.top - rawY5);
                    } else if (i14 == 2) {
                        point.x = (int) (rectF2.right - rawX);
                        point.y = (int) (rectF2.top - rawY5);
                    } else if (i14 == 3) {
                        point.x = (int) (rectF2.right - rawX);
                        point.y = (int) (rectF2.bottom - rawY5);
                    } else if (i14 != 4) {
                        point.x = 0;
                        point.y = 0;
                    } else {
                        point.x = (int) (rectF2.left - rawX);
                        point.y = (int) (rectF2.bottom - rawY5);
                    }
                    partialResizableCropView.f14061r2 = point.x;
                    partialResizableCropView.f14063s2 = point.y;
                    PartialResizableCropView.ResizeMode resizeMode3 = partialResizableCropView.f14030B2;
                    if (resizeMode3 == null) {
                        AbstractC6405j.m14283k("cropRectResizeMode");
                        throw null;
                    }
                    if (resizeMode3 != resizeMode2 && (magnifierViewController = partialResizableCropView.f14034F2) != null) {
                        magnifierViewController.mo6523d(4);
                        magnifierViewController.mo6526g(event.getRawX() + partialResizableCropView.f14061r2, event.getRawY() + partialResizableCropView.f14063s2);
                    }
                } else if (action == 1) {
                    partialResizableCropView.f14030B2 = PartialResizableCropView.ResizeMode.CROP_RECT_RESIZE_MODE_NONE;
                    int i15 = partialResizableCropView.f14064t2 + 1;
                    partialResizableCropView.f14064t2 = i15;
                    SmartCaptureSamsungAnalyticsUtils.m6196b("371", "3713", String.valueOf(i15));
                    magnifierViewController2 = partialResizableCropView.f14034F2;
                    if (magnifierViewController2 != null) {
                        magnifierViewController2.mo6528i();
                        return true;
                    }
                } else if (action == 2) {
                    float rawX2 = rectF2.left;
                    float f24 = rectF2.top;
                    float f25 = rectF2.right;
                    float f26 = rectF2.bottom;
                    PartialResizableCropView.ResizeMode resizeMode4 = partialResizableCropView.f14030B2;
                    if (resizeMode4 == null) {
                        AbstractC6405j.m14283k("cropRectResizeMode");
                        throw null;
                    }
                    int i16 = PartialResizableCropView.WhenMappings.f14071a[resizeMode4.ordinal()];
                    if (i16 == 1) {
                        rawX2 = event.getRawX() + partialResizableCropView.f14061r2;
                        float f27 = i12;
                        if (f25 - rawX2 < f27) {
                            f11 = f25 - f27;
                        } else {
                            f11 = rectF.left;
                            if (rawX2 < f11) {
                            }
                            rawY = event.getRawY() + partialResizableCropView.f14063s2;
                            f12 = i11;
                            if (f26 - rawY < f12) {
                                f13 = f26 - f12;
                            } else {
                                f13 = rectF.top;
                                if (rawY < f13) {
                                    f24 = rawY;
                                }
                                magnifierViewController3 = partialResizableCropView.f14034F2;
                                if (magnifierViewController3 != null) {
                                    magnifierViewController3.m6529j(rawX2, f24);
                                }
                            }
                            f24 = f13;
                            magnifierViewController3 = partialResizableCropView.f14034F2;
                            if (magnifierViewController3 != null) {
                                magnifierViewController3.m6529j(rawX2, f24);
                            }
                        }
                        rawX2 = f11;
                        rawY = event.getRawY() + partialResizableCropView.f14063s2;
                        f12 = i11;
                        if (f26 - rawY < f12) {
                            f13 = f26 - f12;
                        } else {
                            f13 = rectF.top;
                            if (rawY < f13) {
                                f24 = rawY;
                            }
                            magnifierViewController3 = partialResizableCropView.f14034F2;
                            if (magnifierViewController3 != null) {
                                magnifierViewController3.m6529j(rawX2, f24);
                            }
                        }
                        f24 = f13;
                        magnifierViewController3 = partialResizableCropView.f14034F2;
                        if (magnifierViewController3 != null) {
                            magnifierViewController3.m6529j(rawX2, f24);
                        }
                    } else if (i16 == 2) {
                        float rawX3 = event.getRawX() + partialResizableCropView.f14061r2;
                        float f28 = i12;
                        if (rawX3 - rawX2 < f28) {
                            f14 = f28 + rawX2;
                        } else {
                            f14 = rectF.right;
                            if (rawX3 <= f14) {
                                f25 = rawX3;
                            }
                            rawY2 = event.getRawY() + partialResizableCropView.f14063s2;
                            f15 = i11;
                            if (f26 - rawY2 < f15) {
                                f16 = f26 - f15;
                            } else {
                                f16 = rectF.top;
                                if (rawY2 < f16) {
                                    f24 = rawY2;
                                }
                                magnifierViewController4 = partialResizableCropView.f14034F2;
                                if (magnifierViewController4 != null) {
                                    magnifierViewController4.m6529j(f25, f24);
                                }
                            }
                            f24 = f16;
                            magnifierViewController4 = partialResizableCropView.f14034F2;
                            if (magnifierViewController4 != null) {
                                magnifierViewController4.m6529j(f25, f24);
                            }
                        }
                        f25 = f14;
                        rawY2 = event.getRawY() + partialResizableCropView.f14063s2;
                        f15 = i11;
                        if (f26 - rawY2 < f15) {
                            f16 = f26 - f15;
                        } else {
                            f16 = rectF.top;
                            if (rawY2 < f16) {
                                f24 = rawY2;
                            }
                            magnifierViewController4 = partialResizableCropView.f14034F2;
                            if (magnifierViewController4 != null) {
                                magnifierViewController4.m6529j(f25, f24);
                            }
                        }
                        f24 = f16;
                        magnifierViewController4 = partialResizableCropView.f14034F2;
                        if (magnifierViewController4 != null) {
                            magnifierViewController4.m6529j(f25, f24);
                        }
                    } else if (i16 == 3) {
                        float rawX4 = event.getRawX() + partialResizableCropView.f14061r2;
                        float f29 = i12;
                        if (rawX4 - rawX2 < f29) {
                            f17 = f29 + rawX2;
                        } else {
                            f17 = rectF.right;
                            if (rawX4 <= f17) {
                                f25 = rawX4;
                            }
                            rawY3 = event.getRawY() + partialResizableCropView.f14063s2;
                            f18 = i11;
                            if (rawY3 - f24 < f18) {
                                f19 = f18 + f24;
                            } else {
                                f19 = rectF.bottom;
                                if (rawY3 > f19) {
                                    f26 = rawY3;
                                }
                                magnifierViewController5 = partialResizableCropView.f14034F2;
                                if (magnifierViewController5 != null) {
                                    magnifierViewController5.m6529j(f25, f26);
                                }
                            }
                            f26 = f19;
                            magnifierViewController5 = partialResizableCropView.f14034F2;
                            if (magnifierViewController5 != null) {
                                magnifierViewController5.m6529j(f25, f26);
                            }
                        }
                        f25 = f17;
                        rawY3 = event.getRawY() + partialResizableCropView.f14063s2;
                        f18 = i11;
                        if (rawY3 - f24 < f18) {
                            f19 = f18 + f24;
                        } else {
                            f19 = rectF.bottom;
                            if (rawY3 > f19) {
                                f26 = rawY3;
                            }
                            magnifierViewController5 = partialResizableCropView.f14034F2;
                            if (magnifierViewController5 != null) {
                                magnifierViewController5.m6529j(f25, f26);
                            }
                        }
                        f26 = f19;
                        magnifierViewController5 = partialResizableCropView.f14034F2;
                        if (magnifierViewController5 != null) {
                            magnifierViewController5.m6529j(f25, f26);
                        }
                    } else if (i16 == 4) {
                        rawX2 = event.getRawX() + partialResizableCropView.f14061r2;
                        float f31 = i12;
                        if (f25 - rawX2 < f31) {
                            f21 = f25 - f31;
                        } else {
                            f21 = rectF.left;
                            if (rawX2 < f21) {
                            }
                            rawY4 = event.getRawY() + partialResizableCropView.f14063s2;
                            f22 = i11;
                            if (rawY4 - f24 < f22) {
                                f23 = f22 + f24;
                            } else {
                                f23 = rectF.bottom;
                                if (rawY4 > f23) {
                                    f26 = rawY4;
                                }
                                magnifierViewController6 = partialResizableCropView.f14034F2;
                                if (magnifierViewController6 != null) {
                                    magnifierViewController6.m6529j(rawX2, f26);
                                }
                            }
                            f26 = f23;
                            magnifierViewController6 = partialResizableCropView.f14034F2;
                            if (magnifierViewController6 != null) {
                                magnifierViewController6.m6529j(rawX2, f26);
                            }
                        }
                        rawX2 = f21;
                        rawY4 = event.getRawY() + partialResizableCropView.f14063s2;
                        f22 = i11;
                        if (rawY4 - f24 < f22) {
                            f23 = f22 + f24;
                        } else {
                            f23 = rectF.bottom;
                            if (rawY4 > f23) {
                                f26 = rawY4;
                            }
                            magnifierViewController6 = partialResizableCropView.f14034F2;
                            if (magnifierViewController6 != null) {
                                magnifierViewController6.m6529j(rawX2, f26);
                            }
                        }
                        f26 = f23;
                        magnifierViewController6 = partialResizableCropView.f14034F2;
                        if (magnifierViewController6 != null) {
                            magnifierViewController6.m6529j(rawX2, f26);
                        }
                    }
                    rectF2.set(rawX2, f24, f25, f26);
                    Handler handler = partialResizableCropView.f14040K2;
                    RunnableC7272e runnableC7272e = partialResizableCropView.f14039J2;
                    handler.removeCallbacks(runnableC7272e);
                    handler.post(runnableC7272e);
                    float fWidth = rectF2.width();
                    float fHeight = rectF2.height();
                    PartialAspectRatioTextController partialAspectRatioTextController = partialResizableCropView.f14033E2;
                    if (partialAspectRatioTextController != null) {
                        partialAspectRatioTextController.mo6216f((int) fWidth, (int) fHeight);
                        return true;
                    }
                } else if (action == 3) {
                    partialResizableCropView.f14030B2 = PartialResizableCropView.ResizeMode.CROP_RECT_RESIZE_MODE_NONE;
                    int i17 = partialResizableCropView.f14064t2 + 1;
                    partialResizableCropView.f14064t2 = i17;
                    SmartCaptureSamsungAnalyticsUtils.m6196b("371", "3713", String.valueOf(i17));
                    magnifierViewController2 = partialResizableCropView.f14034F2;
                    if (magnifierViewController2 != null) {
                        magnifierViewController2.mo6528i();
                        return true;
                    }
                }
                return true;
            }
        });
        setWillNotDraw(false);
        this.f14056m2 = Math.max(getSelectionMinWidth(), 128);
        this.f14057n2 = Math.max(getSelectionMinHeight(), 128);
        this.f14058o2 = StatusBarUtils.m6748a(context);
    }

    /* JADX INFO: renamed from: a */
    public static void m7063a(PartialResizableCropView partialResizableCropView, MotionEvent event) {
        AbstractC6405j.m14278f(event, "event");
        int rawX = (int) event.getRawX();
        int rawY = (int) event.getRawY();
        int action = event.getAction();
        if (action == 0) {
            LinearLayout linearLayout = partialResizableCropView.f14044V1;
            if (linearLayout == null) {
                AbstractC6405j.m14283k("recordCloseContainer");
                throw null;
            }
            linearLayout.setVisibility(4);
            partialResizableCropView.f14059p2 = rawX;
            partialResizableCropView.f14060q2 = rawY;
            partialResizableCropView.setMovingHandlerEffect(true);
            return;
        }
        if (action != 1) {
            if (action == 2) {
                int i11 = partialResizableCropView.f14059p2 - rawX;
                int i12 = partialResizableCropView.f14060q2 - rawY;
                partialResizableCropView.f14059p2 = rawX;
                partialResizableCropView.f14060q2 = rawY;
                RectF rectF = partialResizableCropView.f14037H2;
                float f11 = i11;
                float f12 = i12;
                RectF rectF2 = new RectF(rectF.left - f11, rectF.top - f12, rectF.right - f11, rectF.bottom - f12);
                float f13 = rectF2.left;
                RectF rectF3 = partialResizableCropView.f14038I2;
                if (f13 >= rectF3.left) {
                    float f14 = rectF2.right;
                    if (f14 <= rectF3.right) {
                        rectF.left = f13;
                        rectF.right = f14;
                    }
                }
                float f15 = rectF2.top;
                if (f15 >= rectF3.top) {
                    float f16 = rectF2.bottom;
                    if (f16 <= rectF3.bottom) {
                        rectF.top = f15;
                        rectF.bottom = f16;
                    }
                }
                Handler handler = partialResizableCropView.f14040K2;
                RunnableC7272e runnableC7272e = partialResizableCropView.f14039J2;
                handler.removeCallbacks(runnableC7272e);
                handler.post(runnableC7272e);
                return;
            }
            if (action != 3) {
                return;
            }
        }
        partialResizableCropView.setMovingHandlerEffect(false);
        LinearLayout linearLayout2 = partialResizableCropView.f14044V1;
        if (linearLayout2 == null) {
            AbstractC6405j.m14283k("recordCloseContainer");
            throw null;
        }
        linearLayout2.setVisibility(0);
        int i13 = partialResizableCropView.f14064t2 + 1;
        partialResizableCropView.f14064t2 = i13;
        SmartCaptureSamsungAnalyticsUtils.m6196b("371", "3713", String.valueOf(i13));
    }

    private final int getSelectionMinHeight() {
        return getResources().getDimensionPixelSize(R.dimen.min_crop_height);
    }

    private final int getSelectionMinWidth() {
        return getResources().getDimensionPixelSize(R.dimen.min_crop_width);
    }

    private final void setMoveHandlerTouchListener(View moveHandler) {
        moveHandler.setOnTouchListener(new ViewOnTouchListenerC0203o(12, this));
    }

    private final void setMovingHandlerEffect(boolean isTouched) {
        this.f14062s.setBackgroundResource(isTouched ? R.drawable.partial_record_handler_blue : R.drawable.partial_record_handler_dark);
    }

    /* JADX INFO: renamed from: b */
    public final void m7064b(boolean z9) {
        ImageView imageView = this.f14055l2;
        if (imageView == null) {
            AbstractC6405j.m14283k("pauseButton");
            throw null;
        }
        imageView.setImageResource(z9 ? R.drawable.ic_player_resume : R.drawable.ic_player_pause);
        Context context = imageView.getContext();
        int i11 = R.string.floating_menu_pause;
        imageView.setContentDescription(context.getString(z9 ? R.string.floating_menu_record : R.string.floating_menu_pause));
        Context context2 = imageView.getContext();
        if (z9) {
            i11 = R.string.floating_menu_record;
        }
        imageView.setTooltipText(context2.getString(i11));
    }

    /* JADX INFO: renamed from: getCropRect, reason: from getter */
    public final RectF getF14037H2() {
        return this.f14037H2;
    }

    public final Rect getLeftBottomHandlerBoundRect() {
        return this.leftBottomHandlerBoundRect;
    }

    public final Rect getLeftTopHandlerBoundRect() {
        return this.leftTopHandlerBoundRect;
    }

    public final Rect getMoveHandlerBoundRect() {
        return this.moveHandlerBoundRect;
    }

    public final Function2 getPointerIconResolver() {
        return this.pointerIconResolver;
    }

    public final Rect getRecordCloseContainerBoundRect() {
        return this.recordCloseContainerBoundRect;
    }

    public final Rect getRightBottomHandlerBoundRect() {
        return this.rightBottomHandlerBoundRect;
    }

    public final Rect getRightTopHandlerBoundRect() {
        return this.rightTopHandlerBoundRect;
    }

    public final Rect getTimerTextBoundRect() {
        return this.timerTextBoundRect;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        AbstractC6405j.m14278f(canvas, "canvas");
        super.onDraw(canvas);
        RectF rectF = this.f14037H2;
        RectF rectF2 = new RectF(rectF.left, rectF.top, rectF.right, rectF.bottom);
        int color = getContext().getColor(R.color.partial_record_dim_background_color);
        Path path = new Path();
        path.reset();
        path.addRect(rectF2, Path.Direction.CW);
        int iSave = canvas.save();
        try {
            canvas.clipOutPath(path);
            canvas.drawColor(color);
            canvas.clipRect(new Rect(0, 0, canvas.getWidth(), canvas.getHeight()));
            canvas.restoreToCount(iSave);
            Paint paint = this.f14031C2;
            if (paint == null) {
                AbstractC6405j.m14283k("lineWhitePaint");
                throw null;
            }
            canvas.drawRect(rectF, paint);
            float dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.crop_view_boundary_white_stroke_size);
            RectF rectF3 = new RectF();
            rectF3.set(rectF);
            rectF3.inset(dimensionPixelSize, dimensionPixelSize);
            Paint paint2 = this.f14032D2;
            if (paint2 == null) {
                AbstractC6405j.m14283k("lineBlackPaint");
                throw null;
            }
            canvas.drawRect(rectF3, paint2);
            int dimensionPixelSize2 = getContext().getResources().getDimensionPixelSize(R.dimen.crop_handler_inset);
            int dimensionPixelSize3 = getContext().getResources().getDimensionPixelSize(R.dimen.crop_handler_size);
            float f11 = dimensionPixelSize2;
            float f12 = rectF.left - f11;
            float f13 = rectF.top - f11;
            RectF rectF4 = this.f14038I2;
            float fMax = Math.max(f12, rectF4.left);
            float fMax2 = Math.max(f13, rectF4.top);
            int i11 = dimensionPixelSize2 * 2;
            float fMin = Math.min((((int) rectF.width()) + i11) - (fMax - f12), rectF4.right - fMax);
            float fMin2 = Math.min((((int) rectF.height()) + i11) - (fMax2 - f13), rectF4.bottom - fMax2);
            ImageView imageView = this.f14045a;
            imageView.setX(fMax);
            imageView.setY(fMax2);
            float f14 = dimensionPixelSize3;
            float f15 = (fMin + fMax) - f14;
            ImageView imageView2 = this.f14046b;
            imageView2.setX(f15);
            imageView2.setY(fMax2);
            ImageView imageView3 = this.f14047c;
            imageView3.setX(fMax);
            float f16 = (fMax2 + fMin2) - f14;
            imageView3.setY(f16);
            ImageView imageView4 = this.f14048d;
            imageView4.setX(f15);
            imageView4.setY(f16);
            int dimensionPixelSize4 = getResources().getDimensionPixelSize(R.dimen.partial_record_min_crop_size) / 2;
            int i12 = (int) rectF.left;
            int i13 = (int) rectF.top;
            this.leftTopHandlerBoundRect.set(i12 - dimensionPixelSize4, i13 - dimensionPixelSize4, i12 + dimensionPixelSize4, i13 + dimensionPixelSize4);
            int i14 = (int) rectF.right;
            int i15 = (int) rectF.top;
            this.rightTopHandlerBoundRect.set(i14 - dimensionPixelSize4, i15 - dimensionPixelSize4, i14 + dimensionPixelSize4, i15 + dimensionPixelSize4);
            int i16 = (int) rectF.left;
            int i17 = (int) rectF.bottom;
            this.leftBottomHandlerBoundRect.set(i16 - dimensionPixelSize4, i17 - dimensionPixelSize4, i16 + dimensionPixelSize4, i17 + dimensionPixelSize4);
            int i18 = (int) rectF.right;
            int i19 = (int) rectF.bottom;
            this.rightBottomHandlerBoundRect.set(i18 - dimensionPixelSize4, i19 - dimensionPixelSize4, i18 + dimensionPixelSize4, i19 + dimensionPixelSize4);
            float dimension = getResources().getDimension(R.dimen.partial_move_handler_view_margin_top);
            FrameLayout frameLayout = this.f14050f;
            float measuredWidth = frameLayout.getMeasuredWidth() / 2.0f;
            float fCenterX = rectF.centerX() - measuredWidth;
            float f17 = (rectF.top - measuredWidth) + dimension;
            frameLayout.setX(fCenterX);
            frameLayout.setY(f17);
            int i21 = (int) fCenterX;
            int i22 = (int) f17;
            this.moveHandlerBoundRect.set(i21, i22, frameLayout.getMeasuredWidth() + i21, frameLayout.getMeasuredHeight() + i22);
            float fCenterX2 = rectF.centerX();
            LinearLayout linearLayout = this.f14044V1;
            if (linearLayout == null) {
                AbstractC6405j.m14283k("recordCloseContainer");
                throw null;
            }
            float measuredWidth2 = fCenterX2 - (linearLayout.getMeasuredWidth() / 2);
            float dimensionPixelSize5 = rectF.bottom + getContext().getResources().getDimensionPixelSize(R.dimen.partial_toolbar_boundary_gap);
            float f18 = rectF4.left;
            if (measuredWidth2 < f18) {
                measuredWidth2 = f18;
            } else {
                LinearLayout linearLayout2 = this.f14044V1;
                if (linearLayout2 == null) {
                    AbstractC6405j.m14283k("recordCloseContainer");
                    throw null;
                }
                float measuredWidth3 = linearLayout2.getMeasuredWidth() + measuredWidth2;
                float f19 = rectF4.right;
                if (measuredWidth3 > f19) {
                    LinearLayout linearLayout3 = this.f14044V1;
                    if (linearLayout3 == null) {
                        AbstractC6405j.m14283k("recordCloseContainer");
                        throw null;
                    }
                    measuredWidth2 = f19 - linearLayout3.getMeasuredWidth();
                }
            }
            LinearLayout linearLayout4 = this.f14044V1;
            if (linearLayout4 == null) {
                AbstractC6405j.m14283k("recordCloseContainer");
                throw null;
            }
            if (linearLayout4.getMeasuredHeight() + dimensionPixelSize5 > rectF4.bottom) {
                float dimensionPixelSize6 = rectF.top - getContext().getResources().getDimensionPixelSize(R.dimen.partial_toolbar_boundary_gap);
                LinearLayout linearLayout5 = this.f14044V1;
                if (linearLayout5 == null) {
                    AbstractC6405j.m14283k("recordCloseContainer");
                    throw null;
                }
                dimensionPixelSize5 = dimensionPixelSize6 - linearLayout5.getMeasuredHeight();
            }
            float f21 = rectF4.top;
            int i23 = this.f14058o2;
            if (dimensionPixelSize5 < f21 + i23) {
                dimensionPixelSize5 = rectF.top + Math.max(getContext().getResources().getDimensionPixelSize(R.dimen.partial_toolbar_boundary_gap), i23);
            }
            LinearLayout linearLayout6 = this.f14044V1;
            if (linearLayout6 == null) {
                AbstractC6405j.m14283k("recordCloseContainer");
                throw null;
            }
            linearLayout6.setX(measuredWidth2);
            LinearLayout linearLayout7 = this.f14044V1;
            if (linearLayout7 == null) {
                AbstractC6405j.m14283k("recordCloseContainer");
                throw null;
            }
            linearLayout7.setY(dimensionPixelSize5);
            int i24 = (int) measuredWidth2;
            int i25 = (int) dimensionPixelSize5;
            LinearLayout linearLayout8 = this.f14044V1;
            if (linearLayout8 == null) {
                AbstractC6405j.m14283k("recordCloseContainer");
                throw null;
            }
            int measuredWidth4 = linearLayout8.getMeasuredWidth() + i24;
            LinearLayout linearLayout9 = this.f14044V1;
            if (linearLayout9 == null) {
                AbstractC6405j.m14283k("recordCloseContainer");
                throw null;
            }
            this.recordCloseContainerBoundRect.set(i24, i25, measuredWidth4, linearLayout9.getMeasuredHeight() + i25);
            float fCenterX3 = rectF.centerX();
            LinearLayout linearLayout10 = this.f14036H;
            float measuredWidth5 = fCenterX3 - (linearLayout10.getMeasuredWidth() / 2);
            float measuredHeight = (rectF.bottom - linearLayout10.getMeasuredHeight()) - getContext().getResources().getDimensionPixelSize(R.dimen.partial_recording_timer_bottom_margin);
            linearLayout10.setX(measuredWidth5);
            linearLayout10.setY(measuredHeight);
            int i26 = (int) measuredWidth5;
            int i27 = (int) measuredHeight;
            this.timerTextBoundRect.set(i26, i27, linearLayout10.getMeasuredWidth() + i26, linearLayout10.getMeasuredHeight() + i27);
            PartialAspectRatioTextController partialAspectRatioTextController = this.f14033E2;
            if (partialAspectRatioTextController != null) {
                Rect rectM19436b = AbstractC10177l0.m19436b(rectF);
                Rect rect = new Rect();
                rectF4.roundOut(rect);
                partialAspectRatioTextController.m6220j(rectM19436b, rect);
            }
        } catch (Throwable th2) {
            canvas.restoreToCount(iSave);
            throw th2;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent event, int i11) {
        PointerIcon pointerIcon;
        AbstractC6405j.m14278f(event, "event");
        Function2 function2 = this.pointerIconResolver;
        return (function2 == null || (pointerIcon = (PointerIcon) function2.invoke(event, Integer.valueOf(i11))) == null) ? super.onResolvePointerIcon(event, i11) : pointerIcon;
    }

    public final void setAspectRatioTextController(PartialAspectRatioTextController controller) {
        this.f14033E2 = controller;
    }

    public final void setCropRect(RectF rect) {
        AbstractC6405j.m14278f(rect, "rect");
        RectF rectF = new RectF();
        rectF.setIntersect(rect, this.f14038I2);
        if (rectF.width() >= this.f14056m2 && rectF.height() >= this.f14057n2) {
            this.f14037H2.set(rectF);
        }
        Handler handler = this.f14040K2;
        RunnableC7272e runnableC7272e = this.f14039J2;
        handler.removeCallbacks(runnableC7272e);
        handler.post(runnableC7272e);
    }

    public final void setLimitRect(RectF rect) {
        AbstractC6405j.m14278f(rect, "rect");
        this.f14038I2.set(rect);
        setCropRect(this.f14037H2);
    }

    public final void setMagnifierController(MagnifierViewController controller) {
        this.f14034F2 = controller;
        if (controller != null) {
            addView(controller.f13216a, -1, -1);
            controller.mo6524e();
        }
    }

    public final void setPauseRunnable(Function0 function) {
        AbstractC6405j.m14278f(function, "function");
        ImageView imageView = this.f14055l2;
        if (imageView != null) {
            imageView.setOnClickListener(new ViewOnClickListenerC7553b(2, function));
        } else {
            AbstractC6405j.m14283k("pauseButton");
            throw null;
        }
    }

    public final void setPointerIconResolver(Function2 function2) {
        this.pointerIconResolver = function2;
    }

    public final void setRecordingIndicatorAlpha(float alpha) {
        this.f14041L.setAlpha(alpha);
    }

    public final void setStartRunnable(Function0 function) {
        AbstractC6405j.m14278f(function, "function");
        FrameLayout frameLayout = this.f14052i2;
        if (frameLayout != null) {
            frameLayout.setOnClickListener(new ViewOnClickListenerC7553b(3, function));
        } else {
            AbstractC6405j.m14283k("startCountdownButton");
            throw null;
        }
    }

    public final void setStopRunnable(Function0 function) {
        AbstractC6405j.m14278f(function, "function");
        FrameLayout frameLayout = this.f14051h2;
        if (frameLayout == null) {
            AbstractC6405j.m14283k("closeButton");
            throw null;
        }
        frameLayout.setOnClickListener(new ViewOnClickListenerC7553b(0, function));
        ImageView imageView = this.f14054k2;
        if (imageView != null) {
            imageView.setOnClickListener(new ViewOnClickListenerC7553b(1, function));
        } else {
            AbstractC6405j.m14283k("stopButton");
            throw null;
        }
    }
}
