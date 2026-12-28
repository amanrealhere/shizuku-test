package p410qz;

import java.io.IOException;
import java.io.InputStream;
import p036bq.C1192c;

/* JADX INFO: renamed from: qz.l0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8769l0 extends InputStream {

    /* JADX INFO: renamed from: a */
    public final C1192c f36679a;

    /* JADX INFO: renamed from: b */
    public boolean f36680b = true;

    /* JADX INFO: renamed from: c */
    public int f36681c = 0;

    /* JADX INFO: renamed from: d */
    public InterfaceC8744d f36682d;

    /* JADX INFO: renamed from: e */
    public InputStream f36683e;

    public C8769l0(C1192c c1192c) {
        this.f36679a = c1192c;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC8744d m18004a() throws IOException {
        C1192c c1192c = this.f36679a;
        int i11 = ((AbstractC8800v1) c1192c.f5076e).read();
        InterfaceC8753g interfaceC8753gM2881m = i11 < 0 ? null : c1192c.m2881m(i11);
        if (interfaceC8753gM2881m == null) {
            return null;
        }
        if (interfaceC8753gM2881m instanceof InterfaceC8744d) {
            if (this.f36681c == 0) {
                return (InterfaceC8744d) interfaceC8753gM2881m;
            }
            throw new IOException("only the last nested bitstring can have padding");
        }
        throw new IOException("unknown object encountered: " + interfaceC8753gM2881m.getClass());
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (this.f36683e == null) {
            if (this.f36680b) {
                InterfaceC8744d interfaceC8744dM18004a = m18004a();
                this.f36682d = interfaceC8744dM18004a;
                if (interfaceC8744dM18004a != null) {
                    this.f36680b = false;
                    this.f36683e = interfaceC8744dM18004a.mo17957j();
                }
            }
            return -1;
        }
        while (true) {
            int i11 = this.f36683e.read();
            if (i11 >= 0) {
                return i11;
            }
            this.f36681c = this.f36682d.mo17958k();
            InterfaceC8744d interfaceC8744dM18004a2 = m18004a();
            this.f36682d = interfaceC8744dM18004a2;
            if (interfaceC8744dM18004a2 == null) {
                this.f36683e = null;
                return -1;
            }
            this.f36683e = interfaceC8744dM18004a2.mo17957j();
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i11, int i12) throws IOException {
        int i13 = 0;
        if (this.f36683e == null) {
            if (!this.f36680b) {
                return -1;
            }
            InterfaceC8744d interfaceC8744dM18004a = m18004a();
            this.f36682d = interfaceC8744dM18004a;
            if (interfaceC8744dM18004a == null) {
                return -1;
            }
            this.f36680b = false;
            this.f36683e = interfaceC8744dM18004a.mo17957j();
        }
        while (true) {
            int i14 = this.f36683e.read(bArr, i11 + i13, i12 - i13);
            if (i14 >= 0) {
                i13 += i14;
                if (i13 == i12) {
                    return i13;
                }
            } else {
                this.f36681c = this.f36682d.mo17958k();
                InterfaceC8744d interfaceC8744dM18004a2 = m18004a();
                this.f36682d = interfaceC8744dM18004a2;
                if (interfaceC8744dM18004a2 == null) {
                    this.f36683e = null;
                    if (i13 < 1) {
                        return -1;
                    }
                    return i13;
                }
                this.f36683e = interfaceC8744dM18004a2.mo17957j();
            }
        }
    }
}
