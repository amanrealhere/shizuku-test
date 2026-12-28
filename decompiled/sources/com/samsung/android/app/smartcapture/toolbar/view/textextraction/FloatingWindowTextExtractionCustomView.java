package com.samsung.android.app.smartcapture.toolbar.view.textextraction;

import af.C0254l;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ImageDecoder;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.pinscreen.controller.text.FloatingWindowTextExtraction;
import com.samsung.android.app.smartcapture.pinscreen.controller.text.TextExtractionHelper;
import com.samsung.android.app.smartcapture.pinscreen.controller.text.TextExtractionHelper$toggleTextExtraction$4;
import java.io.IOException;
import kotlin.jvm.internal.AbstractC6405j;
import mh.RunnableC7272e;

/* JADX INFO: loaded from: classes.dex */
public class FloatingWindowTextExtractionCustomView extends ImageView {

    /* JADX INFO: renamed from: H */
    public boolean f17783H;

    /* JADX INFO: renamed from: L */
    public float f17784L;

    /* JADX INFO: renamed from: M */
    public float f17785M;

    /* JADX INFO: renamed from: Q */
    public final RectF f17786Q;

    /* JADX INFO: renamed from: V1 */
    public TextData f17787V1;

    /* JADX INFO: renamed from: a */
    public Context f17788a;

    /* JADX INFO: renamed from: b */
    public TextExtractionDrawHelper f17789b;

    /* JADX INFO: renamed from: c */
    public Bitmap f17790c;

    /* JADX INFO: renamed from: d */
    public final RectF f17791d;

    /* JADX INFO: renamed from: e */
    public Uri f17792e;

    /* JADX INFO: renamed from: f */
    public CheckForLongPress f17793f;

    /* JADX INFO: renamed from: h2 */
    public OnSelectionHandleListener f17794h2;

    /* JADX INFO: renamed from: i2 */
    public boolean f17795i2;

    /* JADX INFO: renamed from: j2 */
    public OnTouchUpListener f17796j2;

    /* JADX INFO: renamed from: s */
    public boolean f17797s;

    public final class CheckForLongPress implements Runnable {
        public CheckForLongPress() {
            Log.m6501a("FloatingWindowTextExtractionCustomView", "create CheckForLongPress");
        }

        @Override // java.lang.Runnable
        public final void run() {
            FloatingWindowTextExtractionCustomView.this.f17797s = true;
        }
    }

    public interface OnSelectionHandleListener {
    }

    public interface OnTouchUpListener {
    }

