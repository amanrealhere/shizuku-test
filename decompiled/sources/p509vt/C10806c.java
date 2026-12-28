package p509vt;

import android.content.Context;
import android.graphics.Path;
import android.text.TextUtils;
import androidx.preference.EditTextPreference;
import androidx.preference.Preference;
import b50.AbstractC1064d;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import com.sec.spac.shaded.google.protobuf.InterfaceC3475m0;
import d20.InterfaceC3822b;
import java.security.AlgorithmParameters;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.cert.CertificateFactory;
import java.util.HashMap;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.SecretKeyFactory;
import md.C7247b;
import md.C7253h;
import md.C7256k;
import p303m5.InterfaceC7186q;
import p438s1.InterfaceC9388a;
import p511vw.InterfaceC10841r;
import p525wd.C11444d;
import p545x9.AbstractC11829o7;
import p578y9.InterfaceC12455ig;
import p621zt.InterfaceC13183a;
import sc.C9450q;
import sc.InterfaceC9435b;
import td.C9789d;

/* JADX INFO: renamed from: vt.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C10806c implements InterfaceC13183a, InterfaceC3822b, InterfaceC9435b, InterfaceC7186q, InterfaceC10841r, InterfaceC9388a, InterfaceC12455ig, InterfaceC3475m0 {

    /* JADX INFO: renamed from: b */
    public static C10806c f43110b;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f43111a;

    public /* synthetic */ C10806c(byte b9, int i11) {
        this.f43111a = i11;
    }

    /* JADX INFO: renamed from: b */
    public static int m20143b(int i11, int i12, int i13) {
        int i14 = 1;
        while (i13 >= 32) {
            i14 = (int) ((((SeslTokenColorPrimitives.basic_token_gray_white & ((long) (i12 * i14))) * ((long) i11)) + ((long) i14)) >>> 32);
            i13 -= 32;
        }
        if (i13 <= 0) {
            return i14;
        }
        return (int) ((((SeslTokenColorPrimitives.basic_token_gray_white & ((long) ((i12 * i14) & ((-1) >>> (-i13))))) * ((long) i11)) + ((long) i14)) >>> i13);
    }

    /* JADX INFO: renamed from: e */
    public static Path m20144e(float f11, float f12, float f13, float f14) {
        Path path = new Path();
        path.moveTo(f11, f12);
        path.lineTo(f13, f14);
        return path;
    }

    @Override // d20.InterfaceC3822b
    /* JADX INFO: renamed from: A */
    public KeyFactory mo11170A(String str) {
        return KeyFactory.getInstance(str);
    }

    @Override // d20.InterfaceC3822b
    /* JADX INFO: renamed from: a */
    public Signature mo11171a(String str) {
        return Signature.getInstance(str);
    }

    @Override // p303m5.InterfaceC7186q
    /* JADX INFO: renamed from: c */
    public CharSequence mo11422c(Preference preference) {
        EditTextPreference editTextPreference = (EditTextPreference) preference;
        return TextUtils.isEmpty(editTextPreference.f2532W2) ? editTextPreference.f2565a.getString(R.string.not_set) : editTextPreference.f2532W2;
    }

    @Override // d20.InterfaceC3822b
    /* JADX INFO: renamed from: d */
    public MessageDigest mo11172d(String str) {
        return MessageDigest.getInstance(str);
    }

    @Override // d20.InterfaceC3822b
    /* JADX INFO: renamed from: k */
    public Cipher mo11173k(String str) {
        return Cipher.getInstance(str);
    }

    @Override // p578y9.InterfaceC12455ig
    /* JADX INFO: renamed from: m */
    public Object mo11426m(Object obj) {
        return ((C11444d) obj).m10007e();
    }

    @Override // d20.InterfaceC3822b
    /* JADX INFO: renamed from: q */
    public Mac mo11174q(String str) {
        return Mac.getInstance(str);
    }

    @Override // p621zt.InterfaceC13183a, p324nn.InterfaceC7564b
    public void run() {
    }

    @Override // d20.InterfaceC3822b
    /* JADX INFO: renamed from: s */
    public SecureRandom mo11175s() {
        return SecureRandom.getInstance("DEFAULT");
    }

    public String toString() {
        switch (this.f43111a) {
            case 2:
                return "EmptyAction";
            case 18:
                return "REMOVE_FROZEN";
            default:
                return super.toString();
        }
    }

    @Override // d20.InterfaceC3822b
    /* JADX INFO: renamed from: v */
    public CertificateFactory mo11176v(String str) {
        return CertificateFactory.getInstance(str);
    }

    @Override // sc.InterfaceC9435b
    /* JADX INFO: renamed from: w */
    public Object mo11427w(C9450q c9450q) {
        switch (this.f43111a) {
            case 8:
                return new C7247b(0);
            case 11:
                return new C7256k((Context) c9450q.mo18602a(Context.class));
            default:
                return new C9789d((C7253h) c9450q.mo18602a(C7253h.class));
        }
    }

    @Override // d20.InterfaceC3822b
    /* JADX INFO: renamed from: x */
    public AlgorithmParameters mo11177x(String str) {
        return AlgorithmParameters.getInstance(str);
    }

    @Override // d20.InterfaceC3822b
    /* JADX INFO: renamed from: y */
    public SecretKeyFactory mo11178y(String str) {
        return SecretKeyFactory.getInstance(str);
    }

    public C10806c(int i11) {
        int i12;
        this.f43111a = 19;
        HashMap map = new HashMap();
        int i13 = i11 - 2;
        int iM2645f = AbstractC1064d.m2645f(i13);
        int iM21141j = AbstractC11829o7.m21141j(-i11);
        for (int i14 = 1; i14 < iM2645f; i14++) {
            int i15 = 1 << (i14 - 1);
            if (i15 >= 64 && !map.containsKey(Integer.valueOf(i15))) {
                map.put(Integer.valueOf(i15), Integer.valueOf(m20143b(i11, iM21141j, i15)));
            }
            int i16 = 1 << i14;
            if ((i13 & i16) != 0 && (i12 = (i16 - 1) & i13) >= 64 && !map.containsKey(Integer.valueOf(i12))) {
                map.put(Integer.valueOf(i12), Integer.valueOf(m20143b(i11, iM21141j, i12)));
            }
        }
    }
}
