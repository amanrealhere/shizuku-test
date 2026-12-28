package y10;

import b50.AbstractC1064d;
import f00.C4469b;
import f00.C4478f0;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.Provider;
import java.security.PublicKey;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.bouncycastle.jcajce.provider.asymmetric.compositesignatures.CompositeIndex;
import p410qz.C8737a1;
import p410qz.C8738b;
import p410qz.C8756h;
import p410qz.C8778o0;
import p410qz.C8783q;
import p410qz.InterfaceC8753g;
import p514vz.InterfaceC10888a;
import t10.InterfaceC9705c;

/* JADX INFO: renamed from: y10.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C12229b implements PublicKey {

    /* JADX INFO: renamed from: a */
    public final List f46407a;

    /* JADX INFO: renamed from: b */
    public final List f46408b;

    /* JADX INFO: renamed from: c */
    public final C4469b f46409c;

    public C12229b(C4469b c4469b, PublicKey[] publicKeyArr, Provider[] providerArr) {
        List listUnmodifiableList;
        this.f46409c = c4469b;
        if (publicKeyArr.length != 2) {
            throw new IllegalArgumentException("two keys required for composite private key");
        }
        ArrayList arrayList = new ArrayList(publicKeyArr.length);
        int i11 = 0;
        if (providerArr == null) {
            while (i11 < publicKeyArr.length) {
                arrayList.add(publicKeyArr[i11]);
                i11++;
            }
            listUnmodifiableList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(providerArr.length);
            while (i11 < publicKeyArr.length) {
                arrayList2.add(providerArr[i11]);
                arrayList.add(publicKeyArr[i11]);
                i11++;
            }
            listUnmodifiableList = Collections.unmodifiableList(arrayList2);
        }
        this.f46408b = listUnmodifiableList;
        this.f46407a = Collections.unmodifiableList(arrayList);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C12229b)) {
            return false;
        }
        C12229b c12229b = (C12229b) obj;
        return this.f46409c.equals(c12229b.f46409c) && this.f46407a.equals(c12229b.f46407a);
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return (String) CompositeIndex.f32857c.get(this.f46409c.f21996a);
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        C4469b c4469b = this.f46409c;
        C8783q c8783q = c4469b.f21996a;
        boolean zM18021I = c8783q.m18021I(InterfaceC10888a.f43399e);
        List list = this.f46407a;
        if (zM18021I) {
            try {
                C8778o0 c8778o0 = new C8778o0(AbstractC1064d.m2652m(C4478f0.m11895q(((PublicKey) list.get(0)).getEncoded()).f22023b.m17955E(), C4478f0.m11895q(((PublicKey) list.get(1)).getEncoded()).f22023b.m17955E()), 0);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                C8737a1 c8737a1 = new C8737a1(c4469b, c8778o0);
                c8737a1.f36616c = -1;
                c8737a1.m18031t(byteArrayOutputStream, "DER");
                return byteArrayOutputStream.toByteArray();
            } catch (IOException e2) {
                throw AbstractC1064d.m2614B(e2, "unable to encode composite public key");
            }
        }
        C8756h c8756h = new C8756h();
        for (int i11 = 0; i11 < list.size(); i11++) {
            C4478f0 c4478f0M11895q = C4478f0.m11895q(((PublicKey) list.get(i11)).getEncoded());
            InterfaceC8753g interfaceC8753g = c4478f0M11895q;
            if (!InterfaceC9705c.f40065v.m18033x(c8783q)) {
                interfaceC8753g = c4478f0M11895q.f22023b;
            }
            c8756h.m17969a(interfaceC8753g);
        }
        try {
            C8737a1 c8737a2 = new C8737a1(c8756h);
            c8737a2.f36616c = -1;
            int iMo17942v = c8737a2.mo17942v(true) + 1;
            byte[] bArr = new byte[iMo17942v];
            C8738b c8738b = new C8738b(bArr);
            c8737a2.m18031t(c8738b, "DER");
            if (c8738b.f36618b != iMo17942v) {
                throw new IllegalStateException("encoded length did not match actual encoding");
            }
            C8778o0 c8778o1 = new C8778o0(bArr);
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            C8737a1 c8737a3 = new C8737a1(c4469b, c8778o1);
            c8737a3.f36616c = -1;
            c8737a3.m18031t(byteArrayOutputStream2, "DER");
            return byteArrayOutputStream2.toByteArray();
        } catch (IOException e11) {
            throw AbstractC1064d.m2614B(e11, "unable to encode composite public key");
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    public final int hashCode() {
        return this.f46407a.hashCode() ^ this.f46409c.hashCode();
    }

    public C12229b(C8783q c8783q, PublicKey... publicKeyArr) {
        this.f46409c = new C4469b(c8783q);
        if (publicKeyArr.length == 0) {
            throw new IllegalArgumentException("at least one public key must be provided for the composite public key");
        }
        ArrayList arrayList = new ArrayList(publicKeyArr.length);
        for (PublicKey publicKey : publicKeyArr) {
            arrayList.add(publicKey);
        }
        this.f46407a = Collections.unmodifiableList(arrayList);
        this.f46408b = null;
    }
}
