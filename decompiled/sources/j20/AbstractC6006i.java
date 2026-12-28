package j20;

import b50.AbstractC1064d;
import m20.C7134y;

/* JADX INFO: renamed from: j20.i */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6006i extends AbstractC5996a0 {
    @Override // j20.AbstractC5996a0
    /* JADX INFO: renamed from: I */
    public AbstractC5996a0 mo13727I(AbstractC5996a0 abstractC5996a0) {
        return mo13730a(abstractC5996a0);
    }

    /* JADX INFO: renamed from: M */
    public AbstractC5996a0 mo13771M() {
        int iMo13736k = mo13736k();
        if ((iMo13736k & 1) == 0) {
            throw new IllegalStateException("Half-trace only defined for odd m");
        }
        int i11 = (iMo13736k + 1) >>> 1;
        int iM2645f = AbstractC1064d.m2645f(i11) - 1;
        AbstractC5996a0 abstractC5996a0Mo13730a = this;
        int i12 = 1;
        while (iM2645f > 0) {
            abstractC5996a0Mo13730a = abstractC5996a0Mo13730a.mo13726H(i12 << 1).mo13730a(abstractC5996a0Mo13730a);
            iM2645f--;
            i12 = i11 >>> iM2645f;
            if ((i12 & 1) != 0) {
                abstractC5996a0Mo13730a = abstractC5996a0Mo13730a.mo13726H(2).mo13730a(this);
            }
        }
        return abstractC5996a0Mo13730a;
    }

    /* JADX INFO: renamed from: N */
    public boolean mo13772N() {
        return this instanceof C7134y;
    }

    /* JADX INFO: renamed from: O */
    public int mo13773O() {
        int iMo13736k = mo13736k();
        int iM2645f = AbstractC1064d.m2645f(iMo13736k) - 1;
        AbstractC5996a0 abstractC5996a0Mo13730a = this;
        int i11 = 1;
        while (iM2645f > 0) {
            abstractC5996a0Mo13730a = abstractC5996a0Mo13730a.mo13726H(i11).mo13730a(abstractC5996a0Mo13730a);
            iM2645f--;
            i11 = iMo13736k >>> iM2645f;
            if ((i11 & 1) != 0) {
                abstractC5996a0Mo13730a = abstractC5996a0Mo13730a.mo13724F().mo13730a(this);
            }
        }
        if (abstractC5996a0Mo13730a.mo13740t()) {
            return 0;
        }
        if (abstractC5996a0Mo13730a.mo13739s()) {
            return 1;
        }
        throw new IllegalStateException("Internal error in trace calculation");
    }
}
