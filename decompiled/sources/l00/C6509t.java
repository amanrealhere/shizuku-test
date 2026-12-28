package l00;

import h00.InterfaceC5263v;
import java.io.IOException;

/* JADX INFO: renamed from: l00.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C6509t implements InterfaceC5263v {

    /* JADX INFO: renamed from: a */
    public final C6508s f28535a = new C6508s(0);

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: b */
    public final String mo11224b() {
        return "NULL";
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: c */
    public final int mo11225c(int i11, byte[] bArr) {
        C6508s c6508s = this.f28535a;
        int size = c6508s.size();
        c6508s.m14475a(i11, bArr);
        reset();
        return size;
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: d */
    public final void mo11226d(byte b9) throws IOException {
        this.f28535a.write(b9);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: e */
    public final void mo11227e(int i11, int i12, byte[] bArr) throws IOException {
        this.f28535a.write(bArr, i11, i12);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: i */
    public final int mo11228i() {
        return this.f28535a.size();
    }

    @Override // h00.InterfaceC5263v
    public final void reset() {
        this.f28535a.reset();
    }
}
