package com.samsung.android.app.smartcapture.aiassist.view;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.WindowInsets;
import androidx.room.C0668p;
import com.samsung.android.app.sdk.deepsky.textextraction.entity.EntityType;
import com.samsung.android.app.sdk.deepsky.textextraction.result.EntityData;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.smartcapture.aiassist.model.ScreenBoundaryInfo;
import com.samsung.android.app.smartcapture.aiassist.p061vi.OverlayConfigs;
import com.samsung.android.app.smartcapture.aiassist.p061vi.renderer.BackgroundRenderer;
import com.samsung.android.app.smartcapture.aiassist.p061vi.renderer.CircleRenderer;
import com.samsung.android.app.smartcapture.aiassist.p061vi.renderer.DebugRenderer;
import com.samsung.android.app.smartcapture.aiassist.p061vi.renderer.DimLayerRenderer;
import com.samsung.android.app.smartcapture.aiassist.p061vi.renderer.DrawingRenderer;
import com.samsung.android.app.smartcapture.aiassist.p061vi.renderer.OnTranslatingDimLayerRenderer;
import com.samsung.android.app.smartcapture.aiassist.p061vi.renderer.OutlineRenderer;
import com.samsung.android.app.smartcapture.aiassist.p061vi.renderer.PolygonRenderer;
import com.samsung.android.app.smartcapture.aiassist.p061vi.renderer.ProcessingRenderer;
import com.samsung.android.app.smartcapture.aiassist.p061vi.renderer.TextHighlightRenderer;
import com.samsung.android.app.smartcapture.aiassist.p061vi.renderer.UnderLineDrawInfo;
import com.samsung.android.app.smartcapture.aiassist.p061vi.renderer.UnderlineRenderer;
import com.samsung.android.app.smartcapture.baseutil.developermenu.ConfigurationRepository;
import com.samsung.android.app.smartcapture.baseutil.telemetry.TelemetryData;
import com.samsung.android.app.smartcapture.baseutil.telemetry.TelemetryRepository;
import com.samsung.android.app.smartcapture.solution.model.OnScreenEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p008a7.C0153r;
import p008a7.C0154r0;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p021ay.C0915p1;
import p099dq.C4010a;
import p131ey.C4371d1;
import p131ey.C4402o;
import p131ey.C4423w;
import p131ey.InterfaceC4390k;
import p143f9.C4679l;
import p160fy.AbstractC4913c;
import p245jr.C6187b;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p522w9.AbstractC11267qe;
import q00.AbstractC8471a;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001:\u0001@B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0015\u001a\u00020\u000e2\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u0013¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u0017\u001a\u00020\u000e2\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u0013¢\u0006\u0004\b\u0017\u0010\u0016J%\u0010\u0018\u001a\u00020\u000e2\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u0013¢\u0006\u0004\b\u0018\u0010\u0016J%\u0010\u0019\u001a\u00020\u000e2\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u0013¢\u0006\u0004\b\u0019\u0010\u0016J%\u0010\u001a\u001a\u00020\u000e2\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u0013¢\u0006\u0004\b\u001a\u0010\u0016J%\u0010\u001b\u001a\u00020\u000e2\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u0013¢\u0006\u0004\b\u001b\u0010\u0016J%\u0010\u001c\u001a\u00020\u000e2\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u0013¢\u0006\u0004\b\u001c\u0010\u0016J\u0015\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\r\u0010\"\u001a\u00020!¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b%\u0010&R\"\u0010,\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010 R8\u00106\u001a\u0018\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010/\u0018\u00010-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u0010:\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010(\u001a\u0004\b8\u0010*\"\u0004\b9\u0010 R*\u0010?\u001a\u00020\u001d2\u0006\u0010;\u001a\u00020\u001d8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010(\u001a\u0004\b=\u0010*\"\u0004\b>\u0010 ¨\u0006A"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/view/OverlayView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/result/TextData;", "textData", "", "setTextData", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/result/TextData;)V", "Ljava/util/ArrayList;", "Lcom/samsung/android/app/smartcapture/solution/model/OnScreenEntity;", "Lkotlin/collections/ArrayList;", "list", "setBoundaryRectList", "(Ljava/util/ArrayList;)V", "setObjectRectList", "setTextRectList", "setInstanceRectList", "setHeroRectList", "setMultimodalList", "setTableEntityList", "", "isToolTypeStylus", "setStrokeWidth", "(Z)V", "", "getCornerRadius", "()F", "Landroid/graphics/RectF;", "getCurrentRect", "()Landroid/graphics/RectF;", "j2", "Z", "getShouldDrawRenderer", "()Z", "setShouldDrawRenderer", "shouldDrawRenderer", "Lkotlin/Function2;", "Landroid/view/MotionEvent;", "Landroid/view/PointerIcon;", "k2", "Lkotlin/jvm/functions/Function2;", "getPointerIconResolver", "()Lkotlin/jvm/functions/Function2;", "setPointerIconResolver", "(Lkotlin/jvm/functions/Function2;)V", "pointerIconResolver", "q2", "getLiveScrollMode", "setLiveScrollMode", "liveScrollMode", "value", "r2", "getLiveScrollIndicatorMirrored", "setLiveScrollIndicatorMirrored", "liveScrollIndicatorMirrored", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class OverlayView extends View {

    /* JADX INFO: renamed from: s2 */
    public static final /* synthetic */ int f12705s2 = 0;

    /* JADX INFO: renamed from: H */
    public final PolygonRenderer f12706H;

    /* JADX INFO: renamed from: L */
    public final UnderlineRenderer f12707L;

    /* JADX INFO: renamed from: M */
    public final DebugRenderer f12708M;

    /* JADX INFO: renamed from: Q */
    public final TextHighlightRenderer f12709Q;

    /* JADX INFO: renamed from: V1 */
    public final DimLayerRenderer f12710V1;

    /* JADX INFO: renamed from: a */
    public final C4679l f12711a;

    /* JADX INFO: renamed from: b */
    public final CircleRenderer f12712b;

    /* JADX INFO: renamed from: c */
    public final BackgroundRenderer f12713c;

    /* JADX INFO: renamed from: d */
    public final OnTranslatingDimLayerRenderer f12714d;

    /* JADX INFO: renamed from: e */
    public final OutlineRenderer f12715e;

    /* JADX INFO: renamed from: f */
    public final ProcessingRenderer f12716f;

    /* JADX INFO: renamed from: h2 */
    public boolean f12717h2;

    /* JADX INFO: renamed from: i2 */
    public boolean f12718i2;

    /* JADX INFO: renamed from: j2, reason: from kotlin metadata */
    public boolean shouldDrawRenderer;

    /* JADX INFO: renamed from: k2, reason: from kotlin metadata */
    public Function2 pointerIconResolver;

    /* JADX INFO: renamed from: l2 */
    public final ScreenBoundaryInfo f12721l2;

    /* JADX INFO: renamed from: m2 */
    public final C4371d1 f12722m2;

    /* JADX INFO: renamed from: n2 */
    public C0915p1 f12723n2;

    /* JADX INFO: renamed from: o2 */
    public int f12724o2;

    /* JADX INFO: renamed from: p2 */
    public final C6187b f12725p2;

    /* JADX INFO: renamed from: q2, reason: from kotlin metadata */
    public boolean liveScrollMode;

    /* JADX INFO: renamed from: r2, reason: from kotlin metadata */
    public boolean liveScrollIndicatorMirrored;

    /* JADX INFO: renamed from: s */
    public final DrawingRenderer f12728s;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/view/OverlayView$Companion;", "", "<init>", "()V", "TAG", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.aiassist.view.OverlayView$onAttachedToWindow$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.view.OverlayView$onAttachedToWindow$1", m18691f = "OverlayView.kt", m18692l = {107}, m18693m = "invokeSuspend", m18694v = 1)
    final class C23261 extends AbstractC9534h implements Function2 {

        /* JADX INFO: renamed from: e */
        public int f12729e;

        /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.aiassist.view.OverlayView$onAttachedToWindow$1$1, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lcom/samsung/android/app/smartcapture/baseutil/telemetry/TelemetryData;", "acc", "value"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.view.OverlayView$onAttachedToWindow$1$1", m18691f = "OverlayView.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
        final class AnonymousClass1 extends AbstractC9534h implements Function3 {

            /* JADX INFO: renamed from: e */
            public /* synthetic */ List f12731e;

            /* JADX INFO: renamed from: f */
            public /* synthetic */ TelemetryData f12732f;

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (Continuation) obj3);
                anonymousClass1.f12731e = (List) obj;
                anonymousClass1.f12732f = (TelemetryData) obj2;
                return anonymousClass1.invokeSuspend(Unit.f28134a);
            }

            @Override // su.AbstractC9527a
            public final Object invokeSuspend(Object obj) {
                List list = this.f12731e;
                TelemetryData telemetryData = this.f12732f;
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                return AbstractC7332o.m15745g0(list, telemetryData);
            }
        }

        public C23261(Continuation continuation) {
            super(2, continuation);
        }

        @Override // su.AbstractC9527a
        public final Continuation create(Object obj, Continuation continuation) {
            return OverlayView.this.new C23261(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C23261) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            final OverlayView overlayView = OverlayView.this;
            C4371d1 c4371d1 = overlayView.f12722m2;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i11 = this.f12729e;
            Unit unit = Unit.f28134a;
            if (i11 == 0) {
                AbstractC11267qe.m20542b(obj);
                int size = c4371d1 != null ? c4371d1.mo4801a().size() : 0;
                if (c4371d1 != null) {
                    if (size < 0) {
                        throw new IllegalArgumentException(AbstractC8471a.m17545f(size, "Drop count should be non-negative, but had ").toString());
                    }
                    Continuation continuation = null;
                    C4402o c4402o = new C4402o(new C4010a(6), new C0668p(new C4423w(c4371d1, size), new AnonymousClass1(3, null), 5), continuation, 0);
                    InterfaceC4390k interfaceC4390k = new InterfaceC4390k() { // from class: com.samsung.android.app.smartcapture.aiassist.view.OverlayView.onAttachedToWindow.1.2
                        @Override // p131ey.InterfaceC4390k
                        /* JADX INFO: renamed from: h */
                        public final Object mo2071h(Object obj2, Continuation continuation2) {
                            OverlayView overlayView2 = overlayView;
                            DebugRenderer debugRenderer = overlayView2.f12708M;
                            debugRenderer.f12571h.clear();
                            debugRenderer.f12571h.addAll((List) obj2);
                            overlayView2.invalidate();
                            return Unit.f28134a;
                        }
                    };
                    this.f12729e = 1;
                    Object objM12367a = AbstractC4913c.m12367a(new C0154r0(c4402o, interfaceC4390k, continuation, 21), this);
                    if (objM12367a != EnumC9174a.COROUTINE_SUSPENDED) {
                        objM12367a = unit;
                    }
                    if (objM12367a == enumC9174a) {
                        return enumC9174a;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
            }
            return unit;
        }
    }

    static {
        new Companion(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverlayView(Context context) {
        super(context);
        AbstractC6405j.m14278f(context, "context");
        this.f12711a = new C4679l(new RectF());
        this.f12712b = new CircleRenderer(this);
        this.f12713c = new BackgroundRenderer(this);
        this.f12714d = new OnTranslatingDimLayerRenderer(this);
        this.f12715e = new OutlineRenderer(this);
        this.f12716f = new ProcessingRenderer(this);
        this.f12728s = new DrawingRenderer(this);
        this.f12706H = new PolygonRenderer(this);
        this.f12707L = new UnderlineRenderer(this);
        this.f12708M = new DebugRenderer();
        this.f12709Q = new TextHighlightRenderer(this);
        this.f12710V1 = new DimLayerRenderer(this);
        this.shouldDrawRenderer = true;
        ScreenBoundaryInfo.Companion companion = ScreenBoundaryInfo.f11993o;
        Context context2 = getContext();
        AbstractC6405j.m14277e(context2, "getContext(...)");
        this.f12721l2 = ScreenBoundaryInfo.Companion.m5981a(companion, context2);
        TelemetryRepository telemetryRepository = TelemetryRepository.f13428a;
        telemetryRepository.getClass();
        C4371d1 c4371d1 = TelemetryRepository.f13429b;
        telemetryRepository.getClass();
        ConfigurationRepository.f12930a.getClass();
        this.f12722m2 = ConfigurationRepository.m6266d().m6776Q().m6888F0() ? c4371d1 : null;
        this.f12724o2 = -1;
        this.f12725p2 = new C6187b(this, new C0153r(28, this));
    }

    private final RectF getCurrentRect() {
        return (RectF) this.f12711a.f22898c;
    }

    /* JADX INFO: renamed from: a */
    public final void m6142a() {
        BackgroundRenderer backgroundRenderer = this.f12713c;
        backgroundRenderer.f12533b = false;
        backgroundRenderer.f12545n.cancel();
        backgroundRenderer.f12542k = 0.0f;
        backgroundRenderer.f12543l = 0.0f;
        View view = (View) backgroundRenderer.f12532a.get();
        if (view != null) {
            view.invalidate();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m6143b(Path path, Path particlePath) {
        AbstractC6405j.m14278f(path, "path");
        AbstractC6405j.m14278f(particlePath, "particlePath");
        DrawingRenderer drawingRenderer = this.f12728s;
        drawingRenderer.getClass();
        drawingRenderer.f12579c = path;
        drawingRenderer.f12580d = particlePath;
        invalidate();
    }

    public final float getCornerRadius() {
        return this.f12715e.f12607j;
    }

    public final boolean getLiveScrollIndicatorMirrored() {
        return this.liveScrollIndicatorMirrored;
    }

    public final boolean getLiveScrollMode() {
        return this.liveScrollMode;
    }

    public final Function2 getPointerIconResolver() {
        return this.pointerIconResolver;
    }

    public final boolean getShouldDrawRenderer() {
        return this.shouldDrawRenderer;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C6237f c6237f = AbstractC0899k0.f3948a;
        this.f12723n2 = AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(ExecutorC6236e.f27668c), null, null, new C23261(null), 3);
    }

    /* JADX WARN: Failed to calculate best type for var: r0v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v13 ??, new type: com.samsung.android.app.smartcapture.aiassist.vi.shader.GalaxyShader
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v13 ??, new type: com.samsung.android.app.smartcapture.aiassist.vi.shader.GalaxyShader
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r15v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v7 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v73 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v73 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v74 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v74 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v56 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v56 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v57 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v57 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v58 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v58 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v59 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v59 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v60 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v60 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v61 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v61 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v13 ??, new type: android.graphics.RuntimeShader
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderAllow(TypeUpdate.java:66)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryWiderObjects(FixTypesVisitor.java:795)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:249)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    @Override // android.view.View
    public final void onDraw(android.graphics.Canvas r32) {
        /*
            Method dump skipped, instruction units count: 2453
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.samsung.android.app.smartcapture.aiassist.view.OverlayView.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    public final void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
        Context context;
        Context context2;
        if (z9) {
            WindowInsets rootWindowInsets = getRootWindowInsets();
            OutlineRenderer outlineRenderer = this.f12715e;
            if (rootWindowInsets != null) {
                outlineRenderer.m6125a(rootWindowInsets);
            }
            View view = (View) outlineRenderer.f12598a.get();
            if (view != null && (context2 = view.getContext()) != null) {
                outlineRenderer.m6132h(context2);
            }
        }
        ProcessingRenderer processingRenderer = this.f12716f;
        View view2 = (View) processingRenderer.f12642a.get();
        if (view2 != null && (context = view2.getContext()) != null) {
            processingRenderer.m6135a(context);
        }
        super.onLayout(z9, i11, i12, i13, i14);
    }

    @Override // android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent event, int i11) {
        PointerIcon pointerIcon;
        AbstractC6405j.m14278f(event, "event");
        Function2 function2 = this.pointerIconResolver;
        return (function2 == null || (pointerIcon = (PointerIcon) function2.invoke(event, Integer.valueOf(i11))) == null) ? super.onResolvePointerIcon(event, i11) : pointerIcon;
    }

    public final void setBoundaryRectList(ArrayList<OnScreenEntity> list) {
        AbstractC6405j.m14278f(list, "list");
        DebugRenderer debugRenderer = this.f12708M;
        debugRenderer.f12564a.clear();
        debugRenderer.f12564a.addAll(list);
    }

    public final void setHeroRectList(ArrayList<OnScreenEntity> list) {
        AbstractC6405j.m14278f(list, "list");
        DebugRenderer debugRenderer = this.f12708M;
        debugRenderer.f12568e.clear();
        debugRenderer.f12568e.addAll(list);
    }

    public final void setInstanceRectList(ArrayList<OnScreenEntity> list) {
        AbstractC6405j.m14278f(list, "list");
        DebugRenderer debugRenderer = this.f12708M;
        debugRenderer.f12567d.clear();
        debugRenderer.f12567d.addAll(list);
    }

    public final void setLiveScrollIndicatorMirrored(boolean z9) {
        if (this.liveScrollIndicatorMirrored == z9) {
            return;
        }
        this.liveScrollIndicatorMirrored = z9;
        invalidate();
    }

    public final void setLiveScrollMode(boolean z9) {
        this.liveScrollMode = z9;
    }

    public final void setMultimodalList(ArrayList<OnScreenEntity> list) {
        AbstractC6405j.m14278f(list, "list");
        DebugRenderer debugRenderer = this.f12708M;
        debugRenderer.f12569f.clear();
        debugRenderer.f12569f.addAll(list);
    }

    public final void setObjectRectList(ArrayList<OnScreenEntity> list) {
        AbstractC6405j.m14278f(list, "list");
        DebugRenderer debugRenderer = this.f12708M;
        debugRenderer.f12565b.clear();
        debugRenderer.f12565b.addAll(list);
    }

    public final void setPointerIconResolver(Function2 function2) {
        this.pointerIconResolver = function2;
    }

    public final void setShouldDrawRenderer(boolean z9) {
        this.shouldDrawRenderer = z9;
    }

    public final void setStrokeWidth(boolean isToolTypeStylus) {
        Paint paint = this.f12728s.f12586j;
        if (isToolTypeStylus) {
            OverlayConfigs.f12500a.getClass();
            paint.setStrokeWidth(OverlayConfigs.f12515p);
        } else {
            OverlayConfigs.f12500a.getClass();
            paint.setStrokeWidth(OverlayConfigs.f12514o);
        }
    }

    public final void setTableEntityList(ArrayList<OnScreenEntity> list) {
        AbstractC6405j.m14278f(list, "list");
        DebugRenderer debugRenderer = this.f12708M;
        debugRenderer.f12570g.clear();
        debugRenderer.f12570g.addAll(list);
    }

    public final void setTextData(TextData textData) {
        AbstractC6405j.m14278f(textData, "textData");
        UnderlineRenderer underlineRenderer = this.f12707L;
        Logger logger = underlineRenderer.f12658b;
        ArrayList arrayList = underlineRenderer.f12660d;
        arrayList.clear();
        EntityData entityData = textData.getEntityData();
        if (entityData != null) {
            logger.info("updateEntity = " + entityData.getEntityList().size());
            List<EntityData.EntityInfo> entityList = entityData.getEntityList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayListM15771a = AbstractC7333p.m15771a(EntityType.PHONE, EntityType.EMAIL, EntityType.URL, EntityType.UNIT);
            for (EntityData.EntityInfo entityInfo : entityList) {
                if (arrayListM15771a.contains(EntityType.INSTANCE.toEntityType(entityInfo.getType()))) {
                    Iterator<EntityData.UnderlineInfo> it = entityInfo.getUnderlineList().iterator();
                    while (it.hasNext()) {
                        arrayList2.add(new UnderLineDrawInfo(entityInfo.getType(), it.next()));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((UnderLineDrawInfo) it2.next()).f12654a);
            }
            List listM15712B = AbstractC7332o.m15712B(arrayList3);
            if (listM15712B.isEmpty()) {
                listM15712B = null;
            }
            if (listM15712B != null) {
                logger.info("it has entity: " + listM15712B);
            }
            arrayList.addAll(arrayList2);
        }
        postInvalidate();
    }

    public final void setTextRectList(ArrayList<OnScreenEntity> list) {
        AbstractC6405j.m14278f(list, "list");
        DebugRenderer debugRenderer = this.f12708M;
        debugRenderer.f12566c.clear();
        debugRenderer.f12566c.addAll(list);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverlayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractC6405j.m14278f(context, "context");
        this.f12711a = new C4679l(new RectF());
        this.f12712b = new CircleRenderer(this);
        this.f12713c = new BackgroundRenderer(this);
        this.f12714d = new OnTranslatingDimLayerRenderer(this);
        this.f12715e = new OutlineRenderer(this);
        this.f12716f = new ProcessingRenderer(this);
        this.f12728s = new DrawingRenderer(this);
        this.f12706H = new PolygonRenderer(this);
        this.f12707L = new UnderlineRenderer(this);
        this.f12708M = new DebugRenderer();
        this.f12709Q = new TextHighlightRenderer(this);
        this.f12710V1 = new DimLayerRenderer(this);
        this.shouldDrawRenderer = true;
        ScreenBoundaryInfo.Companion companion = ScreenBoundaryInfo.f11993o;
        Context context2 = getContext();
        AbstractC6405j.m14277e(context2, "getContext(...)");
        this.f12721l2 = ScreenBoundaryInfo.Companion.m5981a(companion, context2);
        TelemetryRepository telemetryRepository = TelemetryRepository.f13428a;
        telemetryRepository.getClass();
        C4371d1 c4371d1 = TelemetryRepository.f13429b;
        telemetryRepository.getClass();
        ConfigurationRepository.f12930a.getClass();
        this.f12722m2 = ConfigurationRepository.m6266d().m6776Q().m6888F0() ? c4371d1 : null;
        this.f12724o2 = -1;
        this.f12725p2 = new C6187b(this, new C0153r(28, this));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverlayView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        AbstractC6405j.m14278f(context, "context");
        this.f12711a = new C4679l(new RectF());
        this.f12712b = new CircleRenderer(this);
        this.f12713c = new BackgroundRenderer(this);
        this.f12714d = new OnTranslatingDimLayerRenderer(this);
        this.f12715e = new OutlineRenderer(this);
        this.f12716f = new ProcessingRenderer(this);
        this.f12728s = new DrawingRenderer(this);
        this.f12706H = new PolygonRenderer(this);
        this.f12707L = new UnderlineRenderer(this);
        this.f12708M = new DebugRenderer();
        this.f12709Q = new TextHighlightRenderer(this);
        this.f12710V1 = new DimLayerRenderer(this);
        this.shouldDrawRenderer = true;
        ScreenBoundaryInfo.Companion companion = ScreenBoundaryInfo.f11993o;
        Context context2 = getContext();
        AbstractC6405j.m14277e(context2, "getContext(...)");
        this.f12721l2 = ScreenBoundaryInfo.Companion.m5981a(companion, context2);
        TelemetryRepository telemetryRepository = TelemetryRepository.f13428a;
        telemetryRepository.getClass();
        C4371d1 c4371d1 = TelemetryRepository.f13429b;
        telemetryRepository.getClass();
        ConfigurationRepository.f12930a.getClass();
        this.f12722m2 = ConfigurationRepository.m6266d().m6776Q().m6888F0() ? c4371d1 : null;
        this.f12724o2 = -1;
        this.f12725p2 = new C6187b(this, new C0153r(28, this));
    }
}
