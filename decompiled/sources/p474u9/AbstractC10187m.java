package p474u9;

import j20.AbstractC5996a0;
import j20.AbstractC6005h;
import j20.AbstractC6013p;
import j20.InterfaceC5995a;
import java.math.BigInteger;
import java.util.Random;

/* JADX INFO: renamed from: u9.m */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10187m {
    /* JADX INFO: renamed from: a */
    public static AbstractC6013p m19465a(AbstractC6005h abstractC6005h, byte[] bArr) {
        AbstractC5996a0 abstractC5996a0Mo13744x;
        AbstractC5996a0 abstractC5996a0Mo13760j = abstractC6005h.mo13760j(BigInteger.valueOf(bArr[bArr.length - 1] & 1));
        AbstractC5996a0 abstractC5996a0Mo13760j2 = abstractC6005h.mo13760j(new BigInteger(1, bArr));
        if (!m19466b(abstractC5996a0Mo13760j2).equals(abstractC6005h.f26891b)) {
            abstractC5996a0Mo13760j2 = abstractC5996a0Mo13760j2.mo13731b();
        }
        if (abstractC5996a0Mo13760j2.mo13740t()) {
            abstractC5996a0Mo13744x = abstractC6005h.f26892c.mo13723E();
        } else {
            AbstractC5996a0 abstractC5996a0Mo13730a = abstractC5996a0Mo13760j2.mo13724F().mo13738q().mo13744x(abstractC6005h.f26892c).mo13730a(abstractC6005h.f26891b).mo13730a(abstractC5996a0Mo13760j2);
            if (!abstractC5996a0Mo13730a.mo13740t()) {
                AbstractC5996a0 abstractC5996a0Mo13760j3 = abstractC6005h.mo13760j(InterfaceC5995a.f26859x0);
                Random random = new Random();
                int iMo13736k = abstractC5996a0Mo13730a.mo13736k();
                while (true) {
                    AbstractC5996a0 abstractC5996a0Mo13760j4 = abstractC6005h.mo13760j(new BigInteger(iMo13736k, random));
                    AbstractC5996a0 abstractC5996a0Mo13730a2 = abstractC5996a0Mo13730a;
                    AbstractC5996a0 abstractC5996a0Mo13730a3 = abstractC5996a0Mo13760j3;
                    for (int i11 = 1; i11 <= iMo13736k - 1; i11++) {
                        AbstractC5996a0 abstractC5996a0Mo13724F = abstractC5996a0Mo13730a2.mo13724F();
                        abstractC5996a0Mo13730a3 = abstractC5996a0Mo13730a3.mo13724F().mo13730a(abstractC5996a0Mo13724F.mo13744x(abstractC5996a0Mo13760j4));
                        abstractC5996a0Mo13730a2 = abstractC5996a0Mo13724F.mo13730a(abstractC5996a0Mo13730a);
                    }
                    if (!abstractC5996a0Mo13730a2.mo13740t()) {
                        abstractC5996a0Mo13730a = null;
                        break;
                    }
                    if (!abstractC5996a0Mo13730a3.mo13724F().mo13730a(abstractC5996a0Mo13730a3).mo13740t()) {
                        abstractC5996a0Mo13730a = abstractC5996a0Mo13730a3;
                        break;
                    }
                }
            }
            if (abstractC5996a0Mo13730a != null) {
                if (!m19466b(abstractC5996a0Mo13730a).equals(abstractC5996a0Mo13760j)) {
                    abstractC5996a0Mo13730a = abstractC5996a0Mo13730a.mo13731b();
                }
                abstractC5996a0Mo13744x = abstractC5996a0Mo13760j2.mo13744x(abstractC5996a0Mo13730a);
            } else {
                abstractC5996a0Mo13744x = null;
            }
        }
        if (abstractC5996a0Mo13744x != null) {
            return abstractC6005h.m13770t(abstractC5996a0Mo13760j2.mo13729L(), abstractC5996a0Mo13744x.mo13729L());
        }
        throw new IllegalArgumentException("Invalid point compression");
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC5996a0 m19466b(AbstractC5996a0 abstractC5996a0) {
        AbstractC5996a0 abstractC5996a0Mo13730a = abstractC5996a0;
        for (int i11 = 1; i11 < abstractC5996a0.mo13736k(); i11++) {
            abstractC5996a0Mo13730a = abstractC5996a0Mo13730a.mo13724F().mo13730a(abstractC5996a0);
        }
        return abstractC5996a0Mo13730a;
    }
}
