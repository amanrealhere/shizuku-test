package org.bouncycastle.jcajce.provider.asymmetric.elgamal;

import f00.C4469b;
import f00.C4478f0;
import g20.InterfaceC5039f;
import h20.C5291h;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHParameterSpec;
import p410qz.C8737a1;
import p410qz.C8738b;
import p410qz.C8768l;
import p410qz.C8778o0;
import p410qz.C8783q;
import w10.C10919a;
import w10.InterfaceC10920b;

/* JADX INFO: loaded from: classes2.dex */
public class BCElGamalPublicKey implements InterfaceC5039f, DHPublicKey {

    /* JADX INFO: renamed from: a */
    public BigInteger f33120a;

    /* JADX INFO: renamed from: b */
    public transient C5291h f33121b;

    public BCElGamalPublicKey(C4478f0 c4478f0) {
        C10919a c10919aM20309q = C10919a.m20309q(c4478f0.f22022a.f21997b);
        try {
            this.f33120a = ((C8768l) c4478f0.m11896r()).m17999D();
            this.f33121b = new C5291h(c10919aM20309q.f43519a.m17998C(), c10919aM20309q.f43520b.m17998C());
        } catch (IOException unused) {
            throw new IllegalArgumentException("invalid info structure in DSA public key");
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof DHPublicKey)) {
            return false;
        }
        DHPublicKey dHPublicKey = (DHPublicKey) obj;
        return this.f33120a.equals(dHPublicKey.getY()) && getParams().getG().equals(dHPublicKey.getParams().getG()) && getParams().getP().equals(dHPublicKey.getParams().getP()) && getParams().getL() == dHPublicKey.getParams().getL();
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "ElGamal";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            C8783q c8783q = InterfaceC10920b.f43529i;
            C5291h c5291h = this.f33121b;
            C4469b c4469b = new C4469b(c8783q, new C10919a(c5291h.f24528a, c5291h.f24529b));
            C8768l c8768l = new C8768l(this.f33120a);
            int iMo17942v = c8768l.mo17942v(true) + 1;
            byte[] bArr = new byte[iMo17942v];
            C8738b c8738b = new C8738b(bArr);
            c8768l.m18031t(c8738b, "DER");
            if (c8738b.f36618b != iMo17942v) {
                throw new IllegalStateException("encoded length did not match actual encoding");
            }
            C8778o0 c8778o0 = new C8778o0(bArr);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            C8737a1 c8737a1 = new C8737a1(c4469b, c8778o0);
            c8737a1.f36616c = -1;
            c8737a1.m18031t(byteArrayOutputStream, "DER");
            return byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    @Override // g20.InterfaceC5037d
    public final C5291h getParameters() {
        return this.f33121b;
    }

    @Override // javax.crypto.interfaces.DHKey
    public final DHParameterSpec getParams() {
        C5291h c5291h = this.f33121b;
        return new DHParameterSpec(c5291h.f24528a, c5291h.f24529b);
    }

    @Override // g20.InterfaceC5039f, javax.crypto.interfaces.DHPublicKey
    public final BigInteger getY() {
        return this.f33120a;
    }

    public final int hashCode() {
        return getParams().getL() ^ ((this.f33120a.hashCode() ^ getParams().getG().hashCode()) ^ getParams().getP().hashCode());
    }
}
