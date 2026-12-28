package p139f5;

import ac.AbstractC0220f;
import ac.C0216b;
import ac.C0218d;
import ac.C0231q;
import android.app.PendingIntent;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import co.AbstractC1708a;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Arrays;
import p028b5.C1034m0;
import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: f5.e */
/* JADX INFO: loaded from: classes.dex */
public final class C4576e {

    /* JADX INFO: renamed from: A */
    public static final String f22524A;

    /* JADX INFO: renamed from: m */
    public static final String f22525m;

    /* JADX INFO: renamed from: n */
    public static final String f22526n;

    /* JADX INFO: renamed from: o */
    public static final String f22527o;

    /* JADX INFO: renamed from: p */
    public static final String f22528p;

    /* JADX INFO: renamed from: q */
    public static final String f22529q;

    /* JADX INFO: renamed from: r */
    public static final String f22530r;

    /* JADX INFO: renamed from: s */
    public static final String f22531s;

    /* JADX INFO: renamed from: t */
    public static final String f22532t;

    /* JADX INFO: renamed from: u */
    public static final String f22533u;

    /* JADX INFO: renamed from: v */
    public static final String f22534v;

    /* JADX INFO: renamed from: w */
    public static final String f22535w;

    /* JADX INFO: renamed from: x */
    public static final String f22536x;

    /* JADX INFO: renamed from: y */
    public static final String f22537y;

    /* JADX INFO: renamed from: z */
    public static final String f22538z;

    /* JADX INFO: renamed from: a */
    public final int f22539a;

    /* JADX INFO: renamed from: b */
    public final int f22540b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC4584i f22541c;

    /* JADX INFO: renamed from: d */
    public final C4609u0 f22542d;

    /* JADX INFO: renamed from: e */
    public final C1034m0 f22543e;

    /* JADX INFO: renamed from: f */
    public final C1034m0 f22544f;

    /* JADX INFO: renamed from: g */
    public final Bundle f22545g;

    /* JADX INFO: renamed from: h */
    public final C4599p0 f22546h;

    /* JADX INFO: renamed from: i */
    public final AbstractC0220f f22547i;

    /* JADX INFO: renamed from: j */
    public final AbstractC0220f f22548j;

    /* JADX INFO: renamed from: k */
    public final MediaSession.Token f22549k;

    /* JADX INFO: renamed from: l */
    public final AbstractC0220f f22550l;

    static {
        int i11 = AbstractC3933g.f20530a;
        f22525m = Integer.toString(0, 36);
        f22526n = Integer.toString(1, 36);
        f22527o = Integer.toString(2, 36);
        f22528p = Integer.toString(9, 36);
        f22529q = Integer.toString(14, 36);
        f22530r = Integer.toString(13, 36);
        f22531s = Integer.toString(3, 36);
        f22532t = Integer.toString(4, 36);
        f22533u = Integer.toString(5, 36);
        f22534v = Integer.toString(6, 36);
        f22535w = Integer.toString(11, 36);
        f22536x = Integer.toString(7, 36);
        f22537y = Integer.toString(8, 36);
        f22538z = Integer.toString(10, 36);
        f22524A = Integer.toString(12, 36);
    }

    public C4576e(int i11, int i12, InterfaceC4584i interfaceC4584i, PendingIntent pendingIntent, C0231q c0231q, C0231q c0231q2, C0231q c0231q3, C4609u0 c4609u0, C1034m0 c1034m0, C1034m0 c1034m1, Bundle bundle, Bundle bundle2, C4599p0 c4599p0, MediaSession.Token token) {
        this.f22539a = i11;
        this.f22540b = i12;
        this.f22541c = interfaceC4584i;
        this.f22547i = c0231q;
        this.f22548j = c0231q2;
        this.f22550l = c0231q3;
        this.f22542d = c4609u0;
        this.f22543e = c1034m0;
        this.f22544f = c1034m1;
        this.f22545g = bundle;
        this.f22546h = c4599p0;
        this.f22549k = token;
    }

