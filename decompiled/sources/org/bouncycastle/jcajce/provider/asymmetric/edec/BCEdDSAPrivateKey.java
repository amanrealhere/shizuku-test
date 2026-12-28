package org.bouncycastle.jcajce.provider.asymmetric.edec;

import b50.AbstractC1064d;
import b50.AbstractC1068h;
import c10.AbstractC1333b;
import c10.C1331a0;
import c10.C1334b0;
import c10.C1337c0;
import c10.C1405z;
import j10.AbstractC5987c;
import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import o10.InterfaceC7769a;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8804x;
import p599yz.C12918q;
import z10.InterfaceC12962a;

/* JADX INFO: loaded from: classes2.dex */
public class BCEdDSAPrivateKey implements Key, PrivateKey, InterfaceC12962a {

    /* JADX INFO: renamed from: a */
    public final transient AbstractC1333b f33071a;

    /* JADX INFO: renamed from: b */
    public final transient AbstractC1333b f33072b;

    /* JADX INFO: renamed from: c */
    public final transient int f33073c;

    /* JADX INFO: renamed from: d */
    public final boolean f33074d;

    /* JADX INFO: renamed from: e */
    public final byte[] f33075e;

    public BCEdDSAPrivateKey(AbstractC1333b abstractC1333b) {
        this.f33074d = true;
        this.f33075e = null;
        this.f33071a = abstractC1333b;
        this.f33072b = abstractC1333b instanceof C1334b0 ? ((C1334b0) abstractC1333b).m3044a() : ((C1405z) abstractC1333b).m3064a();
        this.f33073c = m16694a();
    }

    /* JADX INFO: renamed from: a */
    public final int m16694a() {
        AbstractC1333b abstractC1333b = this.f33072b;
        return AbstractC1064d.m2664y(abstractC1333b instanceof C1337c0 ? ((C1337c0) abstractC1333b).getEncoded() : ((C1331a0) abstractC1333b).getEncoded()) + (getAlgorithm().hashCode() * 31);
    }

    /* JADX INFO: renamed from: b */
    public final C12918q m16695b() {
        try {
            AbstractC8804x abstractC8804xM18051C = AbstractC8804x.m18051C(this.f33075e);
            C12918q c12918qM13697a = AbstractC5987c.m13697a(this.f33071a, abstractC8804xM18051C);
            return (!this.f33074d || AbstractC1068h.m2669c("org.bouncycastle.pkcs8.v1_info_only")) ? new C12918q(c12918qM13697a.f47790b, c12918qM13697a.m22411s(), abstractC8804xM18051C, (byte[]) null) : c12918qM13697a;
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
        C12918q c12918qM16695b = m16695b();
        C12918q c12918qM16695b2 = privateKey instanceof BCEdDSAPrivateKey ? ((BCEdDSAPrivateKey) privateKey).m16695b() : C12918q.m22409q(privateKey.getEncoded());
        if (c12918qM16695b != null && c12918qM16695b2 != null) {
            try {
                return AbstractC1064d.m2657r(c12918qM16695b.m22410r().getEncoded(), c12918qM16695b2.m22410r().getEncoded()) & AbstractC1064d.m2657r(c12918qM16695b.f47790b.getEncoded(), c12918qM16695b2.f47790b.getEncoded());
            } catch (IOException unused) {
            }
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        if (AbstractC1068h.m2669c("org.bouncycastle.emulate.oracle")) {
            return "EdDSA";
        }
        return this.f33071a instanceof C1334b0 ? "Ed448" : "Ed25519";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            C12918q c12918qM16695b = m16695b();
            if (c12918qM16695b == null) {
                return null;
            }
            return c12918qM16695b.getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        return this.f33073c;
    }

    public final String toString() {
        return Utils.m16703b("Private Key", getAlgorithm(), this.f33072b);
    }

    public BCEdDSAPrivateKey(C12918q c12918q) {
        AbstractC1333b abstractC1333bM3064a;
        this.f33074d = c12918q.f47793e != null;
        AbstractC8804x abstractC8804x = c12918q.f47792d;
        this.f33075e = abstractC8804x != null ? abstractC8804x.getEncoded() : null;
        byte[] bArr = AbstractC8786r.m18027B(c12918q.m22411s()).f36714a;
        if (InterfaceC7769a.f32527d.m18033x(c12918q.f47790b.f21996a)) {
            C1334b0 c1334b0 = new C1334b0(bArr);
            this.f33071a = c1334b0;
            abstractC1333bM3064a = c1334b0.m3044a();
        } else {
            C1405z c1405z = new C1405z(bArr);
            this.f33071a = c1405z;
            abstractC1333bM3064a = c1405z.m3064a();
        }
        this.f33072b = abstractC1333bM3064a;
        this.f33073c = m16694a();
    }
}
