package p233j4;

import androidx.room.C0663n0;
import java.io.IOException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function3;
import p522w9.AbstractC11267qe;
import p522w9.AbstractC11320tb;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: j4.n */
/* JADX INFO: loaded from: classes.dex */
public final class C6071n extends AbstractC9534h implements Function3 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f27073e = 1;

    /* JADX INFO: renamed from: f */
    public int f27074f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f27075s;

    public /* synthetic */ C6071n(int i11, Continuation continuation) {
        super(i11, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f27073e) {
            case 0:
                return new C6071n((C6093y) this.f27075s, (Continuation) obj3).invokeSuspend(Unit.f28134a);
            default:
                ((Boolean) obj2).getClass();
                C6071n c6071n = new C6071n(3, (Continuation) obj3);
                c6071n.f27075s = (C6040a0) obj;
                return c6071n.invokeSuspend(Unit.f28134a);
        }
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws IOException {
        switch (this.f27073e) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i11 = this.f27074f;
                if (i11 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    C6093y c6093y = (C6093y) this.f27075s;
                    this.f27074f = 1;
                    if (C6093y.m13865b(c6093y, this) == enumC9174a) {
                        return enumC9174a;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return Unit.f28134a;
            default:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f27074f;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return obj;
                }
                AbstractC11267qe.m20542b(obj);
                C6040a0 c6040a0 = (C6040a0) this.f27075s;
                this.f27074f = 1;
                if (c6040a0.f26984c.get()) {
                    throw new IllegalStateException("This scope has already been closed.");
                }
                Object objM20568a = AbstractC11320tb.m20568a(c6040a0.f26982a, new C0663n0(c6040a0, (Continuation) null, 5), this);
                return objM20568a == enumC9174a2 ? enumC9174a2 : objM20568a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6071n(C6093y c6093y, Continuation continuation) {
        super(3, continuation);
        this.f27075s = c6093y;
    }
}
