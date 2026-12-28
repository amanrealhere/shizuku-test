package org.bouncycastle.jcajce.provider.keystore.util;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import d20.InterfaceC3822b;
import h00.InterfaceC5263v;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.KeyStoreSpi;
import java.security.NoSuchProviderException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.Arrays;
import java.util.Date;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Map;
import org.bouncycastle.jcajce.provider.util.DigestFactory;
import p474u9.AbstractC10256s6;

/* JADX INFO: loaded from: classes2.dex */
public class JKSKeyStoreSpi extends KeyStoreSpi {

    /* JADX INFO: renamed from: a */
    public final Hashtable f33536a = new Hashtable();

    /* JADX INFO: renamed from: b */
    public final InterfaceC3822b f33537b;

    public static final class BCJKSTrustedCertEntry {

        /* JADX INFO: renamed from: a */
        public final Date f33538a;

        /* JADX INFO: renamed from: b */
        public final Certificate f33539b;

        public BCJKSTrustedCertEntry(Date date, Certificate certificate) {
            this.f33538a = date;
            this.f33539b = certificate;
        }
    }

    public static final class ErasableByteStream extends ByteArrayInputStream {
        /* JADX INFO: renamed from: a */
        public final void m16878a() {
            Arrays.fill(((ByteArrayInputStream) this).buf, (byte) 0);
        }
    }

    public JKSKeyStoreSpi(InterfaceC3822b interfaceC3822b) {
        this.f33537b = interfaceC3822b;
    }

    @Override // java.security.KeyStoreSpi
    public final Enumeration engineAliases() {
        Enumeration enumerationKeys;
        synchronized (this.f33536a) {
            enumerationKeys = this.f33536a.keys();
        }
        return enumerationKeys;
    }

    @Override // java.security.KeyStoreSpi
    public final boolean engineContainsAlias(String str) {
        boolean zContainsKey;
        if (str == null) {
            throw new NullPointerException("alias value is null");
        }
        synchronized (this.f33536a) {
            zContainsKey = this.f33536a.containsKey(str);
        }
        return zContainsKey;
    }

    @Override // java.security.KeyStoreSpi
    public final void engineDeleteEntry(String str) throws KeyStoreException {
        throw new KeyStoreException("BC JKS store is read-only and only supports certificate entries");
    }

