package p139f5;

import ac.AbstractC0220f;
import ac.C0216b;
import ac.C0218d;
import ac.C0231q;
import android.os.Bundle;
import android.os.IBinder;
import android.os.SystemClock;
import android.text.TextUtils;
import co.AbstractC1708a;
import java.util.Arrays;
import p028b5.AbstractBinderC1012d;
import p028b5.C1010c0;
import p028b5.C1019f0;
import p084d5.AbstractC3927a;
import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: f5.o */
/* JADX INFO: loaded from: classes.dex */
public final class C4596o {

    /* JADX INFO: renamed from: c */
    public static final String f22591c;

    /* JADX INFO: renamed from: d */
    public static final String f22592d;

    /* JADX INFO: renamed from: e */
    public static final String f22593e;

    /* JADX INFO: renamed from: f */
    public static final String f22594f;

    /* JADX INFO: renamed from: g */
    public static final String f22595g;

    /* JADX INFO: renamed from: h */
    public static final String f22596h;

    /* JADX INFO: renamed from: a */
    public final int f22597a;

    /* JADX INFO: renamed from: b */
    public final Object f22598b;

    static {
        int i11 = AbstractC3933g.f20530a;
        f22591c = Integer.toString(0, 36);
        f22592d = Integer.toString(1, 36);
        f22593e = Integer.toString(2, 36);
        f22594f = Integer.toString(3, 36);
        f22595g = Integer.toString(4, 36);
        f22596h = Integer.toString(5, 36);
    }

    public C4596o(int i11, Object obj) {
        this.f22597a = i11;
        this.f22598b = obj;
    }

    /* JADX INFO: renamed from: a */
    public static C4596o m12044a(Bundle bundle) {
        int i11 = 0;
        int i12 = bundle.getInt(f22591c, 0);
        bundle.getLong(f22592d, SystemClock.elapsedRealtime());
        Bundle bundle2 = bundle.getBundle(f22593e);
        if (bundle2 != null) {
            C4593m0.m12029a(bundle2);
        }
        Bundle bundle3 = bundle.getBundle(f22596h);
        if (bundle3 != null) {
            C4611v0.m12070a(bundle3);
        } else if (i12 != 0) {
            new C4611v0(i12);
        }
        int i13 = bundle.getInt(f22595g);
        Object objM2577a = null;
        if (i13 != 1) {
            String str = f22594f;
            if (i13 == 2) {
                Bundle bundle4 = bundle.getBundle(str);
                if (bundle4 != null) {
                    objM2577a = C1010c0.m2577a(bundle4);
                }
            } else if (i13 == 3) {
                IBinder binder = bundle.getBinder(str);
                if (binder != null) {
                    C0231q c0231qM2578a = AbstractBinderC1012d.m2578a(binder);
                    C0216b c0216b = AbstractC0220f.f671b;
                    AbstractC1708a.m3538b(4, "initialCapacity");
                    Object[] objArrCopyOf = new Object[4];
                    int i14 = 0;
                    while (i11 < c0231qM2578a.size()) {
                        C1010c0 c1010c0M2577a = C1010c0.m2577a((Bundle) c0231qM2578a.get(i11));
                        int i15 = i14 + 1;
                        int iM512d = C0218d.m512d(objArrCopyOf.length, i15);
                        if (iM512d > objArrCopyOf.length) {
                            objArrCopyOf = Arrays.copyOf(objArrCopyOf, iM512d);
                        }
                        objArrCopyOf[i14] = c1010c0M2577a;
                        i11++;
                        i14 = i15;
                    }
                    objM2577a = AbstractC0220f.m520q(i14, objArrCopyOf);
                }
            } else if (i13 != 4) {
                throw new IllegalStateException();
            }
        }
        return new C4596o(i12, objM2577a);
    }

    /* JADX INFO: renamed from: b */
    public static C4596o m12045b(int i11) {
        C4611v0 c4611v0 = new C4611v0(i11, "no error message provided", Bundle.EMPTY);
        SystemClock.elapsedRealtime();
        return new C4596o(c4611v0.f22722a, null);
    }

    /* JADX INFO: renamed from: c */
    public static void m12046c(C1010c0 c1010c0) {
        if (TextUtils.isEmpty(c1010c0.f4260a)) {
            throw new IllegalArgumentException("mediaId must not be empty");
        }
        C1019f0 c1019f0 = c1010c0.f4263d;
        AbstractC3927a.m11351b("mediaMetadata must specify isBrowsable", c1019f0.f4449q != null);
        AbstractC3927a.m11351b("mediaMetadata must specify isPlayable", c1019f0.f4450r != null);
    }
}
