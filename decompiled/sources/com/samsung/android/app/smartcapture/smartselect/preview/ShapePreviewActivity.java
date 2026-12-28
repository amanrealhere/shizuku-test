package com.samsung.android.app.smartcapture.smartselect.preview;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcelable;
import android.os.Process;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import bw.C1219i;
import com.samsung.android.app.C2115b;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.content.SmartClipDataExtractor;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.FeatureUtils;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.file.MediaUtils;
import com.samsung.android.app.smartcapture.baseutil.image.C2paEmbedder;
import com.samsung.android.app.smartcapture.baseutil.image.C2paProvenance;
import com.samsung.android.app.smartcapture.baseutil.image.ImageUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.pkg.PackageUtils;
import com.samsung.android.app.smartcapture.baseutil.pkg.ShareUtils;
import com.samsung.android.app.smartcapture.baseutil.reflections.MultiWindowManagerReflection;
import com.samsung.android.app.smartcapture.baseutil.setting.SmartCaptureConstants;
import com.samsung.android.app.smartcapture.baseutil.smartclip.SmartClipAnimator;
import com.samsung.android.app.smartcapture.baseutil.view.DragDropControlUtils;
import com.samsung.android.app.smartcapture.baseutil.view.NavigationBarUtils;
import com.samsung.android.app.smartcapture.baseutil.view.StatusBarUtils;
import com.samsung.android.app.smartcapture.baseutil.view.ViewHelper;
import com.samsung.android.app.smartcapture.pinscreen.util.PinScreenUtils;
import com.samsung.android.app.smartcapture.smartselect.SmartClipMainService;
import com.samsung.android.app.smartcapture.smartselect.env.SmartSelectEnv;
import com.samsung.android.app.smartcapture.smartselect.preview.textextraction.ShapePreviewTextExtractionDelegate;
import com.samsung.android.app.smartcapture.smartselect.util.SmartClipUtils;
import com.samsung.android.app.smartcapture.solution.solutionadapter.image.lasso.SPenScrapLibraryWrapper;
import com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.ObjectCaptureDrawHelperWrapper;
import com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.clipperstatus.BaseClipperStatus;
import com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.clipperstatus.UnsupportedClipperStatus;
import com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.utils.ObjectCaptureFeature;
import com.samsung.android.app.smartcapture.toolbar.view.objectdetection.ObjectCaptureHandler;
import com.samsung.android.content.smartclip.SemSmartClipDataRepository;
import com.samsung.android.media.vision.SemSegmentation;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.view.animation.SineInOut33;
import com.samsung.android.view.animation.SineInOut80;
import com.samsung.samm.spenscrap.effectlibrary.SmartClipEffectEngineJNI;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p006a5.C0113c;
import p012ab.ViewOnTouchListenerC0203o;
import p052cj.C1704a;
import p152fn.C4757a;
import p261kb.RunnableC6343c;
import p265kk.C6370f;
import p265kk.RunnableC6368d;
import p265kk.RunnableC6369e;
import p474u9.AbstractC10177l0;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
public abstract class ShapePreviewActivity extends PreviewActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: W3 */
    public static final /* synthetic */ int f16024W3 = 0;

    /* JADX INFO: renamed from: D3 */
    public String f16028D3;

    /* JADX INFO: renamed from: E3 */
    public String f16029E3;

    /* JADX INFO: renamed from: F3 */
    public int f16030F3;

    /* JADX INFO: renamed from: G3 */
    public int f16031G3;

    /* JADX INFO: renamed from: N3 */
    public boolean f16038N3;

    /* JADX INFO: renamed from: P3 */
    public String f16040P3;

    /* JADX INFO: renamed from: Q3 */
    public ViewGroup f16041Q3;

    /* JADX INFO: renamed from: R3 */
    public ShapePreviewTextExtractionDelegate f16042R3;

    /* JADX INFO: renamed from: f3 */
    public SegmentAsyncTask f16048f3;

    /* JADX INFO: renamed from: h3 */
    public PreviewActivity.PrepareShareAndPostExecute f16050h3;

    /* JADX INFO: renamed from: j3 */
    public MoveAnimationSet f16052j3;

    /* JADX INFO: renamed from: m3 */
    public boolean f16055m3;

    /* JADX INFO: renamed from: o3 */
    public SemSegmentation.Mode f16057o3;

    /* JADX INFO: renamed from: s3 */
    public Paint f16061s3;

    /* JADX INFO: renamed from: t3 */
    public Paint f16062t3;

    /* JADX INFO: renamed from: u3 */
    public PreviewToolbarController f16063u3;

    /* JADX INFO: renamed from: v3 */
    public AutoShapeController f16064v3;

    /* JADX INFO: renamed from: e3 */
    public SegmentImageView f16047e3 = null;

    /* JADX INFO: renamed from: g3 */
    public AsyncSaveFileTask f16049g3 = null;

    /* JADX INFO: renamed from: i3 */
    public PreviewActivity.PrepareShareAndPostExecute f16051i3 = null;

    /* JADX INFO: renamed from: k3 */
    public final ArrayList f16053k3 = new ArrayList();

    /* JADX INFO: renamed from: l3 */
    public final ArrayList f16054l3 = new ArrayList();

    /* JADX INFO: renamed from: n3 */
    public boolean f16056n3 = false;

    /* JADX INFO: renamed from: p3 */
    public final Handler f16058p3 = new Handler();

    /* JADX INFO: renamed from: q3 */
    public Path f16059q3 = null;

    /* JADX INFO: renamed from: r3 */
    public Canvas f16060r3 = null;

    /* JADX INFO: renamed from: w3 */
    public SPenScrapLibraryWrapper f16065w3 = null;

    /* JADX INFO: renamed from: x3 */
    public DashPathEffect[] f16066x3 = null;

    /* JADX INFO: renamed from: y3 */
    public int f16067y3 = 0;

    /* JADX INFO: renamed from: z3 */
    public Bitmap f16068z3 = null;

    /* JADX INFO: renamed from: A3 */
    public Bitmap f16025A3 = null;

    /* JADX INFO: renamed from: B3 */
    public Bitmap f16026B3 = null;

    /* JADX INFO: renamed from: C3 */
    public Bitmap f16027C3 = null;

    /* JADX INFO: renamed from: H3 */
    public float f16032H3 = 1.0f;

    /* JADX INFO: renamed from: I3 */
    public boolean f16033I3 = false;

    /* JADX INFO: renamed from: J3 */
    public int f16034J3 = 1;

    /* JADX INFO: renamed from: K3 */
    public boolean f16035K3 = false;

    /* JADX INFO: renamed from: L3 */
    public boolean f16036L3 = false;

    /* JADX INFO: renamed from: M3 */
    public boolean f16037M3 = false;

    /* JADX INFO: renamed from: O3 */
    public String f16039O3 = "image/png";

    /* JADX INFO: renamed from: S3 */
    public boolean f16043S3 = false;

    /* JADX INFO: renamed from: T3 */
    public final Point f16044T3 = new Point();

    /* JADX INFO: renamed from: U3 */
    public final Runnable f16045U3 = new Runnable() { // from class: com.samsung.android.app.smartcapture.smartselect.preview.ShapePreviewActivity.3
        @Override // java.lang.Runnable
        public final void run() {
            ShapePreviewActivity shapePreviewActivity = ShapePreviewActivity.this;
            boolean z9 = shapePreviewActivity.f15917O2;
            if (!z9) {
                shapePreviewActivity.f16067y3++;
            }
            if (shapePreviewActivity.f16067y3 >= 4) {
                shapePreviewActivity.f16067y3 = 0;
            }
            shapePreviewActivity.m7724M(!z9, false);
            if (shapePreviewActivity.f15906G2) {
                shapePreviewActivity.f16058p3.postDelayed(shapePreviewActivity.f16045U3, 80L);
            }
        }
    };

    /* JADX INFO: renamed from: V3 */
    public final Handler f16046V3 = new HandlerC25874();

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.smartselect.preview.ShapePreviewActivity$4 */
    public class HandlerC25874 extends Handler {
        public HandlerC25874() {
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i11 = message.what;
            if (i11 == 1001) {
                final int i12 = 0;
                new Handler().postDelayed(new Runnable(this) { // from class: com.samsung.android.app.smartcapture.smartselect.preview.e

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ ShapePreviewActivity.HandlerC25874 f16106b;

                    {
                        this.f16106b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i13 = i12;
                        ShapePreviewActivity.HandlerC25874 handlerC25874 = this.f16106b;
                        switch (i13) {
                            case 0:
                                ShapePreviewActivity shapePreviewActivity = ShapePreviewActivity.this;
                                if (!shapePreviewActivity.f15953s2 && shapePreviewActivity.f16035K3 && shapePreviewActivity.f16063u3.f15983b.getVisibility() != 0) {
                                    PreviewToolbarController previewToolbarController = shapePreviewActivity.f16063u3;
                                    float y6 = shapePreviewActivity.f16047e3.getY();
                                    shapePreviewActivity.f16047e3.getMeasuredHeight();
                                    previewToolbarController.m7705f(y6);
                                }
                                shapePreviewActivity.m7735a0();
                                break;
                            default:
                                ShapePreviewActivity shapePreviewActivity2 = ShapePreviewActivity.this;
                                if (!shapePreviewActivity2.f15953s2 && shapePreviewActivity2.f16035K3 && shapePreviewActivity2.f16063u3.f15983b.getVisibility() != 0) {
                                    PreviewToolbarController previewToolbarController2 = shapePreviewActivity2.f16063u3;
                                    float y11 = shapePreviewActivity2.f16047e3.getY();
                                    shapePreviewActivity2.f16047e3.getMeasuredHeight();
                                    previewToolbarController2.m7705f(y11);
                                }
                                shapePreviewActivity2.m7722K();
                                break;
                        }
                    }
                }, 300L);
            } else {
                if (i11 != 1002) {
                    return;
                }
                final int i13 = 1;
                new Handler().postDelayed(new Runnable(this) { // from class: com.samsung.android.app.smartcapture.smartselect.preview.e

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ ShapePreviewActivity.HandlerC25874 f16106b;

                    {
                        this.f16106b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i14 = i13;
                        ShapePreviewActivity.HandlerC25874 handlerC25874 = this.f16106b;
                        switch (i14) {
                            case 0:
                                ShapePreviewActivity shapePreviewActivity = ShapePreviewActivity.this;
                                if (!shapePreviewActivity.f15953s2 && shapePreviewActivity.f16035K3 && shapePreviewActivity.f16063u3.f15983b.getVisibility() != 0) {
                                    PreviewToolbarController previewToolbarController = shapePreviewActivity.f16063u3;
                                    float y6 = shapePreviewActivity.f16047e3.getY();
                                    shapePreviewActivity.f16047e3.getMeasuredHeight();
                                    previewToolbarController.m7705f(y6);
                                }
                                shapePreviewActivity.m7735a0();
                                break;
                            default:
                                ShapePreviewActivity shapePreviewActivity2 = ShapePreviewActivity.this;
                                if (!shapePreviewActivity2.f15953s2 && shapePreviewActivity2.f16035K3 && shapePreviewActivity2.f16063u3.f15983b.getVisibility() != 0) {
                                    PreviewToolbarController previewToolbarController2 = shapePreviewActivity2.f16063u3;
                                    float y11 = shapePreviewActivity2.f16047e3.getY();
                                    shapePreviewActivity2.f16047e3.getMeasuredHeight();
                                    previewToolbarController2.m7705f(y11);
                                }
                                shapePreviewActivity2.m7722K();
                                break;
                        }
                    }
                }, 300L);
            }
        }
    }

    public class AsyncSaveFileTask extends AsyncTask<Void, Void, Void> {
        public AsyncSaveFileTask() {
        }

        @Override // android.os.AsyncTask
        public final Void doInBackground(Void[] voidArr) {
            ShapePreviewActivity.this.mo7677o();
            return null;
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(Void r5) {
            Void r11 = r5;
            ShapePreviewActivity shapePreviewActivity = ShapePreviewActivity.this;
            shapePreviewActivity.m7699z();
            if (FeatureUtils.m6381e(shapePreviewActivity.f15934a)) {
                shapePreviewActivity.m7725N();
            } else {
                Log.m6504d("ShapePreviewActivity", "TextExtraction is not supported");
            }
            if (shapePreviewActivity.f16055m3) {
                shapePreviewActivity.f16055m3 = false;
                shapePreviewActivity.f16056n3 = false;
                shapePreviewActivity.f16058p3.removeCallbacks(shapePreviewActivity.f16045U3);
                shapePreviewActivity.m7737e0();
            }
            super.onPostExecute(r11);
        }

        @Override // android.os.AsyncTask
        public final void onPreExecute() {
            super.onPreExecute();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class AsyncTaskMode {
        private static final /* synthetic */ AsyncTaskMode[] $VALUES;
        public static final AsyncTaskMode AUTOSHAPE_MODE;
        public static final AsyncTaskMode SAVE_MODE;

        static {
            AsyncTaskMode asyncTaskMode = new AsyncTaskMode("AUTOSHAPE_MODE", 0);
            AUTOSHAPE_MODE = asyncTaskMode;
            AsyncTaskMode asyncTaskMode2 = new AsyncTaskMode("SAVE_MODE", 1);
            SAVE_MODE = asyncTaskMode2;
            $VALUES = new AsyncTaskMode[]{asyncTaskMode, asyncTaskMode2};
        }

        public static AsyncTaskMode valueOf(String str) {
            return (AsyncTaskMode) Enum.valueOf(AsyncTaskMode.class, str);
        }

        public static AsyncTaskMode[] values() {
            return (AsyncTaskMode[]) $VALUES.clone();
        }
    }

    public class SegmentAsyncTask extends AsyncTask<Void, Void, Void> {

        /* JADX INFO: renamed from: a */
        public final AsyncTaskMode f16084a;

        /* JADX INFO: renamed from: b */
        public int[] f16085b;

        public SegmentAsyncTask(AsyncTaskMode asyncTaskMode) {
            ShapePreviewActivity.this.f16056n3 = true;
            this.f16084a = asyncTaskMode;
        }

        @Override // android.os.AsyncTask
        public final Void doInBackground(Void[] voidArr) {
            AsyncTaskMode asyncTaskMode = this.f16084a;
            AsyncTaskMode asyncTaskMode2 = AsyncTaskMode.AUTOSHAPE_MODE;
            ShapePreviewActivity shapePreviewActivity = ShapePreviewActivity.this;
            if (asyncTaskMode != asyncTaskMode2) {
                shapePreviewActivity.mo7677o();
                return null;
            }
            Process.setThreadPriority(-2);
            SemSegmentation.Mode mode = shapePreviewActivity.f16057o3;
            ArrayList arrayList = shapePreviewActivity.f16053k3;
            ArrayList arrayList2 = shapePreviewActivity.f16054l3;
            if (mode != SemSegmentation.Mode.AUTO_WITH_FG_LOOP_MARKER) {
                if (shapePreviewActivity.f15920Q2 != null && shapePreviewActivity.f15918P2 != null) {
                    this.f16085b = new int[arrayList.size()];
                    int i11 = 0;
                    while (true) {
                        int[] iArr = this.f16085b;
                        if (i11 >= iArr.length) {
                            break;
                        }
                        iArr[i11] = ((Integer) arrayList.get(i11)).intValue();
                        i11++;
                    }
                } else {
                    Log.m6502b("ShapePreviewActivity", "doInBackground : mPathSegmentResult or mSegmenter is null! Is service stopped?");
                    return null;
                }
            } else {
                this.f16085b = new int[arrayList2.size()];
                int i12 = 0;
                while (true) {
                    int[] iArr2 = this.f16085b;
                    if (i12 >= iArr2.length) {
                        break;
                    }
                    iArr2[i12] = ((Integer) arrayList2.get(i12)).intValue();
                    i12++;
                }
            }
            shapePreviewActivity.f15920Q2.clear();
            shapePreviewActivity.f15918P2.process(shapePreviewActivity.f16057o3, this.f16085b);
            ArrayList arrayList3 = SemSegmentation.Result.segmentContour;
            shapePreviewActivity.f15920Q2 = arrayList3;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                shapePreviewActivity.f16036L3 = false;
                return null;
            }
            shapePreviewActivity.f16036L3 = true;
            new Handler(Looper.getMainLooper()).post(new RunnableC6368d(shapePreviewActivity, 0));
            return null;
        }

        @Override // android.os.AsyncTask
        public final void onCancelled() {
            ShapePreviewActivity shapePreviewActivity = ShapePreviewActivity.this;
            shapePreviewActivity.m7699z();
            shapePreviewActivity.f16056n3 = false;
            shapePreviewActivity.f15917O2 = false;
            shapePreviewActivity.f15920Q2.clear();
            shapePreviewActivity.f16047e3.setDrawStroke(true);
            shapePreviewActivity.f16047e3.m7708a();
            shapePreviewActivity.f16047e3.invalidate();
            super.onCancelled();
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(Void r5) {
            Void r11 = r5;
            Log.m6504d("ShapePreviewActivity", "SegmentAsyncTask : Segmentation finished");
            if (!((SmartClipMainService) PreviewActivity.f15898c3).m7625r()) {
                Log.m6502b("ShapePreviewActivity", "SegmentAsyncTask.onPostExecute : Service not alive");
                return;
            }
            ShapePreviewActivity shapePreviewActivity = ShapePreviewActivity.this;
            shapePreviewActivity.m7699z();
            shapePreviewActivity.f16056n3 = false;
            if (!isCancelled()) {
                if (this.f16084a == AsyncTaskMode.AUTOSHAPE_MODE) {
                    Process.setThreadPriority(-2);
                    shapePreviewActivity.f16047e3.m7708a();
                    shapePreviewActivity.m7738f0();
                    SegmentImageView segmentImageView = shapePreviewActivity.f16047e3;
                    segmentImageView.f16009d = true;
                    segmentImageView.setDrawStroke(false);
                    shapePreviewActivity.f16047e3.invalidate();
                    shapePreviewActivity.m7732W(false);
                    shapePreviewActivity.m7730U();
                } else {
                    shapePreviewActivity.f16058p3.removeCallbacks(shapePreviewActivity.f16045U3);
                }
            }
            if (shapePreviewActivity.f16057o3 == SemSegmentation.Mode.AUTO_WITH_FG_LOOP_MARKER) {
                shapePreviewActivity.f16057o3 = SemSegmentation.Mode.MANUAL_WITH_FG_STROKE_MARKER;
                shapePreviewActivity.f16053k3.clear();
                shapePreviewActivity.m7730U();
            }
            super.onPostExecute(r11);
        }

        @Override // android.os.AsyncTask
        public final void onPreExecute() {
            ShapePreviewActivity shapePreviewActivity = ShapePreviewActivity.this;
            shapePreviewActivity.f15914M.setVisibility(0);
            if (this.f16084a == AsyncTaskMode.AUTOSHAPE_MODE) {
                shapePreviewActivity.f16047e3.setDrawStroke(true);
            }
            super.onPreExecute();
        }
    }

    /* JADX INFO: renamed from: B */
    public static void m7713B(ShapePreviewActivity shapePreviewActivity, MotionEvent motionEvent) {
        ArrayList arrayList = shapePreviewActivity.f16053k3;
        if (ObjectCaptureFeature.m8288a(shapePreviewActivity.f15934a)) {
            BaseClipperStatus baseClipperStatus = shapePreviewActivity.f15921R2.f17734N;
            baseClipperStatus.getClass();
            if (!(baseClipperStatus instanceof UnsupportedClipperStatus) && !shapePreviewActivity.f15917O2 && shapePreviewActivity.f15921R2.m8328f(motionEvent)) {
                return;
            }
        }
        if (shapePreviewActivity.f15916N2 != null && !shapePreviewActivity.f15921R2.f17734N.mo8279i()) {
            shapePreviewActivity.f15916N2.onTouchEvent(motionEvent);
        }
        if (motionEvent.getToolType(motionEvent.getActionIndex()) == 2 && shapePreviewActivity.f15917O2 && shapePreviewActivity.f16057o3 != SemSegmentation.Mode.AUTO_WITH_FG_LOOP_MARKER) {
            int action = motionEvent.getAction();
            if (action == 0) {
                arrayList.clear();
                arrayList.add(Integer.valueOf((int) motionEvent.getX()));
                arrayList.add(Integer.valueOf((int) motionEvent.getY()));
                SegmentImageView segmentImageView = shapePreviewActivity.f16047e3;
                float x2 = motionEvent.getX();
                float y6 = motionEvent.getY();
                Point point = segmentImageView.f16001H;
                int i11 = (int) x2;
                point.x = i11;
                int i12 = (int) y6;
                point.y = i12;
                Point point2 = segmentImageView.f16002L;
                point2.x = i11;
                point2.y = i12;
                segmentImageView.f16011f = true;
            } else if (action == 1) {
                SegmentImageView segmentImageView2 = shapePreviewActivity.f16047e3;
                segmentImageView2.f16011f = false;
                Point point3 = segmentImageView2.f16001H;
                point3.x = 0;
                point3.y = 0;
                Point point4 = segmentImageView2.f16002L;
                point4.x = 0;
                point4.y = 0;
                segmentImageView2.setDrawStroke(true);
                float width = shapePreviewActivity.f16047e3.getWidth() / shapePreviewActivity.f16025A3.getWidth();
                float height = shapePreviewActivity.f16047e3.getHeight() / shapePreviewActivity.f16025A3.getHeight();
                int size = arrayList.size();
                int[] iArr = new int[size];
                for (int i13 = 0; i13 < size; i13 += 2) {
                    iArr[i13] = (int) (((Integer) arrayList.get(i13)).intValue() / width);
                    int i14 = i13 + 1;
                    iArr[i14] = (int) (((Integer) arrayList.get(i14)).intValue() / height);
                }
                shapePreviewActivity.f15918P2.process(shapePreviewActivity.f16057o3, iArr);
                ArrayList arrayList2 = SemSegmentation.Result.segmentContour;
                shapePreviewActivity.f15920Q2 = arrayList2;
                if (arrayList2 == null || arrayList2.isEmpty()) {
                    shapePreviewActivity.f16036L3 = true;
                    new Handler(Looper.getMainLooper()).post(new RunnableC6368d(shapePreviewActivity, 0));
                } else {
                    shapePreviewActivity.f16036L3 = false;
                }
                shapePreviewActivity.f16047e3.m7708a();
                shapePreviewActivity.m7738f0();
                shapePreviewActivity.f16056n3 = false;
                SegmentImageView segmentImageView3 = shapePreviewActivity.f16047e3;
                segmentImageView3.f16009d = true;
                segmentImageView3.setDrawStroke(false);
                shapePreviewActivity.f16047e3.invalidate();
                shapePreviewActivity.m7732W(false);
                shapePreviewActivity.m7730U();
            } else if (action != 2) {
                SegmentImageView segmentImageView4 = shapePreviewActivity.f16047e3;
                segmentImageView4.f16011f = false;
                Point point5 = segmentImageView4.f16001H;
                point5.x = 0;
                point5.y = 0;
                Point point6 = segmentImageView4.f16002L;
                point6.x = 0;
                point6.y = 0;
            } else {
                arrayList.add(Integer.valueOf((int) motionEvent.getX()));
                arrayList.add(Integer.valueOf((int) motionEvent.getY()));
                SegmentImageView segmentImageView5 = shapePreviewActivity.f16047e3;
                SemSegmentation.Mode mode = shapePreviewActivity.f16057o3;
                float x5 = motionEvent.getX();
                float y11 = motionEvent.getY();
                segmentImageView5.f16008c = mode;
                Path path = segmentImageView5.f16007b;
                path.reset();
                path.moveTo(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
                int size2 = arrayList.size();
                int[] iArr2 = new int[size2];
                for (int i15 = 0; i15 < size2; i15 += 2) {
                    path.lineTo(((Integer) arrayList.get(i15)).intValue(), ((Integer) arrayList.get(i15 + 1)).intValue());
                }
                segmentImageView5.f16009d = false;
                Point point7 = segmentImageView5.f16002L;
                point7.x = (int) x5;
                point7.y = (int) y11;
            }
            shapePreviewActivity.f16047e3.invalidate();
        }
    }

    /* JADX INFO: renamed from: Z */
    public static void m7714Z(String str) {
        ((SmartClipMainService) PreviewActivity.f15898c3).m7619l().getDecorView().setVisibility(0);
        if (str.equals("Rectangle")) {
            SmartCaptureSamsungAnalyticsUtils.m6200f("304");
        } else if (str.equals("Oval")) {
            SmartCaptureSamsungAnalyticsUtils.m6200f("304");
        }
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity
    /* JADX INFO: renamed from: A */
    public final void mo7665A(WindowInsets windowInsets) {
        super.mo7665A(windowInsets);
        if (!this.f16037M3) {
            mo7685c0();
            this.f16037M3 = true;
        } else if (this.f16035K3) {
            m7715D();
        }
    }

    /* JADX INFO: renamed from: C */
    public abstract void mo7683C(Canvas canvas, RectF rectF, Path path);

    /* JADX INFO: renamed from: D */
    public final void m7715D() {
        int width;
        int height;
        float f11;
        float f12;
        Rect rectM6285J = DeviceUtils.m6285J(this, this.f15900A2);
        int iWidth = rectM6285J.width();
        int iHeight = rectM6285J.height();
        int iM6340t = iWidth - ((this.f15900A2 && DeviceUtils.m6287L(this.f15934a)) ? DeviceUtils.m6340t(this.f15934a) : 0);
        ViewGroup.LayoutParams layoutParams = this.f16047e3.getLayoutParams();
        if (this.f15917O2) {
            width = this.f16025A3.getWidth() - 6;
            height = this.f16025A3.getHeight();
        } else {
            width = this.f16068z3.getWidth() - 6;
            height = this.f16068z3.getHeight();
        }
        int i11 = height - 6;
        float f13 = i11;
        float f14 = width;
        float fMin = Math.min(iHeight / f13, iM6340t / f14);
        if (fMin > 1.0f) {
            layoutParams.width = -2;
            layoutParams.height = -2;
            f11 = (iM6340t - width) / 2.0f;
            f12 = (iHeight - i11) / 2.0f;
            this.f16032H3 = 1.0f;
        } else {
            int i12 = (int) (f14 * fMin);
            layoutParams.width = i12;
            int i13 = (int) (f13 * fMin);
            layoutParams.height = i13;
            f11 = (iM6340t - i12) / 2.0f;
            f12 = (iHeight - i13) / 2.0f;
            this.f16032H3 = fMin;
        }
        int i14 = this.f15929X2;
        if (i14 == 0) {
            f11 += this.f15938d.left / 2.0f;
        } else if (i14 == 2) {
            Rect rect = this.f15938d;
            f11 = (f11 + rect.left) - (rect.right / 2.0f);
        }
        this.f16047e3.setLayoutParams(layoutParams);
        this.f16047e3.post(new RunnableC6369e(this, f11, f12, i11));
        if (ObjectCaptureFeature.m8288a(this.f15934a)) {
            this.f15921R2.m8336n(new PointF(this.f16047e3.getX(), this.f16047e3.getY()), 1.0f);
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m7716E() {
        AnimationUtils.loadAnimation(this.f15934a, R.anim.background_bright_ani).setFillAfter(true);
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.f15934a, R.anim.bottom_toolbar_move_down);
        animationLoadAnimation.setInterpolator(new SineInOut80());
        animationLoadAnimation.setFillAfter(true);
        this.f15944k2.startAnimation(animationLoadAnimation);
    }

    /* JADX INFO: renamed from: F */
    public final void m7717F(int i11, int i12) {
        Log.m6501a("ShapePreviewActivity", "cancelAutoSelect()");
        SegmentAsyncTask segmentAsyncTask = this.f16048f3;
        if (segmentAsyncTask != null && segmentAsyncTask.getStatus() == AsyncTask.Status.RUNNING) {
            Log.m6501a("ShapePreviewActivity", "mSegmentAsyncTask is running, so do not finish.");
            return;
        }
        this.f16034J3 = i11;
        this.f15917O2 = false;
        m7735a0();
        this.f16063u3.m7700a();
        this.f16033I3 = false;
        this.f16064v3.m7660b();
        m7734Y(SemSegmentation.Mode.NONE);
        this.f15944k2.setVisibility(0);
        this.f16047e3.m7708a();
        SemSegmentation semSegmentation = this.f15918P2;
        if (semSegmentation != null) {
            semSegmentation.reset();
        }
        this.f16047e3.setDrawStroke(true);
        this.f16047e3.m7708a();
        this.f16047e3.invalidate();
        ArrayList arrayList = this.f15920Q2;
        if (arrayList != null) {
            arrayList.clear();
        } else {
            this.f15920Q2 = new ArrayList();
        }
        m7731V(i12);
        m7724M(true, true);
        this.f16058p3.postDelayed(this.f16045U3, 80L);
        if (FeatureUtils.m6381e(this.f15934a)) {
            mo7677o();
            m7725N();
        }
        mo7680t();
    }

    /* JADX INFO: renamed from: G */
    public final void m7718G() {
        if (this.f16042R3 != null && !this.f16043S3) {
            Log.m6504d("ShapePreviewActivity", "Cancel TextExtraction");
            this.f16042R3.m7742a();
            this.f16043S3 = true;
        }
        this.f16041Q3.setVisibility(8);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00bb  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [android.graphics.Paint] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r9v0, types: [android.graphics.Canvas] */
    /* JADX INFO: renamed from: H */
    public final Bitmap m7719H() {
        ArrayList arrayList;
        Bitmap bitmap;
        char[] charArray;
        ArrayList arrayList2;
        Bitmap bitmap2 = this.f16026B3;
        if (this.f15918P2 != null && this.f15917O2 && (arrayList2 = this.f15920Q2) != null && !arrayList2.isEmpty()) {
            return ImageUtils.m6475l(this.f16025A3);
        }
        if (!this.f16064v3.f15853c) {
            return bitmap2;
        }
        Bitmap bitmap3 = this.f16026B3;
        Path path = this.f16059q3;
        Bitmap bitmap4 = null;
        if (bitmap3 == null || path == null || path.isEmpty()) {
            return null;
        }
        RectF rectF = new RectF();
        boolean z9 = false;
        path.computeBounds(rectF, false);
        int width = bitmap3.getWidth();
        int height = bitmap3.getHeight();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, config);
        ?? canvas = new Canvas(bitmapCreateBitmap);
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(width, height, config);
        Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
        canvas2.clipPath(path);
        canvas2.drawBitmap(bitmap3, 0.0f, 0.0f, (Paint) null);
        String str = Build.MODEL;
        String str2 = "SAMSUNG_SAMMFORMAT";
        if (str.compareToIgnoreCase("google_sdk") != 0 && str.compareToIgnoreCase("sdk") != 0) {
            String str3 = Build.BRAND;
            String str4 = Build.MANUFACTURER;
            if (str3 == null || str4 == null) {
                android.util.Log.e("SmartClipEffectEngine", "Unknown Brand/Manufacturer Device");
            } else {
                String str5 = Build.DEVICE;
                if (str3.compareToIgnoreCase("Samsung") != 0 && str4.compareToIgnoreCase("Samsung") != 0) {
                    android.util.Log.e("SmartClipEffectEngine", AbstractC0073a.m168t(AbstractC8471a.m17555p("Device(", str5, "), Model(", str, "), Brand("), str3, "), Manufacturer(", str4, ") is not a Saumsung device."));
                }
            }
            str2 = null;
        }
        int i11 = 2;
        int i12 = 1;
        if (str2 == null || (charArray = str2.toCharArray()) == null) {
            arrayList = null;
            bitmap = null;
        } else {
            SmartClipEffectEngineJNI.setCheckSupportingModel(charArray, charArray.length);
            if (bitmapCreateBitmap2 != null) {
                int[] outlinePath = SmartClipEffectEngineJNI.getOutlinePath(bitmapCreateBitmap2, 0);
                if (outlinePath == null) {
                    arrayList = null;
                    bitmap = null;
                } else {
                    android.util.Log.d("SmartClipEffectEngine", "array length : " + outlinePath.length);
                    if (outlinePath.length < 3) {
                        arrayList = null;
                        bitmap = null;
                    } else {
                        arrayList = new ArrayList();
                        int i13 = outlinePath[1];
                        int i14 = outlinePath[2];
                        int i15 = 0;
                        while (i15 < outlinePath.length / 3) {
                            int i16 = i15 * 3;
                            if (outlinePath[i16] == 0) {
                                arrayList.add(new Path());
                                i13 = outlinePath[i16 + 1];
                                int i17 = outlinePath[i16 + 2];
                                ((Path) AbstractC2834b.m8491h(i12, arrayList)).moveTo(i13, i17);
                                i14 = i17;
                            } else {
                                int i18 = outlinePath[i16 + 1];
                                int i19 = outlinePath[i16 + 2];
                                ((Path) AbstractC2834b.m8491h(i12, arrayList)).quadTo(i13, i14, (i13 + i18) / 2.0f, (i14 + i19) / 2.0f);
                                i13 = i18;
                                i14 = i19;
                            }
                            i15++;
                            bitmap4 = bitmap4;
                            i11 = 2;
                            i12 = 1;
                        }
                        ((Path) AbstractC2834b.m8491h(i12, arrayList)).lineTo(outlinePath[outlinePath.length - i11], outlinePath[outlinePath.length - i12]);
                        bitmap = bitmap4;
                    }
                }
            } else {
                bitmap = null;
                arrayList = null;
            }
        }
        if (arrayList == null) {
            android.util.Log.d("ClipImageLibrary", "getOutlinePaths Error");
            return bitmap;
        }
        bitmapCreateBitmap2.recycle();
        android.util.Log.d("ClipImageLibrary", "pathOutlines.size() : " + arrayList.size());
        int i21 = 0;
        while (i21 < arrayList.size()) {
            boolean z11 = true;
            PathMeasure pathMeasure = new PathMeasure((Path) arrayList.get(i21), true);
            int length = (int) pathMeasure.getLength();
            C1219i c1219i = new C1219i(2);
            float[] fArr = {0.0f, 0.0f};
            int i22 = z9 ? 1 : 0;
            while (i22 <= length) {
                pathMeasure.getPosTan((i22 / length) * pathMeasure.getLength(), fArr, null);
                ((ArrayList) c1219i.f5119b).add(new PointF(fArr[z9 ? 1 : 0], fArr[1]));
                i22++;
                z11 = true;
                z9 = false;
            }
            C4757a c4757aM2927f = c1219i.m2927f(z9 ? 1 : 0);
            if (c4757aM2927f != null) {
                c4757aM2927f.f23139f = z11;
            }
            c4757aM2927f.f23138e = z9;
            c4757aM2927f.f23137d = 45.0f;
            c4757aM2927f.f23136c = 5;
            arrayList.set(i21, c1219i.m2928h(c4757aM2927f));
            i21++;
            bitmap = null;
        }
        if (arrayList.size() > 0) {
            canvas.clipPath((Path) arrayList.get(z9 ? 1 : 0));
            for (int i23 = 1; i23 < arrayList.size() && canvas.clipPath((Path) arrayList.get(i23), Region.Op.UNION); i23++) {
            }
        }
        canvas.drawBitmap(bitmap3, 0.0f, 0.0f, bitmap);
        new Paint();
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setColor(android.R.color.white);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(4);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        for (int i24 = z9 ? 1 : 0; i24 < arrayList.size(); i24++) {
            canvas.drawPath((Path) arrayList.get(i24), paint);
        }
        Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap((int) rectF.width(), (int) rectF.height(), Bitmap.Config.ARGB_8888);
        new Canvas(bitmapCreateBitmap3).drawBitmap(bitmapCreateBitmap, new Rect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom), new Rect(z9 ? 1 : 0, z9 ? 1 : 0, (int) rectF.width(), (int) rectF.height()), (Paint) null);
        return bitmapCreateBitmap3;
    }

    /* JADX INFO: renamed from: I */
    public final Bitmap m7720I(Bitmap bitmap, Path path, int i11) {
        RectF rectF = new RectF();
        path.computeBounds(rectF, false);
        Rect rect = new Rect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        rect.left -= i11;
        rect.top -= i11;
        rect.right += i11;
        rect.bottom += i11;
        if (rect.width() <= 0 || rect.height() <= 0) {
            Log.m6504d("ShapePreviewActivity", "cropBitmap, cropBoundRect has wrong size");
            return null;
        }
        Log.m6504d("ShapePreviewActivity", "cropBoundRect = " + rect.toString());
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, config);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        mo7683C(canvas, rectF, path);
        canvas.drawColor(0, PorterDuff.Mode.CLEAR);
        Rect rect2 = new Rect(0, 0, rect.width(), rect.height());
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(rect.width(), rect.height(), config);
        new Canvas(bitmapCreateBitmap2).drawBitmap(bitmapCreateBitmap, rect, rect2, (Paint) null);
        return bitmapCreateBitmap2;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m7721J(Bitmap bitmap) {
        Bitmap bitmap2;
        if (this.f15920Q2.isEmpty() || !this.f15917O2) {
            this.f15920Q2.clear();
            bitmap2 = bitmap;
        } else {
            bitmap2 = this.f16026B3;
        }
        RectF rectF = new RectF();
        RectF rectF2 = new RectF();
        this.f16059q3.computeBounds(rectF2, false);
        Rect rect = new Rect((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
        Path path = new Path();
        path.addRect(new RectF(rect), Path.Direction.CW);
        this.f16025A3 = m7720I(bitmap, path, 3);
        Bitmap bitmapM7720I = m7720I(bitmap2, this.f16059q3, 0);
        this.f16026B3 = bitmapM7720I;
        if (bitmapM7720I == null || this.f16025A3 == null) {
            Log.m6504d("ShapePreviewActivity", "cropBitmap() mCropBitmap or mSegmentInitBitmap is null");
            return false;
        }
        if (bitmapM7720I.getWidth() <= 1 || this.f16026B3.getHeight() <= 1) {
            Log.m6504d("ShapePreviewActivity", "cropBitmap() mCropBitmap's size is too small.  mCropBitmap = [" + this.f16026B3.getWidth() + "," + this.f16026B3.getHeight() + "]");
            return false;
        }
        Rect rect2 = new Rect(0, 0, rect.width() + 6, rect.height() + 6);
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888);
            this.f16068z3 = bitmapCreateBitmap;
            if (bitmapCreateBitmap == null) {
                Log.m6504d("ShapePreviewActivity", "cropBitmap() mOriginalBitmap is null");
                return false;
            }
            Canvas canvas = new Canvas(this.f16068z3);
            this.f16060r3 = canvas;
            canvas.drawBitmap(this.f16026B3, rect2, rect2, (Paint) null);
            Path path2 = this.f16059q3;
            float f11 = -rect.left;
            float f12 = this.f16031G3;
            path2.offset(f11 + f12, (-rect.top) + f12);
            this.f16059q3.computeBounds(rectF, false);
            return true;
        } catch (IllegalArgumentException e2) {
            Log.m6502b("ShapePreviewActivity", "cropBitmap() IllegalArgumentException occurred : " + e2);
            return false;
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m7722K() {
        Log.m6504d("ShapePreviewActivity", "disableTextParsingBtn()");
        this.f15949p2.setSelected(false);
        this.f15949p2.setEnabled(false);
    }

    /* JADX INFO: renamed from: L */
    public final void m7723L(String str) {
        if (this.f16049g3.getStatus() != AsyncTask.Status.FINISHED) {
            this.f15914M.setVisibility(0);
            this.f16055m3 = true;
        } else {
            this.f16058p3.removeCallbacks(this.f16045U3);
            mo7677o();
            this.f16040P3 = str;
            m7737e0();
        }
    }

    /* JADX INFO: renamed from: M */
    public final void m7724M(boolean z9, boolean z11) {
        Paint paint = this.f16061s3;
        if (paint != null) {
            paint.setPathEffect(this.f16066x3[this.f16067y3]);
            this.f16060r3.drawPath(this.f16059q3, this.f16062t3);
            this.f16060r3.drawPath(this.f16059q3, this.f16061s3);
            if (z9) {
                this.f16047e3.post(new RunnableC6368d(this, 2));
                if (z11) {
                    m7715D();
                    return;
                }
                return;
            }
            float x2 = this.f16047e3.getX() - (this.f16032H3 * 3.0f);
            float y6 = this.f16047e3.getY() - (this.f16032H3 * 3.0f);
            Log.m6504d("ShapePreviewActivity", "drawOnceStroke() : xPos = " + x2 + " yPos = " + y6);
            this.f16047e3.post(new RunnableC6369e(this, x2, y6));
        }
    }

    /* JADX INFO: renamed from: N */
    public final void m7725N() {
        ShapePreviewTextExtractionDelegate shapePreviewTextExtractionDelegate = new ShapePreviewTextExtractionDelegate(this.f15934a, this.f15952s);
        this.f16042R3 = shapePreviewTextExtractionDelegate;
        shapePreviewTextExtractionDelegate.m7743b(new C2599d(this));
    }

    /* JADX INFO: renamed from: O */
    public PointF mo7684O(int i11, int i12, float f11, Point point) {
        float f12;
        int iM6735a = 0;
        this.f16047e3.measure(0, 0);
        float measuredWidth = this.f16047e3.getMeasuredWidth() * f11;
        float f13 = 6.0f * f11;
        if (this.f15917O2) {
            f13 = 3.0f * f11;
            f12 = f13;
        } else {
            f12 = 0.0f;
        }
        if (NavigationBarUtils.m6737c(this.f15934a) && !NavigationBarUtils.m6739e(this.f15934a) && DeviceUtils.m6316h(this.f15934a) == 8 && NavigationBarUtils.m6736b(this.f15934a) == 1) {
            iM6735a = NavigationBarUtils.m6735a(this.f15934a);
        }
        return new PointF(((point.x - i12) - measuredWidth) + f13 + iM6735a, i11 - f12);
    }

    /* JADX INFO: renamed from: P */
    public final void m7726P() {
        if (this.f16063u3.m7703d()) {
            PreviewToolbarController previewToolbarController = this.f16063u3;
            previewToolbarController.f15974H.setTextIsSelectable(false);
            previewToolbarController.f15988s.startAnimation(AnimationUtils.loadAnimation(previewToolbarController.f15982a, R.anim.bottom_toolbar_move_down));
            previewToolbarController.f15988s.setVisibility(8);
            m7735a0();
            this.f15944k2.setVisibility(0);
            SegmentImageView segmentImageView = this.f16047e3;
            segmentImageView.m7712e(this, segmentImageView.getWidth() - 6, this.f16047e3.getHeight() - 6, this.f15929X2, this.f15938d).m6701e(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.smartselect.preview.ShapePreviewActivity.8
                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    ShapePreviewActivity shapePreviewActivity = ShapePreviewActivity.this;
                    if (shapePreviewActivity.f16063u3.f15983b.getVisibility() == 8) {
                        shapePreviewActivity.f16063u3.m7701b();
                    }
                    shapePreviewActivity.findViewById(R.id.smart_select_meta_text_card_view_background).setVisibility(8);
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                }
            });
        }
    }

    /* JADX INFO: renamed from: Q */
    public final void m7727Q() {
        Log.m6501a("ShapePreviewActivity", "initView()");
        int i11 = 8;
        this.f15945l2.setVisibility(this.f15953s2 ? 0 : 8);
        this.f16064v3 = new AutoShapeController(findViewById(R.id.smart_select_auto_shape_toolbar));
        this.f16030F3 = (int) getResources().getDimension(R.dimen.estimate_stroke_width);
        this.f16031G3 = getResources().getDimensionPixelSize(R.dimen.dash_line_offset);
        PreviewToolbarController previewToolbarController = new PreviewToolbarController(findViewById(R.id.smart_select_preview_pin_toolbar), findViewById(R.id.meta_text_layout), ((SmartClipMainService) PreviewActivity.f15898c3).f15735v2);
        this.f16063u3 = previewToolbarController;
        previewToolbarController.f15980Y = new C6370f(this);
        SegmentImageView segmentImageView = (SegmentImageView) findViewById(R.id.animationview);
        this.f16047e3 = segmentImageView;
        segmentImageView.setBackgroundColor(0);
        this.f16047e3.setVisibility(8);
        this.f16047e3.setIsFullScreenActivity(this.f15900A2);
        SegmentImageView segmentImageView2 = this.f16047e3;
        segmentImageView2.f16018n2 = this.f15906G2;
        segmentImageView2.setOnTouchListener(new ViewOnTouchListenerC0203o(i11, this));
        this.f16041Q3 = (ViewGroup) findViewById(R.id.vision_text_layout);
        if (this.f15937c == null) {
            Log.m6502b("ShapePreviewActivity", "mCropRect is null! finish");
            finish();
            ((SmartClipMainService) PreviewActivity.f15898c3).m7628u();
            return;
        }
        ArrayList arrayList = this.f15912L;
        if (arrayList != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = this.f15912L;
            Rect rect = this.f15937c;
            Bitmap bitmapM6472i = ImageUtils.m6472i(this.f15952s);
            this.f16027C3 = bitmapM6472i;
            if (bitmapM6472i == null) {
                Log.m6504d("ShapePreviewActivity", "mScreenBitmap is null return false");
                Toast.makeText(new ContextThemeWrapper(this.f15934a, android.R.style.Theme.DeviceDefault.Light), getResources().getString(R.string.unable_to_capture_screen), 0).show();
                PreviewActivity.m7688c();
            } else {
                this.f16066x3 = new DashPathEffect[4];
                for (int i12 = 0; i12 < 4; i12++) {
                    this.f16066x3[i12] = new DashPathEffect(new float[]{8.0f, 8.0f}, i12 * 4);
                }
                Paint paint = new Paint(1);
                this.f16061s3 = paint;
                paint.setColor(-1);
                Paint paint2 = this.f16061s3;
                Paint.Style style = Paint.Style.STROKE;
                paint2.setStyle(style);
                this.f16061s3.setStrokeWidth(this.f16030F3);
                Paint paint3 = new Paint(1);
                this.f16062t3 = paint3;
                paint3.setColor(-16777216);
                this.f16062t3.setStyle(style);
                this.f16062t3.setStrokeWidth(this.f16030F3 + this.f16031G3);
                this.f16059q3 = new Path();
                SPenScrapLibraryWrapper sPenScrapLibraryWrapper = new SPenScrapLibraryWrapper();
                this.f16065w3 = sPenScrapLibraryWrapper;
                C1219i c1219i = sPenScrapLibraryWrapper.f17058a;
                c1219i.getClass();
                c1219i.f5119b = new ArrayList();
                C1219i c1219i2 = this.f16065w3.f17058a;
                C4757a c4757aM2927f = c1219i2.m2927f(0);
                if (c4757aM2927f != null) {
                    c4757aM2927f.f23139f = false;
                    c4757aM2927f.f23140g = false;
                    c4757aM2927f.f23138e = true;
                    c1219i2.f5120c = c4757aM2927f;
                }
                ArrayList arrayList3 = this.f16054l3;
                arrayList3.clear();
                if (!arrayList2.isEmpty()) {
                    arrayList3.add(Integer.valueOf((((Point) arrayList2.get(0)).x - rect.left) + 40));
                    arrayList3.add(Integer.valueOf((((Point) arrayList2.get(0)).y - rect.top) + 40));
                }
                int size = arrayList2.size();
                for (int i13 = 0; size > i13; i13++) {
                    ((ArrayList) this.f16065w3.f17058a.f5119b).add(new PointF(((Point) arrayList2.get(i13)).x, ((Point) arrayList2.get(i13)).y));
                    arrayList3.add(Integer.valueOf((((Point) arrayList2.get(i13)).x - rect.left) + 40));
                    arrayList3.add(Integer.valueOf((((Point) arrayList2.get(i13)).y - rect.top) + 40));
                }
                if (size > 0 && ((int) TypedValue.applyDimension(1, 1.0f, getResources().getDisplayMetrics())) <= 1) {
                    Point point = (Point) arrayList2.get(0);
                    ((ArrayList) this.f16065w3.f17058a.f5119b).add(new PointF(point.x, point.y));
                    ((ArrayList) this.f16065w3.f17058a.f5119b).add(new PointF(point.x, point.y));
                }
                Log.m6504d("ShapePreviewActivity", "PointList size  x : " + arrayList2.size());
                this.f16064v3.getClass();
                if (((SmartClipMainService) PreviewActivity.f15898c3).f15716c == SmartClipUtils.SelectMode.LASSO_MODE) {
                    Path pathM7659a = this.f16064v3.m7659a(this.f16065w3, 0);
                    if (pathM7659a != null) {
                        this.f16059q3 = pathM7659a;
                    }
                } else {
                    this.f16059q3.reset();
                    this.f16059q3.addRect(new RectF(rect.left, rect.top, rect.right, rect.bottom), Path.Direction.CW);
                }
                if (!m7721J(this.f16027C3)) {
                    Log.m6504d("ShapePreviewActivity", "setCropImage() Fail to cropBitmap.");
                }
            }
            Log.m6504d("ShapePreviewActivity", "setCropImage is null! finish");
            Log.m6502b("ShapePreviewActivity", "setPointValue() returns false. finishing...");
            finish();
            ((SmartClipMainService) PreviewActivity.f15898c3).m7628u();
            return;
        }
        this.f16047e3.setImageBitmap(this.f16068z3);
        this.f16047e3.setVisibility(0);
        if (ObjectCaptureFeature.m8288a(this.f15934a)) {
            BaseClipperStatus baseClipperStatus = this.f15921R2.f17734N;
            baseClipperStatus.getClass();
            if (!(baseClipperStatus instanceof UnsupportedClipperStatus)) {
                ObjectCaptureHandler objectCaptureHandler = this.f15921R2;
                Bitmap bitmap = this.f16026B3;
                objectCaptureHandler.m8335m(bitmap, bitmap.getWidth(), this.f16026B3.getHeight());
                this.f15921R2.m8336n(new PointF(this.f16047e3.getX(), this.f16047e3.getY()), 1.0f);
            }
        }
        AsyncSaveFileTask asyncSaveFileTask = new AsyncSaveFileTask();
        this.f16049g3 = asyncSaveFileTask;
        Executor executor = AsyncTask.THREAD_POOL_EXECUTOR;
        asyncSaveFileTask.executeOnExecutor(executor, new Void[0]);
        if (!FeatureUtils.m6381e(this.f15934a)) {
            SemSmartClipDataRepository semSmartClipDataRepository = this.f15939e;
            SaveRawImageFileAsyncTask saveRawImageFileAsyncTask = new SaveRawImageFileAsyncTask();
            saveRawImageFileAsyncTask.f15998a = 0L;
            saveRawImageFileAsyncTask.f15999b = semSmartClipDataRepository;
            saveRawImageFileAsyncTask.f16000c = new C6370f(this);
            saveRawImageFileAsyncTask.executeOnExecutor(executor, this.f16026B3, AbstractC10177l0.m19441g(this.f15934a.getFilesDir().getAbsolutePath() + File.separator + Environment.DIRECTORY_PICTURES, "/bitmapImage.raw"));
        }
        this.f16038N3 = DeviceUtils.m6321j0(this.f15934a);
    }

    /* JADX INFO: renamed from: R */
    public boolean mo7707R() {
        return true;
    }

    /* JADX INFO: renamed from: S */
    public final void m7728S() {
        if (this.f15954t2) {
            PreviewToolbarController previewToolbarController = this.f16063u3;
            previewToolbarController.getClass();
            Log.m6504d("ShapePreviewToolbarController", "disablePinToTopBtn()");
            TextView textView = previewToolbarController.f15984c;
            textView.setSelected(false);
            textView.setEnabled(false);
            previewToolbarController.f15985d.setEnabled(false);
        }
        m7722K();
        this.f15917O2 = true;
        this.f16057o3 = SemSegmentation.Mode.AUTO_WITH_FG_LOOP_MARKER;
        Handler handler = this.f16058p3;
        Runnable runnable = this.f16045U3;
        handler.removeCallbacks(runnable);
        this.f15920Q2.clear();
        this.f16053k3.clear();
        this.f16047e3.setSegmentMode(this.f16057o3);
        m7732W(true);
        this.f15944k2.setVisibility(8);
        if (FeatureUtils.m6381e(this.f15934a)) {
            m7718G();
        }
        m7715D();
        SegmentAsyncTask segmentAsyncTask = this.f16048f3;
        if (segmentAsyncTask == null || segmentAsyncTask.getStatus() == AsyncTask.Status.FINISHED) {
            m7731V(3);
            try {
                this.f15918P2 = SemSegmentation.getInstance(this.f16025A3);
            } catch (Exception e2) {
                Log.m6502b("ShapePreviewActivity", e2.toString());
            }
            SegmentAsyncTask segmentAsyncTask2 = new SegmentAsyncTask(AsyncTaskMode.AUTOSHAPE_MODE);
            this.f16048f3 = segmentAsyncTask2;
            segmentAsyncTask2.execute(new Void[0]);
        } else {
            Log.m6502b("ShapePreviewActivity", "onClick : mSegmentLoopBtn / Segmentation is already running!");
        }
        m7724M(false, true);
        SmartCaptureSamsungAnalyticsUtils.m6195a(this.f15909I2, "3031");
        this.f16047e3.setVisibility(0);
        AutoShapeController autoShapeController = this.f16064v3;
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(autoShapeController.f15851a, R.anim.preview_toolbar_fade_in);
        animationLoadAnimation.setInterpolator(new SineInOut33());
        View view = autoShapeController.f15852b;
        view.setVisibility(0);
        view.startAnimation(animationLoadAnimation);
        this.f16063u3.m7702c();
        mo7680t();
        if (handler != null) {
            handler.removeCallbacks(runnable);
        }
    }

    /* JADX INFO: renamed from: T */
    public final void m7729T(int i11, int i12) {
        if (this.f15917O2 && !this.f16063u3.m7703d()) {
            m7717F(i11, i12);
        } else if (!this.f16063u3.m7703d()) {
            mo7671f();
        } else {
            m7726P();
            mo7680t();
        }
    }

    /* JADX INFO: renamed from: U */
    public final void m7730U() {
        SemSegmentation.Mode mode = this.f16057o3;
        if (mode == SemSegmentation.Mode.AUTO_WITH_FG_LOOP_MARKER || mode == SemSegmentation.Mode.NONE || mode == SemSegmentation.Mode.MANUAL_WITH_FG_STROKE_MARKER || mode == SemSegmentation.Mode.MANUAL_WITH_BG_STROKE_MARKER) {
            m7734Y(mode);
        }
    }

    /* JADX INFO: renamed from: V */
    public final void m7731V(int i11) {
        AutoShapeController autoShapeController = this.f16064v3;
        SPenScrapLibraryWrapper sPenScrapLibraryWrapper = this.f16065w3;
        autoShapeController.getClass();
        sPenScrapLibraryWrapper.getClass();
        Path pathM7659a = this.f16064v3.m7659a(this.f16065w3, i11);
        if (pathM7659a != null) {
            this.f16059q3 = pathM7659a;
        }
        m7721J(this.f16027C3);
    }

    /* JADX INFO: renamed from: W */
    public final void m7732W(boolean z9) {
        SemSegmentation semSegmentation;
        boolean[] zArr = {false, false};
        if (!z9 && this.f15917O2 && (semSegmentation = this.f15918P2) != null) {
            zArr[0] = semSegmentation.canUndo();
            zArr[1] = this.f15918P2.canRedo();
        }
        if (this.f15942i2 != null) {
            ((ImageView) findViewById(R.id.smart_select_auto_shape_undo_selected_shape)).setEnabled(zArr[0]);
            this.f15942i2.setFocusable(zArr[0]);
        }
        if (this.f15943j2 != null) {
            ((ImageView) findViewById(R.id.smart_select_auto_shape_redo_selected_shape)).setEnabled(zArr[1]);
            this.f15943j2.setFocusable(zArr[1]);
        }
        m7730U();
    }

    /* JADX INFO: renamed from: X */
    public void m7733X() {
        Log.m6501a("ShapePreviewActivity", "setImageAfterAutoSelect()");
        SegmentAsyncTask segmentAsyncTask = this.f16048f3;
        if (segmentAsyncTask != null && segmentAsyncTask.getStatus() == AsyncTask.Status.RUNNING) {
            Log.m6501a("ShapePreviewActivity", "mSegmentAsyncTask is running, so do not finish.");
            return;
        }
        m7735a0();
        this.f16063u3.m7700a();
        this.f16063u3.m7701b();
        this.f16064v3.m7660b();
        SemSegmentation.Mode mode = SemSegmentation.Mode.NONE;
        m7734Y(mode);
        this.f15944k2.setVisibility(0);
        this.f16047e3.setImageBitmap(m7719H());
        this.f16047e3.setSegmentMode(mode);
        this.f16047e3.setDrawStroke(true);
        this.f16057o3 = mode;
        if (FeatureUtils.m6381e(this.f15934a)) {
            mo7677o();
            m7725N();
        }
        this.f16033I3 = true;
        m7715D();
        mo7680t();
    }

    /* JADX INFO: renamed from: Y */
    public final void m7734Y(SemSegmentation.Mode mode) {
        if (mode == SemSegmentation.Mode.MANUAL_WITH_BG_STROKE_MARKER) {
            this.f15925V1.setSelected(false);
            this.f15941h2.setSelected(true);
        } else {
            this.f15925V1.setSelected(true);
            this.f15941h2.setSelected(false);
        }
    }

    /* JADX INFO: renamed from: a0 */
    public final void m7735a0() {
        Log.m6504d("ShapePreviewActivity", "showTextParsingBtn()");
        String str = this.f16029E3;
        if (str == null || str.length() == 0) {
            m7722K();
        } else {
            this.f15949p2.setVisibility(0);
            this.f15949p2.setEnabled(true);
        }
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity
    /* JADX INFO: renamed from: b */
    public final void mo7669b() {
        Bitmap bitmap = this.f16027C3;
        if (bitmap != null && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
        Bitmap bitmap2 = this.f16068z3;
        if (bitmap2 == null || bitmap2.isRecycled()) {
            return;
        }
        bitmap2.recycle();
    }

    /* JADX INFO: renamed from: b0 */
    public final void m7736b0() {
        new Handler().postDelayed(new RunnableC2598c(1, this), this.f15900A2 ? 500L : 0L);
        Resources resources = getResources();
        ViewHelper.m6759f(findViewById(R.id.content_view), resources.getDimensionPixelSize(R.dimen.activity_corner_blur_radius), resources.getColor(R.color.smart_select_blur_background_dim_color, null), isInMultiWindowMode());
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.f15934a, R.anim.bottom_toolbar_move_up);
        animationLoadAnimation.setInterpolator(new SineInOut80());
        this.f15944k2.setVisibility(0);
        this.f15944k2.startAnimation(animationLoadAnimation);
        this.f16058p3.post(this.f16045U3);
    }

    /* JADX INFO: renamed from: c0 */
    public abstract void mo7685c0();

    /* JADX INFO: renamed from: d0 */
    public void mo7686d0(final String str) {
        Bitmap bitmap = this.f16027C3;
        if ((bitmap != null && bitmap.getWidth() != DeviceUtils.m6332p(this.f15934a, null).x) || DeviceUtils.m6325l0(this.f15934a)) {
            if (PreviewActivity.f15898c3 != null) {
                m7714Z(str);
            }
            finish();
            overridePendingTransition(0, 0);
            return;
        }
        Rect rect = this.f15937c;
        int iM6340t = rect.left;
        int i11 = rect.top;
        if (DeviceUtils.m6287L(this.f15934a) && !DeviceUtils.m6294S(this.f15934a)) {
            iM6340t -= DeviceUtils.m6340t(this.f15934a);
        }
        MoveAnimationSet moveAnimationSetM7709b = this.f16047e3.m7709b(this.f15934a, iM6340t, i11);
        ObjectCaptureDrawHelperWrapper objectCaptureDrawHelperWrapper = this.f15921R2.f17749l;
        if (objectCaptureDrawHelperWrapper != null ? objectCaptureDrawHelperWrapper.f17623a.isObjectSelected() : false) {
            this.f15922S2.clearAnimation();
            int x2 = iM6340t - ((int) this.f16047e3.getX());
            int y6 = i11 - ((int) this.f16047e3.getY());
            FrameLayout frameLayout = this.f15922S2;
            moveAnimationSetM7709b.m6700d(frameLayout, frameLayout.getX() + x2, this.f15922S2.getY() + y6);
        }
        moveAnimationSetM7709b.m6701e(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.smartselect.preview.ShapePreviewActivity.9
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                if (PreviewActivity.f15898c3 != null) {
                    ShapePreviewActivity.m7714Z(str);
                    ShapePreviewActivity.this.m7691g(true);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }
        });
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 6) {
            int rawX = (int) motionEvent.getRawX();
            Point point = this.f16044T3;
            point.x = rawX;
            point.y = (int) motionEvent.getRawY();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: e0 */
    public final void m7737e0() {
        Intent intent = new Intent();
        intent.setClassName(this.f15934a.getPackageName(), "com.samsung.android.app.smartcapture.screenwriter.ScreenWriterActivity");
        intent.setFlags(67108864);
        intent.putExtra("savepath", this.f15952s);
        intent.putExtra("from", "smartclipsvc");
        intent.putExtra("tooltype", this.f15954t2 ? "spen" : "edge");
        intent.putExtra("smartselect_type", this.f16040P3);
        intent.putExtra("startFromEdge", ((SmartClipMainService) PreviewActivity.f15898c3).f15725m2 == SmartClipUtils.SmartSelectLaunchMode.MODE_EDGE);
        Log.m6504d("ShapePreviewActivity", "start ScreenWriterActivity() mSavedFilePath = " + this.f15952s + " smartSelectOptionSelected = " + this.f16040P3);
        try {
            startActivityForResult(intent, 1);
            ((SmartClipMainService) PreviewActivity.f15898c3).m7630w(true);
        } catch (ActivityNotFoundException e2) {
            Log.m6502b("ShapePreviewActivity", " ScreenWriterActivity ActivityNotFoundException" + e2);
        }
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity
    /* JADX INFO: renamed from: f */
    public final void mo7671f() {
        SmartSelectEnv smartSelectEnv;
        SegmentAsyncTask segmentAsyncTask = this.f16048f3;
        if (segmentAsyncTask != null && segmentAsyncTask.getStatus() == AsyncTask.Status.RUNNING) {
            Log.m6501a("ShapePreviewActivity", "mSegmentAsyncTask is running, so do not finish.");
            return;
        }
        MoveAnimationSet moveAnimationSet = this.f16052j3;
        AnimatorSet animatorSet = moveAnimationSet.f13415d;
        if (animatorSet.isStarted()) {
            animatorSet.cancel();
        }
        moveAnimationSet.f13417f = true;
        getWindow().getInsetsController().show(WindowInsets.Type.statusBars());
        this.f15910J2 = true;
        PreviewActivity.PrepareShareAndPostExecute prepareShareAndPostExecute = this.f16050h3;
        if (prepareShareAndPostExecute != null && prepareShareAndPostExecute.getStatus() == AsyncTask.Status.RUNNING) {
            this.f16050h3.cancel(true);
        }
        PreviewActivity.PrepareShareAndPostExecute prepareShareAndPostExecute2 = this.f16051i3;
        if (prepareShareAndPostExecute2 != null && prepareShareAndPostExecute2.getStatus() == AsyncTask.Status.RUNNING) {
            this.f16051i3.cancel(true);
        }
        if (FeatureUtils.m6381e(this.f15934a)) {
            m7718G();
        }
        if ((this.f15904E2 || isInMultiWindowMode()) && (smartSelectEnv = PreviewActivity.f15898c3) != null) {
            this.f15904E2 = false;
            ((SmartClipMainService) smartSelectEnv).m7617j();
            ((SmartClipMainService) PreviewActivity.f15898c3).m7619l().getDecorView().setVisibility(0);
            finish();
            return;
        }
        if (this.f15954t2) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.f15934a, R.anim.preview_image_fade_out);
            this.f16047e3.setVisibility(8);
            this.f16047e3.startAnimation(animationLoadAnimation);
        }
        m7716E();
        this.f16064v3.m7660b();
        if (this.f16063u3.f15983b.getVisibility() == 0) {
            this.f16063u3.m7702c();
        }
        SmartSelectEnv smartSelectEnv2 = PreviewActivity.f15898c3;
        if (smartSelectEnv2 != null) {
            ((SmartClipMainService) smartSelectEnv2).m7617j();
        }
        if (this.f15954t2) {
            SmartSelectEnv smartSelectEnv3 = PreviewActivity.f15898c3;
            if (smartSelectEnv3 != null) {
                ((SmartClipMainService) smartSelectEnv3).m7619l().getDecorView().setVisibility(0);
                m7691g(true);
                SmartCaptureSamsungAnalyticsUtils.m6200f("300");
            }
        } else {
            mo7686d0("edge");
        }
        this.f15921R2.m8332j(Boolean.FALSE);
    }

    /* JADX INFO: renamed from: f0 */
    public final void m7738f0() {
        if (this.f15920Q2 != null) {
            float width = this.f16047e3.getWidth() / this.f16025A3.getWidth();
            float height = this.f16047e3.getHeight() / this.f16025A3.getHeight();
            Matrix matrix = new Matrix();
            matrix.setScale(width, height);
            for (Path path : this.f15920Q2) {
                path.transform(matrix);
                this.f16047e3.setDrawResultPath(path);
            }
        }
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity
    /* JADX INFO: renamed from: h */
    public final float mo7672h() {
        int[] iArr = new int[2];
        this.f16047e3.getLocationOnScreen(iArr);
        return iArr[0];
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity
    /* JADX INFO: renamed from: i */
    public final float mo7673i() {
        int[] iArr = new int[2];
        this.f16047e3.getLocationOnScreen(iArr);
        return iArr[1];
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity
    /* JADX INFO: renamed from: k */
    public final void mo7674k(int i11, int i12) {
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:55:0x0241  */
    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity
    /* JADX INFO: renamed from: m */
    public final boolean mo7675m() {
        float height;
        PointF pointFMo7684O;
        if (((SmartClipMainService) PreviewActivity.f15898c3).m7623p()) {
            Toast.makeText(new ContextThemeWrapper(this.f15934a, android.R.style.Theme.DeviceDefault.Light), getString(R.string.remove_pinned_image_and_try_again), 0).show();
            Log.m6504d("ShapePreviewActivity", "onClick : The Pin service is already running!");
            return false;
        }
        mo7677o();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f15934a.getFilesDir().getAbsolutePath());
        String strM19442h = AbstractC10177l0.m19442h(AbstractC0073a.m167s(sb2, File.separator, "Pin"), "/", "SmartSelect_Pin".concat(this.f16039O3.equals("image/jpeg") ? ".jpg" : ".png"));
        File parentFile = new File(strM19442h).getParentFile();
        if (parentFile == null) {
            Log.m6502b("ShapePreviewActivity", "pinToTop : failed to create file");
            return false;
        }
        if (!parentFile.exists() && !parentFile.mkdir()) {
            Log.m6502b("ShapePreviewActivity", "pinToTop : make directory failed : " + parentFile.getAbsolutePath());
            return false;
        }
        new Thread(new RunnableC6343c(2, this, strM19442h)).start();
        if (this.f15935a3.m6590t()) {
            Log.m6501a("ShapePreviewActivity", "pinToTop() : Preview is running as MultiWindowMode");
            height = this.f16047e3.getHeight() / this.f15937c.height();
        } else {
            this.f15935a3.getClass();
            if (MultiWindowManagerReflection.m6580s()) {
                Log.m6501a("ShapePreviewActivity", "pinToTop() : Preview is running as MultiWindowMode");
                height = this.f16047e3.getHeight() / this.f15937c.height();
            } else {
                height = SmartClipUtils.m7747b(this.f15934a, this.f15937c);
            }
        }
        m7698y(strM19442h, height, false);
        String str = this.f15909I2;
        if ("303".equals(str)) {
            SmartCaptureSamsungAnalyticsUtils.m6195a(str, "3033");
        } else if ("307".equals(str)) {
            SmartCaptureSamsungAnalyticsUtils.m6195a(str, "3072");
        }
        SegmentImageView segmentImageView = this.f16047e3;
        if (this.f15935a3.m6590t()) {
            ((SmartClipMainService) PreviewActivity.f15898c3).m7628u();
            finish();
            overridePendingTransition(0, 0);
        } else {
            this.f15935a3.getClass();
            if (MultiWindowManagerReflection.m6580s()) {
                ((SmartClipMainService) PreviewActivity.f15898c3).m7628u();
                finish();
                overridePendingTransition(0, 0);
            } else if (DeviceUtils.m6325l0(this.f15934a)) {
                m7691g(false);
            } else {
                SmartClipAnimator smartClipAnimator = new SmartClipAnimator(this.f15934a);
                segmentImageView.measure(0, 0);
                float measuredWidth = segmentImageView.getMeasuredWidth();
                float measuredHeight = segmentImageView.getMeasuredHeight();
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, height);
                valueAnimatorOfFloat.addUpdateListener(new C1704a(segmentImageView, measuredWidth, measuredHeight, 0));
                smartClipAnimator.f13416e.add(valueAnimatorOfFloat);
                smartClipAnimator.f13415d.setInterpolator(new PathInterpolator(0.5f, 0.0f, 0.1f, 1.0f));
                smartClipAnimator.m6699c(getResources().getInteger(R.integer.rectangle_pin_to_screen_animation_move_duration));
                Resources resources = getResources();
                float dimension = resources.getDimension(R.dimen.estimate_stroke_width);
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.pin_ui_thumbnail_frame_padding);
                int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.pin_ui_floating_right_margin) + dimensionPixelSize;
                int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.pin_ui_floating_top_padding) + StatusBarUtils.m6748a(this.f15934a) + dimensionPixelSize;
                float integer = resources.getInteger(R.integer.pin_resize_scale_rate) / 100.0f;
                Point pointM6342u = DeviceUtils.m6342u(this.f15934a);
                if (pointM6342u.y * 0.85f < this.f15937c.height()) {
                    integer = resources.getInteger(R.integer.pin_resize_scale_rate_big_height) / 100.0f;
                }
                float fM7747b = SmartClipUtils.m7747b(this.f15934a, this.f15937c);
                if (DeviceUtils.m6287L(this.f15934a)) {
                    dimensionPixelSize2 += DeviceUtils.m6340t(this.f15934a);
                }
                if (fM7747b > integer) {
                    Point pointM6999e = PinScreenUtils.m6999e(fM7747b, this.f15937c);
                    float f11 = (fM7747b / 2.0f) * dimension;
                    pointFMo7684O = this.f15937c.height() < this.f15937c.width() ? new PointF(((pointM6342u.x - pointM6999e.x) - dimensionPixelSize2) - f11, (dimensionPixelSize3 + (((int) (pointM6999e.y - (this.f15937c.height() * fM7747b))) / 2)) - f11) : new PointF((((pointM6342u.x - pointM6999e.x) - dimensionPixelSize2) + (((int) (pointM6999e.x - (this.f15937c.width() * fM7747b))) / 2)) - f11, dimensionPixelSize3 - f11);
                } else {
                    pointFMo7684O = mo7684O(dimensionPixelSize3, dimensionPixelSize2, integer, pointM6342u);
                }
                smartClipAnimator.m6700d(segmentImageView, pointFMo7684O.x, pointFMo7684O.y);
                m7689a();
                smartClipAnimator.m6701e(null);
            }
        }
        return true;
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity
    /* JADX INFO: renamed from: n */
    public final void mo7676n(final C2115b c2115b) {
        PreviewActivity.PrepareShareAndPostExecute prepareShareAndPostExecute = this.f16051i3;
        if (prepareShareAndPostExecute == null || prepareShareAndPostExecute.getStatus() != AsyncTask.Status.RUNNING) {
            PreviewActivity.PrepareShareAndPostExecute prepareShareAndPostExecute2 = new PreviewActivity.PrepareShareAndPostExecute(new PreviewActivity.PostExecutor() { // from class: com.samsung.android.app.smartcapture.smartselect.preview.ShapePreviewActivity.10
                @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity.PostExecutor
                /* JADX INFO: renamed from: a */
                public final void mo5191a() {
                    ShapePreviewActivity shapePreviewActivity = ShapePreviewActivity.this;
                    c2115b.m5193e(MediaUtils.m6435e(shapePreviewActivity, new File(shapePreviewActivity.f15952s)));
                    shapePreviewActivity.m7699z();
                    shapePreviewActivity.f16056n3 = false;
                    shapePreviewActivity.f16058p3.removeCallbacks(shapePreviewActivity.f16045U3);
                }
            });
            this.f16051i3 = prepareShareAndPostExecute2;
            prepareShareAndPostExecute2.execute(new Void[0]);
        }
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity
    /* JADX INFO: renamed from: o */
    public final void mo7677o() {
        mo7694p(m7719H());
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        int iHeight;
        super.onClick(view);
        int id2 = view.getId();
        if (id2 == R.id.tool_button_extract_text) {
            if (m7692j()) {
                Log.m6501a("ShapePreviewActivity", "onClick : tool_button_extract_text");
                Log.m6501a("ShapePreviewActivity", "showMetaTextCardView()");
                SegmentImageView segmentImageView = this.f16047e3;
                PreviewToolbarController previewToolbarController = this.f16063u3;
                previewToolbarController.f15988s.measure(0, 0);
                int measuredHeight = previewToolbarController.f15988s.getMeasuredHeight();
                int x2 = (int) this.f16047e3.getX();
                int height = this.f16047e3.getHeight();
                Rect rectM6285J = DeviceUtils.m6285J(this, segmentImageView.f16021s);
                if (height > rectM6285J.height() - measuredHeight) {
                    iHeight = segmentImageView.getResources().getDimensionPixelSize(R.dimen.smart_select_meta_text_card_move_image_top_margin) + (((rectM6285J.height() / 2) - (height / 2)) - ((rectM6285J.height() - height) / 2));
                } else {
                    iHeight = ((rectM6285J.height() - measuredHeight) / 2) - (height / 2);
                }
                this.f16047e3.post(new RunnableC2597b(this, segmentImageView.m7709b(this, x2, iHeight), 1));
                this.f15909I2 = "331";
                SmartCaptureSamsungAnalyticsUtils.m6200f("331");
                if (this.f15953s2) {
                    SmartCaptureSamsungAnalyticsUtils.m6195a(this.f15909I2, "3032");
                } else {
                    SmartCaptureSamsungAnalyticsUtils.m6195a(this.f15909I2, "3032");
                }
                String str = this.f16029E3;
                if (str == null || str.trim().isEmpty()) {
                    return;
                }
                PreviewToolbarController previewToolbarController2 = this.f16063u3;
                previewToolbarController2.f15974H.setText(previewToolbarController2.f15977Q);
                previewToolbarController2.f15974H.setTextIsSelectable(true);
                previewToolbarController2.f15988s.startAnimation(AnimationUtils.loadAnimation(previewToolbarController2.f15982a, R.anim.bottom_toolbar_move_up));
                previewToolbarController2.f15988s.setVisibility(0);
                if (previewToolbarController2.f15983b.getVisibility() == 0) {
                    previewToolbarController2.m7702c();
                    return;
                }
                return;
            }
            return;
        }
        ArrayList arrayList = this.f16053k3;
        if (id2 == R.id.smart_select_auto_shape_add_selected_shape) {
            if (this.f16056n3) {
                Log.m6502b("ShapePreviewActivity", "auto shape, add - segment is working");
                return;
            }
            SemSegmentation.Mode mode = this.f16057o3;
            SemSegmentation.Mode mode2 = SemSegmentation.Mode.MANUAL_WITH_FG_STROKE_MARKER;
            if (mode == mode2) {
                Log.m6502b("ShapePreviewActivity", "duplicate execution. - shape_add_btn");
                return;
            }
            this.f16057o3 = mode2;
            arrayList.clear();
            m7730U();
            SmartCaptureSamsungAnalyticsUtils.m6195a(this.f15909I2, "3052");
            return;
        }
        if (id2 == R.id.smart_select_auto_shape_remove_selected_shape) {
            if (this.f16056n3) {
                Log.m6502b("ShapePreviewActivity", "auto shape, remove - segment is working");
                return;
            }
            SemSegmentation.Mode mode3 = this.f16057o3;
            SemSegmentation.Mode mode4 = SemSegmentation.Mode.MANUAL_WITH_BG_STROKE_MARKER;
            if (mode3 == mode4) {
                Log.m6502b("ShapePreviewActivity", "duplicate execution. - shape_delete_btn");
                return;
            }
            this.f16057o3 = mode4;
            arrayList.clear();
            m7730U();
            SmartCaptureSamsungAnalyticsUtils.m6195a(this.f15909I2, "3053");
            return;
        }
        if (id2 == R.id.smart_select_auto_shape_redo_selected_shape) {
            if (this.f16056n3) {
                Log.m6502b("ShapePreviewActivity", "auto shape, redo - segment is working");
            }
            if (!this.f15917O2) {
                m7731V(0);
            } else if (this.f15918P2.canRedo()) {
                this.f16047e3.m7708a();
                this.f15918P2.redo();
                ArrayList arrayList2 = SemSegmentation.Result.segmentContour;
                this.f15920Q2 = arrayList2;
                if (arrayList2 != null) {
                    Log.m6501a("ShapePreviewActivity", "setDrawResultPath count = " + this.f15920Q2.size());
                    Iterator it = this.f15920Q2.iterator();
                    while (it.hasNext()) {
                        this.f16047e3.setDrawResultPath((Path) it.next());
                    }
                }
                m7732W(false);
            }
            SmartCaptureSamsungAnalyticsUtils.m6195a(this.f15909I2, "3055");
            return;
        }
        if (id2 == R.id.smart_select_auto_shape_undo_selected_shape) {
            if (this.f16056n3) {
                Log.m6502b("ShapePreviewActivity", "auto shape, undo - segment is working");
            }
            if (!this.f15917O2) {
                m7731V(0);
            } else if (this.f15918P2.canUndo()) {
                this.f16047e3.m7708a();
                this.f15918P2.undo();
                ArrayList arrayList3 = SemSegmentation.Result.segmentContour;
                this.f15920Q2 = arrayList3;
                if (arrayList3 != null) {
                    Log.m6501a("ShapePreviewActivity", "setDrawResultPath count = " + this.f15920Q2.size());
                    Iterator it2 = this.f15920Q2.iterator();
                    while (it2.hasNext()) {
                        this.f16047e3.setDrawResultPath((Path) it2.next());
                    }
                }
                m7732W(false);
            } else {
                this.f15920Q2.clear();
                this.f16047e3.m7708a();
                m7731V(0);
                this.f15917O2 = false;
                this.f16058p3.post(this.f16045U3);
            }
            SmartCaptureSamsungAnalyticsUtils.m6195a(this.f15909I2, "3054");
        }
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        boolean zM6321j0 = DeviceUtils.m6321j0(this.f15934a);
        if (this.f16038N3 != zM6321j0) {
            this.f16038N3 = zM6321j0;
            if (this.f16063u3.m7703d()) {
                m7726P();
                mo7680t();
            }
        }
        SegmentImageView segmentImageView = this.f16047e3;
        if (segmentImageView != null) {
            segmentImageView.postDelayed(new RunnableC6368d(this, 3), 10L);
        }
        if (ObjectCaptureFeature.m8288a(this.f15934a)) {
            this.f15921R2.m8332j(Boolean.FALSE);
        }
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity, android.app.Activity
    public final void onDestroy() {
        Log.m6501a("ShapePreviewActivity", "onDestroy()");
        SemSegmentation semSegmentation = this.f15918P2;
        if (semSegmentation != null) {
            semSegmentation.release();
        }
        BroadcastReceiver broadcastReceiver = this.f15931Y2;
        if (broadcastReceiver != null) {
            try {
                unregisterReceiver(broadcastReceiver);
            } catch (IllegalArgumentException e2) {
                Log.m6502b("ShapePreviewActivity", e2.toString());
            }
        }
        BroadcastReceiver broadcastReceiver2 = this.f15933Z2;
        if (broadcastReceiver2 != null) {
            try {
                C0113c.m332a(this).m333b(broadcastReceiver2);
            } catch (IllegalArgumentException e11) {
                Log.m6502b("ShapePreviewActivity", e11.toString());
            }
        }
        Handler handler = this.f16058p3;
        if (handler != null) {
            handler.removeCallbacks(this.f16045U3);
        }
        super.onDestroy();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i11, KeyEvent keyEvent) {
        StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "onKeyUp : code=", " action=");
        sbM19444j.append(keyEvent.getAction());
        Log.m6501a("ShapePreviewActivity", sbM19444j.toString());
        if (i11 == 111) {
            mo7671f();
        }
        return super.onKeyUp(i11, keyEvent);
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity, android.app.Activity
    public final void onMultiWindowModeChanged(boolean z9, Configuration configuration) {
        this.f16047e3.setIsFullScreenActivity(!z9);
        super.onMultiWindowModeChanged(z9, configuration);
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity, android.app.Activity
    public final void onPause() {
        Log.m6504d("ShapePreviewActivity", "onPause()");
        overridePendingTransition(R.anim.preview_image_fade_in, 0);
        super.onPause();
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity, android.app.Activity
    public final void onResume() {
        Log.m6504d("ShapePreviewActivity", "onResume()");
        overridePendingTransition(0, 0);
        this.f16047e3.f16019o2 = true;
        mo7680t();
        super.onResume();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z9) {
        if (z9) {
            Handler handler = this.f16058p3;
            Runnable runnable = this.f16045U3;
            handler.removeCallbacks(runnable);
            if (this.f15917O2) {
                return;
            }
            handler.post(runnable);
        }
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity
    /* JADX INFO: renamed from: p */
    public final void mo7694p(Bitmap bitmap) {
        SemSmartClipDataRepository semSmartClipDataRepository;
        String str = this.f16039O3.equals("image/jpeg") ? ".jpg" : ".png";
        String str2 = this.f15934a.getFilesDir().getAbsolutePath() + File.separator + Environment.DIRECTORY_PICTURES;
        String strM6412n = FileUtils.m6412n(System.currentTimeMillis(), SmartCaptureConstants.f13410b, FileUtils.m6417s(this.f15952s));
        String str3 = strM6412n;
        int i11 = 1;
        while (new File(str2, AbstractC10177l0.m19441g(str3, str)).exists()) {
            str3 = strM6412n + "_" + i11;
            i11++;
        }
        this.f15952s = AbstractC10177l0.m19442h(str2, "/", AbstractC10177l0.m19441g(str3, str));
        if (bitmap == null) {
            Log.m6502b("ShapePreviewActivity", "saveImageFile : bitmap is null!");
            return;
        }
        if (str.equals(".png")) {
            ImageUtils.m6471h(bitmap, this.f15952s, Bitmap.CompressFormat.PNG);
        } else {
            ImageUtils.m6471h(bitmap, this.f15952s, Bitmap.CompressFormat.JPEG);
        }
        String str4 = this.f15952s;
        if (str4 == null || (semSmartClipDataRepository = this.f15939e) == null) {
            return;
        }
        semSmartClipDataRepository.setCapturedImage(str4, this.f16034J3);
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity
    /* JADX INFO: renamed from: r */
    public final void mo7678r(Boolean bool) {
        Bitmap bitmapM7719H = m7719H();
        boolean z9 = !this.f15917O2 ? !mo7707R() : false;
        SaveImageInBackgroundData saveImageInBackgroundData = new SaveImageInBackgroundData();
        saveImageInBackgroundData.f15989a = this.f15934a;
        saveImageInBackgroundData.f15990b = bitmapM7719H;
        saveImageInBackgroundData.f15992d = FileUtils.m6417s(this.f15952s);
        saveImageInBackgroundData.f15991c = z9 ? Bitmap.CompressFormat.JPEG : Bitmap.CompressFormat.PNG;
        SmartClipDataExtractor.WebData webData = this.f15940f;
        if (webData != null) {
            saveImageInBackgroundData.f15993e = webData;
        }
        SaveImageInBackgroundTask saveImageInBackgroundTask = new SaveImageInBackgroundTask();
        saveImageInBackgroundTask.f15997d = new C6370f(this);
        saveImageInBackgroundTask.execute(saveImageInBackgroundData);
        boolean z11 = DeviceUtils.m6315g0(this.f15934a) && !PackageUtils.m6556b(this.f15934a, "com.sec.android.gallery3d");
        if (bool.booleanValue() && !z11) {
            Toast.makeText(new ContextThemeWrapper(this.f15934a, android.R.style.Theme.DeviceDefault.DayNight), getResources().getString(R.string.save_in_gallery_noti_ticker), 0).show();
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.f15934a, R.anim.preview_image_fade_out);
        this.f16047e3.setVisibility(8);
        this.f16047e3.startAnimation(animationLoadAnimation);
        m7716E();
        this.f16063u3.m7702c();
        this.f16064v3.m7660b();
        this.f16058p3.removeCallbacks(this.f16045U3);
        ((SmartClipMainService) PreviewActivity.f15898c3).m7628u();
        m7691g(true);
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity
    /* JADX INFO: renamed from: v */
    public final void mo7681v() {
        mo7697w(null);
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity
    /* JADX INFO: renamed from: w */
    public final void mo7697w(Bitmap bitmap) {
        Log.m6501a("ShapePreviewActivity", "shareSmartClipData()");
        PreviewActivity.PrepareShareAndPostExecute prepareShareAndPostExecute = this.f16050h3;
        if (prepareShareAndPostExecute == null || prepareShareAndPostExecute.getStatus() != AsyncTask.Status.RUNNING) {
            PreviewActivity.PrepareShareAndPostExecute prepareShareAndPostExecute2 = new PreviewActivity.PrepareShareAndPostExecute(new PreviewActivity.PostExecutor() { // from class: com.samsung.android.app.smartcapture.smartselect.preview.ShapePreviewActivity.1
                @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity.PostExecutor
                /* JADX INFO: renamed from: a */
                public final void mo5191a() {
                    String strM6411m;
                    ShapePreviewActivity shapePreviewActivity = ShapePreviewActivity.this;
                    shapePreviewActivity.m7699z();
                    shapePreviewActivity.f16056n3 = false;
                    shapePreviewActivity.f16058p3.removeCallbacks(shapePreviewActivity.f16045U3);
                    Uri uriM6435e = MediaUtils.m6435e(shapePreviewActivity, new File(shapePreviewActivity.f15952s));
                    Log.m6501a("ShapePreviewActivity", "Share " + uriM6435e);
                    if (uriM6435e == null) {
                        Log.m6501a("ShapePreviewActivity", "PrepareShareAndPostExecute image content uri is null");
                        strM6411m = null;
                    } else {
                        strM6411m = FileUtils.m6411m(shapePreviewActivity.f15934a, uriM6435e);
                    }
                    String str = shapePreviewActivity.f16039O3;
                    ShareUtils.f13322a.getClass();
                    Intent intentM6562b = ShareUtils.Companion.m6562b(uriM6435e, str, 268435459);
                    SmartClipDataExtractor.WebData webData = shapePreviewActivity.f15940f;
                    String str2 = webData != null ? webData.f12926a : "";
                    if (!str2.isEmpty()) {
                        intentM6562b.putExtra("smartclipURL", str2);
                    }
                    SemSmartClipDataRepository semSmartClipDataRepository = shapePreviewActivity.f15939e;
                    if (semSmartClipDataRepository != null) {
                        intentM6562b.putExtra("repository", (Parcelable) semSmartClipDataRepository);
                    }
                    if (!DeviceUtils.m6303a0(shapePreviewActivity.f15934a)) {
                        intentM6562b.putExtra("more_actions_quick_connect", 1);
                    }
                    if (shapePreviewActivity.f16050h3.isCancelled()) {
                        return;
                    }
                    shapePreviewActivity.startActivity(ShareUtils.Companion.m6561a(intentM6562b, null, "smart_select_preview", null, strM6411m));
                }
            });
            this.f16050h3 = prepareShareAndPostExecute2;
            prepareShareAndPostExecute2.f15972b = bitmap;
            prepareShareAndPostExecute2.execute(new Void[0]);
        }
    }

    @Override // com.samsung.android.app.smartcapture.smartselect.preview.PreviewActivity
    /* JADX INFO: renamed from: x */
    public final void mo7682x() {
        String str = this.f15917O2 ? ".png" : this.f16039O3.equals("image/jpeg") ? ".jpg" : ".png";
        this.f16028D3 = FileUtils.m6403e(this) + "/shape_image" + str;
        Bitmap bitmapM7719H = m7719H();
        if (bitmapM7719H == null) {
            Log.m6502b("ShapePreviewActivity", "startDragAndDrop: Bitmap for drag and drop is null (either from creation or after trimming). Aborting.");
            return;
        }
        ImageUtils.f13144a.getClass();
        int width = bitmapM7719H.getWidth();
        int i11 = 0;
        int i12 = 0;
        loop0: while (true) {
            if (i11 >= width) {
                i11 = i12;
                break;
            }
            int height = bitmapM7719H.getHeight();
            for (int i13 = 0; i13 < height; i13++) {
                if (!ImageUtils.m6477n(bitmapM7719H, i11, i13)) {
                    break loop0;
                }
            }
            i12 = i11;
            i11++;
        }
        int width2 = bitmapM7719H.getWidth() - 1;
        int width3 = bitmapM7719H.getWidth() - 1;
        loop2: while (true) {
            int i14 = width3;
            int i15 = width2;
            width2 = i14;
            if (width2 <= 0) {
                width2 = i15;
                break;
            }
            int height2 = bitmapM7719H.getHeight();
            for (int i16 = 0; i16 < height2; i16++) {
                if (!ImageUtils.m6477n(bitmapM7719H, width2, i16)) {
                    break loop2;
                }
            }
            width3 = width2 - 1;
        }
        int height3 = bitmapM7719H.getHeight();
        int i17 = 0;
        int i18 = 0;
        loop4: while (true) {
            if (i17 >= height3) {
                i17 = i18;
                break;
            }
            int width4 = bitmapM7719H.getWidth();
            for (int i19 = 0; i19 < width4; i19++) {
                if (!ImageUtils.m6477n(bitmapM7719H, i19, i17)) {
                    break loop4;
                }
            }
            i18 = i17;
            i17++;
        }
        int height4 = bitmapM7719H.getHeight() - 1;
        int height5 = bitmapM7719H.getHeight() - 1;
        loop6: while (true) {
            int i21 = height5;
            int i22 = height4;
            height4 = i21;
            if (height4 <= 0) {
                height4 = i22;
                break;
            }
            int width5 = bitmapM7719H.getWidth();
            for (int i23 = 0; i23 < width5; i23++) {
                if (!ImageUtils.m6477n(bitmapM7719H, i23, height4)) {
                    break loop6;
                }
            }
            height5 = height4 - 1;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapM7719H, i11, i17, width2 - i11, height4 - i17);
        AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
        if (str.equals(".jpg")) {
            ImageUtils.m6471h(bitmapCreateBitmap, this.f16028D3, Bitmap.CompressFormat.JPEG);
        } else {
            ImageUtils.m6471h(bitmapCreateBitmap, this.f16028D3, Bitmap.CompressFormat.PNG);
        }
        this.f15915M2 = new DragDropControlUtils(this.f15934a, this.f16047e3, this.f16028D3);
        this.f16047e3.setOnDragListener(this.f15924U2);
        this.f15915M2.m6729a("ShapePreviewImage", "image/jpeg");
        C2paEmbedder.m6450f(this.f15934a, this.f16028D3, C2paProvenance.SMART_SELECT);
    }
}
