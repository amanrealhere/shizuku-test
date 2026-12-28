package org.bouncycastle.jcajce.provider.keystore.p354bc;

import a20.C0070a;
import a20.C0071b;
import a20.C0072c;
import b50.AbstractC1064d;
import b50.AbstractC1068h;
import c10.C1388t0;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import d20.C3821a;
import d50.C3934a;
import f00.C4478f0;
import h00.AbstractC5233d0;
import h00.AbstractC5254o;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.security.Key;
import java.security.KeyStoreException;
import java.security.KeyStoreSpi;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Enumeration;
import java.util.Hashtable;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import l00.C6515z;
import org.bouncycastle.jcajce.provider.util.SecurityExceptions;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import p257k3.AbstractC6317a;
import p474u9.AbstractC10256s6;
import p599yz.C12918q;
import q00.AbstractC8471a;
import q00.C8485o;
import s00.C9387a;
import x00.C11592b;

/* JADX INFO: loaded from: classes2.dex */
public class BcKeyStoreSpi extends KeyStoreSpi {

    /* JADX INFO: renamed from: c */
    public final int f33463c;

    /* JADX INFO: renamed from: a */
    public final Hashtable f33461a = new Hashtable();

    /* JADX INFO: renamed from: b */
    public final SecureRandom f33462b = AbstractC5254o.m12722b();

    /* JADX INFO: renamed from: d */
    public final C3821a f33464d = new C3821a();

    public static class BCKeyStoreException extends KeyStoreException {

        /* JADX INFO: renamed from: a */
        public final Exception f33465a;

        public BCKeyStoreException(Exception exc, String str) {
            super(str);
            this.f33465a = exc;
        }

        @Override // java.lang.Throwable
        public final Throwable getCause() {
            return this.f33465a;
        }
    }