    @Override // java.security.KeyStoreSpi
    public final Certificate engineGetCertificate(String str) {
        synchronized (this.f33536a) {
            try {
                BCJKSTrustedCertEntry bCJKSTrustedCertEntry = (BCJKSTrustedCertEntry) this.f33536a.get(str);
                if (bCJKSTrustedCertEntry == null) {
                    return null;
                }
                return bCJKSTrustedCertEntry.f33539b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.security.KeyStoreSpi
    public final String engineGetCertificateAlias(Certificate certificate) {
        synchronized (this.f33536a) {
            try {
                for (Map.Entry entry : this.f33536a.entrySet()) {
                    if (((BCJKSTrustedCertEntry) entry.getValue()).f33539b.equals(certificate)) {
                        return (String) entry.getKey();
                    }
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.security.KeyStoreSpi
    public final Certificate[] engineGetCertificateChain(String str) {
        return null;
    }

    @Override // java.security.KeyStoreSpi
    public final Date engineGetCreationDate(String str) {
        synchronized (this.f33536a) {
            try {
                BCJKSTrustedCertEntry bCJKSTrustedCertEntry = (BCJKSTrustedCertEntry) this.f33536a.get(str);
                if (bCJKSTrustedCertEntry == null) {
                    return null;
                }
                return bCJKSTrustedCertEntry.f33538a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.security.KeyStoreSpi
    public final Key engineGetKey(String str, char[] cArr) {
        return null;
    }

    @Override // java.security.KeyStoreSpi
    public final boolean engineIsCertificateEntry(String str) {
        boolean zContainsKey;
        synchronized (this.f33536a) {
            zContainsKey = this.f33536a.containsKey(str);
        }
        return zContainsKey;
    }

    @Override // java.security.KeyStoreSpi
    public final boolean engineIsKeyEntry(String str) {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0121 A[Catch: all -> 0x0094, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0094, blocks: (B:19:0x0075, B:24:0x008e, B:38:0x00be, B:40:0x00c5, B:43:0x00cd, B:45:0x00dc, B:47:0x00e6, B:48:0x00ed, B:50:0x00f1, B:56:0x0105, B:55:0x0101, B:53:0x00f7, B:54:0x0100, B:57:0x0109, B:60:0x0121, B:65:0x013b, B:66:0x013e, B:67:0x013f, B:68:0x0146, B:69:0x0147, B:70:0x014e, B:27:0x0097, B:28:0x009e, B:29:0x009f, B:31:0x00a5, B:36:0x00b5, B:34:0x00ab, B:35:0x00b4, B:71:0x014f, B:78:0x015c, B:79:0x0163, B:58:0x0117, B:62:0x0132, B:63:0x0139), top: B:86:0x0075, outer: #2, inners: #0, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0132 A[SYNTHETIC] */
    @Override // java.security.KeyStoreSpi
    public final void engineLoad(InputStream inputStream, char[] cArr) throws IOException {
        ErasableByteStream erasableByteStream;
        CertificateFactory certificateFactoryMo11176v;
        Hashtable hashtable;
        ErasableByteStream erasableByteStream2;
        Certificate certificateGenerateCertificate;
        CertificateFactory certificateFactoryMo11176v2;
        if (inputStream == null) {
            return;
        }
        InterfaceC5263v interfaceC5263vM16928a = DigestFactory.m16928a("SHA-1");
        byte[] bArrM19524a = AbstractC10256s6.m19524a(inputStream);
        if (cArr != null) {
            for (int i11 = 0; i11 < cArr.length; i11++) {
                interfaceC5263vM16928a.mo11226d((byte) (cArr[i11] >> '\b'));
                interfaceC5263vM16928a.mo11226d((byte) cArr[i11]);
            }
            interfaceC5263vM16928a.mo11227e(0, 16, AbstractC1071k.m2676d("Mighty Aphrodite"));
            interfaceC5263vM16928a.mo11227e(0, bArrM19524a.length - interfaceC5263vM16928a.mo11228i(), bArrM19524a);
            int iMo11228i = interfaceC5263vM16928a.mo11228i();
            byte[] bArr = new byte[iMo11228i];
            interfaceC5263vM16928a.mo11225c(0, bArr);
            byte[] bArr2 = new byte[iMo11228i];
            System.arraycopy(bArrM19524a, bArrM19524a.length - iMo11228i, bArr2, 0, iMo11228i);
            if (!AbstractC1064d.m2657r(bArr, bArr2)) {
                Arrays.fill(bArrM19524a, (byte) 0);
                throw new IOException("password incorrect or store tampered with");
            }
            erasableByteStream = new ErasableByteStream(bArrM19524a, 0, bArrM19524a.length - iMo11228i);
        } else {
            erasableByteStream = new ErasableByteStream(bArrM19524a, 0, bArrM19524a.length - interfaceC5263vM16928a.mo11228i());
        }
        synchronized (this.f33536a) {
            try {
                DataInputStream dataInputStream = new DataInputStream(erasableByteStream);
                int i12 = dataInputStream.readInt();
                int i13 = dataInputStream.readInt();
                if (i12 == -17957139) {
                    CertificateFactory certificateFactory = null;
                    int i14 = 2;
                    if (i13 == 1) {
                        InterfaceC3822b interfaceC3822b = this.f33537b;
                        if (interfaceC3822b != null) {
                            try {
                                certificateFactoryMo11176v = interfaceC3822b.mo11176v("X.509");
                            } catch (NoSuchProviderException e2) {
                                throw new CertificateException(e2.toString());
                            }
                        } else {
                            certificateFactoryMo11176v = CertificateFactory.getInstance("X.509");
                        }
                        CertificateFactory certificateFactory2 = certificateFactoryMo11176v;
                        hashtable = null;
                        certificateFactory = certificateFactory2;
                    } else {
                        if (i13 != 2) {
                            throw new IllegalStateException("unable to discern store version");
                        }
                        hashtable = new Hashtable();
                    }
                    int i15 = dataInputStream.readInt();
                    int i16 = 0;
                    while (i16 < i15) {
                        int i17 = dataInputStream.readInt();
                        if (i17 == 1) {
                            throw new IOException("BC JKS store is read-only and only supports certificate entries");
                        }
                        if (i17 != i14) {
                            throw new IllegalStateException("unable to discern entry type");
                        }
                        String utf = dataInputStream.readUTF();
                        Date date = new Date(dataInputStream.readLong());
                        if (i13 == i14) {
                            String utf2 = dataInputStream.readUTF();
                            if (hashtable.containsKey(utf2)) {
                                certificateFactory = (CertificateFactory) hashtable.get(utf2);
                            } else {
                                InterfaceC3822b interfaceC3822b2 = this.f33537b;
                                if (interfaceC3822b2 != null) {
                                    try {
                                        certificateFactoryMo11176v2 = interfaceC3822b2.mo11176v(utf2);
                                    } catch (NoSuchProviderException e11) {
                                        throw new CertificateException(e11.toString());
                                    }
                                } else {
                                    certificateFactoryMo11176v2 = CertificateFactory.getInstance(utf2);
                                }
                                hashtable.put(utf2, certificateFactoryMo11176v2);
                                certificateFactory = certificateFactoryMo11176v2;
                            }
                            int i18 = dataInputStream.readInt();
                            byte[] bArr3 = new byte[i18];
                            dataInputStream.readFully(bArr3);
                            erasableByteStream2 = new ErasableByteStream(bArr3, 0, i18);
                            try {
                                certificateGenerateCertificate = certificateFactory.generateCertificate(erasableByteStream2);
                                if (erasableByteStream2.available() == 0) {
                                    throw new IOException("password incorrect or store tampered with");
                                }
                                erasableByteStream2.m16878a();
                                this.f33536a.put(utf, new BCJKSTrustedCertEntry(date, certificateGenerateCertificate));
                                i16++;
                                i14 = 2;
                            } catch (Throwable th2) {
                                erasableByteStream2.m16878a();
                                throw th2;
                            }
                        } else {
                            int i19 = dataInputStream.readInt();
                            byte[] bArr4 = new byte[i19];
                            dataInputStream.readFully(bArr4);
                            erasableByteStream2 = new ErasableByteStream(bArr4, 0, i19);
                            certificateGenerateCertificate = certificateFactory.generateCertificate(erasableByteStream2);
                            if (erasableByteStream2.available() == 0) {
                                throw new IOException("password incorrect or store tampered with");
                            }
                            erasableByteStream2.m16878a();
                            this.f33536a.put(utf, new BCJKSTrustedCertEntry(date, certificateGenerateCertificate));
                            i16++;
                            i14 = 2;
                        }
                        throw th;
                    }
                }
                if (erasableByteStream.available() != 0) {
                    throw new IOException("password incorrect or store tampered with");
                }
                erasableByteStream.m16878a();
            } catch (Throwable th3) {
                erasableByteStream.m16878a();
                throw th3;
            }
        }
    }

    @Override // java.security.KeyStoreSpi
    public final boolean engineProbe(InputStream inputStream) throws IOException {
        DataInputStream dataInputStream = inputStream instanceof DataInputStream ? (DataInputStream) inputStream : new DataInputStream(inputStream);
        int i11 = dataInputStream.readInt();
        int i12 = dataInputStream.readInt();
        if (i11 == -17957139) {
            return i12 == 1 || i12 == 2;
        }
        return false;
    }

    @Override // java.security.KeyStoreSpi
    public final void engineSetCertificateEntry(String str, Certificate certificate) throws KeyStoreException {
        throw new KeyStoreException("BC JKS store is read-only and only supports certificate entries");
    }

    @Override // java.security.KeyStoreSpi
    public final void engineSetKeyEntry(String str, Key key, char[] cArr, Certificate[] certificateArr) throws KeyStoreException {
        throw new KeyStoreException("BC JKS store is read-only and only supports certificate entries");
    }

    @Override // java.security.KeyStoreSpi
    public final int engineSize() {
        return this.f33536a.size();
    }

    @Override // java.security.KeyStoreSpi
    public final void engineStore(OutputStream outputStream, char[] cArr) throws IOException {
        throw new IOException("BC JKS store is read-only and only supports certificate entries");
    }

    @Override // java.security.KeyStoreSpi
    public final void engineSetKeyEntry(String str, byte[] bArr, Certificate[] certificateArr) throws KeyStoreException {
        throw new KeyStoreException("BC JKS store is read-only and only supports certificate entries");
    }

    @Override // java.security.KeyStoreSpi
    public final void engineLoad(KeyStore.LoadStoreParameter loadStoreParameter) {
        if (loadStoreParameter != null) {
            throw new IllegalArgumentException("no support for 'param' of type ".concat(loadStoreParameter.getClass().getName()));
        }
    }
}
