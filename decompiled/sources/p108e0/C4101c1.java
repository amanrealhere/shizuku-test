package p108e0;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import p306m8.C7238b;
import p494v2.C10653n;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: e0.c1 */
/* JADX INFO: loaded from: classes.dex */
public final class C4101c1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C4104d1 f21018H;

    /* JADX INFO: renamed from: e */
    public long f21019e;

    /* JADX INFO: renamed from: f */
    public int f21020f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ long f21021s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4101c1(C4104d1 c4104d1, Continuation continuation) {
        super(2, continuation);
        this.f21018H = c4104d1;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        C4101c1 c4101c1 = new C4101c1(this.f21018H, continuation);
        c4101c1.f21021s = ((C10653n) obj).f42534a;
        return c4101c1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        long j11 = ((C10653n) obj).f42534a;
        C4101c1 c4101c1 = new C4101c1(this.f21018H, (Continuation) obj2);
        c4101c1.f21021s = j11;
        return c4101c1.invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006f  */
    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        long j11;
        long j12;
        long j13;
        long j14;
        long j15;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f21020f;
        C4104d1 c4104d1 = this.f21018H;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            j11 = this.f21021s;
            C7238b c7238b = c4104d1.f21030f;
            this.f21021s = j11;
            this.f21020f = 1;
            obj = c7238b.m15561n(j11, this);
            if (obj != enumC9174a) {
            }
            return enumC9174a;
        }
        if (i11 == 1) {
            j11 = this.f21021s;
            AbstractC11267qe.m20542b(obj);
        } else {
            if (i11 == 2) {
                j12 = this.f21019e;
                j11 = this.f21021s;
                AbstractC11267qe.m20542b(obj);
                j13 = ((C10653n) obj).f42534a;
                C7238b c7238b2 = c4104d1.f21030f;
                long jM19987d = C10653n.m19987d(j12, j13);
                this.f21021s = j11;
                this.f21019e = j13;
                this.f21020f = 3;
                obj = c7238b2.m15560m(jM19987d, j13, this);
                if (obj != enumC9174a) {
                    j14 = j11;
                    j15 = j13;
                }
                return enumC9174a;
            }
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j15 = this.f21019e;
            j14 = this.f21021s;
            AbstractC11267qe.m20542b(obj);
        }
        return new C10653n(C10653n.m19987d(j14, C10653n.m19987d(j15, ((C10653n) obj).f42534a)));
        long jM19987d2 = C10653n.m19987d(j11, ((C10653n) obj).f42534a);
        this.f21021s = j11;
        this.f21019e = jM19987d2;
        this.f21020f = 2;
        obj = c4104d1.m11546b(jM19987d2, this);
        if (obj != enumC9174a) {
            j12 = jM19987d2;
            j13 = ((C10653n) obj).f42534a;
            C7238b c7238b3 = c4104d1.f21030f;
            long jM19987d3 = C10653n.m19987d(j12, j13);
            this.f21021s = j11;
            this.f21019e = j13;
            this.f21020f = 3;
            obj = c7238b3.m15560m(jM19987d3, j13, this);
            if (obj != enumC9174a) {
                j14 = j11;
                j15 = j13;
                return new C10653n(C10653n.m19987d(j14, C10653n.m19987d(j15, ((C10653n) obj).f42534a)));
            }
        }
        return enumC9174a;
    }
}