    /* JADX INFO: renamed from: a */
    public static C4576e m12010a(Bundle bundle) {
        C0231q c0231qM520q;
        C0231q c0231qM520q2;
        C0231q c0231qM520q3;
        InterfaceC4584i interfaceC4584i;
        IBinder binder = bundle.getBinder(f22538z);
        if (binder instanceof AbstractBinderC4574d) {
            AbstractC2834b.m8509z(binder);
            throw null;
        }
        int i11 = bundle.getInt(f22525m, 0);
        int i12 = bundle.getInt(f22537y, 0);
        IBinder binder2 = bundle.getBinder(f22526n);
        binder2.getClass();
        IBinder iBinder = binder2;
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable(f22527o);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f22528p);
        if (parcelableArrayList != null) {
            C0216b c0216b = AbstractC0220f.f671b;
            AbstractC1708a.m3538b(4, "initialCapacity");
            Object[] objArrCopyOf = new Object[4];
            int i13 = 0;
            int i14 = 0;
            while (i13 < parcelableArrayList.size()) {
                Bundle bundle2 = (Bundle) parcelableArrayList.get(i13);
                bundle2.getClass();
                C4569b c4569bM12008a = C4569b.m12008a(i12, bundle2);
                int i15 = i14 + 1;
                int iM512d = C0218d.m512d(objArrCopyOf.length, i15);
                if (iM512d > objArrCopyOf.length) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, iM512d);
                }
                objArrCopyOf[i14] = c4569bM12008a;
                i13++;
                i14 = i15;
            }
            c0231qM520q = AbstractC0220f.m520q(i14, objArrCopyOf);
        } else {
            C0216b c0216b2 = AbstractC0220f.f671b;
            c0231qM520q = C0231q.f701e;
        }
        ArrayList parcelableArrayList2 = bundle.getParcelableArrayList(f22529q);
        if (parcelableArrayList2 != null) {
            C0216b c0216b3 = AbstractC0220f.f671b;
            AbstractC1708a.m3538b(4, "initialCapacity");
            Object[] objArrCopyOf2 = new Object[4];
            int i16 = 0;
            int i17 = 0;
            while (i16 < parcelableArrayList2.size()) {
                Bundle bundle3 = (Bundle) parcelableArrayList2.get(i16);
                bundle3.getClass();
                C4569b c4569bM12008a2 = C4569b.m12008a(i12, bundle3);
                int i18 = i17 + 1;
                int iM512d2 = C0218d.m512d(objArrCopyOf2.length, i18);
                if (iM512d2 > objArrCopyOf2.length) {
                    objArrCopyOf2 = Arrays.copyOf(objArrCopyOf2, iM512d2);
                }
                objArrCopyOf2[i17] = c4569bM12008a2;
                i16++;
                i17 = i18;
            }
            c0231qM520q2 = AbstractC0220f.m520q(i17, objArrCopyOf2);
        } else {
            C0216b c0216b4 = AbstractC0220f.f671b;
            c0231qM520q2 = C0231q.f701e;
        }
        C0231q c0231q = c0231qM520q2;
        ArrayList parcelableArrayList3 = bundle.getParcelableArrayList(f22530r);
        if (parcelableArrayList3 != null) {
            C0216b c0216b5 = AbstractC0220f.f671b;
            AbstractC1708a.m3538b(4, "initialCapacity");
            Object[] objArrCopyOf3 = new Object[4];
            int i19 = 0;
            int i21 = 0;
            while (i19 < parcelableArrayList3.size()) {
                Bundle bundle4 = (Bundle) parcelableArrayList3.get(i19);
                bundle4.getClass();
                C4569b c4569bM12008a3 = C4569b.m12008a(i12, bundle4);
                int i22 = i21 + 1;
                int iM512d3 = C0218d.m512d(objArrCopyOf3.length, i22);
                if (iM512d3 > objArrCopyOf3.length) {
                    objArrCopyOf3 = Arrays.copyOf(objArrCopyOf3, iM512d3);
                }
                objArrCopyOf3[i21] = c4569bM12008a3;
                i19++;
                i21 = i22;
            }
            c0231qM520q3 = AbstractC0220f.m520q(i21, objArrCopyOf3);
        } else {
            C0216b c0216b6 = AbstractC0220f.f671b;
            c0231qM520q3 = C0231q.f701e;
        }
        C0231q c0231q2 = c0231qM520q3;
        Bundle bundle5 = bundle.getBundle(f22531s);
        C4609u0 c4609u0M12060b = bundle5 == null ? C4609u0.f22691b : C4609u0.m12060b(bundle5);
        Bundle bundle6 = bundle.getBundle(f22533u);
        C1034m0 c1034m0M2585a = bundle6 == null ? C1034m0.f4608b : C1034m0.m2585a(bundle6);
        Bundle bundle7 = bundle.getBundle(f22532t);
        C1034m0 c1034m0M2585a2 = bundle7 == null ? C1034m0.f4608b : C1034m0.m2585a(bundle7);
        Bundle bundle8 = bundle.getBundle(f22534v);
        Bundle bundle9 = bundle.getBundle(f22535w);
        Bundle bundle10 = bundle.getBundle(f22536x);
        C4599p0 c4599p0M12047b = bundle10 == null ? C4599p0.f22602F : C4599p0.m12047b(i12, bundle10);
        MediaSession.Token token = (MediaSession.Token) bundle.getParcelable(f22524A);
        C0231q c0231q3 = c0231qM520q;
        int i23 = AbstractBinderC4582h.f22566g;
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("androidx.media3.session.IMediaSession");
        if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC4584i)) {
            C4580g c4580g = new C4580g();
            c4580g.f22557g = iBinder;
            interfaceC4584i = c4580g;
        } else {
            interfaceC4584i = (InterfaceC4584i) iInterfaceQueryLocalInterface;
        }
        if (bundle8 == null) {
            bundle8 = Bundle.EMPTY;
        }
        Bundle bundle11 = bundle8;
        if (bundle9 == null) {
            bundle9 = Bundle.EMPTY;
        }
        return new C4576e(i11, i12, interfaceC4584i, pendingIntent, c0231q3, c0231q, c0231q2, c4609u0M12060b, c1034m0M2585a2, c1034m0M2585a, bundle11, bundle9, c4599p0M12047b, token);
    }
}
