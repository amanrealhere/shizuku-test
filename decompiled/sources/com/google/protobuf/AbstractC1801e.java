package com.google.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.protobuf.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1801e implements InterfaceC1870j8 {
    protected int memoizedHashCode = 0;

    @Override // com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: c */
    public final void mo3947c(OutputStream outputStream) {
        int iMo3885k = mo3885k();
        Logger logger = AbstractC1993u.f8112b;
        if (iMo3885k > 4096) {
            iMo3885k = 4096;
        }
        C1981t c1981t = new C1981t(outputStream, iMo3885k);
        mo3884f(c1981t);
        if (c1981t.f8087f > 0) {
            c1981t.m4619S();
        }
    }

    /* JADX INFO: renamed from: h */
    public abstract int mo3954h();

    @Override // com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: i */
    public final C1897m mo3949i() {
        try {
            int iMo3885k = mo3885k();
            C1897m c1897m = ByteString.f7388b;
            byte[] bArr = new byte[iMo3885k];
            Logger logger = AbstractC1993u.f8112b;
            C1969s c1969s = new C1969s(0, iMo3885k, bArr);
            mo3884f(c1969s);
            c1969s.m4647b();
            return new C1897m(bArr);
        } catch (IOException e2) {
            throw new RuntimeException(m3996l("ByteString"), e2);
        }
    }

    /* JADX INFO: renamed from: j */
    public int mo3995j(InterfaceC1835g9 interfaceC1835g9) {
        int iMo3954h = mo3954h();
        if (iMo3954h != -1) {
            return iMo3954h;
        }
        int iMo4060j = interfaceC1835g9.mo4060j(this);
        mo3956x(iMo4060j);
        return iMo4060j;
    }

    /* JADX INFO: renamed from: l */
    public final String m3996l(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    @Override // com.google.protobuf.InterfaceC1870j8
    /* JADX INFO: renamed from: p */
    public final byte[] mo3951p() {
        try {
            int iMo3885k = mo3885k();
            byte[] bArr = new byte[iMo3885k];
            Logger logger = AbstractC1993u.f8112b;
            C1969s c1969s = new C1969s(0, iMo3885k, bArr);
            mo3884f(c1969s);
            c1969s.m4647b();
            return bArr;
        } catch (IOException e2) {
            throw new RuntimeException(m3996l("byte array"), e2);
        }
    }

    /* JADX INFO: renamed from: w */
    public C2015v9 mo3955w() {
        return new C2015v9();
    }

    /* JADX INFO: renamed from: x */
    public abstract void mo3956x(int i11);
}
