package d10;

import c10.AbstractC1333b;
import c10.C1398w1;
import c10.C1404y1;
import h00.InterfaceC5267z;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import p474u9.AbstractC10256s6;

/* JADX INFO: renamed from: d10.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C3721a implements InterfaceC5267z {

    /* JADX INFO: renamed from: a */
    public final boolean f19902a;

    public /* synthetic */ C3721a(boolean z9) {
        this.f19902a = z9;
    }

    @Override // h00.InterfaceC5267z
    /* JADX INFO: renamed from: i */
    public AbstractC1333b mo11006i(ByteArrayInputStream byteArrayInputStream) throws IOException {
        boolean z9 = this.f19902a;
        int i11 = z9 ? 32 : 56;
        byte[] bArr = new byte[i11];
        AbstractC10256s6.m19526c(byteArrayInputStream, bArr, 0, i11);
        return z9 ? new C1398w1(bArr, 0) : new C1404y1(bArr, 0);
    }
}