    public static class BouncyCastleStore extends BcKeyStoreSpi {
        public BouncyCastleStore() {
            super(1);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.p354bc.BcKeyStoreSpi, java.security.KeyStoreSpi
        public final void engineLoad(InputStream inputStream, char[] cArr) throws IOException {
            Hashtable hashtable = this.f33461a;
            hashtable.clear();
            if (inputStream == null) {
                return;
            }
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            int i11 = dataInputStream.readInt();
            if (i11 != 2 && i11 != 0 && i11 != 1) {
                throw new IOException("Wrong version of key store.");
            }
            int i12 = dataInputStream.readInt();
            if (i12 != 20) {
                throw new IOException("Key store corrupted.");
            }
            byte[] bArr = new byte[i12];
            dataInputStream.readFully(bArr);
            int i13 = dataInputStream.readInt();
            if (i13 < 0 || i13 > 65536) {
                throw new IOException("Key store corrupted.");
            }
            C0070a c0070a = new C0070a(dataInputStream, m16831f(i11 == 0 ? "OldPBEWithSHAAndTwofish-CBC" : "PBEWithSHAAndTwofish-CBC", 2, cArr, bArr, i13));
            C6515z c6515z = new C6515z();
            m16830e(new C9387a(c0070a, c6515z, 0));
            byte[] bArr2 = new byte[20];
            c6515z.mo11225c(0, bArr2);
            byte[] bArr3 = new byte[20];
            AbstractC10256s6.m19526c(c0070a, bArr3, 0, 20);
            if (AbstractC1064d.m2657r(bArr2, bArr3)) {
                return;
            }
            hashtable.clear();
            throw new IOException("KeyStore integrity check failed.");
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.p354bc.BcKeyStoreSpi, java.security.KeyStoreSpi
        public final void engineStore(OutputStream outputStream, char[] cArr) throws IOException {
            DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
            byte[] bArr = new byte[20];
            SecureRandom secureRandom = this.f33462b;
            int iNextInt = (secureRandom.nextInt() & 1023) + SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
            secureRandom.nextBytes(bArr);
            dataOutputStream.writeInt(this.f33463c);
            dataOutputStream.writeInt(20);
            dataOutputStream.write(bArr);
            dataOutputStream.writeInt(iNextInt);
            C0071b c0071b = new C0071b(dataOutputStream, m16831f("PBEWithSHAAndTwofish-CBC", 1, cArr, bArr, iNextInt));
            C0072c c0072c = new C0072c(new C6515z(), 4, false);
            m16832h(new C3934a(c0071b, c0072c));
            C6515z c6515z = (C6515z) c0072c.f160b;
            c6515z.getClass();
            byte[] bArr2 = new byte[20];
            c6515z.mo11225c(0, bArr2);
            c0071b.write(bArr2);
            c0071b.close();
        }
    }

    public static class Std extends BcKeyStoreSpi {
        public Std() {
            super(2);
        }
    }

    public static class Version1 extends BcKeyStoreSpi {
        public Version1() {
            super(1);
            if (!AbstractC1068h.m2669c("org.bouncycastle.bks.enable_v1")) {
                throw new IllegalStateException("BKS-V1 not enabled");
            }
        }
    }

    public BcKeyStoreSpi(int i11) {
        this.f33463c = i11;
    }

    /* JADX INFO: renamed from: c */
    public static void m16824c(Certificate certificate, DataOutputStream dataOutputStream) throws IOException {
        try {
            byte[] encoded = certificate.getEncoded();
            dataOutputStream.writeUTF(certificate.getType());
            dataOutputStream.writeInt(encoded.length);
            dataOutputStream.write(encoded);
        } catch (CertificateEncodingException e2) {
            throw AbstractC1064d.m2620H(e2, e2.toString());
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m16825d(Key key, DataOutputStream dataOutputStream) throws IOException {
        int i11;
        byte[] encoded = key.getEncoded();
        if (encoded == null) {
            throw new IOException("unable to store encoding of protected key");
        }
        if (key instanceof PrivateKey) {
            i11 = 0;
        } else {
            i11 = key instanceof PublicKey ? 1 : 2;
        }
        dataOutputStream.write(i11);
        dataOutputStream.writeUTF(key.getFormat());
        dataOutputStream.writeUTF(key.getAlgorithm());
        dataOutputStream.writeInt(encoded.length);
        dataOutputStream.write(encoded);
    }

    /* JADX INFO: renamed from: g */
    public static byte[] m16826g(DataInputStream dataInputStream) throws IOException {
        int i11 = dataInputStream.readInt();
        if (i11 < 0) {
            throw new IOException(AbstractC8471a.m17545f(i11, "Illegal block length: "));
        }
        if (i11 <= 2097152) {
            byte[] bArr = new byte[i11];
            dataInputStream.readFully(bArr);
            return bArr;
        }
        byte[] bArr2 = new byte[2097152];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (i11 > 0) {
            int iMin = Math.min(i11, 2097152);
            dataInputStream.readFully(bArr2, 0, iMin);
            byteArrayOutputStream.write(bArr2, 0, iMin);
            i11 -= iMin;
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX INFO: renamed from: i */
    public static void m16827i(int i11) throws IOException {
        if (i11 < 0) {
            throw new IOException("BKS KeyStore: invalid iteration count");
        }
        int iM2667a = AbstractC1068h.m2667a(SpenSettingSelectionInfo.FIND_TYPE_MATH, "org.bouncycastle.bks.max_it_count");
        if (i11 > iM2667a) {
            throw new IOException(AbstractC6317a.m14163g(i11, iM2667a, "BKS KeyStore: iteration count (", ") greater than "));
        }
    }

    /* JADX INFO: renamed from: a */
    public final Certificate m16828a(DataInputStream dataInputStream) throws IOException {
        try {
            return CertificateFactory.getInstance(dataInputStream.readUTF(), (Provider) this.f33464d.f21320b).generateCertificate(new ByteArrayInputStream(m16826g(dataInputStream)));
        } catch (NoSuchProviderException e2) {
            throw AbstractC1064d.m2620H(e2, e2.toString());
        } catch (CertificateException e11) {
            throw AbstractC1064d.m2620H(e11, e11.toString());
        }
    }

    /* JADX INFO: renamed from: b */
    public final Key m16829b(DataInputStream dataInputStream) throws IOException {
        KeySpec pKCS8EncodedKeySpec;
        int i11 = dataInputStream.read();
        String utf = dataInputStream.readUTF();
        String utf2 = dataInputStream.readUTF();
        byte[] bArrM16826g = m16826g(dataInputStream);
        if (utf.equals("PKCS#8") || utf.equals("PKCS8")) {
            pKCS8EncodedKeySpec = new PKCS8EncodedKeySpec(bArrM16826g);
        } else {
            if (!utf.equals("X.509") && !utf.equals("X509")) {
                if (utf.equals("RAW")) {
                    return new SecretKeySpec(bArrM16826g, utf2);
                }
                throw new IOException(AbstractC2834b.m8493j("Key format ", utf, " not recognised!"));
            }
            pKCS8EncodedKeySpec = new X509EncodedKeySpec(bArrM16826g);
        }
        try {
            if (i11 == 0) {
                return BouncyCastleProvider.m16934n(C12918q.m22409q(bArrM16826g));
            }
            if (i11 == 1) {
                return BouncyCastleProvider.m16935o(C4478f0.m11895q(bArrM16826g));
            }
            if (i11 == 2) {
                return SecretKeyFactory.getInstance(utf2, (Provider) this.f33464d.f21320b).generateSecret(pKCS8EncodedKeySpec);
            }
            throw new IOException("Key type " + i11 + " not recognised!");
        } catch (Exception e2) {
            throw AbstractC1064d.m2620H(e2, "Exception creating key: " + e2.toString());
        }
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [byte[], java.io.Serializable] */
    /* JADX INFO: renamed from: e */
    public final void m16830e(FilterInputStream filterInputStream) throws IOException {
        Certificate[] certificateArr;
        BcKeyStoreSpi bcKeyStoreSpi;
        DataInputStream dataInputStream = new DataInputStream(filterInputStream);
        int i11 = dataInputStream.read();
        while (i11 > 0) {
            String utf = dataInputStream.readUTF();
            Date date = new Date(dataInputStream.readLong());
            int i12 = dataInputStream.readInt();
            if (i12 < 0) {
                throw new IOException(AbstractC8471a.m17545f(i12, "Illegal certificate chain length: "));
            }
            if (i12 != 0) {
                ArrayList arrayList = new ArrayList();
                for (int i13 = 0; i13 != i12; i13++) {
                    arrayList.add(this.m16828a(dataInputStream));
                }
                certificateArr = (Certificate[]) arrayList.toArray(new Certificate[arrayList.size()]);
            } else {
                certificateArr = null;
            }
            Certificate[] certificateArr2 = certificateArr;
            Hashtable hashtable = this.f33461a;
            if (i11 == 1) {
                bcKeyStoreSpi = this;
                hashtable.put(utf, bcKeyStoreSpi.new StoreEntry(utf, date, bcKeyStoreSpi.m16828a(dataInputStream)));
            } else if (i11 == 2) {
                bcKeyStoreSpi = this;
                hashtable.put(utf, bcKeyStoreSpi.new StoreEntry(utf, date, 2, bcKeyStoreSpi.m16829b(dataInputStream), certificateArr2));
            } else {
                if (i11 != 3 && i11 != 4) {
                    throw new IOException("Unknown object type in store.");
                }
                bcKeyStoreSpi = this;
                hashtable.put(utf, bcKeyStoreSpi.new StoreEntry(utf, date, i11, m16826g(dataInputStream), certificateArr2));
            }
            i11 = dataInputStream.read();
            this = bcKeyStoreSpi;
        }
    }

    @Override // java.security.KeyStoreSpi
    public final Enumeration engineAliases() {
        return this.f33461a.keys();
    }

    @Override // java.security.KeyStoreSpi
    public final boolean engineContainsAlias(String str) {
        return this.f33461a.get(str) != null;
    }

    @Override // java.security.KeyStoreSpi
    public final void engineDeleteEntry(String str) {
        Hashtable hashtable = this.f33461a;
        if (hashtable.get(str) == null) {
            return;
        }
        hashtable.remove(str);
    }

    @Override // java.security.KeyStoreSpi
    public final Certificate engineGetCertificate(String str) {
        StoreEntry storeEntry = (StoreEntry) this.f33461a.get(str);
        if (storeEntry == null) {
            return null;
        }
        if (storeEntry.f33466a == 1) {
            return (Certificate) storeEntry.f33468c;
        }
        Certificate[] certificateArr = storeEntry.f33469d;
        if (certificateArr != null) {
            return certificateArr[0];
        }
        return null;
    }

    @Override // java.security.KeyStoreSpi
    public final String engineGetCertificateAlias(Certificate certificate) {
        Enumeration enumerationElements = this.f33461a.elements();
        while (enumerationElements.hasMoreElements()) {
            StoreEntry storeEntry = (StoreEntry) enumerationElements.nextElement();
            Object obj = storeEntry.f33468c;
            String str = storeEntry.f33467b;
            if (!(obj instanceof Certificate)) {
                Certificate[] certificateArr = storeEntry.f33469d;
                if (certificateArr != null && certificateArr[0].equals(certificate)) {
                    return str;
                }
            } else if (((Certificate) obj).equals(certificate)) {
                return str;
            }
        }
        return null;
    }

    @Override // java.security.KeyStoreSpi
    public final Certificate[] engineGetCertificateChain(String str) {
        StoreEntry storeEntry = (StoreEntry) this.f33461a.get(str);
        if (storeEntry != null) {
            return storeEntry.f33469d;
        }
        return null;
    }

    @Override // java.security.KeyStoreSpi
    public final Date engineGetCreationDate(String str) {
        StoreEntry storeEntry = (StoreEntry) this.f33461a.get(str);
        if (storeEntry != null) {
            return storeEntry.f33470e;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0020  */
    /* JADX WARN: Code duplicated, block: B:15:0x0023  */
    /* JADX WARN: Code duplicated, block: B:33:0x0105  */
    @Override // java.security.KeyStoreSpi
    public final Key engineGetKey(String str, char[] cArr) throws UnrecoverableKeyException {
        Object objM16829b;
        Key keyM16829b;
        StoreEntry storeEntry = (StoreEntry) this.f33461a.get(str);
        if (storeEntry == null) {
            return null;
        }
        BcKeyStoreSpi bcKeyStoreSpi = BcKeyStoreSpi.this;
        int i11 = storeEntry.f33466a;
        if (i11 == 1) {
            return null;
        }
        if (cArr == null || cArr.length == 0) {
            objM16829b = storeEntry.f33468c;
            if (!(objM16829b instanceof Key)) {
                if (i11 == 4) {
                    throw new RuntimeException("forget something!");
                }
                DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream((byte[]) storeEntry.f33468c));
                try {
                    byte[] bArrM16826g = m16826g(dataInputStream);
                    int i12 = dataInputStream.readInt();
                    m16827i(i12);
                    try {
                        objM16829b = bcKeyStoreSpi.m16829b(new DataInputStream(new C0070a(dataInputStream, bcKeyStoreSpi.m16831f("PBEWithSHAAnd3-KeyTripleDES-CBC", 2, cArr, bArrM16826g, i12))));
                    } catch (Exception unused) {
                        DataInputStream dataInputStream2 = new DataInputStream(new ByteArrayInputStream((byte[]) storeEntry.f33468c));
                        byte[] bArrM16826g2 = m16826g(dataInputStream2);
                        int i13 = dataInputStream2.readInt();
                        m16827i(i13);
                        try {
                            keyM16829b = bcKeyStoreSpi.m16829b(new DataInputStream(new C0070a(dataInputStream2, bcKeyStoreSpi.m16831f("BrokenPBEWithSHAAnd3-KeyTripleDES-CBC", 2, cArr, bArrM16826g2, i13))));
                        } catch (Exception unused2) {
                            DataInputStream dataInputStream3 = new DataInputStream(new ByteArrayInputStream((byte[]) storeEntry.f33468c));
                            bArrM16826g2 = m16826g(dataInputStream3);
                            i13 = dataInputStream3.readInt();
                            m16827i(i13);
                            keyM16829b = bcKeyStoreSpi.m16829b(new DataInputStream(new C0070a(dataInputStream3, bcKeyStoreSpi.m16831f("OldPBEWithSHAAnd3-KeyTripleDES-CBC", 2, cArr, bArrM16826g2, i13))));
                        }
                        if (keyM16829b == null) {
                            throw new UnrecoverableKeyException("no match");
                        }
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                        dataOutputStream.writeInt(bArrM16826g2.length);
                        dataOutputStream.write(bArrM16826g2);
                        dataOutputStream.writeInt(i13);
                        DataOutputStream dataOutputStream2 = new DataOutputStream(new C0071b(dataOutputStream, bcKeyStoreSpi.m16831f("PBEWithSHAAnd3-KeyTripleDES-CBC", 1, cArr, bArrM16826g2, i13)));
                        m16825d(keyM16829b, dataOutputStream2);
                        dataOutputStream2.close();
                        storeEntry.f33468c = byteArrayOutputStream.toByteArray();
                        objM16829b = keyM16829b;
                    }
                } catch (Exception e2) {
                    throw SecurityExceptions.m16931b(e2, "no match: " + e2);
                }
            }
        } else {
            if (i11 == 4) {
                throw new RuntimeException("forget something!");
            }
            DataInputStream dataInputStream4 = new DataInputStream(new ByteArrayInputStream((byte[]) storeEntry.f33468c));
            byte[] bArrM16826g3 = m16826g(dataInputStream4);
            int i14 = dataInputStream4.readInt();
            m16827i(i14);
            objM16829b = bcKeyStoreSpi.m16829b(new DataInputStream(new C0070a(dataInputStream4, bcKeyStoreSpi.m16831f("PBEWithSHAAnd3-KeyTripleDES-CBC", 2, cArr, bArrM16826g3, i14))));
        }
        return (Key) objM16829b;
    }

    @Override // java.security.KeyStoreSpi
    public final boolean engineIsCertificateEntry(String str) {
        StoreEntry storeEntry = (StoreEntry) this.f33461a.get(str);
        return storeEntry != null && storeEntry.f33466a == 1;
    }

    @Override // java.security.KeyStoreSpi
    public final boolean engineIsKeyEntry(String str) {
        StoreEntry storeEntry = (StoreEntry) this.f33461a.get(str);
        return (storeEntry == null || storeEntry.f33466a == 1) ? false : true;
    }

    @Override // java.security.KeyStoreSpi
    public void engineLoad(InputStream inputStream, char[] cArr) throws IOException {
        Hashtable hashtable = this.f33461a;
        hashtable.clear();
        if (inputStream == null) {
            return;
        }
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        int i11 = dataInputStream.readInt();
        if (i11 != 2) {
            if (i11 != 0 && i11 != 1) {
                throw new IOException("Wrong version of key store.");
            }
            if (!AbstractC1068h.m2669c("org.bouncycastle.bks.enable_v1")) {
                throw new IOException("BKS version 1 keystore not supported (set org.bouncycastle.bks.enable_v1 to read legacy stores)");
            }
        }
        int i12 = dataInputStream.readInt();
        if (i12 <= 0 || i12 > 2097152) {
            throw new IOException("Invalid salt detected");
        }
        byte[] bArr = new byte[i12];
        dataInputStream.readFully(bArr);
        int i13 = dataInputStream.readInt();
        m16827i(i13);
        C11592b c11592b = new C11592b(new C6515z());
        if (cArr == null || cArr.length == 0) {
            m16830e(dataInputStream);
            dataInputStream.readFully(new byte[c11592b.f44851b]);
            return;
        }
        byte[] bArrM12684a = AbstractC5233d0.m12684a(cArr);
        C8485o c8485o = new C8485o(new C6515z());
        c8485o.m12704u(i13, bArrM12684a, bArr);
        C1388t0 c1388t0Mo12687d = c8485o.mo12687d(i11 != 2 ? c11592b.f44851b : c11592b.f44851b * 8);
        Arrays.fill(bArrM12684a, (byte) 0);
        c11592b.mo307a(c1388t0Mo12687d);
        m16830e(new C9387a(dataInputStream, c11592b, 1));
        byte[] bArr2 = new byte[c11592b.f44851b];
        c11592b.mo309c(0, bArr2);
        byte[] bArr3 = new byte[c11592b.f44851b];
        dataInputStream.readFully(bArr3);
        if (AbstractC1064d.m2657r(bArr2, bArr3)) {
            return;
        }
        hashtable.clear();
        throw new IOException("KeyStore integrity check failed.");
    }

    @Override // java.security.KeyStoreSpi
    public final void engineSetCertificateEntry(String str, Certificate certificate) throws KeyStoreException {
        Hashtable hashtable = this.f33461a;
        StoreEntry storeEntry = (StoreEntry) hashtable.get(str);
        if (storeEntry != null && storeEntry.f33466a != 1) {
            throw new KeyStoreException(AbstractC2834b.m8492i("key store already has a key entry with alias ", str));
        }
        hashtable.put(str, new StoreEntry(str, certificate));
    }

    @Override // java.security.KeyStoreSpi
    public final void engineSetKeyEntry(String str, Key key, char[] cArr, Certificate[] certificateArr) throws KeyStoreException {
        boolean z9 = key instanceof PrivateKey;
        Hashtable hashtable = this.f33461a;
        if (z9) {
            if (certificateArr == null) {
                throw new KeyStoreException("no certificate chain for private key");
            }
            if (key.getEncoded() == null) {
                hashtable.put(str, new StoreEntry(str, new Date(), 2, key, certificateArr));
                return;
            }
        }
        try {
            hashtable.put(str, new StoreEntry(str, key, cArr, certificateArr));
        } catch (Exception e2) {
            throw new BCKeyStoreException(e2, e2.toString());
        }
    }

    @Override // java.security.KeyStoreSpi
    public final int engineSize() {
        return this.f33461a.size();
    }

    @Override // java.security.KeyStoreSpi
    public void engineStore(OutputStream outputStream, char[] cArr) throws IOException {
        DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
        byte[] bArr = new byte[20];
        SecureRandom secureRandom = this.f33462b;
        int iNextInt = (secureRandom.nextInt() & 1023) + SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
        secureRandom.nextBytes(bArr);
        int i11 = this.f33463c;
        dataOutputStream.writeInt(i11);
        dataOutputStream.writeInt(20);
        dataOutputStream.write(bArr);
        dataOutputStream.writeInt(iNextInt);
        C11592b c11592b = new C11592b(new C6515z());
        C0072c c0072c = new C0072c(5);
        c0072c.f160b = c11592b;
        C8485o c8485o = new C8485o(new C6515z());
        byte[] bArrM12684a = AbstractC5233d0.m12684a(cArr);
        c8485o.m12704u(iNextInt, bArrM12684a, bArr);
        c11592b.mo307a(c8485o.mo12687d(i11 < 2 ? c11592b.f44851b : c11592b.f44851b * 8));
        for (int i12 = 0; i12 != bArrM12684a.length; i12++) {
            bArrM12684a[i12] = 0;
        }
        m16832h(new C3934a(dataOutputStream, c0072c));
        byte[] bArr2 = new byte[c11592b.f44851b];
        c11592b.mo309c(0, bArr2);
        dataOutputStream.write(bArr2);
        dataOutputStream.close();
    }

    /* JADX INFO: renamed from: f */
    public final Cipher m16831f(String str, int i11, char[] cArr, byte[] bArr, int i12) throws IOException {
        C3821a c3821a = this.f33464d;
        try {
            PBEKeySpec pBEKeySpec = new PBEKeySpec(cArr);
            SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance(str, (Provider) c3821a.f21320b);
            PBEParameterSpec pBEParameterSpec = new PBEParameterSpec(bArr, i12);
            Cipher cipher = Cipher.getInstance(str, (Provider) c3821a.f21320b);
            cipher.init(i11, secretKeyFactory.generateSecret(pBEKeySpec), pBEParameterSpec);
            return cipher;
        } catch (Exception e2) {
            throw AbstractC1064d.m2620H(e2, "Error initialising store of key store: " + e2);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m16832h(C3934a c3934a) throws IOException {
        Enumeration enumerationElements = this.f33461a.elements();
        DataOutputStream dataOutputStream = new DataOutputStream(c3934a);
        while (true) {
            if (!enumerationElements.hasMoreElements()) {
                dataOutputStream.write(0);
                return;
            }
            StoreEntry storeEntry = (StoreEntry) enumerationElements.nextElement();
            dataOutputStream.write(storeEntry.f33466a);
            dataOutputStream.writeUTF(storeEntry.f33467b);
            dataOutputStream.writeLong(storeEntry.f33470e.getTime());
            Certificate[] certificateArr = storeEntry.f33469d;
            if (certificateArr == null) {
                dataOutputStream.writeInt(0);
            } else {
                dataOutputStream.writeInt(certificateArr.length);
                for (int i11 = 0; i11 != certificateArr.length; i11++) {
                    m16824c(certificateArr[i11], dataOutputStream);
                }
            }
            int i12 = storeEntry.f33466a;
            if (i12 == 1) {
                m16824c((Certificate) storeEntry.f33468c, dataOutputStream);
            } else if (i12 == 2) {
                m16825d((Key) storeEntry.f33468c, dataOutputStream);
            } else {
                if (i12 != 3 && i12 != 4) {
                    throw new IOException("Unknown object type in store.");
                }
                byte[] bArr = (byte[]) storeEntry.f33468c;
                dataOutputStream.writeInt(bArr.length);
                dataOutputStream.write(bArr);
            }
        }
    }

    public class StoreEntry {

        /* JADX INFO: renamed from: a */
        public final int f33466a;

        /* JADX INFO: renamed from: b */
        public final String f33467b;

        /* JADX INFO: renamed from: c */
        public Object f33468c;

        /* JADX INFO: renamed from: d */
        public final Certificate[] f33469d;

        /* JADX INFO: renamed from: e */
        public final Date f33470e;

        public StoreEntry(String str, Key key, char[] cArr, Certificate[] certificateArr) throws IOException {
            this.f33470e = new Date();
            this.f33466a = 4;
            this.f33467b = str;
            this.f33469d = certificateArr;
            byte[] bArr = new byte[20];
            SecureRandom secureRandom = BcKeyStoreSpi.this.f33462b;
            secureRandom.nextBytes(bArr);
            int iNextInt = (secureRandom.nextInt() & 1023) + SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeInt(20);
            dataOutputStream.write(bArr);
            dataOutputStream.writeInt(iNextInt);
            DataOutputStream dataOutputStream2 = new DataOutputStream(new C0071b(dataOutputStream, BcKeyStoreSpi.this.m16831f("PBEWithSHAAnd3-KeyTripleDES-CBC", 1, cArr, bArr, iNextInt)));
            BcKeyStoreSpi.m16825d(key, dataOutputStream2);
            dataOutputStream2.close();
            this.f33468c = byteArrayOutputStream.toByteArray();
        }

        public StoreEntry(String str, Certificate certificate) {
            this.f33470e = new Date();
            this.f33466a = 1;
            this.f33467b = str;
            this.f33468c = certificate;
            this.f33469d = null;
        }

        public StoreEntry(String str, Date date, int i11, Serializable serializable, Certificate[] certificateArr) {
            new Date();
            this.f33467b = str;
            this.f33470e = date;
            this.f33466a = i11;
            this.f33468c = serializable;
            this.f33469d = certificateArr;
        }

        public StoreEntry(String str, Date date, Certificate certificate) {
            new Date();
            this.f33467b = str;
            this.f33470e = date;
            this.f33466a = 1;
            this.f33468c = certificate;
        }

        public StoreEntry(String str, byte[] bArr, Certificate[] certificateArr) {
            this.f33470e = new Date();
            this.f33466a = 3;
            this.f33467b = str;
            this.f33468c = bArr;
            this.f33469d = certificateArr;
        }
    }

    @Override // java.security.KeyStoreSpi
    public final void engineSetKeyEntry(String str, byte[] bArr, Certificate[] certificateArr) {
        this.f33461a.put(str, new StoreEntry(str, bArr, certificateArr));
    }
}
