package p139f5;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.Objects;
import p084d5.AbstractC3927a;
import p084d5.AbstractC3933g;
import p146fc.C4725a;

/* JADX INFO: renamed from: f5.b */
/* JADX INFO: loaded from: classes.dex */
public final class C4569b {

    /* JADX INFO: renamed from: j */
    public static final String f22484j;

    /* JADX INFO: renamed from: k */
    public static final String f22485k;

    /* JADX INFO: renamed from: l */
    public static final String f22486l;

    /* JADX INFO: renamed from: m */
    public static final String f22487m;

    /* JADX INFO: renamed from: n */
    public static final String f22488n;

    /* JADX INFO: renamed from: o */
    public static final String f22489o;

    /* JADX INFO: renamed from: p */
    public static final String f22490p;

    /* JADX INFO: renamed from: q */
    public static final String f22491q;

    /* JADX INFO: renamed from: r */
    public static final String f22492r;

    /* JADX INFO: renamed from: a */
    public final C4607t0 f22493a;

    /* JADX INFO: renamed from: b */
    public final int f22494b;

    /* JADX INFO: renamed from: c */
    public final int f22495c;

    /* JADX INFO: renamed from: d */
    public final int f22496d;

    /* JADX INFO: renamed from: e */
    public final Uri f22497e;

    /* JADX INFO: renamed from: f */
    public final CharSequence f22498f;

    /* JADX INFO: renamed from: g */
    public final Bundle f22499g;

    /* JADX INFO: renamed from: h */
    public final C4725a f22500h;

    /* JADX INFO: renamed from: i */
    public final boolean f22501i;

    static {
        int i11 = AbstractC3933g.f20530a;
        f22484j = Integer.toString(0, 36);
        f22485k = Integer.toString(1, 36);
        f22486l = Integer.toString(2, 36);
        f22487m = Integer.toString(3, 36);
        f22488n = Integer.toString(4, 36);
        f22489o = Integer.toString(5, 36);
        f22490p = Integer.toString(6, 36);
        f22491q = Integer.toString(7, 36);
        f22492r = Integer.toString(8, 36);
    }

    public C4569b(C4607t0 c4607t0, int i11, int i12, int i13, Uri uri, CharSequence charSequence, Bundle bundle, boolean z9, C4725a c4725a) {
        this.f22493a = c4607t0;
        this.f22494b = i11;
        this.f22495c = i12;
        this.f22496d = i13;
        this.f22497e = uri;
        this.f22498f = charSequence;
        this.f22499g = new Bundle(bundle);
        this.f22501i = z9;
        this.f22500h = c4725a;
    }

    /* JADX INFO: renamed from: a */
    public static C4569b m12008a(int i11, Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(f22484j);
        C4607t0 c4607t0M12059a = bundle2 == null ? null : C4607t0.m12059a(bundle2);
        int i12 = bundle.getInt(f22485k, -1);
        int i13 = bundle.getInt(f22486l, 0);
        CharSequence charSequence = bundle.getCharSequence(f22487m, "");
        Bundle bundle3 = bundle.getBundle(f22488n);
        boolean z9 = i11 < 3 || bundle.getBoolean(f22489o, true);
        Uri uri = (Uri) bundle.getParcelable(f22490p);
        int i14 = bundle.getInt(f22491q, 0);
        int[] intArray = bundle.getIntArray(f22492r);
        C4566a c4566a = new C4566a(i14, i13);
        if (c4607t0M12059a != null) {
            c4566a.m11999c(c4607t0M12059a);
        }
        if (i12 != -1) {
            AbstractC3927a.m11351b("sessionCommand is already set. Only one of sessionCommand and playerCommand should be set.", c4566a.f22463b == null);
            c4566a.f22464c = i12;
        }
        if (uri != null && (Objects.equals(uri.getScheme(), "content") || Objects.equals(uri.getScheme(), "android.resource"))) {
            c4566a.m11998b(uri);
        }
        c4566a.f22467f = charSequence;
        if (bundle3 == null) {
            bundle3 = Bundle.EMPTY;
        }
        c4566a.f22468g = new Bundle(bundle3);
        c4566a.f22469h = z9;
        if (intArray == null) {
            intArray = new int[]{6};
        }
        AbstractC3927a.m11352c(intArray.length != 0);
        C4725a c4725a = C4725a.f23060c;
        c4566a.f22470i = intArray.length == 0 ? C4725a.f23060c : new C4725a(Arrays.copyOf(intArray, intArray.length));
        return c4566a.m11997a();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4569b)) {
            return false;
        }
        C4569b c4569b = (C4569b) obj;
        return Objects.equals(this.f22493a, c4569b.f22493a) && this.f22494b == c4569b.f22494b && this.f22495c == c4569b.f22495c && this.f22496d == c4569b.f22496d && Objects.equals(this.f22497e, c4569b.f22497e) && TextUtils.equals(this.f22498f, c4569b.f22498f) && this.f22501i == c4569b.f22501i && this.f22500h.equals(c4569b.f22500h);
    }

    public final int hashCode() {
        return Objects.hash(this.f22493a, Integer.valueOf(this.f22494b), Integer.valueOf(this.f22495c), Integer.valueOf(this.f22496d), this.f22498f, Boolean.valueOf(this.f22501i), this.f22497e, this.f22500h);
    }
}
