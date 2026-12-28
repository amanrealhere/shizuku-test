package com.samsung.android.app.smartcapture.aiassist.controller;

import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import androidx.lifecycle.AbstractC0568v0;
import androidx.lifecycle.C0561s;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleController;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleUiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.TextButtonManager;
import com.samsung.android.app.smartcapture.aiassist.controller.gesture.GestureState;
import com.samsung.android.app.smartcapture.aiassist.controller.gesture.GestureStateManager;
import com.samsung.android.app.smartcapture.aiassist.controller.selection.SelectionHandler;
import com.samsung.android.app.smartcapture.aiassist.controller.selection.SelectionUtils;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryHolder;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryRectController;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryRectUtils;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropHandlerViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.selectiontype.SelectionMethod;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewHelper;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewModel;
import com.samsung.android.app.smartcapture.aiassist.logging.AiCraftLoggingManager;
import com.samsung.android.app.smartcapture.aiassist.logging.SALoggingHelper;
import com.samsung.android.app.smartcapture.aiassist.model.ScreenBoundaryInfo;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.CapsuleAction;
import com.samsung.android.app.smartcapture.aiassist.model.datacollector.DataCollector;
import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.SelectedDataType;
import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.SelectedDataTypeUtils;
import com.samsung.android.app.smartcapture.aiassist.util.AiSelectUtils;
import com.samsung.android.app.smartcapture.aiassist.util.OcrConverterUtil;
import com.samsung.android.app.smartcapture.aiassist.util.RectSelectionUtils;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayViewController;
import com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics.UserInteractionIAManager;
import com.samsung.android.app.smartcapture.baseutil.feature.FeatureUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.image.ImageUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.model.BarcodeEntity;
import com.samsung.android.app.smartcapture.solution.model.Classification;
import com.samsung.android.app.smartcapture.solution.model.ClippedImageEntity;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import com.samsung.android.app.smartcapture.solution.model.NamedTextEntity;
import com.samsung.android.app.smartcapture.solution.model.ObjectEntity;
import com.samsung.android.app.smartcapture.solution.model.OnScreenEntity;
import com.samsung.android.app.smartcapture.solution.model.TableEntity;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import cy.C3583d;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0915p1;
import p203hy.AbstractC5528m;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p434ry.C9275a1;
import p474u9.AbstractC10177l0;
import p526wg.C11449a;
import p526wg.C11450b;
import p552xg.C12029f;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/TextButtonToggleController;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TextButtonToggleController {

    /* JADX INFO: renamed from: a */
    public final SelectionHandler f10680a;

    /* JADX INFO: renamed from: b */
    public final GestureStateManager f10681b;

    /* JADX INFO: renamed from: c */
    public final TextButtonManager f10682c;

    /* JADX INFO: renamed from: d */
    public final DataCollector f10683d;

    /* JADX INFO: renamed from: e */
    public final LazyTextExtractionController f10684e;

    /* JADX INFO: renamed from: f */
    public final LoggerBase f10685f;

    /* JADX INFO: renamed from: g */
    public CropBoundaryHolder f10686g;

    /* JADX INFO: renamed from: h */
    public TextExtractionViewModel f10687h;

    /* JADX INFO: renamed from: i */
    public CropHandlerViewModel f10688i;

    /* JADX INFO: renamed from: j */
    public CapsuleUiViewModel f10689j;

    /* JADX INFO: renamed from: k */
    public CropBoundaryRectController f10690k;

    /* JADX INFO: renamed from: l */
    public AiCraftLoggingManager f10691l;

    /* JADX INFO: renamed from: m */
    public C11449a f10692m;

    /* JADX INFO: renamed from: n */
    public C11449a f10693n;

    /* JADX INFO: renamed from: o */
    public C11450b f10694o;

    public TextButtonToggleController(SelectionHandler selectionHandler, GestureStateManager gestureStateManager, TextButtonManager textButtonManager, DataCollector dataCollector, LazyTextExtractionController lazyTextExtractionController) {
        AbstractC6405j.m14278f(selectionHandler, "selectionHandler");
        AbstractC6405j.m14278f(gestureStateManager, "gestureStateManager");
        AbstractC6405j.m14278f(textButtonManager, "textButtonManager");
        AbstractC6405j.m14278f(dataCollector, "dataCollector");
        AbstractC6405j.m14278f(lazyTextExtractionController, "lazyTextExtractionController");
        this.f10680a = selectionHandler;
        this.f10681b = gestureStateManager;
        this.f10682c = textButtonManager;
        this.f10683d = dataCollector;
        this.f10684e = lazyTextExtractionController;
        Logger.f13199a.getClass();
        this.f10685f = Logger.Companion.m6513b("TextButtonToggleController");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v7, types: [com.samsung.android.app.sdk.deepsky.textextraction.result.EntityData, kotlin.jvm.internal.DefaultConstructorMarker] */
    /* JADX INFO: renamed from: a */
    public final void m5649a(MotionEvent event, RectF rectF) throws Throwable {
        ArrayList<OnScreenEntity> arrayList;
        Throwable th2;
        LongPressSelectionResult longPressSelectionResult;
        Throwable th3;
        ArrayList arrayList2;
        ArrayList arrayList3;
        TextData textDataM5935g;
        LongPressSelectionResult longPressSelectionResult2;
        ClippedImageEntity clippedImageEntity;
        Rect rect;
        SelectionUtils.f11646a.getClass();
        if (FeatureUtils.m6378b()) {
            AiSelectUtils.m6070a(new Rect(0, 0, 0, 0));
        }
        C11449a c11449a = this.f10693n;
        Throwable th4 = null;
        if (c11449a == null) {
            AbstractC6405j.m14283k("isOverlayControllerAvailable");
            throw null;
        }
        if (((Boolean) c11449a.invoke()).booleanValue()) {
            SelectionHandler selectionHandler = this.f10680a;
            CropBoundaryHolder cropBoundaryHolder = selectionHandler.f11614b;
            AbstractC6405j.m14278f(event, "event");
            RectF rectF2 = new RectF(event.getX(), event.getY(), event.getX(), event.getY());
            if (selectionHandler.f11632t == 3) {
                TextExtractionViewModel textExtractionViewModel = selectionHandler.f11618f;
                if (textExtractionViewModel == null) {
                    AbstractC6405j.m14283k("textExtractionViewModel");
                    throw null;
                }
                textExtractionViewModel.m5945p();
                OverlayViewController overlayViewController = selectionHandler.f11621i;
                if (overlayViewController != null) {
                    overlayViewController.f12735a.invalidate();
                }
                CropHandlerViewModel cropHandlerViewModel = selectionHandler.f11628p;
                if (cropHandlerViewModel != null) {
                    cropHandlerViewModel.m5907f();
                }
                OverlayViewController overlayViewController2 = selectionHandler.f11621i;
                if (overlayViewController2 != null) {
                    overlayViewController2.m6150g();
                }
                ArrayList arrayList4 = new ArrayList();
                DataCollector dataCollector = selectionHandler.f11627o;
                if (dataCollector != null) {
                    Rect rect2 = new Rect();
                    rectF2.roundOut(rect2);
                    ArrayList arrayListM5990b = dataCollector.m5990b(rect2);
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj : arrayListM5990b) {
                        if (obj instanceof ClippedImageEntity) {
                            arrayList5.add(obj);
                        }
                    }
                    clippedImageEntity = (ClippedImageEntity) AbstractC7332o.m15722J(arrayList5);
                } else {
                    clippedImageEntity = null;
                }
                if (clippedImageEntity != null) {
                    arrayList4.add(clippedImageEntity);
                }
                longPressSelectionResult2 = new LongPressSelectionResult((clippedImageEntity == null || (rect = clippedImageEntity.f16664a) == null) ? cropBoundaryHolder.f11653b : new RectF(rect), cropBoundaryHolder.f11652a, arrayList4, 24);
                th2 = null;
            } else {
                RectF rectF3 = cropBoundaryHolder.f11653b;
                RectF rectFM5939j = cropBoundaryHolder.f11652a;
                if (rectF3.contains(rectF2) || rectF != null) {
                    DataCollector dataCollector2 = selectionHandler.f11627o;
                    if (dataCollector2 != null) {
                        Rect rect3 = new Rect();
                        rectF3.roundOut(rect3);
                        ArrayList arrayListM5991c = dataCollector2.m5991c(rect3);
                        arrayList = new ArrayList();
                        AbstractC7332o.m15757s0(arrayListM5991c, arrayList);
                    } else {
                        arrayList = new ArrayList();
                    }
                    ArrayList arrayList6 = new ArrayList();
                    Rect rectM19436b = AbstractC10177l0.m19436b(rectF3);
                    ArrayList arrayList7 = new ArrayList();
                    for (OnScreenEntity onScreenEntity : arrayList) {
                        if (onScreenEntity instanceof TextEntity) {
                            TextEntity textEntity = (TextEntity) onScreenEntity;
                            ArrayList arrayList8 = new ArrayList();
                            th3 = th4;
                            OcrData.BlockInfo blockInfo = textEntity.f16756c;
                            ScreenBoundaryInfo screenBoundaryInfo = selectionHandler.f11622j;
                            arrayList2 = arrayList;
                            if (rectM19436b.contains(ImageUtils.m6468e(screenBoundaryInfo != null ? screenBoundaryInfo.m5977g() : th3, blockInfo.getPoly()))) {
                                arrayList8.add(blockInfo);
                            } else {
                                OcrConverterUtil.f12445a.getClass();
                                OcrConverterUtil.m6096a(blockInfo, rectM19436b, arrayList8);
                            }
                            if (!arrayList8.isEmpty()) {
                                arrayList7.add(new TextEntity(textEntity.f16755b, (OcrData.BlockInfo) AbstractC7332o.m15720H(arrayList8)));
                            }
                        } else {
                            th3 = th4;
                            arrayList2 = arrayList;
                        }
                        arrayList = arrayList2;
                        th4 = th3;
                    }
                    th2 = th4;
                    ArrayList arrayList9 = arrayList;
                    arrayList6.addAll(arrayList7);
                    ArrayList arrayList10 = new ArrayList();
                    for (Object obj2 : arrayList9) {
                        OnScreenEntity onScreenEntity2 = (OnScreenEntity) obj2;
                        if (!Rune.f13016M0 || !(onScreenEntity2 instanceof MultimodalEntity) || ((MultimodalEntity) onScreenEntity2).f16688c != Classification.MEDIA) {
                            Rune.f13043a.getClass();
                            if (!Rune.m6392k() || !(onScreenEntity2 instanceof NamedTextEntity) || !AbstractC6405j.m14274b(((NamedTextEntity) onScreenEntity2).f16697c.getType(), "instagram_id")) {
                            }
                        }
                        arrayList10.add(obj2);
                    }
                    arrayList6.addAll(arrayList10);
                    Rune.f13043a.getClass();
                    if (((Boolean) Rune.f13051c1.getValue()).booleanValue()) {
                        ArrayList arrayList11 = new ArrayList();
                        for (Object obj3 : arrayList9) {
                            if (obj3 instanceof TableEntity) {
                                arrayList11.add(obj3);
                            }
                        }
                        arrayList6.addAll(arrayList11);
                    }
                    longPressSelectionResult = new LongPressSelectionResult(rectF3, rectFM5939j, arrayList6, 16);
                } else {
                    ArrayList arrayList12 = new ArrayList();
                    DataCollector dataCollector3 = selectionHandler.f11627o;
                    if (dataCollector3 != null) {
                        Rect rect4 = new Rect();
                        rectF2.roundOut(rect4);
                        for (OnScreenEntity onScreenEntity3 : dataCollector3.m5991c(rect4)) {
                            TextEntity textEntity2 = onScreenEntity3 instanceof TextEntity ? (TextEntity) onScreenEntity3 : null;
                            if (textEntity2 != null) {
                                Rect rect5 = textEntity2.f16754a;
                                arrayList12.add(new TextEntity(textEntity2.f16755b, textEntity2.f16756c));
                                rectF3.set(rect5);
                                Rune.f13043a.getClass();
                                if (Rune.f12994B0) {
                                    TextExtractionViewModel textExtractionViewModel2 = selectionHandler.f11618f;
                                    if (textExtractionViewModel2 == null) {
                                        AbstractC6405j.m14283k("textExtractionViewModel");
                                        throw null;
                                    }
                                    rectFM5939j = textExtractionViewModel2.m5939j((RectF[]) AbstractC7333p.m15782l(new RectF(rect5)).toArray(new RectF[0]), rectF3);
                                } else {
                                    continue;
                                }
                            }
                        }
                    }
                    longPressSelectionResult = new LongPressSelectionResult(rectF3, rectFM5939j, arrayList12, 24);
                    th2 = null;
                }
                TextExtractionViewModel textExtractionViewModel3 = selectionHandler.f11618f;
                if (textExtractionViewModel3 == null) {
                    AbstractC6405j.m14283k("textExtractionViewModel");
                    throw th2;
                }
                ScreenBoundaryInfo screenBoundaryInfo2 = selectionHandler.f11622j;
                AbstractC6405j.m14275c(screenBoundaryInfo2);
                DataCollector dataCollector4 = selectionHandler.f11627o;
                AbstractC6405j.m14275c(dataCollector4);
                ArrayList dataList = dataCollector4.f12079a;
                ArrayList convertedDataList = longPressSelectionResult.f10509c;
                AbstractC6405j.m14278f(convertedDataList, "convertedDataList");
                RectF validRect = longPressSelectionResult.f10507a;
                AbstractC6405j.m14278f(validRect, "validRect");
                AbstractC6405j.m14278f(dataList, "dataList");
                CropBoundaryRectUtils.f11660a.getClass();
                RectF rectFM5893b = CropBoundaryRectUtils.m5893b(validRect, screenBoundaryInfo2);
                Rune.f13043a.getClass();
                if (Rune.f12998D0) {
                    ArrayList arrayList13 = new ArrayList();
                    for (Object obj4 : dataList) {
                        if (obj4 instanceof TextEntity) {
                            arrayList13.add(obj4);
                        }
                    }
                    ArrayList arrayList14 = new ArrayList();
                    AbstractC7332o.m15757s0(arrayList13, arrayList14);
                    ArrayList arrayList15 = new ArrayList();
                    for (Object obj5 : dataList) {
                        if (obj5 instanceof BarcodeEntity) {
                            arrayList15.add(obj5);
                        }
                    }
                    arrayList3 = convertedDataList;
                    textDataM5935g = TextExtractionViewModel.m5935g(textExtractionViewModel3, arrayList14, arrayList3, rectFM5893b, arrayList15, false, null, SelectionMethod.SELECTION_METHOD_TAP, 112);
                } else {
                    arrayList3 = convertedDataList;
                    ArrayList arrayList16 = new ArrayList();
                    ArrayList arrayList17 = new ArrayList();
                    for (Object obj6 : dataList) {
                        if (obj6 instanceof BarcodeEntity) {
                            arrayList17.add(obj6);
                        }
                    }
                    textDataM5935g = TextExtractionViewModel.m5935g(textExtractionViewModel3, arrayList16, arrayList3, rectFM5893b, arrayList17, false, null, SelectionMethod.SELECTION_METHOD_TAP_OBJECT, 112);
                }
                TextData textData = textDataM5935g;
                RectF drawingRect = longPressSelectionResult.f10508b;
                AbstractC6405j.m14278f(drawingRect, "drawingRect");
                longPressSelectionResult2 = new LongPressSelectionResult(validRect, drawingRect, arrayList3, longPressSelectionResult.f10510d, textData);
            }
            int i11 = selectionHandler.f11632t;
            RectF rectF4 = longPressSelectionResult2.f10508b;
            RectF validRect2 = longPressSelectionResult2.f10507a;
            if (i11 == 4) {
                CropBoundaryRectController cropBoundaryRectController = this.f10690k;
                if (cropBoundaryRectController == null) {
                    AbstractC6405j.m14283k("cropBoundaryRectController");
                    throw th2;
                }
                cropBoundaryRectController.m5891b(validRect2, rectF4, true);
            }
            CapsuleUiViewModel capsuleUiViewModel = this.f10689j;
            if (capsuleUiViewModel == null) {
                AbstractC6405j.m14283k("capsuleUiViewModel");
                throw th2;
            }
            C11449a c11449a2 = this.f10692m;
            if (c11449a2 == null) {
                AbstractC6405j.m14283k("isFastSelectionEnabledProvider");
                throw th2;
            }
            boolean zBooleanValue = ((Boolean) c11449a2.invoke()).booleanValue();
            ArrayList convertedDataList2 = longPressSelectionResult2.f10509c;
            AbstractC6405j.m14278f(convertedDataList2, "convertedDataList");
            AbstractC6405j.m14278f(validRect2, "validRect");
            SelectedDataTypeUtils selectedDataTypeUtils = SelectedDataTypeUtils.f12085a;
            int i12 = selectionHandler.f11632t;
            selectedDataTypeUtils.getClass();
            SelectedDataType selectedDataTypeM5999a = SelectedDataTypeUtils.m5999a(convertedDataList2, validRect2, i12, false);
            CropBoundaryHolder cropBoundaryHolder2 = capsuleUiViewModel.f10816M;
            if (cropBoundaryHolder2 == null) {
                AbstractC6405j.m14283k("cropBoundaryHolder");
                throw th2;
            }
            RectF rectF5 = cropBoundaryHolder2.f11652a;
            SelectedDataType selectedDataType = selectionHandler.f11632t == 4 ? SelectedDataType.TEXT_ONLY : SelectedDataType.TEXT_IMAGE;
            TextData textData2 = longPressSelectionResult2.f10511e;
            capsuleUiViewModel.m5695m(rectF5, selectedDataType, textData2);
            if (selectedDataTypeM5999a == SelectedDataType.TEXT_ONLY) {
                Bitmap bitmap = capsuleUiViewModel.f10814H;
                if (bitmap == null) {
                    AbstractC6405j.m14283k("screenshot");
                    throw th2;
                }
                TextExtractionViewModel textExtractionViewModelM5692j = capsuleUiViewModel.m5692j();
                if (textData2 == null) {
                    ?? r13 = th2;
                    textData2 = new TextData(new OcrData(null, C7339v.f30921a, null, null, 13, null), r13, 2, r13);
                }
                capsuleUiViewModel.m5699r(bitmap, longPressSelectionResult2.f10507a, textExtractionViewModelM5692j, textData2, longPressSelectionResult2.f10509c, new C12029f(capsuleUiViewModel, 1));
            }
            TextExtractionViewHelper textExtractionViewHelper = capsuleUiViewModel.m5692j().f11878Q;
            if (textExtractionViewHelper == null) {
                AbstractC6405j.m14283k("textExtractionViewHelper");
                throw null;
            }
            CapsuleUiViewModel.m5687f(capsuleUiViewModel, zBooleanValue, longPressSelectionResult2.f10509c, longPressSelectionResult2.f10507a, longPressSelectionResult2.f10511e, selectedDataTypeM5999a, textExtractionViewHelper.f11846h, 192);
            if (selectionHandler.f11632t == 4 && longPressSelectionResult2.f10510d) {
                C11450b c11450b = this.f10694o;
                if (c11450b == null) {
                    AbstractC6405j.m14283k("onRedrawLongPressBoundary");
                    throw null;
                }
                c11450b.invoke(rectF4);
            }
            AiCraftLoggingManager aiCraftLoggingManager = this.f10691l;
            if (aiCraftLoggingManager == null) {
                AbstractC6405j.m14283k("aiCraftLoggingManager");
                throw null;
            }
            Rect rect6 = new Rect();
            validRect2.roundOut(rect6);
            aiCraftLoggingManager.m5958b(rect6);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m5650b(boolean z9) throws Throwable {
        boolean z11;
        SelectedDataType selectedDataType;
        boolean z12 = false;
        this.f10685f.mo6511c("TextButton toggle off", new Object[0]);
        SALoggingHelper sALoggingHelper = SALoggingHelper.f11980a;
        CapsuleAction capsuleAction = CapsuleAction.EXTRACT_TEXT_OFF;
        sALoggingHelper.getClass();
        SALoggingHelper.m5962b(capsuleAction);
        UserInteractionIAManager.f12865g.getClass();
        UserInteractionIAManager userInteractionIAManager = UserInteractionIAManager.f12866h;
        if (userInteractionIAManager != null) {
            userInteractionIAManager.m6208c("TOOLBAR");
            userInteractionIAManager.m6209d(capsuleAction.getLoggingDetail());
        }
        this.f10680a.f11632t = 0;
        TextExtractionViewModel textExtractionViewModel = this.f10687h;
        if (textExtractionViewModel == null) {
            AbstractC6405j.m14283k("textExtractionViewModel");
            throw null;
        }
        textExtractionViewModel.f11890j2 = false;
        this.f10682c.f10854a = 2;
        CropBoundaryHolder cropBoundaryHolder = this.f10686g;
        if (cropBoundaryHolder == null) {
            AbstractC6405j.m14283k("cropBoundaryHolder");
            throw null;
        }
        RectF rectF = cropBoundaryHolder.f11653b;
        CropBoundaryRectController cropBoundaryRectController = this.f10690k;
        if (cropBoundaryRectController == null) {
            AbstractC6405j.m14283k("cropBoundaryRectController");
            throw null;
        }
        cropBoundaryRectController.m5891b(rectF, cropBoundaryHolder.f11652a, true);
        DataCollector dataCollector = this.f10683d;
        dataCollector.getClass();
        Rect rect = new Rect();
        rectF.roundOut(rect);
        ArrayList arrayListM5991c = dataCollector.m5991c(rect);
        ArrayList<OnScreenEntity> arrayList = new ArrayList();
        AbstractC7332o.m15757s0(arrayListM5991c, arrayList);
        RectSelectionUtils rectSelectionUtils = RectSelectionUtils.f12450a;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof TextEntity) {
                arrayList2.add(obj);
            }
        }
        rectSelectionUtils.getClass();
        boolean zM6106b = RectSelectionUtils.m6106b(rectF, arrayList2);
        SelectedDataTypeUtils selectedDataTypeUtils = SelectedDataTypeUtils.f12085a;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (obj2 instanceof ObjectEntity) {
                arrayList3.add(obj2);
            }
        }
        if (arrayList3.isEmpty()) {
            z11 = false;
            break;
        }
        Iterator it = arrayList3.iterator();
        while (true) {
            if (it.hasNext()) {
                if (RectF.intersects(rectF, new RectF(((OnScreenEntity) it.next()).getF16738a()))) {
                    z11 = true;
                    break;
                }
            } else {
                z11 = false;
                break;
            }
        }
        SelectedDataTypeUtils selectedDataTypeUtils2 = SelectedDataTypeUtils.f12085a;
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : arrayList) {
            if (obj3 instanceof MultimodalEntity) {
                arrayList4.add(obj3);
            }
        }
        if (!arrayList4.isEmpty()) {
            Iterator it2 = arrayList4.iterator();
            while (it2.hasNext()) {
                if (RectF.intersects(rectF, new RectF(((OnScreenEntity) it2.next()).getF16738a()))) {
                    z12 = true;
                    break;
                }
            }
        }
        if (z11 && zM6106b) {
            selectedDataType = SelectedDataType.OBJECT_ENTITY_TEXT;
        } else if (z11) {
            selectedDataType = SelectedDataType.OBJECT_ENTITY;
        } else if (z12 && zM6106b) {
            selectedDataType = SelectedDataType.MULTIMODAL_TEXT;
        } else if (z12) {
            selectedDataType = SelectedDataType.MULTIMODAL;
        } else {
            selectedDataType = zM6106b ? SelectedDataType.TEXT_IMAGE : SelectedDataType.IMAGE_ONLY;
        }
        Rect rectM19436b = AbstractC10177l0.m19436b(rectF);
        ArrayList arrayList5 = new ArrayList();
        for (OnScreenEntity onScreenEntity : arrayList) {
            if (onScreenEntity instanceof TextEntity) {
                ArrayList arrayList6 = new ArrayList();
                TextEntity textEntity = (TextEntity) onScreenEntity;
                OcrData.BlockInfo blockInfo = textEntity.f16756c;
                ScreenBoundaryInfo.f11993o.getClass();
                ScreenBoundaryInfo screenBoundaryInfo = ScreenBoundaryInfo.f11996r;
                if (rectM19436b.contains(ImageUtils.m6468e(screenBoundaryInfo != null ? screenBoundaryInfo.m5977g() : null, blockInfo.getPoly()))) {
                    arrayList6.add(blockInfo);
                } else {
                    OcrConverterUtil.f12445a.getClass();
                    OcrConverterUtil.m6096a(blockInfo, rectM19436b, arrayList6);
                }
                if (!arrayList6.isEmpty()) {
                    arrayList5.add(new TextEntity(textEntity.f16755b, (OcrData.BlockInfo) AbstractC7332o.m15720H(arrayList6)));
                }
            }
        }
        ArrayList arrayList7 = new ArrayList();
        AbstractC7332o.m15757s0(arrayList5, arrayList7);
        TextExtractionViewModel textExtractionViewModel2 = this.f10687h;
        if (textExtractionViewModel2 == null) {
            AbstractC6405j.m14283k("textExtractionViewModel");
            throw null;
        }
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = dataCollector.f12079a;
        ArrayList arrayList10 = new ArrayList();
        for (Object obj4 : arrayList9) {
            if (obj4 instanceof BarcodeEntity) {
                arrayList10.add(obj4);
            }
        }
        TextData textDataM5935g = TextExtractionViewModel.m5935g(textExtractionViewModel2, arrayList8, arrayList7, rectF, arrayList10, z9, null, SelectionMethod.SELECTION_METHOD_TAP, 96);
        CapsuleUiViewModel capsuleUiViewModel = this.f10689j;
        if (capsuleUiViewModel == null) {
            AbstractC6405j.m14283k("capsuleUiViewModel");
            throw null;
        }
        C11449a c11449a = this.f10692m;
        if (c11449a == null) {
            AbstractC6405j.m14283k("isFastSelectionEnabledProvider");
            throw null;
        }
        boolean zBooleanValue = ((Boolean) c11449a.invoke()).booleanValue();
        CropBoundaryHolder cropBoundaryHolder2 = this.f10686g;
        if (cropBoundaryHolder2 == null) {
            AbstractC6405j.m14283k("cropBoundaryHolder");
            throw null;
        }
        RectF rectF2 = cropBoundaryHolder2.f11652a;
        TextExtractionViewModel textExtractionViewModel3 = this.f10687h;
        if (textExtractionViewModel3 == null) {
            AbstractC6405j.m14283k("textExtractionViewModel");
            throw null;
        }
        TextExtractionViewHelper textExtractionViewHelper = textExtractionViewModel3.f11878Q;
        if (textExtractionViewHelper == null) {
            AbstractC6405j.m14283k("textExtractionViewHelper");
            throw null;
        }
        CapsuleUiViewModel.m5688p(capsuleUiViewModel, zBooleanValue, cropBoundaryHolder2, rectF2, selectedDataType, textDataM5935g, textExtractionViewHelper.f11846h, arrayList);
        TextExtractionViewModel textExtractionViewModel4 = this.f10687h;
        if (textExtractionViewModel4 == null) {
            AbstractC6405j.m14283k("textExtractionViewModel");
            throw null;
        }
        textExtractionViewModel4.m5945p();
    }

    /* JADX INFO: renamed from: c */
    public final void m5651c() {
        this.f10685f.mo6511c("TextButton toggle On", new Object[0]);
        SelectionHandler selectionHandler = this.f10680a;
        long j11 = selectionHandler.f11634v;
        long jCurrentTimeMillis = System.currentTimeMillis();
        PointF pointF = selectionHandler.f11631s;
        MotionEvent motionEventObtain = MotionEvent.obtain(j11, jCurrentTimeMillis, 1, pointF.x, pointF.y, 0);
        AbstractC6405j.m14277e(motionEventObtain, "obtain(...)");
        SALoggingHelper sALoggingHelper = SALoggingHelper.f11980a;
        CapsuleAction capsuleAction = CapsuleAction.EXTRACT_TEXT_ON;
        sALoggingHelper.getClass();
        SALoggingHelper.m5962b(capsuleAction);
        UserInteractionIAManager.f12865g.getClass();
        UserInteractionIAManager userInteractionIAManager = UserInteractionIAManager.f12866h;
        if (userInteractionIAManager != null) {
            userInteractionIAManager.m6208c("TOOLBAR");
            userInteractionIAManager.m6209d(capsuleAction.getLoggingDetail());
        }
        CapsuleUiViewModel capsuleUiViewModel = this.f10689j;
        if (capsuleUiViewModel == null) {
            AbstractC6405j.m14283k("capsuleUiViewModel");
            throw null;
        }
        Rune.f13043a.getClass();
        if (Rune.f13008I0) {
            CapsuleController capsuleController = capsuleUiViewModel.f10823d;
            if (capsuleController == null) {
                AbstractC6405j.m14283k("capsuleController");
                throw null;
            }
            capsuleController.f10780k.f10724j.m5658a(0);
        }
        if (!Rune.m6393l()) {
            m5652d(motionEventObtain);
            return;
        }
        LazyTextExtractionController lazyTextExtractionController = this.f10684e;
        lazyTextExtractionController.getClass();
        if (lazyTextExtractionController.f10488a.f10854a != 3) {
            C9275a1 c9275a1 = lazyTextExtractionController.f10501n;
            if (c9275a1 != null) {
                c9275a1.invoke(motionEventObtain);
                return;
            } else {
                AbstractC6405j.m14283k("onSelectPreparedText");
                throw null;
            }
        }
        CropBoundaryHolder cropBoundaryHolder = lazyTextExtractionController.f10494g;
        if (cropBoundaryHolder == null) {
            AbstractC6405j.m14283k("cropBoundaryHolder");
            throw null;
        }
        RectF rectF = new RectF(cropBoundaryHolder.f11653b);
        TextExtractionViewModel textExtractionViewModel = lazyTextExtractionController.f10495h;
        if (textExtractionViewModel == null) {
            AbstractC6405j.m14283k("textExtractionViewModel");
            throw null;
        }
        if (textExtractionViewModel.m5942m()) {
            C0561s c0561s = lazyTextExtractionController.f10499l;
            if (c0561s == null) {
                AbstractC6405j.m14283k("coroutineScope");
                throw null;
            }
            C6237f c6237f = AbstractC0899k0.f3948a;
            C3583d c3583d = AbstractC5528m.f25392a;
            AbstractC0878d0.m2345C(c0561s, c3583d, null, new LazyTextExtractionController$prepareLazyTextExtraction$1(lazyTextExtractionController, null), 2);
            C0561s c0561s2 = lazyTextExtractionController.f10499l;
            if (c0561s2 != null) {
                AbstractC0878d0.m2345C(c0561s2, c3583d, null, new LazyTextExtractionController$completeLazyTextExtraction$1(lazyTextExtractionController, motionEventObtain, rectF, null), 2);
                return;
            } else {
                AbstractC6405j.m14283k("coroutineScope");
                throw null;
            }
        }
        TextExtractionViewModel textExtractionViewModel2 = lazyTextExtractionController.f10495h;
        if (textExtractionViewModel2 == null) {
            AbstractC6405j.m14283k("textExtractionViewModel");
            throw null;
        }
        if (textExtractionViewModel2.m5943n()) {
            lazyTextExtractionController.f10493f.mo6509a("Text extraction is preparing now. Please be patient...", new Object[0]);
            return;
        }
        if (lazyTextExtractionController.f10496i == null) {
            AbstractC6405j.m14283k("capsuleUiViewModel");
            throw null;
        }
        C0561s c0561s3 = lazyTextExtractionController.f10499l;
        if (c0561s3 == null) {
            AbstractC6405j.m14283k("coroutineScope");
            throw null;
        }
        C6237f c6237f2 = AbstractC0899k0.f3948a;
        AbstractC0878d0.m2345C(c0561s3, AbstractC5528m.f25392a, null, new LazyTextExtractionController$prepareLazyTextExtraction$1(lazyTextExtractionController, null), 2);
        ScreenAiViewModel screenAiViewModel = lazyTextExtractionController.f10497j;
        if (screenAiViewModel == null) {
            AbstractC6405j.m14283k("screenAiViewModel");
            throw null;
        }
        C0561s c0561s4 = lazyTextExtractionController.f10499l;
        if (c0561s4 == null) {
            AbstractC6405j.m14283k("coroutineScope");
            throw null;
        }
        C2267c c2267c = new C2267c(lazyTextExtractionController, motionEventObtain, rectF);
        C0915p1 c0915p1 = screenAiViewModel.f10559Z;
        if (c0915p1 != null) {
            c0915p1.mo2419e(null);
        }
        screenAiViewModel.f10559Z = AbstractC0878d0.m2345C(c0561s4, null, null, new ScreenAiViewModel$collectTextExtractionResult$1(screenAiViewModel, c2267c, null), 3);
        ScreenAiViewModel screenAiViewModel2 = lazyTextExtractionController.f10497j;
        if (screenAiViewModel2 == null) {
            AbstractC6405j.m14283k("screenAiViewModel");
            throw null;
        }
        C11449a c11449a = lazyTextExtractionController.f10500m;
        if (c11449a == null) {
            AbstractC6405j.m14283k("screenshotProvider");
            throw null;
        }
        AbstractC0878d0.m2345C(AbstractC0568v0.m1523h(screenAiViewModel2), ExecutorC6236e.f27668c, null, new ScreenAiViewModel$onTextButtonClicked$1(screenAiViewModel2, (Bitmap) c11449a.invoke(), null), 2);
    }

    /* JADX INFO: renamed from: d */
    public final void m5652d(MotionEvent event) {
        AbstractC6405j.m14278f(event, "event");
        this.f10680a.f11632t = 4;
        GestureStateManager gestureStateManager = this.f10681b;
        gestureStateManager.getClass();
        gestureStateManager.f11341b = GestureState.SelectedState.f11339a;
        TextExtractionViewModel textExtractionViewModel = this.f10687h;
        if (textExtractionViewModel == null) {
            AbstractC6405j.m14283k("textExtractionViewModel");
            throw null;
        }
        textExtractionViewModel.f11890j2 = true;
        this.f10682c.f10854a = 1;
        CropBoundaryHolder cropBoundaryHolder = this.f10686g;
        if (cropBoundaryHolder == null) {
            AbstractC6405j.m14283k("cropBoundaryHolder");
            throw null;
        }
        m5649a(event, cropBoundaryHolder.f11653b);
        CropHandlerViewModel cropHandlerViewModel = this.f10688i;
        if (cropHandlerViewModel != null) {
            cropHandlerViewModel.m5907f();
        } else {
            AbstractC6405j.m14283k("cropHandlerViewModel");
            throw null;
        }
    }
}
