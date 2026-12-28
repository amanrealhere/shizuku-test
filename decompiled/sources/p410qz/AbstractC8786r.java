package p410qz;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import c10.C1383r1;
import c50.AbstractC1559c;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: renamed from: qz.r */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8786r extends AbstractC8792t implements InterfaceC8789s {

    /* JADX INFO: renamed from: b */
    public static final C8735a f36712b = new C8735a(14, AbstractC8786r.class);

    /* JADX INFO: renamed from: c */
    public static final byte[] f36713c = new byte[0];

    /* JADX INFO: renamed from: a */
    public final byte[] f36714a;

    public AbstractC8786r(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("'string' cannot be null");
        }
        this.f36714a = bArr;
    }

    /* JADX INFO: renamed from: B */
    public static AbstractC8786r m18027B(Object obj) {
        if (obj == null || (obj instanceof AbstractC8786r)) {
            return (AbstractC8786r) obj;
        }
        if (obj instanceof InterfaceC8753g) {
            AbstractC8792t abstractC8792tMo2505f = ((InterfaceC8753g) obj).mo2505f();
            if (abstractC8792tMo2505f instanceof AbstractC8786r) {
                return (AbstractC8786r) abstractC8792tMo2505f;
            }
        } else if (obj instanceof byte[]) {
            try {
                return (AbstractC8786r) f36712b.m2702L0((byte[]) obj);
            } catch (IOException e2) {
                throw AbstractC1064d.m2613A(e2, "failed to construct OCTET STRING from byte[]");
            }
        }
        throw new IllegalArgumentException("illegal object in getInstance: ".concat(obj.getClass().getName()));
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: A */
    public AbstractC8792t mo17944A() {
        return new C8805x0(this.f36714a);
    }

    @Override // p410qz.InterfaceC8789s
    /* JADX INFO: renamed from: e */
    public final InputStream mo17966e() {
        return new ByteArrayInputStream(this.f36714a);
    }

    @Override // p410qz.AbstractC8792t, p410qz.AbstractC8774n
    public final int hashCode() {
        return AbstractC1064d.m2664y(this.f36714a);
    }

    @Override // p410qz.InterfaceC8788r1
    /* JADX INFO: renamed from: l */
    public final AbstractC8792t mo17959l() {
        return this;
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: q */
    public final boolean mo17939q(AbstractC8792t abstractC8792t) {
        if (abstractC8792t instanceof AbstractC8786r) {
            return Arrays.equals(this.f36714a, ((AbstractC8786r) abstractC8792t).f36714a);
        }
        return false;
    }

    public final String toString() {
        C1383r1 c1383r1 = AbstractC1559c.f6369a;
        byte[] bArr = this.f36714a;
        return "#".concat(AbstractC1071k.m2673a(AbstractC1559c.m3439d(0, bArr.length, bArr)));
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: z */
    public AbstractC8792t mo17943z() {
        return new C8805x0(this.f36714a);
    }
}
