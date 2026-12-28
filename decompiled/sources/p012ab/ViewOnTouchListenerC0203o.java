package p012ab;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.os.SystemClock;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import androidx.picker.eyeDropper.SeslEyeDropperActivity;
import androidx.picker.widget.C0581a;
import bb.AbstractC1093b;
import bb.C1094c;
import com.samsung.android.aidrawing.databinding.AiDrawingFtuDialogBinding;
import com.samsung.android.aidrawing.settings.AiDrawingFtuDialog;
import com.samsung.android.aidrawing.view.adapter.ResultViewPagerAdapter;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.ObjectCapturePopup;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.scrollcapture.util.SamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.view.NavigationBarUtils;
import com.samsung.android.app.smartcapture.pinscreen.controller.PinHoverController;
import com.samsung.android.app.smartcapture.pinscreen.view.ThumbnailView;
import com.samsung.android.app.smartcapture.screenrecorder.ScreenRecorderController;
import com.samsung.android.app.smartcapture.screenrecorder.partial.PartialResizableCropView;
import com.samsung.android.app.smartcapture.screenrecorder.view.AnnotationView;
import com.samsung.android.app.smartcapture.screenshot.CaptureTextExtractionActivity;
import com.samsung.android.app.smartcapture.screenshot.MainUiViewForScreenWrite;
import com.samsung.android.app.smartcapture.screenshot.toolbar.OnToolbarOperateListener;
import com.samsung.android.app.smartcapture.screenshot.toolbar.controller.ScreenshotToolbarContainerController;
import com.samsung.android.app.smartcapture.smartselect.SmartClipMainService;
import com.samsung.android.app.smartcapture.smartselect.env.SmartSelectEnv;
import com.samsung.android.app.smartcapture.smartselect.preview.GifPreviewActivity;
import com.samsung.android.app.smartcapture.smartselect.preview.ShapePreviewActivity;
import com.samsung.android.app.smartcapture.smartselect.preview.ShapePreviewTextExtractionActivity;
import com.samsung.android.app.smartcapture.smartselect.util.SmartClipUtils;
import com.samsung.android.app.smartcapture.smartselect.view.GifResizableCropView;
import com.samsung.android.app.smartcapture.smartselect.view.ResizableCropView;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.sesl.visualeffect.lighteffects.guidinglight.TouchInteractionHandler;
import java.util.HashMap;
import kotlin.jvm.internal.AbstractC6405j;
import lb.C6676i;
import mh.RunnableC7272e;

