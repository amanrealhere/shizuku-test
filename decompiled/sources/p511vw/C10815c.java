package p511vw;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: vw.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C10815c extends OutputStream {

    /* JADX INFO: renamed from: f */
    public static final byte[] f43122f = new byte[0];

    /* JADX INFO: renamed from: c */
    public int f43125c;

    /* JADX INFO: renamed from: e */
    public int f43127e;

    /* JADX INFO: renamed from: a */
    public final int f43123a = 128;

    /* JADX INFO: renamed from: b */
    public final ArrayList f43124b = new ArrayList();

    /* JADX INFO: renamed from: d */
    public byte[] f43126d = new byte[128];

    /* JADX INFO: renamed from: a */
    public final void m20152a(int i11) {
        this.f43124b.add(new C10846w(this.f43126d));
        int length = this.f43125c + this.f43126d.length;
        this.f43125c = length;
        this.f43126d = new byte[Math.max(this.f43123a, Math.max(i11, length >>> 1))];
        this.f43127e = 0;
    }

    /* JADX INFO: renamed from: d */
    public final void m20153d() {
        int i11 = this.f43127e;
        byte[] bArr = this.f43126d;
        int length = bArr.length;
        ArrayList arrayList = this.f43124b;
        if (i11 >= length) {
            arrayList.add(new C10846w(this.f43126d));
            this.f43126d = f43122f;
        } else if (i11 > 0) {
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArr.length, i11));
            arrayList.add(new C10846w(bArr2));
        }
        this.f43125c += this.f43127e;
        this.f43127e = 0;
    }

    /* JADX INFO: renamed from: e */
    public final synchronized AbstractC10817d m20154e() {
        AbstractC10817d abstractC10817dM20155e;
        m20153d();
        ArrayList arrayList = this.f43124b;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add((AbstractC10817d) it.next());
            }
            arrayList = arrayList2;
        }
        if (arrayList.isEmpty()) {
            abstractC10817dM20155e = AbstractC10817d.f43128a;
        } else {
            abstractC10817dM20155e = AbstractC10817d.m20155e(arrayList.size(), arrayList.iterator());
        }
        return abstractC10817dM20155e;
    }

    public final String toString() {
        int i11;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        synchronized (this) {
            i11 = this.f43125c + this.f43127e;
        }
        return String.format("<ByteString.Output@%s size=%d>", hexString, Integer.valueOf(i11));
    }

    @Override // java.io.OutputStream
    public final synchronized void write(int i11) {
        try {
            if (this.f43127e == this.f43126d.length) {
                m20152a(1);
            }
            byte[] bArr = this.f43126d;
            int i12 = this.f43127e;
            this.f43127e = i12 + 1;
            bArr[i12] = (byte) i11;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // java.io.OutputStream
    public final synchronized void write(byte[] bArr, int i11, int i12) {
        try {
            byte[] bArr2 = this.f43126d;
            int length = bArr2.length;
            int i13 = this.f43127e;
            if (i12 <= length - i13) {
                System.arraycopy(bArr, i11, bArr2, i13, i12);
                this.f43127e += i12;
            } else {
                int length2 = bArr2.length - i13;
                System.arraycopy(bArr, i11, bArr2, i13, length2);
                int i14 = i12 - length2;
                m20152a(i14);
                System.arraycopy(bArr, i11 + length2, this.f43126d, 0, i14);
                this.f43127e = i14;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
