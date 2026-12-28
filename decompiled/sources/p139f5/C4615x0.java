package p139f5;

import android.os.Bundle;
import android.os.SystemClock;
import p084d5.AbstractC3927a;
import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: f5.x0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4615x0 {

    /* JADX INFO: renamed from: e */
    public static final String f22766e;

    /* JADX INFO: renamed from: f */
    public static final String f22767f;

    /* JADX INFO: renamed from: g */
    public static final String f22768g;

    /* JADX INFO: renamed from: h */
    public static final String f22769h;

    /* JADX INFO: renamed from: a */
    public final int f22770a;

    /* JADX INFO: renamed from: b */
    public final Bundle f22771b;

    /* JADX INFO: renamed from: c */
    public final long f22772c;

    /* JADX INFO: renamed from: d */
    public final C4611v0 f22773d;

    static {
        int i11 = AbstractC3933g.f20530a;
        f22766e = Integer.toString(0, 36);
        f22767f = Integer.toString(1, 36);
        f22768g = Integer.toString(2, 36);
        f22769h = Integer.toString(3, 36);
    }

    public C4615x0(int i11) {
        this(i11, Bundle.EMPTY, SystemClock.elapsedRealtime(), null);
    }

    /* JADX INFO: renamed from: a */
    public static C4615x0 m12076a(Bundle bundle) {
        C4611v0 c4611v0;
        int i11 = bundle.getInt(f22766e, -1);
        Bundle bundle2 = bundle.getBundle(f22767f);
        long j11 = bundle.getLong(f22768g, SystemClock.elapsedRealtime());
        Bundle bundle3 = bundle.getBundle(f22769h);
        if (bundle3 != null) {
            c4611v0 = C4611v0.m12070a(bundle3);
        } else {
            c4611v0 = i11 != 0 ? new C4611v0(i11) : null;
        }
        C4611v0 c4611v1 = c4611v0;
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        return new C4615x0(i11, bundle2, j11, c4611v1);
    }

    /* JADX INFO: renamed from: b */
    public final Bundle m12077b() {
        Bundle bundle = new Bundle();
        bundle.putInt(f22766e, this.f22770a);
        bundle.putBundle(f22767f, this.f22771b);
        bundle.putLong(f22768g, this.f22772c);
        C4611v0 c4611v0 = this.f22773d;
        if (c4611v0 != null) {
            c4611v0.getClass();
            Bundle bundle2 = new Bundle();
            bundle2.putInt(C4611v0.f22719d, c4611v0.f22722a);
            bundle2.putString(C4611v0.f22720e, c4611v0.f22723b);
            Bundle bundle3 = c4611v0.f22724c;
            if (!bundle3.isEmpty()) {
                bundle2.putBundle(C4611v0.f22721f, bundle3);
            }
            bundle.putBundle(f22769h, bundle2);
        }
        return bundle;
    }

    public C4615x0(int i11, Bundle bundle, long j11, C4611v0 c4611v0) {
        AbstractC3927a.m11352c(c4611v0 == null || i11 < 0);
        this.f22770a = i11;
        this.f22771b = new Bundle(bundle);
        this.f22772c = j11;
        if (c4611v0 == null && i11 < 0) {
            c4611v0 = new C4611v0(i11);
        }
        this.f22773d = c4611v0;
    }
}
