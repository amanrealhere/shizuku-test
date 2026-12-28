package i00;

import b50.AbstractC1068h;
import com.samsung.android.ocr.AbstractC2834b;
import h00.InterfaceC5238g;
import h00.InterfaceC5243i0;

/* JADX INFO: renamed from: i00.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C5589d implements InterfaceC5243i0 {
    @Override // h00.InterfaceC5243i0
    /* JADX INFO: renamed from: a */
    public final void mo12714a(InterfaceC5238g interfaceC5238g) {
        AbstractC2834b.m8509z(interfaceC5238g);
        throw null;
    }

    @Override // h00.InterfaceC5243i0
    /* JADX INFO: renamed from: b */
    public final void mo12715b(InterfaceC5238g interfaceC5238g, byte[] bArr, int i11) {
        AbstractC2834b.m8509z(interfaceC5238g);
        if (!AbstractC1068h.m2669c("org.bouncycastle.ec.disable_mqv")) {
            throw null;
        }
        throw new IllegalStateException("ECMQV explicitly disabled");
    }

    @Override // h00.InterfaceC5243i0
    /* JADX INFO: renamed from: c */
    public final int mo12716c() {
        throw null;
    }
}
