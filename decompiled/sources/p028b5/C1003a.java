package p028b5;

import android.net.Uri;
import java.util.Arrays;
import p084d5.AbstractC3927a;
import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: b5.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1003a {

    /* JADX INFO: renamed from: j */
    public static final String f4158j;

    /* JADX INFO: renamed from: k */
    public static final String f4159k;

    /* JADX INFO: renamed from: l */
    public static final String f4160l;

    /* JADX INFO: renamed from: m */
    public static final String f4161m;

    /* JADX INFO: renamed from: n */
    public static final String f4162n;

    /* JADX INFO: renamed from: o */
    public static final String f4163o;

    /* JADX INFO: renamed from: p */
    public static final String f4164p;

    /* JADX INFO: renamed from: q */
    public static final String f4165q;

    /* JADX INFO: renamed from: r */
    public static final String f4166r;

    /* JADX INFO: renamed from: a */
    public final long f4167a;

    /* JADX INFO: renamed from: b */
    public final int f4168b;

    /* JADX INFO: renamed from: c */
    public final int f4169c;

    /* JADX INFO: renamed from: d */
    public final Uri[] f4170d;

    /* JADX INFO: renamed from: e */
    public final C1010c0[] f4171e;

    /* JADX INFO: renamed from: f */
    public final int[] f4172f;

    /* JADX INFO: renamed from: g */
    public final long[] f4173g;

    /* JADX INFO: renamed from: h */
    public final long f4174h;

    /* JADX INFO: renamed from: i */
    public final boolean f4175i;

    static {
        int i11 = AbstractC3933g.f20530a;
        f4158j = Integer.toString(0, 36);
        f4159k = Integer.toString(1, 36);
        f4160l = Integer.toString(2, 36);
        f4161m = Integer.toString(3, 36);
        f4162n = Integer.toString(4, 36);
        f4163o = Integer.toString(5, 36);
        f4164p = Integer.toString(6, 36);
        f4165q = Integer.toString(7, 36);
        f4166r = Integer.toString(8, 36);
    }

    public C1003a(long j11, int i11, int i12, int[] iArr, C1010c0[] c1010c0Arr, long[] jArr, long j12, boolean z9) {
        Uri uri;
        int i13 = 0;
        AbstractC3927a.m11352c(iArr.length == c1010c0Arr.length);
        this.f4167a = j11;
        this.f4168b = i11;
        this.f4169c = i12;
        this.f4172f = iArr;
        this.f4171e = c1010c0Arr;
        this.f4173g = jArr;
        this.f4174h = j12;
        this.f4175i = z9;
        this.f4170d = new Uri[c1010c0Arr.length];
        while (true) {
            Uri[] uriArr = this.f4170d;
            if (i13 >= uriArr.length) {
                return;
            }
            C1010c0 c1010c0 = c1010c0Arr[i13];
            if (c1010c0 == null) {
                uri = null;
            } else {
                C1055x c1055x = c1010c0.f4261b;
                c1055x.getClass();
                uri = c1055x.f4769a;
            }
            uriArr[i13] = uri;
            i13++;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 b5.a, still in use, count: 3, list:
          (r0v1 b5.a) from 0x00f7: MOVE (r33v0 b5.a) = (r0v1 b5.a)
          (r0v1 b5.a) from 0x006f: PHI (r0v3 b5.a) = (r0v1 b5.a), (r0v15 b5.a) binds: [B:17:0x0068, B:35:0x00e9] A[DONT_GENERATE, DONT_INLINE]
          (r0v1 b5.a) from 0x0061: MOVE (r33v7 b5.a) = (r0v1 b5.a)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:59)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:463)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:97)
        */
    /* JADX INFO: renamed from: a */
    public static p028b5.C1003a m2573a(android.os.Bundle r34) {
        /*
            Method dump skipped, instruction units count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p028b5.C1003a.m2573a(android.os.Bundle):b5.a");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1003a.class == obj.getClass()) {
            C1003a c1003a = (C1003a) obj;
            if (this.f4167a == c1003a.f4167a && this.f4168b == c1003a.f4168b && this.f4169c == c1003a.f4169c && Arrays.equals(this.f4171e, c1003a.f4171e) && Arrays.equals(this.f4172f, c1003a.f4172f) && Arrays.equals(this.f4173g, c1003a.f4173g) && this.f4174h == c1003a.f4174h && this.f4175i == c1003a.f4175i) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i11 = ((this.f4168b * 31) + this.f4169c) * 31;
        long j11 = this.f4167a;
        int iHashCode = (Arrays.hashCode(this.f4173g) + ((Arrays.hashCode(this.f4172f) + ((Arrays.hashCode(this.f4171e) + ((i11 + ((int) (j11 ^ (j11 >>> 32)))) * 31)) * 31)) * 31)) * 31;
        long j12 = this.f4174h;
        return ((iHashCode + ((int) ((j12 >>> 32) ^ j12))) * 31) + (this.f4175i ? 1 : 0);
    }
}
