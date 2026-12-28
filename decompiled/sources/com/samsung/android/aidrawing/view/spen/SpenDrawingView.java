package com.samsung.android.aidrawing.view.spen;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.share.FlowEvent;
import com.samsung.android.aidrawing.common.flow.state.StateFlowDelegate;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.common.state.ModeStateManager;
import com.samsung.android.aidrawing.common.utils.DeviceUtils;
import com.samsung.android.aidrawing.imagen.utils.BitmapProcessingUtil;
import com.samsung.android.aidrawing.view.ImageLocationInfo;
import com.samsung.android.aidrawing.view.SpenNoteDocSizeInfo;
import com.samsung.android.aidrawing.view.spen.data.PenInputMode;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.ViewTreeObserverOnGlobalLayoutListenerC3093a;
import com.samsung.android.spen.pen.SpenSettingPenInfo;
import com.samsung.android.spen.pen.document.SpenHistoryUpdateInfo;
import com.samsung.android.spen.pen.document.SpenNoteDoc;
import com.samsung.android.spen.pen.document.SpenObjectBase;
import com.samsung.android.spen.pen.document.SpenObjectStroke;
import com.samsung.android.spen.pen.document.SpenPageDoc;
import com.samsung.android.spen.pen.engine.SpenCapturePage;
import com.samsung.android.spen.pen.engine.writingview.SpenWritingView;
import com.samsung.android.spen.pen.engine.writingview.document.SpenWritingDocumentFactory;
import com.samsung.android.spen.pen.pen.SpenPenManager;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import p004a3.AbstractC0073a;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p257k3.AbstractC6317a;
import p474u9.AbstractC10177l0;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tB#\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010!\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J\u0011\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b$\u0010%¨\u0006&"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/spen/SpenDrawingView;", "Lcom/samsung/android/aidrawing/view/spen/DrawingView;", "Lcom/samsung/android/spen/pen/engine/writingview/SpenWritingView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/graphics/RectF;", "getAllObjectsOriginalRect", "()Landroid/graphics/RectF;", "getAllObjectsRect", "", "Lcom/samsung/android/spen/pen/document/SpenObjectStroke;", "getSpenObjectsList", "()Ljava/util/List;", "Lcom/samsung/android/spen/pen/SpenSettingPenInfo;", "spenInfo", "", "setSpenInfo", "(Lcom/samsung/android/spen/pen/SpenSettingPenInfo;)V", "Lcom/samsung/android/aidrawing/view/spen/data/PenInputMode;", "getInputMode", "()Lcom/samsung/android/aidrawing/view/spen/data/PenInputMode;", "mode", "setInputMode", "(Lcom/samsung/android/aidrawing/view/spen/data/PenInputMode;)V", "", "getIdentity", "()Ljava/lang/String;", "Lcom/samsung/android/spen/pen/engine/SpenCapturePage;", "getCapturePage", "()Lcom/samsung/android/spen/pen/engine/SpenCapturePage;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SpenDrawingView extends SpenWritingView implements DrawingView {

    /* JADX INFO: renamed from: H */
    public static final /* synthetic */ int f9819H = 0;

    /* JADX INFO: renamed from: a */
    public final LoggerBase f9820a;

    /* JADX INFO: renamed from: b */
    public final String f9821b;

    /* JADX INFO: renamed from: c */
    public SpenNoteDoc f9822c;

    /* JADX INFO: renamed from: d */
    public SpenPageDoc f9823d;

    /* JADX INFO: renamed from: e */
    public SpenPageDoc.HistoryListener f9824e;

    /* JADX INFO: renamed from: f */
    public final DrawingViewSizeController f9825f;

    /* JADX INFO: renamed from: s */
    public final DrawingViewTouchController f9826s;

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f9827a;

        static {
            int[] iArr = new int[PenInputMode.values().length];
            try {
                iArr[PenInputMode.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PenInputMode.MODE_ERASER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PenInputMode.MODE_WRITE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f9827a = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SpenDrawingView(Context context) {
        this(context, null);
        AbstractC6405j.m14278f(context, "context");
    }

    private final SpenCapturePage getCapturePage() {
        SpenPageDoc spenPageDoc = this.f9823d;
        if (spenPageDoc != null) {
            SpenNoteDoc spenNoteDoc = this.f9822c;
            SpenPageDoc spenPageDocAppendPage = spenNoteDoc != null ? spenNoteDoc.appendPage() : null;
            if (spenPageDocAppendPage != null) {
                spenPageDocAppendPage.copy(spenPageDoc);
            }
            if (spenPageDocAppendPage != null) {
                SpenCapturePage spenCapturePage = new SpenCapturePage(getContext());
                spenCapturePage.setPageDoc(spenPageDocAppendPage);
                return spenCapturePage;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m5131i() {
        FlowFactory.f8474a.getClass();
        StateFlowDelegate stateFlowDelegate = FlowFactory.f8475b;
        return (stateFlowDelegate.f8632Q.f8600k.f21943a.getValue() == null || stateFlowDelegate.f8632Q.f8601l.f21943a.getValue() == null) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public final Bitmap m5132a() {
        this.f9820a.m4853d(AbstractC6317a.m14163g(getWidth(), getHeight(), "captureContentSketchOnly w=", ", h="), new Object[0]);
        return captureContent(new Rect(0, 0, getWidth(), getHeight()), getWidth(), getHeight(), 17);
    }

    /* JADX INFO: renamed from: b */
    public final Bitmap m5133b() {
        SpenPageDoc spenPageDoc = this.f9823d;
        int width = spenPageDoc != null ? spenPageDoc.getWidth() : 0;
        SpenPageDoc spenPageDoc2 = this.f9823d;
        this.f9820a.m4853d(AbstractC6317a.m14163g(width, spenPageDoc2 != null ? spenPageDoc2.getHeight() : 0, "captureContentSketchOnlyByDocSize w=", ", h="), new Object[0]);
        SpenPageDoc spenPageDoc3 = this.f9823d;
        int width2 = spenPageDoc3 != null ? spenPageDoc3.getWidth() : 0;
        SpenPageDoc spenPageDoc4 = this.f9823d;
        Rect rect = new Rect(0, 0, width2, spenPageDoc4 != null ? spenPageDoc4.getHeight() : 0);
        SpenPageDoc spenPageDoc5 = this.f9823d;
        int width3 = spenPageDoc5 != null ? spenPageDoc5.getWidth() : 0;
        SpenPageDoc spenPageDoc6 = this.f9823d;
        return captureContent(rect, width3, spenPageDoc6 != null ? spenPageDoc6.getHeight() : 0, 17);
    }

    /* JADX INFO: renamed from: c */
    public final Bitmap m5134c() {
        SpenCapturePage capturePage = getCapturePage();
        Bitmap bitmapCapturePage = capturePage != null ? capturePage.capturePage(1.0f) : null;
        if (capturePage != null) {
            capturePage.close();
        }
        return bitmapCapturePage;
    }

    /* JADX INFO: renamed from: d */
    public final void m5135d() {
        ModeStateManager.f8683a.getClass();
        boolean zM4863c = ModeStateManager.m4863c();
        LoggerBase loggerBase = this.f9820a;
        if (zM4863c) {
            loggerBase.m4853d("changeColorTheme no change", new Object[0]);
            return;
        }
        DeviceUtils deviceUtils = DeviceUtils.f8709a;
        Context context = getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        deviceUtils.getClass();
        if (DeviceUtils.m4886e(context)) {
            loggerBase.m4853d("changeColorTheme COLOR_THEME_REVERSE", new Object[0]);
            setColorTheme(1);
        } else {
            loggerBase.m4853d("changeColorTheme COLOR_THEME_NORMAL", new Object[0]);
            setColorTheme(0);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m5136e() {
        this.f9820a.m4853d("clearPaper", new Object[0]);
        SpenPageDoc spenPageDoc = this.f9823d;
        if (spenPageDoc != null) {
            spenPageDoc.removeAllObject();
        }
        SpenPageDoc spenPageDoc2 = this.f9823d;
        if (spenPageDoc2 != null) {
            spenPageDoc2.commitHistory(new SpenHistoryUpdateInfo());
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m5137f() throws IOException {
        SpenNoteDoc spenNoteDoc;
        SpenPageDoc spenPageDoc;
        try {
            FlowFactory.f8474a.getClass();
            StateFlowDelegate stateFlowDelegate = FlowFactory.f8475b;
            SpenNoteDoc spenNoteDoc2 = (SpenNoteDoc) stateFlowDelegate.f8632Q.f8600k.f21943a.getValue();
            String str = this.f9821b;
            String extraDataString = spenNoteDoc2 != null ? spenNoteDoc2.getExtraDataString(str) : null;
            SpenPageDoc spenPageDoc2 = this.f9823d;
            if (!AbstractC6405j.m14274b(extraDataString, spenPageDoc2 != null ? spenPageDoc2.getExtraDataString(str) : null) && (spenPageDoc = this.f9823d) != null) {
                spenPageDoc.removeAllObject();
            }
            SpenNoteDoc spenNoteDoc3 = (SpenNoteDoc) stateFlowDelegate.f8632Q.f8600k.f21943a.getValue();
            String extraDataString2 = spenNoteDoc3 != null ? spenNoteDoc3.getExtraDataString(str) : null;
            SpenNoteDoc spenNoteDoc4 = this.f9822c;
            if (!AbstractC6405j.m14274b(extraDataString2, spenNoteDoc4 != null ? spenNoteDoc4.getExtraDataString(str) : null) && (spenNoteDoc = this.f9822c) != null) {
                spenNoteDoc.close();
            }
        } catch (Exception e2) {
            this.f9820a.m4852c(AbstractC10177l0.m19440f(e2, "clearSpenResources : "), new Object[0]);
        }
        this.f9823d = null;
        this.f9822c = null;
    }

    /* JADX INFO: renamed from: g */
    public final void m5138g() {
        Context context = getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        SpenNoteDocSizeInfo spenNoteDocSizeInfoM5128b = this.f9825f.m5128b(context);
        int i11 = spenNoteDocSizeInfoM5128b.f9530a;
        int i12 = spenNoteDocSizeInfoM5128b.f9531b;
        LoggerBase loggerBase = this.f9820a;
        loggerBase.m4853d(AbstractC6317a.m14163g(i11, i12, "createSpenDocs width=", ", height="), new Object[0]);
        Context context2 = getContext();
        AbstractC6405j.m14277e(context2, "getContext(...)");
        SpenNoteDoc spenNoteDoc = new SpenNoteDoc(context2, Math.max(100, i11), Math.max(100, i12));
        SpenPageDoc spenPageDocAppendPage = spenNoteDoc.appendPage();
        if (spenPageDocAppendPage != null) {
            spenPageDocAppendPage.setBackgroundColor(0);
        } else {
            spenPageDocAppendPage = null;
        }
        this.f9823d = spenPageDocAppendPage;
        this.f9822c = spenNoteDoc;
        String strValueOf = String.valueOf(System.currentTimeMillis());
        SpenNoteDoc spenNoteDoc2 = this.f9822c;
        String str = this.f9821b;
        if (spenNoteDoc2 != null) {
            spenNoteDoc2.setExtraDataString(str, strValueOf);
        }
        SpenPageDoc spenPageDoc = this.f9823d;
        if (spenPageDoc != null) {
            spenPageDoc.setExtraDataString(str, strValueOf);
        }
        if (i11 == 0 || i12 == 0) {
            return;
        }
        loggerBase.m4853d("saveSpenDocPage", new Object[0]);
        FlowFactory.f8474a.getClass();
        StateFlowDelegate stateFlowDelegate = FlowFactory.f8475b;
        stateFlowDelegate.f8631P.m4844y(this.f9822c);
        stateFlowDelegate.f8631P.m4845z(this.f9823d);
    }

    public RectF getAllObjectsOriginalRect() {
        SpenPageDoc spenPageDoc = this.f9823d;
        if (spenPageDoc != null) {
            return spenPageDoc.getDrawnRectOfAllObject();
        }
        return null;
    }

    public RectF getAllObjectsRect() {
        SpenPageDoc spenPageDoc = this.f9823d;
        RectF drawnRectOfAllObject = spenPageDoc != null ? spenPageDoc.getDrawnRectOfAllObject() : null;
        DrawingViewSizeController drawingViewSizeController = this.f9825f;
        drawingViewSizeController.getClass();
        if (drawnRectOfAllObject == null) {
            return null;
        }
        float f11 = drawnRectOfAllObject.left;
        float f12 = drawingViewSizeController.f9802d;
        return new RectF(f11 * f12, drawnRectOfAllObject.top * f12, drawnRectOfAllObject.right * f12, drawnRectOfAllObject.bottom * f12);
    }

    public final String getIdentity() {
        String hexString = Integer.toHexString(System.identityHashCode(this));
        AbstractC6405j.m14277e(hexString, "toHexString(...)");
        return hexString;
    }

    public PenInputMode getInputMode() {
        int toolTypeAction = getToolTypeAction(2);
        if (toolTypeAction == 0) {
            return PenInputMode.NONE;
        }
        if (toolTypeAction != 2) {
            return toolTypeAction != 7 ? PenInputMode.NONE : PenInputMode.MODE_ERASER;
        }
        return PenInputMode.MODE_WRITE;
    }

    @Override // com.samsung.android.aidrawing.view.spen.DrawingView
    public List<SpenObjectStroke> getSpenObjectsList() {
        ArrayList arrayList = new ArrayList();
        SpenPageDoc spenPageDoc = this.f9823d;
        if (spenPageDoc == null) {
            return C7339v.f30921a;
        }
        ArrayList<SpenObjectBase> objectList = spenPageDoc.getObjectList();
        if (objectList != null) {
            Iterator<SpenObjectBase> it = objectList.iterator();
            AbstractC6405j.m14277e(it, "iterator(...)");
            while (it.hasNext()) {
                SpenObjectBase next = it.next();
                AbstractC6405j.m14277e(next, "next(...)");
                SpenObjectBase spenObjectBase = next;
                if (spenObjectBase instanceof SpenObjectStroke) {
                    arrayList.add(spenObjectBase);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m5139h() {
        if (m5142l()) {
            this.f9820a.m4853d(AbstractC2834b.m8492i("hasDrawing is invalid view ", getIdentity()), new Object[0]);
            return false;
        }
        RectF allObjectsRect = getAllObjectsRect();
        return (allObjectsRect == null || allObjectsRect.isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: j */
    public final void m5140j(boolean z9) {
        LoggerBase loggerBase = this.f9820a;
        try {
            loggerBase.m4853d("initSpenDoc", new Object[0]);
            if (m5131i()) {
                m5144n();
            } else {
                m5137f();
                FlowFactory.f8474a.getClass();
                FlowFactory.f8475b.f8631P.m4833n(getContext().getResources().getConfiguration().orientation);
                m5138g();
                m5145o();
            }
            if (z9) {
                m5147q();
            }
            setDocument(SpenWritingDocumentFactory.createDocument(this.f9823d));
            m5141k();
            m5135d();
        } catch (Exception e2) {
            loggerBase.m4851b(e2, "initSpenDoc failed", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m5141k() {
        ModeStateManager.f8683a.getClass();
        if (ModeStateManager.m4865e()) {
            SpenSettingPenInfo spenSettingPenInfo = new SpenSettingPenInfo();
            spenSettingPenInfo.setColor(getResources().getColor(R.color.pen_color_black, null));
            spenSettingPenInfo.setName(SpenPenManager.SPEN_FOUNTAIN_PEN);
            spenSettingPenInfo.setSize(getContext().getResources().getDimension(R.dimen.pen_thickness_form_filling));
            spenSettingPenInfo.setPenSizeCanvasMode(SpenSettingPenInfo.PenSizeCanvasMode.AREA_BASED);
            setPenSettingInfo(spenSettingPenInfo);
        } else {
            FlowFactory.f8474a.getClass();
            StateFlowDelegate stateFlowDelegate = FlowFactory.f8475b;
            if (((Number) stateFlowDelegate.f8632Q.f8608s.f21943a.getValue()).intValue() == -1) {
                SpenSettingPenInfo spenSettingPenInfo2 = new SpenSettingPenInfo();
                spenSettingPenInfo2.setColor(getResources().getColor(R.color.pen_color_default, null));
                spenSettingPenInfo2.setName(SpenPenManager.SPEN_FOUNTAIN_PEN);
                spenSettingPenInfo2.setSize(getContext().getResources().getDimension(R.dimen.pen_thickness_form_filling));
                spenSettingPenInfo2.setPenSizeCanvasMode(SpenSettingPenInfo.PenSizeCanvasMode.AREA_BASED);
                setPenSettingInfo(spenSettingPenInfo2);
            } else {
                SpenSettingPenInfo spenSettingPenInfo3 = new SpenSettingPenInfo();
                spenSettingPenInfo3.setColor(((Number) stateFlowDelegate.f8632Q.f8608s.f21943a.getValue()).intValue());
                spenSettingPenInfo3.setName(SpenPenManager.SPEN_FOUNTAIN_PEN);
                spenSettingPenInfo3.setSize(getContext().getResources().getDimension(R.dimen.pen_thickness_form_filling));
                spenSettingPenInfo3.setPenSizeCanvasMode(SpenSettingPenInfo.PenSizeCanvasMode.AREA_BASED);
                setPenSettingInfo(spenSettingPenInfo3);
            }
        }
        FlowFactory.f8474a.getClass();
        StateFlowDelegate.Emitter emitter = FlowFactory.f8475b.f8631P;
        SpenSettingPenInfo penSettingInfo = getPenSettingInfo();
        emitter.m4825f(penSettingInfo != null ? penSettingInfo.getColor() : -1);
        SpenSettingPenInfo penSettingInfo2 = getPenSettingInfo();
        this.f9820a.m4853d("init pen color " + (penSettingInfo2 != null ? Integer.valueOf(penSettingInfo2.getColor()) : null), new Object[0]);
    }

    /* JADX INFO: renamed from: l */
    public final boolean m5142l() {
        String identity = getIdentity();
        FlowFactory.f8474a.getClass();
        return !AbstractC6405j.m14274b(identity, FlowFactory.f8475b.f8632Q.f8610u.f21943a.getValue());
    }

    /* JADX INFO: renamed from: m */
    public final boolean m5143m() {
        SpenPageDoc spenPageDoc = this.f9823d;
        return spenPageDoc != null && spenPageDoc.isUndoable();
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00e8  */
    /* JADX INFO: renamed from: n */
    public final void m5144n() {
        boolean z9;
        boolean zM5131i = m5131i();
        LoggerBase loggerBase = this.f9820a;
        if (!zM5131i) {
            loggerBase.m4853d("loadSpenDocPage spenPageDoc null", new Object[0]);
            return;
        }
        FlowFactory.f8474a.getClass();
        StateFlowDelegate stateFlowDelegate = FlowFactory.f8475b;
        this.f9822c = (SpenNoteDoc) stateFlowDelegate.f8632Q.f8600k.f21943a.getValue();
        this.f9823d = (SpenPageDoc) stateFlowDelegate.f8632Q.f8601l.f21943a.getValue();
        FlowFactory.f8476c.f8552d.m4809a(FlowEvent.LoadUndoRedoHistory.f8499a, "");
        loggerBase.m4853d(AbstractC8471a.m17545f(getSpenObjectsList().size(), "loadSpenDocPage spenObjectsListSize="), new Object[0]);
        SpenNoteDoc spenNoteDoc = this.f9822c;
        String str = this.f9821b;
        String extraDataString = spenNoteDoc != null ? spenNoteDoc.getExtraDataString(str) : null;
        SpenPageDoc spenPageDoc = this.f9823d;
        loggerBase.m4853d(AbstractC0073a.m162n("loadSpenDocPage spenNoteDoc=", extraDataString, ", spenPageDoc=", spenPageDoc != null ? spenPageDoc.getExtraDataString(str) : null), new Object[0]);
        SpenNoteDoc spenNoteDoc2 = this.f9822c;
        Integer numValueOf = spenNoteDoc2 != null ? Integer.valueOf(spenNoteDoc2.getWidth()) : null;
        SpenNoteDoc spenNoteDoc3 = this.f9822c;
        loggerBase.m4853d("loadSpenDocPage spenNoteDocWidth=" + numValueOf + ", spenNoteDocHeight=" + (spenNoteDoc3 != null ? Integer.valueOf(spenNoteDoc3.getHeight()) : null), new Object[0]);
        SpenPageDoc spenPageDoc2 = this.f9823d;
        Integer numValueOf2 = spenPageDoc2 != null ? Integer.valueOf(spenPageDoc2.getWidth()) : null;
        SpenPageDoc spenPageDoc3 = this.f9823d;
        loggerBase.m4853d("loadSpenDocPage spenPageDocWidth=" + numValueOf2 + ", spenPageDocHeight=" + (spenPageDoc3 != null ? Integer.valueOf(spenPageDoc3.getHeight()) : null), new Object[0]);
        boolean zM5143m = m5143m();
        SpenPageDoc spenPageDoc4 = this.f9823d;
        if (spenPageDoc4 != null) {
            z9 = spenPageDoc4.isRedoable();
        }
        loggerBase.m4853d("loadSpenDocPage isUndoable=" + zM5143m + ", isRedoable=" + z9, new Object[0]);
    }

    /* JADX INFO: renamed from: o */
    public final void m5145o() throws IOException {
        SpenPageDoc spenPageDoc;
        try {
            SpenPageDoc.HistoryListener historyListener = this.f9824e;
            if (historyListener == null || (spenPageDoc = this.f9823d) == null) {
                return;
            }
            spenPageDoc.addHistoryListener(historyListener);
        } catch (Exception e2) {
            this.f9820a.m4852c("registerHistoryListener err:", e2);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i11, int i12, int i13, int i14) {
        LoggerBase loggerBase = this.f9820a;
        loggerBase.m4853d(AbstractC0073a.m156h(i13, i14, ", oldh=", AbstractC2834b.m8502s("onSizeChanged w=", ", h=", ", oldw=", i11, i12)), new Object[0]);
        if (m5142l()) {
            loggerBase.m4853d(AbstractC2834b.m8492i("onSizeChanged is invalid view ", getIdentity()), new Object[0]);
            return;
        }
        super.onSizeChanged(i11, i12, i13, i14);
        loggerBase.m4853d("onSizeChanged visibility INVISIBLE", new Object[0]);
        setVisibility(4);
        m5140j(false);
        m5146p();
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0157  */
    @Override // com.samsung.android.spen.pen.engine.writingview.SpenWritingView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zContains;
        boolean zContains2;
        boolean zContains3;
        AbstractC6405j.m14278f(motionEvent, "motionEvent");
        DrawingViewTouchController drawingViewTouchController = this.f9826s;
        drawingViewTouchController.getClass();
        SpenDrawingView spenDrawingView = drawingViewTouchController.f9803a;
        MotionEventGenerator motionEventGenerator = drawingViewTouchController.f9814l;
        if (motionEvent.getPointerCount() > 1) {
            return super.onTouchEvent(motionEvent);
        }
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        ModeStateManager modeStateManager = ModeStateManager.f8683a;
        modeStateManager.getClass();
        if (ModeStateManager.m4863c()) {
            if (drawingViewTouchController.f9812j) {
                drawingViewTouchController.f9812j = false;
            } else if (!drawingViewTouchController.f9813k) {
                RectF rectF = drawingViewTouchController.f9804b;
                if (rectF == null) {
                    AbstractC6405j.m14283k("drawingViewTouchArea");
                    throw null;
                }
                zContains = rectF.contains(rawX, rawY);
            }
            zContains = true;
        } else {
            zContains = true;
        }
        if (!zContains) {
            float rawX2 = motionEvent.getRawX();
            float rawY2 = motionEvent.getRawY();
            drawingViewTouchController.f9809g = drawingViewTouchController.f9807e;
            drawingViewTouchController.f9810h = drawingViewTouchController.f9808f;
            drawingViewTouchController.f9807e = rawX2;
            drawingViewTouchController.f9808f = rawY2;
            modeStateManager.getClass();
            if (ModeStateManager.m4863c()) {
                RectF rectF2 = drawingViewTouchController.f9804b;
                if (rectF2 == null) {
                    AbstractC6405j.m14283k("drawingViewTouchArea");
                    throw null;
                }
                zContains3 = rectF2.contains(drawingViewTouchController.f9809g, drawingViewTouchController.f9810h);
            } else {
                zContains3 = true;
            }
            if (zContains3) {
                float f11 = drawingViewTouchController.f9809g - drawingViewTouchController.f9805c;
                float f12 = drawingViewTouchController.f9810h - drawingViewTouchController.f9806d;
                motionEventGenerator.getClass();
                MotionEvent motionEventM5130a = MotionEventGenerator.m5130a(motionEvent, 1, f11, f12);
                drawingViewTouchController.f9812j = true;
                spenDrawingView.dispatchTouchEvent(MotionEvent.obtain(motionEventM5130a));
            }
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            float rawX3 = motionEvent.getRawX();
            float rawY3 = motionEvent.getRawY();
            drawingViewTouchController.f9809g = rawX3;
            drawingViewTouchController.f9810h = rawY3;
            drawingViewTouchController.f9807e = rawX3;
            drawingViewTouchController.f9808f = rawY3;
            if (drawingViewTouchController.f9813k) {
                float f13 = rawX3 + drawingViewTouchController.f9805c;
                drawingViewTouchController.f9809g = f13;
                drawingViewTouchController.f9807e = f13;
                float f14 = rawY3 + drawingViewTouchController.f9806d;
                drawingViewTouchController.f9810h = f14;
                drawingViewTouchController.f9808f = f14;
                drawingViewTouchController.f9813k = false;
            }
            FlowFactory.f8474a.getClass();
            StateFlowDelegate stateFlowDelegate = FlowFactory.f8475b;
            if (stateFlowDelegate.f8632Q.f8607r.f21943a.getValue() == PenInputMode.MODE_WRITE) {
                FlowFactory.f8476c.f8552d.m4809a(FlowEvent.HideGuideText.f8492a, "");
            }
            drawingViewTouchController.f9811i = false;
            stateFlowDelegate.f8631P.m4831l(false);
        } else if (action == 1) {
            drawingViewTouchController.f9809g = -1.0f;
            drawingViewTouchController.f9810h = -1.0f;
            drawingViewTouchController.f9807e = -1.0f;
            drawingViewTouchController.f9808f = -1.0f;
            C6237f c6237f = AbstractC0899k0.f3948a;
            AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(ExecutorC6236e.f27668c), null, null, new DrawingViewTouchController$doOnActionUp$1(drawingViewTouchController, null), 3);
            drawingViewTouchController.f9811i = false;
        } else if (action == 2) {
            float rawX4 = motionEvent.getRawX();
            float rawY4 = motionEvent.getRawY();
            drawingViewTouchController.f9809g = drawingViewTouchController.f9807e;
            drawingViewTouchController.f9810h = drawingViewTouchController.f9808f;
            drawingViewTouchController.f9807e = rawX4;
            drawingViewTouchController.f9808f = rawY4;
            modeStateManager.getClass();
            if (ModeStateManager.m4863c()) {
                RectF rectF3 = drawingViewTouchController.f9804b;
                if (rectF3 == null) {
                    AbstractC6405j.m14283k("drawingViewTouchArea");
                    throw null;
                }
                zContains2 = rectF3.contains(drawingViewTouchController.f9809g, drawingViewTouchController.f9810h);
            } else {
                zContains2 = true;
            }
            if (!zContains2) {
                float f15 = drawingViewTouchController.f9807e - drawingViewTouchController.f9805c;
                float f16 = drawingViewTouchController.f9808f - drawingViewTouchController.f9806d;
                motionEventGenerator.getClass();
                MotionEvent motionEventM5130a2 = MotionEventGenerator.m5130a(motionEvent, 0, f15, f16);
                drawingViewTouchController.f9813k = true;
                spenDrawingView.dispatchTouchEvent(MotionEvent.obtain(motionEventM5130a2));
                return true;
            }
            if (ModeStateManager.m4865e()) {
                float f17 = drawingViewTouchController.f9807e;
                float f18 = drawingViewTouchController.f9808f;
                FlowFactory.f8474a.getClass();
                StateFlowDelegate stateFlowDelegate2 = FlowFactory.f8475b;
                Rect rect = (Rect) stateFlowDelegate2.f8632Q.f8582C.f21943a.getValue();
                if (!drawingViewTouchController.f9811i && f17 > rect.left && f17 < rect.right && f18 > rect.top && f18 < rect.bottom && ModeStateManager.m4861a() && stateFlowDelegate2.f8632Q.f8607r.f21943a.getValue() == PenInputMode.MODE_WRITE) {
                    stateFlowDelegate2.f8631P.m4831l(true);
                    FlowFactory.f8476c.f8552d.m4809a(FlowEvent.HideFooterView.f8490a, "");
                    drawingViewTouchController.f9811i = true;
                }
            }
        } else if (action == 3) {
            drawingViewTouchController.f9809g = -1.0f;
            drawingViewTouchController.f9810h = -1.0f;
            drawingViewTouchController.f9807e = -1.0f;
            drawingViewTouchController.f9808f = -1.0f;
            C6237f c6237f2 = AbstractC0899k0.f3948a;
            AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(ExecutorC6236e.f27668c), null, null, new DrawingViewTouchController$doOnActionUp$1(drawingViewTouchController, null), 3);
            drawingViewTouchController.f9811i = false;
        }
        return super.onTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: p */
    public final void m5146p() {
        float width;
        float height;
        Context context = getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        DrawingViewSizeController drawingViewSizeController = this.f9825f;
        LoggerBase loggerBase = drawingViewSizeController.f9800b;
        SpenDrawingView spenDrawingView = drawingViewSizeController.f9799a;
        SpenNoteDocSizeInfo spenNoteDocSizeInfoM5128b = drawingViewSizeController.m5128b(context);
        int i11 = spenNoteDocSizeInfoM5128b.f9531b;
        int i12 = spenNoteDocSizeInfoM5128b.f9530a;
        ModeStateManager.f8683a.getClass();
        if (ModeStateManager.m4863c()) {
            width = (spenDrawingView.getWidth() - i12) / 2;
            height = (spenDrawingView.getHeight() - i11) / 2;
        } else {
            width = 0.0f;
            height = 0.0f;
        }
        loggerBase.m4853d(AbstractC6317a.m14163g(spenDrawingView.getWidth(), spenDrawingView.getHeight(), "spenDrawingView size width = ", "/height = "), new Object[0]);
        loggerBase.m4853d("spenNoteDocSizeInfo size width = " + i12 + "/ height = " + i11, new Object[0]);
        loggerBase.m4853d("doc LocationOnScreen docScreenPosX = " + width + "/ docScreenPosY = " + height, new Object[0]);
        ImageLocationInfo imageLocationInfo = new ImageLocationInfo(width, height, i12, i11);
        FlowFactory.f8474a.getClass();
        FlowFactory.f8475b.f8631P.m4814D(imageLocationInfo);
        DrawingViewTouchController drawingViewTouchController = this.f9826s;
        drawingViewTouchController.m5129a();
        drawingViewTouchController.f9803a.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC3093a(3, drawingViewTouchController));
        float f11 = i12;
        float f12 = i11;
        SpenNoteDoc spenNoteDoc = this.f9822c;
        float width2 = spenNoteDoc != null ? spenNoteDoc.getWidth() : 1.0f;
        SpenNoteDoc spenNoteDoc2 = this.f9822c;
        float fMin = Math.min(f11 / width2, f12 / (spenNoteDoc2 != null ? spenNoteDoc2.getHeight() : 1.0f));
        drawingViewSizeController.f9802d = fMin;
        drawingViewSizeController.f9800b.m4853d("setResizeRatio setResizeRatio=" + fMin, new Object[0]);
        setContentScale(drawingViewSizeController.f9802d);
        if (ModeStateManager.m4863c()) {
            FlowFactory.f8476c.f8552d.m4809a(FlowEvent.UpdateSgeGuideViewPos.f8544a, "");
        }
        FlowFactory.f8476c.f8552d.m4809a(FlowEvent.ShowRootView.f8527a, "");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: q */
    public final void m5147q() {
        ModeStateManager.f8683a.getClass();
        boolean zM4865e = ModeStateManager.m4865e();
        LoggerBase loggerBase = this.f9820a;
        if (!zM4865e) {
            SpenPageDoc spenPageDoc = this.f9823d;
            if (spenPageDoc != null) {
                FlowFactory.f8474a.getClass();
                spenPageDoc.setVolatileBackgroundImage((Bitmap) FlowFactory.f8475b.f8632Q.f8593d.f21943a.getValue());
            }
            SpenPageDoc spenPageDoc2 = this.f9823d;
            if (spenPageDoc2 != null) {
                spenPageDoc2.setBackgroundImageMode(1);
            }
            SpenPageDoc spenPageDoc3 = this.f9823d;
            Integer numValueOf = spenPageDoc3 != null ? Integer.valueOf(spenPageDoc3.getWidth()) : null;
            SpenPageDoc spenPageDoc4 = this.f9823d;
            loggerBase.m4853d("updateBackground spenPageDocW=" + numValueOf + ", spenPageDocH=" + (spenPageDoc4 != null ? Integer.valueOf(spenPageDoc4.getHeight()) : null), new Object[0]);
            SpenPageDoc spenPageDoc5 = this.f9823d;
            setContentBackgroundBitmap(spenPageDoc5 != null ? spenPageDoc5.getBackgroundImage() : null, 6, 0, 0, true);
            return;
        }
        SpenPageDoc spenPageDoc6 = this.f9823d;
        Integer numValueOf2 = spenPageDoc6 != null ? Integer.valueOf(spenPageDoc6.getWidth()) : null;
        SpenPageDoc spenPageDoc7 = this.f9823d;
        loggerBase.m4853d("resetBackground spenPageDocW=" + numValueOf2 + ", spenPageDocH=" + (spenPageDoc7 != null ? Integer.valueOf(spenPageDoc7.getHeight()) : null), new Object[0]);
        SpenPageDoc spenPageDoc8 = this.f9823d;
        if (spenPageDoc8 != null) {
            BitmapProcessingUtil bitmapProcessingUtil = BitmapProcessingUtil.f9315a;
            int width = spenPageDoc8.getWidth();
            int height = spenPageDoc8.getHeight();
            bitmapProcessingUtil.getClass();
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
            new Canvas(bitmapCreateBitmap).drawColor(0);
            spenPageDoc8.setVolatileBackgroundImage(bitmapCreateBitmap);
            setContentBackgroundBitmap(spenPageDoc8.getBackgroundImage(), 0, 0, 0, true);
        }
    }

    public void setInputMode(PenInputMode mode) {
        AbstractC6405j.m14278f(mode, "mode");
        int i11 = WhenMappings.f9827a[mode.ordinal()];
        if (i11 == 1) {
            setToolTypeAction(1, 0);
            setToolTypeAction(2, 0);
            setToolTypeAction(3, 0);
        } else if (i11 == 2) {
            setToolTypeAction(1, 8);
            setToolTypeAction(2, 8);
            setToolTypeAction(3, 8);
        } else {
            if (i11 != 3) {
                return;
            }
            setToolTypeAction(1, 2);
            setToolTypeAction(2, 2);
            setToolTypeAction(3, 2);
        }
    }

    public void setSpenInfo(SpenSettingPenInfo spenInfo) {
        AbstractC6405j.m14278f(spenInfo, "spenInfo");
        setPenSettingInfo(spenInfo);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SpenDrawingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        AbstractC6405j.m14278f(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpenDrawingView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        AbstractC6405j.m14278f(context, "context");
        Logger.f8663a.getClass();
        this.f9820a = Logger.Companion.m4849a("SpenDrawingView");
        this.f9821b = "timeId";
        Context context2 = getContext();
        AbstractC6405j.m14277e(context2, "getContext(...)");
        this.f9825f = new DrawingViewSizeController(context2, this);
        this.f9826s = new DrawingViewTouchController(this);
    }
}
