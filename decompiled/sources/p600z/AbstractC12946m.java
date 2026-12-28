package p600z;

import java.util.ConcurrentModificationException;
import kotlin.jvm.internal.AbstractC6405j;
import p001a0.AbstractC0001a;

/* JADX INFO: renamed from: z.m */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12946m {

    /* JADX INFO: renamed from: a */
    public static final Object f47868a = new Object();

    /* JADX INFO: renamed from: b */
    public static final Object[] f47869b = new Object[0];

    /* JADX INFO: renamed from: c */
    public static final Object f47870c = new Object();

    /* JADX INFO: renamed from: a */
    public static final int m22441a(C12937f c12937f, Object obj, int i11) {
        int i12 = c12937f.f47855c;
        if (i12 == 0) {
            return -1;
        }
        try {
            int iM3a = AbstractC0001a.m3a(i12, i11, c12937f.f47853a);
            if (iM3a < 0 || AbstractC6405j.m14274b(obj, c12937f.f47854b[iM3a])) {
                return iM3a;
            }
            int i13 = iM3a + 1;
            while (i13 < i12 && c12937f.f47853a[i13] == i11) {
                if (AbstractC6405j.m14274b(obj, c12937f.f47854b[i13])) {
                    return i13;
                }
                i13++;
            }
            for (int i14 = iM3a - 1; i14 >= 0 && c12937f.f47853a[i14] == i11; i14--) {
                if (AbstractC6405j.m14274b(obj, c12937f.f47854b[i14])) {
                    return i14;
                }
            }
            return ~i13;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }
}
