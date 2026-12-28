package org.bouncycastle.jcajce.provider.asymmetric.p353ec;

import b50.AbstractC1064d;
import c10.C1384s;
import c10.C1396w;
import c10.C1399x;
import f00.C4469b;
import f00.C4478f0;
import g00.C5003g;
import g00.InterfaceC5009m;
import g20.InterfaceC5035b;
import g20.InterfaceC5041h;
import h20.C5286c;
import h20.C5288e;
import j20.AbstractC6005h;
import java.io.IOException;
import java.math.BigInteger;
import java.security.interfaces.ECPrivateKey;
import java.security.spec.ECParameterSpec;
import java.util.Enumeration;
import org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.bouncycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import org.bouncycastle.jcajce.provider.config.ProviderConfiguration;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import p410qz.AbstractC8741c;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8804x;
import p410qz.C8768l;
import p410qz.C8783q;
import p410qz.InterfaceC8753g;
import p522w9.AbstractC11327u0;
import p599yz.C12918q;
import p625zz.C13228a;
import z10.InterfaceC12962a;

/* JADX INFO: loaded from: classes2.dex */
public class BCECPrivateKey implements ECPrivateKey, InterfaceC5035b, InterfaceC5041h, InterfaceC12962a {

    /* JADX INFO: renamed from: H */
    public transient C1399x f32955H;

    /* JADX INFO: renamed from: L */
    public transient PKCS12BagAttributeCarrierImpl f32956L;

    /* JADX INFO: renamed from: a */
    public String f32957a;

    /* JADX INFO: renamed from: b */
    public transient BigInteger f32958b;

    /* JADX INFO: renamed from: c */
    public transient ECParameterSpec f32959c;

    /* JADX INFO: renamed from: d */
    public transient ProviderConfiguration f32960d;

    /* JADX INFO: renamed from: e */
    public final transient AbstractC8741c f32961e;

    /* JADX INFO: renamed from: f */
    public transient C12918q f32962f;

    /* JADX INFO: renamed from: s */
    public transient byte[] f32963s;

