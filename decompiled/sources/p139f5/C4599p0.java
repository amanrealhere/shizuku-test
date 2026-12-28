package p139f5;

import ac.AbstractC0220f;
import ac.C0216b;
import ac.C0231q;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.datastore.preferences.protobuf.C0371k;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import p028b5.AbstractBinderC1012d;
import p028b5.AbstractC1054w0;
import p028b5.C1005a1;
import p028b5.C1008b1;
import p028b5.C1009c;
import p028b5.C1010c0;
import p028b5.C1011c1;
import p028b5.C1017e1;
import p028b5.C1019f0;
import p028b5.C1020f1;
import p028b5.C1021g;
import p028b5.C1029k;
import p028b5.C1030k0;
import p028b5.C1032l0;
import p028b5.C1036n0;
import p028b5.C1046s0;
import p028b5.C1050u0;
import p028b5.C1052v0;
import p028b5.C1058y0;
import p028b5.C1060z0;
import p045c5.C1552b;
import p084d5.AbstractC3927a;
import p084d5.AbstractC3933g;
import p578y9.AbstractC12544nf;

/* JADX INFO: renamed from: f5.p0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4599p0 {

    /* JADX INFO: renamed from: F */
    public static final C4599p0 f22602F;

    /* JADX INFO: renamed from: G */
    public static final String f22603G;

    /* JADX INFO: renamed from: H */
    public static final String f22604H;

    /* JADX INFO: renamed from: I */
    public static final String f22605I;

    /* JADX INFO: renamed from: J */
    public static final String f22606J;

    /* JADX INFO: renamed from: K */
    public static final String f22607K;

    /* JADX INFO: renamed from: L */
    public static final String f22608L;

    /* JADX INFO: renamed from: M */
    public static final String f22609M;

    /* JADX INFO: renamed from: N */
    public static final String f22610N;

    /* JADX INFO: renamed from: O */
    public static final String f22611O;

    /* JADX INFO: renamed from: P */
    public static final String f22612P;

    /* JADX INFO: renamed from: Q */
    public static final String f22613Q;

    /* JADX INFO: renamed from: R */
    public static final String f22614R;

    /* JADX INFO: renamed from: S */
    public static final String f22615S;

    /* JADX INFO: renamed from: T */
    public static final String f22616T;

    /* JADX INFO: renamed from: U */
    public static final String f22617U;

    /* JADX INFO: renamed from: V */
    public static final String f22618V;

    /* JADX INFO: renamed from: W */
    public static final String f22619W;

    /* JADX INFO: renamed from: X */
    public static final String f22620X;

    /* JADX INFO: renamed from: Y */
    public static final String f22621Y;

    /* JADX INFO: renamed from: Z */
    public static final String f22622Z;

    /* JADX INFO: renamed from: a0 */
    public static final String f22623a0;

    /* JADX INFO: renamed from: b0 */
    public static final String f22624b0;

    /* JADX INFO: renamed from: c0 */
    public static final String f22625c0;

    /* JADX INFO: renamed from: d0 */
    public static final String f22626d0;

    /* JADX INFO: renamed from: e0 */
    public static final String f22627e0;

    /* JADX INFO: renamed from: f0 */
    public static final String f22628f0;

    /* JADX INFO: renamed from: g0 */
    public static final String f22629g0;

    /* JADX INFO: renamed from: h0 */
    public static final String f22630h0;

    /* JADX INFO: renamed from: i0 */
    public static final String f22631i0;

    /* JADX INFO: renamed from: j0 */
    public static final String f22632j0;

    /* JADX INFO: renamed from: k0 */
    public static final String f22633k0;

    /* JADX INFO: renamed from: l0 */
    public static final String f22634l0;

    /* JADX INFO: renamed from: A */
    public final long f22635A;

    /* JADX INFO: renamed from: B */
    public final long f22636B;

    /* JADX INFO: renamed from: C */
    public final long f22637C;

    /* JADX INFO: renamed from: D */
    public final C1017e1 f22638D;

    /* JADX INFO: renamed from: E */
    public final C1011c1 f22639E;

    /* JADX INFO: renamed from: a */
    public final C1030k0 f22640a;

    /* JADX INFO: renamed from: b */
    public final int f22641b;

    /* JADX INFO: renamed from: c */
    public final C4613w0 f22642c;

    /* JADX INFO: renamed from: d */
    public final C1036n0 f22643d;

    /* JADX INFO: renamed from: e */
    public final C1036n0 f22644e;

    /* JADX INFO: renamed from: f */
    public final int f22645f;

    /* JADX INFO: renamed from: g */
    public final C1032l0 f22646g;

    /* JADX INFO: renamed from: h */
    public final int f22647h;

    /* JADX INFO: renamed from: i */
    public final boolean f22648i;

    /* JADX INFO: renamed from: j */
    public final AbstractC1054w0 f22649j;

    /* JADX INFO: renamed from: k */
    public final int f22650k;

    /* JADX INFO: renamed from: l */
    public final C1020f1 f22651l;

    /* JADX INFO: renamed from: m */
    public final C1019f0 f22652m;

    /* JADX INFO: renamed from: n */
    public final float f22653n;

    /* JADX INFO: renamed from: o */
    public final C1009c f22654o;

    /* JADX INFO: renamed from: p */
    public final C1552b f22655p;

    /* JADX INFO: renamed from: q */
    public final C1021g f22656q;

    /* JADX INFO: renamed from: r */
    public final int f22657r;

    /* JADX INFO: renamed from: s */
    public final boolean f22658s;

    /* JADX INFO: renamed from: t */
    public final boolean f22659t;

    /* JADX INFO: renamed from: u */
    public final int f22660u;

    /* JADX INFO: renamed from: v */
    public final boolean f22661v;

    /* JADX INFO: renamed from: w */
    public final boolean f22662w;

    /* JADX INFO: renamed from: x */
    public final int f22663x;

    /* JADX INFO: renamed from: y */
    public final int f22664y;

    /* JADX INFO: renamed from: z */
    public final C1019f0 f22665z;

    static {
        C4613w0 c4613w0 = C4613w0.f22729l;
        C1036n0 c1036n0 = C4613w0.f22728k;
        C1032l0 c1032l0 = C1032l0.f4532c;
        C1020f1 c1020f1 = C1020f1.f4459d;
        C1046s0 c1046s0 = AbstractC1054w0.f4757a;
        C1019f0 c1019f0 = C1019f0.f4388J;
        f22602F = new C4599p0(null, 0, c4613w0, c1036n0, c1036n0, 0, c1032l0, 0, false, c1020f1, c1046s0, 0, c1019f0, 1.0f, C1009c.f4242f, C1552b.f6351b, C1021g.f4466e, 0, false, false, 1, 0, 1, false, false, c1019f0, 5000L, 15000L, 3000L, C1017e1.f4372b, C1011c1.f4266C);
        int i11 = AbstractC3933g.f20530a;
        f22603G = Integer.toString(1, 36);
        f22604H = Integer.toString(2, 36);
        f22605I = Integer.toString(3, 36);
        f22606J = Integer.toString(4, 36);
        f22607K = Integer.toString(5, 36);
        f22608L = Integer.toString(6, 36);
        f22609M = Integer.toString(7, 36);
        f22610N = Integer.toString(8, 36);
        f22611O = Integer.toString(9, 36);
        f22612P = Integer.toString(10, 36);
        f22613Q = Integer.toString(11, 36);
        f22614R = Integer.toString(12, 36);
        f22615S = Integer.toString(13, 36);
        f22616T = Integer.toString(14, 36);
        f22617U = Integer.toString(15, 36);
        f22618V = Integer.toString(16, 36);
        f22619W = Integer.toString(17, 36);
        f22620X = Integer.toString(18, 36);
        f22621Y = Integer.toString(19, 36);
        f22622Z = Integer.toString(20, 36);
        f22623a0 = Integer.toString(21, 36);
        f22624b0 = Integer.toString(22, 36);
        f22625c0 = Integer.toString(23, 36);
        f22626d0 = Integer.toString(24, 36);
        f22627e0 = Integer.toString(25, 36);
        f22628f0 = Integer.toString(26, 36);
        f22629g0 = Integer.toString(27, 36);
        f22630h0 = Integer.toString(28, 36);
        f22631i0 = Integer.toString(29, 36);
        f22632j0 = Integer.toString(30, 36);
        f22633k0 = Integer.toString(31, 36);
        f22634l0 = Integer.toString(32, 36);
    }

    public C4599p0(C1030k0 c1030k0, int i11, C4613w0 c4613w0, C1036n0 c1036n0, C1036n0 c1036n1, int i12, C1032l0 c1032l0, int i13, boolean z9, C1020f1 c1020f1, AbstractC1054w0 abstractC1054w0, int i14, C1019f0 c1019f0, float f11, C1009c c1009c, C1552b c1552b, C1021g c1021g, int i15, boolean z11, boolean z12, int i16, int i17, int i18, boolean z13, boolean z14, C1019f0 c1019f1, long j11, long j12, long j13, C1017e1 c1017e1, C1011c1 c1011c1) {
        this.f22640a = c1030k0;
        this.f22641b = i11;
        this.f22642c = c4613w0;
        this.f22643d = c1036n0;
        this.f22644e = c1036n1;
        this.f22645f = i12;
        this.f22646g = c1032l0;
        this.f22647h = i13;
        this.f22648i = z9;
        this.f22651l = c1020f1;
        this.f22649j = abstractC1054w0;
        this.f22650k = i14;
        this.f22652m = c1019f0;
        this.f22653n = f11;
        this.f22654o = c1009c;
        this.f22655p = c1552b;
        this.f22656q = c1021g;
        this.f22657r = i15;
        this.f22658s = z11;
        this.f22659t = z12;
        this.f22660u = i16;
        this.f22663x = i17;
        this.f22664y = i18;
        this.f22661v = z13;
        this.f22662w = z14;
        this.f22665z = c1019f1;
        this.f22635A = j11;
        this.f22636B = j12;
        this.f22637C = j13;
        this.f22638D = c1017e1;
        this.f22639E = c1011c1;
    }

    /* JADX INFO: renamed from: b */
    public static C4599p0 m12047b(int i11, Bundle bundle) {
        C1030k0 c1030k0;
        C0231q c0231qM11356g;
        C0231q c0231qM11356g2;
        AbstractC1054w0 c1050u0;
        C1009c c1009c;
        C1552b c1552b;
        C1021g c1021gM1056b;
        C1017e1 c1017e1;
        C1005a1 c1005a1;
        C1011c1 c1011c1;
        IBinder binder = bundle.getBinder(f22634l0);
        Throwable remoteException = null;
        if (binder instanceof AbstractBinderC4597o0) {
            AbstractC2834b.m8509z(binder);
            throw null;
        }
        Bundle bundle2 = bundle.getBundle(f22620X);
        if (bundle2 == null) {
            c1030k0 = null;
        } else {
            String string = bundle2.getString(C1030k0.f4493e);
            String string2 = bundle2.getString(C1030k0.f4494f);
            String string3 = bundle2.getString(C1030k0.f4495s);
            if (!TextUtils.isEmpty(string2)) {
                try {
                    Class<?> cls = Class.forName(string2, true, C1030k0.class.getClassLoader());
                    remoteException = Throwable.class.isAssignableFrom(cls) ? (Throwable) cls.getConstructor(String.class).newInstance(string3) : null;
                    if (remoteException == null) {
                        remoteException = new RemoteException(string3);
                    }
                } catch (Throwable unused) {
                    remoteException = new RemoteException(string3);
                }
            }
            Throwable th2 = remoteException;
            int i12 = bundle2.getInt(C1030k0.f4491c, 1000);
            if (bundle2.getBundle(C1030k0.f4490H) == null) {
                Bundle bundle3 = Bundle.EMPTY;
            }
            c1030k0 = new C1030k0(string, th2, i12, bundle2.getLong(C1030k0.f4492d, SystemClock.elapsedRealtime()));
        }
        int i13 = bundle.getInt(f22622Z, 0);
        Bundle bundle4 = bundle.getBundle(f22621Y);
        C4613w0 c4613w0M12071a = bundle4 == null ? C4613w0.f22729l : C4613w0.m12071a(bundle4);
        Bundle bundle5 = bundle.getBundle(f22623a0);
        C1036n0 c1036n0M2586a = bundle5 == null ? C4613w0.f22728k : C1036n0.m2586a(bundle5);
        Bundle bundle6 = bundle.getBundle(f22624b0);
        C1036n0 c1036n0M2586a2 = bundle6 == null ? C4613w0.f22728k : C1036n0.m2586a(bundle6);
        int i14 = bundle.getInt(f22625c0, 0);
        Bundle bundle7 = bundle.getBundle(f22603G);
        C1032l0 c1032l0 = bundle7 == null ? C1032l0.f4532c : new C1032l0(bundle7.getFloat(C1032l0.f4533d, 1.0f), bundle7.getFloat(C1032l0.f4534e, 1.0f));
        int i15 = bundle.getInt(f22604H, 0);
        boolean z9 = bundle.getBoolean(f22605I, false);
        Bundle bundle8 = bundle.getBundle(f22606J);
        int i16 = 4;
        if (bundle8 == null) {
            c1050u0 = AbstractC1054w0.f4757a;
        } else {
            C1029k c1029k = new C1029k(3);
            IBinder binder2 = bundle8.getBinder(AbstractC1054w0.f4758b);
            if (binder2 == null) {
                C0216b c0216b = AbstractC0220f.f671b;
                c0231qM11356g = C0231q.f701e;
            } else {
                c0231qM11356g = AbstractC3927a.m11356g(c1029k, AbstractBinderC1012d.m2578a(binder2));
            }
            C1029k c1029k2 = new C1029k(i16);
            IBinder binder3 = bundle8.getBinder(AbstractC1054w0.f4759c);
            if (binder3 == null) {
                C0216b c0216b2 = AbstractC0220f.f671b;
                c0231qM11356g2 = C0231q.f701e;
            } else {
                c0231qM11356g2 = AbstractC3927a.m11356g(c1029k2, AbstractBinderC1012d.m2578a(binder3));
            }
            int[] intArray = bundle8.getIntArray(AbstractC1054w0.f4760d);
            if (intArray == null) {
                int i17 = c0231qM11356g.f703d;
                int[] iArr = new int[i17];
                for (int i18 = 0; i18 < i17; i18++) {
                    iArr[i18] = i18;
                }
                intArray = iArr;
            }
            c1050u0 = new C1050u0(c0231qM11356g, c0231qM11356g2, intArray);
        }
        int i19 = bundle.getInt(f22633k0, 0);
        Bundle bundle9 = bundle.getBundle(f22607K);
        C1020f1 c1020f1 = bundle9 == null ? C1020f1.f4459d : new C1020f1(bundle9.getFloat(C1020f1.f4462g, 1.0f), bundle9.getInt(C1020f1.f4460e, 0), bundle9.getInt(C1020f1.f4461f, 0));
        Bundle bundle10 = bundle.getBundle(f22608L);
        C1019f0 c1019f0M2579a = bundle10 == null ? C1019f0.f4388J : C1019f0.m2579a(bundle10);
        float f11 = bundle.getFloat(f22609M, 1.0f);
        Bundle bundle11 = bundle.getBundle(f22610N);
        if (bundle11 == null) {
            c1009c = C1009c.f4242f;
        } else {
            String str = C1009c.f4243g;
            int i21 = bundle11.containsKey(str) ? bundle11.getInt(str) : 0;
            String str2 = C1009c.f4244h;
            int i22 = bundle11.containsKey(str2) ? bundle11.getInt(str2) : 0;
            String str3 = C1009c.f4245i;
            int i23 = bundle11.containsKey(str3) ? bundle11.getInt(str3) : 1;
            String str4 = C1009c.f4246j;
            int i24 = bundle11.containsKey(str4) ? bundle11.getInt(str4) : 1;
            String str5 = C1009c.f4247k;
            c1009c = new C1009c(i21, i22, i23, i24, bundle11.containsKey(str5) ? bundle11.getInt(str5) : 0);
        }
        Bundle bundle12 = bundle.getBundle(f22626d0);
        if (bundle12 == null) {
            c1552b = C1552b.f6351b;
            f11 = f11;
            c1009c = c1009c;
        } else {
            ArrayList parcelableArrayList = bundle12.getParcelableArrayList(C1552b.f6352c);
            C0231q c0231qM11356g3 = parcelableArrayList == null ? C0231q.f701e : AbstractC3927a.m11356g(new C1029k(19), parcelableArrayList);
            bundle12.getLong(C1552b.f6353d);
            c1552b = new C1552b(c0231qM11356g3);
        }
        Bundle bundle13 = bundle.getBundle(f22611O);
        if (bundle13 == null) {
            c1021gM1056b = C1021g.f4466e;
        } else {
            int i25 = bundle13.getInt(C1021g.f4467f, 0);
            int i26 = bundle13.getInt(C1021g.f4468g, 0);
            int i27 = bundle13.getInt(C1021g.f4469h, 0);
            String string4 = bundle13.getString(C1021g.f4470i);
            C0371k c0371k = new C0371k(i25);
            c0371k.f1676c = i26;
            c0371k.f1677d = i27;
            AbstractC3927a.m11352c(i25 != 0 || string4 == null);
            c0371k.f1678e = string4;
            c1021gM1056b = c0371k.m1056b();
        }
        int i28 = bundle.getInt(f22612P, 0);
        boolean z11 = bundle.getBoolean(f22613Q, false);
        boolean z12 = bundle.getBoolean(f22614R, false);
        int i29 = bundle.getInt(f22615S, 1);
        int i31 = bundle.getInt(f22616T, 0);
        int i32 = bundle.getInt(f22617U, 1);
        boolean z13 = bundle.getBoolean(f22618V, false);
        boolean z14 = bundle.getBoolean(f22619W, false);
        Bundle bundle14 = bundle.getBundle(f22627e0);
        C1019f0 c1019f0M2579a2 = bundle14 == null ? C1019f0.f4388J : C1019f0.m2579a(bundle14);
        C1021g c1021g = c1021gM1056b;
        long j11 = bundle.getLong(f22628f0, i11 < 4 ? 0L : 5000L);
        long j12 = bundle.getLong(f22629g0, i11 < 4 ? 0L : 15000L);
        long j13 = bundle.getLong(f22630h0, i11 >= 4 ? 3000L : 0L);
        Bundle bundle15 = bundle.getBundle(f22632j0);
        if (bundle15 == null) {
            c1017e1 = C1017e1.f4372b;
        } else {
            ArrayList parcelableArrayList2 = bundle15.getParcelableArrayList(C1017e1.f4373c);
            c1017e1 = new C1017e1(parcelableArrayList2 == null ? C0231q.f701e : AbstractC3927a.m11356g(new C1029k(7), parcelableArrayList2));
        }
        Bundle bundle16 = bundle.getBundle(f22631i0);
        if (bundle16 == null) {
            c1011c1 = C1011c1.f4266C;
            z11 = z11;
            c1030k0 = c1030k0;
        } else {
            C1008b1 c1008b1 = new C1008b1();
            String str6 = C1011c1.f4272I;
            C1011c1 c1011c2 = C1011c1.f4266C;
            c1008b1.f4216a = bundle16.getInt(str6, c1011c2.f4300a);
            c1008b1.f4217b = bundle16.getInt(C1011c1.f4273J, c1011c2.f4301b);
            c1008b1.f4218c = bundle16.getInt(C1011c1.f4274K, c1011c2.f4302c);
            c1008b1.f4219d = bundle16.getInt(C1011c1.f4275L, c1011c2.f4303d);
            c1008b1.f4220e = bundle16.getInt(C1011c1.f4276M, c1011c2.f4304e);
            c1008b1.f4221f = bundle16.getInt(C1011c1.f4277N, c1011c2.f4305f);
            c1008b1.f4222g = bundle16.getInt(C1011c1.f4278O, c1011c2.f4306g);
            c1008b1.f4223h = bundle16.getInt(C1011c1.f4279P, c1011c2.f4307h);
            c1008b1.f4224i = bundle16.getInt(C1011c1.f4280Q, c1011c2.f4308i);
            c1008b1.f4225j = bundle16.getInt(C1011c1.f4281R, c1011c2.f4309j);
            c1008b1.f4226k = bundle16.getBoolean(C1011c1.f4282S, c1011c2.f4310k);
            String[] strArr = (String[]) AbstractC12544nf.m22072a(bundle16.getStringArray(C1011c1.f4283T), new String[0]);
            c1008b1.f4227l = strArr.length == 0 ? C0231q.f701e : AbstractC0220f.m521r((Object[]) strArr.clone());
            c1008b1.f4228m = bundle16.getInt(C1011c1.f4291b0, c1011c2.f4312m);
            c1008b1.f4229n = C1008b1.m2576a((String[]) AbstractC12544nf.m22072a(bundle16.getStringArray(C1011c1.f4267D), new String[0]));
            c1008b1.f4230o = bundle16.getInt(C1011c1.f4268E, c1011c2.f4314o);
            c1008b1.f4231p = bundle16.getInt(C1011c1.f4284U, c1011c2.f4315p);
            c1008b1.f4232q = bundle16.getInt(C1011c1.f4285V, c1011c2.f4316q);
            String[] strArr2 = (String[]) AbstractC12544nf.m22072a(bundle16.getStringArray(C1011c1.f4286W), new String[0]);
            c1008b1.f4233r = strArr2.length == 0 ? C0231q.f701e : AbstractC0220f.m521r((Object[]) strArr2.clone());
            Bundle bundle17 = bundle16.getBundle(C1011c1.f4296g0);
            if (bundle17 != null) {
                C1060z0 c1060z0 = new C1060z0();
                String str7 = C1005a1.f4184e;
                C1005a1 c1005a2 = C1005a1.f4183d;
                c1060z0.f4794a = bundle17.getInt(str7, c1005a2.f4187a);
                c1060z0.f4795b = bundle17.getBoolean(C1005a1.f4185f, c1005a2.f4188b);
                c1060z0.f4796c = bundle17.getBoolean(C1005a1.f4186g, c1005a2.f4189c);
                c1005a1 = new C1005a1(c1060z0);
            } else {
                C1060z0 c1060z1 = new C1060z0();
                String str8 = C1011c1.f4293d0;
                C1005a1 c1005a3 = C1005a1.f4183d;
                c1060z1.f4794a = bundle16.getInt(str8, c1005a3.f4187a);
                c1060z1.f4795b = bundle16.getBoolean(C1011c1.f4294e0, c1005a3.f4188b);
                c1060z1.f4796c = bundle16.getBoolean(C1011c1.f4295f0, c1005a3.f4189c);
                c1005a1 = new C1005a1(c1060z1);
            }
            c1008b1.f4234s = c1005a1;
            c1008b1.f4235t = C1008b1.m2576a((String[]) AbstractC12544nf.m22072a(bundle16.getStringArray(C1011c1.f4269F), new String[0]));
            c1008b1.f4236u = bundle16.getInt(C1011c1.f4270G, c1011c2.f4320u);
            c1008b1.f4237v = bundle16.getInt(C1011c1.f4292c0, c1011c2.f4321v);
            c1008b1.f4238w = bundle16.getBoolean(C1011c1.f4271H, c1011c2.f4322w);
            c1008b1.f4239x = bundle16.getBoolean(C1011c1.f4297h0, c1011c2.f4323x);
            c1008b1.f4240y = bundle16.getBoolean(C1011c1.f4287X, c1011c2.f4324y);
            c1008b1.f4241z = bundle16.getBoolean(C1011c1.f4288Y, c1011c2.f4325z);
            ArrayList parcelableArrayList3 = bundle16.getParcelableArrayList(C1011c1.f4289Z);
            C0231q c0231qM11356g4 = parcelableArrayList3 == null ? C0231q.f701e : AbstractC3927a.m11356g(new C1029k(6), parcelableArrayList3);
            c1008b1.f4214A = new HashMap();
            for (int i33 = 0; i33 < c0231qM11356g4.f703d; i33++) {
                C1058y0 c1058y0 = (C1058y0) c0231qM11356g4.get(i33);
                c1008b1.f4214A.put(c1058y0.f4792a, c1058y0);
            }
            int[] iArr2 = (int[]) AbstractC12544nf.m22072a(bundle16.getIntArray(C1011c1.f4290a0), new int[0]);
            c1008b1.f4215B = new HashSet();
            for (int i34 : iArr2) {
                c1008b1.f4215B.add(Integer.valueOf(i34));
            }
            c1011c1 = new C1011c1(c1008b1);
        }
        return new C4599p0(c1030k0, i13, c4613w0M12071a, c1036n0M2586a, c1036n0M2586a2, i14, c1032l0, i15, z9, c1020f1, c1050u0, i19, c1019f0M2579a, f11, c1009c, c1552b, c1021g, i28, z11, z12, i29, i31, i32, z13, z14, c1019f0M2579a2, j11, j12, j13, c1017e1, c1011c1);
    }

    /* JADX INFO: renamed from: a */
    public final C4599p0 m12048a(AbstractC1054w0 abstractC1054w0) {
        boolean zM2600h = abstractC1054w0.m2600h();
        C4613w0 c4613w0 = this.f22642c;
        AbstractC3927a.m11354e(zM2600h || c4613w0.f22740a.f4622a < abstractC1054w0.mo2591g());
        return new C4599p0(this.f22640a, this.f22641b, c4613w0, this.f22643d, this.f22644e, this.f22645f, this.f22646g, this.f22647h, this.f22648i, this.f22651l, abstractC1054w0, this.f22650k, this.f22652m, this.f22653n, this.f22654o, this.f22655p, this.f22656q, this.f22657r, this.f22658s, this.f22659t, this.f22660u, this.f22663x, this.f22664y, this.f22661v, this.f22662w, this.f22665z, this.f22635A, this.f22636B, this.f22637C, this.f22638D, this.f22639E);
    }

    /* JADX INFO: renamed from: c */
    public final C1010c0 m12049c() {
        AbstractC1054w0 abstractC1054w0 = this.f22649j;
        if (abstractC1054w0.m2600h()) {
            return null;
        }
        return abstractC1054w0.mo2590f(this.f22642c.f22740a.f4622a, new C1052v0()).f4733c;
    }
}
