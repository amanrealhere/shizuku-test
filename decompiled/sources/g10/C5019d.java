package g10;

import c10.C1331a0;
import c10.C1334b0;
import c10.C1337c0;
import c10.C1405z;
import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: g10.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C5019d extends ByteArrayOutputStream {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f23656a;

    public /* synthetic */ C5019d(byte b9, int i11) {
        this.f23656a = i11;
    }

    /* JADX INFO: renamed from: a */
    public void m12441a() {
        Arrays.fill(((ByteArrayOutputStream) this).buf, (byte) 0);
    }

    /* JADX INFO: renamed from: d */
    public synchronized byte[] m12442d(C1405z c1405z) {
        byte[] bArr;
        bArr = new byte[64];
        c1405z.m3065b(0, ((ByteArrayOutputStream) this).count, null, ((ByteArrayOutputStream) this).buf, bArr);
        reset();
        return bArr;
    }

    /* JADX INFO: renamed from: e */
    public synchronized byte[] m12443e(C1405z c1405z, byte[] bArr) {
        byte[] bArr2;
        bArr2 = new byte[64];
        c1405z.m3065b(1, ((ByteArrayOutputStream) this).count, bArr, ((ByteArrayOutputStream) this).buf, bArr2);
        reset();
        return bArr2;
    }

    /* JADX INFO: renamed from: h */
    public synchronized byte[] m12444h(C1334b0 c1334b0, byte[] bArr) {
        byte[] bArr2;
        bArr2 = new byte[114];
        c1334b0.m3045b(0, ((ByteArrayOutputStream) this).count, bArr, ((ByteArrayOutputStream) this).buf, bArr2);
        reset();
        return bArr2;
    }

    /* JADX INFO: renamed from: j */
    public byte[] m12445j() {
        switch (this.f23656a) {
            case 3:
                byte[] buf = ((ByteArrayOutputStream) this).buf;
                AbstractC6405j.m14277e(buf, "buf");
                return buf;
            case 4:
                return ((ByteArrayOutputStream) this).buf;
            case 5:
                return ((ByteArrayOutputStream) this).buf;
            case 6:
                return ((ByteArrayOutputStream) this).buf;
            default:
                return ((ByteArrayOutputStream) this).buf;
        }
    }

    /* JADX INFO: renamed from: l */
    public synchronized boolean m12446l(C1331a0 c1331a0, byte[] bArr) {
        if (64 != bArr.length) {
            reset();
            return false;
        }
        boolean zM3043a = c1331a0.m3043a(0, ((ByteArrayOutputStream) this).count, null, ((ByteArrayOutputStream) this).buf, bArr);
        reset();
        return zM3043a;
    }

    /* JADX INFO: renamed from: r */
    public synchronized boolean m12447r(C1331a0 c1331a0, byte[] bArr, byte[] bArr2) {
        if (64 != bArr2.length) {
            reset();
            return false;
        }
        boolean zM3043a = c1331a0.m3043a(1, ((ByteArrayOutputStream) this).count, bArr, ((ByteArrayOutputStream) this).buf, bArr2);
        reset();
        return zM3043a;
    }

    @Override // java.io.ByteArrayOutputStream
    public synchronized void reset() {
        switch (this.f23656a) {
            case 0:
                synchronized (this) {
                    Arrays.fill(((ByteArrayOutputStream) this).buf, 0, ((ByteArrayOutputStream) this).count, (byte) 0);
                    ((ByteArrayOutputStream) this).count = 0;
                }
                return;
            case 1:
                synchronized (this) {
                    Arrays.fill(((ByteArrayOutputStream) this).buf, 0, ((ByteArrayOutputStream) this).count, (byte) 0);
                    ((ByteArrayOutputStream) this).count = 0;
                }
                return;
            case 2:
                synchronized (this) {
                    Arrays.fill(((ByteArrayOutputStream) this).buf, 0, ((ByteArrayOutputStream) this).count, (byte) 0);
                    ((ByteArrayOutputStream) this).count = 0;
                }
                return;
            default:
                super.reset();
                return;
        }
    }

    /* JADX INFO: renamed from: s */
    public synchronized boolean m12448s(C1337c0 c1337c0, byte[] bArr, byte[] bArr2) {
        if (114 != bArr2.length) {
            reset();
            return false;
        }
        boolean zM3047a = c1337c0.m3047a(0, ((ByteArrayOutputStream) this).count, bArr, ((ByteArrayOutputStream) this).buf, bArr2);
        reset();
        return zM3047a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5019d(int i11) {
        super(i11);
        this.f23656a = 3;
    }
}
