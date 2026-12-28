package com.samsung.android.app.smartcapture.aiassist.controller.window;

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
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.window.AiSelectWindowFlexManager$observeFlexMode$1", m18691f = "AiSelectWindowFlexManager.kt", m18692l = {20}, m18693m = "invokeSuspend", m18694v = 1)
final class AiSelectWindowFlexManager$observeFlexMode$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f11920e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AiSelectWindowFlexManager f11921f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ InterfaceC4424w0 f11922s;

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.aiassist.controller.window.AiSelectWindowFlexManager$observeFlexMode$1$1 */
    @Metadata(m14255d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m14256d2 = {"Lu6/i;", "layoutInfo", "", "<anonymous>", "(Lu6/i;)V"}, m14257k = 3, m14258mv = {2, 2, 0})
    @InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.window.AiSelectWindowFlexManager$observeFlexMode$1$1", m18691f = "AiSelectWindowFlexManager.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
    final class C23011 extends AbstractC9534h implements Function2 {

        /* JADX INFO: renamed from: e */
        public /* synthetic */ Object f11923e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AiSelectWindowFlexManager f11924f;

        /* JADX INFO: renamed from: s */
        public final /* synthetic */ InterfaceC4424w0 f11925s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23011(AiSelectWindowFlexManager aiSelectWindowFlexManager, InterfaceC4424w0 interfaceC4424w0, Continuation continuation) {
            super(2, continuation);
            this.f11924f = aiSelectWindowFlexManager;
            this.f11925s = interfaceC4424w0;
        }

        @Override // su.AbstractC9527a
        public final Continuation create(Object obj, Continuation continuation) {
            C23011 c23011 = new C23011(this.f11924f, this.f11925s, continuation);
            c23011.f11923e = obj;
            return c23011;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C23011 c23011 = (C23011) create((C10044i) obj, (Continuation) obj2);
            Unit unit = Unit.f28134a;
            c23011.invokeSuspend(unit);
            return unit;
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            C10044i c10044i = (C10044i) this.f11923e;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            AbstractC11267qe.m20542b(obj);
            this.f11924f.f11918c.mo6511c("Update Folding info = " + c10044i, new Object[0]);
            this.f11925s.mo4803e(new WindowState.IsFlexMode(c10044i));
            return Unit.f28134a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiSelectWindowFlexManager$observeFlexMode$1(AiSelectWindowFlexManager aiSelectWindowFlexManager, InterfaceC4424w0 interfaceC4424w0, Continuation continuation) {
        super(2, continuation);
        this.f11921f = aiSelectWindowFlexManager;
        this.f11922s = interfaceC4424w0;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new AiSelectWindowFlexManager$observeFlexMode$1(this.f11921f, this.f11922s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AiSelectWindowFlexManager$observeFlexMode$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f11920e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            AiSelectWindowFlexManager aiSelectWindowFlexManager = this.f11921f;
            InterfaceC4387j interfaceC4387jM19306a = aiSelectWindowFlexManager.f11919d.m19306a(aiSelectWindowFlexManager.f11916a);
            C23011 c23011 = new C23011(aiSelectWindowFlexManager, this.f11922s, null);
            this.f11920e = 1;
            if (AbstractC4374e1.m11842i(interfaceC4387jM19306a, c23011, this) == enumC9174a) {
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
