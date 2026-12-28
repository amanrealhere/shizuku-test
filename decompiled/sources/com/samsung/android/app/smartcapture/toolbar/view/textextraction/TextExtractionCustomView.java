package com.samsung.android.app.smartcapture.toolbar.view.textextraction;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ImageDecoder;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.ViewConfiguration;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.samsung.android.app.sdk.deepsky.barcode.result.Barcode;
import com.samsung.android.app.sdk.deepsky.textextraction.TextExtractionProvider;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.TranslateLanguageListener;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.image.ImageUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.solution.solutionadapter.barcode.BarcodeProviderWrapper;
import com.samsung.android.app.smartcapture.toolbar.model.TextExtractionConfiguration;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import p398ql.C8594a;

/* JADX INFO: loaded from: classes.dex */
public class TextExtractionCustomView extends ImageView {

    /* JADX INFO: renamed from: t2 */
    public static final /* synthetic */ int f17799t2 = 0;

    /* JADX INFO: renamed from: H */
    public CheckForLongPress f17800H;

    /* JADX INFO: renamed from: L */
    public boolean f17801L;

    /* JADX INFO: renamed from: M */
    public boolean f17802M;

    /* JADX INFO: renamed from: Q */
    public float f17803Q;

    /* JADX INFO: renamed from: V1 */
    public float f17804V1;

    /* JADX INFO: renamed from: a */
    public Activity f17805a;

    /* JADX INFO: renamed from: b */
    public final Context f17806b;

    /* JADX INFO: renamed from: c */
    public TextExtractionDrawHelper f17807c;

    /* JADX INFO: renamed from: d */
    public Bitmap f17808d;

    /* JADX INFO: renamed from: e */
    public final RectF f17809e;

    /* JADX INFO: renamed from: f */
    public Uri f17810f;

    /* JADX INFO: renamed from: h2 */
    public float f17811h2;

    /* JADX INFO: renamed from: i2 */
    public float f17812i2;

    /* JADX INFO: renamed from: j2 */
    public final ScaleGestureDetector f17813j2;

    /* JADX INFO: renamed from: k2 */
    public final PointF f17814k2;

    /* JADX INFO: renamed from: l2 */
    public final RectF f17815l2;

    /* JADX INFO: renamed from: m2 */
    public boolean f17816m2;

    /* JADX INFO: renamed from: n2 */
    public boolean f17817n2;

    /* JADX INFO: renamed from: o2 */
    public boolean f17818o2;

    /* JADX INFO: renamed from: p2 */
    public float f17819p2;

    /* JADX INFO: renamed from: q2 */
    public float f17820q2;

    /* JADX INFO: renamed from: r2 */
    public TextData f17821r2;

    /* JADX INFO: renamed from: s */
    public Handler f17822s;

    /* JADX INFO: renamed from: s2 */
    public Runnable f17823s2;

    public final class CheckForLongPress implements Runnable {
        public CheckForLongPress() {
            Log.m6501a("TextExtractionCustomView", "create CheckForLongPress");
        }

        @Override // java.lang.Runnable
        public final void run() {
            StringBuilder sb2 = new StringBuilder("CheckForLongPress run mLastMotionX=");
            TextExtractionCustomView textExtractionCustomView = TextExtractionCustomView.this;
            sb2.append(textExtractionCustomView.f17803Q);
            sb2.append(" mLastMotionY=");
            sb2.append(textExtractionCustomView.f17804V1);
            Log.m6501a("TextExtractionCustomView", sb2.toString());
            if (textExtractionCustomView.f17818o2) {
                return;
            }
            textExtractionCustomView.performLongClick(textExtractionCustomView.f17803Q, textExtractionCustomView.f17804V1);
            textExtractionCustomView.f17801L = true;
        }
    }

