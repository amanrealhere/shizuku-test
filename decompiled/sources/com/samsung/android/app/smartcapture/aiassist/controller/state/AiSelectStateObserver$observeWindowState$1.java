package com.samsung.android.app.smartcapture.aiassist.controller.state;

import androidx.fragment.app.C0436e0;
import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.LiveScrollWindow;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewHelper;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewModel;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.device.TentStateManager;
import com.samsung.android.app.smartcapture.baseutil.textextraction.TextExtractionDrawHelperWrapper;
import com.samsung.android.vexfwk.sdk.docscan.C3233d;
import dj.C4001e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import p131ey.AbstractC4374e1;
import p131ey.C4410q1;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.state.AiSelectStateObserver$observeWindowState$1", m18691f = "AiSelectStateObserver.kt", m18692l = {57}, m18693m = "invokeSuspend", m18694v = 1)
final class AiSelectStateObserver$observeWindowState$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f11805e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AiSelectStateObserver f11806f;

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.aiassist.controller.state.AiSelectStateObserver$observeWindowState$1$1 */
    @Metadata(m14255d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m14256d2 = {"<anonymous>", "", "state", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/WindowState;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.state.AiSelectStateObserver$observeWindowState$1$1", m18691f = "AiSelectStateObserver.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
    final class C22991 extends AbstractC9534h implements Function2 {

        /* JADX INFO: renamed from: e */
        public /* synthetic */ Object f11807e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AiSelectStateObserver f11808f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22991(AiSelectStateObserver aiSelectStateObserver, Continuation continuation) {
            super(2, continuation);
            this.f11808f = aiSelectStateObserver;
        }

        @Override // su.AbstractC9527a
        public final Continuation create(Object obj, Continuation continuation) {
            C22991 c22991 = new C22991(this.f11808f, continuation);
            c22991.f11807e = obj;
            return c22991;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C22991 c22991 = (C22991) create((WindowState) obj, (Continuation) obj2);
            Unit unit = Unit.f28134a;
            c22991.invokeSuspend(unit);
            return unit;
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            TextExtractionDrawHelperWrapper textExtractionDrawHelperWrapper;
            TextExtractionDrawHelperWrapper textExtractionDrawHelperWrapper2;
            WindowState state = (WindowState) this.f11807e;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            AbstractC11267qe.m20542b(obj);
            AiSelectStateHandler aiSelectStateHandler = this.f11808f.f11783j;
            if (aiSelectStateHandler != null) {
                AbstractC6405j.m14278f(state, "state");
                if (state instanceof WindowState.IsWritingAssistVisible) {
                    LiveScrollWindow liveScrollWindow = aiSelectStateHandler.f11759a.f10335I2;
                    if (liveScrollWindow != null) {
                        liveScrollWindow.m5839h();
                        liveScrollWindow.f11419K = false;
                        liveScrollWindow.m5855z();
                    }
                    TextExtractionViewModel textExtractionViewModel = aiSelectStateHandler.f11769k;
                    textExtractionViewModel.f11880X = true;
                    TextExtractionViewHelper textExtractionViewHelper = textExtractionViewModel.f11878Q;
                    if (textExtractionViewHelper != null && (textExtractionDrawHelperWrapper2 = textExtractionViewHelper.f11851m) != null) {
                        textExtractionDrawHelperWrapper2.f13442a.ifPresent(new C4001e(0, new C3233d(6, true)));
                    }
                    aiSelectStateHandler.f11762d.m5693k();
                } else if (state instanceof WindowState.IsWritingAssistInVisible) {
                    LiveScrollWindow liveScrollWindow2 = aiSelectStateHandler.f11759a.f10335I2;
                    if (liveScrollWindow2 != null) {
                        liveScrollWindow2.f11419K = true;
                        liveScrollWindow2.m5855z();
                    }
                    TextExtractionViewModel textExtractionViewModel2 = aiSelectStateHandler.f11769k;
                    textExtractionViewModel2.f11880X = false;
                    TextExtractionViewHelper textExtractionViewHelper2 = textExtractionViewModel2.f11878Q;
                    if (textExtractionViewHelper2 != null && (textExtractionDrawHelperWrapper = textExtractionViewHelper2.f11851m) != null) {
                        textExtractionDrawHelperWrapper.f13442a.ifPresent(new C4001e(0, new C3233d(6, false)));
                    }
                    if (aiSelectStateHandler.f11762d.f10821b.m5705a()) {
                        aiSelectStateHandler.f11762d.m5696n();
                    }
                } else {
                    if (!(state instanceof WindowState.IsFlexMode)) {
                        throw new C0436e0(7);
                    }
                    AiAssistSmartSelectActivity aiAssistSmartSelectActivity = aiSelectStateHandler.f11759a;
                    boolean z9 = TentStateManager.m6373a(aiAssistSmartSelectActivity.getBaseContext()).f12988g;
                    int iM6334q = DeviceUtils.m6334q(aiAssistSmartSelectActivity.getBaseContext());
                    if (aiAssistSmartSelectActivity.m5594L().f11289d != z9 || aiAssistSmartSelectActivity.m5594L().f11288c != iM6334q) {
                        aiAssistSmartSelectActivity.f10412x2.m6514d("checkFinishByFoldStateChanged: stop ai assist", new Object[0]);
                        AiAssistSmartSelectActivity.m5583G(aiAssistSmartSelectActivity, true, null, false, 6);
                    }
                    aiSelectStateHandler.f11761c.m5617i(((WindowState.IsFlexMode) state).f11834a);
                }
            }
            return Unit.f28134a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiSelectStateObserver$observeWindowState$1(AiSelectStateObserver aiSelectStateObserver, Continuation continuation) {
        super(2, continuation);
        this.f11806f = aiSelectStateObserver;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new AiSelectStateObserver$observeWindowState$1(this.f11806f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AiSelectStateObserver$observeWindowState$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f11805e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            AiSelectStateObserver aiSelectStateObserver = this.f11806f;
            C4410q1 c4410q1 = aiSelectStateObserver.f11776c.f11930c;
            C22991 c22991 = new C22991(aiSelectStateObserver, null);
            this.f11805e = 1;
            if (AbstractC4374e1.m11842i(c4410q1, c22991, this) == enumC9174a) {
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
