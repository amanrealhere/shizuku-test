package p131ey;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: ey.y */
/* JADX INFO: loaded from: classes2.dex */
public final class C4427y implements InterfaceC4387j {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f21940a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4387j f21941b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC9534h f21942c;

    /* JADX WARN: Multi-variable type inference failed */
    public C4427y(InterfaceC4387j interfaceC4387j, Function2 function2, int i11) {
        this.f21940a = i11;
        switch (i11) {
            case 1:
                this.f21941b = interfaceC4387j;
                this.f21942c = (AbstractC9534h) function2;
                break;
            default:
                this.f21941b = interfaceC4387j;
                this.f21942c = (AbstractC9534h) function2;
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [kotlin.jvm.functions.Function2, su.h] */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.functions.Function2, su.h] */
    @Override // p131ey.InterfaceC4387j
    /* JADX INFO: renamed from: c */
    public final Object mo2086c(InterfaceC4390k interfaceC4390k, Continuation continuation) {
        switch (this.f21940a) {
            case 0:
                Object objMo2086c = this.f21941b.mo2086c(new C4361a0(new Ref$BooleanRef(), interfaceC4390k, (Function2) this.f21942c), continuation);
                return objMo2086c == EnumC9174a.COROUTINE_SUSPENDED ? objMo2086c : Unit.f28134a;
            default:
                Object objMo2086c2 = this.f21941b.mo2086c(new C4373e0(interfaceC4390k, this.f21942c, 1), continuation);
                return objMo2086c2 == EnumC9174a.COROUTINE_SUSPENDED ? objMo2086c2 : Unit.f28134a;
        }
    }
}
