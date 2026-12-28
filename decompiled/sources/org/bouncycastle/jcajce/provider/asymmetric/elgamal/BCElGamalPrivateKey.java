package org.bouncycastle.jcajce.provider.asymmetric.elgamal;

import b50.AbstractC1062b;
import f00.C4469b;
import g20.InterfaceC5038e;
import g20.InterfaceC5041h;
import h20.C5291h;
import java.io.IOException;
import java.math.BigInteger;
import java.util.Enumeration;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.spec.DHParameterSpec;
import org.bouncycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import p410qz.AbstractC8804x;
import p410qz.C8768l;
import p410qz.C8783q;
import p410qz.InterfaceC8753g;
import p599yz.C12918q;
import w10.C10919a;
import w10.InterfaceC10920b;

/* JADX INFO: loaded from: classes2.dex */
public class BCElGamalPrivateKey implements InterfaceC5038e, DHPrivateKey, InterfaceC5041h {

    /* JADX INFO: renamed from: a */
    public BigInteger f33117a;

    /* JADX INFO: renamed from: b */
    public transient C5291h f33118b;

    /* JADX INFO: renamed from: c */
    public transient PKCS12BagAttributeCarrierImpl f33119c = new PKCS12BagAttributeCarrierImpl();

    public BCElGamalPrivateKey(C12918q c12918q) {
        C10919a c10919aM20309q = C10919a.m20309q(c12918q.f47790b.f21997b);
        this.f33117a = C8768l.m17994B(c12918q.m22411s()).m17999D();
        this.f33118b = new C5291h(c10919aM20309q.f43519a.m17998C(), c10919aM20309q.f43520b.m17998C());
    }

    @Override // g20.InterfaceC5041h
    /* JADX INFO: renamed from: c */
    public final InterfaceC8753g mo12515c(C8783q c8783q) {
        return this.f33119c.mo12515c(c8783q);
    }

    @Override // g20.InterfaceC5041h
    /* JADX INFO: renamed from: d */
    public final void mo12516d(C8783q c8783q, InterfaceC8753g interfaceC8753g) {
        this.f33119c.mo12516d(c8783q, interfaceC8753g);
    }

    @Override // g20.InterfaceC5041h
    /* JADX INFO: renamed from: e */
    public final Enumeration mo12517e() {
        return this.f33119c.f33319b.elements();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof DHPrivateKey)) {
            return false;
        }
        DHPrivateKey dHPrivateKey = (DHPrivateKey) obj;
        DHParameterSpec params = getParams();
        int l11 = params.getL();
        int iBitLength = l11 > 0 ? (l11 + 7) / 8 : (params.getP().bitLength() + 7) / 8;
        DHParameterSpec params2 = dHPrivateKey.getParams();
        int l12 = params2.getL();
        return getParams().getG().equals(dHPrivateKey.getParams().getG()) && getParams().getP().equals(dHPrivateKey.getParams().getP()) && getParams().getL() == dHPrivateKey.getParams().getL() && AbstractC1062b.m2603a(Math.max(iBitLength, l12 > 0 ? (l12 + 7) / 8 : (params2.getP().bitLength() + 7) / 8), this.f33117a, dHPrivateKey.getX());
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "ElGamal";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            C8783q c8783q = InterfaceC10920b.f43529i;
            C5291h c5291h = this.f33118b;
            return new C12918q(new C4469b(c8783q, new C10919a(c5291h.f24528a, c5291h.f24529b)), new C8768l(this.f33117a), (AbstractC8804x) null, (byte[]) null).m18007m("DER");
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    @Override // g20.InterfaceC5037d
    public final C5291h getParameters() {
        return this.f33118b;
    }

    @Override // javax.crypto.interfaces.DHKey
    public final DHParameterSpec getParams() {
        C5291h c5291h = this.f33118b;
        return new DHParameterSpec(c5291h.f24528a, c5291h.f24529b);
    }

    @Override // g20.InterfaceC5038e, javax.crypto.interfaces.DHPrivateKey
    public final BigInteger getX() {
        return this.f33117a;
    }

    public final int hashCode() {
        C5291h c5291h = this.f33118b;
        BigInteger bigInteger = this.f33117a;
        BigInteger bigInteger2 = c5291h.f24529b;
        BigInteger bigInteger3 = c5291h.f24528a;
        return (bigInteger2.modPow(bigInteger, bigInteger3).hashCode() ^ bigInteger3.hashCode()) ^ c5291h.f24529b.hashCode();
    }
}
