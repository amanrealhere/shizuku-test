package p382q0;

import androidx.compose.material3.AbstractC0296a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p040c0.C1271d;
import p040c0.InterfaceC1289m;
import p182h2.ScrollCaptureCallbackC5276c;
import p208i2.AbstractC5611h;
import p208i2.C5616m;
import p274l1.C6518c;
import p522w9.AbstractC11247pd;
import p522w9.AbstractC11267qe;
import p578y9.AbstractC12687ve;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: q0.w2 */
/* JADX INFO: loaded from: classes.dex */
public final class C8458w2 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ float f35881H;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f35882e;

    /* JADX INFO: renamed from: f */
    public int f35883f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f35884s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8458w2(ScrollCaptureCallbackC5276c scrollCaptureCallbackC5276c, Continuation continuation) {
        super(2, continuation);
        this.f35882e = 2;
        this.f35884s = scrollCaptureCallbackC5276c;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f35882e) {
            case 0:
                return new C8458w2((C8462x2) this.f35884s, this.f35881H, continuation, 0);
            case 1:
                return new C8458w2((C8462x2) this.f35884s, this.f35881H, continuation, 1);
            default:
                C8458w2 c8458w2 = new C8458w2((ScrollCaptureCallbackC5276c) this.f35884s, continuation);
                c8458w2.f35881H = ((Number) obj).floatValue();
                return c8458w2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f35882e) {
            case 0:
                return ((C8458w2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 1:
                return ((C8458w2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            default:
                return ((C8458w2) create(Float.valueOf(((Number) obj).floatValue()), (Continuation) obj2)).invokeSuspend(Unit.f28134a);
        }
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        switch (this.f35882e) {
            case 0:
                C8462x2 c8462x2 = (C8462x2) this.f35884s;
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i11 = this.f35883f;
                if (i11 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    C1271d c1271d = c8462x2.f35901j2;
                    if (c1271d != null) {
                        Float f11 = new Float(this.f35881H);
                        InterfaceC1289m interfaceC1289m = c8462x2.f35899h2 ? AbstractC0296a.f1389f : AbstractC0296a.f1390g;
                        this.f35883f = 1;
                        obj = C1271d.m3000c(c1271d, f11, interfaceC1289m, this);
                        if (obj == enumC9174a) {
                            return enumC9174a;
                        }
                    }
                    return Unit.f28134a;
                }
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                return Unit.f28134a;
            case 1:
                C8462x2 c8462x3 = (C8462x2) this.f35884s;
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f35883f;
                if (i12 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    C1271d c1271d2 = c8462x3.f35900i2;
                    if (c1271d2 != null) {
                        Float f12 = new Float(this.f35881H);
                        InterfaceC1289m interfaceC1289m2 = c8462x3.f35899h2 ? AbstractC0296a.f1389f : AbstractC0296a.f1390g;
                        this.f35883f = 1;
                        obj = C1271d.m3000c(c1271d2, f12, interfaceC1289m2, this);
                        if (obj == enumC9174a2) {
                            return enumC9174a2;
                        }
                    }
                    return Unit.f28134a;
                }
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                return Unit.f28134a;
            default:
                C5616m c5616m = ((ScrollCaptureCallbackC5276c) this.f35884s).f24498a;
                EnumC9174a enumC9174a3 = EnumC9174a.COROUTINE_SUSPENDED;
                int i13 = this.f35883f;
                if (i13 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    float f13 = this.f35881H;
                    Object obj2 = c5616m.f25625d.f25615a.get(AbstractC5611h.f25593e);
                    if (obj2 == null) {
                        obj2 = null;
                    }
                    Function2 function2 = (Function2) obj2;
                    if (function2 == null) {
                        AbstractC12687ve.m22204c("Required value was null.");
                        throw null;
                    }
                    C6518c c6518c = new C6518c(AbstractC11247pd.m20526a(0.0f, f13));
                    this.f35883f = 1;
                    obj = function2.invoke(c6518c, this);
                    if (obj == enumC9174a3) {
                        return enumC9174a3;
                    }
                } else {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return new Float(C6518c.m14523e(((C6518c) obj).f28596a));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8458w2(C8462x2 c8462x2, float f11, Continuation continuation, int i11) {
        super(2, continuation);
        this.f35882e = i11;
        this.f35884s = c8462x2;
        this.f35881H = f11;
    }
}
