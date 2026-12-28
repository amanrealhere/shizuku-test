package e20;

import d00.C3688d;
import f00.C4494n0;
import java.io.IOException;
import java.security.Principal;

/* JADX INFO: renamed from: e20.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4170a extends C4494n0 implements Principal {
    public C4170a(C3688d c3688d) {
        super(c3688d.f19789e);
    }

    @Override // p410qz.AbstractC8774n, b50.InterfaceC1063c
    public final byte[] getEncoded() {
        try {
            return m18007m("DER");
        } catch (IOException e2) {
            throw new RuntimeException(e2.toString());
        }
    }
}
