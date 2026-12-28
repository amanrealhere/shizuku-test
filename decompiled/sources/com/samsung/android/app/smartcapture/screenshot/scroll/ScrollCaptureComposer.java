package com.samsung.android.app.smartcapture.screenshot.scroll;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Environment;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Assert;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.scrollcapture.util.DebugImageFileUtil;
import com.samsung.android.app.smartcapture.baseutil.scrollcapture.util.ScrollCaptureUtils;
import com.samsung.android.app.smartcapture.baseutil.scrollcapture.util.SettingManager;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper$Build$VERSION;
import com.samsung.android.app.smartcapture.baseutil.view.StatusBarUtils;
import com.samsung.android.app.smartcapture.screenshot.scroll.model.ComposeResult;
import com.samsung.android.app.smartcapture.solution.solutionadapter.live.OverlappedAreaDetector;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/scroll/ScrollCaptureComposer;", "", "ComposeInfo", "Companion", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ScrollCaptureComposer {

    /* JADX INFO: renamed from: o */
    public static boolean f14919o;

    /* JADX INFO: renamed from: p */
    public static boolean f14920p;

    /* JADX INFO: renamed from: q */
    public static boolean f14921q;

    /* JADX INFO: renamed from: a */
    public final LoggerBase f14922a;

    /* JADX INFO: renamed from: b */
    public final Context f14923b;

    /* JADX INFO: renamed from: c */
    public int f14924c;

    /* JADX INFO: renamed from: d */
    public float f14925d;

    /* JADX INFO: renamed from: e */
    public Bitmap f14926e;

    /* JADX INFO: renamed from: f */
    public ComposeInfo f14927f;

    /* JADX INFO: renamed from: g */
    public Rect f14928g;

    /* JADX INFO: renamed from: h */
    public final Rect f14929h;

    /* JADX INFO: renamed from: i */
    public final Rect f14930i;

    /* JADX INFO: renamed from: j */
    public int f14931j;

    /* JADX INFO: renamed from: k */
    public int f14932k;

    /* JADX INFO: renamed from: l */
    public final float f14933l;

    /* JADX INFO: renamed from: m */
    public int f14934m;

    /* JADX INFO: renamed from: n */
    public int f14935n;

    @Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/scroll/ScrollCaptureComposer$Companion;", "", "<init>", "()V", "TAG", "", "DEFAULT_COMPOSING_BUFFER_PAGE_COUNT", "", "BYTE_PER_PIXEL", "", "MIN_ZOOM_LIMIT", "MIN_SCROLLED_HEIGHT_ON_FIRST_COMPOSE", "MAX_OVER_SCROLL_HEIGHT", "debugMode", "", "debugSaveScrollAreaDetectionImage", "debugSaveCapturedImage", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenshot/scroll/ScrollCaptureComposer$ComposeInfo;", "", "<init>", "()V", "screenshot_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class ComposeInfo {

        /* JADX INFO: renamed from: a */
        public Bitmap f14936a;

        /* JADX INFO: renamed from: b */
        public Rect f14937b;

        /* JADX INFO: renamed from: c */
        public Rect f14938c;

        /* JADX INFO: renamed from: d */
        public int f14939d;
    }

    static {
        new Companion(0);
    }

    public ScrollCaptureComposer(Context context) {
        Logger.f13199a.getClass();
        this.f14922a = Logger.Companion.m6513b("ScrollCaptureComposer");
        Context applicationContext = context.getApplicationContext();
        AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
        this.f14923b = applicationContext;
        this.f14924c = 10485760;
        this.f14925d = 1.0f;
        this.f14929h = new Rect();
        this.f14930i = new Rect();
        this.f14933l = 5.0f;
        ArrayList arrayList = ScrollCaptureUtils.f13371a;
        PackageManager packageManager = applicationContext.getPackageManager();
        boolean zBooleanValue = false;
        boolean zHasSystemFeature = packageManager != null ? packageManager.hasSystemFeature("com.samsung.android.app.scrollcapture.DEBUG") : false;
        if (zHasSystemFeature) {
            zBooleanValue = zHasSystemFeature;
        } else {
            String str = (String) SettingManager.m6622b(applicationContext).f13381b.get("enableDebugMode");
            if (str != null) {
                zBooleanValue = Boolean.valueOf(str).booleanValue();
            }
        }
        f14919o = zBooleanValue;
        if (DeviceUtils.m6299X(applicationContext) && StatusBarUtils.m6749b()) {
            this.f14935n = StatusBarUtils.m6748a(applicationContext);
        }
        f14921q = new File(Environment.getExternalStorageDirectory() + "/scrollDebug.txt").exists();
        f14920p = ScrollCaptureUtils.m6619d();
        if (DeviceUtils.m6309d0(applicationContext) || !DeviceUtils.m6307c0(applicationContext)) {
            return;
        }
        this.f14933l = 3.5f;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized ComposeResult m7377a(Bitmap bitmap, Rect rect, int i11, int i12, float f11, Rect rect2, int i13, int i14) {
        Rect rect3;
        ComposeResult composeResult;
        ComposeResult composeResultM7379c;
        Bitmap bitmapCreateBitmap = bitmap;
        synchronized (this) {
            try {
                if (f14921q) {
                    DebugImageFileUtil.m6604b(this.f14923b, bitmapCreateBitmap, String.format("Compose_%02d", Arrays.copyOf(new Object[]{Integer.valueOf(this.f14934m)}, 1)));
                    this.f14934m++;
                }
                Rect rect4 = this.f14928g;
                if (rect4 != null) {
                    int i15 = rect4.left;
                    AbstractC6405j.m14275c(rect4);
                    int i16 = rect4.top;
                    Rect rect5 = this.f14928g;
                    AbstractC6405j.m14275c(rect5);
                    int iWidth = rect5.width();
                    Rect rect6 = this.f14928g;
                    AbstractC6405j.m14275c(rect6);
                    bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, i15, i16, iWidth, rect6.height());
                    rect3 = new Rect(rect);
                    Rect rect7 = this.f14928g;
                    AbstractC6405j.m14275c(rect7);
                    int i17 = -rect7.left;
                    Rect rect8 = this.f14928g;
                    AbstractC6405j.m14275c(rect8);
                    rect3.offset(i17, -rect8.top);
                    rect3.left = Math.max(0, rect3.left);
                    rect3.top = Math.max(0, rect3.top);
                    rect3.right = Math.max(0, rect3.right);
                    rect3.bottom = Math.max(0, rect3.bottom);
                } else {
                    rect3 = rect;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                ComposeResult composeResult2 = ComposeResult.UNKNOWN;
                if (this.f14927f == null) {
                    m7380d(bitmapCreateBitmap, new Rect(0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight()), new Point(0, 0));
                    composeResultM7379c = ComposeResult.SUCCESS;
                } else {
                    int width = bitmapCreateBitmap.getWidth();
                    ComposeInfo composeInfo = this.f14927f;
                    AbstractC6405j.m14275c(composeInfo);
                    Bitmap bitmap2 = composeInfo.f14936a;
                    AbstractC6405j.m14275c(bitmap2);
                    int width2 = bitmap2.getWidth();
                    if (width != width2) {
                        this.f14922a.mo6510b("composeBitmap : Target composing image width is different! cur=" + width + " last=" + width2, new Object[0]);
                        composeResultM7379c = ComposeResult.BITMAP_SIZE_MISMATCH;
                    } else {
                        if (rect3 == null) {
                            rect3 = new Rect(0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight());
                        }
                        Rect rect9 = new Rect(rect3);
                        if (DeviceUtils.m6311e0(this.f14923b)) {
                            int i18 = rect9.left;
                            if (i18 < i11) {
                                rect9.left = i18 + i11;
                            }
                        } else {
                            int i19 = rect9.right;
                            if (i19 > i11) {
                                rect9.right = i19 - i11;
                            }
                        }
                        if (rect9.right > bitmapCreateBitmap.getWidth() || rect9.bottom > bitmapCreateBitmap.getHeight()) {
                            this.f14922a.mo6511c("composeBitmapWithOverlappedAreaDetection : overlapCheckRect = " + rect9 + " is bigger than bitmap (" + bitmapCreateBitmap.getWidth() + "," + bitmapCreateBitmap.getHeight() + ")", new Object[0]);
                            rect9.intersect(0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight());
                        }
                        OverlappedAreaDetector overlappedAreaDetector = new OverlappedAreaDetector(this.f14923b);
                        ComposeInfo composeInfo2 = this.f14927f;
                        AbstractC6405j.m14275c(composeInfo2);
                        Bitmap bitmap3 = composeInfo2.f14936a;
                        AbstractC6405j.m14275c(bitmap3);
                        Bitmap bitmap4 = bitmapCreateBitmap;
                        int iM8101b = OverlappedAreaDetector.m8101b(overlappedAreaDetector, bitmap3, bitmap4, rect9, this.f14929h, this.f14930i, i12, f11, i13, i14, 128);
                        this.f14922a.mo6511c("findOverlapResult = " + iM8101b, new Object[0]);
                        if (f14920p) {
                            Context context = this.f14923b;
                            ComposeInfo composeInfo3 = this.f14927f;
                            AbstractC6405j.m14275c(composeInfo3);
                            DebugImageFileUtil.m6604b(context, composeInfo3.f14936a, "Drag_01");
                            DebugImageFileUtil.m6604b(this.f14923b, bitmap4, "Drag_02");
                            DebugImageFileUtil.m6605c(rect9.left + ",", "findOverlappedArea_parameters");
                            DebugImageFileUtil.m6605c(rect9.top + ",", "findOverlappedArea_parameters");
                            DebugImageFileUtil.m6605c(rect9.right + ",", "findOverlappedArea_parameters");
                            DebugImageFileUtil.m6605c(rect9.bottom + ",", "findOverlappedArea_parameters");
                            DebugImageFileUtil.m6605c(i12 + ",", "findOverlappedArea_parameters");
                            DebugImageFileUtil.m6605c(f11 + "\n", "findOverlappedArea_parameters");
                            DebugImageFileUtil.m6605c(iM8101b + "\n", "findOverlappedArea_result");
                        }
                        if (iM8101b == -1) {
                            composeResult = ComposeResult.UNKNOWN;
                        } else if (iM8101b == 0) {
                            composeResult = ComposeResult.SUCCESS;
                        } else if (iM8101b == 1) {
                            composeResult = ComposeResult.NO_OVERLAPPED_AREA;
                        } else if (iM8101b == 2) {
                            composeResult = ComposeResult.SAME_IMAGE;
                        } else if (iM8101b != 3) {
                            this.f14922a.mo6510b("convertFindOverlapResultToComposeResult : Could not convert the findOverlapResult. result=" + iM8101b, new Object[0]);
                            composeResult = ComposeResult.UNKNOWN;
                        } else {
                            composeResult = ComposeResult.BITMAP_SIZE_MISMATCH;
                        }
                        if (iM8101b == 0) {
                            composeResultM7379c = m7379c(bitmap4);
                            this.f14922a.mo6511c("composeBitmap :" + composeResultM7379c, new Object[0]);
                        } else if (rect2 == null || SepWrapper$Build$VERSION.m6645a() < 130100 || iM8101b != 1 || this.f14929h.height() <= 0) {
                            this.f14922a.mo6510b("composeBitmap : Failed to compose bitmap. result=" + composeResult, new Object[0]);
                            composeResultM7379c = composeResult;
                        } else {
                            if (m7385i(bitmap4, rect9, rect2)) {
                                return ComposeResult.SAME_IMAGE;
                            }
                            composeResultM7379c = m7379c(bitmap4);
                            this.f14922a.mo6511c("Guess composeBitmap :" + composeResultM7379c, new Object[0]);
                        }
                    }
                }
                this.f14922a.mo6511c("composeBitmapWithOverlappedAreaDetection : Result = " + composeResultM7379c + "  Elapsed = " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms", new Object[0]);
                if (composeResultM7379c == ComposeResult.SUCCESS) {
                    this.f14931j++;
                }
                return composeResultM7379c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized ComposeResult m7378b(int i11, Rect scrollArea, Bitmap bitmap) {
        int i12;
        ComposeResult composeResult;
        AbstractC6405j.m14278f(scrollArea, "scrollArea");
        if (DeviceUtils.m6323k0(this.f14923b)) {
            this.f14922a.mo6510b("Do not compose as OneHandMode is running", new Object[0]);
            return ComposeResult.INCORRECT_BITMAP;
        }
        if (f14921q) {
            DebugImageFileUtil.m6604b(this.f14923b, bitmap, String.format("Compose_%02d", Arrays.copyOf(new Object[]{Integer.valueOf(this.f14934m)}, 1)));
            this.f14934m++;
        }
        Rect rect = this.f14928g;
        if (rect != null) {
            if (rect.right > bitmap.getWidth()) {
                Rect rect2 = this.f14928g;
                AbstractC6405j.m14275c(rect2);
                rect2.right = bitmap.getWidth();
            }
            Rect rect3 = this.f14928g;
            AbstractC6405j.m14275c(rect3);
            if (rect3.bottom > bitmap.getHeight()) {
                Rect rect4 = this.f14928g;
                AbstractC6405j.m14275c(rect4);
                rect4.bottom = bitmap.getHeight();
            }
            Rect rect5 = this.f14928g;
            AbstractC6405j.m14275c(rect5);
            int i13 = rect5.left;
            Rect rect6 = this.f14928g;
            AbstractC6405j.m14275c(rect6);
            int i14 = rect6.top;
            Rect rect7 = this.f14928g;
            AbstractC6405j.m14275c(rect7);
            int iWidth = rect7.width();
            Rect rect8 = this.f14928g;
            AbstractC6405j.m14275c(rect8);
            bitmap = Bitmap.createBitmap(bitmap, i13, i14, iWidth, rect8.height());
            Rect rect9 = new Rect(scrollArea);
            Rect rect10 = this.f14928g;
            AbstractC6405j.m14275c(rect10);
            int i15 = -rect10.left;
            Rect rect11 = this.f14928g;
            AbstractC6405j.m14275c(rect11);
            rect9.offset(i15, -rect11.top);
            scrollArea = rect9;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ComposeResult composeResult2 = ComposeResult.UNKNOWN;
        if (this.f14927f == null) {
            m7380d(bitmap, new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), new Point(0, 0));
            composeResult = ComposeResult.SUCCESS;
        } else {
            int width = bitmap.getWidth();
            ComposeInfo composeInfo = this.f14927f;
            AbstractC6405j.m14275c(composeInfo);
            Bitmap bitmap2 = composeInfo.f14936a;
            AbstractC6405j.m14275c(bitmap2);
            int width2 = bitmap2.getWidth();
            if (width != width2) {
                this.f14922a.mo6510b("composeBitmapWithScrolledHeight : Target composing image width is different! cur=" + width + " last=" + width2, new Object[0]);
                composeResult = ComposeResult.BITMAP_SIZE_MISMATCH;
            } else {
                if (this.f14932k == 0) {
                    this.f14932k = Math.min((int) (scrollArea.height() / this.f14933l), 260);
                    if (i11 < scrollArea.height() && scrollArea.height() - this.f14932k < i11) {
                        this.f14932k = scrollArea.height() - i11;
                    }
                }
                Rect rect12 = new Rect(0, (scrollArea.bottom - i11) - this.f14932k, bitmap.getWidth(), bitmap.getHeight());
                if (this.f14931j == 1) {
                    i12 = scrollArea.bottom - this.f14932k;
                } else {
                    ComposeInfo composeInfo2 = this.f14927f;
                    AbstractC6405j.m14275c(composeInfo2);
                    Rect rect13 = composeInfo2.f14938c;
                    AbstractC6405j.m14275c(rect13);
                    int i16 = rect13.top;
                    ComposeInfo composeInfo3 = this.f14927f;
                    AbstractC6405j.m14275c(composeInfo3);
                    i12 = i16 + composeInfo3.f14939d;
                }
                LoggerBase loggerBase = this.f14922a;
                ComposeInfo composeInfo4 = this.f14927f;
                AbstractC6405j.m14275c(composeInfo4);
                Rect rect14 = composeInfo4.f14938c;
                AbstractC6405j.m14275c(rect14);
                int i17 = rect14.top;
                ComposeInfo composeInfo5 = this.f14927f;
                AbstractC6405j.m14275c(composeInfo5);
                Rect rect15 = composeInfo5.f14937b;
                AbstractC6405j.m14275c(rect15);
                loggerBase.mo6511c("composeBitmapWithScrolledHeight:" + i17 + " srcbitmap " + rect15.top, new Object[0]);
                int iHeight = (int) (((float) (rect12.height() + i12)) * this.f14925d);
                if (iHeight > m7384h()) {
                    this.f14922a.mo6510b("composeBitmapWithScrolledHeight : Exceeds max composable height! CurHeight = " + m7382f() + "  MaxHeight=" + m7384h() + " EstimatedBottom=" + iHeight, new Object[0]);
                    composeResult = ComposeResult.COMPOSING_BUFFER_FULL;
                } else {
                    m7380d(bitmap, rect12, new Point(0, i12));
                    composeResult = ComposeResult.SUCCESS;
                }
            }
        }
        this.f14922a.mo6511c("composeBitmapWithScrolledHeight : ScrolledHeight = " + i11 + " Result = " + composeResult + "  Elapsed = " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms", new Object[0]);
        ComposeInfo composeInfo6 = this.f14927f;
        AbstractC6405j.m14275c(composeInfo6);
        composeInfo6.f14939d = i11;
        if (composeResult == ComposeResult.SUCCESS) {
            this.f14931j++;
        }
        return composeResult;
    }

    /* JADX INFO: renamed from: c */
    public final ComposeResult m7379c(Bitmap bitmap) {
        Rect rect = this.f14929h;
        rect.left = 0;
        rect.right = bitmap.getWidth();
        Rect rect2 = this.f14930i;
        rect2.left = 0;
        rect2.right = bitmap.getWidth();
        int iHeight = (int) (rect.height() / this.f14933l);
        this.f14932k = iHeight;
        rect.top += iHeight;
        rect2.top += iHeight;
        Rect rect3 = new Rect(rect2.left, rect2.top, bitmap.getWidth(), bitmap.getHeight());
        ComposeInfo composeInfo = this.f14927f;
        AbstractC6405j.m14275c(composeInfo);
        Rect rect4 = composeInfo.f14938c;
        AbstractC6405j.m14275c(rect4);
        int i11 = rect4.top + rect.top;
        ComposeInfo composeInfo2 = this.f14927f;
        AbstractC6405j.m14275c(composeInfo2);
        Rect rect5 = composeInfo2.f14937b;
        AbstractC6405j.m14275c(rect5);
        int i12 = i11 - rect5.top;
        int iHeight2 = (int) ((rect3.height() + i12) * this.f14925d);
        int iM7384h = m7384h();
        LoggerBase loggerBase = this.f14922a;
        if (iHeight2 > iM7384h) {
            StringBuilder sbM8502s = AbstractC2834b.m8502s("composeBitmap : Exceeds max composable height! CurHeight = ", "  MaxHeight=", " EstimatedBottom=", m7382f(), m7384h());
            sbM8502s.append(iHeight2);
            loggerBase.mo6510b(sbM8502s.toString(), new Object[0]);
            return ComposeResult.COMPOSING_BUFFER_FULL;
        }
        if (rect.top == rect2.top) {
            loggerBase.mo6510b("Overlap rect bounds cannot be same when page is actually scrollable, so ignore false detected area", new Object[0]);
            return ComposeResult.NO_OVERLAPPED_AREA;
        }
        int iHeight3 = rect2.height();
        int iM7382f = m7382f();
        StringBuilder sb2 = new StringBuilder("composeBitmap :  OverlapHeight = ");
        sb2.append(iHeight3);
        sb2.append("  RectOfCur = ");
        sb2.append(rect2);
        sb2.append("  RectOfLast = ");
        sb2.append(rect);
        sb2.append("  srcRect = ");
        sb2.append(rect3);
        sb2.append("  destY = ");
        loggerBase.mo6511c(AbstractC0073a.m156h(i12, iM7382f, "  curComposedHeight = ", sb2), new Object[0]);
        m7380d(bitmap, rect3, new Point(0, i12));
        return ComposeResult.SUCCESS;
    }

    /* JADX INFO: renamed from: d */
    public final void m7380d(Bitmap bitmap, Rect rect, Point point) {
        if (this.f14926e == null) {
            int width = (int) (bitmap.getWidth() * this.f14925d);
            this.f14926e = Bitmap.createBitmap(width, (this.f14924c / width) / 4, Bitmap.Config.ARGB_8888);
        }
        Bitmap bitmap2 = this.f14926e;
        AbstractC6405j.m14275c(bitmap2);
        Canvas canvas = new Canvas(bitmap2);
        int i11 = point.x;
        Rect rect2 = new Rect(i11, point.y, rect.width() + i11, rect.height() + point.y);
        float f11 = this.f14925d;
        canvas.scale(f11, f11);
        Paint paint = new Paint();
        paint.setFlags(6);
        canvas.drawBitmap(bitmap, rect, rect2, paint);
        if (f14919o) {
            paint.setColor(-16776961);
            float f12 = point.y;
            canvas.drawLine(0.0f, f12, 20.0f, f12, paint);
        }
        if (this.f14927f == null) {
            this.f14927f = new ComposeInfo();
        }
        ComposeInfo composeInfo = this.f14927f;
        AbstractC6405j.m14275c(composeInfo);
        composeInfo.f14936a = bitmap;
        ComposeInfo composeInfo2 = this.f14927f;
        AbstractC6405j.m14275c(composeInfo2);
        composeInfo2.f14937b = rect;
        ComposeInfo composeInfo3 = this.f14927f;
        AbstractC6405j.m14275c(composeInfo3);
        composeInfo3.f14938c = rect2;
    }

    /* JADX INFO: renamed from: e */
    public final Bitmap m7381e() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iM7382f = m7382f() - this.f14935n;
        LoggerBase loggerBase = this.f14922a;
        if (iM7382f <= 0) {
            loggerBase.mo6511c("getComposedBitmap : No composed image.", new Object[0]);
            return null;
        }
        try {
            Bitmap bitmap = this.f14926e;
            AbstractC6405j.m14275c(bitmap);
            int i11 = this.f14935n;
            Bitmap bitmap2 = this.f14926e;
            AbstractC6405j.m14275c(bitmap2);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, i11, bitmap2.getWidth(), iM7382f);
            AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
            loggerBase.mo6511c("getComposedBitmap : Elapsed = " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
            return bitmapCreateBitmap;
        } catch (OutOfMemoryError e2) {
            loggerBase.mo6510b("getComposedBitmap() OutOfMemoryError occurred. " + e2, new Object[0]);
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public final int m7382f() {
        ComposeInfo composeInfo = this.f14927f;
        if (composeInfo == null) {
            return 0;
        }
        AbstractC6405j.m14275c(composeInfo);
        Rect rect = composeInfo.f14938c;
        AbstractC6405j.m14275c(rect);
        return (int) (rect.bottom * this.f14925d);
    }

    /* JADX INFO: renamed from: g */
    public final Bitmap m7383g(int i11) {
        Bitmap bitmap = this.f14926e;
        LoggerBase loggerBase = this.f14922a;
        if (bitmap == null || this.f14927f == null) {
            loggerBase.mo6511c("getComposedBitmapThumbnail : Empty composing buffer!", new Object[0]);
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iM7382f = m7382f();
        Bitmap bitmap2 = this.f14926e;
        AbstractC6405j.m14275c(bitmap2);
        float width = i11 / bitmap2.getWidth();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i11, (int) (iM7382f * width), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setFlags(6);
        canvas.scale(width, width);
        int i12 = this.f14935n;
        Bitmap bitmap3 = this.f14926e;
        AbstractC6405j.m14275c(bitmap3);
        Rect rect = new Rect(0, i12, bitmap3.getWidth(), iM7382f);
        Bitmap bitmap4 = this.f14926e;
        AbstractC6405j.m14275c(bitmap4);
        Rect rect2 = new Rect(0, 0, bitmap4.getWidth(), iM7382f);
        Bitmap bitmap5 = this.f14926e;
        AbstractC6405j.m14275c(bitmap5);
        canvas.drawBitmap(bitmap5, rect, rect2, paint);
        loggerBase.mo6511c(AbstractC8471a.m17547h(System.currentTimeMillis() - jCurrentTimeMillis, "getComposedBitmapThumbnail : Elapsed = "), new Object[0]);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: h */
    public final int m7384h() {
        if (this.f14926e == null) {
            return 0;
        }
        Point pointM6342u = DeviceUtils.m6342u(this.f14923b);
        Bitmap bitmap = this.f14926e;
        AbstractC6405j.m14275c(bitmap);
        return (int) Math.min(bitmap.getHeight(), (int) (pointM6342u.y / 0.11f));
    }

    /* JADX INFO: renamed from: i */
    public final boolean m7385i(Bitmap bitmap, Rect rect, Rect rect2) {
        OverlappedAreaDetector overlappedAreaDetector = new OverlappedAreaDetector(this.f14923b);
        ComposeInfo composeInfo = this.f14927f;
        AbstractC6405j.m14275c(composeInfo);
        Bitmap bitmap2 = composeInfo.f14936a;
        AbstractC6405j.m14275c(bitmap2);
        Rect rectM8100b = overlappedAreaDetector.f17063b.m8100b(bitmap2, bitmap, rect);
        this.f14922a.mo6511c("isAnimationRectSimilarToDiffRect animationRect=" + rect2 + " diffRect=" + rectM8100b, new Object[0]);
        double d11 = (double) 20;
        return Math.abs((double) ((int) ((((float) rectM8100b.left) * 0.25f) - ((float) rect2.left)))) <= d11 && Math.abs((double) ((int) ((((float) rectM8100b.top) * 0.25f) - ((float) rect2.top)))) <= d11 && Math.abs((double) ((int) ((((float) rectM8100b.right) * 0.25f) - ((float) rect2.right)))) <= d11 && Math.abs((double) ((int) ((((float) rectM8100b.bottom) * 0.25f) - ((float) rect2.bottom)))) <= d11;
    }

    /* JADX INFO: renamed from: j */
    public final synchronized void m7386j(Rect rect) {
        Rect rect2 = this.f14928g;
        if (rect2 == null) {
            this.f14928g = rect != null ? new Rect(rect) : null;
            return;
        }
        this.f14922a.mo6510b("setBaseCropRect : Rect is alrady assigned! old=" + rect2 + ", new=" + rect, new Object[0]);
        Assert.m6493a(null);
    }

    /* JADX INFO: renamed from: k */
    public final void m7387k(float f11) {
        float f12 = this.f14925d;
        LoggerBase loggerBase = this.f14922a;
        if (f12 == f11) {
            loggerBase.mo6511c("setScale : No scale needs. scale=" + f11, new Object[0]);
            return;
        }
        Bitmap bitmap = this.f14926e;
        if (bitmap == null) {
            loggerBase.mo6511c("setScale : Composing bitmap is null.", new Object[0]);
            this.f14925d = f11;
            return;
        }
        float f13 = f11 / f12;
        int width = (int) (bitmap.getWidth() * f13);
        StringBuilder sbM172x = AbstractC0073a.m172x("setScale : Scaling ", " to ", " NewWidth=", this.f14925d, f11);
        sbM172x.append(width);
        loggerBase.mo6511c(sbM172x.toString(), new Object[0]);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, (this.f14924c / width) / 4, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.scale(f13, f13);
        Paint paint = new Paint();
        paint.setFlags(6);
        int iM7382f = m7382f();
        int i11 = 0;
        while (i11 < iM7382f) {
            int iMin = (int) Math.min(2560, iM7382f - i11);
            Bitmap bitmap2 = this.f14926e;
            AbstractC6405j.m14275c(bitmap2);
            int i12 = iMin + i11;
            Rect rect = new Rect(0, i11, bitmap2.getWidth(), i12);
            Bitmap bitmap3 = this.f14926e;
            AbstractC6405j.m14275c(bitmap3);
            canvas.drawBitmap(bitmap3, rect, rect, paint);
            i11 = i12;
        }
        Bitmap bitmap4 = this.f14926e;
        AbstractC6405j.m14275c(bitmap4);
        bitmap4.recycle();
        this.f14926e = bitmapCreateBitmap;
        this.f14925d = f11;
        this.f14935n = (int) (this.f14935n * f11);
    }
}
