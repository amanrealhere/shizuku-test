package q00;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Pair;
import com.samsung.android.ocr.MOCRLog;
import d30.C3849d;
import io.grpc.internal.PickFirstLoadBalancerProvider;
import io.grpc.util.SecretRoundRobinLoadBalancerProvider$Provider;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.ServiceConfigurationError;
import kotlin.jvm.internal.AbstractC6405j;
import p410qz.AbstractC8801w;
import p410qz.C8783q;
import p450t0.C9629d;
import p474u9.C10088d;
import p578y9.AbstractC12493l0;
import p594yr.C12872w;
import p594yr.C12875z;
import u30.C10018a;

/* JADX INFO: renamed from: q00.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC8471a {
    /* JADX INFO: renamed from: A */
    public static void m17536A(StringBuilder sb2, int i11, String str, String str2, String str3) {
        sb2.append(i11);
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        C9629d.m18757O(sb2.toString());
        throw null;
    }

    /* JADX INFO: renamed from: B */
    public static void m17537B(HashMap map, C8783q c8783q) {
        map.put(c8783q, new C10018a(24));
    }

    /* JADX INFO: renamed from: C */
    public static void m17538C(HashMap map, C8783q c8783q) {
        map.put(c8783q, new C10018a(27));
    }

    /* JADX INFO: renamed from: D */
    public static void m17539D(HashMap map, C8783q c8783q) {
        map.put(c8783q, new C10018a(29));
    }

    /* JADX INFO: renamed from: a */
    public static int m17540a(int i11, int i12, int i13, int i14) {
        return ((i11 * i12) + i13) * i14;
    }

    /* JADX INFO: renamed from: b */
    public static int m17541b(int i11, int i12, List list) {
        return (list.hashCode() + i11) * i12;
    }

    /* JADX INFO: renamed from: c */
    public static int m17542c(Parcelable.Creator creator, Parcel parcel, ArrayList arrayList, int i11, int i12) {
        arrayList.add(creator.createFromParcel(parcel));
        return i11 + i12;
    }

    /* JADX INFO: renamed from: d */
    public static long m17543d(long j11, long j12, long j13, long j14) {
        return (j11 * j12) + j13 + j14;
    }

    /* JADX INFO: renamed from: e */
    public static Character m17544e(Boolean bool, Boolean bool2, C3849d c3849d, Character ch2, char c11) {
        c3849d.put(ch2, new Pair(bool, bool2));
        return Character.valueOf(c11);
    }

    /* JADX INFO: renamed from: f */
    public static String m17545f(int i11, String str) {
        return str + i11;
    }

    /* JADX INFO: renamed from: g */
    public static String m17546g(int i11, String str, String str2) {
        return str + i11 + str2;
    }

    /* JADX INFO: renamed from: h */
    public static String m17547h(long j11, String str) {
        return str + j11;
    }

    /* JADX INFO: renamed from: i */
    public static String m17548i(Exception exc, StringBuilder sb2) {
        sb2.append(exc.toString());
        return sb2.toString();
    }

    /* JADX INFO: renamed from: j */
    public static String m17549j(String str, String str2, List list) {
        return str + list + str2;
    }

    /* JADX INFO: renamed from: k */
    public static String m17550k(StringBuilder sb2, String str, char c11) {
        sb2.append(str);
        sb2.append(c11);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: l */
    public static String m17551l(StringBuilder sb2, List list, char c11) {
        sb2.append(list);
        sb2.append(c11);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: m */
    public static String m17552m(AbstractC8801w abstractC8801w, StringBuilder sb2) {
        sb2.append(abstractC8801w.size());
        return sb2.toString();
    }

    /* JADX INFO: renamed from: n */
    public static StringBuilder m17553n(String str, String str2) {
        AbstractC6405j.m14277e(str, str2);
        return new StringBuilder();
    }

    /* JADX INFO: renamed from: o */
    public static StringBuilder m17554o(String str, String str2, String str3, String str4) {
        MOCRLog.m8464d(str3, str + str2);
        return new StringBuilder(str4);
    }

    /* JADX INFO: renamed from: p */
    public static StringBuilder m17555p(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
        sb2.append(str5);
        return sb2;
    }

    /* JADX INFO: renamed from: q */
    public static HashMap m17556q(Class cls, C10088d c10088d) {
        HashMap map = new HashMap();
        map.put(cls, c10088d);
        return map;
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ Iterator m17557r() {
        try {
            return Arrays.asList(new SecretRoundRobinLoadBalancerProvider$Provider(), new C12872w(), new C12875z(), new PickFirstLoadBalancerProvider()).iterator();
        } catch (Throwable th2) {
            throw new ServiceConfigurationError(th2.getMessage(), th2);
        }
    }

    /* JADX INFO: renamed from: s */
    public static Iterator m17558s(Parcel parcel, List list) {
        parcel.writeInt(list.size());
        return list.iterator();
    }

    /* JADX INFO: renamed from: t */
    public static Map m17559t(HashMap map) {
        return Collections.unmodifiableMap(new HashMap(map));
    }

    /* JADX INFO: renamed from: u */
    public static void m17560u(int i11, int i12, int i13, int i14, int i15) {
        AbstractC12493l0.m22005a(i11);
        AbstractC12493l0.m22005a(i12);
        AbstractC12493l0.m22005a(i13);
        AbstractC12493l0.m22005a(i14);
        AbstractC12493l0.m22005a(i15);
    }

    /* JADX INFO: renamed from: v */
    public static void m17561v(StringBuilder sb2, int i11, String str, String str2, String str3) {
        sb2.append(i11);
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
    }

    /* JADX INFO: renamed from: w */
    public static void m17562w(HashMap map, C8783q c8783q) {
        map.put(c8783q, new C10018a(13));
    }

    /* JADX INFO: renamed from: x */
    public static void m17563x(C8783q c8783q, String str, String str2, String str3, String str4) {
        c8783q.m18018B(str);
        c8783q.m18018B(str2);
        c8783q.m18018B(str3);
        c8783q.m18018B(str4);
    }

    /* JADX INFO: renamed from: y */
    public static byte[] m17564y(Charset charset, String str, String str2, Charset charset2, String str3) {
        AbstractC6405j.m14277e(charset, str);
        byte[] bytes = str2.getBytes(charset2);
        AbstractC6405j.m14277e(bytes, str3);
        return bytes;
    }

    /* JADX INFO: renamed from: z */
    public static String m17565z(Exception exc, StringBuilder sb2) {
        sb2.append(exc.getMessage());
        return sb2.toString();
    }
}
