package com.samsung.android.aidrawing.imageaction;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.base.p054sa.AiDrawingSamsungAnalyticsUtils;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.share.FlowEvent;
import com.samsung.android.aidrawing.common.flow.state.StateFlow;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.common.state.ModeStateManager;
import com.samsung.android.aidrawing.common.utils.DeviceUtils;
import com.samsung.android.aidrawing.databinding.AiDrawingBodyLayoutBinding;
import com.samsung.android.aidrawing.imagen.utils.BitmapProcessingUtil;
import com.samsung.android.aidrawing.view.spen.SpenDrawingView;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.ocr.MOCRLang;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p131ey.C4426x0;
import p131ey.InterfaceC4387j;
import p131ey.InterfaceC4390k;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m14256d2 = {"<anonymous>", "", "it"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imageaction.ImageActionComponent$startCollectEventFlow$1", m18691f = "ImageActionComponent.kt", m18692l = {Configuration.ScreenAiEngineConfiguration.ENABLETABLEDETECTION_FIELD_NUMBER}, m18693m = "invokeSuspend", m18694v = 1)
final class ImageActionComponent$startCollectEventFlow$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f8977e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ImageActionComponent f8978f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageActionComponent$startCollectEventFlow$1(ImageActionComponent imageActionComponent, Continuation continuation) {
        super(2, continuation);
        this.f8978f = imageActionComponent;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ImageActionComponent$startCollectEventFlow$1(this.f8978f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ImageActionComponent$startCollectEventFlow$1) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f8977e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            final ImageActionComponent imageActionComponent = this.f8978f;
            final C4426x0 c4426x0 = imageActionComponent.f8398b.f8547a;
            InterfaceC4387j interfaceC4387j = new InterfaceC4387j() { // from class: com.samsung.android.aidrawing.imageaction.ImageActionComponent$startCollectEventFlow$1$invokeSuspend$$inlined$filter$1

                /* JADX INFO: renamed from: com.samsung.android.aidrawing.imageaction.ImageActionComponent$startCollectEventFlow$1$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
                public final class AnonymousClass2<T> implements InterfaceC4390k {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ InterfaceC4390k f8981a;

                    /* JADX INFO: renamed from: com.samsung.android.aidrawing.imageaction.ImageActionComponent$startCollectEventFlow$1$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
                    @InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imageaction.ImageActionComponent$startCollectEventFlow$1$invokeSuspend$$inlined$filter$1$2", m18691f = "ImageActionComponent.kt", m18692l = {MOCRLang.CYRILLIC}, m18693m = "emit", m18694v = 1)
                    public final class AnonymousClass1 extends AbstractC9529c {

                        /* JADX INFO: renamed from: e */
                        public /* synthetic */ Object f8982e;

                        /* JADX INFO: renamed from: f */
                        public int f8983f;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // su.AbstractC9527a
                        public final Object invokeSuspend(Object obj) {
                            this.f8982e = obj;
                            this.f8983f |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.mo2071h(null, this);
                        }
                    }

                    public AnonymousClass2(InterfaceC4390k interfaceC4390k) {
                        this.f8981a = interfaceC4390k;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    @Override // p131ey.InterfaceC4390k
                    /* JADX INFO: renamed from: h */
                    public final Object mo2071h(Object obj, Continuation continuation) {
                        AnonymousClass1 anonymousClass1;
                        if (continuation instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) continuation;
                            int i11 = anonymousClass1.f8983f;
                            if ((i11 & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.f8983f = i11 - Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                        Object obj2 = anonymousClass1.f8982e;
                        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                        int i12 = anonymousClass1.f8983f;
                        if (i12 == 0) {
                            AbstractC11267qe.m20542b(obj2);
                            FlowEvent flowEvent = (FlowEvent) obj;
                            if (AbstractC6405j.m14274b(flowEvent, FlowEvent.ShareResult.f8522a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.SaveResult.f8509a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.CopyResult.f8481a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.SaveMaskBitmap.f8507a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.ResetComponents.f8505a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.SaveTargetBitmap.f8510a) || AbstractC6405j.m14274b(flowEvent, FlowEvent.DestroyComponents.f8482a)) {
                                anonymousClass1.f8983f = 1;
                                if (this.f8981a.mo2071h(obj, anonymousClass1) == enumC9174a) {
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
            InterfaceC4390k interfaceC4390k = new InterfaceC4390k() { // from class: com.samsung.android.aidrawing.imageaction.ImageActionComponent$startCollectEventFlow$1.2
                /* JADX WARN: Code duplicated, block: B:36:0x0104  */
                @Override // p131ey.InterfaceC4390k
                /* JADX INFO: renamed from: h */
                public final Object mo2071h(Object obj2, Continuation continuation) throws IOException {
                    List<ActivityManager.RunningTaskInfo> runningTasks;
                    String className;
                    FlowEvent event = (FlowEvent) obj2;
                    ImageActionComponent imageActionComponent2 = imageActionComponent;
                    AiDrawingBodyLayoutBinding aiDrawingBodyLayoutBinding = imageActionComponent2.f8970d;
                    StateFlow stateFlow = imageActionComponent2.f8399c;
                    DrawingActivity drawingActivity = imageActionComponent2.f8397a;
                    AbstractC6405j.m14278f(event, "event");
                    LoggerBase loggerBase = imageActionComponent2.f8972f;
                    loggerBase.m4853d("handleEvent() ".concat(FlowEvent.m4805a(event)), new Object[0]);
                    if (event.equals(FlowEvent.CopyResult.f8481a)) {
                        ModeStateManager.f8683a.getClass();
                        if (ModeStateManager.m4862b()) {
                            FlowFactory.f8474a.getClass();
                            if (((Bitmap) FlowFactory.f8475b.f8632Q.f8594e.f21943a.getValue()) != null) {
                                new FileCopyTask(drawingActivity, (Bitmap) stateFlow.f8594e.f21943a.getValue()).m4929a();
                            } else {
                                loggerBase.m4853d("copyToClipboard no sketch and result", new Object[0]);
                            }
                        } else {
                            SpenDrawingView spenDrawingView = aiDrawingBodyLayoutBinding.f8783x2;
                            FlowFactory.f8474a.getClass();
                            if (((Bitmap) FlowFactory.f8475b.f8632Q.f8593d.f21943a.getValue()) != null) {
                                Bitmap bitmapM5134c = spenDrawingView.m5134c();
                                if (bitmapM5134c != null) {
                                    new FileCopyTask(drawingActivity, bitmapM5134c).m4929a();
                                } else {
                                    loggerBase.m4853d("copyToClipboard no capture", new Object[0]);
                                }
                            } else {
                                Bitmap bitmapM5133b = spenDrawingView.m5133b();
                                if (bitmapM5133b != null) {
                                    BitmapProcessingUtil.f9315a.getClass();
                                    new FileCopyTask(drawingActivity, BitmapProcessingUtil.m4976c(drawingActivity, bitmapM5133b)).m4929a();
                                } else {
                                    loggerBase.m4853d("copyToClipboard no sketch", new Object[0]);
                                }
                            }
                            AbstractC6405j.m14275c(spenDrawingView);
                        }
                    } else if (event.equals(FlowEvent.ShareResult.f8522a)) {
                        DeviceUtils.f8709a.getClass();
                        Object systemService = drawingActivity.getSystemService("activity");
                        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                        try {
                            runningTasks = ((ActivityManager) systemService).getRunningTasks(1);
                        } catch (Exception e2) {
                            Log.m6502b("DeviceUtils", e2.toString());
                            runningTasks = null;
                        }
                        if (runningTasks == null) {
                            Log.m6501a("DeviceUtils", "getClassNameOfTopActivity(): runningTaskInfo is null");
                        } else {
                            ComponentName componentName = runningTasks.get(0).topActivity;
                            if (componentName != null) {
                                className = componentName.getClassName();
                            }
                            if (!"com.android.internal.app.ChooserActivity".equals(className)) {
                                C6237f c6237f = AbstractC0899k0.f3948a;
                                AbstractC0878d0.m2365g(AbstractC0878d0.m2361c(ExecutorC6236e.f27668c), null, null, new ImageActionComponent$shareResult$1(imageActionComponent2, null), 3);
                            }
                        }
                        className = null;
                        if (!"com.android.internal.app.ChooserActivity".equals(className)) {
                            C6237f c6237f2 = AbstractC0899k0.f3948a;
                            AbstractC0878d0.m2365g(AbstractC0878d0.m2361c(ExecutorC6236e.f27668c), null, null, new ImageActionComponent$shareResult$1(imageActionComponent2, null), 3);
                        }
                    } else if (event.equals(FlowEvent.SaveResult.f8509a)) {
                        ModeStateManager.f8683a.getClass();
                        if (ModeStateManager.m4862b()) {
                            if (ModeStateManager.m4865e()) {
                                AiDrawingSamsungAnalyticsUtils aiDrawingSamsungAnalyticsUtils = AiDrawingSamsungAnalyticsUtils.f8400a;
                                Long lValueOf = Long.valueOf(imageActionComponent2.f8973g.m5037c() + 1);
                                aiDrawingSamsungAnalyticsUtils.getClass();
                                AiDrawingSamsungAnalyticsUtils.m4795e(lValueOf);
                            } else {
                                AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
                                AiDrawingSamsungAnalyticsUtils.m4795e(null);
                            }
                            imageActionComponent2.m4937e((Bitmap) stateFlow.f8594e.f21943a.getValue(), true);
                        } else if (ModeStateManager.m4865e()) {
                            AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
                            AiDrawingSamsungAnalyticsUtils.m4795e(0L);
                            C6237f c6237f3 = AbstractC0899k0.f3948a;
                            AbstractC0878d0.m2365g(AbstractC0878d0.m2361c(ExecutorC6236e.f27668c), null, null, new ImageActionComponent$saveSketchForSketchToImage$1(imageActionComponent2, null), 3);
                        } else {
                            AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
                            AiDrawingSamsungAnalyticsUtils.m4795e(null);
                            Bitmap bitmapM5134c2 = aiDrawingBodyLayoutBinding.f8783x2.m5134c();
                            if (bitmapM5134c2 != null) {
                                bitmapM5134c2.setColorSpace(ColorSpace.get(ColorSpace.Named.SRGB));
                                loggerBase.m4853d("saveSketchForSketchGuidedEdit", new Object[0]);
                                imageActionComponent2.m4937e(bitmapM5134c2, false);
                            }
                        }
                    } else if (event.equals(FlowEvent.SaveMaskBitmap.f8507a)) {
                        imageActionComponent2.m4937e(imageActionComponent2.m4936d("sketch_to_image_maskBitmap"), false);
                    } else if (event.equals(FlowEvent.SaveTargetBitmap.f8510a)) {
                        imageActionComponent2.m4937e(imageActionComponent2.m4936d("sketch_to_image_targetBitmap"), false);
                    } else if (event.equals(FlowEvent.ResetComponents.f8505a)) {
                        imageActionComponent2.m4935c();
                    } else if (event.equals(FlowEvent.DestroyComponents.f8482a)) {
                        imageActionComponent2.mo4789a();
                    }
                    return Unit.f28134a;
                }
            };
            this.f8977e = 1;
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
