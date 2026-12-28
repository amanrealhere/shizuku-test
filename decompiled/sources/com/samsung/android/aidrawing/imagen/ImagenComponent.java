package com.samsung.android.aidrawing.imagen;

import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.base.Component;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.share.FlowEvent;
import com.samsung.android.aidrawing.common.flow.share.SharedFlowDelegate;
import com.samsung.android.aidrawing.common.flow.share.ViewEvent;
import com.samsung.android.aidrawing.common.flow.share.Views;
import com.samsung.android.aidrawing.common.job.ImagenJobController;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.databinding.AiDrawingBodyLayoutBinding;
import com.samsung.android.aidrawing.imagen.data.factory.ControlNetFactory;
import com.samsung.android.aidrawing.imagen.data.factory.ScribbleControlNetFactory;
import com.samsung.android.aidrawing.imagen.delegate.GeminiDelegate;
import com.samsung.android.aidrawing.imagen.prompt.StyleRepository;
import com.samsung.android.aidrawing.imagen.vertex.ImagenDelegate;
import com.samsung.android.aidrawing.scs.ScsService;
import com.samsung.android.aidrawing.settings.AiDrawingSettingsProvider;
import com.samsung.android.aidrawing.sketchedit.SGEComponent;
import com.samsung.android.aidrawing.view.rootview.LoadingViewDelegate;
import com.samsung.android.app.smartcapture.baseutil.kotlin.CoroutineSwitcher;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.base.tasks.Task;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.Job;
import lu.C6866o;
import p015ak.C0270e;
import p021ay.C0915p1;
import p195hi.C5422b;
import p522w9.AbstractC11248pe;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/ImagenComponent;", "Lcom/samsung/android/aidrawing/base/Component;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ImagenComponent extends Component {

    /* JADX INFO: renamed from: d */
    public final AiDrawingBodyLayoutBinding f8985d;

    /* JADX INFO: renamed from: e */
    public final LoggerBase f8986e;

    /* JADX INFO: renamed from: f */
    public final AiDrawingSettingsProvider f8987f;

    /* JADX INFO: renamed from: g */
    public C0915p1 f8988g;

    /* JADX INFO: renamed from: h */
    public final SGEComponent f8989h;

    /* JADX INFO: renamed from: i */
    public final C6866o f8990i;

    /* JADX INFO: renamed from: j */
    public final C6866o f8991j;

    /* JADX INFO: renamed from: k */
    public final C6866o f8992k;

    /* JADX INFO: renamed from: l */
    public final ImagenDelegate f8993l;

    /* JADX INFO: renamed from: m */
    public final ScsService f8994m;

    /* JADX INFO: renamed from: n */
    public final StyleRepository f8995n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagenComponent(final DrawingActivity drawingActivity, AiDrawingBodyLayoutBinding binding) {
        super(drawingActivity);
        AbstractC6405j.m14278f(binding, "binding");
        this.f8985d = binding;
        Logger.f8663a.getClass();
        this.f8986e = Logger.Companion.m4849a("ImagenComponent");
        this.f8987f = new AiDrawingSettingsProvider(drawingActivity);
        this.f8989h = new SGEComponent(drawingActivity);
        final int i11 = 0;
        this.f8990i = AbstractC11248pe.m20529b(new Function0() { // from class: re.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i11) {
                    case 0:
                        return new GeminiDelegate(drawingActivity);
                    default:
                        return new ScribbleControlNetFactory(drawingActivity);
                }
            }
        });
        final int i12 = 1;
        this.f8991j = AbstractC11248pe.m20529b(new Function0() { // from class: re.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i12) {
                    case 0:
                        return new GeminiDelegate(drawingActivity);
                    default:
                        return new ScribbleControlNetFactory(drawingActivity);
                }
            }
        });
        this.f8992k = AbstractC11248pe.m20529b(new C0270e(21, drawingActivity, this));
        this.f8993l = new ImagenDelegate(drawingActivity);
        this.f8994m = new ScsService(drawingActivity);
        this.f8995n = new StyleRepository(drawingActivity);
    }

    /* JADX INFO: renamed from: c */
    public static final void m4938c(ImagenComponent imagenComponent) {
        imagenComponent.getClass();
        LoadingViewDelegate.f9753a.getClass();
        LoadingViewDelegate.m5097b();
        Views.GenerateView generateView = Views.GenerateView.f8573a;
        FlowFactory flowFactory = FlowFactory.f8474a;
        flowFactory.getClass();
        SharedFlowDelegate sharedFlowDelegate = FlowFactory.f8476c;
        SharedFlowDelegate.Emitter.m4807c(sharedFlowDelegate.f8552d, new ViewEvent.SetVisibilityEvent(generateView, 8));
        Views.StyleSpinner styleSpinner = Views.StyleSpinner.f8578a;
        flowFactory.getClass();
        SharedFlowDelegate.Emitter.m4807c(sharedFlowDelegate.f8552d, new ViewEvent.SetVisibilityEvent(styleSpinner, 8));
        flowFactory.getClass();
        sharedFlowDelegate.f8552d.m4809a(FlowEvent.HideToolbarButtons.f8495a, "");
    }

    @Override // com.samsung.android.aidrawing.base.Component
    /* JADX INFO: renamed from: a */
    public final void mo4789a() {
        this.f8989h.mo4789a();
        ScsService scsService = this.f8994m;
        LoggerBase loggerBase = scsService.f9415b;
        Task task = scsService.f9419f;
        loggerBase.m4853d(AbstractC2834b.m8492i("Cancel Image Generation Request! taskId=", task != null ? task.getTaskId() : null), new Object[0]);
        Task task2 = scsService.f9419f;
        if (task2 != null) {
            scsService.f9418e.cancel(task2.getTaskId());
        }
        C0915p1 c0915p1 = this.f8988g;
        if (c0915p1 != null) {
            c0915p1.mo2419e(null);
        }
        ImagenJobController.f8661a.getClass();
        ArrayList arrayList = ImagenJobController.f8662b;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Job) it.next()).mo2419e(null);
        }
        arrayList.clear();
    }

    @Override // com.samsung.android.aidrawing.base.Component
    /* JADX INFO: renamed from: b */
    public final void mo4790b() {
        this.f8988g = CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6492d(new ImagenComponent$startSharedFLow$1(this, null)), null, new C5422b(26, this), 7);
    }

    /* JADX INFO: renamed from: d */
    public final ControlNetFactory m4939d() {
        return (ControlNetFactory) this.f8991j.getValue();
    }
}
