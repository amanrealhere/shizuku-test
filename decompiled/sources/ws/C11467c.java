package ws;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.jvm.internal.AbstractC6405j;
import p257k3.AbstractC6317a;
import p595ys.EnumC12877b;
import p595ys.EnumC12885j;

/* JADX INFO: renamed from: ws.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C11467c {

    /* JADX INFO: renamed from: a */
    public final short f44406a;

    /* JADX INFO: renamed from: b */
    public final String f44407b;

    /* JADX INFO: renamed from: c */
    public final String f44408c;

    /* JADX INFO: renamed from: d */
    public final EnumC11489n f44409d;

    /* JADX INFO: renamed from: e */
    public final String f44410e;

    /* JADX INFO: renamed from: f */
    public final int f44411f;

    /* JADX INFO: renamed from: g */
    public final int f44412g;

    /* JADX INFO: renamed from: h */
    public final int f44413h;

    /* JADX INFO: renamed from: i */
    public final int f44414i;

    /* JADX INFO: renamed from: j */
    public final String f44415j;

    /* JADX INFO: renamed from: k */
    public final int f44416k;

    /* JADX INFO: renamed from: l */
    public final EnumC12877b f44417l;

    /* JADX INFO: renamed from: m */
    public final EnumC12885j f44418m;

    /* JADX INFO: renamed from: n */
    public final EnumC11469d f44419n;

    /* JADX INFO: renamed from: o */
    public final int f44420o;

    /* JADX INFO: renamed from: p */
    public final int f44421p;

    public C11467c(short s5, String str, String str2, EnumC11489n exchangeType, String str3, int i11, int i12, int i13, int i14, String str4, int i15, EnumC12877b hash, EnumC12885j signatureAlgorithm, EnumC11469d cipherType) {
        AbstractC6405j.m14278f(exchangeType, "exchangeType");
        AbstractC6405j.m14278f(hash, "hash");
        AbstractC6405j.m14278f(signatureAlgorithm, "signatureAlgorithm");
        AbstractC6405j.m14278f(cipherType, "cipherType");
        this.f44406a = s5;
        this.f44407b = str;
        this.f44408c = str2;
        this.f44409d = exchangeType;
        this.f44410e = str3;
        this.f44411f = i11;
        this.f44412g = i12;
        this.f44413h = i13;
        this.f44414i = i14;
        this.f44415j = str4;
        this.f44416k = i15;
        this.f44417l = hash;
        this.f44418m = signatureAlgorithm;
        this.f44419n = cipherType;
        this.f44420o = i11 / 8;
        this.f44421p = i15 / 8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11467c)) {
            return false;
        }
        C11467c c11467c = (C11467c) obj;
        return this.f44406a == c11467c.f44406a && AbstractC6405j.m14274b(this.f44407b, c11467c.f44407b) && AbstractC6405j.m14274b(this.f44408c, c11467c.f44408c) && this.f44409d == c11467c.f44409d && AbstractC6405j.m14274b(this.f44410e, c11467c.f44410e) && this.f44411f == c11467c.f44411f && this.f44412g == c11467c.f44412g && this.f44413h == c11467c.f44413h && this.f44414i == c11467c.f44414i && AbstractC6405j.m14274b(this.f44415j, c11467c.f44415j) && this.f44416k == c11467c.f44416k && this.f44417l == c11467c.f44417l && this.f44418m == c11467c.f44418m && this.f44419n == c11467c.f44419n;
    }

    public final int hashCode() {
        return this.f44419n.hashCode() + ((this.f44418m.hashCode() + ((this.f44417l.hashCode() + AbstractC2834b.m8485b(this.f44416k, AbstractC6317a.m14159c(AbstractC2834b.m8485b(this.f44414i, AbstractC2834b.m8485b(this.f44413h, AbstractC2834b.m8485b(this.f44412g, AbstractC2834b.m8485b(this.f44411f, AbstractC6317a.m14159c((this.f44409d.hashCode() + AbstractC6317a.m14159c(AbstractC6317a.m14159c(Short.hashCode(this.f44406a) * 31, 31, this.f44407b), 31, this.f44408c)) * 31, 31, this.f44410e), 31), 31), 31), 31), 31, this.f44415j), 31)) * 31)) * 31);
    }

    public final String toString() {
        return "CipherSuite(code=" + ((int) this.f44406a) + ", name=" + this.f44407b + ", openSSLName=" + this.f44408c + ", exchangeType=" + this.f44409d + ", jdkCipherName=" + this.f44410e + ", keyStrength=" + this.f44411f + ", fixedIvLength=" + this.f44412g + ", ivLength=" + this.f44413h + ", cipherTagSizeInBytes=" + this.f44414i + ", macName=" + this.f44415j + ", macStrength=" + this.f44416k + ", hash=" + this.f44417l + ", signatureAlgorithm=" + this.f44418m + ", cipherType=" + this.f44419n + ')';
    }

    public /* synthetic */ C11467c(short s5, String str, String str2, EnumC11489n enumC11489n, int i11, EnumC12877b enumC12877b, EnumC12885j enumC12885j) {
        this(s5, str, str2, enumC11489n, "AES/GCM/NoPadding", i11, 4, 12, 16, "AEAD", 0, enumC12877b, enumC12885j, EnumC11469d.GCM);
    }
}
