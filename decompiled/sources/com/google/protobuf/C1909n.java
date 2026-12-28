package com.google.protobuf;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.protobuf.n */
/* JADX INFO: loaded from: classes.dex */
public final class C1909n extends OutputStream {

    /* JADX INFO: renamed from: f */
    public static final byte[] f7823f = new byte[0];

    /* JADX INFO: renamed from: c */
    public int f7826c;

    /* JADX INFO: renamed from: e */
    public int f7828e;

    /* JADX INFO: renamed from: a */
    public final int f7824a = 128;

    /* JADX INFO: renamed from: b */
    public final ArrayList f7825b = new ArrayList();

    /* JADX INFO: renamed from: d */
    public byte[] f7827d = new byte[128];

    /* JADX INFO: renamed from: a */
    public final void m4317a(int i11) {
        this.f7825b.add(new C1897m(this.f7827d));
        int length = this.f7826c + this.f7827d.length;
        this.f7826c = length;
        this.f7827d = new byte[Math.max(this.f7824a, Math.max(i11, length >>> 1))];
        this.f7828e = 0;
    }

    /* JADX INFO: renamed from: d */
    public final void m4318d() {
        int i11 = this.f7828e;
        byte[] bArr = this.f7827d;
        int length = bArr.length;
        ArrayList arrayList = this.f7825b;
        if (i11 >= length) {
            arrayList.add(new C1897m(this.f7827d));
            this.f7827d = f7823f;
        } else if (i11 > 0) {
            arrayList.add(new C1897m(Arrays.copyOf(bArr, i11)));
        }
        this.f7826c += this.f7828e;
        this.f7828e = 0;
    }

    public final String toString() {
        int i11;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        synchronized (this) {
            i11 = this.f7826c + this.f7828e;
        }
        return String.format("<ByteString.Output@%s size=%d>", hexString, Integer.valueOf(i11));
    }

    @Override // java.io.OutputStream
    public final synchronized void write(int i11) {
        try {
            if (this.f7828e == this.f7827d.length) {
                m4317a(1);
            }
            byte[] bArr = this.f7827d;
            int i12 = this.f7828e;
            this.f7828e = i12 + 1;
            bArr[i12] = (byte) i11;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // java.io.OutputStream
    public final synchronized void write(byte[] bArr, int i11, int i12) {
        try {
            byte[] bArr2 = this.f7827d;
            int length = bArr2.length;
            int i13 = this.f7828e;
            if (i12 <= length - i13) {
                System.arraycopy(bArr, i11, bArr2, i13, i12);
                this.f7828e += i12;
            } else {
                int length2 = bArr2.length - i13;
                System.arraycopy(bArr, i11, bArr2, i13, length2);
                int i14 = i12 - length2;
                m4317a(i14);
                System.arraycopy(bArr, i11 + length2, this.f7827d, 0, i14);
                this.f7828e = i14;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
