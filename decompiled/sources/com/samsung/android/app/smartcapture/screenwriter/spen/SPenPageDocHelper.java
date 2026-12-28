package com.samsung.android.app.smartcapture.screenwriter.spen;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.ColorSpace;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.screenwriter.ScreenWriterActivity;
import com.samsung.android.app.smartcapture.screenwriter.utils.ScreenWriterUtils;
import com.samsung.android.spen.pen.document.SpenNoteDoc;
import com.samsung.android.spen.pen.document.SpenPageDoc;
import com.samsung.android.spen.pen.engine.writingview.SpenWritingView;
import com.samsung.android.spen.pen.engine.writingview.document.SpenWritingDocument;
import com.samsung.android.spen.pen.engine.writingview.document.SpenWritingDocumentFactory;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
public class SPenPageDocHelper {

    /* JADX INFO: renamed from: a */
    public final ScreenWriterActivity f15572a;

    /* JADX INFO: renamed from: b */
    public SpenWritingView f15573b;

    /* JADX INFO: renamed from: c */
    public SpenNoteDoc f15574c;

    /* JADX INFO: renamed from: d */
    public SpenPageDoc f15575d;

    /* JADX INFO: renamed from: e */
    public final SpenPageDoc.HistoryListener f15576e;

    /* JADX INFO: renamed from: f */
    public Bitmap f15577f;

    /* JADX INFO: renamed from: g */
    public Bitmap f15578g;

    /* JADX INFO: renamed from: h */
    public String f15579h;

    /* JADX INFO: renamed from: i */
    public boolean f15580i;

    /* JADX INFO: renamed from: j */
    public int f15581j;

    /* JADX INFO: renamed from: k */
    public int f15582k;

    /* JADX INFO: renamed from: l */
    public int f15583l;

    /* JADX INFO: renamed from: m */
    public int f15584m;

    /* JADX INFO: renamed from: n */
    public int f15585n;

    /* JADX INFO: renamed from: o */
    public int f15586o;

    /* JADX INFO: renamed from: p */
    public float f15587p;

    /* JADX INFO: renamed from: r */
    public SpenWritingDocument f15589r;

    /* JADX INFO: renamed from: q */
    public Rect f15588q = new Rect();

    /* JADX INFO: renamed from: s */
    public ColorSpace f15590s = null;

    public SPenPageDocHelper(SpenWritingView spenWritingView, ScreenWriterActivity screenWriterActivity, SpenPageDoc.HistoryListener historyListener) {
        this.f15573b = spenWritingView;
        this.f15572a = screenWriterActivity;
        spenWritingView.setHapticSoundEnabled(true);
        this.f15573b.setFrontBufferRenderingEnabled(true);
        this.f15573b.setToolTypeAction(1, 2);
        this.f15573b.setToolTypeAction(4, 8);
        this.f15573b.setToolTypeAction(2, 2);
        this.f15573b.setHoverScrollEnabled(false);
        this.f15576e = historyListener;
        this.f15587p = this.f15573b.getMinZoomScale();
        Resources resources = screenWriterActivity.getResources();
        this.f15585n = resources.getDimensionPixelSize(R.dimen.flash_annotate_edit_toolbar_margin_vertical);
        this.f15586o = resources.getDimensionPixelSize(R.dimen.flash_annotate_edit_toolbar_margin_horizontal);
    }

    /* JADX INFO: renamed from: a */
    public final void m7543a() {
        SpenPageDoc spenPageDoc = this.f15575d;
        if (spenPageDoc != null) {
            spenPageDoc.removeHistoryListener(this.f15576e);
        }
        SpenNoteDoc spenNoteDoc = this.f15574c;
        if (spenNoteDoc != null) {
            int pageCount = spenNoteDoc.getPageCount();
            if (pageCount > 0) {
                for (int i11 = pageCount - 1; i11 >= 0; i11--) {
                    SpenPageDoc page = this.f15574c.getPage(i11);
                    if (page != null) {
                        page.removeHistoryListener(this.f15576e);
                    }
                    this.f15574c.removePage(i11);
                }
            }
            try {
                this.f15574c.close();
            } catch (IOException e2) {
                Log.m6502b("SPenPageDocHelper", e2.toString());
            }
        }
        this.f15574c = null;
        this.f15575d = null;
    }

