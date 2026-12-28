package org.bouncycastle.jcajce.provider.asymmetric.util;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import c10.AbstractC1348g;
import c10.C1379q0;
import c10.C1385s0;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.ocr.MOCRLang;
import h00.InterfaceC5261t;
import h00.InterfaceC5262u;
import j00.C5975a;
import j00.C5976b;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Hashtable;
import javax.crypto.KeyAgreementSpi;
import javax.crypto.SecretKey;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.SecretKeySpec;
import p10.InterfaceC8104a;
import p257k3.AbstractC6317a;
import p410qz.C8783q;
import p536wz.InterfaceC11575d;
import p599yz.InterfaceC12916o;
import q00.C8483m;
import s10.InterfaceC9389a;
import t10.InterfaceC9705c;
import tz.InterfaceC9928a;
import v10.InterfaceC10639a;
import w10.InterfaceC10920b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseAgreementSpi extends KeyAgreementSpi {

    /* JADX INFO: renamed from: d */
    public static final HashMap f33295d;

    /* JADX INFO: renamed from: e */
    public static final HashMap f33296e;

    /* JADX INFO: renamed from: f */
    public static final Hashtable f33297f;

    /* JADX INFO: renamed from: g */
    public static final Hashtable f33298g;

    /* JADX INFO: renamed from: a */
    public final String f33299a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC5261t f33300b;

    /* JADX INFO: renamed from: c */
    public byte[] f33301c;

    static {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        f33295d = map2;
        HashMap map3 = new HashMap();
        f33296e = map3;
        Hashtable hashtable = new Hashtable();
        f33297f = hashtable;
        Hashtable hashtable2 = new Hashtable();
        f33298g = hashtable2;
        map2.put("DES", 64);
        map2.put("DESEDE", 192);
        map2.put("BLOWFISH", 128);
        map2.put("AES", 256);
        map2.put(InterfaceC11575d.f44795w.m18019E(), 128);
        map2.put(InterfaceC11575d.f44715F.m18019E(), 192);
        map2.put(InterfaceC11575d.f44733O.m18019E(), 256);
        map2.put(InterfaceC11575d.f44797x.m18019E(), 128);
        map2.put(InterfaceC11575d.f44717G.m18019E(), 192);
        C8783q c8783q = InterfaceC11575d.f44735P;
        map2.put(c8783q.m18019E(), 256);
        map2.put(InterfaceC11575d.f44801z.m18019E(), 128);
        map2.put(InterfaceC11575d.f44721I.m18019E(), 192);
        map2.put(InterfaceC11575d.f44739R.m18019E(), 256);
        map2.put(InterfaceC11575d.f44799y.m18019E(), 128);
        map2.put(InterfaceC11575d.f44719H.m18019E(), 192);
        map2.put(InterfaceC11575d.f44737Q.m18019E(), 256);
        C8783q c8783q2 = InterfaceC11575d.f44705A;
        map2.put(c8783q2.m18019E(), 128);
        map2.put(InterfaceC11575d.f44723J.m18019E(), 192);
        map2.put(InterfaceC11575d.f44741S.m18019E(), 256);
        C8783q c8783q3 = InterfaceC11575d.f44709C;
        map2.put(c8783q3.m18019E(), 128);
        map2.put(InterfaceC11575d.f44727L.m18019E(), 192);
        map2.put(InterfaceC11575d.f44745U.m18019E(), 256);
        map2.put(InterfaceC11575d.f44707B.m18019E(), 128);
        map2.put(InterfaceC11575d.f44725K.m18019E(), 192);
        map2.put(InterfaceC11575d.f44743T.m18019E(), 256);
        C8783q c8783q4 = InterfaceC10639a.f42511d;
        map2.put(c8783q4.m18019E(), 128);
        C8783q c8783q5 = InterfaceC10639a.f42512e;
        map2.put(c8783q5.m18019E(), 192);
        C8783q c8783q6 = InterfaceC10639a.f42513f;
        map2.put(c8783q6.m18019E(), 256);
        C8783q c8783q7 = InterfaceC9389a.f38697c;
        map2.put(c8783q7.m18019E(), 128);
        C8783q c8783q8 = InterfaceC12916o.f47725J1;
        map2.put(c8783q8.m18019E(), 192);
        C8783q c8783q9 = InterfaceC12916o.f47773m1;
        map2.put(c8783q9.m18019E(), 192);
        C8783q c8783q10 = InterfaceC10920b.f43522b;
        map2.put(c8783q10.m18019E(), 64);
        C8783q c8783q11 = InterfaceC9928a.f40637e;
        map2.put(c8783q11.m18019E(), 256);
        map2.put(InterfaceC9928a.f40635c.m18019E(), 256);
        map2.put(InterfaceC9928a.f40636d.m18019E(), 256);
        C8783q c8783q12 = InterfaceC12916o.f47779s1;
        map2.put(c8783q12.m18019E(), Integer.valueOf(MOCRLang.GURMUKHI));
        C8783q c8783q13 = InterfaceC12916o.f47781u1;
        map2.put(c8783q13.m18019E(), 256);
        C8783q c8783q14 = InterfaceC12916o.f47782v1;
        map2.put(c8783q14.m18019E(), 384);
        C8783q c8783q15 = InterfaceC12916o.f47783w1;
        map2.put(c8783q15.m18019E(), 512);
        map.put("DESEDE", c8783q9);
        map.put("AES", c8783q);
        C8783q c8783q16 = InterfaceC10639a.f42510c;
        map.put("CAMELLIA", c8783q16);
        C8783q c8783q17 = InterfaceC9389a.f38695a;
        map.put("SEED", c8783q17);
        map.put("DES", c8783q10);
        map3.put(InterfaceC9705c.f40048e.m18019E(), "CAST5");
        map3.put(InterfaceC9705c.f40049f.m18019E(), "IDEA");
        map3.put(InterfaceC9705c.f40050g.m18019E(), "Blowfish");
        map3.put(InterfaceC9705c.f40051h.m18019E(), "Blowfish");
        map3.put(InterfaceC9705c.f40052i.m18019E(), "Blowfish");
        map3.put(InterfaceC9705c.f40053j.m18019E(), "Blowfish");
        map3.put(InterfaceC10920b.f43521a.m18019E(), "DES");
        map3.put(c8783q10.m18019E(), "DES");
        map3.put(InterfaceC10920b.f43524d.m18019E(), "DES");
        map3.put(InterfaceC10920b.f43523c.m18019E(), "DES");
        map3.put(InterfaceC10920b.f43525e.m18019E(), "DESede");
        map3.put(c8783q9.m18019E(), "DESede");
        map3.put(c8783q8.m18019E(), "DESede");
        map3.put(InterfaceC12916o.f47726K1.m18019E(), "RC2");
        map3.put(c8783q12.m18019E(), "HmacSHA1");
        map3.put(InterfaceC12916o.f47780t1.m18019E(), "HmacSHA224");
        map3.put(c8783q13.m18019E(), "HmacSHA256");
        map3.put(c8783q14.m18019E(), "HmacSHA384");
        map3.put(c8783q15.m18019E(), "HmacSHA512");
        map3.put(InterfaceC10639a.f42508a.m18019E(), "Camellia");
        map3.put(InterfaceC10639a.f42509b.m18019E(), "Camellia");
        map3.put(c8783q16.m18019E(), "Camellia");
        map3.put(c8783q4.m18019E(), "Camellia");
        map3.put(c8783q5.m18019E(), "Camellia");
        map3.put(c8783q6.m18019E(), "Camellia");
        map3.put(c8783q7.m18019E(), "SEED");
        map3.put(c8783q17.m18019E(), "SEED");
        map3.put(InterfaceC9389a.f38696b.m18019E(), "SEED");
        map3.put(c8783q11.m18019E(), "GOST28147");
        map3.put(c8783q2.m18019E(), "AES");
        map3.put(c8783q3.m18019E(), "AES");
        map3.put(c8783q3.m18019E(), "AES");
        hashtable.put("DESEDE", c8783q9);
        hashtable.put("AES", c8783q);
        hashtable.put("DES", c8783q10);
        hashtable2.put("DES", "DES");
        hashtable2.put("DESEDE", "DES");
        hashtable2.put(c8783q10.m18019E(), "DES");
        hashtable2.put(c8783q9.m18019E(), "DES");
        hashtable2.put(c8783q8.m18019E(), "DES");
    }

    public BaseAgreementSpi(String str, InterfaceC5261t interfaceC5261t) {
        this.f33299a = str;
        this.f33300b = interfaceC5261t;
    }

    /* JADX INFO: renamed from: a */
    public abstract byte[] mo16660a();

    /* JADX INFO: renamed from: b */
    public abstract void mo16661b(Key key, AlgorithmParameterSpec algorithmParameterSpec);

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: c */
    public final byte[] m16725c(byte[] bArr, String str, int i11) throws NoSuchAlgorithmException {
        InterfaceC5262u c1379q0;
        InterfaceC5261t interfaceC5261t = this.f33300b;
        if (interfaceC5261t == null) {
            if (i11 <= 0) {
                return bArr;
            }
            int i12 = i11 / 8;
            byte[] bArr2 = new byte[i12];
            System.arraycopy(bArr, 0, bArr2, 0, i12);
            AbstractC1064d.m2646g(bArr);
            return bArr2;
        }
        if (i11 < 0) {
            throw new NoSuchAlgorithmException(AbstractC2834b.m8492i("unknown algorithm encountered: ", str));
        }
        int i13 = i11 / 8;
        byte[] bArr3 = new byte[i13];
        if (!(interfaceC5261t instanceof C5976b)) {
            c1379q0 = interfaceC5261t instanceof C8483m ? new C1379q0(bArr, false, null, this.f33301c) : new C1385s0(bArr, this.f33301c);
        } else {
            if (str == null) {
                throw new NoSuchAlgorithmException("algorithm OID is null");
            }
            C8783q c8783qM18016L = C8783q.m18016L(str);
            if (c8783qM18016L == null) {
                throw new NoSuchAlgorithmException("no OID for algorithm: ".concat(str));
            }
            byte[] bArr4 = this.f33301c;
            C5975a c5975a = new C5975a();
            c5975a.f26809a = c8783qM18016L;
            c5975a.f26810b = i11;
            c5975a.f26811c = bArr;
            c5975a.f26812d = bArr4;
            c1379q0 = c5975a;
        }
        interfaceC5261t.mo535f(c1379q0);
        interfaceC5261t.mo537h(i13, bArr3);
        AbstractC1064d.m2646g(bArr);
        return bArr3;
    }

    @Override // javax.crypto.KeyAgreementSpi
    public int engineGenerateSecret(byte[] bArr, int i11) throws ShortBufferException {
        byte[] bArrEngineGenerateSecret = engineGenerateSecret();
        if (bArr.length - i11 >= bArrEngineGenerateSecret.length) {
            System.arraycopy(bArrEngineGenerateSecret, 0, bArr, i11, bArrEngineGenerateSecret.length);
            return bArrEngineGenerateSecret.length;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f33299a);
        sb2.append(" key agreement: need ");
        throw new ShortBufferException(AbstractC6317a.m14169m(sb2, bArrEngineGenerateSecret.length, " bytes"));
    }

    @Override // javax.crypto.KeyAgreementSpi
    public void engineInit(Key key, SecureRandom secureRandom) throws InvalidKeyException {
        try {
            mo16661b(key, null);
        } catch (InvalidAlgorithmParameterException e2) {
            throw new InvalidKeyException(e2.getMessage());
        }
    }

    @Override // javax.crypto.KeyAgreementSpi
    public final void engineInit(Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) {
        mo16661b(key, algorithmParameterSpec);
    }

    @Override // javax.crypto.KeyAgreementSpi
    public SecretKey engineGenerateSecret(String str) throws NoSuchAlgorithmException {
        int iIntValue;
        String strM2680h = AbstractC1071k.m2680h(str);
        Hashtable hashtable = f33297f;
        String strM18019E = hashtable.containsKey(strM2680h) ? ((C8783q) hashtable.get(strM2680h)).m18019E() : str;
        if (strM18019E.indexOf(91) > 0) {
            iIntValue = Integer.parseInt(strM18019E.substring(strM18019E.indexOf(91) + 1, strM18019E.indexOf(93)));
        } else {
            String strM2680h2 = AbstractC1071k.m2680h(strM18019E);
            HashMap map = f33295d;
            iIntValue = !map.containsKey(strM2680h2) ? -1 : ((Integer) map.get(strM2680h2)).intValue();
        }
        byte[] bArrM16725c = m16725c(mo16660a(), strM18019E, iIntValue);
        if (str.indexOf(91) > 0) {
            str = str.substring(0, str.indexOf(91));
        } else if (str.startsWith(InterfaceC11575d.f44793v.m18019E())) {
            str = "AES";
        } else if (str.startsWith(InterfaceC8104a.f34273b.m18019E())) {
            str = "Serpent";
        } else {
            String str2 = (String) f33296e.get(AbstractC1071k.m2680h(str));
            if (str2 != null) {
                str = str2;
            }
        }
        if (f33298g.containsKey(str)) {
            AbstractC1348g.m3050c(bArrM16725c);
        }
        return new SecretKeySpec(bArrM16725c, str);
    }

    @Override // javax.crypto.KeyAgreementSpi
    public byte[] engineGenerateSecret() {
        if (this.f33300b != null) {
            byte[] bArrMo16660a = mo16660a();
            try {
                return m16725c(bArrMo16660a, null, bArrMo16660a.length * 8);
            } catch (NoSuchAlgorithmException e2) {
                throw AbstractC1064d.m2614B(e2, e2.getMessage());
            }
        }
        return mo16660a();
    }
}
