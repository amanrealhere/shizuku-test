package com.samsung.android.app.smartcapture.aiassist.controller.textextraction;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.AbstractC0522b1;
import androidx.lifecycle.C0561s;
import androidx.room.C0624a0;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.sdk.deepsky.barcode.result.Barcode;
import com.samsung.android.app.sdk.deepsky.objectcapture.impl.C2143c;
import com.samsung.android.app.sdk.deepsky.textextraction.TextExtraction;
import com.samsung.android.app.sdk.deepsky.textextraction.TextExtractionProvider;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleController;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.TextButtonManager;
import com.samsung.android.app.smartcapture.aiassist.controller.gesture.GestureStateManager;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryHolder;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryRectConstants;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryRectController;
import com.samsung.android.app.smartcapture.aiassist.controller.selectiontype.SelectionMethod;
import com.samsung.android.app.smartcapture.aiassist.model.RectOffset;
import com.samsung.android.app.smartcapture.aiassist.model.ScreenBoundaryInfo;
import com.samsung.android.app.smartcapture.aiassist.p061vi.util.DimensionUtils;
import com.samsung.android.app.smartcapture.aiassist.p061vi.util.DimensionUtilsKt;
import com.samsung.android.app.smartcapture.aiassist.translate.TranslateLayoutManager;
import com.samsung.android.app.smartcapture.aiassist.util.InvisibleWatermarkEmbedder;
import com.samsung.android.app.smartcapture.aiassist.util.OcrConverterUtil;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayViewController;
import com.samsung.android.app.smartcapture.aiassist.view.TextExtractionView;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.kotlin.CoroutineSwitcher;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.textextraction.ImageOverlayHelperWrapper;
import com.samsung.android.app.smartcapture.baseutil.textextraction.TextExtractionDrawHelperWrapper;
import com.samsung.android.app.smartcapture.solution.model.BarcodeEntity;
import com.samsung.android.app.smartcapture.solution.solutionadapter.text.TextExtractionWrapper;
import com.samsung.android.sdk.scs.p071ai.asr.tasks.C2962a;
import com.samsung.android.vexfwk.sdk.docscan.C3233d;
import com.sec.spac.core.data.local.p075db.dao.C3341b0;
import dj.C3998b;
import dj.C3999c;
import dj.C4000d;
import dj.C4001e;
import fi.RunnableC4741b;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Optional;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6412q;
import kotlinx.coroutines.Job;
import mu.AbstractC7333p;
import mu.C7339v;
import p013ah.C0257b;
import p021ay.AbstractC0878d0;
import p021ay.C0915p1;
import p345oh.RunnableC7880a;
import p474u9.AbstractC10177l0;
import p474u9.AbstractC10315y5;
import p545x9.AbstractC11664aa;
import q00.AbstractC8471a;
import th.C9795c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/textextraction/TextExtractionViewModel;", "Landroidx/lifecycle/b1;", "ExtractorStatus", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TextExtractionViewModel extends AbstractC0522b1 {

    /* JADX INFO: renamed from: H */
    public TextData f11875H;

    /* JADX INFO: renamed from: L */
    public volatile boolean f11876L;

    /* JADX INFO: renamed from: M */
    public TextExtractionViewController f11877M;

    /* JADX INFO: renamed from: Q */
    public TextExtractionViewHelper f11878Q;

    /* JADX INFO: renamed from: V1 */
    public Bitmap f11879V1;

    /* JADX INFO: renamed from: X */
    public boolean f11880X;

    /* JADX INFO: renamed from: Y */
    public TextExtractionWrapper f11881Y;

    /* JADX INFO: renamed from: Z */
    public ImageOverlayHelperWrapper f11882Z;

    /* JADX INFO: renamed from: b */
    public final TextExtractionViewHelper.Factory f11883b;

    /* JADX INFO: renamed from: c */
    public final GestureStateManager f11884c;

    /* JADX INFO: renamed from: d */
    public final LoggerBase f11885d;

    /* JADX INFO: renamed from: e */
    public ExtractorStatus f11886e;

    /* JADX INFO: renamed from: f */
    public Context f11887f;

    /* JADX INFO: renamed from: h2 */
    public boolean f11888h2;

    /* JADX INFO: renamed from: i2 */
    public boolean f11889i2;

    /* JADX INFO: renamed from: j2 */
    public boolean f11890j2;

    /* JADX INFO: renamed from: k2 */
    public Bitmap f11891k2;

    /* JADX INFO: renamed from: l2 */
    public RectF f11892l2;

    /* JADX INFO: renamed from: m2 */
    public TranslateLayoutManager f11893m2;

    /* JADX INFO: renamed from: n2 */
    public RunnableC7880a f11894n2;

    /* JADX INFO: renamed from: s */
    public String f11895s;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/textextraction/TextExtractionViewModel$ExtractorStatus;", "", "INVALID", "INITIALIZED", "PREPARING", "PREPARED", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class ExtractorStatus {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ExtractorStatus[] $VALUES;
        public static final ExtractorStatus INITIALIZED;
        public static final ExtractorStatus INVALID;
        public static final ExtractorStatus PREPARED;
        public static final ExtractorStatus PREPARING;

        static {
            ExtractorStatus extractorStatus = new ExtractorStatus("INVALID", 0);
            INVALID = extractorStatus;
            ExtractorStatus extractorStatus2 = new ExtractorStatus("INITIALIZED", 1);
            INITIALIZED = extractorStatus2;
            ExtractorStatus extractorStatus3 = new ExtractorStatus("PREPARING", 2);
            PREPARING = extractorStatus3;
            ExtractorStatus extractorStatus4 = new ExtractorStatus("PREPARED", 3);
            PREPARED = extractorStatus4;
            ExtractorStatus[] extractorStatusArr = {extractorStatus, extractorStatus2, extractorStatus3, extractorStatus4};
            $VALUES = extractorStatusArr;
            $ENTRIES = AbstractC11664aa.m20951a(extractorStatusArr);
        }

        public static ExtractorStatus valueOf(String str) {
            return (ExtractorStatus) Enum.valueOf(ExtractorStatus.class, str);
        }

        public static ExtractorStatus[] values() {
            return (ExtractorStatus[]) $VALUES.clone();
        }
    }

    public TextExtractionViewModel(TextExtractionViewHelper.Factory textExtractionViewHelperFactory, GestureStateManager gestureStateManager) {
        AbstractC6405j.m14278f(textExtractionViewHelperFactory, "textExtractionViewHelperFactory");
        AbstractC6405j.m14278f(gestureStateManager, "gestureStateManager");
        this.f11883b = textExtractionViewHelperFactory;
        this.f11884c = gestureStateManager;
        Logger.f13199a.getClass();
        this.f11885d = Logger.Companion.m6513b("TextExtractionViewModel");
        this.f11886e = ExtractorStatus.INVALID;
        this.f11895s = "";
        this.f11876L = true;
    }

    /* JADX INFO: renamed from: g */
    public static TextData m5935g(TextExtractionViewModel textExtractionViewModel, ArrayList arrayList, ArrayList intersectedDataList, RectF boundaryRect, ArrayList arrayList2, boolean z9, ArrayList arrayList3, SelectionMethod selectionMethod, int i11) {
        ArrayList arrayListM5928b;
        ArrayList arrayListM5928b2;
        WeakReference weakReference;
        RectOffset rectOffset;
        ArrayList arrayList4;
        ArrayList arrayList5;
        Rect rect;
        Bitmap bitmap;
        Pair pair;
        TextData textDataM6098c;
        C0915p1 c0915p1M6489e;
        boolean z11 = (i11 & 16) != 0 ? false : z9;
        ArrayList<PointF> arrayList6 = (i11 & 64) != 0 ? null : arrayList3;
        SelectionMethod selectionMethod2 = (i11 & 128) != 0 ? null : selectionMethod;
        textExtractionViewModel.getClass();
        AbstractC6405j.m14278f(intersectedDataList, "intersectedDataList");
        AbstractC6405j.m14278f(boundaryRect, "boundaryRect");
        final TextExtractionViewHelper textExtractionViewHelper = textExtractionViewModel.f11878Q;
        if (textExtractionViewHelper == null) {
            AbstractC6405j.m14283k("textExtractionViewHelper");
            throw null;
        }
        final TextExtractionDrawHelperWrapper textExtractionDrawHelperWrapper = textExtractionViewHelper.f11851m;
        WeakReference weakReference2 = textExtractionViewHelper.f11849k;
        LoggerBase loggerBase = textExtractionViewHelper.f11847i;
        TextExtractionViewController textExtractionViewController = textExtractionViewHelper.f11839a;
        textExtractionViewController.f11837a.setBackgroundColor(0);
        TextExtractionView textExtractionView = textExtractionViewController.f11837a;
        ArrayList arrayList7 = textExtractionViewHelper.f11854p;
        Iterator it = arrayList7.iterator();
        while (it.hasNext()) {
            ((Job) it.next()).mo2419e(null);
        }
        loggerBase.mo6511c(AbstractC8471a.m17546g(arrayList7.size(), "cancel ", " previous translate capsule job(s)"), new Object[0]);
        arrayList7.clear();
        Rect rectM6336r = DeviceUtils.m6336r((Context) weakReference2.get());
        AbstractC6405j.m14275c(rectM6336r);
        RectF rectF = new RectF(rectM6336r);
        Rune.f13043a.getClass();
        boolean z12 = Rune.f12998D0;
        if (z12) {
            arrayListM5928b = TextExtractionViewHelper.m5928b(rectM6336r, arrayList);
        } else {
            Rect rect2 = new Rect();
            boundaryRect.roundOut(rect2);
            arrayListM5928b = TextExtractionViewHelper.m5928b(rect2, intersectedDataList);
        }
        if (z12) {
            Rect rect3 = new Rect();
            boundaryRect.roundOut(rect3);
            arrayListM5928b2 = TextExtractionViewHelper.m5928b(rect3, intersectedDataList);
        } else {
            arrayListM5928b2 = TextExtractionViewHelper.m5928b(rectM6336r, intersectedDataList);
        }
        ArrayList arrayList8 = arrayListM5928b2;
        if (arrayList8.isEmpty()) {
            ArrayList arrayList9 = new ArrayList();
            Iterator it2 = intersectedDataList.iterator();
            while (it2.hasNext()) {
                Iterator it3 = it2;
                Object next = it3.next();
                WeakReference weakReference3 = weakReference2;
                if (next instanceof BarcodeEntity) {
                    arrayList9.add(next);
                }
                it2 = it3;
                weakReference2 = weakReference3;
            }
            weakReference = weakReference2;
            if (arrayList9.isEmpty()) {
                loggerBase.mo6509a("there is no text block or barcode in screenshot", new Object[0]);
                return null;
            }
        } else {
            weakReference = weakReference2;
        }
        Rect rectM19436b = AbstractC10177l0.m19436b(boundaryRect);
        Context context = (Context) weakReference.get();
        if (context == null) {
            loggerBase.mo6509a("context is null", new Object[0]);
            rectOffset = new RectOffset();
        } else {
            ScreenBoundaryInfo screenBoundaryInfoM5981a = ScreenBoundaryInfo.Companion.m5981a(ScreenBoundaryInfo.f11993o, context);
            int iM6137b = DimensionUtilsKt.m6137b(30);
            int iM6137b2 = DimensionUtilsKt.m6137b(24);
            RectOffset rectOffset2 = new RectOffset();
            rectOffset2.f11989a = ((float) (rectM19436b.left - iM6137b)) >= screenBoundaryInfoM5981a.m5975e() ? -iM6137b : ((int) screenBoundaryInfoM5981a.m5975e()) - rectM19436b.left;
            rectOffset2.f11991c = ((float) (rectM19436b.right + iM6137b)) <= screenBoundaryInfoM5981a.m5976f() ? iM6137b : ((int) screenBoundaryInfoM5981a.m5976f()) - rectM19436b.right;
            rectOffset2.f11990b = ((float) (rectM19436b.top - iM6137b)) >= screenBoundaryInfoM5981a.m5980j() ? -iM6137b2 : ((int) screenBoundaryInfoM5981a.m5980j()) - rectM19436b.top;
            rectOffset2.f11992d = ((float) (rectM19436b.bottom + iM6137b)) <= screenBoundaryInfoM5981a.m5971a() ? iM6137b2 : ((int) screenBoundaryInfoM5981a.m5971a()) - rectM19436b.bottom;
            rectOffset = rectOffset2;
        }
        Rune.f13043a.getClass();
        Rect rectM5929a = Rune.f12998D0 ? textExtractionViewHelper.m5929a(rectF, rectOffset) : textExtractionViewHelper.m5929a(boundaryRect, rectOffset);
        if (textExtractionViewHelper.f11852n == null) {
            loggerBase.mo6511c("preparedOcrResult is null", new Object[0]);
            textExtractionViewHelper.m5931d(arrayList2);
            return null;
        }
        Bitmap bitmap2 = textExtractionViewHelper.f11853o;
        if (bitmap2 == null) {
            loggerBase.mo6511c("screenshot is null", new Object[0]);
            return null;
        }
        textExtractionView.setVisibility(0);
        textExtractionView.requestFocus();
        RectOffset rectOffset3 = rectOffset;
        loggerBase.mo6511c("setTextExtractionViewParameters :" + rectM5929a + ArcCommonLog.TAG_COMMA + rectM5929a.width() + ArcCommonLog.TAG_COMMA + rectM5929a.height(), new Object[0]);
        final boolean zBooleanValue = ((Boolean) textExtractionViewHelper.f11841c.invoke()).booleanValue();
        int iWidth = rectM5929a.width();
        int iHeight = rectM5929a.height();
        ViewGroup.LayoutParams layoutParams = textExtractionView.getLayoutParams();
        AbstractC6405j.m14276d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.width = iWidth;
        layoutParams2.height = iHeight;
        layoutParams2.leftMargin = rectM5929a.left;
        layoutParams2.topMargin = rectM5929a.top;
        textExtractionView.setLayoutParams(layoutParams2);
        textExtractionView.setCallbackForSelection(new Function1() { // from class: th.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Canvas canvas = (Canvas) obj;
                AbstractC6405j.m14278f(canvas, "canvas");
                boolean z13 = zBooleanValue;
                TextExtractionDrawHelperWrapper textExtractionDrawHelperWrapper2 = textExtractionDrawHelperWrapper;
                Unit unit = Unit.f28134a;
                if (z13) {
                    if (textExtractionDrawHelperWrapper2 == null) {
                        return null;
                    }
                    textExtractionDrawHelperWrapper2.f13442a.ifPresent(new C2962a(27, new C4000d(canvas, 0)));
                    return unit;
                }
                if (textExtractionDrawHelperWrapper2 == null) {
                    return null;
                }
                textExtractionDrawHelperWrapper2.f13442a.ifPresent(new C2962a(28, new C4000d(canvas, 1)));
                return unit;
            }
        });
        if (arrayList6 != null) {
            arrayList4 = new ArrayList(AbstractC7333p.m15774d(arrayList6, 10));
            for (PointF pointF : arrayList6) {
                arrayList4.add(new Point(((int) pointF.x) - rectM5929a.left, ((int) pointF.y) - rectM5929a.top));
            }
        } else {
            arrayList4 = null;
        }
        if (rectM5929a.width() <= 0 || rectM5929a.height() <= 0) {
            loggerBase.mo6511c("abnormal boundary detected", new Object[0]);
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap2, rectM5929a.left, rectM5929a.top, rectM5929a.width(), rectM5929a.height());
        AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
        CropBoundaryRectController cropBoundaryRectController = textExtractionViewHelper.f11843e;
        CropBoundaryHolder cropBoundaryHolder = textExtractionViewHelper.f11844f;
        if (arrayList8.isEmpty()) {
            arrayList5 = arrayList4;
            arrayList8 = arrayList8;
            selectionMethod2 = selectionMethod2;
            textExtractionDrawHelperWrapper = textExtractionDrawHelperWrapper;
            rect = rectM5929a;
            bitmap = bitmapCreateBitmap;
            TextData textData = new TextData(new OcrData(null, C7339v.f30921a, null, null, 13, null), null);
            pair = new Pair(textData, textData);
        } else {
            TextData textDataM5930c = textExtractionViewHelper.m5930c(arrayList8);
            TextData textDataM5930c2 = textExtractionViewHelper.m5930c(arrayListM5928b);
            textExtractionViewHelper.f11842d.mo5933a();
            if (textDataM5930c.getOcrData().getBlockList().isEmpty()) {
                loggerBase.mo6509a("text is empty, ignore to set translate capsule.", new Object[0]);
                arrayList5 = arrayList4;
                c0915p1M6489e = null;
                rect = rectM5929a;
                bitmap = bitmapCreateBitmap;
            } else {
                C6412q c6412q = new C6412q();
                c6412q.f28152a = -1.0f;
                Rune.f13043a.getClass();
                if (Rune.f12998D0) {
                    OcrConverterUtil ocrConverterUtil = OcrConverterUtil.f12445a;
                    int i12 = (int) boundaryRect.left;
                    int i13 = (int) boundaryRect.top;
                    ocrConverterUtil.getClass();
                    textDataM6098c = OcrConverterUtil.m6098c(textDataM5930c, i12, i13);
                } else {
                    OcrConverterUtil ocrConverterUtil2 = OcrConverterUtil.f12445a;
                    int i14 = rectM5929a.left;
                    int i15 = rectM5929a.top;
                    ocrConverterUtil2.getClass();
                    textDataM6098c = OcrConverterUtil.m6098c(textDataM5930c, i14, i15);
                }
                Rect rect4 = rectM5929a;
                bitmap = bitmapCreateBitmap;
                rect = rect4;
                arrayList5 = arrayList4;
                c0915p1M6489e = CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6491c(new TextExtractionViewHelper$updateTranslateCapsule$1(textExtractionViewHelper, textDataM6098c, bitmap, rectOffset3, z11, c6412q, boundaryRect, cropBoundaryRectController, cropBoundaryHolder, null)).m6492d(new TextExtractionViewHelper$updateTranslateCapsule$2(textExtractionViewHelper, null)), null, null, 15);
            }
            if (c0915p1M6489e != null) {
                arrayList7.add(c0915p1M6489e);
            }
            pair = new Pair(textDataM5930c, textDataM5930c2);
        }
        Rune.f13043a.getClass();
        boolean z13 = Rune.f12998D0;
        Object obj = pair.f28131a;
        TextData textData2 = z13 ? (TextData) pair.f28132b : (TextData) obj;
        OcrConverterUtil ocrConverterUtil3 = OcrConverterUtil.f12445a;
        int i16 = rect.left;
        int i17 = rect.top;
        ocrConverterUtil3.getClass();
        TextData textDataM6098c2 = OcrConverterUtil.m6098c(textData2, i16, i17);
        if (selectionMethod2 != SelectionMethod.SELECTION_METHOD_RESIZE_TEXT_HANDLER) {
            ArrayList arrayList10 = new ArrayList(AbstractC7333p.m15774d(arrayList2, 10));
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                arrayList10.add(textExtractionViewHelper.m5932e((BarcodeEntity) it4.next()));
            }
            boolean zIsEmpty = arrayList8.isEmpty();
            if (textExtractionDrawHelperWrapper != null) {
                RectF rectF2 = new RectF(0.0f, 0.0f, rect.width(), rect.height());
                TextExtractionDrawHelperWrapper textExtractionDrawHelperWrapper2 = textExtractionDrawHelperWrapper;
                textExtractionDrawHelperWrapper2.f13442a.ifPresent(new C2962a(17, new C2143c(bitmap, 1)));
                textExtractionDrawHelperWrapper2.f13442a.ifPresent(new C2962a(19, new C0624a0(21, textDataM6098c2)));
                if (!arrayList10.isEmpty()) {
                    ArrayList arrayList11 = new ArrayList(AbstractC7333p.m15774d(arrayList10, 10));
                    Iterator it5 = arrayList10.iterator();
                    while (it5.hasNext()) {
                        Barcode barcode = (Barcode) it5.next();
                        Rect rect5 = new Rect(barcode.getRect().left - rect.left, barcode.getRect().top - rect.top, barcode.getRect().right - rect.left, barcode.getRect().bottom - rect.top);
                        ArrayList arrayList12 = new ArrayList();
                        Point[] poly = barcode.getPoly();
                        int length = poly.length;
                        int i18 = 0;
                        while (i18 < length) {
                            Point point = poly[i18];
                            arrayList12.add(new Point(point.x - rect.left, point.y - rect.top));
                            i18++;
                            it5 = it5;
                            barcode = barcode;
                        }
                        Barcode barcode2 = barcode;
                        arrayList11.add(new Barcode(barcode2.getRawData(), rect5, (Point[]) arrayList12.toArray(new Point[0]), barcode2.getUiResource()));
                        it5 = it5;
                    }
                    textExtractionDrawHelperWrapper2.f13442a.ifPresent(new C2962a(22, new C3999c(1, arrayList11)));
                }
                textExtractionDrawHelperWrapper2.f13442a.ifPresent(new C2962a(24, new C3998b(rectF2, 1)));
                textExtractionDrawHelperWrapper2.f13442a.ifPresent(new C2962a(18, new C3341b0(10)));
                textExtractionDrawHelperWrapper2.f13442a.ifPresent(new C2962a(20, new C3998b(rectF2, 0)));
                textExtractionDrawHelperWrapper2.f13442a.ifPresent(new C2962a(15, new C3341b0(12)));
                TextExtractionDrawHelper textExtractionDrawHelper = (TextExtractionDrawHelper) AbstractC10315y5.m19571a(textExtractionDrawHelperWrapper2.f13442a);
                if (textExtractionDrawHelper != null) {
                    textExtractionDrawHelper.startTextSelectionByButton();
                }
                Rune.f13043a.getClass();
                textExtractionDrawHelperWrapper2.f13442a.ifPresent(new C2962a(16, new C3233d(5, Rune.m6395n())));
                textExtractionDrawHelperWrapper2.f13442a.ifPresent(new C2962a(26, new C0624a0(22, new TextExtractionDrawHelper.OnToolbarMenuClickListener() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewHelper$setTextExtractionDrawHelper$1$1
                    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper.OnToolbarMenuClickListener
                    public final void onExternalAppCalled() {
                        textExtractionViewHelper.f11855q.run();
                    }
                })));
                ArrayList arrayList13 = arrayList5;
                if (arrayList13 != null) {
                    textExtractionDrawHelperWrapper2.f13442a.ifPresent(new C2962a(21, new C3999c(0, arrayList13)));
                } else if (!zIsEmpty) {
                    if (Rune.f12998D0) {
                        textExtractionDrawHelperWrapper2.f13442a.ifPresent(new C2962a(23, new C0257b(2, AbstractC10177l0.m19436b(boundaryRect))));
                    } else {
                        textExtractionDrawHelperWrapper2.f13442a.ifPresent(new C2962a(25, new C3341b0(13)));
                    }
                }
            }
        }
        return (TextData) obj;
    }

    /* JADX INFO: renamed from: f */
    public final void m5936f(ArrayList arrayList, boolean z9) {
        TextExtractionViewHelper textExtractionViewHelper = this.f11878Q;
        if (textExtractionViewHelper == null) {
            AbstractC6405j.m14283k("textExtractionViewHelper");
            throw null;
        }
        if (!textExtractionViewHelper.f11854p.isEmpty()) {
            AbstractC0878d0.m2345C(textExtractionViewHelper.f11845g, null, null, new C2300x2368bfc1(textExtractionViewHelper, arrayList, z9, null), 3);
            return;
        }
        CapsuleController capsuleController = textExtractionViewHelper.f11856r;
        if (capsuleController != null) {
            capsuleController.m5676f(arrayList, z9);
        }
    }

    /* JADX INFO: renamed from: h */
    public final String m5937h() {
        TextExtractionDrawHelperWrapper textExtractionDrawHelperWrapper;
        TextExtractionDrawHelper textExtractionDrawHelper;
        String selectedText;
        TextExtractionViewHelper textExtractionViewHelper = this.f11878Q;
        return (textExtractionViewHelper == null || (textExtractionDrawHelperWrapper = textExtractionViewHelper.f11851m) == null || (textExtractionDrawHelper = (TextExtractionDrawHelper) AbstractC10315y5.m19571a(textExtractionDrawHelperWrapper.f13442a)) == null || (selectedText = textExtractionDrawHelper.getSelectedText()) == null) ? "" : selectedText;
    }

    /* JADX INFO: renamed from: i */
    public final RectF m5938i() {
        TextExtractionViewHelper textExtractionViewHelper = this.f11878Q;
        if (textExtractionViewHelper == null) {
            AbstractC6405j.m14283k("textExtractionViewHelper");
            throw null;
        }
        TextExtractionViewController textExtractionViewController = textExtractionViewHelper.f11839a;
        textExtractionViewController.getClass();
        TextExtractionView textExtractionView = textExtractionViewController.f11837a;
        return new RectF(textExtractionView.getX(), textExtractionView.getY(), textExtractionView.getX() + textExtractionView.getWidth(), textExtractionView.getY() + textExtractionView.getHeight());
    }

    /* JADX INFO: renamed from: j */
    public final RectF m5939j(RectF[] rectArray, RectF boundaryRect) {
        AbstractC6405j.m14278f(rectArray, "rectArray");
        AbstractC6405j.m14278f(boundaryRect, "boundaryRect");
        RectF rectF = new RectF(boundaryRect.left, boundaryRect.top, boundaryRect.right, boundaryRect.bottom);
        if (rectArray.length == 0) {
            return rectF;
        }
        CropBoundaryRectConstants.f11654a.getClass();
        float f11 = CropBoundaryRectConstants.f11655b;
        int i11 = DimensionUtils.f12663a;
        float f12 = f11 * Resources.getSystem().getDisplayMetrics().density;
        for (RectF rectF2 : rectArray) {
            float f13 = rectF2.left - f12;
            if (f13 < 0.0f) {
                f13 = 0.0f;
            }
            float f14 = rectF.left;
            if (f14 <= f13) {
                f13 = f14;
            }
            rectF.left = f13;
            float f15 = rectF2.top - f12;
            float f16 = f15 >= 0.0f ? f15 : 0.0f;
            float f17 = rectF.top;
            if (f17 <= f16) {
                f16 = f17;
            }
            rectF.top = f16;
            float f18 = rectF2.right + f12;
            Bitmap bitmap = this.f11879V1;
            AbstractC6405j.m14275c(bitmap);
            float width = bitmap.getWidth();
            if (f18 > width) {
                f18 = width;
            }
            float f19 = rectF.right;
            if (f19 >= f18) {
                f18 = f19;
            }
            rectF.right = f18;
            float f21 = rectF2.bottom + f12;
            Bitmap bitmap2 = this.f11879V1;
            AbstractC6405j.m14275c(bitmap2);
            float height = bitmap2.getHeight();
            if (f21 > height) {
                f21 = height;
            }
            float f22 = rectF.bottom;
            if (f22 >= f21) {
                f21 = f22;
            }
            rectF.bottom = f21;
        }
        return rectF;
    }

    /* JADX INFO: renamed from: k */
    public final void m5940k() {
        TextExtractionViewHelper textExtractionViewHelper = this.f11878Q;
        if (textExtractionViewHelper != null) {
            textExtractionViewHelper.f11839a.f11837a.setVisibility(4);
        } else {
            AbstractC6405j.m14283k("textExtractionViewHelper");
            throw null;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m5941l(Context context, View rootView, OverlayViewController overlayViewController, CropBoundaryRectController cropBoundaryRectController, CropBoundaryHolder cropBoundaryHolder, C0561s c0561s) {
        Optional optionalEmpty;
        AbstractC6405j.m14278f(rootView, "rootView");
        AbstractC6405j.m14278f(cropBoundaryRectController, "cropBoundaryRectController");
        AbstractC6405j.m14278f(cropBoundaryHolder, "cropBoundaryHolder");
        this.f11887f = context.getApplicationContext();
        TextExtractionWrapper textExtractionWrapper = new TextExtractionWrapper();
        TextExtraction textExtraction = TextExtractionProvider.INSTANCE.with(context).getTextExtraction();
        int i11 = 0;
        if (textExtraction != null) {
            Rune.f13043a.getClass();
            if (Rune.m6388g()) {
                Optional optionalOf = Optional.of(textExtraction);
                AbstractC6405j.m14277e(optionalOf, "of(...)");
                textExtractionWrapper.f17618a = optionalOf;
            } else {
                textExtractionWrapper.f17619b.mo6510b("This module is not supported Text extraction module", new Object[0]);
            }
        }
        this.f11881Y = textExtractionWrapper;
        ImageOverlayHelperWrapper imageOverlayHelperWrapper = new ImageOverlayHelperWrapper();
        TextExtractionWrapper textExtractionWrapper2 = this.f11881Y;
        if (textExtractionWrapper2 == null) {
            AbstractC6405j.m14283k("textExtraction");
            throw null;
        }
        TextExtraction textExtraction2 = (TextExtraction) AbstractC10315y5.m19571a(textExtractionWrapper2.f17618a);
        if (textExtraction2 != null) {
            optionalEmpty = Optional.of(textExtraction2.getImageOverlayHelper(context));
            AbstractC6405j.m14277e(optionalEmpty, "of(...)");
        } else {
            optionalEmpty = Optional.empty();
            AbstractC6405j.m14277e(optionalEmpty, "empty(...)");
        }
        Rune.f13043a.getClass();
        if (Rune.m6388g()) {
            imageOverlayHelperWrapper.f13436a = optionalEmpty;
        } else {
            imageOverlayHelperWrapper.f13437b.mo6510b("This module is not supported Text extraction module", new Object[0]);
        }
        this.f11882Z = imageOverlayHelperWrapper;
        this.f11885d.m6514d("init", new Object[0]);
        this.f11886e = ExtractorStatus.INITIALIZED;
        TextExtractionView textExtractionView = (TextExtractionView) rootView.findViewById(R.id.text_extraction_view);
        AbstractC6405j.m14275c(textExtractionView);
        TextExtractionViewController textExtractionViewController = new TextExtractionViewController(textExtractionView);
        this.f11877M = textExtractionViewController;
        TextExtractionWrapper textExtractionWrapper3 = this.f11881Y;
        if (textExtractionWrapper3 == null) {
            AbstractC6405j.m14283k("textExtraction");
            throw null;
        }
        ImageOverlayHelperWrapper imageOverlayHelperWrapper2 = this.f11882Z;
        if (imageOverlayHelperWrapper2 == null) {
            AbstractC6405j.m14283k("imageOverlayHelper");
            throw null;
        }
        TextExtractionViewHelper textExtractionViewHelperCreate = this.f11883b.create(context, textExtractionViewController, textExtractionWrapper3, imageOverlayHelperWrapper2, new C9795c(this, i11), new TextExtractionViewHelper.TranslationStateCallback() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewModel$initializeTextExtractionViewHelper$2
            @Override // com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewHelper.TranslationStateCallback
            /* JADX INFO: renamed from: a */
            public final void mo5933a() {
                this.f11896a.f11889i2 = false;
            }

            /* JADX WARN: Code duplicated, block: B:16:0x0022  */
            @Override // com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewHelper.TranslationStateCallback
            /* JADX INFO: renamed from: b */
            public final void mo5934b(Bitmap bitmap, boolean z9) {
                boolean z11;
                Bitmap bitmap2;
                TextButtonManager textButtonManager;
                TextExtractionViewModel textExtractionViewModel = this.f11896a;
                if (z9) {
                    z11 = false;
                } else {
                    TextExtractionViewHelper textExtractionViewHelper = textExtractionViewModel.f11878Q;
                    if (textExtractionViewHelper == null) {
                        AbstractC6405j.m14283k("textExtractionViewHelper");
                        throw null;
                    }
                    CapsuleController capsuleController = textExtractionViewHelper.f11856r;
                    if ((capsuleController == null || (textButtonManager = capsuleController.f10776g) == null) ? false : textButtonManager.m5705a()) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                }
                textExtractionViewModel.f11890j2 = z11;
                textExtractionViewModel.m5948s(z9);
                if (!z9 && (bitmap2 = textExtractionViewModel.f11891k2) != null && !bitmap2.isRecycled()) {
                    try {
                        bitmap2.recycle();
                    } catch (Exception e2) {
                        textExtractionViewModel.f11885d.mo6510b(AbstractC10177l0.m19440f(e2, "Exception e : "), new Object[0]);
                    }
                }
                if (bitmap != null) {
                    textExtractionViewModel.f11891k2 = bitmap;
                }
            }
        }, overlayViewController, cropBoundaryRectController, cropBoundaryHolder, c0561s);
        this.f11878Q = textExtractionViewHelperCreate;
        if (textExtractionViewHelperCreate == null) {
            AbstractC6405j.m14283k("textExtractionViewHelper");
            throw null;
        }
        textExtractionViewHelperCreate.f11853o = this.f11879V1;
        boolean z9 = this.f11880X;
        TextExtractionDrawHelperWrapper textExtractionDrawHelperWrapper = textExtractionViewHelperCreate.f11851m;
        if (textExtractionDrawHelperWrapper != null) {
            textExtractionDrawHelperWrapper.f13442a.ifPresent(new C4001e(i11, new C3233d(6, z9)));
        }
        TextData textData = this.f11875H;
        if (textData != null) {
            TextExtractionViewHelper textExtractionViewHelper = this.f11878Q;
            if (textExtractionViewHelper != null) {
                textExtractionViewHelper.f11852n = textData;
            } else {
                AbstractC6405j.m14283k("textExtractionViewHelper");
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final boolean m5942m() {
        return this.f11886e.compareTo(ExtractorStatus.PREPARED) >= 0;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m5943n() {
        return this.f11886e == ExtractorStatus.PREPARING;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m5944o() {
        TextExtractionDrawHelper textExtractionDrawHelper;
        TextExtractionViewHelper textExtractionViewHelper = this.f11878Q;
        if (textExtractionViewHelper != null) {
            if (textExtractionViewHelper == null) {
                AbstractC6405j.m14283k("textExtractionViewHelper");
                throw null;
            }
            TextExtractionDrawHelperWrapper textExtractionDrawHelperWrapper = textExtractionViewHelper.f11851m;
            if ((textExtractionDrawHelperWrapper == null || (textExtractionDrawHelper = (TextExtractionDrawHelper) AbstractC10315y5.m19571a(textExtractionDrawHelperWrapper.f13442a)) == null) ? false : textExtractionDrawHelper.isSelectionHandlePressed()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: p */
    public final void m5945p() {
        TextExtractionDrawHelper textExtractionDrawHelper;
        String selectedText;
        TextExtractionViewHelper textExtractionViewHelper = this.f11878Q;
        if (textExtractionViewHelper == null) {
            AbstractC6405j.m14283k("textExtractionViewHelper");
            throw null;
        }
        textExtractionViewHelper.f11839a.f11837a.removeAllViews();
        TextExtractionDrawHelperWrapper textExtractionDrawHelperWrapper = textExtractionViewHelper.f11851m;
        String str = "";
        if (textExtractionDrawHelperWrapper != null && (textExtractionDrawHelper = (TextExtractionDrawHelper) AbstractC10315y5.m19571a(textExtractionDrawHelperWrapper.f13442a)) != null && (selectedText = textExtractionDrawHelper.getSelectedText()) != null) {
            str = selectedText;
        }
        textExtractionViewHelper.f11850l = str;
        if (textExtractionDrawHelperWrapper != null) {
            textExtractionDrawHelperWrapper.f13442a.ifPresent(new C2962a(18, new C3341b0(10)));
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m5946q() {
        this.f11886e = ExtractorStatus.PREPARED;
    }

    /* JADX INFO: renamed from: r */
    public final void m5947r() {
        this.f11886e = ExtractorStatus.PREPARING;
    }

    /* JADX INFO: renamed from: s */
    public final void m5948s(boolean z9) {
        Context context;
        this.f11889i2 = z9;
        if (z9) {
            Rune.f13043a.getClass();
            if (!((Boolean) Rune.f13082q0.getValue()).booleanValue() || (context = this.f11887f) == null) {
                return;
            }
            InvisibleWatermarkEmbedder.f12438a.getClass();
            if (InvisibleWatermarkEmbedder.f12440c != null || AbstractC6405j.m14274b(InvisibleWatermarkEmbedder.f12441d, Boolean.FALSE)) {
                return;
            }
            Thread thread = new Thread(new RunnableC4741b(context.getApplicationContext(), 0), "InvisibleWatermark");
            thread.setDaemon(true);
            thread.start();
        }
    }
}
