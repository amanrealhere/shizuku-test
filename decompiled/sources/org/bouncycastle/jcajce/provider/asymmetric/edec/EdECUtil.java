package org.bouncycastle.jcajce.provider.asymmetric.edec;

import c10.AbstractC1333b;
import f00.C4478f0;
import j10.AbstractC5989e;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.HashMap;
import p410qz.AbstractC8792t;
import p522w9.AbstractC11207nb;
import p599yz.C12918q;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
class EdECUtil {
    /* JADX INFO: renamed from: a */
    public static AbstractC1333b m16698a(PrivateKey privateKey) throws InvalidKeyException {
        if (privateKey instanceof BCXDHPrivateKey) {
            return ((BCXDHPrivateKey) privateKey).f33077a;
        }
        if (privateKey instanceof BCEdDSAPrivateKey) {
            return ((BCEdDSAPrivateKey) privateKey).f33071a;
        }
        try {
            byte[] encoded = privateKey.getEncoded();
            if (encoded == null) {
                throw new InvalidKeyException("no encoding for EdEC/XDH private key");
            }
            if (encoded.length != 0) {
                return AbstractC11207nb.m20501a(C12918q.m22409q(AbstractC8792t.m18030y(encoded)));
            }
            throw new IllegalArgumentException("privateKeyInfoData array empty");
        } catch (Exception e2) {
            throw new InvalidKeyException(AbstractC8471a.m17565z(e2, new StringBuilder("cannot identify EdEC/XDH private key: ")));
        }
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC1333b m16699b(PublicKey publicKey) throws InvalidKeyException {
        if (publicKey instanceof BCXDHPublicKey) {
            return ((BCXDHPublicKey) publicKey).f33082a;
        }
        if (publicKey instanceof BCEdDSAPublicKey) {
            return ((BCEdDSAPublicKey) publicKey).f33076a;
        }
        try {
            byte[] encoded = publicKey.getEncoded();
            if (encoded == null) {
                throw new InvalidKeyException("no encoding for EdEC/XDH public key");
            }
            HashMap map = AbstractC5989e.f26837a;
            if (encoded.length != 0) {
                return AbstractC5989e.m13700a(C4478f0.m11895q(AbstractC8792t.m18030y(encoded)));
            }
            throw new IllegalArgumentException("keyInfoData array empty");
        } catch (Exception e2) {
            throw new InvalidKeyException(AbstractC8471a.m17565z(e2, new StringBuilder("cannot identify EdEC/XDH public key: ")));
        }
    }
}
