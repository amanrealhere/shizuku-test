package p410qz;

import java.io.IOException;
import java.io.InputStream;
import p036bq.C1192c;

/* JADX INFO: renamed from: qz.m0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8772m0 extends InputStream {

    /* JADX INFO: renamed from: a */
    public final C1192c f36685a;

    /* JADX INFO: renamed from: b */
    public boolean f36686b = true;

    /* JADX INFO: renamed from: c */
    public InputStream f36687c;

    public C8772m0(C1192c c1192c) {
        this.f36685a = c1192c;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC8789s m18005a() throws IOException {
        C1192c c1192c = this.f36685a;
        int i11 = ((AbstractC8800v1) c1192c.f5076e).read();
        InterfaceC8753g interfaceC8753gM2881m = i11 < 0 ? null : c1192c.m2881m(i11);
        if (interfaceC8753gM2881m == null) {
            return null;
        }
        if (interfaceC8753gM2881m instanceof InterfaceC8789s) {
            return (InterfaceC8789s) interfaceC8753gM2881m;
        }
        throw new IOException("unknown object encountered: " + interfaceC8753gM2881m.getClass());
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        InterfaceC8789s interfaceC8789sM18005a;
        if (this.f36687c == null) {
            if (!this.f36686b || (interfaceC8789sM18005a = m18005a()) == null) {
                return -1;
            }
            this.f36686b = false;
            this.f36687c = interfaceC8789sM18005a.mo17966e();
        }
        while (true) {
            int i11 = this.f36687c.read();
            if (i11 >= 0) {
                return i11;
            }
            InterfaceC8789s interfaceC8789sM18005a2 = m18005a();
            if (interfaceC8789sM18005a2 == null) {
                this.f36687c = null;
                return -1;
            }
            this.f36687c = interfaceC8789sM18005a2.mo17966e();
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i11, int i12) throws IOException {
        InterfaceC8789s interfaceC8789sM18005a;
        int i13 = 0;
        if (this.f36687c == null) {
            if (!this.f36686b || (interfaceC8789sM18005a = m18005a()) == null) {
                return -1;
            }
            this.f36686b = false;
            this.f36687c = interfaceC8789sM18005a.mo17966e();
        }
        while (true) {
            int i14 = this.f36687c.read(bArr, i11 + i13, i12 - i13);
            if (i14 >= 0) {
                i13 += i14;
                if (i13 == i12) {
                    return i13;
                }
            } else {
                InterfaceC8789s interfaceC8789sM18005a2 = m18005a();
                if (interfaceC8789sM18005a2 == null) {
                    this.f36687c = null;
                    if (i13 < 1) {
                        return -1;
                    }
                    return i13;
                }
                this.f36687c = interfaceC8789sM18005a2.mo17966e();
            }
        }
    }
}
