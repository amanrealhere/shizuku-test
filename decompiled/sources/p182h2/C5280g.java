package p182h2;

import kotlin.Unit;
import p382q0.C8458w2;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: h2.g */
/* JADX INFO: loaded from: classes.dex */
public final class C5280g {

    /* JADX INFO: renamed from: a */
    public final int f24509a;

    /* JADX INFO: renamed from: b */
    public final C8458w2 f24510b;

    /* JADX INFO: renamed from: c */
    public float f24511c;

    public C5280g(int i11, C8458w2 c8458w2) {
        this.f24509a = i11;
        this.f24510b = c8458w2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m12755a(float f11, AbstractC9529c abstractC9529c) {
        C5279f c5279f;
        if (abstractC9529c instanceof C5279f) {
            c5279f = (C5279f) abstractC9529c;
            int i11 = c5279f.f24505H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c5279f.f24505H = i11 - Integer.MIN_VALUE;
            } else {
                c5279f = new C5279f(this, abstractC9529c);
            }
        } else {
            c5279f = new C5279f(this, abstractC9529c);
        }
        Object objInvoke = c5279f.f24507f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c5279f.f24505H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objInvoke);
            Float f12 = new Float(f11);
            c5279f.f24506e = this;
            c5279f.f24505H = 1;
            objInvoke = this.f24510b.invoke(f12, c5279f);
            if (objInvoke == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c5279f.f24506e;
            AbstractC11267qe.m20542b(objInvoke);
        }
        this.f24511c += ((Number) objInvoke).floatValue();
        return Unit.f28134a;
    }
}
