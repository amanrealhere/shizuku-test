package com.samsung.android.app.smartcapture.toolbar.view.objectdetection;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.text.format.DateFormat;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Toast;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper;
import com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectResult;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.LayerType;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.ViewOnDragListenerC2158f;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.file.FileStream;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.file.MediaUtils;
import com.samsung.android.app.smartcapture.baseutil.image.C2paEmbedder;
import com.samsung.android.app.smartcapture.baseutil.image.C2paProvenance;
import com.samsung.android.app.smartcapture.baseutil.image.ImageUtils;
import com.samsung.android.app.smartcapture.baseutil.reflections.MultiWindowManagerReflection;
import com.samsung.android.app.smartcapture.baseutil.view.DragDropControlUtils;
import com.samsung.android.app.smartcapture.screenwriter.ScreenWriterActivity;
import com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.ObjectCaptureDrawHelperWrapper;
import com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.ObjectCaptureWrapper;
import com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.clipperstatus.BaseClipperStatus;
import com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.clipperstatus.ClipperStatusFactory;
import com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.clipperstatus.PrepareClipperStatus;
import com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.clipperstatus.UnsupportedClipperStatus;
import com.samsung.android.app.smartcapture.toolbar.view.objectdetection.ObjectCaptureHandler;
import com.samsung.android.app.smartcapture.toolbar.view.objectdetection.ObjectCaptureMenuProvider;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.spen.pen.engine.writingview.SpenWritingView;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Calendar;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import mh.RunnableC7272e;
import p004a3.AbstractC0073a;
import p139f5.RunnableC4570b0;
import p261kb.RunnableC6343c;
import p312n1.C7441d;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
public class ObjectCaptureHandler {

    /* JADX INFO: renamed from: F */
    public boolean f17726F;

    /* JADX INFO: renamed from: G */
    public boolean f17727G;

    /* JADX INFO: renamed from: O */
    public int f17735O;

    /* JADX INFO: renamed from: a */
    public FrameLayout f17738a;

    /* JADX INFO: renamed from: b */
    public FrameLayout f17739b;

    /* JADX INFO: renamed from: c */
    public ImageView f17740c;

    /* JADX INFO: renamed from: d */
    public ClipperStatusFactory f17741d;

    /* JADX INFO: renamed from: e */
    public float f17742e;

    /* JADX INFO: renamed from: f */
    public float f17743f;

    /* JADX INFO: renamed from: h */
    public Context f17745h;

    /* JADX INFO: renamed from: i */
    public int f17746i;

    /* JADX INFO: renamed from: j */
    public int f17747j;

    /* JADX INFO: renamed from: k */
    public ObjectCaptureWrapper f17748k;

    /* JADX INFO: renamed from: l */
    public ObjectCaptureDrawHelperWrapper f17749l;

    /* JADX INFO: renamed from: o */
    public Uri f17752o;

    /* JADX INFO: renamed from: p */
    public Bitmap f17753p;

    /* JADX INFO: renamed from: q */
    public Bitmap f17754q;

    /* JADX INFO: renamed from: r */
    public RectF f17755r;

    /* JADX INFO: renamed from: v */
    public CheckForLongPress f17759v;

    /* JADX INFO: renamed from: w */
    public Handler f17760w;

    /* JADX INFO: renamed from: g */
    public boolean f17744g = false;

    /* JADX INFO: renamed from: m */
    public ObjectResult f17750m = null;

    /* JADX INFO: renamed from: n */
    public final ObjectCaptureMenuProvider f17751n = new ObjectCaptureMenuProvider();

    /* JADX INFO: renamed from: s */
    public RectF f17756s = new RectF();

    /* JADX INFO: renamed from: t */
    public float f17757t = 0.0f;

    /* JADX INFO: renamed from: u */
    public float f17758u = 0.0f;

    /* JADX INFO: renamed from: x */
    public ExecutorService f17761x = null;

    /* JADX INFO: renamed from: y */
    public int f17762y = 0;

    /* JADX INFO: renamed from: z */
    public SpenWritingView f17763z = null;

    /* JADX INFO: renamed from: A */
    public RectF f17721A = null;

    /* JADX INFO: renamed from: B */
    public RectF f17722B = null;

    /* JADX INFO: renamed from: C */
    public int f17723C = -1;

    /* JADX INFO: renamed from: D */
    public GestureDetector f17724D = null;

    /* JADX INFO: renamed from: E */
    public boolean f17725E = false;

    /* JADX INFO: renamed from: H */
    public int f17728H = 1;

    /* JADX INFO: renamed from: I */
    public RectF f17729I = null;

    /* JADX INFO: renamed from: J */
    public float f17730J = -1.0f;

    /* JADX INFO: renamed from: K */
    public boolean f17731K = true;

    /* JADX INFO: renamed from: L */
    public boolean f17732L = false;

    /* JADX INFO: renamed from: M */
    public final LinkedList f17733M = new LinkedList();

    /* JADX INFO: renamed from: N */
    public BaseClipperStatus f17734N = new UnsupportedClipperStatus();

