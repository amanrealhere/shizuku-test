package p410qz;

import b50.AbstractC1064d;
import java.io.IOException;
import java.io.OutputStream;
import p334o2.C7783n;

/* JADX INFO: renamed from: qz.t */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8792t extends AbstractC8774n {
    /* JADX INFO: renamed from: y */
    public static AbstractC8792t m18030y(byte[] bArr) throws IOException {
        C8765k c8765k = new C8765k(bArr);
        try {
            AbstractC8792t abstractC8792tM17990e = c8765k.m17990e();
            if (c8765k.available() == 0) {
                return abstractC8792tM17990e;
            }
            throw new IOException("Extra data detected in stream");
        } catch (ClassCastException e2) {
            throw AbstractC1064d.m2620H(e2, "cannot recognise object in stream");
        }
    }

    /* JADX INFO: renamed from: A */
    public AbstractC8792t mo17944A() {
        return this;
    }

    @Override // p410qz.AbstractC8774n
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof InterfaceC8753g) && mo17939q(((InterfaceC8753g) obj).mo2505f());
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        return this;
    }

    @Override // p410qz.AbstractC8774n
    public abstract int hashCode();

    /* JADX INFO: renamed from: q */
    public abstract boolean mo17939q(AbstractC8792t abstractC8792t);

    /* JADX INFO: renamed from: r */
    public abstract void mo17940r(C7783n c7783n, boolean z9);

    /* JADX INFO: renamed from: s */
    public abstract boolean mo17941s();

    /* JADX INFO: renamed from: t */
    public final void m18031t(OutputStream outputStream, String str) {
        C7783n c8770l1;
        if (str.equals("DER")) {
            c8770l1 = new C8807y0(outputStream);
        } else {
            c8770l1 = str.equals("DL") ? new C8770l1(outputStream) : new C7783n(outputStream);
        }
        c8770l1.mo16469N(this);
    }

    /* JADX INFO: renamed from: v */
    public abstract int mo17942v(boolean z9);

    /* JADX INFO: renamed from: w */
    public final boolean m18032w(InterfaceC8753g interfaceC8753g) {
        if (this != interfaceC8753g) {
            return interfaceC8753g != null && mo17939q(interfaceC8753g.mo2505f());
        }
        return true;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m18033x(AbstractC8792t abstractC8792t) {
        return this == abstractC8792t || mo17939q(abstractC8792t);
    }

    /* JADX INFO: renamed from: z */
    public AbstractC8792t mo17943z() {
        return this;
    }
}
