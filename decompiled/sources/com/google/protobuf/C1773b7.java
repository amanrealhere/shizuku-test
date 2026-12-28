package com.google.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.protobuf.b7 */
/* JADX INFO: loaded from: classes.dex */
public final class C1773b7 extends InputStream {

    /* JADX INFO: renamed from: H */
    public int f7450H;

    /* JADX INFO: renamed from: L */
    public long f7451L;

    /* JADX INFO: renamed from: a */
    public Iterator f7452a;

    /* JADX INFO: renamed from: b */
    public ByteBuffer f7453b;

    /* JADX INFO: renamed from: c */
    public int f7454c;

    /* JADX INFO: renamed from: d */
    public int f7455d;

    /* JADX INFO: renamed from: e */
    public int f7456e;

    /* JADX INFO: renamed from: f */
    public boolean f7457f;

    /* JADX INFO: renamed from: s */
    public byte[] f7458s;

    /* JADX INFO: renamed from: a */
    public final boolean m3936a() {
        this.f7455d++;
        Iterator it = this.f7452a;
        if (!it.hasNext()) {
            return false;
        }
        ByteBuffer byteBuffer = (ByteBuffer) it.next();
        this.f7453b = byteBuffer;
        this.f7456e = byteBuffer.position();
        if (this.f7453b.hasArray()) {
            this.f7457f = true;
            this.f7458s = this.f7453b.array();
            this.f7450H = this.f7453b.arrayOffset();
            return true;
        }
        this.f7457f = false;
        this.f7451L = AbstractC1896la.f7806c.m4234j(AbstractC1896la.f7810g, this.f7453b);
        this.f7458s = null;
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final void m3937d(int i11) {
        int i12 = this.f7456e + i11;
        this.f7456e = i12;
        if (i12 == this.f7453b.limit()) {
            m3936a();
        }
    }

    @Override // java.io.InputStream
    public final int read() {
        if (this.f7455d == this.f7454c) {
            return -1;
        }
        if (this.f7457f) {
            int i11 = this.f7458s[this.f7456e + this.f7450H] & 255;
            m3937d(1);
            return i11;
        }
        int iMo4145e = AbstractC1896la.f7806c.mo4145e(((long) this.f7456e) + this.f7451L) & 255;
        m3937d(1);
        return iMo4145e;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i11, int i12) {
        if (this.f7455d == this.f7454c) {
            return -1;
        }
        int iLimit = this.f7453b.limit();
        int i13 = this.f7456e;
        int i14 = iLimit - i13;
        if (i12 > i14) {
            i12 = i14;
        }
        if (this.f7457f) {
            System.arraycopy(this.f7458s, i13 + this.f7450H, bArr, i11, i12);
            m3937d(i12);
            return i12;
        }
        int iPosition = this.f7453b.position();
        this.f7453b.position(this.f7456e);
        this.f7453b.get(bArr, i11, i12);
        this.f7453b.position(iPosition);
        m3937d(i12);
        return i12;
    }
}
