package p410qz;

import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import p474u9.AbstractC10256s6;
import p545x9.AbstractC11793l7;

/* JADX INFO: renamed from: qz.q1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8785q1 extends AbstractC8800v1 {

    /* JADX INFO: renamed from: e */
    public static final byte[] f36709e = new byte[0];

    /* JADX INFO: renamed from: c */
    public final long f36710c;

    /* JADX INFO: renamed from: d */
    public long f36711d;

    public C8785q1(InputStream inputStream, long j11, int i11) {
        super(inputStream, i11);
        if (j11 <= 0) {
            if (j11 < 0) {
                throw new IllegalArgumentException("negative lengths not allowed");
            }
            m18045a();
        }
        this.f36710c = j11;
        this.f36711d = j11;
    }

    /* JADX INFO: renamed from: d */
    public final int m18024d() {
        long j11 = this.f36711d;
        if (j11 <= 2147483647L) {
            return (int) j11;
        }
        throw new IllegalStateException("definite-length too large for int: " + this.f36711d);
    }

    /* JADX INFO: renamed from: e */
    public final void m18025e(byte[] bArr) {
        long j11 = this.f36711d;
        if (j11 == 0) {
            return;
        }
        AbstractC11793l7.m21098a(j11, this.f36738b);
        long j12 = this.f36711d;
        if (j12 > bArr.length) {
            throw new IllegalArgumentException("buffer length insufficient for data");
        }
        long jM19526c = j12 - ((long) AbstractC10256s6.m19526c(this.f36737a, bArr, 0, (int) j12));
        this.f36711d = jM19526c;
        if (jM19526c == 0) {
            m18045a();
            return;
        }
        throw new EOFException("DEF length " + this.f36710c + " object truncated by " + this.f36711d);
    }

    /* JADX INFO: renamed from: h */
    public final byte[] m18026h() {
        long j11 = this.f36711d;
        if (j11 == 0) {
            return f36709e;
        }
        AbstractC11793l7.m21098a(j11, this.f36738b);
        int i11 = (int) this.f36711d;
        if (i11 < 0) {
            throw new IllegalArgumentException("len cannot be negative");
        }
        byte[] bArr = new byte[Math.min(i11, SpenSettingSelectionInfo.FIND_TYPE_WEB)];
        int i12 = 0;
        while (i12 < i11) {
            if (i12 == bArr.length) {
                byte[] bArr2 = new byte[(int) Math.min(i11, ((long) bArr.length) * 8)];
                System.arraycopy(bArr, 0, bArr2, 0, i12);
                bArr = bArr2;
            }
            int i13 = read(bArr, i12, bArr.length - i12);
            if (i13 < 0) {
                throw new EOFException("premature end of stream");
            }
            i12 += i13;
        }
        return bArr;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (this.f36711d == 0) {
            return -1;
        }
        int i11 = this.f36737a.read();
        if (i11 >= 0) {
            long j11 = this.f36711d - 1;
            this.f36711d = j11;
            if (j11 == 0) {
                m18045a();
            }
            return i11;
        }
        throw new EOFException("DEF length " + this.f36710c + " object truncated by " + this.f36711d);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i11, int i12) throws IOException {
        long j11 = this.f36711d;
        if (j11 == 0) {
            return -1;
        }
        int i13 = this.f36737a.read(bArr, i11, (int) Math.min(i12, j11));
        if (i13 >= 0) {
            long j12 = this.f36711d - ((long) i13);
            this.f36711d = j12;
            if (j12 == 0) {
                m18045a();
            }
            return i13;
        }
        throw new EOFException("DEF length " + this.f36710c + " object truncated by " + this.f36711d);
    }
}