    public FloatingWindowTextExtractionCustomView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17789b = null;
        this.f17791d = new RectF();
        this.f17784L = 0.0f;
        this.f17785M = 0.0f;
        this.f17786Q = new RectF();
        this.f17787V1 = null;
        this.f17795i2 = false;
        this.f17788a = context;
    }

    private Bitmap getBitmapFromUri() {
        try {
            return ImageDecoder.decodeBitmap(ImageDecoder.createSource(this.f17788a.getContentResolver(), this.f17792e));
        } catch (IOException e2) {
            Log.m6502b("FloatingWindowTextExtractionCustomView", "getBitmapFromUri, Exception occurred : " + e2);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m8339a() {
        Bitmap bitmapFromUri = getBitmapFromUri();
        this.f17790c = bitmapFromUri;
        Rect rect = new Rect();
        getDrawable().copyBounds(rect);
        RectF rectF = new RectF(rect);
        getImageMatrix().mapRect(rectF);
        rectF.round(rect);
        if (bitmapFromUri != null) {
            Log.m6504d("FloatingWindowTextExtractionCustomView", "bitmap rect=" + rect + " original bitmap size:" + bitmapFromUri.getWidth() + "x" + bitmapFromUri.getHeight());
        } else {
            Log.m6504d("FloatingWindowTextExtractionCustomView", "bitmap rect=" + rect + " original bitmap is null");
        }
        float f11 = rect.left;
        RectF rectF2 = this.f17791d;
        rectF2.left = f11;
        rectF2.top = rect.top;
        rectF2.right = rect.right;
        rectF2.bottom = rect.bottom;
        this.f17786Q.set(rectF2);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        TextExtractionDrawHelper textExtractionDrawHelper = this.f17789b;
        if (textExtractionDrawHelper != null) {
            textExtractionDrawHelper.drawSelection(canvas);
        }
        super.dispatchDraw(canvas);
    }

    public TextExtractionDrawHelper getTextExtractionHelper() {
        return this.f17789b;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        Log.m6504d("FloatingWindowTextExtractionCustomView", "onConfigurationChanged orientation=" + configuration.orientation);
        super.onConfigurationChanged(configuration);
        TextExtractionDrawHelper textExtractionDrawHelper = this.f17789b;
        if (textExtractionDrawHelper != null) {
            textExtractionDrawHelper.onConfigurationChanged();
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
        if (this.f17787V1 != null && this.f17790c != null) {
            m8339a();
            Bitmap bitmap = this.f17790c;
            if (bitmap != null) {
                this.f17789b.setBitmap(bitmap, true);
                post(new RunnableC7272e(16, this));
            }
        }
        super.onLayout(z9, i11, i12, i13, i14);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x006b  */
    /* JADX WARN: Code duplicated, block: B:31:0x006f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0073  */
    /* JADX WARN: Code duplicated, block: B:36:0x007a  */
    /* JADX WARN: Code duplicated, block: B:37:0x007d  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:51:0x0102  */
    /* JADX WARN: Code duplicated, block: B:53:0x0112  */
    /* JADX WARN: Code duplicated, block: B:54:0x0121  */
    /* JADX WARN: Code duplicated, block: B:57:0x0128  */
    /* JADX WARN: Code duplicated, block: B:60:0x0141  */
    /* JADX WARN: Code duplicated, block: B:62:0x0152  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zStartTextSelectionWithCoordinate;
        TextExtractionHelper textExtractionHelper;
        CheckForLongPress checkForLongPress;
        TextExtractionHelper textExtractionHelper2;
        View view;
        FrameLayout.LayoutParams layoutParams;
        TextExtractionHelper textExtractionHelper3;
        TextExtractionDrawHelper textExtractionDrawHelper = this.f17789b;
        if (textExtractionDrawHelper != null) {
            boolean zHandleTouchEvent = textExtractionDrawHelper.handleTouchEvent(motionEvent);
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.f17797s = false;
                this.f17784L = motionEvent.getX();
                this.f17785M = motionEvent.getY();
                if (zHandleTouchEvent) {
                    zStartTextSelectionWithCoordinate = false;
                } else {
                    zStartTextSelectionWithCoordinate = this.f17789b.startTextSelectionWithCoordinate(motionEvent.getX(), motionEvent.getY(), false);
                }
                this.f17797s = false;
                if (this.f17793f == null) {
                    this.f17793f = new CheckForLongPress();
                }
                postDelayed(this.f17793f, ViewConfiguration.getLongPressTimeout());
                if (this.f17789b.isSelectionHandlePressed()) {
                    TextExtractionHelper$toggleTextExtraction$4 textExtractionHelper$toggleTextExtraction$4 = FloatingWindowTextExtraction.this.f13674h;
                    AbstractC6405j.m14275c(textExtractionHelper$toggleTextExtraction$4);
                    textExtractionHelper = textExtractionHelper$toggleTextExtraction$4.f13743a;
                    if (textExtractionHelper.f13735s) {
                        textExtractionHelper.f13721e.invoke(4);
                    }
                    this.f17795i2 = true;
                }
            } else if (actionMasked == 1) {
                if (!this.f17797s) {
                    checkForLongPress = this.f17793f;
                    if (checkForLongPress != null) {
                        removeCallbacks(checkForLongPress);
                    }
                    if (this.f17783H) {
                        this.f17783H = false;
                    } else {
                        this.f17789b.startBarcodeSelection(motionEvent.getX(), motionEvent.getY());
                        this.f17789b.startTextSelectionWithCoordinate(motionEvent.getX(), motionEvent.getY(), false);
                    }
                    C0254l c0254l = ((FloatingWindowTextExtraction) ((C0254l) this.f17796j2).f754b).f13675i;
                    AbstractC6405j.m14275c(c0254l);
                    textExtractionHelper2 = (TextExtractionHelper) c0254l.f754b;
                    if (textExtractionHelper2.f13735s) {
                        textExtractionHelper2.f13720d.invoke();
                    }
                    if (this.f17795i2) {
                        TextExtractionHelper$toggleTextExtraction$4 textExtractionHelper$toggleTextExtraction$5 = FloatingWindowTextExtraction.this.f13674h;
                        AbstractC6405j.m14275c(textExtractionHelper$toggleTextExtraction$5);
                        view = textExtractionHelper$toggleTextExtraction$5.f13744b;
                        layoutParams = textExtractionHelper$toggleTextExtraction$5.f13745c;
                        textExtractionHelper3 = textExtractionHelper$toggleTextExtraction$5.f13743a;
                        if (textExtractionHelper3.f13735s) {
                            if (textExtractionHelper3.m6983c(view, layoutParams)) {
                                int dimensionPixelSize = textExtractionHelper3.f13717a.getResources().getDimensionPixelSize(R.dimen.pin_ui_floating_menu_container_height);
                                int bottom = textExtractionHelper3.f13719c.getThumbFrameView().getBottom();
                                Rect rect = textExtractionHelper3.f13727k;
                                AbstractC6405j.m14275c(rect);
                                layoutParams.bottomMargin = (bottom - rect.top) - dimensionPixelSize;
                                view.setLayoutParams(layoutParams);
                            }
                            textExtractionHelper3.f13721e.invoke(0);
                        }
                        this.f17795i2 = false;
                    }
                }
                zStartTextSelectionWithCoordinate = false;
            } else {
                if (actionMasked == 2) {
                    float x2 = motionEvent.getX();
                    float y6 = motionEvent.getY();
                    int iAbs = (int) Math.abs(this.f17784L - x2);
                    int iAbs2 = (int) Math.abs(this.f17785M - y6);
                    int scaledTouchSlop = ViewConfiguration.get(this.f17788a).getScaledTouchSlop();
                    if ((iAbs >= scaledTouchSlop || iAbs2 >= scaledTouchSlop) && !this.f17797s) {
                        CheckForLongPress checkForLongPress2 = this.f17793f;
                        if (checkForLongPress2 != null) {
                            removeCallbacks(checkForLongPress2);
                        }
                        this.f17783H = true;
                    }
                    if (this.f17797s) {
                        zStartTextSelectionWithCoordinate = this.f17789b.startTextSelectionWithCoordinate(motionEvent.getX(), motionEvent.getY(), true);
                        this.f17797s = false;
                    }
                } else if (actionMasked == 3) {
                    if (!this.f17797s) {
                        checkForLongPress = this.f17793f;
                        if (checkForLongPress != null) {
                            removeCallbacks(checkForLongPress);
                        }
                        if (this.f17783H) {
                            this.f17783H = false;
                        } else {
                            this.f17789b.startBarcodeSelection(motionEvent.getX(), motionEvent.getY());
                            this.f17789b.startTextSelectionWithCoordinate(motionEvent.getX(), motionEvent.getY(), false);
                        }
                        C0254l c0254l2 = ((FloatingWindowTextExtraction) ((C0254l) this.f17796j2).f754b).f13675i;
                        AbstractC6405j.m14275c(c0254l2);
                        textExtractionHelper2 = (TextExtractionHelper) c0254l2.f754b;
                        if (textExtractionHelper2.f13735s) {
                            textExtractionHelper2.f13720d.invoke();
                        }
                        if (this.f17795i2) {
                            TextExtractionHelper$toggleTextExtraction$4 textExtractionHelper$toggleTextExtraction$6 = FloatingWindowTextExtraction.this.f13674h;
                            AbstractC6405j.m14275c(textExtractionHelper$toggleTextExtraction$6);
                            view = textExtractionHelper$toggleTextExtraction$6.f13744b;
                            layoutParams = textExtractionHelper$toggleTextExtraction$6.f13745c;
                            textExtractionHelper3 = textExtractionHelper$toggleTextExtraction$6.f13743a;
                            if (textExtractionHelper3.f13735s) {
                                if (textExtractionHelper3.m6983c(view, layoutParams)) {
                                    int dimensionPixelSize2 = textExtractionHelper3.f13717a.getResources().getDimensionPixelSize(R.dimen.pin_ui_floating_menu_container_height);
                                    int bottom2 = textExtractionHelper3.f13719c.getThumbFrameView().getBottom();
                                    Rect rect2 = textExtractionHelper3.f13727k;
                                    AbstractC6405j.m14275c(rect2);
                                    layoutParams.bottomMargin = (bottom2 - rect2.top) - dimensionPixelSize2;
                                    view.setLayoutParams(layoutParams);
                                }
                                textExtractionHelper3.f13721e.invoke(0);
                            }
                            this.f17795i2 = false;
                        }
                    }
                } else if (actionMasked == 5) {
                    this.f17797s = false;
                    this.f17784L = motionEvent.getX();
                    this.f17785M = motionEvent.getY();
                    if (zHandleTouchEvent) {
                        zStartTextSelectionWithCoordinate = this.f17789b.startTextSelectionWithCoordinate(motionEvent.getX(), motionEvent.getY(), false);
                    } else {
                        zStartTextSelectionWithCoordinate = false;
                    }
                    this.f17797s = false;
                    if (this.f17793f == null) {
                        this.f17793f = new CheckForLongPress();
                    }
                    postDelayed(this.f17793f, ViewConfiguration.getLongPressTimeout());
                    if (this.f17789b.isSelectionHandlePressed()) {
                        TextExtractionHelper$toggleTextExtraction$4 textExtractionHelper$toggleTextExtraction$7 = FloatingWindowTextExtraction.this.f13674h;
                        AbstractC6405j.m14275c(textExtractionHelper$toggleTextExtraction$7);
                        textExtractionHelper = textExtractionHelper$toggleTextExtraction$7.f13743a;
                        if (textExtractionHelper.f13735s) {
                            textExtractionHelper.f13721e.invoke(4);
                        }
                        this.f17795i2 = true;
                    }
                } else if (actionMasked == 6) {
                    if (!this.f17797s) {
                        checkForLongPress = this.f17793f;
                        if (checkForLongPress != null) {
                            removeCallbacks(checkForLongPress);
                        }
                        if (this.f17783H) {
                            this.f17783H = false;
                        } else {
                            this.f17789b.startBarcodeSelection(motionEvent.getX(), motionEvent.getY());
                            this.f17789b.startTextSelectionWithCoordinate(motionEvent.getX(), motionEvent.getY(), false);
                        }
                        C0254l c0254l3 = ((FloatingWindowTextExtraction) ((C0254l) this.f17796j2).f754b).f13675i;
                        AbstractC6405j.m14275c(c0254l3);
                        textExtractionHelper2 = (TextExtractionHelper) c0254l3.f754b;
                        if (textExtractionHelper2.f13735s) {
                            textExtractionHelper2.f13720d.invoke();
                        }
                        if (this.f17795i2) {
                            TextExtractionHelper$toggleTextExtraction$4 textExtractionHelper$toggleTextExtraction$8 = FloatingWindowTextExtraction.this.f13674h;
                            AbstractC6405j.m14275c(textExtractionHelper$toggleTextExtraction$8);
                            view = textExtractionHelper$toggleTextExtraction$8.f13744b;
                            layoutParams = textExtractionHelper$toggleTextExtraction$8.f13745c;
                            textExtractionHelper3 = textExtractionHelper$toggleTextExtraction$8.f13743a;
                            if (textExtractionHelper3.f13735s) {
                                if (textExtractionHelper3.m6983c(view, layoutParams)) {
                                    int dimensionPixelSize3 = textExtractionHelper3.f13717a.getResources().getDimensionPixelSize(R.dimen.pin_ui_floating_menu_container_height);
                                    int bottom3 = textExtractionHelper3.f13719c.getThumbFrameView().getBottom();
                                    Rect rect3 = textExtractionHelper3.f13727k;
                                    AbstractC6405j.m14275c(rect3);
                                    layoutParams.bottomMargin = (bottom3 - rect3.top) - dimensionPixelSize3;
                                    view.setLayoutParams(layoutParams);
                                }
                                textExtractionHelper3.f13721e.invoke(0);
                            }
                            this.f17795i2 = false;
                        }
                    }
                }
                zStartTextSelectionWithCoordinate = false;
            }
            if (zStartTextSelectionWithCoordinate || this.f17797s || zHandleTouchEvent) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final boolean performLongClick(float f11, float f12) {
        return true;
    }

    public void setHostContext(Context context) {
        this.f17788a = context;
    }

    public void setOnTouchUpListener(OnTouchUpListener onTouchUpListener) {
        this.f17796j2 = onTouchUpListener;
    }

    public void setSelectionHandleListener(OnSelectionHandleListener onSelectionHandleListener) {
        this.f17794h2 = onSelectionHandleListener;
    }
}
