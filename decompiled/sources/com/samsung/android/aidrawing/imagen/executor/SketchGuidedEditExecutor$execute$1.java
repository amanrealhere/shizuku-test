package com.samsung.android.aidrawing.imagen.executor;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.widget.Toast;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.common.data.SgeBitmaps;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.share.FlowEvent;
import com.samsung.android.aidrawing.common.flow.share.SharedFlowDelegate;
import com.samsung.android.aidrawing.common.flow.share.ViewEvent;
import com.samsung.android.aidrawing.common.flow.share.Views;
import com.samsung.android.aidrawing.common.flow.state.StateFlowDelegate;
import com.samsung.android.aidrawing.common.job.ImagenJobController;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.imagen.utils.BitmapProcessingUtil;
import com.samsung.android.aidrawing.sketchedit.SGEComponent;
import com.samsung.android.aidrawing.view.MaskView;
import com.samsung.android.aidrawing.view.rootview.LoadingViewDelegate;
import com.samsung.android.app.smartcapture.baseutil.kotlin.CoroutineSwitcher;
import com.samsung.android.lvmmanager.p065ai.AIDelegate;
import com.samsung.android.lvmmanager.p065ai.direct.SCSAccessServer;
import com.samsung.android.lvmmanager.p065ai.type.ClientInfo;
import com.samsung.android.lvmmanager.p065ai.type.EditImageRequestContent;
import com.samsung.android.lvmmanager.p065ai.type.ImageToPromptRequestContent;
import com.samsung.android.lvmmanager.p065ai.type.SketchGuidedEditingRequestContent;
import com.samsung.android.lvmmanager.utils.LvmUtils;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p522w9.AbstractC11267qe;
import q00.AbstractC8471a;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.executor.SketchGuidedEditExecutor$execute$1", m18691f = "SketchGuidedEditExecutor.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class SketchGuidedEditExecutor$execute$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ SketchGuidedEditExecutor f9226e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ SGEComponent f9227f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SketchGuidedEditExecutor$execute$1(SketchGuidedEditExecutor sketchGuidedEditExecutor, SGEComponent sGEComponent, Continuation continuation) {
        super(2, continuation);
        this.f9226e = sketchGuidedEditExecutor;
        this.f9227f = sGEComponent;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new SketchGuidedEditExecutor$execute$1(this.f9226e, this.f9227f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SketchGuidedEditExecutor$execute$1 sketchGuidedEditExecutor$execute$1 = (SketchGuidedEditExecutor$execute$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        sketchGuidedEditExecutor$execute$1.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        ImagenExecutor.m4958b();
        final SGEComponent sGEComponent = this.f9227f;
        sGEComponent.m5043d();
        SgeBitmaps sgeBitmaps = this.f9226e.f9225b;
        final Bitmap bitmap = sgeBitmaps.f8468a;
        final Bitmap bitmap2 = sgeBitmaps.f8471d;
        final Bitmap bitmap3 = sgeBitmaps.f8472e;
        ArrayList arrayListM15771a = AbstractC7333p.m15771a(sgeBitmaps.f8469b, sgeBitmaps.f8470c);
        final Rect rect = sgeBitmaps.f8473f;
        LoggerBase loggerBase = sGEComponent.f9485d;
        loggerBase.m4853d("requestEditImage()", new Object[0]);
        Bitmap bitmapM5042c = sGEComponent.m5042c(bitmap2, true);
        Bitmap bitmapM5042c2 = sGEComponent.m5042c(bitmap3, false);
        Rect rect2 = new Rect(0, 0, bitmapM5042c.getWidth(), bitmapM5042c.getHeight());
        EditImageRequestContent editImageRequestContent = new EditImageRequestContent(bitmapM5042c, bitmapM5042c2, rect2, rect2, false, false, false, false, false, false, sGEComponent.f9488g, AIDelegate.RESPONSE_IMAGE_TYPE.BYTE_ARRAY_JPEG_ENCODED);
        SCSAccessServer sCSAccessServer = new SCSAccessServer();
        sCSAccessServer.setTimeoutTime(sGEComponent.f9490i);
        ClientInfo clientInfo = sGEComponent.f9486e;
        if (clientInfo == null) {
            AbstractC6405j.m14283k("clientInfo");
            throw null;
        }
        sCSAccessServer.setClientInfo(clientInfo);
        editImageRequestContent.sampleCount = sGEComponent.f9491j;
        final SketchGuidedEditingRequestContent sketchGuidedEditingRequestContent = new SketchGuidedEditingRequestContent(editImageRequestContent);
        sketchGuidedEditingRequestContent.setImageToPromptRequestContent(new ImageToPromptRequestContent(arrayListM15771a));
        final long jCurrentTimeMillis = System.currentTimeMillis();
        loggerBase.m4853d("handleRequestAiDrawing()", new Object[0]);
        sGEComponent.m5044e(jCurrentTimeMillis, 0L, 1, null);
        sGEComponent.f9487f.requestSketchGuidedEditing(sGEComponent.f8397a, sketchGuidedEditingRequestContent, sCSAccessServer, new AIDelegate.Callback() { // from class: com.samsung.android.aidrawing.sketchedit.a
            @Override // com.samsung.android.lvmmanager.ai.AIDelegate.Callback
            public final void onResponse(AIDelegate.Callback.RESULT_CODE resultCode, AIDelegate.ResponseResult responseResult) throws IOException {
                byte[][] bArr;
                Bitmap bitmapCreateBitmap;
                AbstractC6405j.m14278f(resultCode, "resultCode");
                SketchGuidedEditingRequestContent sketchGuidedEditingRequestContent2 = sketchGuidedEditingRequestContent;
                Bitmap bitmap4 = sketchGuidedEditingRequestContent2.baseImage;
                if (bitmap4 != null && !bitmap4.equals(bitmap2) && !sketchGuidedEditingRequestContent2.baseImage.isRecycled()) {
                    sketchGuidedEditingRequestContent2.baseImage.recycle();
                }
                Bitmap bitmap5 = sketchGuidedEditingRequestContent2.maskImage;
                if (bitmap5 != null && !bitmap5.equals(bitmap3) && !sketchGuidedEditingRequestContent2.maskImage.isRecycled()) {
                    sketchGuidedEditingRequestContent2.maskImage.recycle();
                }
                SGEComponent sGEComponent2 = sGEComponent;
                long j11 = jCurrentTimeMillis;
                int i11 = 0;
                if (responseResult == null || resultCode == AIDelegate.Callback.RESULT_CODE.ERROR || resultCode == AIDelegate.Callback.RESULT_CODE.CANCEL) {
                    sGEComponent2.f9485d.m4853d("result == null || resultCode == RESULT_CODE.ERROR || resultCode == RESULT_CODE.CANCEL", new Object[0]);
                    sGEComponent2.f9485d.m4853d("result=" + responseResult + ", resultCode=" + resultCode, new Object[0]);
                    CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6492d(new SGEComponent$handleRequestAIDrawing$1$1(responseResult, sGEComponent2, null)), null, null, 15);
                    sGEComponent2.m5044e(j11, System.currentTimeMillis(), -1, resultCode.toString());
                    LoadingViewDelegate.f9753a.getClass();
                    LoadingViewDelegate.m5096a();
                    ImagenJobController.f8661a.getClass();
                    ImagenJobController.f8662b.clear();
                    FlowFactory.f8474a.getClass();
                    SharedFlowDelegate sharedFlowDelegate = FlowFactory.f8476c;
                    sharedFlowDelegate.f8552d.m4809a(FlowEvent.UpdateFooterViewVisibility.f8540a, "");
                    sharedFlowDelegate.f8552d.m4809a(FlowEvent.ShowToolbarAllButtons.f8530a, "");
                    return;
                }
                ArrayList arrayList = new ArrayList();
                if (responseResult.responseImageType != AIDelegate.RESPONSE_IMAGE_TYPE.BYTE_ARRAY_JPEG_ENCODED) {
                    throw new IllegalArgumentException("Not supported LVM Manager response image type " + responseResult.responseImageType);
                }
                sGEComponent2.getClass();
                LoggerBase loggerBase2 = sGEComponent2.f9485d;
                DrawingActivity drawingActivity = sGEComponent2.f8397a;
                Bitmap bitmap6 = bitmap;
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmap6.getWidth(), bitmap6.getHeight(), Bitmap.Config.ARGB_8888);
                AbstractC6405j.m14277e(bitmapCreateBitmap2, "createBitmap(...)");
                Canvas canvas = new Canvas(bitmapCreateBitmap2);
                Rect rect3 = rect;
                new MaskView(drawingActivity, new RectF(rect3), bitmap6.getWidth(), bitmap6.getHeight()).draw(canvas);
                byte[][] bArr2 = responseResult.bytesImages;
                if (bArr2 != null) {
                    int length = bArr2.length;
                    int i12 = 0;
                    while (i12 < length) {
                        byte[] bArr3 = bArr2[i12];
                        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr3, i11, bArr3.length);
                        BitmapProcessingUtil.f9315a.getClass();
                        if (bitmapDecodeByteArray != null) {
                            int width = bitmap6.getWidth();
                            int height = bitmap6.getHeight();
                            bArr = bArr2;
                            Bitmap.Config config = bitmap6.getConfig();
                            AbstractC6405j.m14275c(config);
                            bitmapCreateBitmap = Bitmap.createBitmap(width, height, config);
                            if (bitmapCreateBitmap != null) {
                                Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                                canvas2.drawBitmap(bitmap6, 0.0f, 0.0f, (Paint) null);
                                canvas2.drawBitmap(bitmapDecodeByteArray, rect3.left, rect3.top, (Paint) null);
                                bitmapCreateBitmap = bitmapCreateBitmap;
                            }
                        } else {
                            bArr = bArr2;
                            bitmapCreateBitmap = null;
                        }
                        Bitmap bitmapImagePatching = LvmUtils.imagePatching(bitmap6, bitmapCreateBitmap, bitmapCreateBitmap2);
                        AbstractC6405j.m14275c(bitmapImagePatching);
                        arrayList.add(BitmapProcessingUtil.m4974a(drawingActivity, bitmapImagePatching, BitmapProcessingUtil.m4980g(drawingActivity, bitmapImagePatching)));
                        i12++;
                        bArr2 = bArr;
                        sGEComponent2 = sGEComponent2;
                        i11 = 0;
                    }
                }
                SGEComponent sGEComponent3 = sGEComponent2;
                byte[][] bArr4 = responseResult.bytesImages;
                loggerBase2.m4854f("onResponse : the result count is " + (bArr4 != null ? Integer.valueOf(bArr4.length) : null), new Object[0]);
                loggerBase2.m4853d("Cropped Position = " + rect3, new Object[0]);
                if (arrayList.isEmpty()) {
                    sGEComponent3.m5044e(j11, System.currentTimeMillis(), -1, "Empty response");
                    loggerBase2.m4852c("editImage failed, bitmapList is empty", new Object[0]);
                    Toast.makeText(drawingActivity, "Failed", 0).show();
                    FlowFactory.f8474a.getClass();
                    SharedFlowDelegate sharedFlowDelegate2 = FlowFactory.f8476c;
                    sharedFlowDelegate2.f8552d.m4809a(FlowEvent.ShowToolbarAllButtons.f8530a, "");
                    sharedFlowDelegate2.f8552d.m4809a(FlowEvent.UpdateFooterViewVisibility.f8540a, "");
                } else {
                    sGEComponent3.m5044e(j11, System.currentTimeMillis(), 0, null);
                    ArrayList arrayListM15766x0 = AbstractC7332o.m15766x0(arrayList);
                    arrayListM15766x0.add(0, null);
                    FlowFactory.f8474a.getClass();
                    StateFlowDelegate.Emitter emitter = FlowFactory.f8475b.f8631P;
                    emitter.m4813C(arrayListM15766x0);
                    emitter.m4815E((Bitmap) arrayListM15766x0.get(1));
                    emitter.m4823d(1);
                    SharedFlowDelegate.Emitter emitter2 = FlowFactory.f8476c.f8552d;
                    emitter2.m4809a(FlowEvent.UpdateResultPage.f8542a, "");
                    emitter.m4822c(2);
                    emitter2.m4809a(FlowEvent.ReleasePenMode.f8504a, "");
                    Views.RevealResultView targetView = Views.RevealResultView.f8577a;
                    AbstractC6405j.m14278f(targetView, "targetView");
                    SharedFlowDelegate.Emitter.m4807c(emitter2, new ViewEvent.UpdateViewContent(targetView));
                    emitter2.m4809a(FlowEvent.UpdateFooterViewVisibility.f8540a, "");
                }
                Views.MaskView maskView = Views.MaskView.f8575a;
                FlowFactory.f8474a.getClass();
                SharedFlowDelegate.Emitter.m4807c(FlowFactory.f8476c.f8552d, new ViewEvent.ResetViewEvent(maskView));
                LoadingViewDelegate.f9753a.getClass();
                LoadingViewDelegate.m5096a();
                ImagenJobController.f8661a.getClass();
                ImagenJobController.f8662b.clear();
                loggerBase2.m4854f(AbstractC8471a.m17545f(arrayList.size(), "Result count is = "), new Object[0]);
            }
        });
        return Unit.f28134a;
    }
}
