package p077ct;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import np.C7612n0;
import p106dy.C4061j;
import p461tq.AbstractC9837g1;
import p461tq.C9825c1;
import p461tq.C9828d1;
import p461tq.C9872y;
import p522w9.AbstractC11267qe;
import p593yq.C12832l;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: ct.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C3550k extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f19363e;

    /* JADX INFO: renamed from: f */
    public int f19364f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3550k(int i11, Continuation continuation, int i12) {
        super(i11, continuation);
        this.f19363e = i12;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f19363e) {
            case 0:
                return new C3550k(2, continuation, 0);
            case 1:
                C3550k c3550k = new C3550k(2, continuation, 1);
                c3550k.f19364f = ((Number) obj).intValue();
                return c3550k;
            case 2:
                return new C3550k(2, continuation, 2);
            default:
                return new C3550k(2, continuation, 3);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f19363e) {
            case 0:
                return ((C3550k) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 1:
                return ((C3550k) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 2:
                return ((C3550k) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            default:
                return ((C3550k) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
        }
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws Throwable {
        switch (this.f19363e) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i11 = this.f19364f;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return obj;
                }
                AbstractC11267qe.m20542b(obj);
                C4061j c4061j = AbstractC3556q.f19387b;
                this.f19364f = 1;
                Object objM11484C = c4061j.m11484C(this);
                return objM11484C == enumC9174a ? enumC9174a : objM11484C;
            case 1:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                AbstractC11267qe.m20542b(obj);
                return Boolean.valueOf(this.f19364f > 0);
            case 2:
                EnumC9174a enumC9174a3 = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f19364f;
                if (i12 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    this.f19364f = 1;
                    C9872y c9872y = AbstractC9837g1.f40347a;
                    obj = AbstractC9837g1.m19056a(System.currentTimeMillis(), new C9825c1(2, null), new C9828d1(3, null), this);
                    if (obj == enumC9174a3) {
                        return enumC9174a3;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                return Boolean.valueOf(!((Boolean) obj).booleanValue());
            default:
                EnumC9174a enumC9174a4 = EnumC9174a.COROUTINE_SUSPENDED;
                int i13 = this.f19364f;
                try {
                    if (i13 == 0) {
                        AbstractC11267qe.m20542b(obj);
                        C7612n0 c7612n0 = C12832l.f47481s;
                        if (c7612n0 == null) {
                            AbstractC6405j.m14283k("spacTransparencyReportRepository");
                            throw null;
                        }
                        this.f19364f = 1;
                        if (c7612n0.m16144i(this) == enumC9174a4) {
                            return enumC9174a4;
                        }
                    } else {
                        if (i13 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC11267qe.m20542b(obj);
                    }
                } catch (Exception e2) {
                    AbstractC2834b.m8480A("Initial transparency report cleanup failed: ", e2.getMessage(), "SpacRuntime", null);
                }
                return Unit.f28134a;
        }
    }
}
