package p461tq;

import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.util.Arrays;
import kotlin.jvm.internal.AbstractC6405j;
import md.C7247b;
import mu.AbstractC7329l;
import p004a3.AbstractC0073a;
import p426rm.C8956d;
import p566xx.AbstractC12165o;
import p578y9.AbstractC12524md;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: tq.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C9854p {

    /* JADX INFO: renamed from: a */
    public final String f40407a;

    /* JADX INFO: renamed from: b */
    public final byte[] f40408b;

    /* JADX INFO: renamed from: c */
    public final int f40409c;

    /* JADX INFO: renamed from: d */
    public final byte[] f40410d;

    /* JADX INFO: renamed from: e */
    public final Instant f40411e;

    public C9854p(String name, byte[] bArr, int i11, byte[] bArr2, Instant instant) throws NoSuchAlgorithmException {
        AbstractC6405j.m14278f(name, "name");
        this.f40407a = name;
        this.f40408b = bArr;
        this.f40409c = i11;
        this.f40410d = bArr2;
        this.f40411e = instant;
        if (bArr.length != 4) {
            throw new IllegalArgumentException("key id must be 4 bytes");
        }
        if (AbstractC12165o.m21648C(name) || AbstractC12165o.m21673t(name, ' ') || AbstractC12165o.m21673t(name, '+')) {
            throw new IllegalArgumentException("invalid key name: ".concat(name).toString());
        }
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 4) {
                    AbstractC12524md.m22040a(16);
                    String string = Integer.toString(i11, 16);
                    AbstractC6405j.m14277e(string, "toString(...)");
                    throw new IllegalArgumentException("unsupported signature type 0x".concat(string));
                }
                if (bArr2.length != 32) {
                    throw new IllegalArgumentException(AbstractC8471a.m17545f(bArr2.length, "cosignature vkey needs 32-byte Ed25519 pubkey, got ").toString());
                }
            } else if (bArr2.length == 0) {
                throw new IllegalArgumentException("empty SPKI for ECDSA vkey");
            }
        } else if (bArr2.length != 32) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(bArr2.length, "Ed25519 vkey needs 32-byte pubkey, got ").toString());
        }
        byte[] bArrM15591x = C7247b.m15591x(bArr2, name, i11);
        if (!Arrays.equals(bArr, bArrM15591x)) {
            throw new IllegalArgumentException(AbstractC0073a.m162n("vkey key id mismatch: expected ", AbstractC7329l.m15670D(bArrM15591x, "", new C8956d(13), 30), ", got ", AbstractC7329l.m15670D(bArr, "", new C8956d(13), 30)).toString());
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9854p)) {
            return false;
        }
        C9854p c9854p = (C9854p) obj;
        return AbstractC6405j.m14274b(this.f40407a, c9854p.f40407a) && Arrays.equals(this.f40408b, c9854p.f40408b) && this.f40409c == c9854p.f40409c && Arrays.equals(this.f40410d, c9854p.f40410d) && AbstractC6405j.m14274b(this.f40411e, c9854p.f40411e);
    }

    public final int hashCode() {
        int iM152d = AbstractC0073a.m152d((AbstractC0073a.m152d(this.f40407a.hashCode() * 31, 31, this.f40408b) + this.f40409c) * 31, 31, this.f40410d);
        Instant instant = this.f40411e;
        return iM152d + (instant != null ? instant.hashCode() : 0);
    }

    public final String toString() {
        String string = Arrays.toString(this.f40408b);
        String string2 = Arrays.toString(this.f40410d);
        StringBuilder sbM17555p = AbstractC8471a.m17555p("C2spTrustedVkey(name=", this.f40407a, ", keyId=", string, ", signatureType=");
        AbstractC8471a.m17561v(sbM17555p, this.f40409c, ", publicKeyMaterial=", string2, ", validFrom=");
        sbM17555p.append(this.f40411e);
        sbM17555p.append(")");
        return sbM17555p.toString();
    }
}
