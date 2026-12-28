package ng;

import ac.C0222h;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.View;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.base.p054sa.AiDrawingSamsungAnalyticsUtils;
import com.samsung.android.aidrawing.base.p054sa.Event;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.share.FlowEvent;
import com.samsung.android.aidrawing.common.flow.share.SharedFlowDelegate;
import com.samsung.android.aidrawing.common.flow.share.ViewEvent;
import com.samsung.android.aidrawing.common.flow.share.Views;
import com.samsung.android.aidrawing.common.flow.state.StateFlowDelegate;
import com.samsung.android.aidrawing.imagen.logger.ServerLogger;
import com.samsung.android.aidrawing.imagen.utils.BitmapProcessingUtil;
import com.samsung.android.aidrawing.scs.ScsService;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.viewtable.ViewTableResultViewDialog;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageTranslateListener;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.data.ImageTranslationResult;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.engine.LttImageTranslationEngine;
import com.samsung.android.app.settings.developermenu.C2231xe9c2cbfd;
import com.samsung.android.app.settings.developermenu.C2232xe9c2cbff;
import com.samsung.android.app.settings.developermenu.C2233xe9c2cc00;
import com.samsung.android.app.smartcapture.aiassist.controller.ScreenAiViewModel;
import com.samsung.android.app.smartcapture.aiassist.rewind.RewindPolicyManager;
import com.samsung.android.app.smartcapture.baseutil.cloud.scpm.policy.PolicyInfo;
import com.samsung.android.app.smartcapture.screenrecorder.partial.PartialRecordingController;
import com.samsung.android.app.smartcapture.solution.feature.ScreenAnalysis;
import com.samsung.android.app.smartcapture.solution.feature.ScreenAnalysisImpl;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContextBuilder;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sdk.scs.p071ai.visual.ImageEditorResult;
import com.samsung.android.visual.p074ai.sdkcommon.image.ImageEditorConst;
import com.sec.spac.core.infra.storage.C3405b;
import com.sec.spac.core.infra.storage.C3409f;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6415t;
import mu.AbstractC7325h0;
import mu.AbstractC7333p;
import p024b1.C0972b;
import p035bp.C1184a;
import p035bp.C1187d;
import p035bp.C1188e;
import p104dv.AbstractC4040a;
import p143f9.C4679l;
import p180h0.C5206f;
import p191hb.C5380l;
import p206i0.C5558h;
import p450t0.C9630d0;
import p450t0.C9691x0;
import p450t0.C9694y0;
import p450t0.InterfaceC9626c0;
import p450t0.InterfaceC9679t0;
import p492v0.C10629d;
import p546xa.C12009w0;
import p559xq.C12077q;
import p610zc.C13107k;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: ng.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C7548a implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f31623a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f31624b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f31625c;

    public /* synthetic */ C7548a(int i11, Object obj, Object obj2) {
        this.f31623a = i11;
        this.f31625c = obj;
        this.f31624b = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v9, types: [android.content.BroadcastReceiver, com.samsung.android.app.settings.developermenu.DeveloperMenuActivityKt$RewindPolicyCard$1$1$receiver$1] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ArrayList<Bitmap> parcelableArrayList;
        boolean z9 = false;
        switch (this.f31623a) {
            case 0:
                return LttImageTranslationEngine.doImageTranslation$lambda$5((LttImageTranslationEngine) this.f31625c, (ImageTranslateListener) this.f31624b, (Unit) obj);
            case 1:
                return LttImageTranslationEngine.doImageTranslation$lambda$5$lambda$3((ImageTranslationResult.Error) this.f31625c, (ImageTranslateListener) this.f31624b, (Unit) obj);
            case 2:
                C6415t c6415t = (C6415t) this.f31625c;
                ScreenAiOption screenAiOption = (ScreenAiOption) this.f31624b;
                int i11 = PartialRecordingController.f14001p;
                ScreenAnalysis screenAnalysis = (ScreenAnalysis) c6415t.f28155a;
                if (screenAnalysis != null) {
                    ((ScreenAnalysisImpl) screenAnalysis).m7829f(AbstractC7325h0.m15659g(screenAiOption));
                }
                return Unit.f28134a;
            case 3:
                final Context context = (Context) this.f31625c;
                final InterfaceC9679t0 interfaceC9679t0 = (InterfaceC9679t0) this.f31624b;
                C9630d0 DisposableEffect = (C9630d0) obj;
                AbstractC6405j.m14278f(DisposableEffect, "$this$DisposableEffect");
                final ?? r11 = new BroadcastReceiver() { // from class: com.samsung.android.app.settings.developermenu.DeveloperMenuActivityKt$RewindPolicyCard$1$1$receiver$1
                    @Override // android.content.BroadcastReceiver
                    public final void onReceive(Context c11, Intent intent) {
                        AbstractC6405j.m14278f(c11, "c");
                        AbstractC6405j.m14278f(intent, "intent");
                        interfaceC9679t0.setValue(new RewindPolicyManager(context));
                    }
                };
                context.registerReceiver(r11, new IntentFilter(PolicyInfo.REWIND_APP_ALLOWLIST.getSubscriberIntentAction()), 4);
                return new InterfaceC9626c0() { // from class: com.samsung.android.app.settings.developermenu.DeveloperMenuActivityKt$RewindPolicyCard$lambda$6$0$$inlined$onDispose$1
                    @Override // p450t0.InterfaceC9626c0
                    public final void dispose() {
                        context.unregisterReceiver(r11);
                    }
                };
            case 4:
                Function1 function1 = (Function1) this.f31625c;
                C9691x0 c9691x0 = (C9691x0) this.f31624b;
                c9691x0.m18966g(AbstractC4040a.m11465b(((Float) obj).floatValue()));
                function1.invoke(Integer.valueOf(c9691x0.m18965d()));
                return Unit.f28134a;
            case 5:
                Function1 function2 = (Function1) this.f31625c;
                C9694y0 c9694y0 = (C9694y0) this.f31624b;
                c9694y0.m18968g(AbstractC4040a.m11466c(((Float) obj).floatValue()));
                function2.invoke(Long.valueOf(c9694y0.m18967d()));
                return Unit.f28134a;
            case 6:
                Function1 function3 = (Function1) this.f31625c;
                InterfaceC9679t0 interfaceC9679t1 = (InterfaceC9679t0) this.f31624b;
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                interfaceC9679t1.setValue(bool);
                function3.invoke(bool);
                return Unit.f28134a;
            case 7:
                List list = (List) this.f31625c;
                Function1 function4 = (Function1) this.f31624b;
                C5206f LazyColumn = (C5206f) obj;
                AbstractC6405j.m14278f(LazyColumn, "$this$LazyColumn");
                C2231xe9c2cbfd c2231xe9c2cbfd = C2231xe9c2cbfd.f10085b;
                int size = list.size();
                C2232xe9c2cbff c2232xe9c2cbff = new C2232xe9c2cbff(list, c2231xe9c2cbfd);
                C0972b c0972b = new C0972b(new C2233xe9c2cc00(list, function4), -632812321, true);
                C0222h c0222h = LazyColumn.f24299a;
                C4679l c4679l = new C4679l(13, c2232xe9c2cbff, c0972b, z9);
                c0222h.getClass();
                if (size < 0) {
                    throw new IllegalArgumentException(AbstractC8471a.m17545f(size, "size should be >=0, but was ").toString());
                }
                if (size != 0) {
                    C5558h c5558h = new C5558h(c0222h.f676b, size, c4679l);
                    c0222h.f676b += size;
                    ((C10629d) c0222h.f677c).m19930b(c5558h);
                }
                return Unit.f28134a;
            case 8:
                Rect rect = (Rect) this.f31625c;
                TextData textData = (TextData) this.f31624b;
                ScreenAiContextBuilder screenAiContext = (ScreenAiContextBuilder) obj;
                int i12 = ScreenAiViewModel.f10551h2;
                AbstractC6405j.m14278f(screenAiContext, "$this$screenAiContext");
                screenAiContext.f16485a = rect;
                List<OcrData.BlockInfo> blockList = textData.getOcrData().getBlockList();
                ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(blockList, 10));
                Iterator<T> it = blockList.iterator();
                while (it.hasNext()) {
                    arrayList.add(new TextEntity(textData.getOcrData(), (OcrData.BlockInfo) it.next()));
                }
                screenAiContext.f16487c = arrayList;
                screenAiContext.f16491g = true;
                return Unit.f28134a;
            case 9:
                List list2 = (List) this.f31625c;
                C5380l c5380l = (C5380l) this.f31624b;
                View it2 = (View) obj;
                AbstractC6405j.m14278f(it2, "it");
                if (list2.contains(it2) && it2.isAttachedToWindow() && it2.getRootView() == ((C12009w0) c5380l.f24952a).getRootView()) {
                    z9 = true;
                }
                return Boolean.valueOf(z9);
            case 10:
                C12077q c12077q = (C12077q) this.f31625c;
                C1187d c1187d = (C1187d) this.f31624b;
                C3409f editSuspend = (C3409f) obj;
                AbstractC6405j.m14278f(editSuspend, "$this$editSuspend");
                String str = c1187d.f5049a;
                C1184a c1184a = c1187d.f5054f;
                editSuspend.m10390c("app_name", str);
                editSuspend.m10390c("app_id", c1187d.f5050b);
                C13107k c13107k = c12077q.f45977c;
                editSuspend.m10390c("policy_endpoint", c13107k.m22577j(c1187d.f5051c));
                editSuspend.m10390c("models", c13107k.m22577j(c1187d.f5056h));
                editSuspend.m10390c("log_level", c1187d.f5052d.name());
                C1188e c1188e = c1187d.f5053e;
                Duration duration = c1188e.f5057a;
                if (duration != null) {
                    editSuspend.m10389b("timeout_connect", duration.getSeconds());
                }
                Duration duration2 = c1188e.f5058b;
                if (duration2 != null) {
                    editSuspend.m10389b("timeout_read", duration2.getSeconds());
                }
                Duration duration3 = c1188e.f5059c;
                if (duration3 != null) {
                    editSuspend.m10389b("timeout_write", duration3.getSeconds());
                }
                Duration duration4 = c1188e.f5060d;
                if (duration4 != null) {
                    editSuspend.m10389b("timeout_request", duration4.getSeconds());
                }
                c1184a.getClass();
                C3405b c3405b = (C3405b) c12077q.f45978d.getValue();
                synchronized (c3405b.f19080b) {
                    c3405b.m10382a();
                }
                return Unit.f28134a;
            case 11:
                ServerLogger serverLogger = (ServerLogger) this.f31625c;
                ScsService scsService = (ScsService) this.f31624b;
                DrawingActivity drawingActivity = scsService.f9414a;
                Task task = (Task) obj;
                serverLogger.m4966a();
                if (task.isSuccessful()) {
                    ImageEditorResult imageEditorResult = (ImageEditorResult) task.getResult();
                    if (imageEditorResult != null && (parcelableArrayList = imageEditorResult.getBundle().getParcelableArrayList(ImageEditorConst.KEY_PARAM_OUTPUT_BITMAP_LIST, Bitmap.class)) != null) {
                        serverLogger.m4966a();
                        if (parcelableArrayList.isEmpty()) {
                            ScsService.m5021a(scsService);
                            AiDrawingSamsungAnalyticsUtils aiDrawingSamsungAnalyticsUtils = AiDrawingSamsungAnalyticsUtils.f8400a;
                            aiDrawingSamsungAnalyticsUtils.getClass();
                            Event.f8423a.getClass();
                            String str2 = Event.f8412J.f8449a;
                            aiDrawingSamsungAnalyticsUtils.getClass();
                            AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4792b(str2, AiDrawingSamsungAnalyticsUtils.m4793c()));
                            scsService.f9415b.m4852c("failed!!! : resultBitmaps is empty", new Object[0]);
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            BitmapProcessingUtil bitmapProcessingUtil = BitmapProcessingUtil.f9315a;
                            Object obj2 = parcelableArrayList.get(0);
                            AbstractC6405j.m14277e(obj2, "get(...)");
                            bitmapProcessingUtil.getClass();
                            Bitmap bitmapM4980g = BitmapProcessingUtil.m4980g(drawingActivity, (Bitmap) obj2);
                            for (Bitmap bitmap : parcelableArrayList) {
                                BitmapProcessingUtil bitmapProcessingUtil2 = BitmapProcessingUtil.f9315a;
                                AbstractC6405j.m14275c(bitmap);
                                bitmapProcessingUtil2.getClass();
                                arrayList2.add(BitmapProcessingUtil.m4974a(drawingActivity, bitmap, bitmapM4980g));
                            }
                            arrayList2.add(0, null);
                            FlowFactory.f8474a.getClass();
                            StateFlowDelegate.Emitter emitter = FlowFactory.f8475b.f8631P;
                            emitter.m4813C(arrayList2);
                            emitter.m4815E((Bitmap) arrayList2.get(1));
                            emitter.m4823d(1);
                            SharedFlowDelegate.Emitter emitter2 = FlowFactory.f8476c.f8552d;
                            emitter2.m4809a(FlowEvent.UpdateResultPage.f8542a, "");
                            emitter.m4822c(1);
                            emitter2.m4809a(FlowEvent.ReleasePenMode.f8504a, "");
                            SharedFlowDelegate.Emitter.m4807c(emitter2, new ViewEvent.UpdateViewContent(Views.RevealResultView.f8577a));
                            ScsService.m5021a(scsService);
                        }
                    }
                } else {
                    ScsService.m5021a(scsService);
                    ScsService.m5022b(scsService, task.getException());
                }
                return Unit.f28134a;
            default:
                return ViewTableResultViewDialog.createTableView$lambda$27((C6415t) this.f31625c, (ViewTableResultViewDialog) this.f31624b, ((Boolean) obj).booleanValue());
        }
    }
}