/* JADX INFO: renamed from: ab.o */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnTouchListenerC0203o implements View.OnTouchListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f588a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f589b;

    public /* synthetic */ ViewOnTouchListenerC0203o(int i11, Object obj) {
        this.f588a = i11;
        this.f589b = obj;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:115:0x0376  */
    /* JADX WARN: Code duplicated, block: B:117:0x0384  */
    /* JADX WARN: Code duplicated, block: B:124:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:126:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:133:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:135:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:142:0x042a  */
    /* JADX WARN: Code duplicated, block: B:144:0x043a  */
    /* JADX WARN: Code duplicated, block: B:151:0x0467  */
    /* JADX WARN: Code duplicated, block: B:153:0x0475  */
    /* JADX WARN: Code duplicated, block: B:160:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:162:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:169:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:171:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:178:0x0516  */
    /* JADX WARN: Code duplicated, block: B:180:0x0524  */
    /* JADX WARN: Code duplicated, block: B:187:0x0550  */
    /* JADX WARN: Code duplicated, block: B:190:0x0562  */
    /* JADX WARN: Code duplicated, block: B:191:0x0565  */
    /* JADX WARN: Code duplicated, block: B:192:0x056a  */
    /* JADX WARN: Code duplicated, block: B:193:0x057b  */
    /* JADX WARN: Code duplicated, block: B:194:0x058c  */
    /* JADX WARN: Code duplicated, block: B:195:0x059d  */
    /* JADX WARN: Code duplicated, block: B:198:0x05bb  */
    /* JADX WARN: Code duplicated, block: B:199:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:201:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:205:0x05df  */
    /* JADX WARN: Code duplicated, block: B:206:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:207:0x05eb  */
    /* JADX WARN: Code duplicated, block: B:208:0x05f1  */
    /* JADX WARN: Code duplicated, block: B:255:0x06eb  */
    /* JADX WARN: Code duplicated, block: B:256:0x06ef  */
    /* JADX WARN: Code duplicated, block: B:88:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:91:0x02af  */
    /* JADX WARN: Code duplicated, block: B:92:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:93:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:94:0x02c1  */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View v5, MotionEvent motionEvent) {
        ScrollView scrollView;
        int dimensionPixelSize;
        float dimensionPixelSize2;
        float rawX;
        float rawY;
        Point point;
        int i11;
        float fHeight;
        int i12;
        int i13 = this.f588a;
        Object obj = this.f589b;
        switch (i13) {
            case 0:
                C0214z c0214z = (C0214z) obj;
                AbstractC1093b abstractC1093b = c0214z.f647o2;
                if ((abstractC1093b instanceof C1094c) && !abstractC1093b.f4897j2) {
                    c0214z.f626N2.start();
                }
                return true;
            case 1:
                AiDrawingFtuDialogBinding aiDrawingFtuDialogBinding = ((AiDrawingFtuDialog) obj).f9458d;
                if (aiDrawingFtuDialogBinding != null && (scrollView = aiDrawingFtuDialogBinding.f8824k2) != null) {
                    scrollView.fullScroll(MOCRLang.THAI);
                }
                return true;
            case 2:
                return ObjectCapturePopup._init_$lambda$0((ObjectCapturePopup) obj, v5, motionEvent);
            case 3:
                return TouchInteractionHandler.createTouchListener$lambda$0((TouchInteractionHandler) obj, v5, motionEvent);
            case 4:
                int i14 = ResultViewPagerAdapter.ViewHolder.f9555z;
                ((ResultViewPagerAdapter.ViewHolder) obj).f9558x = motionEvent.getPointerCount();
                return false;
            case 5:
                PinHoverController pinHoverController = (PinHoverController) obj;
                String str = PinHoverController.f13571r;
                AbstractC6405j.m14278f(v5, "v");
                GestureDetector gestureDetector = pinHoverController.f13582k;
                ThumbnailView thumbnailView = pinHoverController.f13573b;
                if (gestureDetector != null) {
                    AbstractC6405j.m14275c(motionEvent);
                    gestureDetector.onTouchEvent(motionEvent);
                }
                AbstractC6405j.m14275c(motionEvent);
                int action = motionEvent.getAction();
                if (action == 0) {
                    pinHoverController.f13583l = v5;
                    thumbnailView.getClass();
                } else if (action == 1) {
                    thumbnailView.setTouchedOnHoverPreview(false);
                }
                return true;
            case 6:
                SeslEyeDropperActivity seslEyeDropperActivity = (SeslEyeDropperActivity) obj;
                int i15 = SeslEyeDropperActivity.f2291A2;
                seslEyeDropperActivity.getClass();
                int x2 = (int) motionEvent.getX();
                int y6 = (int) motionEvent.getY();
                RectF rectF = seslEyeDropperActivity.f2294u2;
                if (!rectF.isEmpty()) {
                    x2 = (int) Math.max(rectF.left, Math.min(motionEvent.getX(), rectF.right - 1.0f));
                    y6 = (int) Math.max(rectF.top, Math.min(motionEvent.getY(), rectF.bottom - 1.0f));
                }
                if (x2 >= 0 && x2 < seslEyeDropperActivity.f2292s2.getWidth()) {
                    float f11 = y6;
                    if (f11 > seslEyeDropperActivity.f2296w2.getHeight() / 2.0f && f11 < seslEyeDropperActivity.f2292s2.getHeight() - (seslEyeDropperActivity.f2296w2.getHeight() / 2.0f)) {
                        seslEyeDropperActivity.f2297x2 = seslEyeDropperActivity.f2292s2.getPixel(x2, y6);
                        int actionMasked = motionEvent.getActionMasked();
                        if (actionMasked == 0) {
                            seslEyeDropperActivity.m1551D(x2, y6, seslEyeDropperActivity.f2297x2);
                        } else if (actionMasked == 1) {
                            seslEyeDropperActivity.finishAfterTransition();
                        } else if (actionMasked == 2) {
                            seslEyeDropperActivity.m1551D(x2, y6, seslEyeDropperActivity.f2297x2);
                        } else if (actionMasked == 3) {
                            seslEyeDropperActivity.finishAfterTransition();
                        }
                    }
                }
                return true;
            case 7:
                int i16 = GifPreviewActivity.f15862C3;
                GestureDetector gestureDetector2 = ((GifPreviewActivity) obj).f15916N2;
                if (gestureDetector2 != null) {
                    gestureDetector2.onTouchEvent(motionEvent);
                }
                return true;
            case 8:
                ShapePreviewActivity.m7713B((ShapePreviewActivity) obj, motionEvent);
                return true;
            case 9:
                ShapePreviewTextExtractionActivity shapePreviewTextExtractionActivity = (ShapePreviewTextExtractionActivity) obj;
                SmartSelectEnv smartSelectEnv = ShapePreviewTextExtractionActivity.f16087M2;
                shapePreviewTextExtractionActivity.getClass();
                if (motionEvent.getAction() == 0) {
                    shapePreviewTextExtractionActivity.m7739D();
                }
                return false;
            case 10:
                C0581a c0581a = (C0581a) obj;
                c0581a.getClass();
                if (!(v5 instanceof EditText) || motionEvent.getActionMasked() != 0) {
                    return false;
                }
                c0581a.f2476e1 = false;
                C0581a.f2411k1 = false;
                ((EditText) v5).selectAll();
                c0581a.m1612Y();
                return true;
            case 11:
                C6676i c6676i = (C6676i) obj;
                if (motionEvent.getAction() == 1) {
                    long jUptimeMillis = SystemClock.uptimeMillis() - c6676i.f29141o;
                    if (jUptimeMillis < 0 || jUptimeMillis > 300) {
                        c6676i.f29139m = false;
                    }
                    c6676i.m14782t();
                    c6676i.f29139m = true;
                    c6676i.f29141o = SystemClock.uptimeMillis();
                }
                return false;
            case 12:
                PartialResizableCropView.m7063a((PartialResizableCropView) obj, motionEvent);
                return true;
            case 13:
                GifResizableCropView.m7755u((GifResizableCropView) obj, motionEvent);
                return true;
            case 14:
                ResizableCropView resizableCropView = (ResizableCropView) obj;
                if (!resizableCropView.f16265Q) {
                    int action2 = motionEvent.getAction();
                    int i17 = 25;
                    if (action2 == 0) {
                        Log.m6501a("ResizableCropView", "ResizableAreaView receives ACTION_DOWN");
                        Context context = resizableCropView.f16144a;
                        HashMap map = DeviceUtils.f12964a;
                        resizableCropView.m7791t(((WindowManager) context.getSystemService("window")).getCurrentWindowMetrics().getWindowInsets());
                        resizableCropView.mo7762q();
                        if (((SmartClipMainService) resizableCropView.getSmartSelectEnv()).f15716c != SmartClipUtils.SelectMode.AGIF_MODE) {
                            if (resizableCropView.f16267d.height() == resizableCropView.f16275m2 && resizableCropView.f16267d.width() == resizableCropView.f16274l2) {
                                dimensionPixelSize2 = resizableCropView.getResources().getDimensionPixelSize(R.dimen.min_crop_size) / 3.0f;
                            } else {
                                dimensionPixelSize = resizableCropView.getResources().getDimensionPixelSize(R.dimen.min_crop_size);
                            }
                            if (motionEvent.getX() <= resizableCropView.f16267d.left - dimensionPixelSize2 && motionEvent.getX() < resizableCropView.f16267d.left + dimensionPixelSize2 && motionEvent.getY() > resizableCropView.f16267d.top - dimensionPixelSize2 && motionEvent.getY() < resizableCropView.f16267d.top + dimensionPixelSize2) {
                                i17 = 26;
                            } else if (motionEvent.getX() <= resizableCropView.f16267d.right - dimensionPixelSize2 && motionEvent.getX() < resizableCropView.f16267d.right + dimensionPixelSize2 && motionEvent.getY() > resizableCropView.f16267d.top - dimensionPixelSize2 && motionEvent.getY() < resizableCropView.f16267d.top + dimensionPixelSize2) {
                                i17 = 27;
                            } else if (motionEvent.getX() <= resizableCropView.f16267d.right - dimensionPixelSize2 && motionEvent.getX() < resizableCropView.f16267d.right + dimensionPixelSize2 && motionEvent.getY() > resizableCropView.f16267d.bottom - dimensionPixelSize2 && motionEvent.getY() < resizableCropView.f16267d.bottom + dimensionPixelSize2) {
                                i17 = 28;
                            } else if (motionEvent.getX() <= resizableCropView.f16267d.left - dimensionPixelSize2 && motionEvent.getX() < resizableCropView.f16267d.left + dimensionPixelSize2 && motionEvent.getY() > resizableCropView.f16267d.bottom - dimensionPixelSize2 && motionEvent.getY() < resizableCropView.f16267d.bottom + dimensionPixelSize2) {
                                i17 = 29;
                            } else if (motionEvent.getX() <= resizableCropView.f16267d.left - 30.0f && motionEvent.getX() < resizableCropView.f16267d.left + 30.0f && motionEvent.getY() > resizableCropView.f16267d.top + 30.0f && motionEvent.getY() < resizableCropView.f16267d.bottom - 30.0f) {
                                i17 = 22;
                            } else if (motionEvent.getX() <= resizableCropView.f16267d.left + 30.0f && motionEvent.getX() < resizableCropView.f16267d.right - 30.0f && motionEvent.getY() > resizableCropView.f16267d.top - 30.0f && motionEvent.getY() < resizableCropView.f16267d.top + 30.0f) {
                                i17 = 23;
                            } else if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f && motionEvent.getX() < resizableCropView.f16267d.right + 30.0f && motionEvent.getY() > resizableCropView.f16267d.top + 30.0f && motionEvent.getY() < resizableCropView.f16267d.bottom - 30.0f) {
                                i17 = 24;
                            } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f || motionEvent.getY() >= resizableCropView.f16267d.bottom + 30.0f || motionEvent.getX() <= resizableCropView.f16267d.left + 30.0f || motionEvent.getX() >= resizableCropView.f16267d.right - 30.0f) {
                                if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX() || resizableCropView.f16267d.top + 30.0f >= motionEvent.getY() || resizableCropView.f16267d.right - 30.0f <= motionEvent.getX() || resizableCropView.f16267d.bottom - 30.0f <= motionEvent.getY()) {
                                    i17 = 0;
                                } else {
                                    i17 = 21;
                                }
                            }
                            resizableCropView.f16277o2 = i17;
                            rawX = motionEvent.getRawX();
                            rawY = motionEvent.getRawY();
                            point = new Point();
                            if (i17 != 21) {
                                switch (i17) {
                                    case 26:
                                        Rect rect = resizableCropView.f16267d;
                                        point.x = (int) (rect.left - rawX);
                                        point.y = (int) (rect.top - rawY);
                                        break;
                                    case 27:
                                        Rect rect2 = resizableCropView.f16267d;
                                        point.x = (int) (rect2.right - rawX);
                                        point.y = (int) (rect2.top - rawY);
                                        break;
                                    case 28:
                                        Rect rect3 = resizableCropView.f16267d;
                                        point.x = (int) (rect3.right - rawX);
                                        point.y = (int) (rect3.bottom - rawY);
                                        break;
                                    case 29:
                                        Rect rect4 = resizableCropView.f16267d;
                                        point.x = (int) (rect4.left - rawX);
                                        point.y = (int) (rect4.bottom - rawY);
                                        break;
                                    default:
                                        point.x = 0;
                                        point.y = 0;
                                        break;
                                }
                            } else {
                                Rect rect5 = resizableCropView.f16267d;
                                point.x = (int) (rect5.left - rawX);
                                point.y = (int) (rect5.top - rawY);
                            }
                            resizableCropView.f16271i2 = point.x;
                            resizableCropView.f16272j2 = point.y;
                            i11 = resizableCropView.f16277o2;
                            if (i11 == 21) {
                                switch (i11) {
                                    case 26:
                                    case 27:
                                    case 28:
                                    case 29:
                                        resizableCropView.f16146c.mo6523d(4);
                                        resizableCropView.f16146c.mo6526g(motionEvent.getX(), motionEvent.getY());
                                        break;
                                }
                                switch (resizableCropView.f16277o2) {
                                    case 26:
                                        resizableCropView.f16269f.setPressed(true);
                                        break;
                                    case 27:
                                        resizableCropView.f16281s.setPressed(true);
                                        break;
                                    case 28:
                                        resizableCropView.f16263L.setPressed(true);
                                        break;
                                    case 29:
                                        resizableCropView.f16262H.setPressed(true);
                                        break;
                                }
                            } else {
                                resizableCropView.f16278p2 = System.currentTimeMillis();
                            }
                        } else {
                            dimensionPixelSize = resizableCropView.getResources().getDimensionPixelSize(R.dimen.gif_min_crop_size_height);
                        }
                        dimensionPixelSize2 = dimensionPixelSize / 2.0f;
                        if (motionEvent.getX() <= resizableCropView.f16267d.left - dimensionPixelSize2) {
                            if (motionEvent.getX() <= resizableCropView.f16267d.right - dimensionPixelSize2) {
                                if (motionEvent.getX() <= resizableCropView.f16267d.right - dimensionPixelSize2) {
                                    if (motionEvent.getX() <= resizableCropView.f16267d.left - dimensionPixelSize2) {
                                        if (motionEvent.getX() <= resizableCropView.f16267d.left - 30.0f) {
                                            if (motionEvent.getX() <= resizableCropView.f16267d.left + 30.0f) {
                                                if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                                    if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                                        if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                            i17 = 0;
                                                        } else {
                                                            i17 = 0;
                                                        }
                                                    } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                        i17 = 0;
                                                    } else {
                                                        i17 = 0;
                                                    }
                                                } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                                    if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                        i17 = 0;
                                                    } else {
                                                        i17 = 0;
                                                    }
                                                } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                    i17 = 0;
                                                } else {
                                                    i17 = 0;
                                                }
                                            } else if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                                if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                                    if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                        i17 = 0;
                                                    } else {
                                                        i17 = 0;
                                                    }
                                                } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                    i17 = 0;
                                                } else {
                                                    i17 = 0;
                                                }
                                            } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                                if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                    i17 = 0;
                                                } else {
                                                    i17 = 0;
                                                }
                                            } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (motionEvent.getX() <= resizableCropView.f16267d.left + 30.0f) {
                                            if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                                if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                                    if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                        i17 = 0;
                                                    } else {
                                                        i17 = 0;
                                                    }
                                                } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                    i17 = 0;
                                                } else {
                                                    i17 = 0;
                                                }
                                            } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                                if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                    i17 = 0;
                                                } else {
                                                    i17 = 0;
                                                }
                                            } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                            if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                                if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                    i17 = 0;
                                                } else {
                                                    i17 = 0;
                                                }
                                            } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                            if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (motionEvent.getX() <= resizableCropView.f16267d.left - 30.0f) {
                                        if (motionEvent.getX() <= resizableCropView.f16267d.left + 30.0f) {
                                            if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                                if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                                    if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                        i17 = 0;
                                                    } else {
                                                        i17 = 0;
                                                    }
                                                } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                    i17 = 0;
                                                } else {
                                                    i17 = 0;
                                                }
                                            } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                                if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                    i17 = 0;
                                                } else {
                                                    i17 = 0;
                                                }
                                            } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                            if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                                if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                    i17 = 0;
                                                } else {
                                                    i17 = 0;
                                                }
                                            } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                            if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (motionEvent.getX() <= resizableCropView.f16267d.left + 30.0f) {
                                        if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                            if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                                if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                    i17 = 0;
                                                } else {
                                                    i17 = 0;
                                                }
                                            } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                            if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                        if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                            if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                        if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (motionEvent.getX() <= resizableCropView.f16267d.left - dimensionPixelSize2) {
                                    if (motionEvent.getX() <= resizableCropView.f16267d.left - 30.0f) {
                                        if (motionEvent.getX() <= resizableCropView.f16267d.left + 30.0f) {
                                            if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                                if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                                    if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                        i17 = 0;
                                                    } else {
                                                        i17 = 0;
                                                    }
                                                } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                    i17 = 0;
                                                } else {
                                                    i17 = 0;
                                                }
                                            } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                                if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                    i17 = 0;
                                                } else {
                                                    i17 = 0;
                                                }
                                            } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                            if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                                if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                    i17 = 0;
                                                } else {
                                                    i17 = 0;
                                                }
                                            } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                            if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (motionEvent.getX() <= resizableCropView.f16267d.left + 30.0f) {
                                        if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                            if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                                if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                    i17 = 0;
                                                } else {
                                                    i17 = 0;
                                                }
                                            } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                            if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                        if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                            if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                        if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (motionEvent.getX() <= resizableCropView.f16267d.left - 30.0f) {
                                    if (motionEvent.getX() <= resizableCropView.f16267d.left + 30.0f) {
                                        if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                            if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                                if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                    i17 = 0;
                                                } else {
                                                    i17 = 0;
                                                }
                                            } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                            if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                        if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                            if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                        if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (motionEvent.getX() <= resizableCropView.f16267d.left + 30.0f) {
                                    if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                        if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                            if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                        if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                    if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                        if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                    if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                    i17 = 0;
                                } else {
                                    i17 = 0;
                                }
                            } else if (motionEvent.getX() <= resizableCropView.f16267d.right - dimensionPixelSize2) {
                                if (motionEvent.getX() <= resizableCropView.f16267d.left - dimensionPixelSize2) {
                                    if (motionEvent.getX() <= resizableCropView.f16267d.left - 30.0f) {
                                        if (motionEvent.getX() <= resizableCropView.f16267d.left + 30.0f) {
                                            if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                                if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                                    if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                        i17 = 0;
                                                    } else {
                                                        i17 = 0;
                                                    }
                                                } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                    i17 = 0;
                                                } else {
                                                    i17 = 0;
                                                }
                                            } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                                if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                    i17 = 0;
                                                } else {
                                                    i17 = 0;
                                                }
                                            } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                            if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                                if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                    i17 = 0;
                                                } else {
                                                    i17 = 0;
                                                }
                                            } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                            if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (motionEvent.getX() <= resizableCropView.f16267d.left + 30.0f) {
                                        if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                            if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                                if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                    i17 = 0;
                                                } else {
                                                    i17 = 0;
                                                }
                                            } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                            if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                        if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                            if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                        if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (motionEvent.getX() <= resizableCropView.f16267d.left - 30.0f) {
                                    if (motionEvent.getX() <= resizableCropView.f16267d.left + 30.0f) {
                                        if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                            if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                                if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                    i17 = 0;
                                                } else {
                                                    i17 = 0;
                                                }
                                            } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                            if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                        if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                            if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                        if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (motionEvent.getX() <= resizableCropView.f16267d.left + 30.0f) {
                                    if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                        if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                            if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                        if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                    if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                        if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                    if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                    i17 = 0;
                                } else {
                                    i17 = 0;
                                }
                            } else if (motionEvent.getX() <= resizableCropView.f16267d.left - dimensionPixelSize2) {
                                if (motionEvent.getX() <= resizableCropView.f16267d.left - 30.0f) {
                                    if (motionEvent.getX() <= resizableCropView.f16267d.left + 30.0f) {
                                        if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                            if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                                if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                    i17 = 0;
                                                } else {
                                                    i17 = 0;
                                                }
                                            } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                            if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                        if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                            if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                        if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (motionEvent.getX() <= resizableCropView.f16267d.left + 30.0f) {
                                    if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                        if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                            if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                        if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                    if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                        if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                    if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                    i17 = 0;
                                } else {
                                    i17 = 0;
                                }
                            } else if (motionEvent.getX() <= resizableCropView.f16267d.left - 30.0f) {
                                if (motionEvent.getX() <= resizableCropView.f16267d.left + 30.0f) {
                                    if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                        if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                            if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                        if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                    if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                        if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                    if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                    i17 = 0;
                                } else {
                                    i17 = 0;
                                }
                            } else if (motionEvent.getX() <= resizableCropView.f16267d.left + 30.0f) {
                                if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                    if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                        if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                    if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                    i17 = 0;
                                } else {
                                    i17 = 0;
                                }
                            } else if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                    if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                    i17 = 0;
                                } else {
                                    i17 = 0;
                                }
                            } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                    i17 = 0;
                                } else {
                                    i17 = 0;
                                }
                            } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                i17 = 0;
                            } else {
                                i17 = 0;
                            }
                        } else if (motionEvent.getX() <= resizableCropView.f16267d.right - dimensionPixelSize2) {
                            if (motionEvent.getX() <= resizableCropView.f16267d.right - dimensionPixelSize2) {
                                if (motionEvent.getX() <= resizableCropView.f16267d.left - dimensionPixelSize2) {
                                    if (motionEvent.getX() <= resizableCropView.f16267d.left - 30.0f) {
                                        if (motionEvent.getX() <= resizableCropView.f16267d.left + 30.0f) {
                                            if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                                if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                                    if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                        i17 = 0;
                                                    } else {
                                                        i17 = 0;
                                                    }
                                                } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                    i17 = 0;
                                                } else {
                                                    i17 = 0;
                                                }
                                            } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                                if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                    i17 = 0;
                                                } else {
                                                    i17 = 0;
                                                }
                                            } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                            if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                                if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                    i17 = 0;
                                                } else {
                                                    i17 = 0;
                                                }
                                            } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                            if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (motionEvent.getX() <= resizableCropView.f16267d.left + 30.0f) {
                                        if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                            if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                                if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                    i17 = 0;
                                                } else {
                                                    i17 = 0;
                                                }
                                            } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                            if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                        if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                            if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                        if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (motionEvent.getX() <= resizableCropView.f16267d.left - 30.0f) {
                                    if (motionEvent.getX() <= resizableCropView.f16267d.left + 30.0f) {
                                        if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                            if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                                if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                    i17 = 0;
                                                } else {
                                                    i17 = 0;
                                                }
                                            } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                            if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                        if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                            if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                        if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (motionEvent.getX() <= resizableCropView.f16267d.left + 30.0f) {
                                    if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                        if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                            if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                        if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                    if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                        if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                    if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                    i17 = 0;
                                } else {
                                    i17 = 0;
                                }
                            } else if (motionEvent.getX() <= resizableCropView.f16267d.left - dimensionPixelSize2) {
                                if (motionEvent.getX() <= resizableCropView.f16267d.left - 30.0f) {
                                    if (motionEvent.getX() <= resizableCropView.f16267d.left + 30.0f) {
                                        if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                            if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                                if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                    i17 = 0;
                                                } else {
                                                    i17 = 0;
                                                }
                                            } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                            if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                        if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                            if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                        if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (motionEvent.getX() <= resizableCropView.f16267d.left + 30.0f) {
                                    if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                        if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                            if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                        if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                    if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                        if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                    if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                    i17 = 0;
                                } else {
                                    i17 = 0;
                                }
                            } else if (motionEvent.getX() <= resizableCropView.f16267d.left - 30.0f) {
                                if (motionEvent.getX() <= resizableCropView.f16267d.left + 30.0f) {
                                    if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                        if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                            if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                        if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                    if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                        if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                    if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                    i17 = 0;
                                } else {
                                    i17 = 0;
                                }
                            } else if (motionEvent.getX() <= resizableCropView.f16267d.left + 30.0f) {
                                if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                    if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                        if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                    if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                    i17 = 0;
                                } else {
                                    i17 = 0;
                                }
                            } else if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                    if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                    i17 = 0;
                                } else {
                                    i17 = 0;
                                }
                            } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                    i17 = 0;
                                } else {
                                    i17 = 0;
                                }
                            } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                i17 = 0;
                            } else {
                                i17 = 0;
                            }
                        } else if (motionEvent.getX() <= resizableCropView.f16267d.right - dimensionPixelSize2) {
                            if (motionEvent.getX() <= resizableCropView.f16267d.left - dimensionPixelSize2) {
                                if (motionEvent.getX() <= resizableCropView.f16267d.left - 30.0f) {
                                    if (motionEvent.getX() <= resizableCropView.f16267d.left + 30.0f) {
                                        if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                            if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                                if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                    i17 = 0;
                                                } else {
                                                    i17 = 0;
                                                }
                                            } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                            if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                        if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                            if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                        if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (motionEvent.getX() <= resizableCropView.f16267d.left + 30.0f) {
                                    if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                        if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                            if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                        if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                    if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                        if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                    if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                    i17 = 0;
                                } else {
                                    i17 = 0;
                                }
                            } else if (motionEvent.getX() <= resizableCropView.f16267d.left - 30.0f) {
                                if (motionEvent.getX() <= resizableCropView.f16267d.left + 30.0f) {
                                    if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                        if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                            if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                        if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                    if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                        if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                    if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                    i17 = 0;
                                } else {
                                    i17 = 0;
                                }
                            } else if (motionEvent.getX() <= resizableCropView.f16267d.left + 30.0f) {
                                if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                    if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                        if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                    if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                    i17 = 0;
                                } else {
                                    i17 = 0;
                                }
                            } else if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                    if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                    i17 = 0;
                                } else {
                                    i17 = 0;
                                }
                            } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                    i17 = 0;
                                } else {
                                    i17 = 0;
                                }
                            } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                i17 = 0;
                            } else {
                                i17 = 0;
                            }
                        } else if (motionEvent.getX() <= resizableCropView.f16267d.left - dimensionPixelSize2) {
                            if (motionEvent.getX() <= resizableCropView.f16267d.left - 30.0f) {
                                if (motionEvent.getX() <= resizableCropView.f16267d.left + 30.0f) {
                                    if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                        if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                            if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                            }
                                        } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                        if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                    if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                        if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                    if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                    i17 = 0;
                                } else {
                                    i17 = 0;
                                }
                            } else if (motionEvent.getX() <= resizableCropView.f16267d.left + 30.0f) {
                                if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                    if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                        if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                    if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                    i17 = 0;
                                } else {
                                    i17 = 0;
                                }
                            } else if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                    if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                    i17 = 0;
                                } else {
                                    i17 = 0;
                                }
                            } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                    i17 = 0;
                                } else {
                                    i17 = 0;
                                }
                            } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                i17 = 0;
                            } else {
                                i17 = 0;
                            }
                        } else if (motionEvent.getX() <= resizableCropView.f16267d.left - 30.0f) {
                            if (motionEvent.getX() <= resizableCropView.f16267d.left + 30.0f) {
                                if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                    if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                        if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                            i17 = 0;
                                        } else {
                                            i17 = 0;
                                        }
                                    } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                    if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                    i17 = 0;
                                } else {
                                    i17 = 0;
                                }
                            } else if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                    if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                    i17 = 0;
                                } else {
                                    i17 = 0;
                                }
                            } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                    i17 = 0;
                                } else {
                                    i17 = 0;
                                }
                            } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                i17 = 0;
                            } else {
                                i17 = 0;
                            }
                        } else if (motionEvent.getX() <= resizableCropView.f16267d.left + 30.0f) {
                            if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                                if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                    if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                        i17 = 0;
                                    } else {
                                        i17 = 0;
                                    }
                                } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                    i17 = 0;
                                } else {
                                    i17 = 0;
                                }
                            } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                    i17 = 0;
                                } else {
                                    i17 = 0;
                                }
                            } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                i17 = 0;
                            } else {
                                i17 = 0;
                            }
                        } else if (motionEvent.getX() <= resizableCropView.f16267d.right - 30.0f) {
                            if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                                if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                    i17 = 0;
                                } else {
                                    i17 = 0;
                                }
                            } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                i17 = 0;
                            } else {
                                i17 = 0;
                            }
                        } else if (motionEvent.getY() > resizableCropView.f16267d.bottom - 30.0f) {
                            if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                                i17 = 0;
                            } else {
                                i17 = 0;
                            }
                        } else if (resizableCropView.f16267d.left + 30.0f < motionEvent.getX()) {
                            i17 = 0;
                        } else {
                            i17 = 0;
                        }
                        resizableCropView.f16277o2 = i17;
                        rawX = motionEvent.getRawX();
                        rawY = motionEvent.getRawY();
                        point = new Point();
                        if (i17 != 21) {
                            switch (i17) {
                                case 26:
                                    Rect rect6 = resizableCropView.f16267d;
                                    point.x = (int) (rect6.left - rawX);
                                    point.y = (int) (rect6.top - rawY);
                                    break;
                                case 27:
                                    Rect rect7 = resizableCropView.f16267d;
                                    point.x = (int) (rect7.right - rawX);
                                    point.y = (int) (rect7.top - rawY);
                                    break;
                                case 28:
                                    Rect rect8 = resizableCropView.f16267d;
                                    point.x = (int) (rect8.right - rawX);
                                    point.y = (int) (rect8.bottom - rawY);
                                    break;
                                case 29:
                                    Rect rect9 = resizableCropView.f16267d;
                                    point.x = (int) (rect9.left - rawX);
                                    point.y = (int) (rect9.bottom - rawY);
                                    break;
                                default:
                                    point.x = 0;
                                    point.y = 0;
                                    break;
                            }
                        } else {
                            Rect rect10 = resizableCropView.f16267d;
                            point.x = (int) (rect10.left - rawX);
                            point.y = (int) (rect10.top - rawY);
                        }
                        resizableCropView.f16271i2 = point.x;
                        resizableCropView.f16272j2 = point.y;
                        i11 = resizableCropView.f16277o2;
                        if (i11 == 21) {
                            switch (i11) {
                                case 26:
                                case 27:
                                case 28:
                                case 29:
                                    resizableCropView.f16146c.mo6523d(4);
                                    resizableCropView.f16146c.mo6526g(motionEvent.getX(), motionEvent.getY());
                                    break;
                            }
                            switch (resizableCropView.f16277o2) {
                                case 26:
                                    resizableCropView.f16269f.setPressed(true);
                                    break;
                                case 27:
                                    resizableCropView.f16281s.setPressed(true);
                                    break;
                                case 28:
                                    resizableCropView.f16263L.setPressed(true);
                                    break;
                                case 29:
                                    resizableCropView.f16262H.setPressed(true);
                                    break;
                            }
                        } else {
                            resizableCropView.f16278p2 = System.currentTimeMillis();
                        }
                    } else if (action2 == 1) {
                        Log.m6501a("ResizableCropView", "ResizableAreaView receives ACTION_UP or ACTION_CANCEL");
                        switch (resizableCropView.f16277o2) {
                            case 26:
                                resizableCropView.f16269f.setPressed(false);
                                break;
                            case 27:
                                resizableCropView.f16281s.setPressed(false);
                                break;
                            case 28:
                                resizableCropView.f16263L.setPressed(false);
                                break;
                            case 29:
                                resizableCropView.f16262H.setPressed(false);
                                break;
                        }
                        resizableCropView.f16277o2 = 0;
                        resizableCropView.setGestureExclusionRects(resizableCropView.f16267d);
                        resizableCropView.f16146c.mo6528i();
                    } else if (action2 != 2) {
                        if (action2 == 3) {
                            Log.m6501a("ResizableCropView", "ResizableAreaView receives ACTION_UP or ACTION_CANCEL");
                            switch (resizableCropView.f16277o2) {
                                case 26:
                                    resizableCropView.f16269f.setPressed(false);
                                    break;
                                case 27:
                                    resizableCropView.f16281s.setPressed(false);
                                    break;
                                case 28:
                                    resizableCropView.f16263L.setPressed(false);
                                    break;
                                case 29:
                                    resizableCropView.f16262H.setPressed(false);
                                    break;
                            }
                            resizableCropView.f16277o2 = 0;
                            resizableCropView.setGestureExclusionRects(resizableCropView.f16267d);
                            resizableCropView.f16146c.mo6528i();
                        }
                    } else if (System.currentTimeMillis() - resizableCropView.f16278p2 >= 80 && (((SmartClipMainService) resizableCropView.getSmartSelectEnv()).f15716c != SmartClipUtils.SelectMode.AGIF_MODE || ((i12 = resizableCropView.f16277o2) != 22 && i12 != 23 && i12 != 24 && i12 != 25 && i12 != 21))) {
                        Rect rect11 = resizableCropView.f16267d;
                        float fM7788l = rect11.left;
                        float rawY2 = rect11.top;
                        float fM7789m = rect11.right;
                        float fM7787k = rect11.bottom;
                        switch (resizableCropView.f16277o2) {
                            case 21:
                                float rawX2 = motionEvent.getRawX() + resizableCropView.f16271i2;
                                rawY2 = motionEvent.getRawY() + resizableCropView.f16272j2;
                                float fWidth = resizableCropView.f16267d.width() + rawX2;
                                float fHeight2 = resizableCropView.f16267d.height() + rawY2;
                                Rect rect12 = resizableCropView.f16276n2;
                                float f12 = rect12.left;
                                if (rawX2 < f12) {
                                    float fWidth2 = resizableCropView.f16267d.width() + f12;
                                    int i18 = resizableCropView.f16274l2;
                                    if (i18 + f12 > fWidth2) {
                                        f12 -= (i18 - resizableCropView.f16276n2.right) / 2.0f;
                                        fWidth2 = resizableCropView.f16267d.width() + f12;
                                    }
                                    fM7789m = fWidth2;
                                    rawX2 = f12;
                                } else {
                                    fM7789m = rect12.right;
                                    if (fWidth > fM7789m) {
                                        rawX2 = fM7789m - resizableCropView.f16267d.width();
                                        int i19 = resizableCropView.f16274l2;
                                        if (fM7789m - i19 < rawX2) {
                                            float f13 = ((i19 - resizableCropView.f16276n2.right) / 2.0f) + fM7789m;
                                            fM7789m = f13;
                                            rawX2 = f13 - resizableCropView.f16267d.width();
                                        }
                                    } else {
                                        fM7789m = fWidth;
                                    }
                                }
                                Rect rect13 = resizableCropView.f16276n2;
                                float f14 = rect13.top;
                                if (rawY2 >= f14) {
                                    fHeight = rect13.bottom;
                                    if (fHeight2 <= fHeight) {
                                        fM7788l = rawX2;
                                        fM7787k = fHeight2;
                                    } else {
                                        rawY2 = fHeight - resizableCropView.f16267d.height();
                                        int i21 = resizableCropView.f16275m2;
                                        if (fHeight - i21 < rawY2) {
                                            fHeight += (i21 - resizableCropView.f16276n2.bottom) / 2.0f;
                                            rawY2 = fHeight - resizableCropView.f16267d.height();
                                        }
                                        fM7788l = rawX2;
                                        fM7787k = fHeight;
                                    }
                                } else {
                                    float fHeight3 = resizableCropView.f16267d.height() + f14;
                                    int i22 = resizableCropView.f16275m2;
                                    if (i22 + f14 <= fHeight3) {
                                        fM7788l = rawX2;
                                        fM7787k = fHeight3;
                                        rawY2 = f14;
                                    } else {
                                        rawY2 = f14 - ((i22 - resizableCropView.f16276n2.bottom) / 2.0f);
                                        fHeight = resizableCropView.f16267d.height() + rawY2;
                                        fM7788l = rawX2;
                                        fM7787k = fHeight;
                                    }
                                }
                                break;
                            case 22:
                                fM7788l = resizableCropView.m7788l(motionEvent.getRawX(), fM7789m);
                                break;
                            case 23:
                                rawY2 = resizableCropView.m7790n(motionEvent.getRawY(), fM7787k);
                                break;
                            case 24:
                                fM7789m = resizableCropView.m7789m(fM7788l, motionEvent.getRawX());
                                break;
                            case 25:
                                fM7787k = resizableCropView.m7787k(rawY2, motionEvent.getRawY());
                                break;
                            case 26:
                                fM7788l = resizableCropView.m7788l(motionEvent.getRawX() + resizableCropView.f16271i2, fM7789m);
                                rawY2 = resizableCropView.m7790n(motionEvent.getRawY() + resizableCropView.f16272j2, fM7787k);
                                resizableCropView.f16146c.m6529j(fM7788l, rawY2);
                                break;
                            case 27:
                                fM7789m = resizableCropView.m7789m(fM7788l, motionEvent.getRawX() + resizableCropView.f16271i2);
                                rawY2 = resizableCropView.m7790n(motionEvent.getRawY() + resizableCropView.f16272j2, fM7787k);
                                resizableCropView.f16146c.m6529j(fM7789m, rawY2);
                                break;
                            case 28:
                                fM7789m = resizableCropView.m7789m(fM7788l, motionEvent.getRawX() + resizableCropView.f16271i2);
                                fM7787k = resizableCropView.m7787k(rawY2, motionEvent.getRawY() + resizableCropView.f16272j2);
                                resizableCropView.f16146c.m6529j(fM7789m, fM7787k);
                                break;
                            case 29:
                                fM7788l = resizableCropView.m7788l(motionEvent.getRawX() + resizableCropView.f16271i2, fM7789m);
                                fM7787k = resizableCropView.m7787k(rawY2, motionEvent.getRawY() + resizableCropView.f16272j2);
                                resizableCropView.f16146c.m6529j(fM7788l, fM7787k);
                                break;
                        }
                        resizableCropView.f16267d.set((int) fM7788l, (int) rawY2, (int) fM7789m, (int) fM7787k);
                        resizableCropView.mo7762q();
                        Handler handler = resizableCropView.f16289z2;
                        RunnableC7272e runnableC7272e = resizableCropView.f16257A2;
                        handler.removeCallbacks(runnableC7272e);
                        handler.post(runnableC7272e);
                        Rect rect14 = resizableCropView.f16267d;
                        resizableCropView.f16260D2.mo6216f(rect14.right - rect14.left, rect14.bottom - rect14.top);
                    }
                }
                return true;
            case 15:
                AnnotationView annotationView = (AnnotationView) obj;
                annotationView.getClass();
                if (motionEvent.getAction() == 0) {
                    ScreenRecorderController screenRecorderController = (ScreenRecorderController) annotationView.f14456h;
                    if (screenRecorderController.f13928f.f14546e.getVisibility() == 0) {
                        screenRecorderController.f13928f.m7244h();
                        screenRecorderController.f13928f.m7230E();
                    }
                }
                return false;
            case 16:
                CaptureTextExtractionActivity captureTextExtractionActivity = (CaptureTextExtractionActivity) obj;
                int i23 = CaptureTextExtractionActivity.f14650R2;
                if (motionEvent.getAction() == 0) {
                    captureTextExtractionActivity.m7267E();
                    ((FrameLayout) captureTextExtractionActivity.findViewById(R.id.layout_toast_touch_highlight)).removeAllViews();
                }
                return false;
            case 17:
                MainUiViewForScreenWrite mainUiViewForScreenWrite = (MainUiViewForScreenWrite) obj;
                int i24 = MainUiViewForScreenWrite.f14706P2;
                mainUiViewForScreenWrite.getClass();
                if (motionEvent.getAction() == 1) {
                    Log.m6504d("MainUiViewForScreenWrite", "setupActionListener : Touch up event arrived to base layout");
                    if (NavigationBarUtils.m6740f(mainUiViewForScreenWrite.getContext())) {
                        mainUiViewForScreenWrite.m7280A();
                    }
                }
                return true;
            default:
                ScreenshotToolbarContainerController screenshotToolbarContainerController = (ScreenshotToolbarContainerController) obj;
                OnToolbarOperateListener onToolbarOperateListener = screenshotToolbarContainerController.f15251o;
                if (motionEvent.getAction() == 1) {
                    Log.m6504d("ScreenshotToolbarContainerController", "setupActionListener : Touch up event arrived to base layout");
                    if (screenshotToolbarContainerController.f15260x != null) {
                        screenshotToolbarContainerController.m7451a();
                        onToolbarOperateListener.mo7315e(3500);
                    } else if (onToolbarOperateListener.mo7311a(true)) {
                        HashMap map2 = SamsungAnalyticsUtils.f13370a;
                        SmartCaptureSamsungAnalyticsUtils.m6196b("340", "3408", "Empty");
                        screenshotToolbarContainerController.m7451a();
                    }
                }
                return true;
        }
    }
}