    public BCECPrivateKey(String str, C1399x c1399x, BCECPublicKey bCECPublicKey, C5288e c5288e, ProviderConfiguration providerConfiguration) {
        AbstractC8741c abstractC8741c;
        this.f32957a = "EC";
        this.f32956L = new PKCS12BagAttributeCarrierImpl();
        this.f32957a = str;
        this.f32958b = c1399x.f5673c;
        this.f32960d = providerConfiguration;
        this.f32955H = c1399x;
        if (c5288e == null) {
            C1384s c1384s = c1399x.f5659b;
            AbstractC6005h abstractC6005h = c1384s.f5640a;
            AbstractC1064d.m2647h(c1384s.f5641b);
            this.f32959c = new ECParameterSpec(EC5Util.m16731b(abstractC6005h), EC5Util.m16734e(c1384s.f5642c), c1384s.f5643d, c1384s.f5644e.intValue());
        } else {
            this.f32959c = EC5Util.m16736g(EC5Util.m16731b(c5288e.f24521a), c5288e);
        }
        try {
            try {
                abstractC8741c = C4478f0.m11895q(AbstractC8792t.m18030y(bCECPublicKey.getEncoded())).f22023b;
            } catch (IOException unused) {
                abstractC8741c = null;
            }
            this.f32961e = abstractC8741c;
        } catch (Exception unused2) {
            this.f32961e = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C1399x m16672a(BCECPrivateKey bCECPrivateKey) {
        String str;
        C5288e parameters = bCECPrivateKey.getParameters();
        if (parameters == null) {
            parameters = BouncyCastleProvider.f33728c.mo16807b();
        }
        return (!(bCECPrivateKey.getParameters() instanceof C5286c) || (str = ((C5286c) bCECPrivateKey.getParameters()).f24519f) == null) ? new C1399x(bCECPrivateKey.f32958b, new C1384s(parameters.f24521a, parameters.f24523c, parameters.f24524d, parameters.f24525e, parameters.f24522b)) : new C1399x(bCECPrivateKey.f32958b, new C1396w(AbstractC11327u0.m20577f(str), parameters.f24521a, parameters.f24523c, parameters.f24524d, parameters.f24525e, parameters.f24522b));
    }

    /* JADX INFO: renamed from: b */
    public final C12918q m16673b() {
        ProviderConfiguration providerConfiguration = this.f32960d;
        if (this.f32962f == null) {
            C5003g c5003gM16677c = ECUtils.m16677c(this.f32959c, false);
            ECParameterSpec eCParameterSpec = this.f32959c;
            int iM16748h = eCParameterSpec == null ? ECUtil.m16748h(providerConfiguration, null, this.f32958b) : ECUtil.m16748h(providerConfiguration, eCParameterSpec.getOrder(), this.f32958b);
            AbstractC8741c abstractC8741c = this.f32961e;
            try {
                this.f32962f = new C12918q(new C4469b(InterfaceC5009m.f23604C, c5003gM16677c), abstractC8741c != null ? new C13228a(iM16748h, this.f32958b, abstractC8741c, c5003gM16677c) : new C13228a(iM16748h, this.f32958b, null, c5003gM16677c), (AbstractC8804x) null, (byte[]) null);
            } catch (IOException unused) {
                return null;
            }
        }
        return this.f32962f;
    }

    @Override // g20.InterfaceC5041h
    /* JADX INFO: renamed from: c */
    public final InterfaceC8753g mo12515c(C8783q c8783q) {
        return this.f32956L.mo12515c(c8783q);
    }

    @Override // g20.InterfaceC5041h
    /* JADX INFO: renamed from: d */
    public final void mo12516d(C8783q c8783q, InterfaceC8753g interfaceC8753g) {
        this.f32956L.mo12516d(c8783q, interfaceC8753g);
    }

    @Override // g20.InterfaceC5041h
    /* JADX INFO: renamed from: e */
    public final Enumeration mo12517e() {
        return this.f32956L.f33319b.elements();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ECPrivateKey) {
            ECPrivateKey eCPrivateKey = (ECPrivateKey) obj;
            C12918q c12918qM16673b = m16673b();
            C12918q c12918qM16673b2 = eCPrivateKey instanceof BCECPrivateKey ? ((BCECPrivateKey) eCPrivateKey).m16673b() : C12918q.m22409q(eCPrivateKey.getEncoded());
            if (c12918qM16673b != null && c12918qM16673b2 != null) {
                try {
                    return AbstractC1064d.m2657r(this.f32958b.toByteArray(), eCPrivateKey.getS().toByteArray()) & AbstractC1064d.m2657r(c12918qM16673b.f47790b.getEncoded(), c12918qM16673b2.f47790b.getEncoded());
                } catch (IOException unused) {
                }
            }
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return this.f32957a;
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        if (this.f32963s == null) {
            C12918q c12918qM16673b = m16673b();
            if (c12918qM16673b == null) {
                return null;
            }
            try {
                this.f32963s = c12918qM16673b.m18007m("DER");
            } catch (IOException unused) {
                return null;
            }
        }
        return AbstractC1064d.m2647h(this.f32963s);
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    @Override // g20.InterfaceC5034a
    public final C5288e getParameters() {
        ECParameterSpec eCParameterSpec = this.f32959c;
        if (eCParameterSpec == null) {
            return null;
        }
        return EC5Util.m16735f(eCParameterSpec);
    }

    @Override // java.security.interfaces.ECKey
    public final ECParameterSpec getParams() {
        return this.f32959c;
    }

    @Override // java.security.interfaces.ECPrivateKey
    public final BigInteger getS() {
        return this.f32958b;
    }

    public final int hashCode() {
        BigInteger bigInteger = this.f32958b;
        ECParameterSpec eCParameterSpec = this.f32959c;
        return ECUtil.m16749i(bigInteger, eCParameterSpec != null ? EC5Util.m16735f(eCParameterSpec) : this.f32960d.mo16807b());
    }

    @Override // g20.InterfaceC5035b
    /* JADX INFO: renamed from: m */
    public final BigInteger mo12514m() {
        return this.f32958b;
    }

    public final String toString() {
        BigInteger bigInteger = this.f32958b;
        ECParameterSpec eCParameterSpec = this.f32959c;
        return ECUtil.m16750j("EC", bigInteger, eCParameterSpec != null ? EC5Util.m16735f(eCParameterSpec) : this.f32960d.mo16807b());
    }

    public BCECPrivateKey(String str, C1399x c1399x, BCECPublicKey bCECPublicKey, ECParameterSpec eCParameterSpec, ProviderConfiguration providerConfiguration) {
        AbstractC8741c abstractC8741c;
        this.f32957a = "EC";
        this.f32956L = new PKCS12BagAttributeCarrierImpl();
        this.f32957a = str;
        this.f32958b = c1399x.f5673c;
        this.f32960d = providerConfiguration;
        this.f32955H = c1399x;
        if (eCParameterSpec == null) {
            C1384s c1384s = c1399x.f5659b;
            AbstractC6005h abstractC6005h = c1384s.f5640a;
            AbstractC1064d.m2647h(c1384s.f5641b);
            eCParameterSpec = new ECParameterSpec(EC5Util.m16731b(abstractC6005h), EC5Util.m16734e(c1384s.f5642c), c1384s.f5643d, c1384s.f5644e.intValue());
        }
        this.f32959c = eCParameterSpec;
        try {
            abstractC8741c = C4478f0.m11895q(AbstractC8792t.m18030y(bCECPublicKey.getEncoded())).f22023b;
        } catch (IOException unused) {
            abstractC8741c = null;
        }
        this.f32961e = abstractC8741c;
    }

    public BCECPrivateKey(String str, C1399x c1399x, ProviderConfiguration providerConfiguration) {
        this.f32957a = "EC";
        this.f32956L = new PKCS12BagAttributeCarrierImpl();
        this.f32957a = str;
        this.f32958b = c1399x.f5673c;
        this.f32959c = null;
        this.f32960d = providerConfiguration;
        this.f32955H = c1399x;
    }

    public BCECPrivateKey(String str, C12918q c12918q, ProviderConfiguration providerConfiguration) {
        this.f32957a = "EC";
        this.f32956L = new PKCS12BagAttributeCarrierImpl();
        this.f32957a = str;
        this.f32960d = providerConfiguration;
        C5003g c5003gM12418q = C5003g.m12418q(c12918q.f47790b.f21997b);
        this.f32959c = EC5Util.m16737h(c5003gM12418q, EC5Util.m16739j(providerConfiguration, c5003gM12418q));
        AbstractC8792t abstractC8792tM22411s = c12918q.m22411s();
        if (abstractC8792tM22411s instanceof C8768l) {
            this.f32958b = C8768l.m17994B(abstractC8792tM22411s).m17999D();
        } else {
            C13228a c13228aM22702q = C13228a.m22702q(abstractC8792tM22411s);
            this.f32958b = c13228aM22702q.m22703r();
            this.f32961e = c13228aM22702q.m22705t();
        }
        this.f32955H = m16672a(this);
    }
}
