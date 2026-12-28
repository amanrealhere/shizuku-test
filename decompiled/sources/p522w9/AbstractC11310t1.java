package p522w9;

import androidx.lifecycle.C0548l0;
import io.ktor.utils.p222io.C5743c0;
import kotlin.coroutines.Continuation;
import p021ay.AbstractC0899k0;
import p021ay.C0932v0;
import p199hs.C5461f;
import p199hs.C5469n;
import p474u9.AbstractC10235q5;
import rs.AbstractC9152d;
import rs.AbstractC9153e;
import rs.AbstractC9154f;
import rs.C9155g;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: w9.t1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11310t1 {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m20565a(AbstractC9154f abstractC9154f, C5743c0 c5743c0, AbstractC9529c abstractC9529c) {
        C5469n c5469n;
        if (abstractC9529c instanceof C5469n) {
            c5469n = (C5469n) abstractC9529c;
            int i11 = c5469n.f25205H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c5469n.f25205H = i11 - Integer.MIN_VALUE;
            } else {
                c5469n = new C5469n(abstractC9529c);
            }
        } else {
            c5469n = new C5469n(abstractC9529c);
        }
        Object obj = c5469n.f25208s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c5469n.f25205H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            if (!(abstractC9154f instanceof AbstractC9152d)) {
                if (abstractC9154f instanceof AbstractC9153e) {
                    C5743c0 c5743c0M20545a = AbstractC11282ra.m20545a();
                    AbstractC10235q5.m19494a(((AbstractC9153e) abstractC9154f).mo2903e(), c5743c0, c5743c0M20545a);
                    return new C5461f(abstractC9154f, c5743c0M20545a);
                }
                if (!(abstractC9154f instanceof C9155g)) {
                    AbstractC11355va.m20601a(c5743c0);
                    return abstractC9154f;
                }
                C5743c0 c5743c0M20545a2 = AbstractC11282ra.m20545a();
                AbstractC10235q5.m19494a(AbstractC11373wa.m20616d(C0932v0.f3988a, AbstractC0899k0.f3948a, new C0548l0((C9155g) abstractC9154f, (Continuation) null, 22), 2).f26206b, c5743c0, c5743c0M20545a2);
                return new C5461f(abstractC9154f, c5743c0M20545a2);
            }
            AbstractC9152d abstractC9152d = (AbstractC9152d) abstractC9154f;
            byte[] bArrMo12335e = abstractC9152d.mo12335e();
            c5469n.f25206e = abstractC9152d;
            c5469n.f25207f = c5743c0;
            c5469n.f25205H = 1;
            if (AbstractC11355va.m20602b(c5743c0, bArrMo12335e, c5469n) == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c5743c0 = c5469n.f25207f;
            abstractC9154f = c5469n.f25206e;
            AbstractC11267qe.m20542b(obj);
        }
        AbstractC11355va.m20601a(c5743c0);
        return abstractC9154f;
    }
}
