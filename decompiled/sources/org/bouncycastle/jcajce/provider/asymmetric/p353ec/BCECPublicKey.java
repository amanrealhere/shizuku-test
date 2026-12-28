package org.bouncycastle.jcajce.provider.asymmetric.p353ec;

import b50.AbstractC1064d;
import b50.AbstractC1068h;
import c10.C1384s;
import c10.C1402y;
import f00.C4469b;
import f00.C4478f0;
import g00.InterfaceC5009m;
import g20.InterfaceC5036c;
import h20.C5288e;
import h20.C5290g;
import j20.AbstractC6005h;
import j20.AbstractC6013p;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import java.util.Arrays;
import org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.bouncycastle.jcajce.provider.asymmetric.util.KeyUtil;
import org.bouncycastle.jcajce.provider.config.ProviderConfiguration;
import z10.InterfaceC12962a;

/* JADX INFO: loaded from: classes2.dex */
public class BCECPublicKey implements ECPublicKey, InterfaceC5036c, InterfaceC12962a {

    /* JADX INFO: renamed from: a */
    public String f32964a;

    /* JADX INFO: renamed from: b */
    public transient C1402y f32965b;

    /* JADX INFO: renamed from: c */
    public transient ECParameterSpec f32966c;

    /* JADX INFO: renamed from: d */
    public transient ProviderConfiguration f32967d;

    /* JADX INFO: renamed from: e */
    public transient byte[] f32968e;

    /* JADX INFO: renamed from: f */
    public transient boolean f32969f;

    public BCECPublicKey(String str, C1402y c1402y, C5288e c5288e, ProviderConfiguration providerConfiguration) {
        this.f32964a = "EC";
        C1384s c1384s = c1402y.f5659b;
        this.f32964a = str;
        if (c5288e == null) {
            AbstractC6005h abstractC6005h = c1384s.f5640a;
            AbstractC1064d.m2647h(c1384s.f5641b);
            this.f32966c = new ECParameterSpec(EC5Util.m16731b(abstractC6005h), EC5Util.m16734e(c1384s.f5642c), c1384s.f5643d, c1384s.f5644e.intValue());
        } else {
            this.f32966c = EC5Util.m16736g(EC5Util.m16731b(c5288e.f24521a), c5288e);
        }
        this.f32965b = c1402y;
        this.f32967d = providerConfiguration;
    }

    /* JADX INFO: renamed from: a */
    public final C5288e m16674a() {
        ECParameterSpec eCParameterSpec = this.f32966c;
        return eCParameterSpec != null ? EC5Util.m16735f(eCParameterSpec) : this.f32967d.mo16807b();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof BCECPublicKey) {
            BCECPublicKey bCECPublicKey = (BCECPublicKey) obj;
            return this.f32965b.f5684c.m13807d(bCECPublicKey.f32965b.f5684c) && m16674a().equals(bCECPublicKey.m16674a());
        }
        if (obj instanceof ECPublicKey) {
            return Arrays.equals(getEncoded(), ((ECPublicKey) obj).getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return this.f32964a;
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        byte[] bArrM16760c;
        boolean zM2669c = AbstractC1068h.m2669c("org.bouncycastle.ec.enable_pc");
        if (this.f32968e == null || this.f32969f != zM2669c) {
            try {
                bArrM16760c = KeyUtil.m16760c(new C4478f0(new C4469b(InterfaceC5009m.f23604C, ECUtils.m16677c(this.f32966c, zM2669c)), this.f32965b.f5684c.m13810h(zM2669c)));
            } catch (Exception unused) {
                bArrM16760c = null;
            }
            this.f32968e = bArrM16760c;
            this.f32969f = zM2669c;
        }
        return AbstractC1064d.m2647h(this.f32968e);
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    @Override // g20.InterfaceC5034a
    public final C5288e getParameters() {
        ECParameterSpec eCParameterSpec = this.f32966c;
        if (eCParameterSpec == null) {
            return null;
        }
        return EC5Util.m16735f(eCParameterSpec);
    }

    @Override // java.security.interfaces.ECKey
    public final ECParameterSpec getParams() {
        return this.f32966c;
    }

    @Override // g20.InterfaceC5036c
    public final AbstractC6013p getQ() {
        AbstractC6013p abstractC6013p = this.f32965b.f5684c;
        return this.f32966c == null ? abstractC6013p.m13816p().mo13784c() : abstractC6013p;
    }

    @Override // java.security.interfaces.ECPublicKey
    public final ECPoint getW() {
        return EC5Util.m16734e(this.f32965b.f5684c);
    }

    public final int hashCode() {
        return m16674a().hashCode() ^ this.f32965b.f5684c.hashCode();
    }

    public final String toString() {
        return ECUtil.m16751k("EC", this.f32965b.f5684c, m16674a());
    }

    public BCECPublicKey(String str, C1402y c1402y, ECParameterSpec eCParameterSpec, ProviderConfiguration providerConfiguration) {
        this.f32964a = "EC";
        C1384s c1384s = c1402y.f5659b;
        this.f32964a = str;
        this.f32965b = c1402y;
        if (eCParameterSpec == null) {
            AbstractC6005h abstractC6005h = c1384s.f5640a;
            AbstractC1064d.m2647h(c1384s.f5641b);
            this.f32966c = new ECParameterSpec(EC5Util.m16731b(abstractC6005h), EC5Util.m16734e(c1384s.f5642c), c1384s.f5643d, c1384s.f5644e.intValue());
        } else {
            this.f32966c = eCParameterSpec;
        }
        this.f32967d = providerConfiguration;
    }

    public BCECPublicKey(String str, C1402y c1402y, ProviderConfiguration providerConfiguration) {
        this.f32964a = str;
        this.f32965b = c1402y;
        this.f32966c = null;
        this.f32967d = providerConfiguration;
    }

    public BCECPublicKey(String str, C5290g c5290g, ProviderConfiguration providerConfiguration) {
        this.f32964a = str;
        C5288e c5288e = c5290g.f24517a;
        AbstractC6013p abstractC6013p = c5290g.f24527b;
        if (c5288e != null) {
            EllipticCurve ellipticCurveM16731b = EC5Util.m16731b(c5288e.f24521a);
            this.f32965b = new C1402y(abstractC6013p, ECUtil.m16745e(providerConfiguration, c5288e));
            this.f32966c = EC5Util.m16736g(ellipticCurveM16731b, c5288e);
        } else {
            AbstractC6005h abstractC6005h = providerConfiguration.mo16807b().f24521a;
            abstractC6013p.m13806b();
            this.f32965b = new C1402y(abstractC6005h.mo13747d(abstractC6013p.f26912b.mo13729L(), abstractC6013p.m13808e().mo13729L()), EC5Util.m16740k(providerConfiguration, null));
            this.f32966c = null;
        }
        this.f32967d = providerConfiguration;
    }
}