    public TextExtractionCustomView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17805a = null;
        this.f17809e = new RectF();
        this.f17802M = false;
        this.f17803Q = 0.0f;
        this.f17804V1 = 0.0f;
        this.f17812i2 = 1.0f;
        this.f17814k2 = new PointF();
        this.f17815l2 = new RectF();
        this.f17816m2 = false;
        this.f17817n2 = false;
        this.f17818o2 = false;
        this.f17819p2 = 0.0f;
        this.f17820q2 = 0.0f;
        this.f17821r2 = null;
        this.f17823s2 = null;
        this.f17806b = context;
        this.f17813j2 = new ScaleGestureDetector(context, new ScaleGestureDetector.OnScaleGestureListener() { // from class: com.samsung.android.app.smartcapture.toolbar.view.textextraction.TextExtractionCustomView.1
            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
                TextExtractionCustomView textExtractionCustomView = TextExtractionCustomView.this;
                textExtractionCustomView.f17812i2 = scaleGestureDetector.getScaleFactor() * textExtractionCustomView.f17812i2;
                android.util.Log.i("TextExtractionCustomView", "onScale: mScaleFactor=" + textExtractionCustomView.f17812i2);
                textExtractionCustomView.f17812i2 = Math.max(1.0f, Math.min(textExtractionCustomView.f17812i2, 5.0f));
                textExtractionCustomView.setScaleX(textExtractionCustomView.f17812i2);
                textExtractionCustomView.setScaleY(textExtractionCustomView.f17812i2);
                return false;
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
                Log.m6504d("TextExtractionCustomView", "onScaleBegin()");
                TextExtractionCustomView.this.f17807c.setOnScaleState(1);
                return true;
            }

            @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
            public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
                Log.m6504d("TextExtractionCustomView", "onScaleEnd()");
                TextExtractionCustomView textExtractionCustomView = TextExtractionCustomView.this;
                textExtractionCustomView.f17807c.setOnScaleState(0);
                textExtractionCustomView.f17816m2 = true;
            }
        });
    }

    private Bitmap getBitmapFromUri() {
        Bitmap bitmapDecodeBitmap = null;
        try {
            bitmapDecodeBitmap = ImageDecoder.decodeBitmap(ImageDecoder.createSource(this.f17806b.getContentResolver(), this.f17810f), new C8594a());
            Log.m6506f("TextExtractionCustomView", "Bitmap is created, and bitmap's config is :" + bitmapDecodeBitmap.getConfig().toString());
            return bitmapDecodeBitmap;
        } catch (IOException e2) {
            Log.m6502b("TextExtractionCustomView", "getBitmapFromUri, Exception occurred : " + e2);
            return bitmapDecodeBitmap;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m8340a(int i11, int i12) {
        RectF rectF = this.f17809e;
        if (rectF.width() >= i11 || rectF.height() >= i12) {
            if (this.f17802M) {
                return;
            }
            this.f17802M = true;
            this.f17807c.setBitmap(this.f17808d, true);
            return;
        }
        if (this.f17802M) {
            this.f17802M = false;
            this.f17807c.setBitmap(this.f17808d, false);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m8341b(TextExtractionConfiguration textExtractionConfiguration) {
        StringBuilder sb2 = new StringBuilder("initTextExtractionDrawHelper() uri=");
        Uri uri = textExtractionConfiguration.f17716a;
        sb2.append(uri);
        Log.m6504d("TextExtractionCustomView", sb2.toString());
        this.f17810f = uri;
        this.f17821r2 = textExtractionConfiguration.f17717b;
        this.f17802M = "capture".equals(textExtractionConfiguration.f17718c);
        m8342c();
        Context context = this.f17806b;
        TextExtractionDrawHelper textExtractionDrawHelper = TextExtractionProvider.with(context).getTextExtraction().getTextExtractionDrawHelper(this.f17805a);
        this.f17807c = textExtractionDrawHelper;
        textExtractionDrawHelper.init(this);
        HashMap map = DeviceUtils.f12964a;
        if (Rune.f13046b) {
            LinearLayout linearLayout = (LinearLayout) this.f17805a.findViewById(R.id.capsule_layout);
            LinearLayout linearLayout2 = (LinearLayout) this.f17805a.findViewById(R.id.capsule_language_layout);
            this.f17807c.initCapsuleLayout(linearLayout);
            this.f17807c.getTranslateLangHelper().initLayout(linearLayout2);
            this.f17807c.getTranslateLangHelper().setListener(new TranslateLanguageListener() { // from class: com.samsung.android.app.smartcapture.toolbar.view.textextraction.TextExtractionCustomView.2
                @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.TranslateLanguageListener
                public final void onCodeClicked() {
                    Runnable runnable = TextExtractionCustomView.this.f17823s2;
                    if (runnable != null) {
                        runnable.run();
                    }
                }

                @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.TranslateLanguageListener
                public final void onSourceExpanded() {
                }

                @Override // com.samsung.android.app.sdk.deepsky.textextraction.translate.TranslateLanguageListener
                public final void onTargetExpanded() {
                }
            });
        }
        this.f17807c.setBitmap(this.f17808d, this.f17802M);
        this.f17807c.setBitmapRect(this.f17809e);
        Bitmap bitmapM6472i = ImageUtils.m6472i(textExtractionConfiguration.f17719d);
        if (bitmapM6472i != null) {
            BarcodeProviderWrapper.f16970a.getClass();
            List<Barcode> listM8048a = BarcodeProviderWrapper.m8048a(context, bitmapM6472i, 1);
            bitmapM6472i.recycle();
            if (listM8048a.isEmpty()) {
                this.f17807c.setTextData(this.f17821r2);
            } else {
                this.f17807c.setTextData(this.f17821r2);
                this.f17807c.setBarcodeList(listM8048a);
            }
        } else {
            this.f17807c.setTextData(this.f17821r2);
        }
        m8340a(getWidth(), getHeight());
        this.f17822s = new Handler();
        this.f17811h2 = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    /* JADX INFO: renamed from: c */
    public final void m8342c() {
        Bitmap bitmapFromUri = getBitmapFromUri();
        this.f17808d = bitmapFromUri;
        Rect rect = new Rect();
        getDrawable().copyBounds(rect);
        RectF rectF = new RectF(rect);
        getImageMatrix().mapRect(rectF);
        rectF.round(rect);
        if (bitmapFromUri != null) {
            Log.m6504d("TextExtractionCustomView", "bitmap rect=" + rect + " original bitmap size:" + bitmapFromUri.getWidth() + "x" + bitmapFromUri.getHeight());
        } else {
            Log.m6504d("TextExtractionCustomView", "bitmap rect=" + rect + " original bitmap is null");
        }
        float f11 = rect.left;
        RectF rectF2 = this.f17809e;
        rectF2.left = f11;
        rectF2.top = rect.top;
        rectF2.right = rect.right;
        rectF2.bottom = rect.bottom;
        this.f17815l2.set(rectF2);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        TextExtractionDrawHelper textExtractionDrawHelper = this.f17807c;
        if (textExtractionDrawHelper != null) {
            textExtractionDrawHelper.drawSelection(canvas);
        }
        super.dispatchDraw(canvas);
    }

    public TextExtractionDrawHelper getTextExtractionHelper() {
        return this.f17807c;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        TextExtractionDrawHelper textExtractionDrawHelper;
        Log.m6504d("TextExtractionCustomView", "onConfigurationChanged orientation=" + configuration.orientation);
        HashMap map = DeviceUtils.f12964a;
        if (Rune.f13046b && (textExtractionDrawHelper = this.f17807c) != null) {
            textExtractionDrawHelper.onConfigurationChanged();
        }
        super.onConfigurationChanged(configuration);
    }

    @Override // android.view.View
    public final void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
        if (this.f17821r2 != null) {
            m8342c();
            m8340a(i13 - i11, i14 - i12);
            this.f17807c.updateTextSelection(this.f17809e);
        }
        super.onLayout(z9, i11, i12, i13, i14);
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0126  */
    /* JADX WARN: Code duplicated, block: B:60:0x012a  */
    /* JADX WARN: Code duplicated, block: B:67:0x0139  */
    /* JADX WARN: Code duplicated, block: B:68:0x013c  */
    /* JADX WARN: Code duplicated, block: B:70:0x0140  */
    /* JADX WARN: Code duplicated, block: B:73:0x015e  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        CheckForLongPress checkForLongPress;
        Handler handler;
        Handler handler2;
        Handler handler3;
        boolean z9 = false;
        if (this.f17807c == null) {
            return false;
        }
        if (!this.f17801L) {
            this.f17813j2.onTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        PointF pointF = this.f17814k2;
        if (actionMasked != 0) {
            RectF rectF = this.f17809e;
            RectF rectF2 = this.f17815l2;
            if (actionMasked == 1) {
                if (!this.f17801L) {
                    checkForLongPress = this.f17800H;
                    if (checkForLongPress != null && (handler = this.f17822s) != null) {
                        handler.removeCallbacks(checkForLongPress);
                    }
                    if (this.f17816m2) {
                        this.f17816m2 = false;
                    } else if (!this.f17818o2) {
                        this.f17807c.startBarcodeSelection(motionEvent.getX(), motionEvent.getY());
                        this.f17807c.startTextSelectionWithCoordinate(motionEvent.getX(), motionEvent.getY(), false);
                    }
                }
                if (this.f17818o2) {
                    this.f17818o2 = false;
                    this.f17807c.setOnTranslationState(0);
                }
                float f11 = rectF.left;
                float f12 = this.f17812i2;
                rectF2.set(f11 * f12, rectF.top * f12, rectF.right * f12, rectF.bottom * f12);
            } else if (actionMasked == 2) {
                float x2 = motionEvent.getX();
                float y6 = motionEvent.getY();
                int iAbs = Math.abs((int) (this.f17803Q - x2));
                int iAbs2 = Math.abs((int) (this.f17804V1 - y6));
                float f13 = iAbs;
                float f14 = this.f17811h2;
                if ((f13 >= f14 || iAbs2 >= f14) && !this.f17801L) {
                    CheckForLongPress checkForLongPress2 = this.f17800H;
                    if (checkForLongPress2 != null && (handler2 = this.f17822s) != null) {
                        handler2.removeCallbacks(checkForLongPress2);
                    }
                    this.f17816m2 = true;
                    this.f17818o2 = true;
                    this.f17807c.setOnTranslationState(1);
                }
                if (!this.f17817n2) {
                    float rawX = motionEvent.getRawX();
                    float rawY = motionEvent.getRawY();
                    float f15 = rectF.left;
                    float f16 = this.f17812i2;
                    rectF2.set(f15 * f16, rectF.top * f16, rectF.right * f16, rectF.bottom * f16);
                    this.f17807c.setScaleFactor(this.f17812i2);
                    float f17 = pointF.x + rawX;
                    float f18 = pointF.y + rawY;
                    float fWidth = (rectF2.width() - rectF.width()) / 2.0f;
                    float f19 = -fWidth;
                    if (f17 <= f19) {
                        setX(f19);
                    } else {
                        setX(Math.min(f17, fWidth));
                    }
                    float fHeight = (rectF2.height() - rectF.height()) / 2.0f;
                    float f21 = -fHeight;
                    if (f18 <= f21) {
                        setY(f21);
                    } else {
                        setY(Math.min(f18, fHeight));
                    }
                    if (Math.abs(this.f17820q2 - getY()) * this.f17812i2 > this.f17811h2 || Math.abs(this.f17819p2 - getX()) * this.f17812i2 > this.f17811h2) {
                        this.f17818o2 = true;
                        this.f17807c.setOnTranslationState(1);
                    }
                }
            } else if (actionMasked == 3) {
                if (!this.f17801L) {
                    checkForLongPress = this.f17800H;
                    if (checkForLongPress != null) {
                        handler.removeCallbacks(checkForLongPress);
                    }
                    if (this.f17816m2) {
                        this.f17816m2 = false;
                    } else if (!this.f17818o2) {
                        this.f17807c.startBarcodeSelection(motionEvent.getX(), motionEvent.getY());
                        this.f17807c.startTextSelectionWithCoordinate(motionEvent.getX(), motionEvent.getY(), false);
                    }
                }
                if (this.f17818o2) {
                    this.f17818o2 = false;
                    this.f17807c.setOnTranslationState(0);
                }
                float f110 = rectF.left;
                float f111 = this.f17812i2;
                rectF2.set(f110 * f111, rectF.top * f111, rectF.right * f111, rectF.bottom * f111);
            } else if (actionMasked == 5) {
                CheckForLongPress checkForLongPress3 = this.f17800H;
                if (checkForLongPress3 != null && (handler3 = this.f17822s) != null) {
                    handler3.removeCallbacks(checkForLongPress3);
                }
            } else if (actionMasked == 6) {
                int i11 = motionEvent.getActionIndex() == 0 ? 1 : 0;
                pointF.set(getX() - motionEvent.getRawX(i11), getY() - motionEvent.getRawY(i11));
            }
        } else {
            Runnable runnable = this.f17823s2;
            if (runnable != null) {
                runnable.run();
            }
            this.f17817n2 = false;
            this.f17801L = false;
            this.f17803Q = motionEvent.getX();
            this.f17804V1 = motionEvent.getY();
            this.f17819p2 = getX();
            this.f17820q2 = getY();
            pointF.set(getX() - motionEvent.getRawX(), getY() - motionEvent.getRawY());
            this.f17801L = false;
            if (this.f17800H == null) {
                this.f17800H = new CheckForLongPress();
            }
            Handler handler4 = this.f17822s;
            if (handler4 != null) {
                handler4.postDelayed(this.f17800H, ViewConfiguration.getLongPressTimeout());
            }
        }
        TextExtractionDrawHelper textExtractionDrawHelper = this.f17807c;
        if (textExtractionDrawHelper != null) {
            boolean zHandleTouchEvent = textExtractionDrawHelper.handleTouchEvent(motionEvent);
            if ((this.f17807c.isTextSelected() || this.f17801L) && zHandleTouchEvent) {
                z9 = true;
            }
            this.f17817n2 = z9;
        }
        return true;
    }

    @Override // android.view.View
    public final boolean performLongClick(float f11, float f12) {
        this.f17807c.startTextSelectionWithCoordinate(f11, f12, true);
        return true;
    }

    public void setHideHelpToastCallback(Runnable runnable) {
        this.f17823s2 = runnable;
    }

    public void setHostActivity(Activity activity) {
        this.f17805a = activity;
    }
}
