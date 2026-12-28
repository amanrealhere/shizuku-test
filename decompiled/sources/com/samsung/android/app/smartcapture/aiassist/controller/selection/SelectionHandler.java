package com.samsung.android.app.smartcapture.aiassist.controller.selection;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import aq.C0731e;
import com.samsung.android.aicraft.support.IaStatus;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper;
import com.samsung.android.app.smartcapture.aiassist.SelectionInfoData;
import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity;
import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity$selectionHandlerInterface$1;
import com.samsung.android.app.smartcapture.aiassist.controller.ScreenAiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleController;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleUiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.TextButtonManager;
import com.samsung.android.app.smartcapture.aiassist.controller.gesture.GestureState;
import com.samsung.android.app.smartcapture.aiassist.controller.gesture.GestureStateManager;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryHolder;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryRectController;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryRectUtils;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropHandlerViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.TouchedHandlerView;
import com.samsung.android.app.smartcapture.aiassist.controller.selectiontype.BaseSelectionTypeFactory;
import com.samsung.android.app.smartcapture.aiassist.controller.selectiontype.SelectionMethod;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewHelper;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewModel;
import com.samsung.android.app.smartcapture.aiassist.logging.AiCraftLoggingManager;
import com.samsung.android.app.smartcapture.aiassist.logging.SALoggingHelper;
import com.samsung.android.app.smartcapture.aiassist.logging.aicraft.AiCraftLogger;
import com.samsung.android.app.smartcapture.aiassist.model.ScreenBoundaryInfo;
import com.samsung.android.app.smartcapture.aiassist.model.datacollector.DataCollector;
import com.samsung.android.app.smartcapture.aiassist.model.selectionrect.CropBoundaryRectData;
import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.SelectedDataType;
import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.SelectedDataTypeUtils;
import com.samsung.android.app.smartcapture.aiassist.p061vi.OverlayConfigs;
import com.samsung.android.app.smartcapture.aiassist.p061vi.renderer.TextHighlightRenderer;
import com.samsung.android.app.smartcapture.aiassist.util.AiSelectUtils;
import com.samsung.android.app.smartcapture.aiassist.util.CommonUtil;
import com.samsung.android.app.smartcapture.aiassist.util.OcrConverterUtil;
import com.samsung.android.app.smartcapture.aiassist.util.PreferenceUtil;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayViewController;
import com.samsung.android.app.smartcapture.baseutil.analytics.SamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics.ContextualIAManager;
import com.samsung.android.app.smartcapture.baseutil.analytics.intelligentanalytics.UserInteractionIAManager;
import com.samsung.android.app.smartcapture.baseutil.device.HapticFeedbackUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.FeatureUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.image.ImageUtils;
import com.samsung.android.app.smartcapture.baseutil.kotlin.CoroutineSwitcher;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.textextraction.TextExtractionDrawHelperWrapper;
import com.samsung.android.app.smartcapture.solution.model.BarcodeEntity;
import com.samsung.android.app.smartcapture.solution.model.BoundaryEntity;
import com.samsung.android.app.smartcapture.solution.model.ClippedImageEntity;
import com.samsung.android.app.smartcapture.solution.model.OnScreenEntity;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import com.samsung.android.sdk.scs.p071ai.asr.tasks.C2962a;
import com.samsung.android.vexfwk.sdk.docscan.C3231b;
import com.sec.spac.core.data.local.p075db.dao.C3341b0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p474u9.AbstractC10177l0;
import p474u9.AbstractC10315y5;
import p522w9.AbstractC11267qe;
import p566xx.AbstractC12172v;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/selection/SelectionHandler;", "", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SelectionHandler {

    /* JADX INFO: renamed from: A */
    public static final /* synthetic */ int f11612A = 0;

    /* JADX INFO: renamed from: a */
    public final TextButtonManager f11613a;

    /* JADX INFO: renamed from: b */
    public final CropBoundaryHolder f11614b;

    /* JADX INFO: renamed from: c */
    public final LoggerBase f11615c;

    /* JADX INFO: renamed from: d */
    public AiAssistSmartSelectActivity$selectionHandlerInterface$1 f11616d;

    /* JADX INFO: renamed from: e */
    public CapsuleUiViewModel f11617e;

    /* JADX INFO: renamed from: f */
    public TextExtractionViewModel f11618f;

    /* JADX INFO: renamed from: g */
    public long f11619g;

    /* JADX INFO: renamed from: h */
    public CompletableFuture f11620h;

    /* JADX INFO: renamed from: i */
    public OverlayViewController f11621i;

    /* JADX INFO: renamed from: j */
    public ScreenBoundaryInfo f11622j;

    /* JADX INFO: renamed from: k */
    public CropBoundaryRectController f11623k;

    /* JADX INFO: renamed from: l */
    public AiCraftLoggingManager f11624l;

    /* JADX INFO: renamed from: m */
    public Context f11625m;

    /* JADX INFO: renamed from: n */
    public GestureStateManager f11626n;

    /* JADX INFO: renamed from: o */
    public DataCollector f11627o;

    /* JADX INFO: renamed from: p */
    public CropHandlerViewModel f11628p;

    /* JADX INFO: renamed from: q */
    public ScreenAiViewModel f11629q;

    /* JADX INFO: renamed from: r */
    public final ArrayList f11630r;

    /* JADX INFO: renamed from: s */
    public final PointF f11631s;

    /* JADX INFO: renamed from: t */
    public int f11632t;

    /* JADX INFO: renamed from: u */
    public float f11633u;

    /* JADX INFO: renamed from: v */
    public long f11634v;

    /* JADX INFO: renamed from: w */
    public Bitmap f11635w;

    /* JADX INFO: renamed from: x */
    public boolean f11636x;

    /* JADX INFO: renamed from: y */
    public int f11637y;

    /* JADX INFO: renamed from: z */
    public boolean f11638z;

    @Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/selection/SelectionHandler$Companion;", "", "<init>", "()V", "LONG_PRESS_STATE_IDLE", "", "LONG_PRESS_STATE_OBJECT_CAPTURE_PROCESSING", "LONG_PRESS_STATE_OBJECT_CAPTURE_FAILED", "LONG_PRESS_STATE_OBJECT_CAPTURE_SUCCESS", "LONG_PRESS_STATE_TEXT_SELECTION", "TEXT_DETECTION_TIMEOUT_MS", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f11639a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f11640b;

        static {
            int[] iArr = new int[TouchedHandlerView.values().length];
            try {
                iArr[TouchedHandlerView.HANDLER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TouchedHandlerView.LINE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TouchedHandlerView.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f11639a = iArr;
            int[] iArr2 = new int[SelectionMethod.values().length];
            try {
                iArr2[SelectionMethod.SELECTION_METHOD_DRAWING.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[SelectionMethod.SELECTION_METHOD_AUTO_HIGHLIGHT_TAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[SelectionMethod.SELECTION_METHOD_TAP.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[SelectionMethod.SELECTION_METHOD_RESIZE_HANDLER.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[SelectionMethod.SELECTION_METHOD_RESIZE_LINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[SelectionMethod.SELECTION_METHOD_RESIZE_TEXT_HANDLER.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[SelectionMethod.SELECTION_METHOD_MOVE.ordinal()] = 7;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[SelectionMethod.SELECTION_METHOD_DELAYED_CAPSULE.ordinal()] = 8;
            } catch (NoSuchFieldError unused11) {
            }
            f11640b = iArr2;
        }
    }

    static {
        new Companion(0);
    }

    public SelectionHandler(TextButtonManager textButtonManager, CropBoundaryHolder cropBoundaryHolder) {
        AbstractC6405j.m14278f(textButtonManager, "textButtonManager");
        this.f11613a = textButtonManager;
        this.f11614b = cropBoundaryHolder;
        Logger.f13199a.getClass();
        this.f11615c = Logger.Companion.m6513b("SelectionHandler");
        this.f11630r = new ArrayList();
        this.f11631s = new PointF();
        this.f11633u = 20.0f;
        this.f11637y = -1;
    }

    /* JADX INFO: renamed from: c */
    public static void m5883c(SelectionHandler selectionHandler, MotionEvent motionEvent, SelectionMethod selectionMethod) {
        OverlayConfigs.f12500a.getClass();
        selectionHandler.m5885b(motionEvent, selectionMethod, OverlayConfigs.f12518s, null);
    }

    /* JADX INFO: renamed from: a */
    public final SelectionMethod m5884a(Rect rect, ArrayList arrayList) {
        int i11;
        AiCraftLoggingManager aiCraftLoggingManager = this.f11624l;
        if (aiCraftLoggingManager != null) {
            AiCraftLogger aiCraftLogger = aiCraftLoggingManager.f11965b;
            LoggerBase loggerBase = aiCraftLogger.f11986a;
            if (aiCraftLogger.f11987b.getStatus() == IaStatus.UNAVAILABLE) {
                loggerBase.mo6511c("AiCraftLogger", "putSelectedItems - Unavailable");
            } else {
                JSONArray jSONArray = new JSONArray();
                try {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        OnScreenEntity onScreenEntity = (OnScreenEntity) it.next();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(ImageConst.KEY_RECT, AiCraftLogger.m5970a(onScreenEntity.getF16738a()));
                        if (onScreenEntity instanceof BoundaryEntity) {
                            i11 = 0;
                        } else if (onScreenEntity instanceof TextEntity) {
                            i11 = 1;
                        } else {
                            i11 = onScreenEntity instanceof ClippedImageEntity ? 2 : -1;
                        }
                        jSONObject.put("type", i11);
                        jSONArray.put(jSONObject);
                    }
                } catch (JSONException e2) {
                    loggerBase.mo6510b("AiCraftLogger", "Generating result json failed : " + e2);
                }
                aiCraftLogger.f11988c.putLog("selected_items", jSONArray.toString());
            }
        }
        Rune.f13043a.getClass();
        if (Rune.m6393l()) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (!(((OnScreenEntity) obj) instanceof TextEntity)) {
                    arrayList2.add(obj);
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList.isEmpty()) {
            return SelectionMethod.SELECTION_METHOD_TAP_EMPTY_AREA;
        }
        RectF rectF = this.f11614b.f11653b;
        Rect rect2 = new Rect();
        rectF.roundOut(rect2);
        return !rect2.contains(rect) ? SelectionMethod.SELECTION_METHOD_TAP_OBJECT : SelectionMethod.SELECTION_METHOD_TAP_NEXT;
    }

    /* JADX INFO: renamed from: b */
    public final void m5885b(MotionEvent event, SelectionMethod decidedSelectionMode, long j11, OnScreenEntity onScreenEntity) {
        Context context;
        AbstractC6405j.m14278f(event, "event");
        AbstractC6405j.m14278f(decidedSelectionMode, "decidedSelectionMode");
        if (event.getAction() == 1 && decidedSelectionMode == SelectionMethod.SELECTION_METHOD_DRAWING && (context = this.f11625m) != null) {
            PreferenceUtil.f12448a.getClass();
            PreferenceUtil.m6104e(context);
            UserInteractionIAManager.Companion companion = UserInteractionIAManager.f12865g;
            Context applicationContext = context.getApplicationContext();
            AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
            companion.getClass();
            UserInteractionIAManager userInteractionIAManagerM6210a = UserInteractionIAManager.Companion.m6210a(applicationContext);
            long j12 = this.f11619g;
            if (userInteractionIAManagerM6210a.f12867e == 0) {
                userInteractionIAManagerM6210a.f12868f = System.currentTimeMillis() - j12;
            }
            userInteractionIAManagerM6210a.f12867e++;
        }
        if (decidedSelectionMode == SelectionMethod.SELECTION_METHOD_AUTO_HIGHLIGHT_TAP) {
            SALoggingHelper.f11980a.getClass();
            SALoggingHelper.f11984e = true;
            Context context2 = this.f11625m;
            if (context2 != null) {
                ContextualIAManager.f12843j.getClass();
                ContextualIAManager.Companion.m6203a(context2).f12846f = true;
            }
        } else {
            SALoggingHelper.f11980a.getClass();
            SALoggingHelper.f11984e = false;
        }
        OverlayViewController overlayViewController = this.f11621i;
        if ((overlayViewController == null || overlayViewController.f12735a.f12715e.f12599b != 2) && overlayViewController != null) {
            OverlayViewController.m6144c(overlayViewController, j11, 2);
        }
        OverlayViewController overlayViewController2 = this.f11621i;
        if (overlayViewController2 != null) {
            overlayViewController2.f12735a.m6142a();
        }
        m5886d(event, decidedSelectionMode, onScreenEntity);
    }

    /* JADX WARN: Code duplicated, block: B:207:0x048d  */
    /* JADX WARN: Code duplicated, block: B:277:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:299:0x0601  */
    /* JADX WARN: Code duplicated, block: B:330:0x0651  */
    /* JADX INFO: renamed from: d */
    public final void m5886d(MotionEvent event, SelectionMethod decidedSelectionMode, OnScreenEntity onScreenEntity) {
        ArrayList arrayList;
        String str;
        float f11;
        RectF rectF;
        SelectionMethod selectionMethodM5884a;
        boolean z9;
        SelectionMethod selectionMethod;
        boolean z11;
        RectF rectFM5939j;
        OverlayViewController overlayViewController;
        CropHandlerViewModel cropHandlerViewModel;
        SelectedDataType selectedDataType;
        OcrData ocrData;
        SelectedDataType selectedDataType2;
        ArrayList arrayList2;
        TextData textDataM5935g;
        ArrayList arrayList3;
        ArrayList arrayList4;
        Object objM20541a;
        boolean zBooleanValue;
        OverlayViewController overlayViewController2;
        TextExtractionDrawHelper textExtractionDrawHelper;
        String selectedText;
        AbstractC6405j.m14278f(event, "event");
        AbstractC6405j.m14278f(decidedSelectionMode, "decidedSelectionMode");
        long eventTimeNanos = event.getEventTimeNanos();
        SelectionUtils.f11646a.getClass();
        if (FeatureUtils.m6378b()) {
            AiSelectUtils.m6070a(new Rect(0, 0, 0, 0));
        }
        Context context = this.f11625m;
        if (context != null) {
            ContextualIAManager.f12843j.getClass();
            ContextualIAManager contextualIAManagerM6203a = ContextualIAManager.Companion.m6203a(context);
            Handler handler = contextualIAManagerM6203a.f12845e;
            handler.removeCallbacksAndMessages(null);
            handler.post(contextualIAManagerM6203a.f12849i);
        }
        GestureStateManager gestureStateManager = this.f11626n;
        if (gestureStateManager != null) {
            gestureStateManager.f11341b = GestureState.SelectedState.f11339a;
        }
        CapsuleUiViewModel capsuleUiViewModel = this.f11617e;
        if (capsuleUiViewModel == null) {
            AbstractC6405j.m14283k("capsuleUiViewModel");
            throw null;
        }
        CapsuleController capsuleController = capsuleUiViewModel.f10823d;
        if (capsuleController == null) {
            AbstractC6405j.m14283k("capsuleController");
            throw null;
        }
        capsuleController.f10780k.f10724j.m5658a(0);
        if (decidedSelectionMode != SelectionMethod.SELECTION_METHOD_DELAYED_CAPSULE) {
            CapsuleUiViewModel capsuleUiViewModel2 = this.f11617e;
            if (capsuleUiViewModel2 == null) {
                AbstractC6405j.m14283k("capsuleUiViewModel");
                throw null;
            }
            CapsuleController capsuleController2 = capsuleUiViewModel2.f10823d;
            if (capsuleController2 == null) {
                AbstractC6405j.m14283k("capsuleController");
                throw null;
            }
            int i11 = CapsuleController.f10768B;
            capsuleController2.m5674c(true);
        }
        CropHandlerViewModel cropHandlerViewModel2 = this.f11628p;
        if (cropHandlerViewModel2 != null) {
            cropHandlerViewModel2.m5909h();
        }
        String str2 = "textExtractionViewHelper";
        String str3 = "textExtractionViewModel";
        if (decidedSelectionMode != SelectionMethod.SELECTION_METHOD_RESIZE_TEXT_HANDLER) {
            TextExtractionViewModel textExtractionViewModel = this.f11618f;
            if (textExtractionViewModel == null) {
                AbstractC6405j.m14283k("textExtractionViewModel");
                throw null;
            }
            TextExtractionViewHelper textExtractionViewHelper = textExtractionViewModel.f11878Q;
            if (textExtractionViewHelper == null) {
                AbstractC6405j.m14283k("textExtractionViewHelper");
                throw null;
            }
            TextExtractionDrawHelperWrapper textExtractionDrawHelperWrapper = textExtractionViewHelper.f11851m;
            String str4 = "";
            if (textExtractionDrawHelperWrapper != null && (textExtractionDrawHelper = (TextExtractionDrawHelper) AbstractC10315y5.m19571a(textExtractionDrawHelperWrapper.f13442a)) != null && (selectedText = textExtractionDrawHelper.getSelectedText()) != null) {
                str4 = selectedText;
            }
            textExtractionViewHelper.f11850l = str4;
            if (textExtractionDrawHelperWrapper != null) {
                textExtractionDrawHelperWrapper.f13442a.ifPresent(new C2962a(18, new C3341b0(10)));
            }
            TextExtractionViewModel textExtractionViewModel2 = this.f11618f;
            if (textExtractionViewModel2 == null) {
                AbstractC6405j.m14283k("textExtractionViewModel");
                throw null;
            }
            textExtractionViewModel2.m5940k();
        }
        TextExtractionViewModel textExtractionViewModel3 = this.f11618f;
        if (textExtractionViewModel3 == null) {
            AbstractC6405j.m14283k("textExtractionViewModel");
            throw null;
        }
        if (!textExtractionViewModel3.f11890j2 && (overlayViewController2 = this.f11621i) != null) {
            overlayViewController2.m6146b(event);
        }
        Rect rectM19436b = AbstractC10177l0.m19436b(new RectF(event.getX(), event.getY(), event.getX(), event.getY()));
        DataCollector dataCollector = this.f11627o;
        if (dataCollector != null) {
            ArrayList arrayListM5991c = dataCollector.m5991c(rectM19436b);
            ArrayList arrayList5 = new ArrayList();
            for (Object obj : arrayListM5991c) {
                if (onScreenEntity != null ? AbstractC6405j.m14274b(((OnScreenEntity) obj).getF16738a(), onScreenEntity.getF16738a()) : true) {
                    arrayList5.add(obj);
                }
            }
            arrayList = new ArrayList();
            AbstractC7332o.m15757s0(arrayList5, arrayList);
        } else {
            arrayList = null;
        }
        SelectionMethod selectionMethod2 = SelectionMethod.SELECTION_METHOD_DRAWING;
        ArrayList<PointF> arrayList6 = this.f11630r;
        if (decidedSelectionMode == selectionMethod2) {
            OverlayConfigs.f12500a.getClass();
            f11 = 0.0f;
            float f12 = OverlayConfigs.f12513n / 2;
            float fMin = Float.MAX_VALUE;
            float fMin2 = Float.MAX_VALUE;
            float fMax = Float.MIN_VALUE;
            float fMax2 = Float.MIN_VALUE;
            for (PointF pointF : arrayList6) {
                fMin = Math.min(fMin, pointF.x - f12);
                fMin2 = Math.min(fMin2, pointF.y - f12);
                fMax2 = Math.max(fMax2, pointF.x + f12);
                fMax = Math.max(fMax, pointF.y + f12);
                str2 = str2;
            }
            str = str2;
            ScreenBoundaryInfo screenBoundaryInfo = this.f11622j;
            AbstractC6405j.m14275c(screenBoundaryInfo);
            float fM5975e = screenBoundaryInfo.m5975e();
            ScreenBoundaryInfo screenBoundaryInfo2 = this.f11622j;
            AbstractC6405j.m14275c(screenBoundaryInfo2);
            float fM5976f = screenBoundaryInfo2.m5976f();
            ScreenBoundaryInfo screenBoundaryInfo3 = this.f11622j;
            AbstractC6405j.m14275c(screenBoundaryInfo3);
            float fM5971a = screenBoundaryInfo3.m5971a();
            if (fMin < fM5975e) {
                fMin = fM5975e;
            }
            if (fMin2 < 0.0f) {
                fMin2 = 0.0f;
            }
            if (fMax2 > fM5976f) {
                fMax2 = fM5976f;
            }
            if (fMax > fM5971a) {
                fMax = fM5971a;
            }
            rectF = new RectF(fMin, fMin2, fMax2, fMax);
        } else {
            str = "textExtractionViewHelper";
            f11 = 0.0f;
            rectF = new RectF();
        }
        ArrayList arrayList7 = arrayList == null ? new ArrayList() : arrayList;
        int i12 = WhenMappings.f11640b[decidedSelectionMode.ordinal()];
        LoggerBase loggerBase = this.f11615c;
        switch (i12) {
            case 1:
                selectionMethodM5884a = (rectF.width() >= this.f11633u || rectF.height() >= this.f11633u) ? SelectionMethod.SELECTION_METHOD_DRAWING : m5884a(rectM19436b, arrayList7);
                break;
            case 2:
            case 3:
                selectionMethodM5884a = m5884a(rectM19436b, arrayList7);
                break;
            case 4:
                selectionMethodM5884a = SelectionMethod.SELECTION_METHOD_RESIZE_HANDLER;
                break;
            case 5:
                selectionMethodM5884a = SelectionMethod.SELECTION_METHOD_RESIZE_LINE;
                break;
            case 6:
                selectionMethodM5884a = SelectionMethod.SELECTION_METHOD_RESIZE_TEXT_HANDLER;
                break;
            case 7:
                selectionMethodM5884a = SelectionMethod.SELECTION_METHOD_MOVE;
                break;
            case 8:
                selectionMethodM5884a = SelectionMethod.SELECTION_METHOD_DELAYED_CAPSULE;
                break;
            default:
                loggerBase.mo6510b("Invalid mode, ignore", new Object[0]);
                selectionMethodM5884a = SelectionMethod.SELECTION_METHOD_INVALID;
                break;
        }
        loggerBase.mo6511c(AbstractC2834b.m8492i("Selected mode = ", selectionMethodM5884a.name()), new Object[0]);
        selectionMethodM5884a.m5922a(this.f11625m);
        SALoggingHelper.f11980a.getClass();
        SALoggingHelper.f11981b++;
        TextButtonManager textButtonManager = this.f11613a;
        textButtonManager.f10854a = 0;
        if (selectionMethodM5884a == SelectionMethod.SELECTION_METHOD_RESIZE_TEXT_HANDLER) {
            textButtonManager.f10855b = 1;
        } else {
            textButtonManager.f10855b = 0;
        }
        BaseSelectionTypeFactory.f11737n.getClass();
        BaseSelectionTypeFactory baseSelectionTypeFactoryM5919a = BaseSelectionTypeFactory.Companion.m5919a(selectionMethodM5884a);
        AbstractC6405j.m14275c(arrayList);
        baseSelectionTypeFactoryM5919a.f11738a = arrayList;
        CropBoundaryHolder cropBoundaryHolder = this.f11614b;
        baseSelectionTypeFactoryM5919a.f11743f = cropBoundaryHolder;
        baseSelectionTypeFactoryM5919a.f11744g = selectionMethodM5884a;
        baseSelectionTypeFactoryM5919a.f11742e = rectF;
        DataCollector dataCollector2 = this.f11627o;
        AbstractC6405j.m14275c(dataCollector2);
        baseSelectionTypeFactoryM5919a.f11741d = dataCollector2;
        AbstractC6405j.m14278f(arrayList6, "<set-?>");
        baseSelectionTypeFactoryM5919a.f11740c = arrayList6;
        ScreenBoundaryInfo screenBoundaryInfo4 = this.f11622j;
        AbstractC6405j.m14275c(screenBoundaryInfo4);
        baseSelectionTypeFactoryM5919a.f11739b = screenBoundaryInfo4;
        SelectionInfoData selectionInfoDataMo5916f = baseSelectionTypeFactoryM5919a.mo5916f(event, new C0731e(7, this));
        boolean z12 = selectionInfoDataMo5916f.f10204f;
        RectF rectF2 = selectionInfoDataMo5916f.f10205g;
        RectF rectF3 = selectionInfoDataMo5916f.f10201c;
        RectF boundaryRect = selectionInfoDataMo5916f.f10199a;
        ArrayList<OnScreenEntity> arrayList8 = selectionInfoDataMo5916f.f10200b;
        if (z12) {
            loggerBase.mo6510b("Fail to get selected Data", new Object[0]);
            return;
        }
        ArrayList arrayList9 = new ArrayList();
        for (Object obj2 : arrayList8) {
            SelectionMethod selectionMethod3 = selectionMethodM5884a;
            String str5 = str3;
            if (obj2 instanceof TextEntity) {
                arrayList9.add(obj2);
            }
            selectionMethodM5884a = selectionMethod3;
            str3 = str5;
        }
        SelectionMethod selectionMethod4 = selectionMethodM5884a;
        String str6 = str3;
        loggerBase.m6514d(AbstractC8471a.m17545f(arrayList9.size(), "Include Ocr Data = "), new Object[0]);
        ArrayList arrayList10 = new ArrayList();
        Iterator it = arrayList8.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            Iterator it2 = it;
            if (!(((OnScreenEntity) next) instanceof TextEntity)) {
                arrayList10.add(next);
            }
            it = it2;
        }
        loggerBase.m6514d(AbstractC8471a.m17545f(arrayList10.size(), "Include Image Data = "), new Object[0]);
        ArrayList<OcrData.BlockInfo> arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList();
        ArrayList arrayList13 = new ArrayList();
        Rect rectM19436b2 = AbstractC10177l0.m19436b(rectF3);
        for (OnScreenEntity onScreenEntity2 : arrayList8) {
            RectF rectF4 = rectF2;
            long j11 = eventTimeNanos;
            if (onScreenEntity2 instanceof TextEntity) {
                OcrData.BlockInfo blockInfo = ((TextEntity) onScreenEntity2).f16756c;
                ScreenBoundaryInfo.f11993o.getClass();
                ScreenBoundaryInfo screenBoundaryInfo5 = ScreenBoundaryInfo.f11996r;
                if (rectM19436b2.contains(ImageUtils.m6468e(screenBoundaryInfo5 != null ? screenBoundaryInfo5.m5977g() : null, blockInfo.getPoly()))) {
                    arrayList11.add(blockInfo);
                } else {
                    OcrConverterUtil.f12445a.getClass();
                    OcrConverterUtil.m6096a(blockInfo, rectM19436b2, arrayList11);
                }
            }
            rectF2 = rectF4;
            eventTimeNanos = j11;
        }
        long j12 = eventTimeNanos;
        RectF rectF5 = rectF2;
        for (OcrData.BlockInfo blockInfo2 : arrayList11) {
            arrayList12.add(new TextEntity(new TextData(new OcrData(null, AbstractC7333p.m15779i(blockInfo2), null, null, 13, null), null, 2, null).getOcrData(), blockInfo2));
            cropBoundaryHolder = cropBoundaryHolder;
        }
        CropBoundaryHolder cropBoundaryHolder2 = cropBoundaryHolder;
        ArrayList arrayList14 = new ArrayList();
        for (Object obj3 : arrayList8) {
            if (obj3 instanceof BarcodeEntity) {
                arrayList14.add(obj3);
            }
        }
        ArrayList arrayList15 = new ArrayList();
        AbstractC7332o.m15757s0(arrayList14, arrayList15);
        arrayList12.addAll(arrayList15);
        Rune.f13043a.getClass();
        if (Rune.m6393l()) {
            TextExtractionViewModel textExtractionViewModel4 = this.f11618f;
            if (textExtractionViewModel4 == null) {
                AbstractC6405j.m14283k(str6);
                throw null;
            }
            if (textExtractionViewModel4.m5942m()) {
                TextExtractionViewModel textExtractionViewModel5 = this.f11618f;
                if (textExtractionViewModel5 == null) {
                    AbstractC6405j.m14283k(str6);
                    throw null;
                }
                if (textExtractionViewModel5.m5942m()) {
                    ArrayList arrayList16 = new ArrayList();
                    for (Object obj4 : arrayList8) {
                        if (obj4 instanceof TextEntity) {
                            arrayList16.add(obj4);
                        }
                    }
                    if (AbstractC7332o.m15763w(arrayList16)) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                } else {
                    z9 = false;
                }
            } else {
                CompletableFuture completableFuture = this.f11620h;
                if (completableFuture == null || completableFuture.isDone()) {
                    CompletableFuture completableFutureSupplyAsync = CompletableFuture.supplyAsync(new C3231b(5, this, selectionInfoDataMo5916f));
                    this.f11620h = completableFutureSupplyAsync;
                    try {
                        objM20541a = (Boolean) completableFutureSupplyAsync.get(1000L, TimeUnit.MILLISECONDS);
                    } catch (Throwable th2) {
                        objM20541a = AbstractC11267qe.m20541a(th2);
                    }
                    if (objM20541a instanceof C6864m) {
                        zBooleanValue = false;
                    } else {
                        Boolean bool = (Boolean) objM20541a;
                        AbstractC6405j.m14275c(bool);
                        zBooleanValue = bool.booleanValue();
                    }
                    Throwable thM14262a = Result.m14262a(objM20541a);
                    if (thM14262a != null) {
                        if (thM14262a instanceof TimeoutException) {
                            loggerBase.mo6509a("Timeout - 1000 ms", new Object[0]);
                        } else {
                            loggerBase.mo6509a(AbstractC2834b.m8492i("exception: ", thM14262a.getMessage()), new Object[0]);
                        }
                    }
                } else {
                    loggerBase.mo6509a("Skip text detection - previous detection is still running", new Object[0]);
                    zBooleanValue = false;
                }
                if (zBooleanValue && selectionInfoDataMo5916f.f10202d == SelectedDataType.IMAGE_ONLY) {
                    SelectedDataType selectedDataType3 = SelectedDataType.LAZY_TEXT_WITH_IMAGE;
                    AbstractC6405j.m14278f(selectedDataType3, "<set-?>");
                    selectionInfoDataMo5916f.f10202d = selectedDataType3;
                }
                z9 = zBooleanValue;
            }
        } else {
            z9 = false;
        }
        if (arrayList8.isEmpty() || selectionInfoDataMo5916f.f10203e != null) {
            selectionMethod = selectionMethod4;
        } else {
            Rune.f13043a.getClass();
            if (Rune.f12998D0) {
                DataCollector dataCollector3 = this.f11627o;
                if (dataCollector3 != null && (arrayList4 = dataCollector3.f12079a) != null) {
                    ArrayList arrayList17 = new ArrayList();
                    for (Object obj5 : arrayList4) {
                        if (obj5 instanceof TextEntity) {
                            arrayList17.add(obj5);
                        }
                    }
                    ArrayList arrayList18 = new ArrayList();
                    AbstractC7332o.m15757s0(arrayList17, arrayList18);
                    arrayList13.addAll(arrayList18);
                }
                DataCollector dataCollector4 = this.f11627o;
                if (dataCollector4 == null || (arrayList3 = dataCollector4.f12079a) == null) {
                    selectionMethod = selectionMethod4;
                    textDataM5935g = null;
                } else {
                    TextExtractionViewModel textExtractionViewModel6 = this.f11618f;
                    if (textExtractionViewModel6 == null) {
                        AbstractC6405j.m14283k(str6);
                        throw null;
                    }
                    RectF rectF6 = selectionInfoDataMo5916f.f10201c;
                    ArrayList arrayList19 = new ArrayList();
                    for (Object obj6 : arrayList3) {
                        ArrayList arrayList20 = arrayList12;
                        if (obj6 instanceof BarcodeEntity) {
                            arrayList19.add(obj6);
                        }
                        arrayList12 = arrayList20;
                    }
                    textDataM5935g = TextExtractionViewModel.m5935g(textExtractionViewModel6, arrayList13, arrayList12, rectF6, arrayList19, false, selectionInfoDataMo5916f.f10206h, selectionMethod4, 48);
                    selectionMethod = selectionMethod4;
                }
            } else {
                selectionMethod = selectionMethod4;
                DataCollector dataCollector5 = this.f11627o;
                if (dataCollector5 == null || (arrayList2 = dataCollector5.f12079a) == null) {
                    textDataM5935g = null;
                } else {
                    TextExtractionViewModel textExtractionViewModel7 = this.f11618f;
                    if (textExtractionViewModel7 == null) {
                        AbstractC6405j.m14283k(str6);
                        throw null;
                    }
                    ArrayList arrayList21 = new ArrayList();
                    RectF rectF7 = selectionInfoDataMo5916f.f10201c;
                    ArrayList arrayList22 = new ArrayList();
                    for (Object obj7 : arrayList2) {
                        if (obj7 instanceof BarcodeEntity) {
                            arrayList22.add(obj7);
                        }
                    }
                    textDataM5935g = TextExtractionViewModel.m5935g(textExtractionViewModel7, arrayList21, arrayList12, rectF7, arrayList22, false, selectionInfoDataMo5916f.f10206h, null, 176);
                }
            }
            selectionInfoDataMo5916f.f10203e = textDataM5935g;
        }
        if (selectionInfoDataMo5916f.f10202d == SelectedDataType.UNDEFINED) {
            SelectedDataTypeUtils selectedDataTypeUtils = SelectedDataTypeUtils.f12085a;
            int i13 = this.f11632t;
            selectedDataTypeUtils.getClass();
            SelectedDataType selectedDataTypeM5999a = SelectedDataTypeUtils.m5999a(arrayList8, boundaryRect, i13, z9);
            AbstractC6405j.m14278f(selectedDataTypeM5999a, "<set-?>");
            selectionInfoDataMo5916f.f10202d = selectedDataTypeM5999a;
            if (selectedDataTypeM5999a == SelectedDataType.IMAGE_ONLY) {
                TextExtractionViewModel textExtractionViewModel8 = this.f11618f;
                if (textExtractionViewModel8 == null) {
                    AbstractC6405j.m14283k(str6);
                    throw null;
                }
                z11 = false;
                textExtractionViewModel8.f11890j2 = false;
                this.f11632t = 0;
            } else {
                Rune.f13043a.getClass();
                if (Rune.m6393l() && ((selectedDataType2 = selectionInfoDataMo5916f.f10202d) == SelectedDataType.LAZY_TEXT_ONLY || selectedDataType2 == SelectedDataType.LAZY_TEXT_WITH_IMAGE)) {
                    TextExtractionViewModel textExtractionViewModel9 = this.f11618f;
                    if (textExtractionViewModel9 == null) {
                        AbstractC6405j.m14283k(str6);
                        throw null;
                    }
                    z11 = false;
                    textExtractionViewModel9.f11890j2 = false;
                    textButtonManager.f10854a = 3;
                    textButtonManager.f10855b = 2;
                    this.f11632t = 0;
                } else {
                    z11 = false;
                }
            }
        } else {
            Rune.f13043a.getClass();
            if (Rune.m6393l()) {
                TextExtractionViewModel textExtractionViewModel10 = this.f11618f;
                if (textExtractionViewModel10 == null) {
                    AbstractC6405j.m14283k(str6);
                    throw null;
                }
                if ((!textExtractionViewModel10.f11890j2 && selectionInfoDataMo5916f.f10202d == SelectedDataType.LAZY_TEXT_ONLY) || selectionInfoDataMo5916f.f10202d == SelectedDataType.LAZY_TEXT_WITH_IMAGE) {
                    z11 = false;
                    textExtractionViewModel10.f11890j2 = false;
                    textButtonManager.f10854a = 3;
                    textButtonManager.f10855b = 2;
                    this.f11632t = 0;
                } else if (selectionInfoDataMo5916f.f10202d == SelectedDataType.IMAGE_ONLY) {
                    z11 = false;
                } else {
                    z11 = false;
                }
            } else if (selectionInfoDataMo5916f.f10202d == SelectedDataType.IMAGE_ONLY && selectionInfoDataMo5916f.f10203e == null) {
                TextExtractionViewModel textExtractionViewModel11 = this.f11618f;
                if (textExtractionViewModel11 == null) {
                    AbstractC6405j.m14283k(str6);
                    throw null;
                }
                z11 = false;
                textExtractionViewModel11.f11890j2 = false;
                this.f11632t = 0;
            } else {
                z11 = false;
            }
        }
        if (selectionMethod == SelectionMethod.SELECTION_METHOD_MOVE) {
            TextExtractionViewModel textExtractionViewModel12 = this.f11618f;
            if (textExtractionViewModel12 == null) {
                AbstractC6405j.m14283k(str6);
                throw null;
            }
            textExtractionViewModel12.f11890j2 = z11;
            textButtonManager.f10854a = 2;
        }
        Rune.f13043a.getClass();
        if (Rune.f12994B0) {
            TextExtractionViewModel textExtractionViewModel13 = this.f11618f;
            if (textExtractionViewModel13 == null) {
                AbstractC6405j.m14283k(str6);
                throw null;
            }
            if (textExtractionViewModel13.f11890j2 && ((selectedDataType = selectionInfoDataMo5916f.f10202d) == SelectedDataType.TEXT_ONLY || selectedDataType == SelectedDataType.LAZY_TEXT_ONLY || selectedDataType == SelectedDataType.LAZY_TEXT_WITH_IMAGE || selectedDataType == SelectedDataType.TEXT_IMAGE)) {
                if (selectionMethod == SelectionMethod.SELECTION_METHOD_RESIZE_TEXT_HANDLER) {
                    Context context2 = this.f11625m;
                    if (context2 != null) {
                        CropBoundaryRectUtils cropBoundaryRectUtils = CropBoundaryRectUtils.f11660a;
                        RectF rectF8 = new RectF(rectF3);
                        cropBoundaryRectUtils.getClass();
                        CropBoundaryRectUtils.m5892a(rectF8, context2, null);
                        rectFM5939j = rectF8;
                    } else {
                        rectFM5939j = null;
                    }
                } else {
                    TextData textData = selectionInfoDataMo5916f.f10203e;
                    AbstractC6405j.m14278f(boundaryRect, "boundaryRect");
                    ArrayList arrayList23 = new ArrayList();
                    if (textData != null && (ocrData = textData.getOcrData()) != null) {
                        OcrConverterUtil.f12445a.getClass();
                        Iterator it3 = OcrConverterUtil.m6097b(ocrData).iterator();
                        while (it3.hasNext()) {
                            arrayList23.add(new RectF(((OcrData.LineInfo) it3.next()).getRect()));
                        }
                    }
                    rectFM5939j = textExtractionViewModel13.m5939j((RectF[]) arrayList23.toArray(new RectF[0]), boundaryRect);
                }
                if (rectFM5939j != null) {
                    if (rectFM5939j.width() <= f11 || rectFM5939j.height() <= f11) {
                        loggerBase.mo6509a("text padding rect's width or height may be zero, so, ignore this", new Object[0]);
                    } else {
                        cropBoundaryHolder2 = cropBoundaryHolder2;
                        cropBoundaryHolder2.f11652a = rectFM5939j;
                    }
                }
                rectFM5939j = rectF3;
            } else {
                rectFM5939j = rectF3;
            }
        } else {
            rectFM5939j = rectF3;
        }
        Context context3 = this.f11625m;
        if (context3 != null) {
            SmartCaptureSamsungAnalyticsUtils.m6196b(SamsungAnalyticsUtils.m6194a(context3, 902), "9020", selectionInfoDataMo5916f.f10202d.getLoggingType());
        }
        CropBoundaryRectController cropBoundaryRectController = this.f11623k;
        if (cropBoundaryRectController != null) {
            cropBoundaryRectController.m5891b(rectF3, rectFM5939j, (selectionMethod == SelectionMethod.SELECTION_METHOD_RESIZE_HANDLER || selectionMethod == SelectionMethod.SELECTION_METHOD_RESIZE_TEXT_HANDLER || selectionMethod == SelectionMethod.SELECTION_METHOD_RESIZE_LINE || selectionMethod == SelectionMethod.SELECTION_METHOD_DELAYED_CAPSULE) ? false : true);
        }
        RectF rectF9 = cropBoundaryHolder2.f11652a;
        RectF boundary = cropBoundaryHolder2.f11653b;
        TextExtractionViewModel textExtractionViewModel14 = this.f11618f;
        if (textExtractionViewModel14 == null) {
            AbstractC6405j.m14283k(str6);
            throw null;
        }
        if (textExtractionViewModel14.f11890j2 && selectionMethod != SelectionMethod.SELECTION_METHOD_RESIZE_TEXT_HANDLER && (cropHandlerViewModel = this.f11628p) != null) {
            cropHandlerViewModel.m5907f();
        }
        if (event.getAction() != 3) {
            Rune.f13043a.getClass();
            if (Rune.f12998D0 && selectionMethod == SelectionMethod.SELECTION_METHOD_DRAWING && textButtonManager.m5705a()) {
                TextExtractionViewModel textExtractionViewModel15 = this.f11618f;
                if (textExtractionViewModel15 == null) {
                    AbstractC6405j.m14283k(str6);
                    throw null;
                }
                RectF rectF10 = textExtractionViewModel15.f11892l2;
                if (rectF10 != null) {
                    CommonUtil.f12429a.getClass();
                    CommonUtil.m6080a(rectF10, rectF9);
                    TextExtractionViewModel textExtractionViewModel16 = this.f11618f;
                    if (textExtractionViewModel16 == null) {
                        AbstractC6405j.m14283k(str6);
                        throw null;
                    }
                    textExtractionViewModel16.f11892l2 = null;
                    CropBoundaryRectController cropBoundaryRectController2 = this.f11623k;
                    if (cropBoundaryRectController2 != null) {
                        cropBoundaryRectController2.m5891b(boundary, rectF10, false);
                    }
                    rectF9 = rectF10;
                }
            }
            if (((int) rectF9.width()) <= 0 || ((int) rectF9.height()) <= 0) {
                loggerBase.mo6509a("capsuleBoundaryRect rect's width or height may be zero, so, ignore this", new Object[0]);
            } else {
                TextData textData2 = selectionInfoDataMo5916f.f10203e;
                OverlayViewController overlayViewController3 = this.f11621i;
                if (overlayViewController3 != null) {
                    if (textData2 != null) {
                        CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6490b(new SelectionHandler$setOverlayView$1$1$1(this, textData2, boundary, null)).m6492d(new SelectionHandler$setOverlayView$1$1$2(overlayViewController3, null)), null, null, 15);
                    }
                    if (selectionMethod != SelectionMethod.SELECTION_METHOD_RESIZE_HANDLER && selectionMethod != SelectionMethod.SELECTION_METHOD_RESIZE_LINE && selectionMethod != SelectionMethod.SELECTION_METHOD_RESIZE_TEXT_HANDLER && selectionMethod != SelectionMethod.SELECTION_METHOD_MOVE && selectionMethod != SelectionMethod.SELECTION_METHOD_DELAYED_CAPSULE) {
                        int i14 = OverlayViewController.f12734l;
                        overlayViewController3.m6148e(rectF9, false);
                    }
                    OverlayViewController overlayViewController4 = this.f11621i;
                    if (overlayViewController4 != null) {
                        TextHighlightRenderer textHighlightRenderer = overlayViewController4.f12735a.f12709Q;
                        textHighlightRenderer.f12652b.clear();
                        View view = (View) textHighlightRenderer.f12651a.get();
                        if (view != null) {
                            view.invalidate();
                        }
                    }
                    ArrayList arrayList24 = new ArrayList();
                    for (Object obj8 : arrayList8) {
                        if (obj8 instanceof TextEntity) {
                            arrayList24.add(obj8);
                        }
                    }
                    if (!arrayList24.isEmpty() && arrayList24.size() == arrayList8.size() && (overlayViewController = this.f11621i) != null) {
                        AbstractC6405j.m14278f(boundary, "boundary");
                        overlayViewController.f12735a.getClass();
                    }
                }
                AiAssistSmartSelectActivity$selectionHandlerInterface$1 aiAssistSmartSelectActivity$selectionHandlerInterface$1 = this.f11616d;
                if (aiAssistSmartSelectActivity$selectionHandlerInterface$1 == null) {
                    AbstractC6405j.m14283k("selectionHandlerInterface");
                    throw null;
                }
                SelectedDataType selectedDataType4 = selectionInfoDataMo5916f.f10202d;
                TextData textData3 = selectionInfoDataMo5916f.f10203e;
                AbstractC6405j.m14278f(selectedDataType4, "selectedDataType");
                AiAssistSmartSelectActivity aiAssistSmartSelectActivity = aiAssistSmartSelectActivity$selectionHandlerInterface$1.f10427a;
                AiAssistSmartSelectActivity.Companion companion = AiAssistSmartSelectActivity.f10317q4;
                TextExtractionViewHelper textExtractionViewHelper2 = aiAssistSmartSelectActivity.m5603U().f11878Q;
                if (textExtractionViewHelper2 == null) {
                    AbstractC6405j.m14283k(str);
                    throw null;
                }
                textExtractionViewHelper2.f11846h = j12;
                aiAssistSmartSelectActivity.m5599Q().f10524c = j12;
                CapsuleUiViewModel.m5688p(aiAssistSmartSelectActivity.m5591I(), aiAssistSmartSelectActivity.f10336I3, aiAssistSmartSelectActivity.f10329F2, rectF9, selectedDataType4, textData3, j12, arrayList8);
            }
        } else {
            CropHandlerViewModel cropHandlerViewModel3 = this.f11628p;
            if (cropHandlerViewModel3 != null) {
                cropHandlerViewModel3.m5907f();
            }
            OverlayViewController overlayViewController5 = this.f11621i;
            if (overlayViewController5 != null) {
                overlayViewController5.m6150g();
            }
            CropHandlerViewModel cropHandlerViewModel4 = this.f11628p;
            if (cropHandlerViewModel4 != null) {
                RectF rectF11 = new RectF();
                CropBoundaryRectData cropBoundaryRectData = cropHandlerViewModel4.f11705d;
                cropBoundaryRectData.getClass();
                cropBoundaryRectData.f12082a = rectF11;
            }
        }
        arrayList6.clear();
        Rect rectM19436b3 = rectF5.isEmpty() ? AbstractC10177l0.m19436b(boundaryRect) : AbstractC10177l0.m19436b(rectF5);
        AiCraftLoggingManager aiCraftLoggingManager = this.f11624l;
        if (aiCraftLoggingManager != null) {
            aiCraftLoggingManager.m5958b(rectM19436b3);
        }
        Context context4 = this.f11625m;
        if (context4 != null) {
            HapticFeedbackUtils.m6371b(context4);
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m5887e(MotionEvent motionEvent) {
        TextExtractionDrawHelperWrapper textExtractionDrawHelperWrapper;
        TextExtractionDrawHelper textExtractionDrawHelper;
        try {
            try {
                TextExtractionViewModel textExtractionViewModel = this.f11618f;
                if (textExtractionViewModel == null) {
                    AbstractC6405j.m14283k("textExtractionViewModel");
                    throw null;
                }
                TextExtractionViewHelper textExtractionViewHelper = textExtractionViewModel.f11878Q;
                if (!((textExtractionViewHelper == null || (textExtractionDrawHelperWrapper = textExtractionViewHelper.f11851m) == null || (textExtractionDrawHelper = (TextExtractionDrawHelper) AbstractC10315y5.m19571a(textExtractionDrawHelperWrapper.f13442a)) == null) ? false : textExtractionDrawHelper.handleTouchEvent(motionEvent))) {
                    motionEvent.recycle();
                    return false;
                }
                int action = motionEvent.getAction();
                if (action == 0) {
                    TextExtractionViewModel textExtractionViewModel2 = this.f11618f;
                    if (textExtractionViewModel2 == null) {
                        AbstractC6405j.m14283k("textExtractionViewModel");
                        throw null;
                    }
                    textExtractionViewModel2.f11895s = AbstractC12172v.m21691l(textExtractionViewModel2.m5937h(), "\n", " ", false);
                } else if (action == 1) {
                    CapsuleUiViewModel capsuleUiViewModel = this.f11617e;
                    if (capsuleUiViewModel == null) {
                        AbstractC6405j.m14283k("capsuleUiViewModel");
                        throw null;
                    }
                    capsuleUiViewModel.m5697o();
                } else if (action == 2) {
                    CapsuleUiViewModel capsuleUiViewModel2 = this.f11617e;
                    if (capsuleUiViewModel2 == null) {
                        AbstractC6405j.m14283k("capsuleUiViewModel");
                        throw null;
                    }
                    CapsuleController capsuleController = capsuleUiViewModel2.f10823d;
                    if (capsuleController == null) {
                        AbstractC6405j.m14283k("capsuleController");
                        throw null;
                    }
                    CapsuleController.m5671d(capsuleController);
                }
                this.f11636x = true;
                motionEvent.recycle();
                return true;
            } catch (Exception e2) {
                this.f11615c.mo6509a(e2.toString(), new Object[0]);
                motionEvent.recycle();
                return false;
            }
        } catch (Throwable th2) {
            motionEvent.recycle();
            throw th2;
        }
    }
}
