package com.samsung.android.app.smartcapture.aiassist.controller.textextraction;

import ai.C0261d;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.room.C0624a0;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action;
import com.samsung.android.app.sdk.deepsky.barcode.result.ActionUIResource;
import com.samsung.android.app.sdk.deepsky.barcode.result.Barcode;
import com.samsung.android.app.sdk.deepsky.textextraction.TextExtraction;
import com.samsung.android.app.sdk.deepsky.textextraction.result.EntityData;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleController;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryHolder;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryRectController;
import com.samsung.android.app.smartcapture.aiassist.model.RectOffset;
import com.samsung.android.app.smartcapture.aiassist.model.ScreenBoundaryInfo;
import com.samsung.android.app.smartcapture.aiassist.util.OcrConverterUtil;
import com.samsung.android.app.smartcapture.aiassist.util.TextExtractionDragAndDropHelper;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayViewController;
import com.samsung.android.app.smartcapture.aiassist.view.TextExtractionView;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.image.ImageUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.textextraction.ImageOverlayHelperWrapper;
import com.samsung.android.app.smartcapture.baseutil.textextraction.TextExtractionDrawHelperWrapper;
import com.samsung.android.app.smartcapture.solution.model.BarcodeAction;
import com.samsung.android.app.smartcapture.solution.model.BarcodeEntity;
import com.samsung.android.app.smartcapture.solution.model.BarcodeType;
import com.samsung.android.app.smartcapture.solution.model.BarcodeUiResource;
import com.samsung.android.app.smartcapture.solution.model.OnScreenEntity;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import com.samsung.android.app.smartcapture.solution.solutionadapter.text.TextExtractionWrapper;
import com.samsung.android.livetranslation.text.RunnableC2794a;
import com.samsung.android.sdk.scs.p071ai.asr.tasks.C2962a;
import com.samsung.android.vexfwk.sdk.docscan.C3233d;
import com.samsung.android.vexfwk.sdk.imagetagger.C3247b;
import com.sec.spac.core.data.local.p075db.dao.C3341b0;
import dj.C3999c;
import dj.C4001e;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p474u9.AbstractC10177l0;
import p474u9.AbstractC10315y5;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/textextraction/TextExtractionViewHelper;", "", "TranslationStateCallback", "Factory", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TextExtractionViewHelper {

    /* JADX INFO: renamed from: s */
    public static final /* synthetic */ int f11838s = 0;

    /* JADX INFO: renamed from: a */
    public final TextExtractionViewController f11839a;

    /* JADX INFO: renamed from: b */
    public final ImageOverlayHelperWrapper f11840b;

    /* JADX INFO: renamed from: c */
    public final Function0 f11841c;

    /* JADX INFO: renamed from: d */
    public final TranslationStateCallback f11842d;

    /* JADX INFO: renamed from: e */
    public final CropBoundaryRectController f11843e;

    /* JADX INFO: renamed from: f */
    public final CropBoundaryHolder f11844f;

    /* JADX INFO: renamed from: g */
    public final CoroutineScope f11845g;

    /* JADX INFO: renamed from: h */
    public long f11846h;

    /* JADX INFO: renamed from: i */
    public final LoggerBase f11847i;

    /* JADX INFO: renamed from: j */
    public final TextExtractionDragAndDropHelper f11848j;

    /* JADX INFO: renamed from: k */
    public final WeakReference f11849k;

    /* JADX INFO: renamed from: l */
    public String f11850l;

    /* JADX INFO: renamed from: m */
    public final TextExtractionDrawHelperWrapper f11851m;

    /* JADX INFO: renamed from: n */
    public TextData f11852n;

    /* JADX INFO: renamed from: o */
    public Bitmap f11853o;

    /* JADX INFO: renamed from: p */
    public final ArrayList f11854p;

    /* JADX INFO: renamed from: q */
    public Runnable f11855q;

    /* JADX INFO: renamed from: r */
    public CapsuleController f11856r;

    @Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/textextraction/TextExtractionViewHelper$Companion;", "", "<init>", "()V", "TAG", "", "EXTRA_SCOPE", "", "HANDLER_HORIZONTAL_OFFSET", "HANDLER_VERTICAL_OFFSET", "DEBUG_OCR_STRING_RESULT", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bg\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/textextraction/TextExtractionViewHelper$Factory;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public interface Factory {
        TextExtractionViewHelper create(Context context, TextExtractionViewController textExtractionViewController, TextExtractionWrapper textExtractionWrapper, ImageOverlayHelperWrapper imageOverlayHelperWrapper, Function0 function0, TranslationStateCallback translationStateCallback, OverlayViewController overlayViewController, CropBoundaryRectController cropBoundaryRectController, CropBoundaryHolder cropBoundaryHolder, CoroutineScope coroutineScope);
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/textextraction/TextExtractionViewHelper$TranslationStateCallback;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public interface TranslationStateCallback {
        /* JADX INFO: renamed from: a */
        void mo5933a();

        /* JADX INFO: renamed from: b */
        void mo5934b(Bitmap bitmap, boolean z9);
    }

    static {
        new Companion(0);
    }

    public TextExtractionViewHelper(Context context, TextExtractionViewController textExtractionViewController, TextExtractionWrapper textExtraction, ImageOverlayHelperWrapper imageOverlayHelper, Function0 isTextSelectionModeProvider, TranslationStateCallback translationStateCallback, OverlayViewController overlayViewController, CropBoundaryRectController cropBoundaryRectController, CropBoundaryHolder cropBoundaryHolder, CoroutineScope coroutineScope) {
        Resources resources;
        Optional optionalEmpty;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(textExtractionViewController, "textExtractionViewController");
        TextExtractionView textExtractionView = textExtractionViewController.f11837a;
        AbstractC6405j.m14278f(textExtraction, "textExtraction");
        AbstractC6405j.m14278f(imageOverlayHelper, "imageOverlayHelper");
        AbstractC6405j.m14278f(isTextSelectionModeProvider, "isTextSelectionModeProvider");
        AbstractC6405j.m14278f(translationStateCallback, "translationStateCallback");
        AbstractC6405j.m14278f(cropBoundaryRectController, "cropBoundaryRectController");
        AbstractC6405j.m14278f(cropBoundaryHolder, "cropBoundaryHolder");
        AbstractC6405j.m14278f(coroutineScope, "coroutineScope");
        this.f11839a = textExtractionViewController;
        this.f11840b = imageOverlayHelper;
        this.f11841c = isTextSelectionModeProvider;
        this.f11842d = translationStateCallback;
        this.f11843e = cropBoundaryRectController;
        this.f11844f = cropBoundaryHolder;
        this.f11845g = coroutineScope;
        Logger.f13199a.getClass();
        this.f11847i = Logger.Companion.m6513b("TextExtractionViewHelper");
        WeakReference weakReference = new WeakReference(context);
        this.f11849k = weakReference;
        new WeakReference(overlayViewController);
        this.f11850l = "";
        this.f11854p = new ArrayList();
        this.f11855q = new RunnableC2794a(10);
        TextExtractionDrawHelperWrapper textExtractionDrawHelperWrapper = new TextExtractionDrawHelperWrapper();
        Context context2 = (Context) weakReference.get();
        if (context2 != null) {
            TextExtraction textExtraction2 = (TextExtraction) AbstractC10315y5.m19571a(textExtraction.f17618a);
            if (textExtraction2 != null) {
                optionalEmpty = Optional.of(textExtraction2.getTextExtractionDrawHelper(context2));
                AbstractC6405j.m14277e(optionalEmpty, "of(...)");
            } else {
                optionalEmpty = Optional.empty();
                AbstractC6405j.m14277e(optionalEmpty, "empty(...)");
            }
            Rune.f13043a.getClass();
            if (Rune.m6388g()) {
                textExtractionDrawHelperWrapper.f13442a = optionalEmpty;
            } else {
                textExtractionDrawHelperWrapper.f13443b.mo6510b("This module is not supported Text extraction module", new Object[0]);
            }
        }
        textExtractionDrawHelperWrapper.f13442a.ifPresent(new C4001e(5, new C0624a0(25, textExtractionView)));
        int i11 = 4;
        textExtractionDrawHelperWrapper.f13442a.ifPresent(new C4001e(i11, new C3341b0(15)));
        Rune.f13043a.getClass();
        textExtractionDrawHelperWrapper.f13442a.ifPresent(new C2962a(14, new C3233d(4, Rune.f12998D0)));
        Context context3 = (Context) weakReference.get();
        if (context3 != null && (resources = context3.getResources()) != null) {
            textExtractionDrawHelperWrapper.f13442a.ifPresent(new C2962a(29, new C3247b(resources.getColor(R.color.ai_select_text_selection_area_color), i11)));
        }
        int i12 = 13;
        textExtractionDrawHelperWrapper.f13442a.ifPresent(new C4001e(6, new C0261d(i12, new int[]{-9118977, -2572801, -16176}, new float[]{0.0f, 0.7f, 1.0f})));
        textExtractionDrawHelperWrapper.f13442a.ifPresent(new C2962a(i12, new C3341b0(11)));
        this.f11851m = textExtractionDrawHelperWrapper;
        this.f11848j = new TextExtractionDragAndDropHelper(context, textExtractionView);
    }

    /* JADX INFO: renamed from: b */
    public static ArrayList m5928b(Rect rect, ArrayList intersectedDataList) {
        AbstractC6405j.m14278f(intersectedDataList, "intersectedDataList");
        ArrayList arrayList = new ArrayList();
        for (Object obj : intersectedDataList) {
            if (((OnScreenEntity) obj) instanceof TextEntity) {
                arrayList.add(obj);
            }
        }
        ArrayList<OnScreenEntity> arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            Rect f16738a = ((OnScreenEntity) obj2).getF16738a();
            rect.intersects(f16738a.left, f16738a.top, f16738a.right, f16738a.bottom);
            arrayList2.add(obj2);
        }
        ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(arrayList2, 10));
        for (OnScreenEntity onScreenEntity : arrayList2) {
            AbstractC6405j.m14276d(onScreenEntity, "null cannot be cast to non-null type com.samsung.android.app.smartcapture.solution.model.TextEntity");
            arrayList3.add(((TextEntity) onScreenEntity).f16756c);
        }
        return arrayList3;
    }

    /* JADX INFO: renamed from: a */
    public final Rect m5929a(RectF rectF, RectOffset rectOffset) {
        Rect rectM19436b = AbstractC10177l0.m19436b(rectF);
        Rect rect = new Rect(rectM19436b.left + rectOffset.f11989a, rectM19436b.top + rectOffset.f11990b, rectM19436b.right + rectOffset.f11991c, rectM19436b.bottom + rectOffset.f11992d);
        rect.sort();
        Bitmap bitmap = this.f11853o;
        LoggerBase loggerBase = this.f11847i;
        if (bitmap == null) {
            loggerBase.mo6511c("screenshot is null", new Object[0]);
            return rect;
        }
        int i11 = rect.left;
        if (i11 >= 0 && rect.top >= 0 && rect.width() + i11 <= bitmap.getWidth()) {
            if (rect.height() + rect.top <= bitmap.getHeight()) {
                return rect;
            }
        }
        loggerBase.mo6509a("checkSelectedTextInformation : Invalid rect size : " + rect + ArcCommonLog.TAG_COMMA + bitmap.getWidth() + ArcCommonLog.TAG_COMMA + bitmap.getHeight(), new Object[0]);
        Rect rect2 = new Rect(AbstractC10177l0.m19436b(rectF));
        rect2.sort();
        int i12 = rect2.left;
        if (i12 < 0) {
            i12 = 0;
        }
        rect2.left = i12;
        int i13 = rect2.top;
        if (i13 < 0) {
            i13 = 0;
        }
        rect2.top = i13;
        int i14 = rect2.right;
        int width = bitmap.getWidth();
        if (i14 > width) {
            i14 = width;
        }
        rect2.right = i14;
        int i15 = rect2.bottom;
        int height = bitmap.getHeight();
        if (i15 > height) {
            i15 = height;
        }
        rect2.bottom = i15;
        loggerBase.mo6509a("checkSelectedTextInformation : modify rect size : " + rect2 + ArcCommonLog.TAG_COMMA + bitmap.getWidth() + ArcCommonLog.TAG_COMMA + bitmap.getHeight(), new Object[0]);
        return rect2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v7, types: [mu.v] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.util.ArrayList] */
    /* JADX INFO: renamed from: c */
    public final TextData m5930c(ArrayList arrayList) {
        Integer numValueOf;
        ?? arrayList2;
        String string;
        EntityData entityData;
        List<EntityData.EntityInfo> entityList;
        LoggerBase loggerBase = this.f11847i;
        loggerBase.mo6509a("getOcrResultsFromSelectRect calls", new Object[0]);
        Rect rect = new Rect(EnumC1814f0.EDITION_MAX_VALUE, EnumC1814f0.EDITION_MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        Iterator it = arrayList.iterator();
        while (true) {
            numValueOf = null;
            Point pointM5977g = null;
            numValueOf = null;
            if (!it.hasNext()) {
                break;
            }
            OcrData.BlockInfo blockInfo = (OcrData.BlockInfo) it.next();
            ScreenBoundaryInfo.f11993o.getClass();
            ScreenBoundaryInfo screenBoundaryInfo = ScreenBoundaryInfo.f11996r;
            if (screenBoundaryInfo != null) {
                pointM5977g = screenBoundaryInfo.m5977g();
            }
            Rect rectM6468e = ImageUtils.m6468e(pointM5977g, blockInfo.getPoly());
            rect.left = Math.min(rect.left, rectM6468e.left - 1);
            rect.top = Math.min(rect.top, rectM6468e.top - 1);
            rect.right = Math.max(rect.right, rectM6468e.right + 1);
            rect.bottom = Math.max(rect.bottom, rectM6468e.bottom + 1);
        }
        TextData textData = this.f11852n;
        if (textData == null || (entityData = textData.getEntityData()) == null || (entityList = entityData.getEntityList()) == null) {
            arrayList2 = 0;
        } else {
            arrayList2 = new ArrayList();
            for (Object obj : entityList) {
                List<Rect> rectList = ((EntityData.EntityInfo) obj).getRectList();
                if (rectList == null || !rectList.isEmpty()) {
                    Iterator it2 = rectList.iterator();
                    do {
                        if (it2.hasNext()) {
                        }
                    } while (rect.contains((Rect) it2.next()));
                }
                arrayList2.add(obj);
            }
        }
        if (arrayList2 == 0) {
            arrayList2 = C7339v.f30921a;
        }
        OcrConverterUtil.f12445a.getClass();
        TextData textData2 = new TextData(new OcrData(null, arrayList, null, null, 13, null), arrayList2.isEmpty() ? null : new EntityData(arrayList2, null, 2, null));
        int size = textData2.getOcrData().getBlockList().size();
        OcrData.BlockInfo blockInfo2 = (OcrData.BlockInfo) AbstractC7332o.m15722J(textData2.getOcrData().getBlockList());
        if (blockInfo2 != null && (string = blockInfo2.toString()) != null) {
            numValueOf = Integer.valueOf(string.length());
        }
        loggerBase.mo6511c("single text select invalidate, newOcr = " + size + " , " + numValueOf, new Object[0]);
        return textData2;
    }

    /* JADX INFO: renamed from: d */
    public final void m5931d(ArrayList arrayList) {
        TextExtractionDrawHelperWrapper textExtractionDrawHelperWrapper = this.f11851m;
        if (textExtractionDrawHelperWrapper != null) {
            ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(m5932e((BarcodeEntity) it.next()));
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList3.add(m5932e((BarcodeEntity) it2.next()));
            }
            textExtractionDrawHelperWrapper.f13442a.ifPresent(new C2962a(22, new C3999c(1, arrayList3)));
        }
    }

    /* JADX INFO: renamed from: e */
    public final Barcode m5932e(BarcodeEntity barcodeEntity) {
        final Context context = (Context) this.f11849k.get();
        if (context == null) {
            return new Barcode(null, null, null, null, 15, null);
        }
        List list = barcodeEntity.f16649c;
        BarcodeUiResource barcodeUiResource = barcodeEntity.f16654h;
        Point[] pointArr = (Point[]) list.toArray(new Point[0]);
        BarcodeType barcodeType = barcodeEntity.f16651e;
        String strM19442h = barcodeType == BarcodeType.UNKNOWN ? barcodeEntity.f16650d : AbstractC10177l0.m19442h(barcodeType.getType(), ":", barcodeEntity.f16650d);
        Rect rect = barcodeEntity.f16647a;
        List<BarcodeAction> list2 = barcodeUiResource.f16655a;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list2, 10));
        for (final BarcodeAction barcodeAction : list2) {
            arrayList.add(new Action(context, barcodeAction) { // from class: com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewHelper$toDeepSkyBarcode$1$1

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ Context f11862a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ BarcodeAction f11863b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context);
                    this.f11862a = context;
                    this.f11863b = barcodeAction;
                }

                @Override // com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action
                public final boolean execute() {
                    return ((Boolean) this.f11863b.f16642a.invoke(this.f11862a)).booleanValue();
                }

                @Override // com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action
                public final String getActionId() {
                    return this.f11863b.f16644c;
                }

                @Override // com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action
                public final Intent getIntent() {
                    return this.f11863b.f16643b;
                }

                @Override // com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action
                public final String getTag() {
                    return this.f11863b.f16645d;
                }

                @Override // com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action
                public final int getTitleId() {
                    return this.f11863b.f16646e;
                }

                @Override // com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action
                public final boolean execute(Context context2) {
                    AbstractC6405j.m14278f(context2, "context");
                    return ((Boolean) this.f11863b.f16642a.invoke(context2)).booleanValue();
                }
            });
        }
        return new Barcode(strM19442h, rect, pointArr, new ActionUIResource(barcodeUiResource.f16656b, barcodeUiResource.f16657c, barcodeUiResource.f16658d, arrayList, null, 16, null));
    }
}