    /* JADX INFO: renamed from: b */
    public final Bitmap m7544b(RectF rectF, RectF rectF2) {
        Bitmap bitmapM7545c = m7545c(false);
        if (rectF == null) {
            return bitmapM7545c;
        }
        if (bitmapM7545c == null) {
            Log.m6502b("SPenPageDocHelper", "getCropDrawBitmap() Failed to get composed bitmap!");
            return null;
        }
        Log.m6504d("SPenPageDocHelper", "getCropDrawBitmap : bmp.dimensions = (" + bitmapM7545c.getWidth() + ArcCommonLog.TAG_COMMA + bitmapM7545c.getHeight() + ") cropRect = " + rectF + " cropBoundary = " + rectF2);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                bitmapM7545c.compress(bitmapM7545c.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                try {
                    BitmapRegionDecoder bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance((InputStream) byteArrayInputStream, false);
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    RectF rectFM7549g = m7549g(rectF, rectF2);
                    if (new RectF(0.0f, 0.0f, bitmapM7545c.getWidth(), bitmapM7545c.getHeight()).contains(rectFM7549g)) {
                        if (rectFM7549g.width() != 0.0f && rectFM7549g.height() != 0.0f) {
                            Bitmap bitmapDecodeRegion = bitmapRegionDecoderNewInstance.decodeRegion(new Rect((int) rectFM7549g.left, (int) rectFM7549g.top, (int) rectFM7549g.right, (int) rectFM7549g.bottom), options);
                            byteArrayInputStream.close();
                            byteArrayOutputStream.close();
                            return bitmapDecodeRegion;
                        }
                        Log.m6502b("SPenPageDocHelper", "getCropDrawBitmap : width or height is 0, drawRect = " + rectFM7549g);
                    } else {
                        Log.m6502b("SPenPageDocHelper", "getCropDrawBitmap : bounds mismatch, drawRect = " + rectFM7549g);
                    }
                    byteArrayInputStream.close();
                    byteArrayOutputStream.close();
                    return null;
                } catch (Throwable th2) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th5) {
                    th4.addSuppressed(th5);
                }
                throw th4;
            }
        } catch (IOException e2) {
            Log.m6503c("SPenPageDocHelper", "getCropDrawBitmap", e2);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public final Bitmap m7545c(boolean z9) {
        Bitmap bitmapCaptureContent;
        ColorSpace colorSpace;
        Bitmap bitmapCaptureContent2 = null;
        try {
            Rect rect = new Rect(0, 0, this.f15582k, this.f15581j);
            if (!z9) {
                if (this.f15580i) {
                    bitmapCaptureContent = this.f15573b.captureContent(rect, this.f15582k, this.f15581j, 268435473);
                } else {
                    bitmapCaptureContent2 = this.f15573b.captureContent(rect, this.f15582k, this.f15581j, SpenWritingView.CAPTURE_ALL);
                    if (bitmapCaptureContent2 != null) {
                        bitmapCaptureContent2.setHasAlpha(false);
                        bitmapCaptureContent2.prepareToDraw();
                    }
                }
                if (bitmapCaptureContent2 != null && (colorSpace = this.f15590s) != null && !colorSpace.isSrgb()) {
                    bitmapCaptureContent2.setColorSpace(this.f15590s);
                }
                return bitmapCaptureContent2;
            }
            bitmapCaptureContent = this.f15573b.captureContent(rect, this.f15582k, this.f15581j, 17);
            bitmapCaptureContent2 = bitmapCaptureContent;
            if (bitmapCaptureContent2 != null) {
                bitmapCaptureContent2.setColorSpace(this.f15590s);
            }
            return bitmapCaptureContent2;
        } catch (OutOfMemoryError e2) {
            Log.m6502b("SPenPageDocHelper", "getCurrentPage() OutOfMemoryError occurred." + e2);
            return bitmapCaptureContent2;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m7546d() {
        this.f15575d.clearHistory();
        this.f15575d.addHistoryListener(this.f15576e);
        this.f15589r = SpenWritingDocumentFactory.createDocument(this.f15575d);
        this.f15573b.setStrokeToShapeEnabled(true);
        this.f15573b.setDocument(this.f15589r);
        m7548f();
        Log.m6504d("SPenPageDocHelper", "Success to load noteDoc");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00cd A[Catch: IOException -> 0x00d5, TryCatch #0 {IOException -> 0x00d5, blocks: (B:27:0x00c2, B:29:0x00cd, B:31:0x00d1), top: B:40:0x00c2 }] */
    /* JADX INFO: renamed from: e */
    public final void m7547e(int i11, int i12, boolean z9) {
        int i13 = i11 > i12 ? 0 : 1;
        ScreenWriterActivity screenWriterActivity = this.f15572a;
        SpenNoteDoc spenNoteDoc = new SpenNoteDoc(screenWriterActivity, i13, i11, i12);
        this.f15574c = spenNoteDoc;
        this.f15578g = null;
        if (spenNoteDoc.getPageCount() == 0) {
            SpenPageDoc spenPageDocAppendPage = this.f15574c.appendPage(0, null, 0);
            this.f15575d = spenPageDocAppendPage;
            if (spenPageDocAppendPage == null) {
                Log.m6502b("SPenPageDocHelper", "loadNoteFile() mPageDoc is null");
            } else {
                if (z9) {
                    Log.m6501a("SPenPageDocHelper", "loadNoteFile() mBitmapHasAlpha : " + this.f15580i);
                    if (this.f15580i) {
                        this.f15575d.setVolatileBackgroundImage(this.f15577f);
                        this.f15575d.setBackgroundImageMode(1);
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        options.inPreferredConfig = config;
                        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(screenWriterActivity.getResources(), R.drawable.screen_write_selected_bg, options);
                        this.f15578g = bitmapDecodeResource;
                        if (bitmapDecodeResource.getConfig() == null || this.f15578g.getConfig() != config) {
                            Log.m6501a("SPenPageDocHelper", "transparentBG is not ARGB_8888");
                            Bitmap bitmapCopy = this.f15578g.copy(config, false);
                            this.f15578g.recycle();
                            this.f15578g = bitmapCopy;
                        }
                    } else {
                        Log.m6501a("SPenPageDocHelper", "loadNoteFile() using mBitmap");
                        this.f15575d.setVolatileBackgroundImage(this.f15577f);
                        this.f15575d.setBackgroundImageMode(1);
                    }
                } else {
                    try {
                        Log.m6501a("SPenPageDocHelper", "loadNoteFile() using filepath");
                        this.f15575d.setBackgroundImage(this.f15579h);
                        this.f15575d.setBackgroundImageMode(1);
                    } catch (IllegalArgumentException e2) {
                        Log.m6502b("SPenPageDocHelper", e2.toString());
                        this.f15574c = new SpenNoteDoc(screenWriterActivity, i11, i12);
                        if (this.f15575d != null) {
                            m7546d();
                        }
                    }
                }
                this.f15573b.setToolTipEnabled(true);
                m7546d();
            }
            try {
                this.f15574c = new SpenNoteDoc(screenWriterActivity, i11, i12);
                if (this.f15575d != null && this.f15573b != null) {
                    m7546d();
                }
            } catch (IOException e11) {
                Log.m6502b("SPenPageDocHelper", e11.toString());
            }
        } else {
            SpenPageDoc page = this.f15574c.getPage(0);
            this.f15575d = page;
            if (page == null) {
                Log.m6501a("SPenPageDocHelper", "loadNoteFile() mPageDoc is null");
                this.f15574c = new SpenNoteDoc(screenWriterActivity, i11, i12);
                if (this.f15575d != null) {
                    m7546d();
                }
            } else {
                this.f15573b.setToolTipEnabled(true);
                m7546d();
            }
        }
        SpenPageDoc spenPageDoc = this.f15575d;
        if (spenPageDoc != null) {
            this.f15582k = spenPageDoc.getWidth();
            this.f15581j = this.f15575d.getHeight();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m7548f() {
        SpenPageDoc spenPageDoc;
        SpenWritingView spenWritingView = this.f15573b;
        if (spenWritingView == null || (spenPageDoc = this.f15575d) == null) {
            return;
        }
        spenWritingView.setContentBackgroundBitmap(spenPageDoc.getBackgroundImage(), 0, 0, 0, true);
        Bitmap bitmap = this.f15578g;
        if (bitmap != null) {
            this.f15573b.setContentTransparentBackgroundImage(bitmap, 0, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0042  */
    /* JADX WARN: Code duplicated, block: B:22:0x0059  */
    /* JADX WARN: Code duplicated, block: B:31:0x0070  */
    /* JADX INFO: renamed from: g */
    public final RectF m7549g(RectF viewRect, RectF rectF) {
        float f11;
        float f12;
        float f13;
        if (rectF == null) {
            return new RectF();
        }
        PointF delta = this.f15573b.getDelta();
        Point point = new Point(this.f15582k, this.f15581j);
        float zoomScale = this.f15573b.getZoomScale();
        ScreenWriterUtils screenWriterUtils = ScreenWriterUtils.f15653a;
        AbstractC6405j.m14278f(viewRect, "viewRect");
        float f14 = 0.0f;
        if (delta == null) {
            delta = new PointF(0.0f, 0.0f);
        }
        ScreenWriterUtils screenWriterUtils2 = ScreenWriterUtils.f15653a;
        float f15 = viewRect.left;
        screenWriterUtils2.getClass();
        if (zoomScale == 0.0f) {
            f11 = 0.0f;
        } else {
            f11 = (f15 - delta.x) / zoomScale;
            if (f11 < 0.0f) {
                f11 = 0.0f;
            } else {
                float f16 = point.x;
                if (f11 > f16) {
                    f11 = f16;
                }
            }
        }
        float f17 = viewRect.top;
        if (zoomScale == 0.0f) {
            f12 = 0.0f;
        } else {
            f12 = (f17 - delta.y) / zoomScale;
            if (f12 < 0.0f) {
                f12 = 0.0f;
            } else {
                float f18 = point.y;
                if (f12 > f18) {
                    f12 = f18;
                }
            }
        }
        float f19 = viewRect.right;
        if (zoomScale == 0.0f) {
            f13 = 0.0f;
        } else {
            f13 = (f19 - delta.x) / zoomScale;
            if (f13 < 0.0f) {
                f13 = 0.0f;
            } else {
                float f21 = point.x;
                if (f13 > f21) {
                    f13 = f21;
                }
            }
        }
        float f22 = viewRect.bottom;
        if (zoomScale != 0.0f) {
            float f23 = (f22 - delta.y) / zoomScale;
            if (f23 >= 0.0f) {
                f14 = point.y;
                if (f23 <= f14) {
                    f14 = f23;
                }
            }
        }
        return new RectF(f11, f12, f13, f14);
    }
}
