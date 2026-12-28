package c10;

import b50.AbstractC1064d;
import h00.InterfaceC5238g;

/* JADX INFO: renamed from: c10.d1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1341d1 implements InterfaceC5238g {

    /* JADX INFO: renamed from: a */
    public final InterfaceC5238g f5511a;

    /* JADX INFO: renamed from: b */
    public final byte[] f5512b;

    public C1341d1(InterfaceC5238g interfaceC5238g, byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("'context' cannot be null");
        }
        this.f5511a = interfaceC5238g;
        this.f5512b = AbstractC1064d.m2647h(bArr);
    }
}
