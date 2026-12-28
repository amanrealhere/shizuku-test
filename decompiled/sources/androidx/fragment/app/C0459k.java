package androidx.fragment.app;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Messenger;
import android.os.PowerManager;
import android.os.RemoteException;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.LruCache;
import android.view.GestureDetector;
import android.view.ViewGroup;
import androidx.core.content.FileProvider;
import androidx.work.impl.foreground.SystemForegroundService;
import aq.C0726b0;
import aq.C0736g0;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.app.sdk.deepsky.barcode.result.Barcode;
import com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectResult;
import com.samsung.android.app.sdk.deepsky.objectcapture.popover.DeviceType;
import com.samsung.android.app.sdk.deepsky.objectcapture.utils.ServiceManagerUtil;
import com.samsung.android.app.sdk.deepsky.textextraction.Recognizer;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.barcode.BarcodeHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.data.SelectableBarcode;
import com.samsung.android.app.smartcapture.aiassist.controller.ObjectCaptureViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.BasicCapsuleCreator;
import com.samsung.android.app.smartcapture.aiassist.sticker.PhotoEditorServiceManager;
import com.samsung.android.app.smartcapture.aiassist.sticker.StickerCenterManager;
import com.samsung.android.app.smartcapture.aiassist.sticker.StickerCenterPopOverActivity;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.log.PerfettoTraceLogger;
import com.samsung.android.app.smartcapture.baseutil.log.TraceUtils;
import com.samsung.android.app.smartcapture.baseutil.memory.MemoryCache;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.model.ClippedImageEntity;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.LanguageDetectionUtil;
import com.samsung.android.app.smartcapture.solution.solutionadapter.text.DeepskyTextExtractor;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.File;
import java.io.FileOutputStream;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6415t;
import kotlin.jvm.internal.Ref$BooleanRef;
import mu.AbstractC7333p;
import mu.C7339v;
import p008a7.C0131g;
import p008a7.C0156s0;
import p012ab.C0204p;
import p012ab.ViewOnClickListenerC0202n;
import p012ab.ViewOnTouchListenerC0203o;
import p015ak.RunnableC0272g;
import p050cb.C1618c;
import p099dq.AbstractC4012c;
import p106dy.C4061j;
import p106dy.C4067p;
import p106dy.C4068q;
import p170g7.C5090b;
import p187h7.C5342k;
import p187h7.C5349r;
import p213i7.AbstractC5657k;
import p213i7.C5660n;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11103i1;
import p522w9.AbstractC11267qe;
import p578y9.AbstractC12417gd;
import p606z6.C13050n;
import p606z6.C13066y;

