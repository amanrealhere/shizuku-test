package com.samsung.android.app.smartcapture.solution.solutionadapter.text;

import ca.AbstractC1611i;
import ca.C1612j;
import ca.C1615m;
import ca.ExecutorC1614l;
import ca.InterfaceC1604b;
import ca.InterfaceC1606d;
import ca.InterfaceC1607e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p021ay.C0904m;
import p522w9.AbstractC11267qe;
import p525wd.C11445e;
import p545x9.AbstractC11698d8;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m14256d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lwd/e;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lwd/e;"}, m14257k = 3, m14258mv = {2, 2, 0})
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.solutionadapter.text.MlkitTextExtractor$analyze$1$1$1", m18691f = "MlkitTextExtractor.kt", m18692l = {74}, m18693m = "invokeSuspend", m18694v = 1)
final class MlkitTextExtractor$analyze$1$1$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f17600e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ MlkitTextExtractor f17601f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C1615m f17602s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MlkitTextExtractor$analyze$1$1$1(MlkitTextExtractor mlkitTextExtractor, C1615m c1615m, Continuation continuation) {
        super(2, continuation);
        this.f17601f = mlkitTextExtractor;
        this.f17602s = c1615m;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new MlkitTextExtractor$analyze$1$1$1(this.f17601f, this.f17602s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MlkitTextExtractor$analyze$1$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f17600e;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            return obj;
        }
        AbstractC11267qe.m20542b(obj);
        this.f17600e = 1;
        final C0904m c0904m = new C0904m(1, AbstractC11698d8.m20977b(this));
        c0904m.m2459p();
        final Function1 function1 = new Function1() { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.text.MlkitTextExtractor$await$2$1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                c0904m.resumeWith((C11445e) obj2);
                return Unit.f28134a;
            }
        };
        InterfaceC1607e interfaceC1607e = new InterfaceC1607e() { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.text.MlkitTextExtractor$sam$com_google_android_gms_tasks_OnSuccessListener$0
            @Override // ca.InterfaceC1607e
            public final /* synthetic */ void onSuccess(Object obj2) {
                function1.invoke(obj2);
            }
        };
        ExecutorC1614l executorC1614l = AbstractC1611i.f6536a;
        C1615m c1615m = this.f17602s;
        c1615m.m3457b(executorC1614l, interfaceC1607e);
        c1615m.m3456a(executorC1614l, new InterfaceC1606d() { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.text.MlkitTextExtractor$await$2$2
            @Override // ca.InterfaceC1606d
            /* JADX INFO: renamed from: p */
            public final void mo2961p(Exception exc) {
                c0904m.resumeWith(AbstractC11267qe.m20541a(exc));
            }
        });
        c1615m.f6546b.m13933m(new C1612j(executorC1614l, new InterfaceC1604b() { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.text.MlkitTextExtractor$await$2$3
            @Override // ca.InterfaceC1604b
            /* JADX INFO: renamed from: n */
            public final void mo3453n() {
                c0904m.mo2443w(null);
            }
        }));
        c1615m.m3467l();
        Object objM2458o = c0904m.m2458o();
        return objM2458o == enumC9174a ? enumC9174a : objM2458o;
    }
}
