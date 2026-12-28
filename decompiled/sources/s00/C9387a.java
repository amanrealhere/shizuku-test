package s00;

import java.io.FilterInputStream;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import l00.C6515z;
import p475ub.C10360u;
import x00.C11592b;

/* JADX INFO: renamed from: s00.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C9387a extends FilterInputStream {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f38693a;

    /* JADX INFO: renamed from: b */
    public final Object f38694b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9387a(FilterInputStream filterInputStream, Object obj, int i11) {
        super(filterInputStream);
        this.f38693a = i11;
        this.f38694b = obj;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        switch (this.f38693a) {
            case 2:
                ((C10360u) this.f38694b).close();
                super.close();
                break;
            default:
                super.close();
                break;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        switch (this.f38693a) {
            case 0:
                int i11 = ((FilterInputStream) this).in.read();
                if (i11 >= 0) {
                    ((C6515z) this.f38694b).mo11226d((byte) i11);
                }
                return i11;
            case 1:
                int i12 = ((FilterInputStream) this).in.read();
                if (i12 >= 0) {
                    ((C11592b) this.f38694b).mo310d((byte) i12);
                }
                return i12;
            default:
                int i13 = super.read();
                ((C10360u) this.f38694b).write(i13);
                return i13;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9387a(FilterInputStream filterInputStream, Logger logger, int i11) {
        super(filterInputStream);
        this.f38693a = 2;
        Level level = Level.CONFIG;
        this.f38694b = new C10360u(logger, i11);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i11, int i12) throws IOException {
        switch (this.f38693a) {
            case 0:
                int i13 = ((FilterInputStream) this).in.read(bArr, i11, i12);
                if (i13 > 0) {
                    ((C6515z) this.f38694b).mo11227e(i11, i13, bArr);
                }
                return i13;
            case 1:
                int i14 = ((FilterInputStream) this).in.read(bArr, i11, i12);
                if (i14 >= 0) {
                    ((C11592b) this.f38694b).mo311e(i11, i14, bArr);
                }
                return i14;
            default:
                int i15 = super.read(bArr, i11, i12);
                if (i15 > 0) {
                    ((C10360u) this.f38694b).write(bArr, i11, i15);
                }
                return i15;
        }
    }
}
