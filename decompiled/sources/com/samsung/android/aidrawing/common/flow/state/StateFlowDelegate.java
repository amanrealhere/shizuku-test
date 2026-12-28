package com.samsung.android.aidrawing.common.flow.state;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.ViewGroup;
import com.samsung.android.aidrawing.common.data.PanelState;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.share.FlowEvent;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.view.ImageLocationInfo;
import com.samsung.android.aidrawing.view.SpenNoteDocSizeInfo;
import com.samsung.android.aidrawing.view.spen.data.PenInputMode;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.spen.pen.document.SpenNoteDoc;
import com.samsung.android.spen.pen.document.SpenPageDoc;
import java.util.ArrayDeque;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import p004a3.AbstractC0073a;
import p131ey.AbstractC4374e1;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/state/StateFlowDelegate;", "", "<init>", "()V", "Emitter", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class StateFlowDelegate {

    /* JADX INFO: renamed from: A */
    public final AdStateFlow.IsFolded f8616A;

    /* JADX INFO: renamed from: B */
    public final AdStateFlow.InitialOrientation f8617B;

    /* JADX INFO: renamed from: C */
    public final AdStateFlow.UiModeNight f8618C;

    /* JADX INFO: renamed from: D */
    public final AdStateFlow.IsLoading f8619D;

    /* JADX INFO: renamed from: E */
    public final AdStateFlow.TransparencyValue f8620E;

    /* JADX INFO: renamed from: F */
    public final AdStateFlow.FooterLayoutRect f8621F;

    /* JADX INFO: renamed from: G */
    public final AdStateFlow.HideFooterByDrawing f8622G;

    /* JADX INFO: renamed from: H */
    public final AdStateFlow.DrawingActivityLayoutParams f8623H;

    /* JADX INFO: renamed from: I */
    public final AdStateFlow.NeedLightColor f8624I;

    /* JADX INFO: renamed from: J */
    public final AdStateFlow.DrawingMode f8625J;

    /* JADX INFO: renamed from: K */
    public final AdStateFlow.IsTopOrLeftMode f8626K;

    /* JADX INFO: renamed from: L */
    public final AdStateFlow.DebugMode f8627L;

    /* JADX INFO: renamed from: M */
    public final AdStateFlow.Description f8628M;

    /* JADX INFO: renamed from: N */
    public final AdStateFlow.StyleCommandForDebug f8629N;

    /* JADX INFO: renamed from: O */
    public final AdStateFlow.NegativeCommandForDebug f8630O;

    /* JADX INFO: renamed from: P */
    public final Emitter f8631P;

    /* JADX INFO: renamed from: Q */
    public final StateFlow f8632Q;

    /* JADX INFO: renamed from: a */
    public final LoggerBase f8633a;

    /* JADX INFO: renamed from: b */
    public final AdStateFlow.WrittenText f8634b;

    /* JADX INFO: renamed from: c */
    public final AdStateFlow.MaskedRect f8635c;

    /* JADX INFO: renamed from: d */
    public final AdStateFlow.MaskedImage f8636d;

    /* JADX INFO: renamed from: e */
    public final AdStateFlow.PreloadImage f8637e;

    /* JADX INFO: renamed from: f */
    public final AdStateFlow.ResultImage f8638f;

    /* JADX INFO: renamed from: g */
    public final AdStateFlow.ResultImageList f8639g;

    /* JADX INFO: renamed from: h */
    public final AdStateFlow.OriginBitmap f8640h;

    /* JADX INFO: renamed from: i */
    public final AdStateFlow.OriginRevealImage f8641i;

    /* JADX INFO: renamed from: j */
    public final AdStateFlow.CurrentResultMode f8642j;

    /* JADX INFO: renamed from: k */
    public final AdStateFlow.CurrentPageIndex f8643k;

    /* JADX INFO: renamed from: l */
    public final AdStateFlow.PenStrokes f8644l;

    /* JADX INFO: renamed from: m */
    public final AdStateFlow.OriginSpenNoteDoc f8645m;

    /* JADX INFO: renamed from: n */
    public final AdStateFlow.OriginSpenPageDoc f8646n;

    /* JADX INFO: renamed from: o */
    public final AdStateFlow.OriginSpenHistoryUndo f8647o;

    /* JADX INFO: renamed from: p */
    public final AdStateFlow.OriginSpenHistoryRedo f8648p;

    /* JADX INFO: renamed from: q */
    public final AdStateFlow.GenerateWithGemini f8649q;

    /* JADX INFO: renamed from: r */
    public final AdStateFlow.ImageStyle f8650r;

    /* JADX INFO: renamed from: s */
    public final AdStateFlow.ResultImageLocation f8651s;

    /* JADX INFO: renamed from: t */
    public final AdStateFlow.HasDrawing f8652t;

    /* JADX INFO: renamed from: u */
    public final AdStateFlow.CurrentInputMode f8653u;

    /* JADX INFO: renamed from: v */
    public final AdStateFlow.CurrentPenColor f8654v;

    /* JADX INFO: renamed from: w */
    public final AdStateFlow.NoteDocSize f8655w;

    /* JADX INFO: renamed from: x */
    public final AdStateFlow.CurrentSpenDrawingViewIdentity f8656x;

    /* JADX INFO: renamed from: y */
    public final AdStateFlow.InitialNoteDocOrientation f8657y;

    /* JADX INFO: renamed from: z */
    public final AdStateFlow.CurrentPanelState f8658z;

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/state/StateFlowDelegate$Emitter;", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public final class Emitter {
        public Emitter() {
        }

        /* JADX INFO: renamed from: A */
        public final void m4811A(List event) {
            AbstractC6405j.m14278f(event, "event");
            List listM15762v0 = AbstractC7332o.m15762v0(event);
            StateFlowDelegate stateFlowDelegate = StateFlowDelegate.this;
            stateFlowDelegate.f8633a.m4853d("emitStrokes", new Object[0]);
            stateFlowDelegate.f8644l.mo4803e(listM15762v0);
        }

        /* JADX INFO: renamed from: B */
        public final void m4812B(Bitmap bitmap) {
            StateFlowDelegate stateFlowDelegate = StateFlowDelegate.this;
            AdStateFlow.PreloadImage preloadImage = stateFlowDelegate.f8637e;
            LoggerBase loggerBase = stateFlowDelegate.f8633a;
            loggerBase.m4853d("emit PreloadImage", new Object[0]);
            if (bitmap == null) {
                preloadImage.mo4803e(null);
                return;
            }
            loggerBase.m4853d(AbstractC6317a.m14163g(bitmap.getWidth(), bitmap.getHeight(), "emit PreloadImage w=", ", h="), new Object[0]);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap);
            AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
            preloadImage.mo4803e(bitmapCreateBitmap);
        }

        /* JADX INFO: renamed from: C */
        public final void m4813C(List list) {
            List listM15762v0 = AbstractC7332o.m15762v0(list);
            StateFlowDelegate stateFlowDelegate = StateFlowDelegate.this;
            stateFlowDelegate.f8633a.m4853d(AbstractC8471a.m17545f(list.size(), "emit ResultImageList: "), new Object[0]);
            stateFlowDelegate.f8639g.mo4803e(listM15762v0);
        }

        /* JADX INFO: renamed from: D */
        public final void m4814D(ImageLocationInfo imageLocationInfo) {
            int i11 = imageLocationInfo.f9520a;
            int i12 = imageLocationInfo.f9521b;
            float f11 = imageLocationInfo.f9522c;
            float f12 = imageLocationInfo.f9523d;
            ImageLocationInfo imageLocationInfo2 = new ImageLocationInfo(f11, f12, i11, i12);
            StateFlowDelegate stateFlowDelegate = StateFlowDelegate.this;
            LoggerBase loggerBase = stateFlowDelegate.f8633a;
            StringBuilder sbM8502s = AbstractC2834b.m8502s("emit emitResultImageLocation = ", " ", " ", i11, i12);
            sbM8502s.append(f11);
            sbM8502s.append(" ");
            sbM8502s.append(f12);
            loggerBase.m4853d(sbM8502s.toString(), new Object[0]);
            stateFlowDelegate.f8651s.mo4803e(imageLocationInfo2);
        }

        /* JADX INFO: renamed from: E */
        public final void m4815E(Bitmap bitmap) {
            StateFlowDelegate stateFlowDelegate = StateFlowDelegate.this;
            AdStateFlow.ResultImage resultImage = stateFlowDelegate.f8638f;
            LoggerBase loggerBase = stateFlowDelegate.f8633a;
            loggerBase.m4853d("emit ResultImage", new Object[0]);
            if (bitmap == null) {
                resultImage.mo4803e(null);
                return;
            }
            loggerBase.m4853d(AbstractC6317a.m14163g(bitmap.getWidth(), bitmap.getHeight(), "emit ResultImage w=", ", h="), new Object[0]);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap);
            AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
            resultImage.mo4803e(bitmapCreateBitmap);
        }

        /* JADX INFO: renamed from: F */
        public final void m4816F(String str) {
            char[] charArray = str.toCharArray();
            AbstractC6405j.m14277e(charArray, "toCharArray(...)");
            String str2 = new String(charArray);
            StateFlowDelegate stateFlowDelegate = StateFlowDelegate.this;
            stateFlowDelegate.f8633a.m4853d("emit styleCommand = ".concat(str2), new Object[0]);
            stateFlowDelegate.f8629N.mo4803e(str2);
        }

        /* JADX INFO: renamed from: G */
        public final void m4817G(int i11) {
            StateFlowDelegate stateFlowDelegate = StateFlowDelegate.this;
            stateFlowDelegate.f8633a.m4853d(AbstractC8471a.m17545f(i11, "emit transparencyValue = "), new Object[0]);
            stateFlowDelegate.f8620E.mo4803e(Integer.valueOf(i11));
        }

        /* JADX INFO: renamed from: H */
        public final void m4818H(boolean z9) {
            StateFlowDelegate stateFlowDelegate = StateFlowDelegate.this;
            stateFlowDelegate.f8633a.m4853d(AbstractC0073a.m164p("emit uiModeNight = ", z9), new Object[0]);
            stateFlowDelegate.f8618C.mo4803e(Boolean.valueOf(z9));
        }

        /* JADX INFO: renamed from: I */
        public final void m4819I() {
            char[] charArray = "".toCharArray();
            AbstractC6405j.m14277e(charArray, "toCharArray(...)");
            String str = new String(charArray);
            StateFlowDelegate stateFlowDelegate = StateFlowDelegate.this;
            stateFlowDelegate.f8633a.m4853d("emitWrittenText: ".concat(str), new Object[0]);
            stateFlowDelegate.f8634b.mo4803e(str);
        }

        /* JADX INFO: renamed from: a */
        public final void m4820a(ViewGroup.LayoutParams layoutParams) {
            StateFlowDelegate stateFlowDelegate = StateFlowDelegate.this;
            stateFlowDelegate.f8633a.m4853d("emit ActivityLayoutParams", new Object[0]);
            stateFlowDelegate.f8623H.mo4803e(layoutParams);
        }

        /* JADX INFO: renamed from: b */
        public final void m4821b(PenInputMode event) {
            AbstractC6405j.m14278f(event, "event");
            StateFlowDelegate stateFlowDelegate = StateFlowDelegate.this;
            stateFlowDelegate.f8633a.m4853d("emit CurrentInputMode = " + event, new Object[0]);
            stateFlowDelegate.f8653u.mo4803e(event);
        }

        /* JADX INFO: renamed from: c */
        public final void m4822c(int i11) {
            StateFlowDelegate stateFlowDelegate = StateFlowDelegate.this;
            stateFlowDelegate.f8633a.m4853d(AbstractC8471a.m17545f(i11, "emit CurrentMode = "), new Object[0]);
            stateFlowDelegate.f8642j.mo4803e(Integer.valueOf(i11));
            FlowFactory.f8474a.getClass();
            FlowFactory.f8476c.f8552d.m4809a(FlowEvent.UpdateDrawableArea.f8538a, "");
        }

        /* JADX INFO: renamed from: d */
        public final void m4823d(int i11) {
            StateFlowDelegate stateFlowDelegate = StateFlowDelegate.this;
            stateFlowDelegate.f8633a.m4853d(AbstractC8471a.m17545f(i11, "emit CurrentPageIndex = "), new Object[0]);
            stateFlowDelegate.f8643k.mo4803e(Integer.valueOf(i11));
        }

        /* JADX INFO: renamed from: e */
        public final void m4824e(PanelState event) {
            AbstractC6405j.m14278f(event, "event");
            StateFlowDelegate stateFlowDelegate = StateFlowDelegate.this;
            stateFlowDelegate.f8633a.m4853d("emit CurrentPanelState = " + event, new Object[0]);
            stateFlowDelegate.f8658z.mo4803e(event);
        }

        /* JADX INFO: renamed from: f */
        public final void m4825f(int i11) {
            StateFlowDelegate stateFlowDelegate = StateFlowDelegate.this;
            stateFlowDelegate.f8633a.m4853d(AbstractC8471a.m17545f(i11, "emit CurrentPenColor = "), new Object[0]);
            stateFlowDelegate.f8654v.mo4803e(Integer.valueOf(i11));
        }

        /* JADX INFO: renamed from: g */
        public final void m4826g(boolean z9) {
            StateFlowDelegate stateFlowDelegate = StateFlowDelegate.this;
            stateFlowDelegate.f8633a.m4853d(AbstractC0073a.m164p("emit DebugMode = ", z9), new Object[0]);
            stateFlowDelegate.f8627L.mo4803e(Boolean.valueOf(z9));
        }

        /* JADX INFO: renamed from: h */
        public final void m4827h(String event) {
            AbstractC6405j.m14278f(event, "event");
            char[] charArray = event.toCharArray();
            AbstractC6405j.m14277e(charArray, "toCharArray(...)");
            String str = new String(charArray);
            StateFlowDelegate stateFlowDelegate = StateFlowDelegate.this;
            stateFlowDelegate.f8633a.m4853d("emit description = ".concat(str), new Object[0]);
            stateFlowDelegate.f8628M.mo4803e(str);
        }

        /* JADX INFO: renamed from: i */
        public final void m4828i(boolean z9) {
            StateFlowDelegate stateFlowDelegate = StateFlowDelegate.this;
            stateFlowDelegate.f8633a.m4853d(AbstractC0073a.m164p("emit Gemini Flag = ", z9), new Object[0]);
            stateFlowDelegate.f8649q.mo4803e(Boolean.valueOf(z9));
        }

        /* JADX INFO: renamed from: j */
        public final void m4829j(Rect rect) {
            Rect rect2 = new Rect(rect.left, rect.top, rect.right, rect.bottom);
            StateFlowDelegate stateFlowDelegate = StateFlowDelegate.this;
            stateFlowDelegate.f8633a.m4853d(AbstractC6317a.m14164h(rect2, "emit footerLayoutRect = "), new Object[0]);
            stateFlowDelegate.f8621F.mo4803e(rect2);
        }

        /* JADX INFO: renamed from: k */
        public final void m4830k(boolean z9) {
            StateFlowDelegate stateFlowDelegate = StateFlowDelegate.this;
            stateFlowDelegate.f8633a.m4853d(AbstractC0073a.m164p("emit HasDrawing = ", z9), new Object[0]);
            stateFlowDelegate.f8652t.mo4803e(Boolean.valueOf(z9));
        }

        /* JADX INFO: renamed from: l */
        public final void m4831l(boolean z9) {
            StateFlowDelegate stateFlowDelegate = StateFlowDelegate.this;
            stateFlowDelegate.f8633a.m4853d(AbstractC0073a.m164p("emit HideFooterByDrawing = ", z9), new Object[0]);
            stateFlowDelegate.f8622G.mo4803e(Boolean.valueOf(z9));
        }

        /* JADX INFO: renamed from: m */
        public final void m4832m() {
            char[] charArray = "".toCharArray();
            AbstractC6405j.m14277e(charArray, "toCharArray(...)");
            String str = new String(charArray);
            StateFlowDelegate stateFlowDelegate = StateFlowDelegate.this;
            stateFlowDelegate.f8633a.m4853d("emit ImageStyle = ".concat(str), new Object[0]);
            stateFlowDelegate.f8650r.mo4803e(str);
        }

        /* JADX INFO: renamed from: n */
        public final void m4833n(int i11) {
            StateFlowDelegate stateFlowDelegate = StateFlowDelegate.this;
            stateFlowDelegate.f8633a.m4853d(AbstractC8471a.m17545f(i11, "emit initial notedoc orientation = "), new Object[0]);
            stateFlowDelegate.f8657y.mo4803e(Integer.valueOf(i11));
        }

        /* JADX INFO: renamed from: o */
        public final void m4834o(int i11) {
            StateFlowDelegate stateFlowDelegate = StateFlowDelegate.this;
            stateFlowDelegate.f8633a.m4853d(AbstractC8471a.m17545f(i11, "emit initial orientation = "), new Object[0]);
            stateFlowDelegate.f8617B.mo4803e(Integer.valueOf(i11));
        }

        /* JADX INFO: renamed from: p */
        public final void m4835p(boolean z9) {
            StateFlowDelegate stateFlowDelegate = StateFlowDelegate.this;
            stateFlowDelegate.f8633a.m4853d(AbstractC0073a.m164p("emit isFolded = ", z9), new Object[0]);
            stateFlowDelegate.f8616A.mo4803e(Boolean.valueOf(z9));
        }

        /* JADX INFO: renamed from: q */
        public final void m4836q(boolean z9) {
            StateFlowDelegate stateFlowDelegate = StateFlowDelegate.this;
            stateFlowDelegate.f8633a.m4853d(AbstractC0073a.m164p("emit isLoading = ", z9), new Object[0]);
            stateFlowDelegate.f8619D.mo4803e(Boolean.valueOf(z9));
        }

        /* JADX INFO: renamed from: r */
        public final void m4837r(Bitmap bitmap) {
            StateFlowDelegate stateFlowDelegate = StateFlowDelegate.this;
            AdStateFlow.MaskedImage maskedImage = stateFlowDelegate.f8636d;
            stateFlowDelegate.f8633a.m4853d("emit MaskedImage", new Object[0]);
            if (bitmap == null) {
                maskedImage.mo4803e(null);
                return;
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap);
            AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
            maskedImage.mo4803e(bitmapCreateBitmap);
        }

        /* JADX INFO: renamed from: s */
        public final void m4838s(boolean z9) {
            StateFlowDelegate stateFlowDelegate = StateFlowDelegate.this;
            stateFlowDelegate.f8633a.m4853d(AbstractC0073a.m164p("emit needLightColor = ", z9), new Object[0]);
            stateFlowDelegate.f8624I.mo4803e(Boolean.valueOf(z9));
        }

        /* JADX INFO: renamed from: t */
        public final void m4839t(String str) {
            char[] charArray = str.toCharArray();
            AbstractC6405j.m14277e(charArray, "toCharArray(...)");
            String str2 = new String(charArray);
            StateFlowDelegate stateFlowDelegate = StateFlowDelegate.this;
            stateFlowDelegate.f8633a.m4853d("emit negativeCommand = ".concat(str2), new Object[0]);
            stateFlowDelegate.f8630O.mo4803e(str2);
        }

        /* JADX INFO: renamed from: u */
        public final void m4840u(SpenNoteDocSizeInfo spenNoteDocSizeInfo) {
            int i11 = spenNoteDocSizeInfo.f9530a;
            int i12 = spenNoteDocSizeInfo.f9531b;
            SpenNoteDocSizeInfo spenNoteDocSizeInfo2 = new SpenNoteDocSizeInfo(i11, i12);
            StateFlowDelegate stateFlowDelegate = StateFlowDelegate.this;
            stateFlowDelegate.f8633a.m4853d(AbstractC6317a.m14163g(i11, i12, "emit emitNoteDocSize = ", ","), new Object[0]);
            stateFlowDelegate.f8655w.mo4803e(spenNoteDocSizeInfo2);
        }

        /* JADX INFO: renamed from: v */
        public final void m4841v(Bitmap bitmap) {
            StateFlowDelegate stateFlowDelegate = StateFlowDelegate.this;
            AdStateFlow.OriginBitmap originBitmap = stateFlowDelegate.f8640h;
            stateFlowDelegate.f8633a.m4853d("emit OriginBitmap", new Object[0]);
            if (bitmap == null) {
                originBitmap.mo4803e(null);
                return;
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap);
            AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
            originBitmap.mo4803e(bitmapCreateBitmap);
        }

        /* JADX INFO: renamed from: w */
        public final void m4842w(ArrayDeque arrayDeque) {
            StateFlowDelegate stateFlowDelegate = StateFlowDelegate.this;
            stateFlowDelegate.f8633a.m4853d("emitOriginSpenHistoryRedo", new Object[0]);
            stateFlowDelegate.f8648p.mo4803e(arrayDeque);
        }

        /* JADX INFO: renamed from: x */
        public final void m4843x(ArrayDeque arrayDeque) {
            StateFlowDelegate stateFlowDelegate = StateFlowDelegate.this;
            stateFlowDelegate.f8633a.m4853d("emitOriginSpenHistoryUndo", new Object[0]);
            stateFlowDelegate.f8647o.mo4803e(arrayDeque);
        }

        /* JADX INFO: renamed from: y */
        public final void m4844y(SpenNoteDoc spenNoteDoc) {
            StateFlowDelegate stateFlowDelegate = StateFlowDelegate.this;
            stateFlowDelegate.f8633a.m4853d("emitOriginSpenNoteDoc", new Object[0]);
            stateFlowDelegate.f8645m.mo4803e(spenNoteDoc);
        }

        /* JADX INFO: renamed from: z */
        public final void m4845z(SpenPageDoc spenPageDoc) {
            StateFlowDelegate stateFlowDelegate = StateFlowDelegate.this;
            stateFlowDelegate.f8633a.m4853d("emitOriginSpenPageDoc", new Object[0]);
            stateFlowDelegate.f8646n.mo4803e(spenPageDoc);
        }
    }

    public StateFlowDelegate() {
        Logger.f8663a.getClass();
        this.f8633a = Logger.Companion.m4849a("StateFlow");
        AdStateFlow.WrittenText writtenText = new AdStateFlow.WrittenText();
        this.f8634b = writtenText;
        AdStateFlow.MaskedRect maskedRect = new AdStateFlow.MaskedRect();
        this.f8635c = maskedRect;
        AdStateFlow.MaskedImage maskedImage = new AdStateFlow.MaskedImage();
        this.f8636d = maskedImage;
        AdStateFlow.PreloadImage preloadImage = new AdStateFlow.PreloadImage();
        this.f8637e = preloadImage;
        AdStateFlow.ResultImage resultImage = new AdStateFlow.ResultImage();
        this.f8638f = resultImage;
        AdStateFlow.ResultImageList resultImageList = new AdStateFlow.ResultImageList();
        this.f8639g = resultImageList;
        AdStateFlow.OriginBitmap originBitmap = new AdStateFlow.OriginBitmap();
        this.f8640h = originBitmap;
        this.f8641i = new AdStateFlow.OriginRevealImage();
        AdStateFlow.CurrentResultMode currentResultMode = new AdStateFlow.CurrentResultMode();
        this.f8642j = currentResultMode;
        AdStateFlow.CurrentPageIndex currentPageIndex = new AdStateFlow.CurrentPageIndex();
        this.f8643k = currentPageIndex;
        this.f8644l = new AdStateFlow.PenStrokes();
        AdStateFlow.OriginSpenNoteDoc originSpenNoteDoc = new AdStateFlow.OriginSpenNoteDoc();
        this.f8645m = originSpenNoteDoc;
        AdStateFlow.OriginSpenPageDoc originSpenPageDoc = new AdStateFlow.OriginSpenPageDoc();
        this.f8646n = originSpenPageDoc;
        AdStateFlow.OriginSpenHistoryUndo originSpenHistoryUndo = new AdStateFlow.OriginSpenHistoryUndo();
        this.f8647o = originSpenHistoryUndo;
        AdStateFlow.OriginSpenHistoryRedo originSpenHistoryRedo = new AdStateFlow.OriginSpenHistoryRedo();
        this.f8648p = originSpenHistoryRedo;
        this.f8649q = new AdStateFlow.GenerateWithGemini();
        AdStateFlow.ImageStyle imageStyle = new AdStateFlow.ImageStyle();
        this.f8650r = imageStyle;
        AdStateFlow.ResultImageLocation resultImageLocation = new AdStateFlow.ResultImageLocation();
        this.f8651s = resultImageLocation;
        AdStateFlow.HasDrawing hasDrawing = new AdStateFlow.HasDrawing();
        this.f8652t = hasDrawing;
        AdStateFlow.CurrentInputMode currentInputMode = new AdStateFlow.CurrentInputMode();
        this.f8653u = currentInputMode;
        AdStateFlow.CurrentPenColor currentPenColor = new AdStateFlow.CurrentPenColor();
        this.f8654v = currentPenColor;
        AdStateFlow.NoteDocSize noteDocSize = new AdStateFlow.NoteDocSize();
        this.f8655w = noteDocSize;
        AdStateFlow.CurrentSpenDrawingViewIdentity currentSpenDrawingViewIdentity = new AdStateFlow.CurrentSpenDrawingViewIdentity();
        this.f8656x = currentSpenDrawingViewIdentity;
        AdStateFlow.InitialNoteDocOrientation initialNoteDocOrientation = new AdStateFlow.InitialNoteDocOrientation();
        this.f8657y = initialNoteDocOrientation;
        AdStateFlow.CurrentPanelState currentPanelState = new AdStateFlow.CurrentPanelState();
        this.f8658z = currentPanelState;
        AdStateFlow.IsFolded isFolded = new AdStateFlow.IsFolded();
        this.f8616A = isFolded;
        AdStateFlow.InitialOrientation initialOrientation = new AdStateFlow.InitialOrientation();
        this.f8617B = initialOrientation;
        AdStateFlow.UiModeNight uiModeNight = new AdStateFlow.UiModeNight();
        this.f8618C = uiModeNight;
        AdStateFlow.IsLoading isLoading = new AdStateFlow.IsLoading();
        this.f8619D = isLoading;
        AdStateFlow.TransparencyValue transparencyValue = new AdStateFlow.TransparencyValue();
        this.f8620E = transparencyValue;
        AdStateFlow.FooterLayoutRect footerLayoutRect = new AdStateFlow.FooterLayoutRect();
        this.f8621F = footerLayoutRect;
        AdStateFlow.HideFooterByDrawing hideFooterByDrawing = new AdStateFlow.HideFooterByDrawing();
        this.f8622G = hideFooterByDrawing;
        this.f8623H = new AdStateFlow.DrawingActivityLayoutParams();
        AdStateFlow.NeedLightColor needLightColor = new AdStateFlow.NeedLightColor();
        this.f8624I = needLightColor;
        AdStateFlow.DrawingMode drawingMode = new AdStateFlow.DrawingMode();
        this.f8625J = drawingMode;
        AdStateFlow.IsTopOrLeftMode isTopOrLeftMode = new AdStateFlow.IsTopOrLeftMode();
        this.f8626K = isTopOrLeftMode;
        AdStateFlow.DebugMode debugMode = new AdStateFlow.DebugMode();
        this.f8627L = debugMode;
        AdStateFlow.Description description = new AdStateFlow.Description();
        this.f8628M = description;
        AdStateFlow.StyleCommandForDebug styleCommandForDebug = new AdStateFlow.StyleCommandForDebug();
        this.f8629N = styleCommandForDebug;
        AdStateFlow.NegativeCommandForDebug negativeCommandForDebug = new AdStateFlow.NegativeCommandForDebug();
        this.f8630O = negativeCommandForDebug;
        this.f8631P = new Emitter();
        StateFlow stateFlow = new StateFlow();
        stateFlow.f8590a = AbstractC4374e1.m11839f(writtenText);
        stateFlow.f8591b = AbstractC4374e1.m11839f(maskedRect);
        stateFlow.f8592c = AbstractC4374e1.m11839f(maskedImage);
        stateFlow.f8593d = AbstractC4374e1.m11839f(preloadImage);
        stateFlow.f8594e = AbstractC4374e1.m11839f(resultImage);
        stateFlow.f8595f = AbstractC4374e1.m11839f(resultImageList);
        stateFlow.f8596g = AbstractC4374e1.m11839f(originBitmap);
        stateFlow.f8597h = AbstractC4374e1.m11839f(currentResultMode);
        stateFlow.f8598i = AbstractC4374e1.m11839f(currentPageIndex);
        stateFlow.f8599j = AbstractC4374e1.m11839f(description);
        stateFlow.f8600k = AbstractC4374e1.m11839f(originSpenNoteDoc);
        stateFlow.f8601l = AbstractC4374e1.m11839f(originSpenPageDoc);
        stateFlow.f8602m = AbstractC4374e1.m11839f(originSpenHistoryUndo);
        stateFlow.f8603n = AbstractC4374e1.m11839f(originSpenHistoryRedo);
        stateFlow.f8604o = AbstractC4374e1.m11839f(imageStyle);
        stateFlow.f8605p = AbstractC4374e1.m11839f(resultImageLocation);
        stateFlow.f8606q = AbstractC4374e1.m11839f(hasDrawing);
        stateFlow.f8607r = AbstractC4374e1.m11839f(currentInputMode);
        stateFlow.f8608s = AbstractC4374e1.m11839f(currentPenColor);
        stateFlow.f8609t = AbstractC4374e1.m11839f(noteDocSize);
        stateFlow.f8610u = AbstractC4374e1.m11839f(currentSpenDrawingViewIdentity);
        stateFlow.f8611v = AbstractC4374e1.m11839f(initialNoteDocOrientation);
        stateFlow.f8612w = AbstractC4374e1.m11839f(currentPanelState);
        stateFlow.f8613x = AbstractC4374e1.m11839f(isFolded);
        stateFlow.f8614y = AbstractC4374e1.m11839f(initialOrientation);
        stateFlow.f8615z = AbstractC4374e1.m11839f(uiModeNight);
        stateFlow.f8580A = AbstractC4374e1.m11839f(isLoading);
        stateFlow.f8581B = AbstractC4374e1.m11839f(transparencyValue);
        stateFlow.f8582C = AbstractC4374e1.m11839f(footerLayoutRect);
        stateFlow.f8583D = AbstractC4374e1.m11839f(hideFooterByDrawing);
        stateFlow.f8584E = AbstractC4374e1.m11839f(needLightColor);
        stateFlow.f8585F = AbstractC4374e1.m11839f(drawingMode);
        stateFlow.f8586G = AbstractC4374e1.m11839f(isTopOrLeftMode);
        stateFlow.f8587H = AbstractC4374e1.m11839f(debugMode);
        stateFlow.f8588I = AbstractC4374e1.m11839f(styleCommandForDebug);
        stateFlow.f8589J = AbstractC4374e1.m11839f(negativeCommandForDebug);
        this.f8632Q = stateFlow;
    }
}