    /* JADX INFO: renamed from: P */
    public final GestureDetector.SimpleOnGestureListener f17736P = new GestureDetector.SimpleOnGestureListener() { // from class: com.samsung.android.app.smartcapture.toolbar.view.objectdetection.ObjectCaptureHandler.1
        /* JADX WARN: Code duplicated, block: B:36:0x0150  */
        /* JADX WARN: Code duplicated, block: B:39:0x015e  */
        /* JADX WARN: Code duplicated, block: B:41:0x016d  */
        /* JADX WARN: Code duplicated, block: B:45:0x017c  */
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final void onLongPress(MotionEvent motionEvent) {
            int i11;
            boolean z9;
            ExecutorService executorService;
            RectF rectF;
            Bitmap bitmapM8323b;
            ObjectCaptureHandler objectCaptureHandler = ObjectCaptureHandler.this;
            if (objectCaptureHandler.f17734N.mo8273c()) {
                objectCaptureHandler.m8337o(3);
                PointF pointF = objectCaptureHandler.f17731K ? new PointF(objectCaptureHandler.f17742e + objectCaptureHandler.f17757t, objectCaptureHandler.f17743f + objectCaptureHandler.f17758u) : new PointF(objectCaptureHandler.f17742e, objectCaptureHandler.f17743f);
                ImageView imageView = objectCaptureHandler.f17740c;
                if (imageView != null) {
                    float dimension = imageView.getResources().getDimension(R.dimen.image_clipper_progress_icon_size) / 2.0f;
                    objectCaptureHandler.f17740c.setX(pointF.x - dimension);
                    objectCaptureHandler.f17740c.setY(pointF.y - dimension);
                    objectCaptureHandler.f17740c.setVisibility(0);
                    final AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) objectCaptureHandler.f17740c.getDrawable();
                    animatedVectorDrawable.registerAnimationCallback(new Animatable2.AnimationCallback() { // from class: com.samsung.android.app.smartcapture.toolbar.view.objectdetection.ObjectCaptureHandler.2
                        @Override // android.graphics.drawable.Animatable2.AnimationCallback
                        public final void onAnimationEnd(Drawable drawable) {
                            animatedVectorDrawable.start();
                        }
                    });
                    animatedVectorDrawable.start();
                }
                FrameLayout frameLayout = objectCaptureHandler.f17738a;
                RectF rectF2 = objectCaptureHandler.f17721A;
                if (rectF2 != null && (rectF = objectCaptureHandler.f17722B) != null) {
                    objectCaptureHandler.f17755r = rectF;
                    Bitmap bitmap = objectCaptureHandler.f17753p;
                    float f11 = rectF.left;
                    float f12 = rectF2.left;
                    float f13 = f11 - f12;
                    float f14 = rectF2.right;
                    float f15 = (f14 - f12) - (f14 - rectF.right);
                    float f16 = rectF.top;
                    float f17 = rectF2.top;
                    float f18 = f16 - f17;
                    float f19 = rectF2.bottom;
                    float f21 = (f19 - f17) - (f19 - rectF.bottom);
                    float zoomScale = objectCaptureHandler.f17763z.getZoomScale();
                    RectF rectF3 = new RectF(f13, f15, f18, f21);
                    if (zoomScale == 0.0f || (zoomScale == objectCaptureHandler.f17730J && rectF3.equals(objectCaptureHandler.f17729I))) {
                        bitmapM8323b = null;
                    } else {
                        objectCaptureHandler.f17729I = rectF3;
                        objectCaptureHandler.f17730J = zoomScale;
                        bitmapM8323b = ObjectCaptureHandler.m8323b(bitmap, f13, f18, f15 - f13, f21 - f18, zoomScale);
                    }
                    if (bitmapM8323b == null) {
                        Log.d("ObjectCaptureHandler", "ObjectCapture's bitmap is the same as previous");
                    } else {
                        objectCaptureHandler.f17754q = bitmapM8323b;
                        i11 = objectCaptureHandler.f17723C;
                    }
                    z9 = false;
                    objectCaptureHandler.f17744g = false;
                    if (objectCaptureHandler.f17759v == null) {
                        objectCaptureHandler.f17759v = objectCaptureHandler.new CheckForLongPress();
                    }
                    Log.d("ObjectCaptureHandler", "postCheckForLongClick");
                    if (!z9) {
                        Log.i("ObjectCaptureHandler", "Cropped layout is the same as previous.");
                        objectCaptureHandler.f17760w.postDelayed(objectCaptureHandler.f17759v, 0L);
                        return;
                    }
                    int i12 = objectCaptureHandler.f17762y + 1;
                    objectCaptureHandler.f17762y = i12;
                    executorService = objectCaptureHandler.f17761x;
                    if (executorService != null || executorService.isShutdown()) {
                        objectCaptureHandler.f17761x = Executors.newSingleThreadExecutor();
                    }
                    objectCaptureHandler.f17761x.execute(new RunnableC4570b0(i12, 7, objectCaptureHandler));
                }
                i11 = 0;
                if (objectCaptureHandler.f17755r == null) {
                    Log.d("ObjectCaptureHandler", "mSourceRect is null");
                    z9 = false;
                } else {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) objectCaptureHandler.f17739b.getLayoutParams();
                    RectF rectF4 = objectCaptureHandler.f17755r;
                    marginLayoutParams.setMargins((int) rectF4.left, (int) rectF4.top, (int) (frameLayout.getWidth() - objectCaptureHandler.f17755r.right), (int) (frameLayout.getHeight() - objectCaptureHandler.f17755r.bottom));
                    objectCaptureHandler.f17739b.setLayoutParams(marginLayoutParams);
                    RectF rectF5 = objectCaptureHandler.f17755r;
                    objectCaptureHandler.f17757t = rectF5.left;
                    objectCaptureHandler.f17758u = rectF5.top;
                    objectCaptureHandler.f17756s = new RectF(0.0f, 0.0f, objectCaptureHandler.f17755r.width(), objectCaptureHandler.f17755r.height());
                    objectCaptureHandler.f17749l.f17623a.setBitmap(objectCaptureHandler.f17754q);
                    Rect rectM6285J = DeviceUtils.m6285J(objectCaptureHandler.f17745h, true);
                    objectCaptureHandler.f17749l.f17623a.setBitmapRect(objectCaptureHandler.f17756s);
                    objectCaptureHandler.f17749l.f17623a.setToolbarMaxWidth(rectM6285J.width() - i11);
                    z9 = true;
                }
                objectCaptureHandler.f17744g = false;
                if (objectCaptureHandler.f17759v == null) {
                    objectCaptureHandler.f17759v = objectCaptureHandler.new CheckForLongPress();
                }
                Log.d("ObjectCaptureHandler", "postCheckForLongClick");
                if (!z9) {
                    Log.i("ObjectCaptureHandler", "Cropped layout is the same as previous.");
                    objectCaptureHandler.f17760w.postDelayed(objectCaptureHandler.f17759v, 0L);
                    return;
                }
                int i13 = objectCaptureHandler.f17762y + 1;
                objectCaptureHandler.f17762y = i13;
                executorService = objectCaptureHandler.f17761x;
                if (executorService != null) {
                    objectCaptureHandler.f17761x = Executors.newSingleThreadExecutor();
                } else {
                    objectCaptureHandler.f17761x = Executors.newSingleThreadExecutor();
                }
                objectCaptureHandler.f17761x.execute(new RunnableC4570b0(i13, 7, objectCaptureHandler));
            }
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
            ObjectCaptureHandler objectCaptureHandler = ObjectCaptureHandler.this;
            if (objectCaptureHandler.f17734N.mo8276f() == 3) {
                objectCaptureHandler.m8331i();
            }
            objectCaptureHandler.f17734N = objectCaptureHandler.f17734N.mo8274d();
            return false;
        }
    };

    /* JADX INFO: renamed from: Q */
    public final View.OnDragListener f17737Q = new ViewOnDragListenerC2158f(5, this);

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.toolbar.view.objectdetection.ObjectCaptureHandler$4 */
    class C27354 implements ObjectCaptureDrawHelper.OnStartDragListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Context f17767a;

        public C27354(Context context) {
            this.f17767a = context;
        }

        @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper.OnStartDragListener
        public final ClipData onStarDrag() {
            Log.d("ObjectCaptureHandler", "start drag for ImageClipper");
            Context context = this.f17767a;
            return ClipData.newUri(context.getContentResolver(), context.getPackageName(), ObjectCaptureHandler.this.f17752o);
        }
    }

    public final class CheckForLongPress implements Runnable {
        public CheckForLongPress() {
            Log.d("ObjectCaptureHandler", "create CheckForLongPress");
        }

        /* JADX WARN: Code duplicated, block: B:29:0x0110  */
        @Override // java.lang.Runnable
        public final void run() {
            ExecutorService executorService;
            ObjectCaptureDrawHelperWrapper objectCaptureDrawHelperWrapper;
            ObjectCaptureHandler objectCaptureHandler = ObjectCaptureHandler.this;
            objectCaptureHandler.m8329g();
            float f11 = objectCaptureHandler.f17742e;
            float f12 = objectCaptureHandler.f17743f;
            if (!objectCaptureHandler.f17731K) {
                f11 -= objectCaptureHandler.f17757t;
                f12 -= objectCaptureHandler.f17758u;
            }
            if (!objectCaptureHandler.f17734N.mo8272b()) {
                ObjectResult objectResult = objectCaptureHandler.f17750m;
                if (objectResult == null || (objectCaptureDrawHelperWrapper = objectCaptureHandler.f17749l) == null) {
                    Log.e("ObjectCaptureHandler", "Failed to capture, couldn't find anything to clip.");
                } else {
                    objectCaptureDrawHelperWrapper.f17623a.setLayerView(LayerType.OUT_GLOW_LAYER);
                    objectCaptureHandler.f17749l.f17623a.setObjectResult(objectResult);
                    objectCaptureHandler.f17749l.f17623a.startObjectCaptureByLongClick(f11, f12);
                    objectCaptureHandler.f17752o = ObjectCaptureHandler.m8324e(objectCaptureHandler.f17745h, objectCaptureHandler.f17750m.getOutput().getObjBitmap());
                    objectCaptureHandler.f17749l.f17623a.setOnStartDragListener(objectCaptureHandler.new C27354(objectCaptureHandler.f17745h));
                    objectCaptureHandler.f17749l.f17623a.setOnMoveClipListener(new C7441d(6));
                    if (objectCaptureHandler.f17749l.f17623a.isObjectSelected()) {
                        Log.d("ObjectCaptureHandler", "Object is captured and selected.");
                        objectCaptureHandler.m8337o(5);
                        if (objectCaptureHandler.f17725E) {
                            objectCaptureHandler.f17749l.f17623a.showToolbar();
                            objectCaptureHandler.f17725E = false;
                        }
                    } else {
                        Log.e("ObjectCaptureHandler", "Failed to capture, object isn't selected!");
                    }
                    executorService = objectCaptureHandler.f17761x;
                    if (executorService != null) {
                        executorService.shutdown();
                    }
                }
                objectCaptureHandler.m8337o(4);
                Log.d("ObjectCaptureHandler", "Image Clipper didn't found any object results!!");
                objectCaptureHandler.f17749l.f17623a.clearObjectCapture();
                if (new MultiWindowManagerReflection().m6590t()) {
                    String str = FileUtils.m6403e(objectCaptureHandler.f17745h) + "/edit_image.jpg";
                    Bitmap bitmap = objectCaptureHandler.f17754q;
                    if (bitmap != null) {
                        ImageUtils.m6471h(bitmap, str, Bitmap.CompressFormat.JPEG);
                    }
                    DragDropControlUtils dragDropControlUtils = new DragDropControlUtils(objectCaptureHandler.f17745h, objectCaptureHandler.f17738a, str);
                    objectCaptureHandler.f17738a.setOnDragListener(objectCaptureHandler.f17737Q);
                    dragDropControlUtils.m6729a("EditImage", "image/jpeg");
                    C2paEmbedder.m6450f(objectCaptureHandler.f17745h, str, C2paProvenance.OBJECT_CAPTURE);
                } else {
                    Toast.makeText(objectCaptureHandler.f17745h.getApplicationContext(), objectCaptureHandler.f17745h.getText(R.string.image_clipper_cannot_find_object), 0).show();
                }
                executorService = objectCaptureHandler.f17761x;
                if (executorService != null) {
                    executorService.shutdown();
                }
            }
            objectCaptureHandler.f17744g = true;
        }
    }

    public ObjectCaptureHandler(ScreenWriterActivity screenWriterActivity, FrameLayout frameLayout, FrameLayout frameLayout2, ImageView imageView) {
        m8326c(screenWriterActivity, frameLayout, frameLayout2, imageView, false);
    }

    /* JADX INFO: renamed from: b */
    public static Bitmap m8323b(Bitmap bitmap, float f11, float f12, float f13, float f14, float f15) {
        StringBuilder sbM172x = AbstractC0073a.m172x("cropped bitmap information: (Left, top) = ", " ", " , (Width, Height) = ", f11, f12);
        AbstractC2834b.m8481B(sbM172x, f13, " , ", f14, ", Zoom ratio = ");
        sbM172x.append(f15);
        Log.i("ObjectCaptureHandler", sbM172x.toString());
        if (f13 < 0.0f) {
            Log.w("ObjectCaptureHandler", "bitmap width is invalid, width: " + f13);
            f13 = 0.0f;
        }
        if (f14 < 0.0f) {
            Log.w("ObjectCaptureHandler", "bitmap height is invalid, height: " + f14);
            f14 = 0.0f;
        }
        return Bitmap.createBitmap(bitmap, (int) (f11 / f15), (int) (f12 / f15), (int) (f13 / f15), (int) (f14 / f15));
    }

    /* JADX INFO: renamed from: e */
    public static Uri m8324e(Context context, Bitmap bitmap) {
        File file = null;
        if (bitmap == null) {
            Log.d("ObjectCaptureHandler", "Bitmap is null!");
            return null;
        }
        File file2 = new File(context.getFilesDir(), "folderForObjectCapture");
        if (!file2.exists() && !file2.mkdir()) {
            Log.d("ObjectCaptureHandler", "mkdir is failed, " + file2.getAbsolutePath());
            return null;
        }
        File[] fileArrListFiles = file2.listFiles();
        if (fileArrListFiles != null) {
            for (File file3 : fileArrListFiles) {
                if (!file3.delete()) {
                    Log.d("ObjectCaptureHandler", "Delete is failed, " + file3.getAbsolutePath());
                }
            }
        }
        File file4 = new File(new File(file2, "CLIP_IMAGE.png").getAbsolutePath());
        try {
            FileStream fileStream = new FileStream(file4);
            try {
                FileOutputStream fileOutputStream = fileStream.f13103b;
                if (bitmap.compress(Bitmap.CompressFormat.PNG, 0, fileOutputStream)) {
                    fileOutputStream.getChannel().position(0L);
                    ImageUtils.m6480q(fileStream, bitmap.getWidth(), bitmap.getHeight(), System.currentTimeMillis());
                }
                fileOutputStream.flush();
                fileOutputStream.close();
                fileStream.close();
                file = file4;
            } catch (Throwable th2) {
                try {
                    fileStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (IllegalArgumentException e2) {
            Log.e("ObjectCaptureHandler", "saveBitmap() fail to save bitmap to png by Illegal Arguments. ", e2);
        } catch (Exception e11) {
            Log.e("ObjectCaptureHandler", "saveBitmap() fail to save bitmap to png: ", e11);
        }
        if (file != null) {
            C2paEmbedder.m6450f(context, file.getAbsolutePath(), C2paProvenance.OBJECT_CAPTURE);
        }
        return MediaUtils.m6436f(context, file, List.of("com.android.systemui", "com.android.intentresolver"));
    }

    /* JADX INFO: renamed from: a */
    public final void m8325a(final Activity activity) {
        ObjectCaptureDrawHelperWrapper objectCaptureDrawHelperWrapper = this.f17749l;
        if (objectCaptureDrawHelperWrapper == null) {
            return;
        }
        ObjectCaptureDrawHelper objectCaptureDrawHelper = objectCaptureDrawHelperWrapper.f17623a;
        objectCaptureDrawHelper.useDefaultMenu(false);
        objectCaptureDrawHelper.setToolbarMenu(objectCaptureDrawHelper.createToolbarMenuBuilder().addCopy(0, false).addShare(1, false).addSaveAsSticker(2, true, "com.samsung.android.app.smartcapture.fileprovider", null).addSaveAsImage(3, false).addEdit(4, true, "com.samsung.android.app.smartcapture.fileprovider").addSelectAll(5, true).build());
        this.f17751n.f17772b = new RunnableC7272e(13, this);
        ObjectCaptureDrawHelperWrapper objectCaptureDrawHelperWrapper2 = this.f17749l;
        objectCaptureDrawHelperWrapper2.f17623a.setToolbarOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: pl.a
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                ObjectCaptureHandler objectCaptureHandler = this.f34745a;
                Bitmap objBitmap = objectCaptureHandler.f17750m.getOutput().getObjBitmap();
                Activity activity2 = activity;
                objectCaptureHandler.f17752o = ObjectCaptureHandler.m8324e(activity2, objBitmap);
                ObjectCaptureMenuProvider objectCaptureMenuProvider = objectCaptureHandler.f17751n;
                Bitmap objBitmap2 = objectCaptureHandler.f17750m.getOutput().getObjBitmap();
                Uri uri = objectCaptureHandler.f17752o;
                objectCaptureMenuProvider.getClass();
                if (objBitmap2 == null) {
                    Log.d("ObjectCaptureMenuProvider", "objectCapture Bitmap is null, So, ignore it!");
                    return true;
                }
                if (uri == null) {
                    Log.d("ObjectCaptureMenuProvider", "It is fail to convert Uri for objectCapture Bitmap, So, ignore it!");
                }
                int itemId = menuItem.getItemId();
                if (itemId == 0) {
                    ((ClipboardManager) activity2.getSystemService("clipboard")).setPrimaryClip(ClipData.newUri(activity2.getContentResolver(), null, uri));
                    objectCaptureMenuProvider.f17773c.run();
                    objectCaptureMenuProvider.f17772b.run();
                    return true;
                }
                if (itemId == 1) {
                    objectCaptureMenuProvider.f17771a.run();
                    objectCaptureMenuProvider.f17772b.run();
                    return true;
                }
                if (itemId != 2) {
                    if (itemId == 3) {
                        Log.d("ObjectCaptureMenuProvider", "click save as sticker");
                        objectCaptureMenuProvider.f17772b.run();
                        return true;
                    }
                    if (itemId == 4) {
                        Log.d("ObjectCaptureMenuProvider", "click save as edit ");
                        return true;
                    }
                    Log.d("ObjectCaptureMenuProvider", "launch : " + ((Object) menuItem.getTitle()));
                    return true;
                }
                String str = ObjectCaptureMenuProvider.f17770d;
                File file = new File(str);
                if (!file.exists() && !file.mkdir()) {
                    Log.e("ObjectCaptureMenuProvider", "Cannot create file : " + file.getAbsolutePath());
                }
                StringBuilder sbM8500q = AbstractC2834b.m8500q(str, "Clipped_image_");
                sbM8500q.append(DateFormat.format("yyyyMMdd_HHmmss", Calendar.getInstance().getTime()).toString());
                sbM8500q.append(".png");
                String string = sbM8500q.toString();
                AbstractC0073a.m145A("Save to = ", string, "ObjectCaptureMenuProvider");
                File file2 = new File(string);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        objBitmap2.compress(Bitmap.CompressFormat.PNG, 80, fileOutputStream);
                        fileOutputStream.close();
                        if (file2.exists()) {
                            C2paEmbedder.m6449e(activity2, file2.getAbsolutePath(), C2paProvenance.OBJECT_CAPTURE, new RunnableC6343c(11, activity2, file2));
                        }
                        objectCaptureMenuProvider.f17772b.run();
                        return true;
                    } catch (Throwable th2) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } catch (FileNotFoundException e2) {
                    Log.d("ObjectCaptureMenuProvider", "Failed to Save File");
                    throw new RuntimeException(e2);
                } catch (IOException e11) {
                    Log.d("ObjectCaptureMenuProvider", "Failed to Save File");
                    throw new RuntimeException(e11);
                }
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public final void m8326c(Context context, FrameLayout frameLayout, FrameLayout frameLayout2, ImageView imageView, boolean z9) {
        this.f17745h = context;
        this.f17738a = frameLayout;
        this.f17739b = frameLayout2;
        this.f17740c = imageView;
        this.f17760w = new Handler();
        this.f17741d = new ClipperStatusFactory();
        this.f17724D = new GestureDetector(this.f17745h, this.f17736P);
        this.f17726F = false;
        this.f17727G = true;
        this.f17731K = z9;
        this.f17732L = new MultiWindowManagerReflection().m6590t();
    }

    /* JADX INFO: renamed from: d */
    public final ObjectResult m8327d() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f17748k.f17624a.init();
        ObjectResult objectResultCapture = this.f17748k.f17624a.capture(this.f17754q);
        Log.i("ObjectCaptureHandler", "requestObjectCapture$run: objectResult = " + objectResultCapture + ", times = " + (System.currentTimeMillis() - jCurrentTimeMillis));
        return objectResultCapture;
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0213  */
    /* JADX WARN: Code duplicated, block: B:115:0x021b  */
    /* JADX WARN: Code duplicated, block: B:68:0x012b  */
    /* JADX WARN: Code duplicated, block: B:70:0x0133  */
    /* JADX WARN: Code duplicated, block: B:72:0x013d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0157  */
    /* JADX WARN: Code duplicated, block: B:83:0x015b  */
    /* JADX WARN: Code duplicated, block: B:85:0x0163  */
    /* JADX INFO: renamed from: f */
    public final boolean m8328f(MotionEvent motionEvent) {
        ObjectCaptureDrawHelperWrapper objectCaptureDrawHelperWrapper;
        CheckForLongPress checkForLongPress;
        Handler handler;
        CheckForLongPress checkForLongPress2;
        Handler handler2;
        BaseClipperStatus baseClipperStatus = this.f17734N;
        baseClipperStatus.getClass();
        if (!(baseClipperStatus instanceof UnsupportedClipperStatus)) {
            BaseClipperStatus baseClipperStatus2 = this.f17734N;
            baseClipperStatus2.getClass();
            if ((baseClipperStatus2 instanceof PrepareClipperStatus) && motionEvent.getPointerCount() > 1) {
                Log.i("ObjectCaptureHandler", "Cancel Image clipper because it seems that User is trying to touch as multiple");
                m8337o(2);
            }
            if (this.f17734N.mo8278h() && motionEvent.getPointerCount() > 1) {
                String str = "ImageClipper doesn't support pinch zoom case, " + this.f17734N.mo8276f() + ArcCommonLog.TAG_COMMA + motionEvent.getPointerCount();
                if (this.f17726F) {
                    Log.d("ObjectCaptureHandler", str);
                }
                this.f17726F = true;
                return true;
            }
            if (this.f17749l.f17623a.isObjectSelected() && motionEvent.getPointerId(0) != this.f17728H) {
                if (this.f17726F) {
                    Log.d("ObjectCaptureHandler", "This touch event isn't for imageclipper. maybe imageClipper is drag & drop now");
                }
                this.f17726F = true;
                return true;
            }
            if (this.f17763z != null) {
                if (this.f17734N.mo8278h() && this.f17727G) {
                    Log.d("ObjectCaptureHandler", "Image clipper is operated, so, Screenshot view won't be zoomable");
                    this.f17763z.setZoomable(false);
                    this.f17727G = false;
                } else if (!this.f17734N.mo8278h() && !this.f17727G) {
                    Log.d("ObjectCaptureHandler", "Image clipper isn't operated, so, Screenshot view will be zoomable");
                    this.f17763z.setZoomable(true);
                    this.f17727G = true;
                }
            }
            int action = motionEvent.getAction();
            this.f17724D.onTouchEvent(motionEvent);
            int i11 = action & ScoverState.TYPE_NFC_SMART_COVER;
            LinkedList linkedList = this.f17733M;
            if (i11 == 0) {
                int iMo8280j = this.f17734N.mo8280j();
                if (iMo8280j != 1) {
                    ObjectCaptureDrawHelperWrapper objectCaptureDrawHelperWrapper2 = this.f17749l;
                    if (objectCaptureDrawHelperWrapper2 != null) {
                        if (objectCaptureDrawHelperWrapper2.f17623a.isObjectSelected()) {
                            if (this.f17734N.mo8276f() == 5) {
                                this.f17749l.f17623a.handleTouchEvent(motionEvent);
                                int pointerId = motionEvent.getPointerId(0);
                                AbstractC10177l0.m19454t(pointerId, "Prepare for next ImageClipper operation = ", "ObjectCaptureHandler");
                                this.f17728H = pointerId;
                            }
                        } else {
                            if (iMo8280j == 2) {
                                m8337o(6);
                                this.f17749l.f17623a.handleTouchEvent(motionEvent);
                                this.f17749l.f17623a.clearObjectCapture();
                                return true;
                            }
                            if (this.f17734N.mo8276f() == 0 || this.f17734N.mo8276f() == 6) {
                                this.f17749l.f17623a.handleTouchEvent(motionEvent);
                            }
                        }
                    }
                    if (this.f17734N.mo8286p()) {
                        int pointerId2 = motionEvent.getPointerId(0);
                        AbstractC10177l0.m19454t(pointerId2, "Prepare for next ImageClipper operation = ", "ObjectCaptureHandler");
                        this.f17728H = pointerId2;
                        m8337o(1);
                    }
                    linkedList.clear();
                    this.f17735O = this.f17746i;
                    if (motionEvent.getToolType(motionEvent.getActionIndex()) == 2) {
                        Log.d("ObjectCaptureHandler", "ToolType is stylus, so, set suitable slop area = " + this.f17747j);
                        this.f17735O = this.f17747j;
                    }
                    this.f17742e = motionEvent.getX();
                    this.f17743f = motionEvent.getY();
                    objectCaptureDrawHelperWrapper = this.f17749l;
                    if (objectCaptureDrawHelperWrapper != null) {
                        if (!objectCaptureDrawHelperWrapper.f17623a.isObjectSelected()) {
                        }
                        this.f17749l.f17623a.handleTouchEvent(motionEvent);
                    }
                }
            } else if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        if (i11 == 5 && (checkForLongPress2 = this.f17759v) != null && (handler2 = this.f17760w) != null) {
                            handler2.removeCallbacks(checkForLongPress2);
                        }
                    } else {
                        if (this.f17734N.mo8284n()) {
                            this.f17725E = true;
                            this.f17749l.f17623a.handleTouchEvent(motionEvent);
                            return true;
                        }
                        if (!this.f17744g) {
                            handler.removeCallbacks(checkForLongPress);
                        }
                        m8329g();
                        if (this.f17734N.mo8282l()) {
                            m8337o(6);
                            return true;
                        }
                        if (this.f17734N.mo8271a()) {
                            m8334l();
                            m8337o(0);
                        }
                    }
                } else if (!this.f17734N.mo8281k()) {
                    int iAbs = Math.abs((int) (this.f17742e - motionEvent.getX()));
                    int iAbs2 = Math.abs((int) (this.f17743f - motionEvent.getY()));
                    BaseClipperStatus baseClipperStatus3 = this.f17734N;
                    int i12 = (iAbs2 * iAbs2) + (iAbs * iAbs);
                    int i13 = this.f17735O;
                    if (baseClipperStatus3.mo8275e(i12 >= i13 * i13)) {
                        m8337o(2);
                    }
                    int iMo8283m = this.f17734N.mo8283m();
                    if (iMo8283m == 1) {
                        linkedList.add(MotionEvent.obtain(motionEvent));
                    } else if (iMo8283m == 2) {
                        m8334l();
                    }
                }
                objectCaptureDrawHelperWrapper = this.f17749l;
                if (objectCaptureDrawHelperWrapper != null) {
                    if (!objectCaptureDrawHelperWrapper.f17623a.isObjectSelected()) {
                    }
                    this.f17749l.f17623a.handleTouchEvent(motionEvent);
                }
            } else {
                if (this.f17734N.mo8284n()) {
                    this.f17725E = true;
                    this.f17749l.f17623a.handleTouchEvent(motionEvent);
                    return true;
                }
                if (!this.f17744g && (checkForLongPress = this.f17759v) != null && (handler = this.f17760w) != null) {
                    handler.removeCallbacks(checkForLongPress);
                }
                m8329g();
                if (this.f17734N.mo8282l()) {
                    m8337o(6);
                    return true;
                }
                if (this.f17734N.mo8271a()) {
                    m8334l();
                    m8337o(0);
                }
                objectCaptureDrawHelperWrapper = this.f17749l;
                if (objectCaptureDrawHelperWrapper != null) {
                    if (!objectCaptureDrawHelperWrapper.f17623a.isObjectSelected() || !this.f17734N.mo8285o(action, this.f17732L)) {
                        this.f17749l.f17623a.handleTouchEvent(motionEvent);
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final void m8329g() {
        ImageView imageView = this.f17740c;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(100L);
        alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.samsung.android.app.smartcapture.toolbar.view.objectdetection.ObjectCaptureHandler.3
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) ObjectCaptureHandler.this.f17740c.getDrawable();
                animatedVectorDrawable.stop();
                animatedVectorDrawable.clearAnimationCallbacks();
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
            }
        });
        this.f17740c.startAnimation(alphaAnimation);
        this.f17740c.setVisibility(8);
    }

    /* JADX INFO: renamed from: h */
    public final void m8330h(Activity activity, FrameLayout frameLayout) {
        this.f17741d.getClass();
        this.f17734N = ClipperStatusFactory.m8287a(0);
        int scaledTouchSlop = ViewConfiguration.get(activity).getScaledTouchSlop();
        this.f17746i = scaledTouchSlop;
        this.f17747j = scaledTouchSlop / 2;
        this.f17735O = scaledTouchSlop;
        Log.d("ObjectCaptureHandler", "ImageClipper's touch slop = " + this.f17746i);
        ObjectCaptureWrapper objectCaptureWrapper = new ObjectCaptureWrapper(activity);
        this.f17748k = objectCaptureWrapper;
        ObjectCaptureDrawHelper objectCaptureDrawHelper = objectCaptureWrapper.f17624a.getObjectCaptureDrawHelper(activity);
        ObjectCaptureDrawHelperWrapper objectCaptureDrawHelperWrapper = new ObjectCaptureDrawHelperWrapper();
        objectCaptureDrawHelperWrapper.f17623a = objectCaptureDrawHelper;
        this.f17749l = objectCaptureDrawHelperWrapper;
        objectCaptureDrawHelper.init(frameLayout);
        this.f17749l.f17623a.setOnStartDragListener(new C27354(activity));
        this.f17749l.f17623a.setOnMoveClipListener(new C7441d(6));
    }

    /* JADX INFO: renamed from: i */
    public final void m8331i() {
        this.f17762y++;
        this.f17729I = null;
        this.f17730J = -1.0f;
        m8329g();
    }

    /* JADX INFO: renamed from: j */
    public final void m8332j(Boolean bool) {
        BaseClipperStatus baseClipperStatus = this.f17734N;
        baseClipperStatus.getClass();
        if (baseClipperStatus instanceof UnsupportedClipperStatus) {
            Log.d("ObjectCaptureHandler", "Image Clipper is not supported!, So, ignore!");
            return;
        }
        if (!bool.booleanValue()) {
            this.f17749l.f17623a.clearObjectCapture();
        }
        this.f17749l.f17623a.dismissToolbar();
        m8331i();
        this.f17741d.getClass();
        this.f17734N = ClipperStatusFactory.m8287a(0);
    }

    /* JADX INFO: renamed from: k */
    public final void m8333k() {
        try {
            this.f17748k.f17624a.release();
        } catch (Exception e2) {
            Log.e("ObjectCaptureHandler", "releaseObjectCaptureEngine : release failed", e2);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m8334l() {
        SpenWritingView spenWritingView = this.f17763z;
        LinkedList linkedList = this.f17733M;
        if (spenWritingView == null) {
            Log.d("ObjectCaptureHandler", "Spen view isn't supported");
            linkedList.clear();
        }
        while (!linkedList.isEmpty()) {
            this.f17763z.onTouchEvent((MotionEvent) linkedList.poll());
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m8335m(Bitmap bitmap, int i11, int i12) {
        if (bitmap != null) {
            this.f17753p = bitmap;
        } else {
            this.f17753p = this.f17763z.captureContent(new Rect(0, 0, i11, i12), i11, i12, SpenWritingView.CAPTURE_ALL);
        }
        if (this.f17753p == null) {
            Log.e("ObjectCaptureHandler", "Failed to capture source image: mSourceBitmap is null");
            return;
        }
        Log.d("ObjectCaptureHandler", "sourceImage width = " + this.f17753p.getWidth() + ", height = " + this.f17753p.getHeight());
        this.f17749l.f17623a.setBitmap(this.f17753p);
    }

    /* JADX INFO: renamed from: n */
    public final void m8336n(PointF pointF, float f11) {
        if (this.f17753p == null) {
            Log.i("ObjectCaptureHandler", "mSourceBitmap is null.");
            return;
        }
        if (this.f17734N.mo8276f() == -1) {
            Log.d("ObjectCaptureHandler", "setSource() : Image Clipper is not supported!, So, ignore!");
            return;
        }
        float width = this.f17753p.getWidth() * f11;
        float height = this.f17753p.getHeight() * f11;
        this.f17757t = pointF.x;
        this.f17758u = pointF.y;
        float f12 = pointF.x;
        float f13 = pointF.y;
        this.f17755r = new RectF(f12, f13, width + f12, height + f13);
        this.f17754q = m8323b(this.f17753p, 0.0f, 0.0f, width - 0.0f, height, f11);
    }

    /* JADX INFO: renamed from: o */
    public final void m8337o(int i11) {
        BaseClipperStatus baseClipperStatus = this.f17734N;
        if (baseClipperStatus.mo8276f() != i11) {
            Log.i("ClipperStatus", "ImageClipper status is changing, " + baseClipperStatus.mo8276f() + " -> " + i11);
            this.f17741d.getClass();
            this.f17734N = ClipperStatusFactory.m8287a(i11);
        }
    }

    public ObjectCaptureHandler(Context context, FrameLayout frameLayout, FrameLayout frameLayout2, ImageView imageView) {
        m8326c(context, frameLayout, frameLayout2, imageView, true);
    }
}
