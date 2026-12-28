package io.grpc.okhttp.internal;

import com.samsung.android.ocr.AbstractC2834b;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: io.grpc.okhttp.internal.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5697c {

    /* JADX INFO: renamed from: e */
    public static final C5697c f25856e;

    /* JADX INFO: renamed from: a */
    public final boolean f25857a;

    /* JADX INFO: renamed from: b */
    public final String[] f25858b;

    /* JADX INFO: renamed from: c */
    public final String[] f25859c;

    /* JADX INFO: renamed from: d */
    public final boolean f25860d;

    static {
        EnumC5695a[] enumC5695aArr = {EnumC5695a.TLS_AES_128_GCM_SHA256, EnumC5695a.TLS_AES_256_GCM_SHA384, EnumC5695a.TLS_CHACHA20_POLY1305_SHA256, EnumC5695a.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, EnumC5695a.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, EnumC5695a.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384, EnumC5695a.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384, EnumC5695a.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256, EnumC5695a.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256, EnumC5695a.TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA, EnumC5695a.TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA, EnumC5695a.TLS_RSA_WITH_AES_128_GCM_SHA256, EnumC5695a.TLS_RSA_WITH_AES_256_GCM_SHA384, EnumC5695a.TLS_RSA_WITH_AES_128_CBC_SHA, EnumC5695a.TLS_RSA_WITH_AES_256_CBC_SHA, EnumC5695a.TLS_RSA_WITH_3DES_EDE_CBC_SHA};
        C5696b c5696b = new C5696b(true);
        c5696b.m13237b(enumC5695aArr);
        EnumC5707m enumC5707m = EnumC5707m.TLS_1_3;
        EnumC5707m enumC5707m2 = EnumC5707m.TLS_1_2;
        c5696b.m13239d(enumC5707m, enumC5707m2);
        c5696b.m13238c();
        C5697c c5697c = new C5697c(c5696b);
        f25856e = c5697c;
        C5696b c5696b2 = new C5696b(c5697c);
        c5696b2.m13239d(enumC5707m, enumC5707m2, EnumC5707m.TLS_1_1, EnumC5707m.TLS_1_0);
        c5696b2.m13238c();
        c5696b2.m13236a();
        new C5696b(false).m13236a();
    }

    public C5697c(C5696b c5696b) {
        this.f25857a = c5696b.f25852a;
        this.f25858b = c5696b.f25853b;
        this.f25859c = c5696b.f25854c;
        this.f25860d = c5696b.f25855d;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C5697c)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        C5697c c5697c = (C5697c) obj;
        boolean z9 = c5697c.f25857a;
        boolean z11 = this.f25857a;
        if (z11 != z9) {
            return false;
        }
        if (z11) {
            return Arrays.equals(this.f25858b, c5697c.f25858b) && Arrays.equals(this.f25859c, c5697c.f25859c) && this.f25860d == c5697c.f25860d;
        }
        return true;
    }

    public final int hashCode() {
        if (this.f25857a) {
            return ((((527 + Arrays.hashCode(this.f25858b)) * 31) + Arrays.hashCode(this.f25859c)) * 31) + (!this.f25860d ? 1 : 0);
        }
        return 17;
    }

    public final String toString() {
        List listUnmodifiableList;
        EnumC5707m enumC5707m;
        if (!this.f25857a) {
            return "ConnectionSpec()";
        }
        String[] strArr = this.f25858b;
        if (strArr == null) {
            listUnmodifiableList = null;
        } else {
            EnumC5695a[] enumC5695aArr = new EnumC5695a[strArr.length];
            for (int i11 = 0; i11 < strArr.length; i11++) {
                String str = strArr[i11];
                enumC5695aArr[i11] = str.startsWith("SSL_") ? EnumC5695a.valueOf("TLS_" + str.substring(4)) : EnumC5695a.valueOf(str);
            }
            String[] strArr2 = AbstractC5708n.f25886a;
            listUnmodifiableList = Collections.unmodifiableList(Arrays.asList((Object[]) enumC5695aArr.clone()));
        }
        StringBuilder sbM8501r = AbstractC2834b.m8501r("ConnectionSpec(cipherSuites=", listUnmodifiableList == null ? "[use default]" : listUnmodifiableList.toString(), ", tlsVersions=");
        String[] strArr3 = this.f25859c;
        EnumC5707m[] enumC5707mArr = new EnumC5707m[strArr3.length];
        for (int i12 = 0; i12 < strArr3.length; i12++) {
            String str2 = strArr3[i12];
            if ("TLSv1.3".equals(str2)) {
                enumC5707m = EnumC5707m.TLS_1_3;
            } else if ("TLSv1.2".equals(str2)) {
                enumC5707m = EnumC5707m.TLS_1_2;
            } else if ("TLSv1.1".equals(str2)) {
                enumC5707m = EnumC5707m.TLS_1_1;
            } else if ("TLSv1".equals(str2)) {
                enumC5707m = EnumC5707m.TLS_1_0;
            } else {
                if (!"SSLv3".equals(str2)) {
                    throw new IllegalArgumentException(AbstractC2834b.m8492i("Unexpected TLS version: ", str2));
                }
                enumC5707m = EnumC5707m.SSL_3_0;
            }
            enumC5707mArr[i12] = enumC5707m;
        }
        String[] strArr4 = AbstractC5708n.f25886a;
        sbM8501r.append(Collections.unmodifiableList(Arrays.asList((Object[]) enumC5707mArr.clone())));
        sbM8501r.append(", supportsTlsExtensions=");
        sbM8501r.append(this.f25860d);
        sbM8501r.append(")");
        return sbM8501r.toString();
    }
}
