package p361oz;

import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import kz.AbstractC6466a;

/* JADX INFO: renamed from: oz.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C8073d extends OutputStream {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f34137f = 0;

    /* JADX INFO: renamed from: a */
    public final ArrayList f34138a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public int f34139b;

    /* JADX INFO: renamed from: c */
    public int f34140c;

    /* JADX INFO: renamed from: d */
    public byte[] f34141d;

    /* JADX INFO: renamed from: e */
    public int f34142e;

    public C8073d() {
        m17160a(SpenSettingSelectionInfo.FIND_TYPE_PAINTING);
    }

    /* JADX INFO: renamed from: a */
    public final void m17160a(int i11) {
        int i12 = this.f34139b;
        ArrayList arrayList = this.f34138a;
        if (i12 < arrayList.size() - 1) {
            this.f34140c += this.f34141d.length;
            int i13 = this.f34139b + 1;
            this.f34139b = i13;
            this.f34141d = (byte[]) arrayList.get(i13);
            return;
        }
        byte[] bArr = this.f34141d;
        if (bArr == null) {
            this.f34140c = 0;
        } else {
            i11 = Math.max(bArr.length << 1, i11 - this.f34140c);
            this.f34140c += this.f34141d.length;
        }
        this.f34139b++;
        byte[] bArr2 = AbstractC6466a.f28271a;
        byte[] bArr3 = new byte[i11];
        this.f34141d = bArr3;
        arrayList.add(bArr3);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    /* JADX INFO: renamed from: d */
    public final byte[] m17161d() {
        int i11 = this.f34142e;
        if (i11 == 0) {
            return AbstractC6466a.f28271a;
        }
        byte[] bArr = AbstractC6466a.f28271a;
        byte[] bArr2 = new byte[i11];
        int i12 = 0;
        for (byte[] bArr3 : this.f34138a) {
            int iMin = Math.min(bArr3.length, i11);
            System.arraycopy(bArr3, 0, bArr2, i12, iMin);
            i12 += iMin;
            i11 -= iMin;
            if (i11 == 0) {
                break;
            }
        }
        return bArr2;
    }

    public final String toString() {
        return new String(m17161d(), Charset.defaultCharset());
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i11, int i12) {
        int i13;
        if (i11 < 0 || i11 > bArr.length || i12 < 0 || (i13 = i11 + i12) > bArr.length || i13 < 0) {
            throw new IndexOutOfBoundsException(String.format("offset=%,d, length=%,d", Integer.valueOf(i11), Integer.valueOf(i12)));
        }
        if (i12 == 0) {
            return;
        }
        int i14 = this.f34142e;
        int i15 = i14 + i12;
        int i16 = i14 - this.f34140c;
        while (i12 > 0) {
            int iMin = Math.min(i12, this.f34141d.length - i16);
            System.arraycopy(bArr, i13 - i12, this.f34141d, i16, iMin);
            i12 -= iMin;
            if (i12 > 0) {
                m17160a(i15);
                i16 = 0;
            }
        }
        this.f34142e = i15;
    }

    @Override // java.io.OutputStream
    public final void write(int i11) {
        int i12 = this.f34142e;
        int i13 = i12 - this.f34140c;
        if (i13 == this.f34141d.length) {
            m17160a(i12 + 1);
            i13 = 0;
        }
        this.f34141d[i13] = (byte) i11;
        this.f34142e++;
    }
}
