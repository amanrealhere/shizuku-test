package p257k3;

import android.content.Context;
import android.graphics.Rect;
import androidx.recyclerview.widget.RecyclerView;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import h00.InterfaceC5238g;
import i40.C5642c;
import java.security.Key;
import kotlin.jvm.internal.C6410o;
import kotlin.jvm.internal.C6417v;
import l00.C6506q;
import l00.C6512w;
import l00.C6514y;
import mc.AbstractC7245b;
import mc.C7244a;
import o40.C7817c;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import p099dq.AbstractC4012c;
import p224iv.InterfaceC5856t;
import p410qz.C8783q;

/* JADX INFO: renamed from: k3.a */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC6317a {
    /* JADX INFO: renamed from: A */
    public static int m14153A(int i11, int i12, int i13, int i14, int i15) {
        return C6512w.m14488n(i11 + i12 + i13, i14) + i15;
    }

    /* JADX INFO: renamed from: B */
    public static void m14154B(BouncyCastleProvider bouncyCastleProvider, C8783q c8783q) {
        bouncyCastleProvider.mo16805g(c8783q, new C7817c(C7817c.f32636c));
    }

    /* JADX INFO: renamed from: C */
    public static int m14155C(int i11, int i12, int i13, int i14) {
        return C6514y.m14505n(i11 + i12, i13) + i14;
    }

    /* JADX INFO: renamed from: D */
    public static int m14156D(int i11, int i12, int i13, int i14, int i15) {
        return C6514y.m14505n(i11 + i12 + i13, i14) + i15;
    }

    /* JADX INFO: renamed from: a */
    public static int m14157a(int i11, int i12, int i13, int i14) {
        return C6506q.m14470q(i11 + i12 + i13, i14);
    }

    /* JADX INFO: renamed from: b */
    public static int m14158b(int i11, int i12, int i13, int i14, int i15) {
        int i16 = i11 + i12 + i13;
        return ((i16 >>> (32 - i14)) | (i16 << i14)) + i15;
    }

    /* JADX INFO: renamed from: c */
    public static int m14159c(int i11, int i12, String str) {
        return (str.hashCode() + i11) * i12;
    }

    /* JADX INFO: renamed from: d */
    public static int m14160d(Context context, int i11, int i12) {
        return context.getResources().getDimensionPixelSize(i11) + i12;
    }

    /* JADX INFO: renamed from: e */
    public static InterfaceC5856t m14161e(Class cls, String str, String str2, int i11, C6417v c6417v) {
        return c6417v.mo14292g(new C6410o(cls, str, str2, i11));
    }

    /* JADX INFO: renamed from: f */
    public static String m14162f(int i11, int i12, String str) {
        return str.substring(i12, str.length() - i11);
    }

    /* JADX INFO: renamed from: g */
    public static String m14163g(int i11, int i12, String str, String str2) {
        return str + i11 + str2 + i12;
    }

    /* JADX INFO: renamed from: h */
    public static String m14164h(Rect rect, String str) {
        return str + rect;
    }

    /* JADX INFO: renamed from: i */
    public static String m14165i(RecyclerView recyclerView, StringBuilder sb2) {
        sb2.append(recyclerView.m1780G());
        return sb2.toString();
    }

    /* JADX INFO: renamed from: j */
    public static String m14166j(InterfaceC5238g interfaceC5238g, String str) {
        return str.concat(interfaceC5238g.getClass().getName());
    }

    /* JADX INFO: renamed from: k */
    public static String m14167k(String str, String str2, String str3, int i11, int i12) {
        return str + i11 + str2 + i12 + str3;
    }

    /* JADX INFO: renamed from: l */
    public static String m14168l(String str, String str2, ConfigurableProvider configurableProvider, String str3, String str4) {
        configurableProvider.mo16803e(str3, str.concat(str2));
        return str.concat(str4);
    }

    /* JADX INFO: renamed from: m */
    public static String m14169m(StringBuilder sb2, int i11, String str) {
        sb2.append(i11);
        sb2.append(str);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: n */
    public static String m14170n(StringBuilder sb2, String str, String str2, String str3) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: o */
    public static String m14171o(Key key, StringBuilder sb2, String str) {
        sb2.append(key.getClass());
        sb2.append(str);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: p */
    public static StringBuilder m14172p(String str, String str2, ConfigurableProvider configurableProvider, String str3, String str4) {
        configurableProvider.mo16803e(str3, str.concat(str2));
        return new StringBuilder(str4);
    }

    /* JADX INFO: renamed from: q */
    public static StringBuilder m14173q(StringBuilder sb2, C8783q c8783q, ConfigurableProvider configurableProvider, String str, String str2) {
        sb2.append(c8783q);
        configurableProvider.mo16803e(sb2.toString(), str);
        return new StringBuilder(str2);
    }

    /* JADX INFO: renamed from: r */
    public static StringBuilder m14174r(ConfigurableProvider configurableProvider, String str, String str2, String str3) {
        configurableProvider.mo16803e(str, str2);
        return new StringBuilder(str3);
    }

    /* JADX INFO: renamed from: s */
    public static void m14175s(Exception exc, String str, String str2) {
        Log.m6502b(str2, str + exc);
    }

    /* JADX INFO: renamed from: t */
    public static void m14176t(String str, String str2, String str3, Exception exc) {
        AbstractC4012c.m11452d(str3, str + str2, exc);
    }

    /* JADX INFO: renamed from: u */
    public static void m14177u(String str, String str2, String str3, Throwable th2) {
        AbstractC4012c.m11452d(str3, str + str2, th2);
    }

    /* JADX INFO: renamed from: v */
    public static void m14178v(StringBuilder sb2, int i11, String str, int i12, String str2) {
        sb2.append(i11);
        sb2.append(str);
        sb2.append(i12);
        sb2.append(str2);
    }

    /* JADX INFO: renamed from: w */
    public static void m14179w(StringBuilder sb2, C8783q c8783q, ConfigurableProvider configurableProvider, String str) {
        sb2.append(c8783q);
        configurableProvider.mo16803e(sb2.toString(), str);
    }

    /* JADX INFO: renamed from: x */
    public static void m14180x(C7244a c7244a, C7244a c7244a2, C7244a c7244a3, C7244a c7244a4, C7244a c7244a5) {
        AbstractC7245b.m15584a(c7244a);
        AbstractC7245b.m15584a(c7244a2);
        AbstractC7245b.m15584a(c7244a3);
        AbstractC7245b.m15584a(c7244a4);
        AbstractC7245b.m15584a(c7244a5);
    }

    /* JADX INFO: renamed from: y */
    public static void m14181y(BouncyCastleProvider bouncyCastleProvider, C8783q c8783q) {
        bouncyCastleProvider.mo16805g(c8783q, new C5642c(C5642c.f25724c));
    }

    /* JADX INFO: renamed from: z */
    public static int m14182z(int i11, int i12, int i13, int i14) {
        return C6512w.m14488n(i11 + i12, i13) + i14;
    }
}
