package com.samsung.android.aidrawing.imagen;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.widget.Toast;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.base.p054sa.AiDrawingSamsungAnalyticsUtils;
import com.samsung.android.aidrawing.base.p054sa.Event;
import com.samsung.android.aidrawing.base.p054sa.SaEvent;
import com.samsung.android.aidrawing.common.data.FaceFilterBitmaps;
import com.samsung.android.aidrawing.common.data.SgeBitmaps;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.share.FlowEvent;
import com.samsung.android.aidrawing.common.flow.state.StateFlow;
import com.samsung.android.aidrawing.common.flow.state.StateFlowDelegate;
import com.samsung.android.aidrawing.common.job.ImagenJobController;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.common.utils.DeviceUtils;
import com.samsung.android.aidrawing.databinding.AiDrawingBodyLayoutBinding;
import com.samsung.android.aidrawing.imagen.bitmap.BitmapProvider;
import com.samsung.android.aidrawing.imagen.utils.BitmapProcessingUtil;
import com.samsung.android.aidrawing.imagen.utils.BitmapSaveUtil;
import com.samsung.android.aidrawing.settings.AiDrawingSettingsProvider;
import com.samsung.android.aidrawing.view.MaskView;
import com.samsung.android.aidrawing.view.SpenNoteDocSizeInfo;
import com.samsung.android.aidrawing.view.spen.SpenDrawingView;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.OCDHelperConstant;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.lvmmanager.utils.LvmUtils;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.spen.pen.document.SpenPageDoc;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0915p1;
import p131ey.C4426x0;
import p131ey.InterfaceC4387j;
import p131ey.InterfaceC4390k;
import p203hy.AbstractC5528m;
import p252jy.C6237f;
import p257k3.AbstractC6317a;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m14256d2 = {"<anonymous>", "", "it"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.ImagenComponent$startSharedFLow$1", m18691f = "ImagenComponent.kt", m18692l = {OCDHelperConstant.EFFECT_HEAVY_CLICK_TIC}, m18693m = "invokeSuspend", m18694v = 1)
final class ImagenComponent$startSharedFLow$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f9039e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ImagenComponent f9040f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagenComponent$startSharedFLow$1(ImagenComponent imagenComponent, Continuation continuation) {
        super(2, continuation);
        this.f9040f = imagenComponent;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ImagenComponent$startSharedFLow$1(this.f9040f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ImagenComponent$startSharedFLow$1) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f9039e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            final ImagenComponent imagenComponent = this.f9040f;
            final C4426x0 c4426x0 = imagenComponent.f8398b.f8547a;
            InterfaceC4387j interfaceC4387j = new InterfaceC4387j() { // from class: com.samsung.android.aidrawing.imagen.ImagenComponent$startSharedFLow$1$invokeSuspend$$inlined$filter$1

                /* JADX INFO: renamed from: com.samsung.android.aidrawing.imagen.ImagenComponent$startSharedFLow$1$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
                public final class AnonymousClass2<T> implements InterfaceC4390k {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ InterfaceC4390k f9043a;

                    /* JADX INFO: renamed from: com.samsung.android.aidrawing.imagen.ImagenComponent$startSharedFLow$1$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
                    @InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.ImagenComponent$startSharedFLow$1$invokeSuspend$$inlined$filter$1$2", m18691f = "ImagenComponent.kt", m18692l = {MOCRLang.CYRILLIC}, m18693m = "emit", m18694v = 1)
                    public final class AnonymousClass1 extends AbstractC9529c {

                        /* JADX INFO: renamed from: e */
                        public /* synthetic */ Object f9044e;

                        /* JADX INFO: renamed from: f */
                        public int f9045f;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // su.AbstractC9527a
                        public final Object invokeSuspend(Object obj) {
                            this.f9044e = obj;
                            this.f9045f |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.mo2071h(null, this);
                        }
                    }

                    public AnonymousClass2(InterfaceC4390k interfaceC4390k) {
                        this.f9043a = interfaceC4390k;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    @Override // p131ey.InterfaceC4390k
                    /* JADX INFO: renamed from: h */
                    public final Object mo2071h(Object obj, Continuation continuation) {
                        AnonymousClass1 anonymousClass1;
                        if (continuation instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) continuation;
                            int i11 = anonymousClass1.f9045f;
                            if ((i11 & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.f9045f = i11 - Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                        Object obj2 = anonymousClass1.f9044e;
                        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                        int i12 = anonymousClass1.f9045f;
                        if (i12 == 0) {
                            AbstractC11267qe.m20542b(obj2);
                            FlowEvent flowEvent = (FlowEvent) obj;
                            if (AbstractC6405j.m14274b(flowEvent, FlowEvent.InitComponents.f8496a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.ResetComponents.f8505a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.ClearStrokes.f8480a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.GenerateImage.f8489a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.EditImage.f8484a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.DestroyComponents.f8482a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.SketchToImage.f8533a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.SketchToImageStyleBatchTest.f8534a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.SketchToImageWeightBatchTest.f8535a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.ScribbleAutoBatchTest.f8512a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.SketchGuidedEdit.f8532a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.ScribbleAutoBatchTestSCS.f8513a)) {
                                anonymousClass1.f9045f = 1;
                                if (this.f9043a.mo2071h(obj, anonymousClass1) == enumC9174a) {
                                    return enumC9174a;
                                }
                            }
                        } else {
                            if (i12 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            AbstractC11267qe.m20542b(obj2);
                        }
                        return Unit.f28134a;
                    }
                }

                @Override // p131ey.InterfaceC4387j
                /* JADX INFO: renamed from: c */
                public final Object mo2086c(InterfaceC4390k interfaceC4390k, Continuation continuation) {
                    Object objMo2086c = c4426x0.mo2086c(new AnonymousClass2(interfaceC4390k), continuation);
                    return objMo2086c == EnumC9174a.COROUTINE_SUSPENDED ? objMo2086c : Unit.f28134a;
                }
            };
            InterfaceC4390k interfaceC4390k = new InterfaceC4390k() { // from class: com.samsung.android.aidrawing.imagen.ImagenComponent$startSharedFLow$1.2
                @Override // p131ey.InterfaceC4390k
                /* JADX INFO: renamed from: h */
                public final Object mo2071h(Object obj2, Continuation continuation) throws IOException {
                    String str;
                    float f11;
                    FaceFilterBitmaps faceFilterBitmaps;
                    SgeBitmaps sgeBitmaps;
                    Bitmap bitmap;
                    Bitmap bitmap2;
                    Bitmap bitmap3;
                    Bitmap bitmap4;
                    Bitmap bitmap5;
                    FlowEvent event = (FlowEvent) obj2;
                    ImagenComponent imagenComponent2 = imagenComponent;
                    AiDrawingSettingsProvider aiDrawingSettingsProvider = imagenComponent2.f8987f;
                    StateFlow stateFlow = imagenComponent2.f8399c;
                    AbstractC6405j.m14278f(event, "event");
                    LoggerBase loggerBase = imagenComponent2.f8986e;
                    loggerBase.m4853d("handleEvent() ".concat(FlowEvent.m4805a(event)), new Object[0]);
                    if (event.equals(FlowEvent.InitComponents.f8496a)) {
                        imagenComponent2.f8989h.m5043d();
                        aiDrawingSettingsProvider.f9482c.edit().putInt("IMAGE_STYLE_KEY", aiDrawingSettingsProvider.m5036b()).apply();
                    } else if (!event.equals(FlowEvent.ResetComponents.f8505a)) {
                        if (event.equals(FlowEvent.DestroyComponents.f8482a)) {
                            imagenComponent2.mo4789a();
                        } else if (event.equals(FlowEvent.GenerateImage.f8489a)) {
                            C6237f c6237f = AbstractC0899k0.f3948a;
                            C0915p1 c0915p1M2345C = AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC5528m.f25392a), null, null, new ImagenComponent$handleEvent$generateImageJob$1(imagenComponent2, null), 3);
                            ImagenJobController.f8661a.getClass();
                            ImagenJobController.m4847a(c0915p1M2345C);
                        } else if (event.equals(FlowEvent.EditImage.f8484a)) {
                            imagenComponent2.f8993l.m4990b((String) stateFlow.f8590a.f21943a.getValue(), (Bitmap) stateFlow.f8594e.f21943a.getValue(), (Bitmap) stateFlow.f8592c.f21943a.getValue());
                        } else if (event.equals(FlowEvent.SketchToImage.f8533a)) {
                            C6237f c6237f2 = AbstractC0899k0.f3948a;
                            C0915p1 c0915p1M2345C2 = AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC5528m.f25392a), null, null, new ImagenComponent$requestSketchToImage$sketchToImageJob$1(imagenComponent2, null), 3);
                            ImagenJobController.f8661a.getClass();
                            ImagenJobController.m4847a(c0915p1M2345C2);
                        } else if (event.equals(FlowEvent.SketchToImageStyleBatchTest.f8534a)) {
                            C6237f c6237f3 = AbstractC0899k0.f3948a;
                            AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC5528m.f25392a), null, null, new ImagenComponent$sketchToImageStyleBatchTest$1(imagenComponent2, null), 3);
                        } else if (event.equals(FlowEvent.SketchToImageWeightBatchTest.f8535a)) {
                            int iM5037c = aiDrawingSettingsProvider.m5037c();
                            C6237f c6237f4 = AbstractC0899k0.f3948a;
                            AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC5528m.f25392a), null, null, new ImagenComponent$sketchToImageWeightBatchTest$1(imagenComponent2, iM5037c, null), 3);
                        } else if (event.equals(FlowEvent.ScribbleAutoBatchTest.f8512a)) {
                            loggerBase.m4853d("###Scribble Auto BatchTest###", new Object[0]);
                            AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC0899k0.f3948a), null, null, new ImagenComponent$scribbleAutoBatchTestExecutor$1(imagenComponent2, null), 3);
                        } else if (event.equals(FlowEvent.SketchGuidedEdit.f8532a)) {
                            BitmapProvider bitmapProvider = BitmapProvider.f9156a;
                            DrawingActivity drawingActivity = imagenComponent2.f8397a;
                            AiDrawingBodyLayoutBinding aiDrawingBodyLayoutBinding = imagenComponent2.f8985d;
                            SpenDrawingView spenDrawingView = aiDrawingBodyLayoutBinding.f8783x2;
                            AbstractC6405j.m14277e(spenDrawingView, "spenDrawingView");
                            bitmapProvider.getClass();
                            RectF allObjectsRect = spenDrawingView.getAllObjectsRect();
                            FlowFactory.f8474a.getClass();
                            StateFlowDelegate stateFlowDelegate = FlowFactory.f8475b;
                            StateFlow stateFlow2 = stateFlowDelegate.f8632Q;
                            Bitmap bitmap6 = (Bitmap) stateFlow2.f8594e.f21943a.getValue();
                            String str2 = "yyyyMMdd:HHmmss";
                            String str3 = "createBitmap(...)";
                            if (allObjectsRect == null || bitmap6 == null) {
                                str2 = "yyyyMMdd:HHmmss";
                                str3 = "createBitmap(...)";
                                str = "createScaledBitmap(...)";
                                f11 = 0.0f;
                                faceFilterBitmaps = null;
                            } else {
                                SpenNoteDocSizeInfo spenNoteDocSizeInfo = (SpenNoteDocSizeInfo) stateFlow2.f8609t.f21943a.getValue();
                                int iMax = Math.max((int) allObjectsRect.left, 0);
                                int i12 = (int) allObjectsRect.right;
                                int i13 = spenNoteDocSizeInfo.f9530a;
                                int i14 = spenNoteDocSizeInfo.f9531b;
                                RectF rectF = new RectF(iMax, Math.max((int) allObjectsRect.top, 0), Math.min(i12, i13), Math.min((int) allObjectsRect.bottom, i14));
                                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap6, i13, i14, true);
                                AbstractC6405j.m14277e(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
                                float fMax = Math.max(rectF.left, 0.0f);
                                float fMin = Math.min(rectF.right, i13);
                                float fMax2 = Math.max(rectF.top, 0.0f);
                                float fMin2 = Math.min(rectF.bottom, i14);
                                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateScaledBitmap.getWidth(), bitmapCreateScaledBitmap.getHeight(), Bitmap.Config.ARGB_8888);
                                AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
                                new MaskView(drawingActivity, new RectF(fMax, fMax2, fMin, fMin2), bitmapCreateScaledBitmap.getWidth(), bitmapCreateScaledBitmap.getHeight()).draw(new Canvas(bitmapCreateBitmap));
                                if (((Boolean) stateFlow2.f8587H.f21943a.getValue()).booleanValue()) {
                                    String str4 = String.format("sketch_to_image_%s", Arrays.copyOf(new Object[]{new SimpleDateFormat("yyyyMMdd:HHmmss").format(new Date(System.currentTimeMillis()))}, 1));
                                    BitmapSaveUtil bitmapSaveUtil = BitmapSaveUtil.f9316a;
                                    str = "createScaledBitmap(...)";
                                    f11 = 0.0f;
                                    BitmapSaveUtil.m4983c(bitmapSaveUtil, drawingActivity, bitmapCreateScaledBitmap, "scaledOrigin_".concat(str4), null, 24);
                                    bitmap4 = bitmapCreateScaledBitmap;
                                    bitmap5 = bitmapCreateBitmap;
                                    BitmapSaveUtil.m4983c(bitmapSaveUtil, drawingActivity, bitmap5, "originMask_".concat(str4), null, 24);
                                } else {
                                    str = "createScaledBitmap(...)";
                                    bitmap4 = bitmapCreateScaledBitmap;
                                    f11 = 0.0f;
                                    bitmap5 = bitmapCreateBitmap;
                                }
                                faceFilterBitmaps = new FaceFilterBitmaps(bitmap4, bitmap5);
                            }
                            if (faceFilterBitmaps != null) {
                                Bitmap bitmap7 = faceFilterBitmaps.f8460b;
                                if (LvmUtils.preFaceFilterAdaptiveMask(faceFilterBitmaps.f8459a, bitmap7)) {
                                    SpenDrawingView spenDrawingView2 = aiDrawingBodyLayoutBinding.f8783x2;
                                    AbstractC6405j.m14277e(spenDrawingView2, "spenDrawingView");
                                    RectF allObjectsRect2 = spenDrawingView2.getAllObjectsRect();
                                    LoggerBase loggerBase2 = spenDrawingView2.f9820a;
                                    SpenPageDoc spenPageDoc = spenDrawingView2.f9823d;
                                    int width = spenPageDoc != null ? spenPageDoc.getWidth() : 0;
                                    SpenPageDoc spenPageDoc2 = spenDrawingView2.f9823d;
                                    loggerBase2.m4853d(AbstractC6317a.m14163g(width, spenPageDoc2 != null ? spenPageDoc2.getHeight() : 0, "captureContentAllByDocSize w=", ", h="), new Object[0]);
                                    SpenPageDoc spenPageDoc3 = spenDrawingView2.f9823d;
                                    int width2 = spenPageDoc3 != null ? spenPageDoc3.getWidth() : 0;
                                    SpenPageDoc spenPageDoc4 = spenDrawingView2.f9823d;
                                    Rect rect = new Rect(0, 0, width2, spenPageDoc4 != null ? spenPageDoc4.getHeight() : 0);
                                    SpenPageDoc spenPageDoc5 = spenDrawingView2.f9823d;
                                    int width3 = spenPageDoc5 != null ? spenPageDoc5.getWidth() : 0;
                                    SpenPageDoc spenPageDoc6 = spenDrawingView2.f9823d;
                                    Bitmap bitmapCaptureContent = spenDrawingView2.captureContent(rect, width3, spenPageDoc6 != null ? spenPageDoc6.getHeight() : 0, 268435473);
                                    StateFlow stateFlow3 = stateFlowDelegate.f8632Q;
                                    Bitmap bitmap8 = (Bitmap) stateFlow3.f8594e.f21943a.getValue();
                                    Bitmap bitmapM5133b = spenDrawingView2.m5133b();
                                    if (bitmapM5133b == null || allObjectsRect2 == null || bitmapCaptureContent == null || bitmap8 == null) {
                                        sgeBitmaps = null;
                                    } else {
                                        BitmapProcessingUtil.f9315a.getClass();
                                        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapM5133b.getWidth(), bitmapM5133b.getHeight(), Bitmap.Config.ARGB_8888);
                                        AbstractC6405j.m14277e(bitmapCreateBitmap2, str3);
                                        Canvas canvas = new Canvas(bitmapCreateBitmap2);
                                        DeviceUtils.f8709a.getClass();
                                        if (DeviceUtils.m4886e(drawingActivity)) {
                                            canvas.drawColor(-16777216);
                                        } else {
                                            canvas.drawColor(-1);
                                        }
                                        canvas.drawBitmap(bitmapM5133b, f11, f11, (Paint) null);
                                        SpenNoteDocSizeInfo spenNoteDocSizeInfo2 = (SpenNoteDocSizeInfo) stateFlow3.f8609t.f21943a.getValue();
                                        int iMax2 = Math.max((int) allObjectsRect2.left, 0);
                                        int i15 = (int) allObjectsRect2.right;
                                        int i16 = spenNoteDocSizeInfo2.f9530a;
                                        int i17 = spenNoteDocSizeInfo2.f9531b;
                                        int iMin = Math.min(i15, i16);
                                        int iMax3 = Math.max((int) allObjectsRect2.top, 0);
                                        int iMin2 = Math.min((int) allObjectsRect2.bottom, i17);
                                        int i18 = iMin - iMax2;
                                        int i19 = iMin2 - iMax3;
                                        String str5 = str2;
                                        Bitmap bitmapCreateScaledBitmap2 = Bitmap.createScaledBitmap(bitmapCreateBitmap2, i16, i17, true);
                                        AbstractC6405j.m14277e(bitmapCreateScaledBitmap2, str);
                                        Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap(bitmapCreateScaledBitmap2, iMax2, iMax3, i18, i19);
                                        AbstractC6405j.m14277e(bitmapCreateBitmap3, str3);
                                        double d11 = ((double) i18) * 0.4d;
                                        double d12 = ((double) i19) * 0.4d;
                                        int iMax4 = Math.max((int) (((double) iMax2) - d11), 0);
                                        int iMin3 = Math.min((int) (((double) iMin) + d11), i16);
                                        int iMax5 = Math.max((int) (((double) iMax3) - d12), 0);
                                        int iMin4 = Math.min((int) (((double) iMin2) + d12), i17);
                                        Bitmap bitmapCreateScaledBitmap3 = Bitmap.createScaledBitmap(bitmapCaptureContent, i16, i17, true);
                                        AbstractC6405j.m14277e(bitmapCreateScaledBitmap3, str);
                                        int i21 = iMin3 - iMax4;
                                        int i22 = iMin4 - iMax5;
                                        Bitmap bitmapCreateBitmap4 = Bitmap.createBitmap(bitmapCreateScaledBitmap3, iMax4, iMax5, i21, i22);
                                        AbstractC6405j.m14277e(bitmapCreateBitmap4, str3);
                                        Bitmap bitmapCreateScaledBitmap4 = Bitmap.createScaledBitmap(bitmap8, i16, i17, true);
                                        AbstractC6405j.m14277e(bitmapCreateScaledBitmap4, str);
                                        Bitmap bitmapCreateBitmap5 = Bitmap.createBitmap(bitmapCreateScaledBitmap4, iMax4, iMax5, i21, i22);
                                        AbstractC6405j.m14277e(bitmapCreateBitmap5, str3);
                                        Bitmap bitmapCreateBitmap6 = Bitmap.createBitmap(bitmap7, iMax4, iMax5, i21, i22);
                                        AbstractC6405j.m14277e(bitmapCreateBitmap6, str3);
                                        LoggerBase loggerBase3 = BitmapProvider.f9157b;
                                        loggerBase3.m4853d(AbstractC6317a.m14163g(bitmapCreateBitmap3.getWidth(), bitmapCreateBitmap3.getHeight(), "sketchBitmap ", "/"), new Object[0]);
                                        loggerBase3.m4853d(AbstractC6317a.m14163g(bitmapCreateBitmap4.getWidth(), bitmapCreateBitmap4.getHeight(), "sketchAndBaseImage ", "/"), new Object[0]);
                                        loggerBase3.m4853d(AbstractC6317a.m14163g(bitmapCreateBitmap5.getWidth(), bitmapCreateBitmap5.getHeight(), "croppedBase ", "/"), new Object[0]);
                                        loggerBase3.m4853d(AbstractC6317a.m14163g(bitmapCreateBitmap6.getWidth(), bitmapCreateBitmap6.getHeight(), "adaptiveCroppedMask ", "/"), new Object[0]);
                                        if (((Boolean) stateFlow3.f8587H.f21943a.getValue()).booleanValue()) {
                                            String str6 = String.format("sketch_to_image_%s", Arrays.copyOf(new Object[]{new SimpleDateFormat(str5).format(new Date(System.currentTimeMillis()))}, 1));
                                            BitmapSaveUtil bitmapSaveUtil2 = BitmapSaveUtil.f9316a;
                                            BitmapSaveUtil.m4983c(bitmapSaveUtil2, drawingActivity, bitmapCreateBitmap3, "croppedSketchBitmap_".concat(str6), null, 24);
                                            BitmapSaveUtil.m4983c(bitmapSaveUtil2, drawingActivity, bitmapCreateBitmap4, "sketchAndBaseImage_".concat(str6), null, 24);
                                            bitmap = bitmapCreateBitmap4;
                                            BitmapSaveUtil.m4983c(bitmapSaveUtil2, drawingActivity, bitmapCreateBitmap5, "croppedBase_".concat(str6), null, 24);
                                            bitmap2 = bitmapCreateBitmap5;
                                            BitmapSaveUtil.m4983c(bitmapSaveUtil2, drawingActivity, bitmapCreateBitmap6, "adaptiveCroppedMask_".concat(str6), null, 24);
                                            bitmap3 = bitmapCreateBitmap6;
                                        } else {
                                            bitmap = bitmapCreateBitmap4;
                                            bitmap2 = bitmapCreateBitmap5;
                                            bitmap3 = bitmapCreateBitmap6;
                                        }
                                        sgeBitmaps = new SgeBitmaps(bitmapCreateScaledBitmap4, bitmapCreateBitmap3, bitmap, bitmap2, bitmap3, new Rect(iMax4, iMax5, iMin3, iMin4));
                                    }
                                    C6237f c6237f5 = AbstractC0899k0.f3948a;
                                    C0915p1 c0915p1M2345C3 = AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC5528m.f25392a), null, null, new ImagenComponent$requestSketchGuidedEdit$sketchGuidedEditJob$1(sgeBitmaps, imagenComponent2, null), 3);
                                    ImagenJobController.f8661a.getClass();
                                    ImagenJobController.m4847a(c0915p1M2345C3);
                                } else {
                                    AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
                                    Event.f8423a.getClass();
                                    SaEvent saEvent = Event.f8415M;
                                    AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4792b(saEvent.f8449a, saEvent.f8450b));
                                    Toast.makeText(drawingActivity, drawingActivity.getString(R.string.ai_drawing_face_detect_toast_text), 0).show();
                                }
                            }
                        } else if (event.equals(FlowEvent.ScribbleAutoBatchTestSCS.f8513a)) {
                            loggerBase.m4853d("###Scribble Auto BatchTest SCS###", new Object[0]);
                            AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC0899k0.f3948a), null, null, new ImagenComponent$scribbleAutoBatchSCSTestExecutor$1(imagenComponent2, null), 3);
                        }
                    }
                    return Unit.f28134a;
                }
            };
            this.f9039e = 1;
            if (interfaceC4387j.mo2086c(interfaceC4390k, this) == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        return Unit.f28134a;
    }
}