/* JADX INFO: renamed from: androidx.fragment.app.k */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0459k implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1941a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1942b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f1943c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f1944d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f1945e;

    public /* synthetic */ C0459k(Object obj, Object obj2, Object obj3, Object obj4, int i11) {
        this.f1941a = i11;
        this.f1942b = obj;
        this.f1943c = obj2;
        this.f1944d = obj3;
        this.f1945e = obj4;
    }

    /* JADX WARN: Code duplicated, block: B:141:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:73:0x0213 A[Catch: Exception -> 0x0211, TRY_LEAVE, TryCatch #10 {Exception -> 0x0211, blocks: (B:51:0x017a, B:53:0x01a4, B:58:0x01bb, B:64:0x01cc, B:66:0x01d5, B:68:0x01e8, B:70:0x01ec, B:73:0x0213, B:59:0x01be, B:60:0x01c1, B:62:0x01c7, B:63:0x01ca), top: B:243:0x017a }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v4 */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i11;
        OcrData ocrData;
        int i12;
        List<OcrData.BlockInfo> blockList;
        String str;
        BasicCapsuleCreator basicCapsuleCreator;
        String str2;
        DeviceType deviceType;
        switch (this.f1941a) {
            case 0:
                C0471n c0471n = (C0471n) this.f1942b;
                ViewGroup viewGroup = (ViewGroup) this.f1943c;
                Object obj = this.f1944d;
                C6415t c6415t = (C6415t) this.f1945e;
                if (AbstractC0441f1.m1276J(2)) {
                    Log.v("FragmentManager", "Attempting to create TransitionSeekController");
                }
                Object objMo1478i = c0471n.f2000f.mo1478i(viewGroup, obj);
                c0471n.f2011q = objMo1478i;
                if (objMo1478i == null) {
                    if (AbstractC0441f1.m1276J(2)) {
                        Log.v("FragmentManager", "TransitionSeekController was not created.");
                    }
                    c0471n.f2012r = true;
                } else {
                    c6415t.f28155a = new C0463l(c0471n, obj, viewGroup);
                    if (AbstractC0441f1.m1276J(2)) {
                        Log.v("FragmentManager", "Started executing operations from " + c0471n.f1998d + " to " + c0471n.f1999e);
                    }
                }
                return Unit.f28134a;
            case 1:
                Function0 function0 = (Function0) this.f1942b;
                C0726b0 c0726b0 = (C0726b0) this.f1943c;
                String str3 = (String) this.f1944d;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.f1945e;
                c0726b0.getClass();
                if (str3 != null && atomicBoolean.compareAndSet(false, true)) {
                    Object objMo11473c = ((C4061j) c0726b0.f3522e).mo11473c(new C0736g0(str3));
                    if (objMo11473c instanceof C4067p) {
                        Throwable thM11509a = C4068q.m11509a(objMo11473c);
                        AbstractC4012c.m11454f("Request", AbstractC2834b.m8492i("Failed to queue SPAC transparency report success: ", thM11509a != null ? thM11509a.getMessage() : null), C4068q.m11509a(objMo11473c));
                    }
                }
                function0.invoke();
                return Unit.f28134a;
            case 2:
                C0468m0 c0468m0 = (C0468m0) this.f1942b;
                return new GestureDetector((Context) c0468m0.f1982d, new C1618c((ViewOnTouchListenerC0203o) this.f1943c, c0468m0, (ViewOnClickListenerC0202n) this.f1944d, (C0204p) this.f1945e));
            case 3:
                return BarcodeHelper.showBarcodeDialog$lambda$0((SelectableBarcode) this.f1942b, (Ref$BooleanRef) this.f1943c, (BarcodeHelper) this.f1944d, (Barcode) this.f1945e);
            case 4:
                C5660n c5660n = (C5660n) this.f1942b;
                UUID uuid = (UUID) this.f1943c;
                C13050n c13050n = (C13050n) this.f1944d;
                Context context = (Context) this.f1945e;
                String string = uuid.toString();
                C5349r c5349rM12828e = c5660n.f25766b.m12828e(string);
                if (c5349rM12828e == null || c5349rM12828e.f24771b.m22538a()) {
                    throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                }
                C0131g c0131g = (C0131g) c5660n.f25765a;
                synchronized (c0131g.f363k) {
                    try {
                        C13066y.m22547e().m22553f(C0131g.f352l, "Moving WorkSpec (" + string + ") to the foreground");
                        C0156s0 c0156s0 = (C0156s0) c0131g.f359g.remove(string);
                        if (c0156s0 != null) {
                            if (c0131g.f353a == null) {
                                PowerManager.WakeLock wakeLockM13185a = AbstractC5657k.m13185a(c0131g.f354b);
                                c0131g.f353a = wakeLockM13185a;
                                wakeLockM13185a.acquire();
                            }
                            c0131g.f358f.put(string, c0156s0);
                            c0131g.f354b.startForegroundService(C5090b.m12547c(c0131g.f354b, AbstractC11103i1.m20407a(c0156s0.f440a), c13050n));
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                C5342k c5342kM20407a = AbstractC11103i1.m20407a(c5349rM12828e);
                String str4 = C5090b.f23926M;
                Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
                intent.setAction("ACTION_NOTIFY");
                intent.putExtra("KEY_NOTIFICATION_ID", c13050n.f48204a);
                intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", c13050n.f48205b);
                intent.putExtra("KEY_NOTIFICATION", c13050n.f48206c);
                intent.putExtra("KEY_WORKSPEC_ID", c5342kM20407a.f24739a);
                intent.putExtra("KEY_GENERATION", c5342kM20407a.f24740b);
                context.startService(intent);
                return null;
            case 5:
                Bitmap bitmap = (Bitmap) this.f1942b;
                ScreenAiContext screenAiContext = (ScreenAiContext) this.f1943c;
                Context context2 = (Context) this.f1944d;
                DeepskyTextExtractor deepskyTextExtractor = (DeepskyTextExtractor) this.f1945e;
                MemoryCache memoryCache = DeepskyTextExtractor.f17574d;
                String key = String.valueOf(bitmap.hashCode());
                memoryCache.getClass();
                AbstractC6405j.m14278f(key, "key");
                LruCache lruCache = memoryCache.f13241b;
                Object obj2 = lruCache.get(key);
                if (obj2 != null) {
                    i11 = 0;
                    memoryCache.f13240a.m6514d("get cache info: " + lruCache, new Object[0]);
                } else {
                    i11 = 0;
                }
                List list = (List) obj2;
                if (list == null) {
                    Rect rect = new Rect(i11, i11, bitmap.getWidth(), bitmap.getHeight());
                    Rect rect2 = screenAiContext.f16478a;
                    if (rect2 == null) {
                        rect2 = rect;
                    }
                    Recognizer recognizerM8257a = DeepskyTextExtractor.Companion.m8257a(DeepskyTextExtractor.f17572b, context2);
                    TraceUtils.m6516a("extractText");
                    int i13 = PerfettoTraceLogger.f13207a;
                    if (DeviceUtils.m6290O()) {
                        Log.d("PerfettoTraceLogger", "textExtraction".concat(" start"));
                    }
                    long jNanoTime = System.nanoTime();
                    deepskyTextExtractor.f17576a.mo6511c("recognize start", new Object[0]);
                    DeepskyTextExtractor.f17575e = true;
                    if (recognizerM8257a != null) {
                        try {
                            TextData textDataExtractOcrDataOnly = recognizerM8257a.extractOcrDataOnly(bitmap, rect);
                            if (textDataExtractOcrDataOnly != null) {
                                ocrData = textDataExtractOcrDataOnly.getOcrData();
                                i12 = 0;
                            } else {
                                i12 = 0;
                                ocrData = null;
                            }
                        } catch (Throwable th3) {
                            DeepskyTextExtractor.f17575e = false;
                            deepskyTextExtractor.f17576a.mo6511c(AbstractC10177l0.m19438d((System.nanoTime() - jNanoTime) / ((long) 1000000), "recognize end: ", " ms"), new Object[0]);
                            throw th3;
                        }
                    } else {
                        i12 = 0;
                        ocrData = null;
                    }
                    DeepskyTextExtractor.f17575e = i12;
                    deepskyTextExtractor.f17576a.mo6511c(AbstractC10177l0.m19438d((System.nanoTime() - jNanoTime) / ((long) 1000000), "recognize end: ", " ms"), new Object[i12]);
                    LanguageDetectionUtil languageDetectionUtil = LanguageDetectionUtil.f17211a;
                    String strValueOf = String.valueOf(ocrData);
                    languageDetectionUtil.getClass();
                    List listM8122a = LanguageDetectionUtil.m8122a(context2, strValueOf);
                    if (ocrData == null || (blockList = ocrData.getBlockList()) == null) {
                        list = C7339v.f30921a;
                    } else {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj3 : blockList) {
                            if (Rect.intersects(rect2, ((OcrData.BlockInfo) obj3).getRect())) {
                                arrayList.add(obj3);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(new TextEntity(ocrData, (OcrData.BlockInfo) it.next(), listM8122a, "STRIDE"));
                        }
                        list = arrayList2;
                    }
                    TraceUtils.m6517b("extractText");
                    if (DeviceUtils.m6290O()) {
                        Log.d("PerfettoTraceLogger", "textExtraction".concat(" end"));
                    }
                    MemoryCache memoryCache2 = DeepskyTextExtractor.f17574d;
                    String key2 = String.valueOf(bitmap.hashCode());
                    memoryCache2.getClass();
                    AbstractC6405j.m14278f(key2, "key");
                    synchronized (memoryCache2.f13241b) {
                        memoryCache2.f13241b.put(key2, list);
                    }
                }
                return list;
            default:
                StickerCenterManager stickerCenterManager = (StickerCenterManager) this.f1942b;
                ArrayList arrayList3 = (ArrayList) this.f1943c;
                ObjectCaptureViewModel objectCaptureViewModel = (ObjectCaptureViewModel) this.f1944d;
                BasicCapsuleCreator basicCapsuleCreator2 = (BasicCapsuleCreator) this.f1945e;
                LocalTime localTime = BasicCapsuleCreator.f10918l;
                PhotoEditorServiceManager photoEditorServiceManager = objectCaptureViewModel.f10528s;
                Bitmap bitmap2 = basicCapsuleCreator2.f10906b;
                Object objM20541a = Unit.f28134a;
                LoggerBase loggerBase = stickerCenterManager.f12249b;
                if (arrayList3.isEmpty()) {
                    loggerBase.mo6510b("Object type data is not exist. So, ignore!", new Object[0]);
                    basicCapsuleCreator = basicCapsuleCreator2;
                } else {
                    Object obj4 = arrayList3.get(0);
                    AbstractC6405j.m14277e(obj4, "get(...)");
                    ClippedImageEntity clippedImageEntity = (ClippedImageEntity) obj4;
                    ObjectResult objectResult = clippedImageEntity.f16665b;
                    Rect rect3 = clippedImageEntity.f16664a;
                    Rect rect4 = new Rect(EnumC1814f0.EDITION_MAX_VALUE, EnumC1814f0.EDITION_MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
                    int i14 = rect4.left;
                    int i15 = rect3.left;
                    if (i14 > i15) {
                        i14 = i15;
                    }
                    rect4.left = i14;
                    int i16 = rect4.top;
                    int i17 = rect3.top;
                    if (i16 > i17) {
                        i16 = i17;
                    }
                    rect4.top = i16;
                    int i18 = rect4.right;
                    int i19 = rect3.right;
                    if (i18 < i19) {
                        i18 = i19;
                    }
                    rect4.right = i18;
                    int i21 = rect4.bottom;
                    int i22 = rect3.bottom;
                    if (i21 < i22) {
                        i21 = i22;
                    }
                    rect4.bottom = i21;
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(rect4.width(), rect4.height(), Bitmap.Config.ARGB_8888);
                    AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                    canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                    int i23 = rect4.left;
                    int i24 = rect4.top;
                    int i25 = clippedImageEntity.f16666c;
                    canvas.drawBitmap(i25 == -1 ? objectResult.getOutput().getObjBitmap() : objectResult.getObjectResult(i25).getObjBitmap(), rect3.left - i23, rect3.top - i24, (Paint) null);
                    if (!stickerCenterManager.f12250c || Rune.f13003G) {
                        loggerBase.mo6510b("isClippedStickerEnabled false", new Object[0]);
                        if (photoEditorServiceManager != null) {
                            Context context3 = photoEditorServiceManager.f12238a;
                            LoggerBase loggerBase2 = photoEditorServiceManager.f12239b;
                            try {
                                File externalFilesDir = context3.getExternalFilesDir(null);
                                Objects.requireNonNull(externalFilesDir);
                                String strM19441g = AbstractC10177l0.m19441g(externalFilesDir.getAbsolutePath(), "/.clippedImages/");
                                File file = new File(strM19441g);
                                if (!file.exists() && file.mkdirs()) {
                                    file.canWrite();
                                    file.canRead();
                                }
                                String str5 = strM19441g + "clippedImage.png";
                                FileOutputStream fileOutputStream = new FileOutputStream(str5);
                                try {
                                    boolean zCompress = bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                                    fileOutputStream.close();
                                    if (zCompress) {
                                        loggerBase2.mo6511c("getImageClipperFilePath is success.", new Object[0]);
                                    } else {
                                        loggerBase2.mo6511c("getImageClipperFilePath is fail.", new Object[0]);
                                    }
                                    str = str5;
                                    Message messageObtain = Message.obtain((Handler) null, ServiceManagerUtil.MSG_INSERT_CLIPPED_IMAGE_TO_DB);
                                    Uri uriM814d = FileProvider.m814d(context3, new File(str), photoEditorServiceManager.f12243f);
                                    context3.grantUriPermission(ServiceManagerUtil.PHOTO_EDIT_PACKAGE_NAME, uriM814d, 67);
                                    AbstractC6405j.m14275c(uriM814d);
                                    Bundle bundle = new Bundle();
                                    bundle.putString(ServiceManagerUtil.KEY_CLIPPED_IMAGE_FILE_PATH, uriM814d.toString());
                                    messageObtain.replyTo = photoEditorServiceManager.f12245h;
                                    messageObtain.setData(bundle);
                                    try {
                                        Messenger messenger = photoEditorServiceManager.f12242e;
                                        if (messenger != null) {
                                            messenger.send(messageObtain);
                                        }
                                        photoEditorServiceManager.f12240c.postDelayed(new RunnableC0272g(6, photoEditorServiceManager), 3000L);
                                    } catch (Throwable th4) {
                                        objM20541a = AbstractC11267qe.m20541a(th4);
                                    }
                                    Throwable thM14262a = Result.m14262a(objM20541a);
                                    if (thM14262a != null && (thM14262a instanceof RemoteException)) {
                                        loggerBase2.mo6510b("insertClippedImageToDB, RemoteException", new Object[0]);
                                    }
                                    break;
                                } catch (Throwable th5) {
                                    try {
                                        throw th5;
                                    } catch (Throwable th6) {
                                        AbstractC12417gd.m21935a(fileOutputStream, th5);
                                        throw th6;
                                    }
                                }
                            } catch (Exception e2) {
                                e2.printStackTrace();
                                loggerBase2.mo6510b("getImageClipperFilePath error : " + objM20541a, new Object[0]);
                                str = "";
                            }
                        }
                        bitmapCreateBitmap.recycle();
                    } else {
                        loggerBase.mo6510b("isClippedStickerEnabled true", new Object[0]);
                        Rect rect5 = new Rect(0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight());
                        loggerBase.m6514d("call sendImageToStickerCenter", new Object[0]);
                        Context context4 = stickerCenterManager.f12248a;
                        try {
                            File externalFilesDir2 = context4.getExternalFilesDir(null);
                            Objects.requireNonNull(externalFilesDir2);
                            String strM19441g2 = AbstractC10177l0.m19441g(externalFilesDir2.getAbsolutePath(), "/.clippedImages/");
                            File file2 = new File(strM19441g2);
                            if (!file2.exists() && file2.mkdirs()) {
                                file2.canWrite();
                                file2.canRead();
                            }
                            String str6 = strM19441g2 + "clippedImage.png";
                            FileOutputStream fileOutputStream2 = new FileOutputStream(str6);
                            try {
                                boolean zCompress2 = bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream2);
                                fileOutputStream2.close();
                                if (zCompress2) {
                                    loggerBase.mo6511c("getImageClipperFilePath is success.", new Object[0]);
                                } else {
                                    loggerBase.mo6511c("getImageClipperFilePath is fail.", new Object[0]);
                                }
                                str2 = str6;
                                Uri uriM814d2 = FileProvider.m814d(context4, new File(str2), "com.samsung.android.app.smartcapture.fileprovider");
                                context4.grantUriPermission(ServiceManagerUtil.STICKER_CENTER_PACKAGE_NAME, uriM814d2, 3);
                                AbstractC6405j.m14275c(uriM814d2);
                                try {
                                    Intent intent2 = new Intent();
                                    intent2.setAction(ServiceManagerUtil.STICKER_CENTER_SAVE_IMAGE_ACTION);
                                    intent2.setPackage(ServiceManagerUtil.STICKER_CENTER_PACKAGE_NAME);
                                    intent2.putExtra(ServiceManagerUtil.STICKER_CENTER_IMAGE_PATH, uriM814d2);
                                    intent2.putExtra(ServiceManagerUtil.STICKER_CENTER_GIF_ACCESS_TOKEN, bitmapCreateBitmap.hashCode());
                                    intent2.putExtra(ServiceManagerUtil.STICKER_CENTER_INTENT_FILTER_STRING_EXTRA_USE_ANIMATED, false);
                                    intent2.putExtra(ServiceManagerUtil.STICKER_CENTER_INTENT_FILTER_STRING_EXTRA_IMAGE_RECT, rect5);
                                    if (Rune.f13067j) {
                                        HashMap map = DeviceUtils.f12964a;
                                        deviceType = SepWrapper.Configuration.m6646a(context4.getResources().getConfiguration()) == 5 ? DeviceType.FOLD_BOOK_TYPE : DeviceType.LARGE_SCREEN;
                                    } else {
                                        deviceType = DeviceUtils.m6343u0() ? DeviceType.LARGE_SCREEN : DeviceType.NORMAL_TYPE;
                                    }
                                    AbstractC6405j.m14278f(deviceType, "deviceType");
                                    if (deviceType != DeviceType.NORMAL_TYPE) {
                                        DisplayMetrics displayMetrics = context4.getResources().getDisplayMetrics();
                                        if (((int) (displayMetrics.widthPixels / displayMetrics.density)) < 600 || !stickerCenterManager.f12251d) {
                                            intent2.setFlags(335544320);
                                            context4.startActivity(intent2);
                                        } else {
                                            Intent intent3 = new Intent(context4, (Class<?>) StickerCenterPopOverActivity.class);
                                            intent3.setFlags(268435456);
                                            intent3.putExtra("extra_target_intent", intent2);
                                            intent3.putExtra("extra_pop_over_options", StickerCenterManager.m6048a(context4));
                                            StickerCenterPopOverActivity.f12252c.getClass();
                                            StickerCenterPopOverActivity.f12253d = bitmap2;
                                            context4.startActivity(intent3);
                                        }
                                    } else {
                                        intent2.setFlags(335544320);
                                        context4.startActivity(intent2);
                                    }
                                } catch (Exception e11) {
                                    loggerBase.mo6510b(AbstractC2834b.m8492i("sendImageToStickerCenter error : ", e11.getMessage()), new Object[0]);
                                }
                                bitmapCreateBitmap.recycle();
                            } catch (Throwable th7) {
                                try {
                                    throw th7;
                                } catch (Throwable th8) {
                                    AbstractC12417gd.m21935a(fileOutputStream2, th7);
                                    throw th8;
                                }
                            }
                        } catch (Exception e12) {
                            e12.printStackTrace();
                            loggerBase.mo6510b("getImageClipperFilePath error : " + objM20541a, new Object[0]);
                            str2 = "";
                        }
                    }
                    basicCapsuleCreator = basicCapsuleCreator2;
                }
                return (Unit) basicCapsuleCreator.f10909e.invoke(Boolean.FALSE);
        }
    }
}
