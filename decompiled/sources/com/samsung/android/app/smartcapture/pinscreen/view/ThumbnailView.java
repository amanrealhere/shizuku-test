package com.samsung.android.app.smartcapture.pinscreen.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.C0436e0;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.device.HapticFeedbackUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.pinscreen.controller.FloatingMenuController;
import com.samsung.android.app.smartcapture.pinscreen.controller.FloatingWindow;
import com.samsung.android.app.smartcapture.pinscreen.controller.FloatingWindow$onFloatingViewTouchListener$1;
import com.samsung.android.app.smartcapture.pinscreen.controller.PinUiController$getOnFloatingWindowTouchListener$1;
import com.samsung.android.app.smartcapture.pinscreen.controller.PinWindowTouchHandler;
import com.samsung.android.app.smartcapture.pinscreen.controller.PinWindowTouchHandler$mHandler$1;
import com.samsung.android.app.smartcapture.pinscreen.controller.ResizeModeController;
import com.samsung.android.app.smartcapture.pinscreen.controller.TrashBoxHelper;
import com.samsung.android.app.smartcapture.pinscreen.controller.text.TextExtractionHelper;
import com.samsung.android.app.smartcapture.pinscreen.model.FloatingWindowData;
import com.samsung.android.app.smartcapture.pinscreen.model.PinWindowResizeMode;
import com.samsung.android.app.smartcapture.pinscreen.p062vi.PinUiAnimator;
import com.samsung.android.app.smartcapture.pinscreen.util.OnFloatingViewTouchListener;
import com.samsung.android.app.smartcapture.pinscreen.util.PinLogger;
import com.samsung.android.app.smartcapture.pinscreen.util.PinLoggerImpl;
import com.samsung.android.app.smartcapture.pinscreen.util.PinScreenSamsungAnalyticsUtil;
import com.samsung.android.app.smartcapture.pinscreen.util.PinScreenUtils;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import com.samsung.android.view.animation.SineOut60;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001BJ\u0017\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0015\u001a\u00020\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010!\u001a\u00020\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0010\u001a\u0004\b\u001f\u0010\u0012\"\u0004\b \u0010\u0014R\"\u0010)\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010-\u001a\u00020*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R$\u00107\u001a\u0002012\u0006\u00102\u001a\u0002018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u0011\u0010;\u001a\u0002088F¢\u0006\u0006\u001a\u0004\b9\u0010:R\u0011\u0010=\u001a\u0002088F¢\u0006\u0006\u001a\u0004\b<\u0010:R\u0011\u0010A\u001a\u00020>8F¢\u0006\u0006\u001a\u0004\b?\u0010@¨\u0006C"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/view/ThumbnailView;", "Landroid/widget/FrameLayout;", "Landroid/graphics/drawable/Drawable;", "capturedImage", "", "setImageBitmap", "(Landroid/graphics/drawable/Drawable;)V", "Lcom/samsung/android/app/smartcapture/pinscreen/util/OnFloatingViewTouchListener;", "l", "setFloatingViewOnTouchListener", "(Lcom/samsung/android/app/smartcapture/pinscreen/util/OnFloatingViewTouchListener;)V", "", WiggleAnimationConfig.KEY_COLORINT, "setWindowColor", "(I)V", "b", "Landroid/widget/FrameLayout;", "getThumbFrameView", "()Landroid/widget/FrameLayout;", "setThumbFrameView", "(Landroid/widget/FrameLayout;)V", "thumbFrameView", "Landroid/widget/ImageView;", "c", "Landroid/widget/ImageView;", "getThumbImageView", "()Landroid/widget/ImageView;", "setThumbImageView", "(Landroid/widget/ImageView;)V", "thumbImageView", "d", "getThumbImageContainerView", "setThumbImageContainerView", "thumbImageContainerView", "Landroid/view/ViewGroup;", "e", "Landroid/view/ViewGroup;", "getThumbGifView", "()Landroid/view/ViewGroup;", "setThumbGifView", "(Landroid/view/ViewGroup;)V", "thumbGifView", "", "s", "Z", "isTouchedOnHoverPreview", "()Z", "setTouchedOnHoverPreview", "(Z)V", "Landroid/graphics/Point;", "point", "getFramePosition", "()Landroid/graphics/Point;", "setFramePosition", "(Landroid/graphics/Point;)V", "framePosition", "Landroid/graphics/Rect;", "getFrameRect", "()Landroid/graphics/Rect;", "frameRect", "getThumbnailContainerRect", "thumbnailContainerRect", "Landroid/graphics/RectF;", "getThumbnailContainerRectF", "()Landroid/graphics/RectF;", "thumbnailContainerRectF", "Companion", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ThumbnailView extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public final PinLoggerImpl f13855a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public FrameLayout thumbFrameView;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public ImageView thumbImageView;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public FrameLayout thumbImageContainerView;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public ViewGroup thumbGifView;

    /* JADX INFO: renamed from: f */
    public OnFloatingViewTouchListener f13860f;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public boolean isTouchedOnHoverPreview;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/pinscreen/view/ThumbnailView$Companion;", "", "<init>", "()V", "TAG", "", "pinscreen_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThumbnailView(Context context) {
        super(context, null);
        AbstractC6405j.m14278f(context, "context");
        PinLogger.f13827a.getClass();
        PinLoggerImpl pinLoggerImplM6994a = PinLogger.Companion.m6994a("ThumbnailView");
        this.f13855a = pinLoggerImplM6994a;
        pinLoggerImplM6994a.m6514d("init thumbnail view", new Object[0]);
        View viewInflate = LayoutInflater.from(context).inflate(Rune.f13098y0 ? R.layout.thumbnail_view_layout_new : R.layout.thumbnail_view_layout, (ViewGroup) null, true);
        addView(viewInflate, -1, -1);
        View viewFindViewById = viewInflate.findViewById(R.id.pin_ui_floating_frame_view);
        AbstractC6405j.m14277e(viewFindViewById, "findViewById(...)");
        this.thumbFrameView = (FrameLayout) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.pin_ui_floating_image);
        AbstractC6405j.m14277e(viewFindViewById2, "findViewById(...)");
        this.thumbImageView = (ImageView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.pin_ui_floating_image_container);
        AbstractC6405j.m14277e(viewFindViewById3, "findViewById(...)");
        this.thumbImageContainerView = (FrameLayout) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.pin_ui_floating_gif);
        AbstractC6405j.m14277e(viewFindViewById4, "findViewById(...)");
        this.thumbGifView = (ViewGroup) viewFindViewById4;
        this.thumbFrameView.setLayerType(2, null);
        this.thumbImageContainerView.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.samsung.android.app.smartcapture.pinscreen.view.ThumbnailView.2
            @Override // android.view.View.AccessibilityDelegate
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
                AbstractC6405j.m14278f(host, "host");
                AbstractC6405j.m14278f(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setClickable(true);
                ThumbnailView thumbnailView = ThumbnailView.this;
                String string = thumbnailView.getResources().getString(R.string.show_options);
                AbstractC6405j.m14277e(string, "getString(...)");
                info.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, string));
                String string2 = thumbnailView.getResources().getString(R.string.move);
                AbstractC6405j.m14277e(string2, "getString(...)");
                info.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, string2));
                info.setStateDescription(thumbnailView.getResources().getString(R.string.selected));
            }
        });
        this.isTouchedOnHoverPreview = false;
    }

    /* JADX INFO: renamed from: a */
    public final void m7004a(int i11, int i12) {
        this.f13855a.mo6511c(AbstractC6317a.m14163g(i11, i12, "resizeFrame width: ", " height: "), new Object[0]);
        ViewGroup.LayoutParams layoutParams = this.thumbFrameView.getLayoutParams();
        AbstractC6405j.m14276d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.width = i11;
        layoutParams2.height = i12;
        this.thumbFrameView.setLayoutParams(layoutParams2);
    }

    public final Point getFramePosition() {
        Point point = new Point();
        point.x = (int) this.thumbFrameView.getX();
        point.y = (int) this.thumbFrameView.getY();
        return point;
    }

    public final Rect getFrameRect() {
        this.f13855a.mo6511c(AbstractC6317a.m14163g(this.thumbFrameView.getWidth(), this.thumbFrameView.getHeight(), "frameRect width: ", " height: "), new Object[0]);
        return new Rect((int) this.thumbFrameView.getX(), (int) this.thumbFrameView.getY(), this.thumbFrameView.getWidth() + ((int) this.thumbFrameView.getX()), this.thumbFrameView.getHeight() + ((int) this.thumbFrameView.getY()));
    }

    public final FrameLayout getThumbFrameView() {
        return this.thumbFrameView;
    }

    public final ViewGroup getThumbGifView() {
        return this.thumbGifView;
    }

    public final FrameLayout getThumbImageContainerView() {
        return this.thumbImageContainerView;
    }

    public final ImageView getThumbImageView() {
        return this.thumbImageView;
    }

    public final Rect getThumbnailContainerRect() {
        return new Rect(this.thumbImageContainerView.getLeft() + ((int) this.thumbFrameView.getX()), this.thumbImageContainerView.getTop() + ((int) this.thumbFrameView.getY()), this.thumbImageContainerView.getRight() + ((int) this.thumbFrameView.getX()), this.thumbImageContainerView.getBottom() + ((int) this.thumbFrameView.getY()));
    }

    public final RectF getThumbnailContainerRectF() {
        return new RectF(this.thumbFrameView.getX() + this.thumbImageContainerView.getLeft(), this.thumbFrameView.getY() + this.thumbImageContainerView.getTop(), this.thumbFrameView.getX() + this.thumbImageContainerView.getRight(), this.thumbFrameView.getY() + this.thumbImageContainerView.getBottom());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x0208  */
    /* JADX WARN: Code duplicated, block: B:101:0x022d  */
    /* JADX WARN: Code duplicated, block: B:104:0x0272  */
    /* JADX WARN: Code duplicated, block: B:105:0x0279  */
    /* JADX WARN: Code duplicated, block: B:107:0x027e  */
    /* JADX WARN: Code duplicated, block: B:109:0x0283  */
    /* JADX WARN: Code duplicated, block: B:118:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:119:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:122:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:124:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:126:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:127:0x0304  */
    /* JADX WARN: Code duplicated, block: B:129:0x0308  */
    /* JADX WARN: Code duplicated, block: B:130:0x0314  */
    /* JADX WARN: Code duplicated, block: B:134:0x0340  */
    /* JADX WARN: Code duplicated, block: B:136:0x0344  */
    /* JADX WARN: Code duplicated, block: B:137:0x034a  */
    /* JADX WARN: Code duplicated, block: B:139:0x0354  */
    /* JADX WARN: Code duplicated, block: B:141:0x0358  */
    /* JADX WARN: Code duplicated, block: B:142:0x0361  */
    /* JADX WARN: Code duplicated, block: B:144:0x0370  */
    /* JADX WARN: Code duplicated, block: B:146:0x037c  */
    /* JADX WARN: Code duplicated, block: B:147:0x0390  */
    /* JADX WARN: Code duplicated, block: B:149:0x0394  */
    /* JADX WARN: Code duplicated, block: B:150:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:154:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:156:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:158:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:159:0x03de  */
    /* JADX WARN: Code duplicated, block: B:161:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:162:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:164:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:166:0x0405  */
    /* JADX WARN: Code duplicated, block: B:167:0x0419  */
    /* JADX WARN: Code duplicated, block: B:169:0x041d  */
    /* JADX WARN: Code duplicated, block: B:170:0x0429  */
    /* JADX WARN: Code duplicated, block: B:174:0x044f  */
    /* JADX WARN: Code duplicated, block: B:176:0x0453  */
    /* JADX WARN: Code duplicated, block: B:178:0x0457  */
    /* JADX WARN: Code duplicated, block: B:179:0x0460  */
    /* JADX WARN: Code duplicated, block: B:181:0x0464  */
    /* JADX WARN: Code duplicated, block: B:182:0x046b  */
    /* JADX WARN: Code duplicated, block: B:184:0x047b  */
    /* JADX WARN: Code duplicated, block: B:186:0x0487  */
    /* JADX WARN: Code duplicated, block: B:187:0x049b  */
    /* JADX WARN: Code duplicated, block: B:189:0x049f  */
    /* JADX WARN: Code duplicated, block: B:190:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:194:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:196:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:197:0x04da  */
    /* JADX WARN: Code duplicated, block: B:199:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:201:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:202:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:204:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:205:0x0502  */
    /* JADX WARN: Code duplicated, block: B:207:0x0506  */
    /* JADX WARN: Code duplicated, block: B:209:0x050f  */
    /* JADX WARN: Code duplicated, block: B:211:0x0513  */
    /* JADX WARN: Code duplicated, block: B:219:0x053c  */
    /* JADX WARN: Code duplicated, block: B:222:0x0545  */
    /* JADX WARN: Code duplicated, block: B:225:0x054c  */
    /* JADX WARN: Code duplicated, block: B:228:0x0577  */
    /* JADX WARN: Code duplicated, block: B:230:0x0582  */
    /* JADX WARN: Code duplicated, block: B:232:0x0592  */
    /* JADX WARN: Code duplicated, block: B:240:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:241:0x05c1  */
    /* JADX WARN: Code duplicated, block: B:243:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:245:0x05cb  */
    /* JADX WARN: Code duplicated, block: B:247:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:250:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:252:0x060d  */
    /* JADX WARN: Code duplicated, block: B:254:0x0622  */
    /* JADX WARN: Code duplicated, block: B:255:0x0625  */
    /* JADX WARN: Code duplicated, block: B:256:0x0628  */
    /* JADX WARN: Code duplicated, block: B:258:0x063d  */
    /* JADX WARN: Code duplicated, block: B:259:0x0640  */
    /* JADX WARN: Code duplicated, block: B:261:0x064b  */
    /* JADX WARN: Code duplicated, block: B:264:0x065b  */
    /* JADX WARN: Code duplicated, block: B:266:0x068e  */
    /* JADX WARN: Code duplicated, block: B:268:0x06ca  */
    /* JADX WARN: Code duplicated, block: B:280:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:285:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:42:0x0104  */
    /* JADX WARN: Code duplicated, block: B:44:0x0107  */
    /* JADX WARN: Code duplicated, block: B:46:0x010a A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x010e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0131  */
    /* JADX WARN: Code duplicated, block: B:59:0x0134  */
    /* JADX WARN: Code duplicated, block: B:70:0x0173  */
    /* JADX WARN: Code duplicated, block: B:72:0x0193  */
    /* JADX WARN: Code duplicated, block: B:74:0x0199  */
    /* JADX WARN: Code duplicated, block: B:75:0x019b  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:82:0x01af  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:85:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:88:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:89:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:91:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:94:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:96:0x01db  */
    /* JADX WARN: Code duplicated, block: B:98:0x01e9  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        Context context;
        boolean z9;
        int i11;
        boolean z11;
        boolean z12;
        int action;
        Bitmap bitmap;
        int rawX;
        int i12;
        Context context2;
        boolean z13;
        Point pointM6332p;
        String str;
        int i13;
        int rawY;
        Rect rect;
        boolean zContains;
        TrashBoxLayout trashBoxLayout;
        View view;
        PinWindowResizeMode pinWindowResizeMode;
        PinWindowResizeMode pinWindowResizeMode2;
        boolean z14;
        PinLoggerImpl pinLoggerImpl;
        FloatingWindowData floatingWindowData;
        PinWindowResizeMode pinWindowResizeMode3;
        int rawX2;
        int rawY2;
        PointF pointF;
        boolean z15;
        TextExtractionHelper textExtractionHelper;
        int iAbs;
        int i14;
        int i15;
        int i16;
        float f11;
        int i17;
        int iAbs2;
        int i18;
        int i19;
        int i21;
        float f12;
        int i22;
        int iAbs3;
        int i23;
        int i24;
        int i25;
        float f13;
        int i26;
        int iAbs4;
        int i27;
        int i28;
        int i29;
        float f14;
        int i31;
        PinWindowResizeMode pinWindowResizeMode4;
        Rect rect2;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        int rawY3;
        Rect rect3;
        boolean zContains2;
        TrashBoxLayout trashBoxLayout2;
        View view2;
        View view3;
        TextView textView;
        ImageView imageView;
        float f15;
        float f16;
        boolean z16;
        AbstractC6405j.m14278f(event, "event");
        OnFloatingViewTouchListener onFloatingViewTouchListener = this.f13860f;
        if (onFloatingViewTouchListener == null) {
            AbstractC6405j.m14283k("onFloatingViewTouchListener");
            throw null;
        }
        FloatingWindow floatingWindow = ((FloatingWindow$onFloatingViewTouchListener$1) onFloatingViewTouchListener).f13565a;
        floatingWindow.m6950f(true);
        floatingWindow.m6949e().bringToFront();
        floatingWindow.m6949e().invalidate();
        TrashBoxHelper trashBoxHelper = floatingWindow.f13546h;
        TrashBoxLayout trashBoxLayout3 = trashBoxHelper.f13664e;
        if (trashBoxLayout3 == null) {
            AbstractC6405j.m14283k("trashBoxLayout");
            throw null;
        }
        trashBoxLayout3.bringToFront();
        TrashBoxLayout trashBoxLayout4 = trashBoxHelper.f13664e;
        if (trashBoxLayout4 == null) {
            AbstractC6405j.m14283k("trashBoxLayout");
            throw null;
        }
        trashBoxLayout4.invalidate();
        PinUiController$getOnFloatingWindowTouchListener$1 pinUiController$getOnFloatingWindowTouchListener$1 = floatingWindow.f13555q;
        if (pinUiController$getOnFloatingWindowTouchListener$1 == null) {
            AbstractC6405j.m14283k("onFloatingWindowTouchListener");
            throw null;
        }
        PinWindowTouchHandler pinWindowTouchHandler = pinUiController$getOnFloatingWindowTouchListener$1.f13631a.f13619h;
        PinWindowTouchHandler$mHandler$1 pinWindowTouchHandler$mHandler$1 = pinWindowTouchHandler.f13645k;
        Context context3 = pinWindowTouchHandler.f13635a;
        PinLoggerImpl pinLoggerImpl2 = pinWindowTouchHandler.f13641g;
        ResizeModeController resizeModeController = pinWindowTouchHandler.f13640f;
        boolean z17 = pinWindowTouchHandler.f13639e.f13773f;
        FloatingWindowData floatingWindowData2 = pinWindowTouchHandler.f13638d;
        int i39 = floatingWindowData2.f13752d;
        PointF pointF2 = floatingWindowData2.f13753e;
        FloatingWindow floatingWindow2 = pinWindowTouchHandler.f13637c;
        FloatingMenuController floatingMenuController = floatingWindow2.f13553o;
        PinUiAnimator pinUiAnimator = floatingWindow2.f13544f;
        TrashBoxHelper trashBoxHelper2 = floatingWindow2.f13546h;
        if (pinUiAnimator.f13840h) {
            return false;
        }
        float x2 = event.getX();
        float y6 = event.getY();
        RectF thumbnailContainerRectF = floatingWindow2.m6949e().getThumbnailContainerRectF();
        if (event.getAction() == 0) {
            z9 = z17;
            i11 = i39;
            if (!thumbnailContainerRectF.contains(event.getX(), event.getRawY())) {
                if (!z9) {
                    List listM6975b = resizeModeController.m6975b();
                    if (!listM6975b.isEmpty()) {
                        Iterator it = listM6975b.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Iterator it2 = it;
                                context = context3;
                                if (!((Rect) it.next()).contains((int) event.getX(), (int) event.getRawY())) {
                                    it = it2;
                                    context3 = context;
                                }
                            }
                        }
                    }
                }
                context = context3;
                z11 = true;
                if (z11) {
                    StringBuilder sbM172x = AbstractC0073a.m172x("touchX = ", " touchY = ", " thumbnailRect = ", x2, y6);
                    sbM172x.append(thumbnailContainerRectF);
                    z12 = false;
                    pinLoggerImpl2.mo6511c(sbM172x.toString(), new Object[0]);
                } else {
                    z12 = false;
                }
                if (z11) {
                    return z12;
                }
                pinWindowTouchHandler.f13642h.onTouchEvent(event);
                action = event.getAction();
                if (action != 0) {
                    floatingWindowData2.f13754f = System.currentTimeMillis();
                    floatingWindowData2.f13755g = new Point((int) event.getRawX(), (int) event.getRawY());
                    floatingWindowData2.f13756h = new PointF(event.getRawX(), event.getRawY());
                    floatingWindowData2.f13758j = PinWindowResizeMode.TAP;
                    floatingWindowData2.f13760l = true;
                    floatingWindowData2.f13764p = new Point(floatingWindowData2.f13763o);
                    if (floatingWindowData2.m6986a()) {
                        Message message = new Message();
                        message.what = 1003;
                        pinWindowTouchHandler$mHandler$1.sendMessageDelayed(message, 200L);
                    }
                    floatingWindowData2.f13764p = new Point(floatingWindowData2.f13763o);
                    return true;
                }
                if (action != 1) {
                    if (action != 2) {
                        if (!pinWindowTouchHandler.f13643i && System.currentTimeMillis() - floatingWindowData2.f13754f > 100) {
                            pinWindowTouchHandler.f13643i = true;
                        }
                        pinWindowResizeMode = floatingWindowData2.f13758j;
                        pinWindowResizeMode2 = PinWindowResizeMode.TAP;
                        if (pinWindowResizeMode != pinWindowResizeMode2 || pinWindowResizeMode == PinWindowResizeMode.MOVE) {
                            z14 = false;
                        } else {
                            z14 = true;
                        }
                        if (!z14) {
                            floatingWindow2.m6949e().getThumbnailContainerRect();
                        }
                        resizeModeController.m6974a(event, false);
                        pinLoggerImpl = resizeModeController.f13652d;
                        floatingWindowData = resizeModeController.f13651c;
                        pinWindowResizeMode3 = floatingWindowData2.f13758j;
                        if (pinWindowResizeMode3 != pinWindowResizeMode2 && pinWindowResizeMode3 != PinWindowResizeMode.MOVE && !floatingWindowData2.f13759k && !z9) {
                            floatingWindowData2.f13759k = true;
                            floatingWindow2.m6949e().getThumbImageContainerView().setBackground(context.getResources().getDrawable(R.drawable.resize_pin_selected_border_drawable, null));
                        }
                        if (!floatingWindow2.m6949e().isTouchedOnHoverPreview) {
                            rawX2 = (int) ((event.getRawX() - floatingWindowData2.f13755g.x) + pointF2.x);
                            rawY2 = (int) ((event.getRawY() - floatingWindowData2.f13755g.y) + pointF2.y);
                            if (!floatingWindowData2.f13765q) {
                                if (floatingWindowData2.f13758j == PinWindowResizeMode.MOVE) {
                                    z16 = true;
                                } else {
                                    z16 = false;
                                }
                                floatingWindowData2.f13765q = z16;
                            }
                            if (floatingWindowData2.m6986a()) {
                                rect2 = floatingWindowData2.f13749a;
                                i32 = floatingWindowData2.f13751c;
                                i33 = rect2.left;
                                i34 = rect2.right;
                                if (rawX2 > i33) {
                                    if (rawX2 + i32 >= i34) {
                                        i33 = i34 - i32;
                                    } else {
                                        i33 = rawX2;
                                    }
                                }
                                i35 = floatingWindowData2.f13750b;
                                if (rawY2 <= i35) {
                                    rawY2 = i35;
                                } else {
                                    i36 = rawY2 + i32;
                                    i37 = rect2.bottom;
                                    if (i36 >= i37) {
                                        rawY2 = i37 - i32;
                                    }
                                }
                                floatingWindow2.m6952h(i33, rawY2);
                                i38 = rawX2 + i11;
                                rawY3 = (int) event.getRawY();
                                rect3 = trashBoxHelper2.f13665f;
                                if (rect3 != null) {
                                    AbstractC6405j.m14283k("trashBoxPosition");
                                    throw null;
                                }
                                zContains2 = rect3.contains(i38, rawY3);
                                if (trashBoxHelper2.f13666g != zContains2) {
                                    trashBoxHelper2.f13663d.m6514d("TrashBox - update", new Object[0]);
                                    trashBoxLayout2 = trashBoxHelper2.f13664e;
                                    if (trashBoxLayout2 != null) {
                                        AbstractC6405j.m14283k("trashBoxLayout");
                                        throw null;
                                    }
                                    view2 = trashBoxLayout2.f13864a;
                                    SineOut60 sineOut60 = new SineOut60();
                                    view3 = trashBoxLayout2.f13865b;
                                    textView = (TextView) view3.findViewById(R.id.trash_box_text);
                                    imageView = (ImageView) view3.findViewById(R.id.remove_icon);
                                    f15 = 1.0f;
                                    if (zContains2) {
                                        int color = trashBoxLayout2.getContext().getColor(R.color.remove_icon_text_focused_color);
                                        textView.setTextColor(color);
                                        imageView.setColorFilter(color);
                                        view3.setBackgroundResource(R.drawable.trashbox_background_focus);
                                        view2.setAlpha(1.0f);
                                        view2.setVisibility(0);
                                        f15 = 1.15f;
                                        f16 = 0.8f;
                                    } else {
                                        int color2 = trashBoxLayout2.getContext().getColor(R.color.remove_text_color);
                                        textView.setTextColor(color2);
                                        imageView.setColorFilter(color2);
                                        view3.setBackgroundResource(R.drawable.remove_background_normal);
                                        f16 = 1.0f;
                                    }
                                    view2.animate().cancel();
                                    view2.animate().scaleX(f15).scaleY(f15).alpha(f16).setInterpolator(sineOut60).setDuration(200).withLayer().start();
                                    trashBoxHelper2.f13666g = zContains2;
                                    if (zContains2) {
                                        HapticFeedbackUtils.m6371b(trashBoxHelper2.f13660a);
                                    }
                                }
                            } else {
                                if (!z9 && (pinWindowResizeMode4 = floatingWindowData2.f13758j) != pinWindowResizeMode2 && pinWindowResizeMode4 != PinWindowResizeMode.MOVE) {
                                    return true;
                                }
                                FloatingWindow floatingWindow3 = resizeModeController.f13650b;
                                float rawX3 = event.getRawX();
                                PointF pointF3 = floatingWindowData.f13756h;
                                pointF = floatingWindowData.f13753e;
                                resizeModeController.f13653e = (int) (rawX3 - pointF3.x);
                                resizeModeController.f13654f = (int) (event.getRawY() - floatingWindowData.f13756h.y);
                                if (Math.abs(resizeModeController.f13653e) < Math.abs(resizeModeController.f13654f)) {
                                    z15 = true;
                                } else {
                                    z15 = false;
                                }
                                resizeModeController.f13655g = z15;
                                resizeModeController.f13656h = floatingWindow3.m6946b();
                                resizeModeController.f13657i = floatingWindow3.m6946b() - floatingWindowData.f13763o.x;
                                switch (PinWindowTouchHandler.WhenMappings.f13647a[floatingWindowData2.f13758j.ordinal()]) {
                                    case 1:
                                        if (floatingWindowData2.f13758j != pinWindowResizeMode2) {
                                            floatingWindow2.m6954j();
                                            textExtractionHelper = floatingMenuController.f13529i;
                                            if ((!textExtractionHelper.f13731o || textExtractionHelper.f13732p) && floatingWindowData2.f13758j != PinWindowResizeMode.MOVE) {
                                                floatingMenuController.f13529i.m6982b();
                                                PinScreenUtils.m6996b(context);
                                            }
                                        }
                                        break;
                                    case 2:
                                        floatingWindow2.m6952h(rawX2, rawY2);
                                        if (floatingWindowData2.f13758j != pinWindowResizeMode2) {
                                            floatingWindow2.m6954j();
                                            textExtractionHelper = floatingMenuController.f13529i;
                                            if (!textExtractionHelper.f13731o) {
                                                floatingMenuController.f13529i.m6982b();
                                                PinScreenUtils.m6996b(context);
                                            } else {
                                                floatingMenuController.f13529i.m6982b();
                                                PinScreenUtils.m6996b(context);
                                            }
                                        }
                                        break;
                                    case 3:
                                        pinLoggerImpl.m6514d("handleLeftBottomResizeAction", new Object[0]);
                                        if (resizeModeController.f13655g) {
                                            int i41 = floatingWindowData.f13764p.x - resizeModeController.f13653e;
                                            resizeModeController.f13658j = i41;
                                            Point point = floatingWindowData.f13763o;
                                            resizeModeController.f13659k = (i41 * point.y) / point.x;
                                        } else {
                                            if (resizeModeController.f13653e < 0) {
                                                iAbs = Math.abs(resizeModeController.f13654f) + floatingWindowData.f13764p.y;
                                            } else {
                                                iAbs = floatingWindowData.f13764p.y - Math.abs(resizeModeController.f13654f);
                                            }
                                            resizeModeController.f13659k = iAbs;
                                            Point point2 = floatingWindowData.f13763o;
                                            resizeModeController.f13658j = (iAbs * point2.x) / point2.y;
                                        }
                                        int i42 = floatingWindowData.f13763o.x;
                                        i14 = resizeModeController.f13658j;
                                        i15 = i42 - i14;
                                        resizeModeController.f13653e = i15;
                                        i16 = resizeModeController.f13657i;
                                        if (i16 < 0) {
                                            if (i14 >= resizeModeController.f13656h) {
                                                i17 = (int) (pointF.x + i15);
                                            } else {
                                                f11 = ((i15 / 2.0f) + pointF.x) - (i16 / 2.0f);
                                            }
                                            resizeModeController.m6977d(i14, resizeModeController.f13659k, i17, (int) pointF.y);
                                            if (floatingWindowData2.f13758j != pinWindowResizeMode2) {
                                                floatingWindow2.m6954j();
                                                textExtractionHelper = floatingMenuController.f13529i;
                                                if (!textExtractionHelper.f13731o) {
                                                    floatingMenuController.f13529i.m6982b();
                                                    PinScreenUtils.m6996b(context);
                                                } else {
                                                    floatingMenuController.f13529i.m6982b();
                                                    PinScreenUtils.m6996b(context);
                                                }
                                            }
                                            break;
                                        } else if (i14 >= resizeModeController.f13656h) {
                                            f11 = (i16 / 2.0f) + pointF.x + i15;
                                        } else {
                                            f11 = (i15 / 2.0f) + pointF.x;
                                        }
                                        i17 = (int) f11;
                                        resizeModeController.m6977d(i14, resizeModeController.f13659k, i17, (int) pointF.y);
                                        if (floatingWindowData2.f13758j != pinWindowResizeMode2) {
                                            floatingWindow2.m6954j();
                                            textExtractionHelper = floatingMenuController.f13529i;
                                            if (!textExtractionHelper.f13731o) {
                                                floatingMenuController.f13529i.m6982b();
                                                PinScreenUtils.m6996b(context);
                                            } else {
                                                floatingMenuController.f13529i.m6982b();
                                                PinScreenUtils.m6996b(context);
                                            }
                                        }
                                        break;
                                    case 4:
                                        pinLoggerImpl.m6514d("handleRightBottomResizeAction", new Object[0]);
                                        if (resizeModeController.f13655g) {
                                            int i43 = floatingWindowData.f13764p.x + resizeModeController.f13653e;
                                            resizeModeController.f13658j = i43;
                                            Point point3 = floatingWindowData.f13763o;
                                            resizeModeController.f13659k = (i43 * point3.y) / point3.x;
                                        } else {
                                            if (resizeModeController.f13653e > 0) {
                                                iAbs2 = Math.abs(resizeModeController.f13654f) + floatingWindowData.f13764p.y;
                                            } else {
                                                iAbs2 = floatingWindowData.f13764p.y - Math.abs(resizeModeController.f13654f);
                                            }
                                            resizeModeController.f13659k = iAbs2;
                                            Point point4 = floatingWindowData.f13763o;
                                            resizeModeController.f13658j = (iAbs2 * point4.x) / point4.y;
                                        }
                                        i18 = resizeModeController.f13658j;
                                        i19 = i18 - floatingWindowData.f13763o.x;
                                        resizeModeController.f13653e = i19;
                                        i21 = resizeModeController.f13657i;
                                        if (i21 < 0) {
                                            if (i18 >= resizeModeController.f13656h) {
                                                i22 = (int) ((i21 / 2.0f) + pointF.x);
                                            } else {
                                                f12 = (i19 / 2.0f) + pointF.x;
                                            }
                                            resizeModeController.m6977d(i18, resizeModeController.f13659k, i22, (int) pointF.y);
                                            if (floatingWindowData2.f13758j != pinWindowResizeMode2) {
                                                floatingWindow2.m6954j();
                                                textExtractionHelper = floatingMenuController.f13529i;
                                                if (!textExtractionHelper.f13731o) {
                                                    floatingMenuController.f13529i.m6982b();
                                                    PinScreenUtils.m6996b(context);
                                                } else {
                                                    floatingMenuController.f13529i.m6982b();
                                                    PinScreenUtils.m6996b(context);
                                                }
                                            }
                                            break;
                                        } else if (i18 >= resizeModeController.f13656h) {
                                            f12 = pointF.x;
                                        } else {
                                            f12 = ((i19 / 2.0f) + pointF.x) - (i21 / 2.0f);
                                        }
                                        i22 = (int) f12;
                                        resizeModeController.m6977d(i18, resizeModeController.f13659k, i22, (int) pointF.y);
                                        if (floatingWindowData2.f13758j != pinWindowResizeMode2) {
                                            floatingWindow2.m6954j();
                                            textExtractionHelper = floatingMenuController.f13529i;
                                            if (!textExtractionHelper.f13731o) {
                                                floatingMenuController.f13529i.m6982b();
                                                PinScreenUtils.m6996b(context);
                                            } else {
                                                floatingMenuController.f13529i.m6982b();
                                                PinScreenUtils.m6996b(context);
                                            }
                                        }
                                        break;
                                    case 5:
                                        pinLoggerImpl.m6514d("handleRightTopResizeAction", new Object[0]);
                                        if (resizeModeController.f13655g) {
                                            int i44 = floatingWindowData.f13764p.x + resizeModeController.f13653e;
                                            resizeModeController.f13658j = i44;
                                            Point point5 = floatingWindowData.f13763o;
                                            resizeModeController.f13659k = (i44 * point5.y) / point5.x;
                                        } else {
                                            if (resizeModeController.f13653e > 0) {
                                                iAbs3 = Math.abs(resizeModeController.f13654f) + floatingWindowData.f13764p.y;
                                            } else {
                                                iAbs3 = floatingWindowData.f13764p.y - Math.abs(resizeModeController.f13654f);
                                            }
                                            resizeModeController.f13659k = iAbs3;
                                            Point point6 = floatingWindowData.f13763o;
                                            resizeModeController.f13658j = (iAbs3 * point6.x) / point6.y;
                                        }
                                        i23 = resizeModeController.f13658j;
                                        Point point7 = floatingWindowData.f13763o;
                                        i24 = i23 - point7.x;
                                        resizeModeController.f13653e = i24;
                                        int i45 = point7.y;
                                        int i46 = resizeModeController.f13659k;
                                        int i47 = i45 - i46;
                                        resizeModeController.f13654f = i47;
                                        i25 = resizeModeController.f13657i;
                                        if (i25 < 0) {
                                            if (i23 >= resizeModeController.f13656h) {
                                                i26 = (int) ((i25 / 2.0f) + pointF.x);
                                            } else {
                                                f13 = (i24 / 2.0f) + pointF.x;
                                            }
                                            resizeModeController.m6977d(i23, i46, i26, (int) (pointF.y + i47));
                                            if (floatingWindowData2.f13758j != pinWindowResizeMode2) {
                                                floatingWindow2.m6954j();
                                                textExtractionHelper = floatingMenuController.f13529i;
                                                if (!textExtractionHelper.f13731o) {
                                                    floatingMenuController.f13529i.m6982b();
                                                    PinScreenUtils.m6996b(context);
                                                } else {
                                                    floatingMenuController.f13529i.m6982b();
                                                    PinScreenUtils.m6996b(context);
                                                }
                                            }
                                            break;
                                        } else if (i23 >= resizeModeController.f13656h) {
                                            f13 = pointF.x;
                                        } else {
                                            f13 = ((i24 / 2.0f) + pointF.x) - (i25 / 2.0f);
                                        }
                                        i26 = (int) f13;
                                        resizeModeController.m6977d(i23, i46, i26, (int) (pointF.y + i47));
                                        if (floatingWindowData2.f13758j != pinWindowResizeMode2) {
                                            floatingWindow2.m6954j();
                                            textExtractionHelper = floatingMenuController.f13529i;
                                            if (!textExtractionHelper.f13731o) {
                                                floatingMenuController.f13529i.m6982b();
                                                PinScreenUtils.m6996b(context);
                                            } else {
                                                floatingMenuController.f13529i.m6982b();
                                                PinScreenUtils.m6996b(context);
                                            }
                                        }
                                        break;
                                    case 6:
                                        pinLoggerImpl.m6514d("handleLeftTopResizeAction", new Object[0]);
                                        if (resizeModeController.f13655g) {
                                            int i48 = floatingWindowData.f13764p.x - resizeModeController.f13653e;
                                            resizeModeController.f13658j = i48;
                                            Point point8 = floatingWindowData.f13763o;
                                            resizeModeController.f13659k = (i48 * point8.y) / point8.x;
                                        } else {
                                            if (resizeModeController.f13653e < 0) {
                                                iAbs4 = Math.abs(resizeModeController.f13654f) + floatingWindowData.f13764p.y;
                                            } else {
                                                iAbs4 = floatingWindowData.f13764p.y - Math.abs(resizeModeController.f13654f);
                                            }
                                            resizeModeController.f13659k = iAbs4;
                                            Point point9 = floatingWindowData.f13763o;
                                            resizeModeController.f13658j = (iAbs4 * point9.x) / point9.y;
                                        }
                                        Point point10 = floatingWindowData.f13763o;
                                        int i49 = point10.x;
                                        i27 = resizeModeController.f13658j;
                                        i28 = i49 - i27;
                                        resizeModeController.f13653e = i28;
                                        int i51 = point10.y;
                                        int i52 = resizeModeController.f13659k;
                                        int i53 = i51 - i52;
                                        resizeModeController.f13654f = i53;
                                        i29 = resizeModeController.f13657i;
                                        if (i29 < 0) {
                                            if (i27 >= resizeModeController.f13656h) {
                                                i31 = (int) (pointF.x + i28);
                                            } else {
                                                f14 = ((i28 / 2.0f) + pointF.x) - (i29 / 2.0f);
                                                i31 = (int) f14;
                                            }
                                        } else if (i27 >= resizeModeController.f13656h) {
                                            i31 = (int) ((pointF.x + i28) - (i29 / 2.0f));
                                        } else {
                                            f14 = (i28 / 2.0f) + pointF.x;
                                            i31 = (int) f14;
                                        }
                                        resizeModeController.m6977d(i27, i52, i31, ((int) pointF.y) + i53);
                                        if (floatingWindowData2.f13758j != pinWindowResizeMode2) {
                                            floatingWindow2.m6954j();
                                            textExtractionHelper = floatingMenuController.f13529i;
                                            if (!textExtractionHelper.f13731o) {
                                                floatingMenuController.f13529i.m6982b();
                                                PinScreenUtils.m6996b(context);
                                            } else {
                                                floatingMenuController.f13529i.m6982b();
                                                PinScreenUtils.m6996b(context);
                                            }
                                        }
                                        break;
                                    default:
                                        throw new C0436e0(7);
                                }
                            }
                        }
                        floatingWindowData2.f13756h.x = event.getRawX();
                        floatingWindowData2.f13756h.y = event.getRawY();
                        return true;
                    }
                    if (action != 3) {
                        return true;
                    }
                }
                if (pinWindowTouchHandler$mHandler$1.hasMessages(1001)) {
                    pinWindowTouchHandler$mHandler$1.removeMessages(1001);
                }
                if (pinWindowTouchHandler$mHandler$1.hasMessages(1003)) {
                    pinWindowTouchHandler$mHandler$1.removeMessages(1003);
                }
                bitmap = floatingWindowData2.f13762n;
                if (bitmap != null) {
                    floatingWindowData2.f13763o.x = bitmap.getWidth();
                    Point point11 = floatingWindowData2.f13763o;
                    Bitmap bitmap2 = floatingWindowData2.f13762n;
                    AbstractC6405j.m14275c(bitmap2);
                    point11.y = bitmap2.getHeight();
                }
                rawX = (int) ((event.getRawX() - floatingWindowData2.f13755g.x) + pointF2.x);
                if (floatingWindowData2.m6986a()) {
                    i13 = rawX + i11;
                    rawY = (int) event.getRawY();
                    rect = trashBoxHelper2.f13665f;
                    if (rect != null) {
                        AbstractC6405j.m14283k("trashBoxPosition");
                        throw null;
                    }
                    zContains = rect.contains(i13, rawY);
                    floatingWindow2.m6949e().setTouchedOnHoverPreview(false);
                    trashBoxLayout = trashBoxHelper2.f13664e;
                    if (trashBoxLayout != null) {
                        AbstractC6405j.m14283k("trashBoxLayout");
                        throw null;
                    }
                    view = trashBoxLayout.f13864a;
                    if (view == null && view.getVisibility() == 0) {
                        trashBoxHelper2.m6978a(zContains);
                        if (zContains) {
                            pinLoggerImpl2.m6514d("put trash", new Object[0]);
                            int i54 = PinScreenSamsungAnalyticsUtil.f13829a;
                            SmartCaptureSamsungAnalyticsUtils.m6195a("327", "3273");
                            floatingWindow2.m6949e().setVisibility(8);
                            return true;
                        }
                        i12 = 0;
                    } else {
                        trashBoxHelper2.m6978a(zContains);
                        i12 = 0;
                    }
                } else {
                    i12 = 0;
                    if (floatingWindow2.m6951g()) {
                        pinWindowTouchHandler.f13643i = false;
                        floatingWindow2.m6956l();
                        return true;
                    }
                }
                floatingMenuController.m6942e();
                if (pinWindowTouchHandler.f13643i) {
                    pinLoggerImpl2.m6514d("sendMoveEventWithPositionToSA", new Object[i12]);
                    context2 = context;
                    pointM6332p = DeviceUtils.m6332p(context2, context.getDisplay());
                    floatingWindowData2.m6987b(floatingWindow2.m6948d());
                    if (floatingWindow2.m6949e().getThumbnailContainerRect().centerX() > pointM6332p.x / 2.0f) {
                        if (floatingWindow2.m6949e().getThumbnailContainerRect().centerY() > pointM6332p.y / 2.0f) {
                            str = "rightbottom";
                        } else {
                            str = "righttop";
                        }
                    } else if (floatingWindow2.m6949e().getThumbnailContainerRect().centerY() > pointM6332p.y / 2.0f) {
                        str = "leftbottom";
                    } else {
                        str = "lefttop";
                    }
                    int i55 = PinScreenSamsungAnalyticsUtil.f13829a;
                    SmartCaptureSamsungAnalyticsUtils.m6196b("327", "3272", str);
                    z13 = 0;
                } else {
                    context2 = context;
                    z13 = i12;
                }
                pinWindowTouchHandler.f13643i = z13;
                floatingWindowData2.m6987b(floatingWindow2.m6948d());
                if (floatingWindowData2.f13759k) {
                    return true;
                }
                int dimensionPixelSize = context2.getResources().getDimensionPixelSize(R.dimen.pin_ui_thumbnail_frame_padding);
                floatingWindow2.m6949e().getThumbImageContainerView().setBackground(context2.getResources().getDrawable(R.drawable.smart_select_frame, null));
                floatingWindow2.m6949e().getThumbImageContainerView().setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
                floatingWindowData2.f13759k = false;
                return true;
            }
            context = context3;
        } else {
            context = context3;
            z9 = z17;
            i11 = i39;
        }
        z11 = false;
        if (z11) {
            StringBuilder sbM172x2 = AbstractC0073a.m172x("touchX = ", " touchY = ", " thumbnailRect = ", x2, y6);
            sbM172x2.append(thumbnailContainerRectF);
            z12 = false;
            pinLoggerImpl2.mo6511c(sbM172x2.toString(), new Object[0]);
        } else {
            z12 = false;
        }
        if (z11) {
            return z12;
        }
        pinWindowTouchHandler.f13642h.onTouchEvent(event);
        action = event.getAction();
        if (action != 0) {
            floatingWindowData2.f13754f = System.currentTimeMillis();
            floatingWindowData2.f13755g = new Point((int) event.getRawX(), (int) event.getRawY());
            floatingWindowData2.f13756h = new PointF(event.getRawX(), event.getRawY());
            floatingWindowData2.f13758j = PinWindowResizeMode.TAP;
            floatingWindowData2.f13760l = true;
            floatingWindowData2.f13764p = new Point(floatingWindowData2.f13763o);
            if (floatingWindowData2.m6986a()) {
                Message message2 = new Message();
                message2.what = 1003;
                pinWindowTouchHandler$mHandler$1.sendMessageDelayed(message2, 200L);
            }
            floatingWindowData2.f13764p = new Point(floatingWindowData2.f13763o);
            return true;
        }
        if (action != 1) {
            if (action != 2) {
                if (!pinWindowTouchHandler.f13643i) {
                    pinWindowTouchHandler.f13643i = true;
                }
                pinWindowResizeMode = floatingWindowData2.f13758j;
                pinWindowResizeMode2 = PinWindowResizeMode.TAP;
                if (pinWindowResizeMode != pinWindowResizeMode2) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                if (!z14) {
                    floatingWindow2.m6949e().getThumbnailContainerRect();
                }
                resizeModeController.m6974a(event, false);
                pinLoggerImpl = resizeModeController.f13652d;
                floatingWindowData = resizeModeController.f13651c;
                pinWindowResizeMode3 = floatingWindowData2.f13758j;
                if (pinWindowResizeMode3 != pinWindowResizeMode2) {
                    floatingWindowData2.f13759k = true;
                    floatingWindow2.m6949e().getThumbImageContainerView().setBackground(context.getResources().getDrawable(R.drawable.resize_pin_selected_border_drawable, null));
                }
                if (!floatingWindow2.m6949e().isTouchedOnHoverPreview) {
                    rawX2 = (int) ((event.getRawX() - floatingWindowData2.f13755g.x) + pointF2.x);
                    rawY2 = (int) ((event.getRawY() - floatingWindowData2.f13755g.y) + pointF2.y);
                    if (!floatingWindowData2.f13765q) {
                        if (floatingWindowData2.f13758j == PinWindowResizeMode.MOVE) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        floatingWindowData2.f13765q = z16;
                    }
                    if (floatingWindowData2.m6986a()) {
                        rect2 = floatingWindowData2.f13749a;
                        i32 = floatingWindowData2.f13751c;
                        i33 = rect2.left;
                        i34 = rect2.right;
                        if (rawX2 > i33) {
                            if (rawX2 + i32 >= i34) {
                                i33 = i34 - i32;
                            } else {
                                i33 = rawX2;
                            }
                        }
                        i35 = floatingWindowData2.f13750b;
                        if (rawY2 <= i35) {
                            rawY2 = i35;
                        } else {
                            i36 = rawY2 + i32;
                            i37 = rect2.bottom;
                            if (i36 >= i37) {
                                rawY2 = i37 - i32;
                            }
                        }
                        floatingWindow2.m6952h(i33, rawY2);
                        i38 = rawX2 + i11;
                        rawY3 = (int) event.getRawY();
                        rect3 = trashBoxHelper2.f13665f;
                        if (rect3 != null) {
                            AbstractC6405j.m14283k("trashBoxPosition");
                            throw null;
                        }
                        zContains2 = rect3.contains(i38, rawY3);
                        if (trashBoxHelper2.f13666g != zContains2) {
                            trashBoxHelper2.f13663d.m6514d("TrashBox - update", new Object[0]);
                            trashBoxLayout2 = trashBoxHelper2.f13664e;
                            if (trashBoxLayout2 != null) {
                                AbstractC6405j.m14283k("trashBoxLayout");
                                throw null;
                            }
                            view2 = trashBoxLayout2.f13864a;
                            SineOut60 sineOut61 = new SineOut60();
                            view3 = trashBoxLayout2.f13865b;
                            textView = (TextView) view3.findViewById(R.id.trash_box_text);
                            imageView = (ImageView) view3.findViewById(R.id.remove_icon);
                            f15 = 1.0f;
                            if (zContains2) {
                                int color3 = trashBoxLayout2.getContext().getColor(R.color.remove_icon_text_focused_color);
                                textView.setTextColor(color3);
                                imageView.setColorFilter(color3);
                                view3.setBackgroundResource(R.drawable.trashbox_background_focus);
                                view2.setAlpha(1.0f);
                                view2.setVisibility(0);
                                f15 = 1.15f;
                                f16 = 0.8f;
                            } else {
                                int color4 = trashBoxLayout2.getContext().getColor(R.color.remove_text_color);
                                textView.setTextColor(color4);
                                imageView.setColorFilter(color4);
                                view3.setBackgroundResource(R.drawable.remove_background_normal);
                                f16 = 1.0f;
                            }
                            view2.animate().cancel();
                            view2.animate().scaleX(f15).scaleY(f15).alpha(f16).setInterpolator(sineOut61).setDuration(200).withLayer().start();
                            trashBoxHelper2.f13666g = zContains2;
                            if (zContains2) {
                                HapticFeedbackUtils.m6371b(trashBoxHelper2.f13660a);
                            }
                        }
                    } else {
                        if (!z9) {
                        }
                        FloatingWindow floatingWindow4 = resizeModeController.f13650b;
                        float rawX4 = event.getRawX();
                        PointF pointF4 = floatingWindowData.f13756h;
                        pointF = floatingWindowData.f13753e;
                        resizeModeController.f13653e = (int) (rawX4 - pointF4.x);
                        resizeModeController.f13654f = (int) (event.getRawY() - floatingWindowData.f13756h.y);
                        if (Math.abs(resizeModeController.f13653e) < Math.abs(resizeModeController.f13654f)) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        resizeModeController.f13655g = z15;
                        resizeModeController.f13656h = floatingWindow4.m6946b();
                        resizeModeController.f13657i = floatingWindow4.m6946b() - floatingWindowData.f13763o.x;
                        switch (PinWindowTouchHandler.WhenMappings.f13647a[floatingWindowData2.f13758j.ordinal()]) {
                            case 1:
                                if (floatingWindowData2.f13758j != pinWindowResizeMode2) {
                                    floatingWindow2.m6954j();
                                    textExtractionHelper = floatingMenuController.f13529i;
                                    if (!textExtractionHelper.f13731o) {
                                        floatingMenuController.f13529i.m6982b();
                                        PinScreenUtils.m6996b(context);
                                    } else {
                                        floatingMenuController.f13529i.m6982b();
                                        PinScreenUtils.m6996b(context);
                                    }
                                }
                                break;
                            case 2:
                                floatingWindow2.m6952h(rawX2, rawY2);
                                if (floatingWindowData2.f13758j != pinWindowResizeMode2) {
                                    floatingWindow2.m6954j();
                                    textExtractionHelper = floatingMenuController.f13529i;
                                    if (!textExtractionHelper.f13731o) {
                                        floatingMenuController.f13529i.m6982b();
                                        PinScreenUtils.m6996b(context);
                                    } else {
                                        floatingMenuController.f13529i.m6982b();
                                        PinScreenUtils.m6996b(context);
                                    }
                                }
                                break;
                            case 3:
                                pinLoggerImpl.m6514d("handleLeftBottomResizeAction", new Object[0]);
                                if (resizeModeController.f13655g) {
                                    int i410 = floatingWindowData.f13764p.x - resizeModeController.f13653e;
                                    resizeModeController.f13658j = i410;
                                    Point point12 = floatingWindowData.f13763o;
                                    resizeModeController.f13659k = (i410 * point12.y) / point12.x;
                                } else {
                                    if (resizeModeController.f13653e < 0) {
                                        iAbs = Math.abs(resizeModeController.f13654f) + floatingWindowData.f13764p.y;
                                    } else {
                                        iAbs = floatingWindowData.f13764p.y - Math.abs(resizeModeController.f13654f);
                                    }
                                    resizeModeController.f13659k = iAbs;
                                    Point point13 = floatingWindowData.f13763o;
                                    resizeModeController.f13658j = (iAbs * point13.x) / point13.y;
                                }
                                int i411 = floatingWindowData.f13763o.x;
                                i14 = resizeModeController.f13658j;
                                i15 = i411 - i14;
                                resizeModeController.f13653e = i15;
                                i16 = resizeModeController.f13657i;
                                if (i16 < 0) {
                                    if (i14 >= resizeModeController.f13656h) {
                                        i17 = (int) (pointF.x + i15);
                                    } else {
                                        f11 = ((i15 / 2.0f) + pointF.x) - (i16 / 2.0f);
                                    }
                                    resizeModeController.m6977d(i14, resizeModeController.f13659k, i17, (int) pointF.y);
                                    if (floatingWindowData2.f13758j != pinWindowResizeMode2) {
                                        floatingWindow2.m6954j();
                                        textExtractionHelper = floatingMenuController.f13529i;
                                        if (!textExtractionHelper.f13731o) {
                                            floatingMenuController.f13529i.m6982b();
                                            PinScreenUtils.m6996b(context);
                                        } else {
                                            floatingMenuController.f13529i.m6982b();
                                            PinScreenUtils.m6996b(context);
                                        }
                                    }
                                    break;
                                } else if (i14 >= resizeModeController.f13656h) {
                                    f11 = (i16 / 2.0f) + pointF.x + i15;
                                } else {
                                    f11 = (i15 / 2.0f) + pointF.x;
                                }
                                i17 = (int) f11;
                                resizeModeController.m6977d(i14, resizeModeController.f13659k, i17, (int) pointF.y);
                                if (floatingWindowData2.f13758j != pinWindowResizeMode2) {
                                    floatingWindow2.m6954j();
                                    textExtractionHelper = floatingMenuController.f13529i;
                                    if (!textExtractionHelper.f13731o) {
                                        floatingMenuController.f13529i.m6982b();
                                        PinScreenUtils.m6996b(context);
                                    } else {
                                        floatingMenuController.f13529i.m6982b();
                                        PinScreenUtils.m6996b(context);
                                    }
                                }
                                break;
                            case 4:
                                pinLoggerImpl.m6514d("handleRightBottomResizeAction", new Object[0]);
                                if (resizeModeController.f13655g) {
                                    int i412 = floatingWindowData.f13764p.x + resizeModeController.f13653e;
                                    resizeModeController.f13658j = i412;
                                    Point point14 = floatingWindowData.f13763o;
                                    resizeModeController.f13659k = (i412 * point14.y) / point14.x;
                                } else {
                                    if (resizeModeController.f13653e > 0) {
                                        iAbs2 = Math.abs(resizeModeController.f13654f) + floatingWindowData.f13764p.y;
                                    } else {
                                        iAbs2 = floatingWindowData.f13764p.y - Math.abs(resizeModeController.f13654f);
                                    }
                                    resizeModeController.f13659k = iAbs2;
                                    Point point15 = floatingWindowData.f13763o;
                                    resizeModeController.f13658j = (iAbs2 * point15.x) / point15.y;
                                }
                                i18 = resizeModeController.f13658j;
                                i19 = i18 - floatingWindowData.f13763o.x;
                                resizeModeController.f13653e = i19;
                                i21 = resizeModeController.f13657i;
                                if (i21 < 0) {
                                    if (i18 >= resizeModeController.f13656h) {
                                        i22 = (int) ((i21 / 2.0f) + pointF.x);
                                    } else {
                                        f12 = (i19 / 2.0f) + pointF.x;
                                    }
                                    resizeModeController.m6977d(i18, resizeModeController.f13659k, i22, (int) pointF.y);
                                    if (floatingWindowData2.f13758j != pinWindowResizeMode2) {
                                        floatingWindow2.m6954j();
                                        textExtractionHelper = floatingMenuController.f13529i;
                                        if (!textExtractionHelper.f13731o) {
                                            floatingMenuController.f13529i.m6982b();
                                            PinScreenUtils.m6996b(context);
                                        } else {
                                            floatingMenuController.f13529i.m6982b();
                                            PinScreenUtils.m6996b(context);
                                        }
                                    }
                                    break;
                                } else if (i18 >= resizeModeController.f13656h) {
                                    f12 = pointF.x;
                                } else {
                                    f12 = ((i19 / 2.0f) + pointF.x) - (i21 / 2.0f);
                                }
                                i22 = (int) f12;
                                resizeModeController.m6977d(i18, resizeModeController.f13659k, i22, (int) pointF.y);
                                if (floatingWindowData2.f13758j != pinWindowResizeMode2) {
                                    floatingWindow2.m6954j();
                                    textExtractionHelper = floatingMenuController.f13529i;
                                    if (!textExtractionHelper.f13731o) {
                                        floatingMenuController.f13529i.m6982b();
                                        PinScreenUtils.m6996b(context);
                                    } else {
                                        floatingMenuController.f13529i.m6982b();
                                        PinScreenUtils.m6996b(context);
                                    }
                                }
                                break;
                            case 5:
                                pinLoggerImpl.m6514d("handleRightTopResizeAction", new Object[0]);
                                if (resizeModeController.f13655g) {
                                    int i413 = floatingWindowData.f13764p.x + resizeModeController.f13653e;
                                    resizeModeController.f13658j = i413;
                                    Point point16 = floatingWindowData.f13763o;
                                    resizeModeController.f13659k = (i413 * point16.y) / point16.x;
                                } else {
                                    if (resizeModeController.f13653e > 0) {
                                        iAbs3 = Math.abs(resizeModeController.f13654f) + floatingWindowData.f13764p.y;
                                    } else {
                                        iAbs3 = floatingWindowData.f13764p.y - Math.abs(resizeModeController.f13654f);
                                    }
                                    resizeModeController.f13659k = iAbs3;
                                    Point point17 = floatingWindowData.f13763o;
                                    resizeModeController.f13658j = (iAbs3 * point17.x) / point17.y;
                                }
                                i23 = resizeModeController.f13658j;
                                Point point18 = floatingWindowData.f13763o;
                                i24 = i23 - point18.x;
                                resizeModeController.f13653e = i24;
                                int i414 = point18.y;
                                int i415 = resizeModeController.f13659k;
                                int i416 = i414 - i415;
                                resizeModeController.f13654f = i416;
                                i25 = resizeModeController.f13657i;
                                if (i25 < 0) {
                                    if (i23 >= resizeModeController.f13656h) {
                                        i26 = (int) ((i25 / 2.0f) + pointF.x);
                                    } else {
                                        f13 = (i24 / 2.0f) + pointF.x;
                                    }
                                    resizeModeController.m6977d(i23, i415, i26, (int) (pointF.y + i416));
                                    if (floatingWindowData2.f13758j != pinWindowResizeMode2) {
                                        floatingWindow2.m6954j();
                                        textExtractionHelper = floatingMenuController.f13529i;
                                        if (!textExtractionHelper.f13731o) {
                                            floatingMenuController.f13529i.m6982b();
                                            PinScreenUtils.m6996b(context);
                                        } else {
                                            floatingMenuController.f13529i.m6982b();
                                            PinScreenUtils.m6996b(context);
                                        }
                                    }
                                    break;
                                } else if (i23 >= resizeModeController.f13656h) {
                                    f13 = pointF.x;
                                } else {
                                    f13 = ((i24 / 2.0f) + pointF.x) - (i25 / 2.0f);
                                }
                                i26 = (int) f13;
                                resizeModeController.m6977d(i23, i415, i26, (int) (pointF.y + i416));
                                if (floatingWindowData2.f13758j != pinWindowResizeMode2) {
                                    floatingWindow2.m6954j();
                                    textExtractionHelper = floatingMenuController.f13529i;
                                    if (!textExtractionHelper.f13731o) {
                                        floatingMenuController.f13529i.m6982b();
                                        PinScreenUtils.m6996b(context);
                                    } else {
                                        floatingMenuController.f13529i.m6982b();
                                        PinScreenUtils.m6996b(context);
                                    }
                                }
                                break;
                            case 6:
                                pinLoggerImpl.m6514d("handleLeftTopResizeAction", new Object[0]);
                                if (resizeModeController.f13655g) {
                                    int i417 = floatingWindowData.f13764p.x - resizeModeController.f13653e;
                                    resizeModeController.f13658j = i417;
                                    Point point19 = floatingWindowData.f13763o;
                                    resizeModeController.f13659k = (i417 * point19.y) / point19.x;
                                } else {
                                    if (resizeModeController.f13653e < 0) {
                                        iAbs4 = Math.abs(resizeModeController.f13654f) + floatingWindowData.f13764p.y;
                                    } else {
                                        iAbs4 = floatingWindowData.f13764p.y - Math.abs(resizeModeController.f13654f);
                                    }
                                    resizeModeController.f13659k = iAbs4;
                                    Point point20 = floatingWindowData.f13763o;
                                    resizeModeController.f13658j = (iAbs4 * point20.x) / point20.y;
                                }
                                Point point110 = floatingWindowData.f13763o;
                                int i418 = point110.x;
                                i27 = resizeModeController.f13658j;
                                i28 = i418 - i27;
                                resizeModeController.f13653e = i28;
                                int i56 = point110.y;
                                int i57 = resizeModeController.f13659k;
                                int i58 = i56 - i57;
                                resizeModeController.f13654f = i58;
                                i29 = resizeModeController.f13657i;
                                if (i29 < 0) {
                                    if (i27 >= resizeModeController.f13656h) {
                                        i31 = (int) (pointF.x + i28);
                                    } else {
                                        f14 = ((i28 / 2.0f) + pointF.x) - (i29 / 2.0f);
                                        i31 = (int) f14;
                                    }
                                } else if (i27 >= resizeModeController.f13656h) {
                                    i31 = (int) ((pointF.x + i28) - (i29 / 2.0f));
                                } else {
                                    f14 = (i28 / 2.0f) + pointF.x;
                                    i31 = (int) f14;
                                }
                                resizeModeController.m6977d(i27, i57, i31, ((int) pointF.y) + i58);
                                if (floatingWindowData2.f13758j != pinWindowResizeMode2) {
                                    floatingWindow2.m6954j();
                                    textExtractionHelper = floatingMenuController.f13529i;
                                    if (!textExtractionHelper.f13731o) {
                                        floatingMenuController.f13529i.m6982b();
                                        PinScreenUtils.m6996b(context);
                                    } else {
                                        floatingMenuController.f13529i.m6982b();
                                        PinScreenUtils.m6996b(context);
                                    }
                                }
                                break;
                            default:
                                throw new C0436e0(7);
                        }
                    }
                }
                floatingWindowData2.f13756h.x = event.getRawX();
                floatingWindowData2.f13756h.y = event.getRawY();
                return true;
            }
            if (action != 3) {
                return true;
            }
        }
        if (pinWindowTouchHandler$mHandler$1.hasMessages(1001)) {
            pinWindowTouchHandler$mHandler$1.removeMessages(1001);
        }
        if (pinWindowTouchHandler$mHandler$1.hasMessages(1003)) {
            pinWindowTouchHandler$mHandler$1.removeMessages(1003);
        }
        bitmap = floatingWindowData2.f13762n;
        if (bitmap != null) {
            floatingWindowData2.f13763o.x = bitmap.getWidth();
            Point point111 = floatingWindowData2.f13763o;
            Bitmap bitmap3 = floatingWindowData2.f13762n;
            AbstractC6405j.m14275c(bitmap3);
            point111.y = bitmap3.getHeight();
        }
        rawX = (int) ((event.getRawX() - floatingWindowData2.f13755g.x) + pointF2.x);
        if (floatingWindowData2.m6986a()) {
            i13 = rawX + i11;
            rawY = (int) event.getRawY();
            rect = trashBoxHelper2.f13665f;
            if (rect != null) {
                AbstractC6405j.m14283k("trashBoxPosition");
                throw null;
            }
            zContains = rect.contains(i13, rawY);
            floatingWindow2.m6949e().setTouchedOnHoverPreview(false);
            trashBoxLayout = trashBoxHelper2.f13664e;
            if (trashBoxLayout != null) {
                AbstractC6405j.m14283k("trashBoxLayout");
                throw null;
            }
            view = trashBoxLayout.f13864a;
            if (view == null) {
                trashBoxHelper2.m6978a(zContains);
                i12 = 0;
            } else {
                trashBoxHelper2.m6978a(zContains);
                i12 = 0;
            }
        } else {
            i12 = 0;
            if (floatingWindow2.m6951g()) {
                pinWindowTouchHandler.f13643i = false;
                floatingWindow2.m6956l();
                return true;
            }
        }
        floatingMenuController.m6942e();
        if (pinWindowTouchHandler.f13643i) {
            pinLoggerImpl2.m6514d("sendMoveEventWithPositionToSA", new Object[i12]);
            context2 = context;
            pointM6332p = DeviceUtils.m6332p(context2, context.getDisplay());
            floatingWindowData2.m6987b(floatingWindow2.m6948d());
            if (floatingWindow2.m6949e().getThumbnailContainerRect().centerX() > pointM6332p.x / 2.0f) {
                if (floatingWindow2.m6949e().getThumbnailContainerRect().centerY() > pointM6332p.y / 2.0f) {
                    str = "rightbottom";
                } else {
                    str = "righttop";
                }
            } else if (floatingWindow2.m6949e().getThumbnailContainerRect().centerY() > pointM6332p.y / 2.0f) {
                str = "leftbottom";
            } else {
                str = "lefttop";
            }
            int i59 = PinScreenSamsungAnalyticsUtil.f13829a;
            SmartCaptureSamsungAnalyticsUtils.m6196b("327", "3272", str);
            z13 = 0;
        } else {
            context2 = context;
            z13 = i12;
        }
        pinWindowTouchHandler.f13643i = z13;
        floatingWindowData2.m6987b(floatingWindow2.m6948d());
        if (floatingWindowData2.f13759k) {
            return true;
        }
        int dimensionPixelSize2 = context2.getResources().getDimensionPixelSize(R.dimen.pin_ui_thumbnail_frame_padding);
        floatingWindow2.m6949e().getThumbImageContainerView().setBackground(context2.getResources().getDrawable(R.drawable.smart_select_frame, null));
        floatingWindow2.m6949e().getThumbImageContainerView().setPadding(dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2);
        floatingWindowData2.f13759k = false;
        return true;
    }

    public final void setFloatingViewOnTouchListener(OnFloatingViewTouchListener l11) {
        AbstractC6405j.m14278f(l11, "l");
        this.f13860f = l11;
    }

    public final void setFramePosition(Point point) {
        AbstractC6405j.m14278f(point, "point");
        this.thumbFrameView.setX(point.x);
        this.thumbFrameView.setY(point.y);
    }

    public final void setImageBitmap(Drawable capturedImage) {
        this.f13855a.mo6511c("setImageBitmap: Image", new Object[0]);
        this.thumbImageView.setImageDrawable(capturedImage);
    }

    public final void setThumbFrameView(FrameLayout frameLayout) {
        AbstractC6405j.m14278f(frameLayout, "<set-?>");
        this.thumbFrameView = frameLayout;
    }

    public final void setThumbGifView(ViewGroup viewGroup) {
        AbstractC6405j.m14278f(viewGroup, "<set-?>");
        this.thumbGifView = viewGroup;
    }

    public final void setThumbImageContainerView(FrameLayout frameLayout) {
        AbstractC6405j.m14278f(frameLayout, "<set-?>");
        this.thumbImageContainerView = frameLayout;
    }

    public final void setThumbImageView(ImageView imageView) {
        AbstractC6405j.m14278f(imageView, "<set-?>");
        this.thumbImageView = imageView;
    }

    public final void setTouchedOnHoverPreview(boolean z9) {
        this.isTouchedOnHoverPreview = z9;
    }

    public final void setWindowColor(int color) {
        setBackgroundColor(color);
    }
}
