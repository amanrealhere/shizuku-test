package org.bouncycastle.jcajce.provider.asymmetric.edec;

import b50.AbstractC1064d;
import b50.AbstractC1068h;
import c10.AbstractC1333b;
import c10.C1395v1;
import c10.C1398w1;
import c10.C1401x1;
import c10.C1404y1;
import j10.AbstractC5987c;
import java.io.IOException;
import java.security.PrivateKey;
import o10.InterfaceC7769a;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8804x;
import p599yz.C12918q;
import z10.InterfaceC12964c;

/* JADX INFO: loaded from: classes2.dex */
public class BCXDHPrivateKey implements InterfaceC12964c, PrivateKey {

    /* JADX INFO: renamed from: a */
    public final transient AbstractC1333b f33077a;

    /* JADX INFO: renamed from: b */
    public final transient AbstractC1333b f33078b;

    /* JADX INFO: renamed from: c */
    public final transient int f33079c;

    /* JADX INFO: renamed from: d */
    public final boolean f33080d;

    /* JADX INFO: renamed from: e */
    public final byte[] f33081e;

    public BCXDHPrivateKey(AbstractC1333b abstractC1333b) {
        this.f33080d = true;
        this.f33081e = null;
        this.f33077a = abstractC1333b;
        this.f33078b = abstractC1333b instanceof C1401x1 ? ((C1401x1) abstractC1333b).m3063a() : ((C1395v1) abstractC1333b).m3061a();
        this.f33079c = m16696a();
    }

    /* JADX INFO: renamed from: a */
    public final int m16696a() {
        AbstractC1333b abstractC1333b = this.f33078b;
        return AbstractC1064d.m2664y(abstractC1333b instanceof C1404y1 ? AbstractC1064d.m2647h(((C1404y1) abstractC1333b).f5687b) : AbstractC1064d.m2647h(((C1398w1) abstractC1333b).f5672b)) + (getAlgorithm().hashCode() * 31);
    }

    /* JADX INFO: renamed from: b */
    public final C12918q m16697b() {
        try {
            AbstractC8804x abstractC8804xM18051C = AbstractC8804x.m18051C(this.f33081e);
            C12918q c12918qM13697a = AbstractC5987c.m13697a(this.f33077a, abstractC8804xM18051C);
            return (!this.f33080d || AbstractC1068h.m2669c("org.bouncycastle.pkcs8.v1_info_only")) ? new C12918q(c12918qM13697a.f47790b, c12918qM13697a.m22411s(), abstractC8804xM18051C, (byte[]) null) : c12918qM13697a;
        } catch (IOException unused) {
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PrivateKey)) {
            return false;
        }
        PrivateKey privateKey = (PrivateKey) obj;
        C12918q c12918qM16697b = m16697b();
        C12918q c12918qM16697b2 = privateKey instanceof BCXDHPrivateKey ? ((BCXDHPrivateKey) privateKey).m16697b() : C12918q.m22409q(privateKey.getEncoded());
        if (c12918qM16697b != null && c12918qM16697b2 != null) {
            try {
                return AbstractC1064d.m2657r(c12918qM16697b.m22410r().getEncoded(), c12918qM16697b2.m22410r().getEncoded()) & AbstractC1064d.m2657r(c12918qM16697b.f47790b.getEncoded(), c12918qM16697b2.f47790b.getEncoded());
            } catch (IOException unused) {
            }
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        if (AbstractC1068h.m2669c("org.bouncycastle.emulate.oracle")) {
            return "XDH";
        }
        return this.f33077a instanceof C1401x1 ? "X448" : "X25519";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            C12918q c12918qM16697b = m16697b();
            if (c12918qM16697b == null) {
                return null;
            }
            return c12918qM16697b.getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        return this.f33079c;
    }

    public final String toString() {
        return Utils.m16703b("Private Key", getAlgorithm(), this.f33078b);
    }

    public BCXDHPrivateKey(C12918q c12918q) {
        AbstractC1333b abstractC1333bM3061a;
        this.f33080d = c12918q.f47793e != null;
        AbstractC8804x abstractC8804x = c12918q.f47792d;
        this.f33081e = abstractC8804x != null ? abstractC8804x.getEncoded() : null;
        int length = c12918q.f47791c.f36714a.length;
        byte[] bArr = (length == 32 || length == 56) ? c12918q.m22410r().f36714a : AbstractC8786r.m18027B(c12918q.m22411s()).f36714a;
        if (InterfaceC7769a.f32525b.m18033x(c12918q.f47790b.f21996a)) {
            C1401x1 c1401x1 = new C1401x1(bArr);
            this.f33077a = c1401x1;
            abstractC1333bM3061a = c1401x1.m3063a();
        } else {
            C1395v1 c1395v1 = new C1395v1(bArr);
            this.f33077a = c1395v1;
            abstractC1333bM3061a = c1395v1.m3061a();
        }
        this.f33078b = abstractC1333bM3061a;
        this.f33079c = m16696a();
    }
}
