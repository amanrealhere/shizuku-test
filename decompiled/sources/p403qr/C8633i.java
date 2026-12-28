package p403qr;

import io.grpc.okhttp.OkHttpChannelProvider;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.cert.Certificate;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import p430rr.C8991c4;
import p430rr.C9032i3;

/* JADX INFO: renamed from: qr.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C8633i implements InterfaceC8636j, InterfaceC8616c1, InterfaceC8662r1, InterfaceC8685z0, InterfaceC8679x0, InterfaceC8629g1 {

    /* JADX INFO: renamed from: b */
    public static final C8633i f36378b = new C8633i(0);

    /* JADX INFO: renamed from: c */
    public static final byte[] f36379c = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70};

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36380a;

    public /* synthetic */ C8633i(int i11) {
        this.f36380a = i11;
    }

    @Override // p403qr.InterfaceC8679x0
    /* JADX INFO: renamed from: a */
    public String mo17767a(Object obj) {
        return (String) obj;
    }

    @Override // p403qr.InterfaceC8685z0
    /* JADX INFO: renamed from: c */
    public byte[] mo17768c(Object obj) {
        return (byte[]) obj;
    }

    @Override // p403qr.InterfaceC8662r1
    /* JADX INFO: renamed from: d */
    public boolean mo17769d(Object obj) {
        switch (this.f36380a) {
            case 6:
                ((AbstractC8658q0) obj).getClass();
                break;
            case 7:
                ((AbstractC8667t0) obj).getClass();
                break;
            default:
                ((AbstractC8641k1) obj).getClass();
                break;
        }
        return true;
    }

    @Override // p403qr.InterfaceC8662r1
    /* JADX INFO: renamed from: e */
    public int mo17770e(Object obj) {
        switch (this.f36380a) {
            case 6:
                ((AbstractC8658q0) obj).getClass();
                return 5;
            case 7:
                ((OkHttpChannelProvider) ((AbstractC8667t0) obj)).getClass();
                try {
                    Class.forName("android.app.Application", false, OkHttpChannelProvider.class.getClassLoader());
                    return 8;
                } catch (Exception unused) {
                    return 3;
                }
            default:
                ((AbstractC8641k1) obj).getClass();
                return 5;
        }
    }

    @Override // p403qr.InterfaceC8636j
    /* JADX INFO: renamed from: f */
    public String mo17771f() {
        switch (this.f36380a) {
            case 0:
                return "identity";
            default:
                return "gzip";
        }
    }

    @Override // p403qr.InterfaceC8679x0
    /* JADX INFO: renamed from: g */
    public Object mo17772g(String str) {
        return str;
    }

    @Override // p403qr.InterfaceC8636j
    /* JADX INFO: renamed from: h */
    public InputStream mo17773h(C8991c4 c8991c4) {
        switch (this.f36380a) {
            case 0:
                return c8991c4;
            default:
                return new GZIPInputStream(c8991c4);
        }
    }

    @Override // p403qr.InterfaceC8616c1
    /* JADX INFO: renamed from: j */
    public Object mo17689j(byte[] bArr) {
        int i11;
        byte b9;
        switch (this.f36380a) {
            case 1:
                for (int i12 = 0; i12 < bArr.length; i12++) {
                    byte b11 = bArr[i12];
                    if (b11 < 32 || b11 >= 126 || (b11 == 37 && i12 + 2 < bArr.length)) {
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length);
                        int i13 = 0;
                        while (i13 < bArr.length) {
                            if (bArr[i13] == 37 && i13 + 2 < bArr.length) {
                                try {
                                    byteBufferAllocate.put((byte) Integer.parseInt(new String(bArr, i13 + 1, 2, StandardCharsets.US_ASCII), 16));
                                    i13 += 3;
                                } catch (NumberFormatException unused) {
                                    byteBufferAllocate.put(bArr[i13]);
                                    i13++;
                                }
                            }
                            byteBufferAllocate.put(bArr[i13]);
                            i13++;
                        }
                        return new String(byteBufferAllocate.array(), 0, byteBufferAllocate.position(), StandardCharsets.UTF_8);
                    }
                }
                return new String(bArr, 0);
            default:
                char c11 = 0;
                if (bArr.length == 1 && bArr[0] == 48) {
                    return C8668t1.f36449e;
                }
                int length = bArr.length;
                if (length != 1) {
                    if (length == 2 && (b9 = bArr[0]) >= 48 && b9 <= 57) {
                        i11 = (b9 - 48) * 10;
                        c11 = 1;
                    }
                    return C8668t1.f36451g.m17841h("Unknown code ".concat(new String(bArr, StandardCharsets.US_ASCII)));
                }
                i11 = 0;
                byte b12 = bArr[c11];
                if (b12 >= 48 && b12 <= 57) {
                    int i14 = (b12 - 48) + i11;
                    List list = C8668t1.f36448d;
                    if (i14 < list.size()) {
                        return (C8668t1) list.get(i14);
                    }
                }
                return C8668t1.f36451g.m17841h("Unknown code ".concat(new String(bArr, StandardCharsets.US_ASCII)));
        }
    }

    @Override // p403qr.InterfaceC8636j
    /* JADX INFO: renamed from: k */
    public OutputStream mo17774k(C9032i3 c9032i3) {
        switch (this.f36380a) {
            case 0:
                return c9032i3;
            default:
                return new GZIPOutputStream(c9032i3);
        }
    }

    @Override // p403qr.InterfaceC8685z0
    /* JADX INFO: renamed from: n */
    public Object mo17775n(byte[] bArr) {
        return bArr;
    }

    public String toString() {
        switch (this.f36380a) {
            case 5:
                return "service config is unused";
            default:
                return super.toString();
        }
    }

    public C8633i(SSLSession sSLSession) {
        this.f36380a = 4;
        sSLSession.getCipherSuite();
        Certificate[] localCertificates = sSLSession.getLocalCertificates();
        if (localCertificates != null) {
            Certificate certificate = localCertificates[0];
        }
        try {
            Certificate[] peerCertificates = sSLSession.getPeerCertificates();
            if (peerCertificates != null) {
                Certificate certificate2 = peerCertificates[0];
            }
        } catch (SSLPeerUnverifiedException e2) {
            C8619d0.f36344d.log(Level.FINE, "Peer cert not available for peerHost=" + sSLSession.getPeerHost(), (Throwable) e2);
        }
    }

    @Override // p403qr.InterfaceC8616c1
    /* JADX INFO: renamed from: a */
    public byte[] mo17688a(Object obj) {
        switch (this.f36380a) {
            case 1:
                byte[] bytes = ((String) obj).getBytes(StandardCharsets.UTF_8);
                int i11 = 0;
                while (i11 < bytes.length) {
                    byte b9 = bytes[i11];
                    if (b9 < 32 || b9 >= 126 || b9 == 37) {
                        byte[] bArr = new byte[((bytes.length - i11) * 3) + i11];
                        if (i11 != 0) {
                            System.arraycopy(bytes, 0, bArr, 0, i11);
                        }
                        int i12 = i11;
                        while (i11 < bytes.length) {
                            byte b11 = bytes[i11];
                            if (b11 < 32 || b11 >= 126 || b11 == 37) {
                                bArr[i12] = 37;
                                byte[] bArr2 = f36379c;
                                bArr[i12 + 1] = bArr2[(b11 >> 4) & 15];
                                bArr[i12 + 2] = bArr2[b11 & 15];
                                i12 += 3;
                            } else {
                                bArr[i12] = b11;
                                i12++;
                            }
                            i11++;
                        }
                        return Arrays.copyOf(bArr, i12);
                    }
                    i11++;
                }
                return bytes;
            default:
                return EnumC8665s1.m17830a(((C8668t1) obj).f36460a);
        }
    }
}
