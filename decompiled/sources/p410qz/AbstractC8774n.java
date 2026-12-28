package p410qz;

import b50.InterfaceC1063c;
import java.io.ByteArrayOutputStream;
import p334o2.C7783n;

/* JADX INFO: renamed from: qz.n */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8774n implements InterfaceC8753g, InterfaceC1063c {
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof InterfaceC8753g) {
            return mo2505f().m18033x(((InterfaceC8753g) obj).mo2505f());
        }
        return false;
    }

    @Override // p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public abstract AbstractC8792t mo2505f();

    public byte[] getEncoded() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        AbstractC8792t abstractC8792tMo2505f = mo2505f();
        abstractC8792tMo2505f.getClass();
        abstractC8792tMo2505f.mo17940r(new C7783n(byteArrayOutputStream), true);
        return byteArrayOutputStream.toByteArray();
    }

    public String getName() {
        return toString();
    }

    public int hashCode() {
        return mo2505f().hashCode();
    }

    /* JADX INFO: renamed from: m */
    public final byte[] m18007m(String str) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        mo2505f().m18031t(byteArrayOutputStream, str);
        return byteArrayOutputStream.toByteArray();
    }
}
