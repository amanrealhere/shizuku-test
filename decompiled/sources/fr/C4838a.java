package fr;

import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import com.sec.spac.shaded.google.protobuf.AbstractC3426a;
import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import com.sec.spac.shaded.google.protobuf.C3482o;
import com.sec.spac.shaded.google.protobuf.C3486p;
import com.sec.spac.shaded.google.protobuf.C3512w;
import com.sec.spac.shaded.google.protobuf.InterfaceC3456h1;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import p403qr.InterfaceC8637j0;
import p403qr.InterfaceC8669u;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: fr.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4838a extends InputStream implements InterfaceC8669u, InterfaceC8637j0 {

    /* JADX INFO: renamed from: a */
    public AbstractC3426a f23191a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC3456h1 f23192b;

    /* JADX INFO: renamed from: c */
    public ByteArrayInputStream f23193c;

    public C4838a(AbstractC3426a abstractC3426a, InterfaceC3456h1 interfaceC3456h1) {
        this.f23191a = abstractC3426a;
        this.f23192b = interfaceC3456h1;
    }

    @Override // p403qr.InterfaceC8669u
    /* JADX INFO: renamed from: a */
    public final int mo12324a(OutputStream outputStream) throws IOException {
        AbstractC3426a abstractC3426a = this.f23191a;
        if (abstractC3426a != null) {
            int iMo10432b = ((AbstractC3455h0) abstractC3426a).mo10432b(null);
            AbstractC3426a abstractC3426a2 = this.f23191a;
            abstractC3426a2.getClass();
            int iMo10432b2 = ((AbstractC3455h0) abstractC3426a2).mo10432b(null);
            if (iMo10432b2 > 4096) {
                iMo10432b2 = 4096;
            }
            C3486p c3486p = new C3486p(outputStream, iMo10432b2);
            abstractC3426a2.mo10434d(c3486p);
            if (c3486p.f19261d > 0) {
                c3486p.m10712H();
            }
            this.f23191a = null;
            return iMo10432b;
        }
        ByteArrayInputStream byteArrayInputStream = this.f23193c;
        if (byteArrayInputStream == null) {
            return 0;
        }
        C3512w c3512w = AbstractC4840c.f23198a;
        AbstractC12580pf.m22112i(outputStream, "outputStream cannot be null!");
        byte[] bArr = new byte[SpenSettingSelectionInfo.FIND_TYPE_PAINTING];
        long j11 = 0;
        while (true) {
            int i11 = byteArrayInputStream.read(bArr);
            if (i11 == -1) {
                int i12 = (int) j11;
                this.f23193c = null;
                return i12;
            }
            outputStream.write(bArr, 0, i11);
            j11 += (long) i11;
        }
    }

    @Override // java.io.InputStream
    public final int available() {
        AbstractC3426a abstractC3426a = this.f23191a;
        if (abstractC3426a != null) {
            return ((AbstractC3455h0) abstractC3426a).mo10432b(null);
        }
        ByteArrayInputStream byteArrayInputStream = this.f23193c;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.available();
        }
        return 0;
    }

    @Override // java.io.InputStream
    public final int read() {
        if (this.f23191a != null) {
            this.f23193c = new ByteArrayInputStream(this.f23191a.m10433c());
            this.f23191a = null;
        }
        ByteArrayInputStream byteArrayInputStream = this.f23193c;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.read();
        }
        return -1;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i11, int i12) {
        AbstractC3426a abstractC3426a = this.f23191a;
        if (abstractC3426a != null) {
            int iMo10432b = ((AbstractC3455h0) abstractC3426a).mo10432b(null);
            if (iMo10432b == 0) {
                this.f23191a = null;
                this.f23193c = null;
                return -1;
            }
            if (i12 >= iMo10432b) {
                C3482o c3482o = new C3482o(i11, iMo10432b, bArr);
                this.f23191a.mo10434d(c3482o);
                c3482o.m10723a();
                this.f23191a = null;
                this.f23193c = null;
                return iMo10432b;
            }
            this.f23193c = new ByteArrayInputStream(this.f23191a.m10433c());
            this.f23191a = null;
        }
        ByteArrayInputStream byteArrayInputStream = this.f23193c;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.read(bArr, i11, i12);
        }
        return -1;
    }
}
