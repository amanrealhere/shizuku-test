package l00;

import b50.AbstractC1064d;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: renamed from: l00.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C6508s extends ByteArrayOutputStream {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f28534a;

    /* JADX INFO: renamed from: a */
    public void m14475a(int i11, byte[] bArr) {
        System.arraycopy(((ByteArrayOutputStream) this).buf, 0, bArr, i11, size());
    }

    /* JADX INFO: renamed from: d */
    public void m14476d(C6508s c6508s) throws IOException {
        c6508s.write(((ByteArrayOutputStream) this).buf, 0, size());
    }

    @Override // java.io.ByteArrayOutputStream
    public final void reset() {
        switch (this.f28534a) {
            case 0:
                super.reset();
                AbstractC1064d.m2646g(((ByteArrayOutputStream) this).buf);
                break;
            default:
                super.reset();
                AbstractC1064d.m2646g(((ByteArrayOutputStream) this).buf);
                break;
        }
    }
}
