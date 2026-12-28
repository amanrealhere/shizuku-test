package com.samsung.android.app.smartcapture.aiassist.translate.contextual;

import android.content.Context;
import com.samsung.android.app.smartcapture.aiassist.controller.ToastManager;
import com.samsung.android.app.smartcapture.aiassist.controller.display.DisplayStateManager;
import com.samsung.android.app.smartcapture.aiassist.controller.state.WindowState;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.device.TentStateManager;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import p004a3.AbstractC0073a;
import p131ey.AbstractC4374e1;
import p131ey.C4410q1;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.translate.contextual.ContextualTranslationStateObserver$observeWindowState$1", m18691f = "ContextualTranslationStateObserver.kt", m18692l = {22}, m18693m = "invokeSuspend", m18694v = 1)
final class ContextualTranslationStateObserver$observeWindowState$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f12408e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ContextualTranslationStateObserver f12409f;

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.aiassist.translate.contextual.ContextualTranslationStateObserver$observeWindowState$1$1 */
    @Metadata(m14255d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m14256d2 = {"<anonymous>", "", "state", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/WindowState;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.translate.contextual.ContextualTranslationStateObserver$observeWindowState$1$1", m18691f = "ContextualTranslationStateObserver.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
    final class C23141 extends AbstractC9534h implements Function2 {

        /* JADX INFO: renamed from: e */
        public /* synthetic */ Object f12410e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ContextualTranslationStateObserver f12411f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23141(ContextualTranslationStateObserver contextualTranslationStateObserver, Continuation continuation) {
            super(2, continuation);
            this.f12411f = contextualTranslationStateObserver;
        }

        @Override // su.AbstractC9527a
        public final Continuation create(Object obj, Continuation continuation) {
            C23141 c23141 = new C23141(this.f12411f, continuation);
            c23141.f12410e = obj;
            return c23141;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C23141 c23141 = (C23141) create((WindowState) obj, (Continuation) obj2);
            Unit unit = Unit.f28134a;
            c23141.invokeSuspend(unit);
            return unit;
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            WindowState state = (WindowState) this.f12410e;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            AbstractC11267qe.m20542b(obj);
            ContextualTranslationStateHandler contextualTranslationStateHandler = this.f12411f.f12407c;
            if (contextualTranslationStateHandler != null) {
                AbstractC6405j.m14278f(state, "state");
                if (state instanceof WindowState.IsFlexMode) {
                    ContextualTranslationActivity contextualTranslationActivity = contextualTranslationStateHandler.f12404a;
                    boolean z9 = TentStateManager.m6373a(contextualTranslationActivity.getBaseContext()).f12988g;
                    int iM6334q = DeviceUtils.m6334q(contextualTranslationActivity.getBaseContext());
                    LoggerBase loggerBase = contextualTranslationActivity.f12376t2;
                    DisplayStateManager displayStateManager = contextualTranslationActivity.f12357E2;
                    boolean z11 = displayStateManager.f11289d;
                    int i11 = displayStateManager.f11288c;
                    StringBuilder sb2 = new StringBuilder("checkFinishByFoldStateChanged isTentMode ");
                    sb2.append(z11);
                    sb2.append(" -> ");
                    sb2.append(z9);
                    sb2.append(" folderState ");
                    loggerBase.m6514d(AbstractC0073a.m156h(i11, iM6334q, " -> ", sb2), new Object[0]);
                    DisplayStateManager displayStateManager2 = contextualTranslationActivity.f12357E2;
                    if (displayStateManager2.f11289d != z9 || displayStateManager2.f11288c != iM6334q) {
                        contextualTranslationActivity.f12376t2.m6514d("checkFinishByFoldStateChanged: stop contextual translation", new Object[0]);
                        ToastManager.Companion companion = ToastManager.f10695c;
                        Context baseContext = contextualTranslationActivity.getBaseContext();
                        AbstractC6405j.m14277e(baseContext, "getBaseContext(...)");
                        companion.getClass();
                        ToastManager toastManagerM5654a = ToastManager.Companion.m5654a(baseContext);
                        Context baseContext2 = contextualTranslationActivity.getBaseContext();
                        AbstractC6405j.m14277e(baseContext2, "getBaseContext(...)");
                        toastManagerM5654a.m5653a(baseContext2, "", true);
                        contextualTranslationActivity.finish();
                    }
                }
            }
            return Unit.f28134a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContextualTranslationStateObserver$observeWindowState$1(ContextualTranslationStateObserver contextualTranslationStateObserver, Continuation continuation) {
        super(2, continuation);
        this.f12409f = contextualTranslationStateObserver;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ContextualTranslationStateObserver$observeWindowState$1(this.f12409f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ContextualTranslationStateObserver$observeWindowState$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f12408e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            ContextualTranslationStateObserver contextualTranslationStateObserver = this.f12409f;
            C4410q1 c4410q1 = contextualTranslationStateObserver.f12406b.f12413b;
            C23141 c23141 = new C23141(contextualTranslationStateObserver, null);
            this.f12408e = 1;
            if (AbstractC4374e1.m11842i(c4410q1, c23141, this) == enumC9174a) {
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
