package cd;

import bd.C1114j;
import com.google.gson.JsonElement;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.DateTimeParameter;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URL;
import java.util.BitSet;
import java.util.Currency;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: cd.r1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1679r1 {

    /* JADX INFO: renamed from: A */
    public static final C1646g1 f6668A;

    /* JADX INFO: renamed from: B */
    public static final C1646g1 f6669B;

    /* JADX INFO: renamed from: C */
    public static final C1690x f6670C;

    /* JADX INFO: renamed from: D */
    public static final C1646g1 f6671D;

    /* JADX INFO: renamed from: E */
    public static final C1646g1 f6672E;

    /* JADX INFO: renamed from: F */
    public static final C1650i f6673F;

    /* JADX INFO: renamed from: a */
    public static final C1646g1 f6674a = new C1646g1(0, Class.class, new C1689w0().m22565a());

    /* JADX INFO: renamed from: b */
    public static final C1646g1 f6675b = new C1646g1(0, BitSet.class, new C1643f1().m22565a());

    /* JADX INFO: renamed from: c */
    public static final C1658k1 f6676c;

    /* JADX INFO: renamed from: d */
    public static final C1649h1 f6677d;

    /* JADX INFO: renamed from: e */
    public static final C1649h1 f6678e;

    /* JADX INFO: renamed from: f */
    public static final C1649h1 f6679f;

    /* JADX INFO: renamed from: g */
    public static final C1649h1 f6680g;

    /* JADX INFO: renamed from: h */
    public static final C1646g1 f6681h;

    /* JADX INFO: renamed from: i */
    public static final C1646g1 f6682i;

    /* JADX INFO: renamed from: j */
    public static final C1646g1 f6683j;

    /* JADX INFO: renamed from: k */
    public static final C1672p0 f6684k;

    /* JADX INFO: renamed from: l */
    public static final C1675q0 f6685l;

    /* JADX INFO: renamed from: m */
    public static final C1673p1 f6686m;

    /* JADX INFO: renamed from: n */
    public static final C1673p1 f6687n;

    /* JADX INFO: renamed from: o */
    public static final C1673p1 f6688o;

    /* JADX INFO: renamed from: p */
    public static final C1673p1 f6689p;

    /* JADX INFO: renamed from: q */
    public static final C1649h1 f6690q;

    /* JADX INFO: renamed from: r */
    public static final C1646g1 f6691r;

    /* JADX INFO: renamed from: s */
    public static final C1646g1 f6692s;

    /* JADX INFO: renamed from: t */
    public static final C1646g1 f6693t;

    /* JADX INFO: renamed from: u */
    public static final C1646g1 f6694u;

    /* JADX INFO: renamed from: v */
    public static final C1646g1 f6695v;

    /* JADX INFO: renamed from: w */
    public static final C1646g1 f6696w;

    /* JADX INFO: renamed from: x */
    public static final C1646g1 f6697x;

    /* JADX INFO: renamed from: y */
    public static final C1646g1 f6698y;

    /* JADX INFO: renamed from: z */
    public static final C1646g1 f6699z;

    static {
        C1655j1 c1655j1 = new C1655j1();
        f6676c = new C1658k1();
        f6677d = new C1649h1(Boolean.TYPE, Boolean.class, c1655j1);
        f6678e = new C1649h1(Byte.TYPE, Byte.class, new C1661l1());
        f6679f = new C1649h1(Short.TYPE, Short.class, new C1664m1());
        f6680g = new C1649h1(Integer.TYPE, Integer.class, new C1667n1());
        f6681h = new C1646g1(0, AtomicInteger.class, new C1670o1().m22565a());
        f6682i = new C1646g1(0, AtomicBoolean.class, new C1663m0().m22565a());
        f6683j = new C1646g1(0, AtomicIntegerArray.class, new C1666n0().m22565a());
        f6684k = new C1672p0();
        f6685l = new C1675q0();
        f6686m = new C1673p1(1, false);
        f6687n = new C1673p1(1, true);
        f6688o = new C1673p1(0, false);
        f6689p = new C1673p1(0, true);
        f6690q = new C1649h1(Character.TYPE, Character.class, new C1678r0());
        C1681s0 c1681s0 = new C1681s0();
        f6691r = new C1646g1(0, BigDecimal.class, new C1683t0());
        f6692s = new C1646g1(0, BigInteger.class, new C1685u0());
        f6693t = new C1646g1(0, C1114j.class, new C1687v0());
        f6694u = new C1646g1(0, String.class, c1681s0);
        f6695v = new C1646g1(0, StringBuilder.class, new C1691x0());
        f6696w = new C1646g1(0, StringBuffer.class, new C1693y0());
        f6697x = new C1646g1(0, URL.class, new C1695z0());
        f6698y = new C1646g1(0, URI.class, new C1628a1());
        f6699z = new C1646g1(1, InetAddress.class, new C1631b1());
        f6668A = new C1646g1(0, UUID.class, new C1634c1());
        f6669B = new C1646g1(0, Currency.class, new C1637d1().m22565a());
        f6670C = new C1690x(2, new C1656k(new String[]{DateTimeParameter.FIELD_YEAR, DateTimeParameter.FIELD_MONTH, "dayOfMonth", "hourOfDay", DateTimeParameter.FIELD_MINUTE, "second"}, 8));
        f6671D = new C1646g1(0, Locale.class, new C1640e1());
        f6672E = new C1646g1(1, JsonElement.class, C1677r.f6667a);
        f6673F = C1653j.f6623d;
    }

    /* JADX INFO: renamed from: a */
    public static void m3498a(double d11) {
        if (Double.isNaN(d11) || Double.isInfinite(d11)) {
            throw new IllegalArgumentException(d11 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m3499b(long j11) {
        int i11 = (int) j11;
        if (i11 == j11) {
            return i11;
        }
        throw new IllegalArgumentException(AbstractC8471a.m17547h(j11, "Too big for an int: "));
    }
}
