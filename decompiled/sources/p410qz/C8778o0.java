package p410qz;

import com.samsung.android.sdk.cover.ScoverState;
import java.io.IOException;
import p334o2.C7783n;

/* JADX INFO: renamed from: qz.o0 */
/* JADX INFO: loaded from: classes2.dex */
public class C8778o0 extends AbstractC8741c {
    @Override // p410qz.AbstractC8741c, p410qz.AbstractC8792t
    /* JADX INFO: renamed from: A */
    public final AbstractC8792t mo17944A() {
        return this;
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: r */
    public final void mo17940r(C7783n c7783n, boolean z9) throws IOException {
        byte[] bArr = this.f36626a;
        int i11 = bArr[0] & 255;
        int length = bArr.length;
        int i12 = length - 1;
        byte b9 = bArr[i12];
        byte b11 = (byte) ((ScoverState.TYPE_NFC_SMART_COVER << i11) & b9);
        if (b9 == b11) {
            c7783n.m16465H(3, z9, bArr);
            return;
        }
        c7783n.m16468L(3, z9);
        c7783n.m16463F(length);
        c7783n.m16462E(bArr, 0, i12);
        c7783n.m16461D(b11);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: s */
    public final boolean mo17941s() {
        return false;
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: v */
    public final int mo17942v(boolean z9) {
        return C7783n.m16457t(this.f36626a.length, z9);
    }

    @Override // p410qz.AbstractC8741c, p410qz.AbstractC8792t
    /* JADX INFO: renamed from: z */
    public final AbstractC8792t mo17943z() {
        return this;
    }
}
