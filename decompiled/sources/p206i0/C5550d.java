package p206i0;

import kotlin.Unit;
import p135f1.InterfaceC4517j;
import p405qu.C8704h;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11698d8;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: i0.d */
/* JADX INFO: loaded from: classes.dex */
public final class C5550d implements InterfaceC4517j {

    /* JADX INFO: renamed from: a */
    public boolean f25440a;

    /* JADX INFO: renamed from: b */
    public C8704h f25441b;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: f */
    public final Object m13091f(AbstractC9529c abstractC9529c) {
        C5548c c5548c;
        C8704h c8704h;
        if (abstractC9529c instanceof C5548c) {
            c5548c = (C5548c) abstractC9529c;
            int i11 = c5548c.f25434H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c5548c.f25434H = i11 - Integer.MIN_VALUE;
            } else {
                c5548c = new C5548c(this, abstractC9529c);
            }
        } else {
            c5548c = new C5548c(this, abstractC9529c);
        }
        Object obj = c5548c.f25436f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c5548c.f25434H;
        Unit unit = Unit.f28134a;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            if (!this.f25440a) {
                C8704h c8704h2 = this.f25441b;
                c5548c.f25435e = c8704h2;
                c5548c.f25434H = 1;
                C8704h c8704h3 = new C8704h(AbstractC11698d8.m20977b(c5548c));
                this.f25441b = c8704h3;
                if (c8704h3.m17859b() == enumC9174a) {
                    return enumC9174a;
                }
                c8704h = c8704h2;
            }
            return unit;
        }
        if (i12 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c8704h = c5548c.f25435e;
        AbstractC11267qe.m20542b(obj);
        if (c8704h != null) {
            c8704h.resumeWith(unit);
        }
        return unit;
    }
}
