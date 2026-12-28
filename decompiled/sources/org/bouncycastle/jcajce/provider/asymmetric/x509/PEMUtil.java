package org.bouncycastle.jcajce.provider.asymmetric.x509;

import b50.AbstractC1064d;
import c50.AbstractC1557a;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.IOException;
import java.io.InputStream;
import p410qz.AbstractC8801w;

/* JADX INFO: loaded from: classes2.dex */
class PEMUtil {

    /* JADX INFO: renamed from: a */
    public final Boundaries[] f33331a;

    public static class Boundaries {

        /* JADX INFO: renamed from: a */
        public final String f33332a;

        /* JADX INFO: renamed from: b */
        public final String f33333b;

        public Boundaries(String str) {
            this.f33332a = AbstractC2834b.m8493j("-----BEGIN ", str, "-----");
            this.f33333b = AbstractC2834b.m8493j("-----END ", str, "-----");
        }
    }

    public PEMUtil(String str) {
        this.f33331a = new Boundaries[]{new Boundaries(str), new Boundaries("X509 ".concat(str)), new Boundaries("PKCS7")};
    }

    /* JADX INFO: renamed from: b */
    public static String m16771b(InputStream inputStream) throws IOException {
        int i11;
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            i11 = inputStream.read();
            if (i11 != 13 && i11 != 10 && i11 >= 0) {
                stringBuffer.append((char) i11);
            } else if (i11 < 0 || stringBuffer.length() != 0) {
                break;
            }
        }
        if (i11 < 0) {
            if (stringBuffer.length() == 0) {
                return null;
            }
            return stringBuffer.toString();
        }
        if (i11 == 13) {
            inputStream.mark(1);
            int i12 = inputStream.read();
            if (i12 == 10) {
                inputStream.mark(1);
            }
            if (i12 > 0) {
                inputStream.reset();
            }
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: a */
    public final Boundaries m16772a(String str) {
        int i11 = 0;
        while (true) {
            Boundaries[] boundariesArr = this.f33331a;
            if (i11 == boundariesArr.length) {
                return null;
            }
            Boundaries boundaries = boundariesArr[i11];
            if (str.startsWith(boundaries.f33332a) || str.startsWith(boundaries.f33333b)) {
                return boundaries;
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC8801w m16773c(InputStream inputStream, boolean z9) throws IOException {
        StringBuffer stringBuffer = new StringBuffer();
        Boundaries boundariesM16772a = null;
        while (boundariesM16772a == null) {
            String strM16771b = m16771b(inputStream);
            if (strM16771b == null) {
                break;
            }
            boundariesM16772a = m16772a(strM16771b);
            if (boundariesM16772a != null && !strM16771b.startsWith(boundariesM16772a.f33332a)) {
                throw new IOException("malformed PEM data: found footer where header was expected");
            }
        }
        if (boundariesM16772a != null) {
            Boundaries boundariesM16772a2 = null;
            while (boundariesM16772a2 == null) {
                String strM16771b2 = m16771b(inputStream);
                if (strM16771b2 == null) {
                    break;
                }
                boundariesM16772a2 = m16772a(strM16771b2);
                if (boundariesM16772a2 == null) {
                    stringBuffer.append(strM16771b2);
                } else if (!strM16771b2.startsWith(boundariesM16772a.f33333b)) {
                    throw new IOException("malformed PEM data: header/footer mismatch");
                }
            }
            if (boundariesM16772a2 == null) {
                throw new IOException("malformed PEM data: no footer found");
            }
            if (stringBuffer.length() != 0) {
                try {
                    return AbstractC8801w.m18046D(AbstractC1557a.m3435a(stringBuffer.toString()));
                } catch (Exception e2) {
                    throw AbstractC1064d.m2620H(e2, "malformed PEM data encountered");
                }
            }
        } else if (z9) {
            throw new IOException("malformed PEM data: no header found");
        }
        return null;
    }
}
