package p139f5;

import android.os.Bundle;
import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: f5.m0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4593m0 {

    /* JADX INFO: renamed from: e */
    public static final String f22577e;

    /* JADX INFO: renamed from: f */
    public static final String f22578f;

    /* JADX INFO: renamed from: g */
    public static final String f22579g;

    /* JADX INFO: renamed from: h */
    public static final String f22580h;

    /* JADX INFO: renamed from: a */
    public final Bundle f22581a;

    /* JADX INFO: renamed from: b */
    public final boolean f22582b;

    /* JADX INFO: renamed from: c */
    public final boolean f22583c;

    /* JADX INFO: renamed from: d */
    public final boolean f22584d;

    static {
        int i11 = AbstractC3933g.f20530a;
        f22577e = Integer.toString(0, 36);
        f22578f = Integer.toString(1, 36);
        f22579g = Integer.toString(2, 36);
        f22580h = Integer.toString(3, 36);
    }

    public C4593m0(Bundle bundle, boolean z9, boolean z11, boolean z12) {
        this.f22581a = new Bundle(bundle);
        this.f22582b = z9;
        this.f22583c = z11;
        this.f22584d = z12;
    }

    /* JADX INFO: renamed from: a */
    public static C4593m0 m12029a(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(f22577e);
        boolean z9 = bundle.getBoolean(f22578f, false);
        boolean z11 = bundle.getBoolean(f22579g, false);
        boolean z12 = bundle.getBoolean(f22580h, false);
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        return new C4593m0(bundle2, z9, z11, z12);
    }

    /* JADX INFO: renamed from: b */
    public final Bundle m12030b() {
        Bundle bundle = new Bundle();
        bundle.putBundle(f22577e, this.f22581a);
        bundle.putBoolean(f22578f, this.f22582b);
        bundle.putBoolean(f22579g, this.f22583c);
        bundle.putBoolean(f22580h, this.f22584d);
        return bundle;
    }
}
