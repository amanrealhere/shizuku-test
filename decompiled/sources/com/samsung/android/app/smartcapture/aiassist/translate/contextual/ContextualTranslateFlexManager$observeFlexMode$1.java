package com.samsung.android.app.smartcapture.aiassist.translate.contextual;

import com.samsung.android.app.smartcapture.aiassist.controller.state.WindowState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p131ey.AbstractC4374e1;
import p131ey.InterfaceC4387j;
import p131ey.InterfaceC4424w0;
import p471u6.C10044i;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.translate.contextual.ContextualTranslateFlexManager$observeFlexMode$1", m18691f = "ContextualTranslateFlexManager.kt", m18692l = {19}, m18693m = "invokeSuspend", m18694v = 1)
final class ContextualTranslateFlexManager$observeFlexMode$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f12333e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ContextualTranslateFlexManager f12334f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ InterfaceC4424w0 f12335s;

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.aiassist.translate.contextual.ContextualTranslateFlexManager$observeFlexMode$1$1 */
    @Metadata(m14255d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m14256d2 = {"Lu6/i;", "layoutInfo", "", "<anonymous>", "(Lu6/i;)V"}, m14257k = 3, m14258mv = {2, 2, 0})
    @InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.translate.contextual.ContextualTranslateFlexManager$observeFlexMode$1$1", m18691f = "ContextualTranslateFlexManager.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
    final class C23101 extends AbstractC9534h implements Function2 {

        /* JADX INFO: renamed from: e */
        public /* synthetic */ Object f12336e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ContextualTranslateFlexManager f12337f;

        /* JADX INFO: renamed from: s */
        public final /* synthetic */ InterfaceC4424w0 f12338s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23101(ContextualTranslateFlexManager contextualTranslateFlexManager, InterfaceC4424w0 interfaceC4424w0, Continuation continuation) {
            super(2, continuation);
            this.f12337f = contextualTranslateFlexManager;
            this.f12338s = interfaceC4424w0;
        }

        @Override // su.AbstractC9527a
        public final Continuation create(Object obj, Continuation continuation) {
            C23101 c23101 = new C23101(this.f12337f, this.f12338s, continuation);
            c23101.f12336e = obj;
            return c23101;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C23101 c23101 = (C23101) create((C10044i) obj, (Continuation) obj2);
            Unit unit = Unit.f28134a;
            c23101.invokeSuspend(unit);
            return unit;
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            C10044i c10044i = (C10044i) this.f12336e;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            AbstractC11267qe.m20542b(obj);
            this.f12337f.f12331c.mo6511c("Update Folding info = " + c10044i, new Object[0]);
            this.f12338s.mo4803e(new WindowState.IsFlexMode(c10044i));
            return Unit.f28134a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContextualTranslateFlexManager$observeFlexMode$1(ContextualTranslateFlexManager contextualTranslateFlexManager, InterfaceC4424w0 interfaceC4424w0, Continuation continuation) {
        super(2, continuation);
        this.f12334f = contextualTranslateFlexManager;
        this.f12335s = interfaceC4424w0;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ContextualTranslateFlexManager$observeFlexMode$1(this.f12334f, this.f12335s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ContextualTranslateFlexManager$observeFlexMode$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f12333e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            ContextualTranslateFlexManager contextualTranslateFlexManager = this.f12334f;
            InterfaceC4387j interfaceC4387jM19306a = contextualTranslateFlexManager.f12332d.m19306a(contextualTranslateFlexManager.f12329a);
            C23101 c23101 = new C23101(contextualTranslateFlexManager, this.f12335s, null);
            this.f12333e = 1;
            if (AbstractC4374e1.m11842i(interfaceC4387jM19306a, c23101, this) == enumC9174a) {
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
