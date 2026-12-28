package p139f5;

import android.os.Bundle;
import java.util.Objects;
import p084d5.AbstractC3927a;
import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: f5.v0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4611v0 {

    /* JADX INFO: renamed from: d */
    public static final String f22719d;

    /* JADX INFO: renamed from: e */
    public static final String f22720e;

    /* JADX INFO: renamed from: f */
    public static final String f22721f;

    /* JADX INFO: renamed from: a */
    public final int f22722a;

    /* JADX INFO: renamed from: b */
    public final String f22723b;

    /* JADX INFO: renamed from: c */
    public final Bundle f22724c;

    static {
        int i11 = AbstractC3933g.f20530a;
        f22719d = Integer.toString(0, 36);
        f22720e = Integer.toString(1, 36);
        f22721f = Integer.toString(2, 36);
    }

    public C4611v0(int i11) {
        this(i11, "no error message provided", Bundle.EMPTY);
    }

    /* JADX INFO: renamed from: a */
    public static C4611v0 m12070a(Bundle bundle) {
        int i11 = bundle.getInt(f22719d, 1000);
        String string = bundle.getString(f22720e, "");
        Bundle bundle2 = bundle.getBundle(f22721f);
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        return new C4611v0(i11, string, bundle2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4611v0)) {
            return false;
        }
        C4611v0 c4611v0 = (C4611v0) obj;
        return this.f22722a == c4611v0.f22722a && Objects.equals(this.f22723b, c4611v0.f22723b);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f22722a), this.f22723b);
    }

    public C4611v0(int i11, String str, Bundle bundle) {
        boolean z9 = true;
        if (i11 >= 0 && i11 != 1) {
            z9 = false;
        }
        AbstractC3927a.m11352c(z9);
        this.f22722a = i11;
        this.f22723b = str;
        this.f22724c = bundle;
    }
}
