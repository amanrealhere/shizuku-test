package p600z;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.util.Arrays;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p001a0.AbstractC0001a;

/* JADX INFO: renamed from: z.g0 */
/* JADX INFO: loaded from: classes.dex */
public final class C12940g0 implements Cloneable {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ int[] f47860a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object[] f47861b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ int f47862c;

    public C12940g0(int i11) {
        int i12;
        int i13 = 4;
        while (true) {
            i12 = 40;
            if (i13 >= 32) {
                break;
            }
            int i14 = (1 << i13) - 12;
            if (40 <= i14) {
                i12 = i14;
                break;
            }
            i13++;
        }
        int i15 = i12 / 4;
        this.f47860a = new int[i15];
        this.f47861b = new Object[i15];
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C12940g0 clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        AbstractC6405j.m14276d(objClone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        C12940g0 c12940g0 = (C12940g0) objClone;
        c12940g0.f47860a = (int[]) this.f47860a.clone();
        c12940g0.f47861b = (Object[]) this.f47861b.clone();
        return c12940g0;
    }

    /* JADX INFO: renamed from: b */
    public final Object m22438b(int i11) {
        Object obj;
        int iM3a = AbstractC0001a.m3a(this.f47862c, i11, this.f47860a);
        if (iM3a < 0 || (obj = this.f47861b[iM3a]) == AbstractC12946m.f47870c) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: c */
    public final void m22439c(int i11, Object obj) {
        int iM3a = AbstractC0001a.m3a(this.f47862c, i11, this.f47860a);
        if (iM3a >= 0) {
            this.f47861b[iM3a] = obj;
            return;
        }
        int i12 = ~iM3a;
        int i13 = this.f47862c;
        if (i12 < i13) {
            Object[] objArr = this.f47861b;
            if (objArr[i12] == AbstractC12946m.f47870c) {
                this.f47860a[i12] = i11;
                objArr[i12] = obj;
                return;
            }
        }
        if (i13 >= this.f47860a.length) {
            int i14 = (i13 + 1) * 4;
            for (int i15 = 4; i15 < 32; i15++) {
                int i16 = (1 << i15) - 12;
                if (i14 <= i16) {
                    i14 = i16;
                    break;
                }
            }
            int i17 = i14 / 4;
            int[] iArrCopyOf = Arrays.copyOf(this.f47860a, i17);
            AbstractC6405j.m14277e(iArrCopyOf, "copyOf(...)");
            this.f47860a = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f47861b, i17);
            AbstractC6405j.m14277e(objArrCopyOf, "copyOf(...)");
            this.f47861b = objArrCopyOf;
        }
        int i18 = this.f47862c;
        if (i18 - i12 != 0) {
            int[] iArr = this.f47860a;
            int i19 = i12 + 1;
            AbstractC7329l.m15692i(i19, i12, iArr, iArr, i18);
            Object[] objArr2 = this.f47861b;
            AbstractC7329l.m15691h(i19, i12, this.f47862c, objArr2, objArr2);
        }
        this.f47860a[i12] = i11;
        this.f47861b[i12] = obj;
        this.f47862c++;
    }

    /* JADX INFO: renamed from: d */
    public final Object m22440d(int i11) {
        Object[] objArr = this.f47861b;
        if (i11 < objArr.length) {
            return objArr[i11];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public final String toString() {
        int i11 = this.f47862c;
        if (i11 <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(i11 * 28);
        sb2.append('{');
        int i12 = this.f47862c;
        for (int i13 = 0; i13 < i12; i13++) {
            if (i13 > 0) {
                sb2.append(ArcCommonLog.TAG_COMMA);
            }
            sb2.append(this.f47860a[i13]);
            sb2.append('=');
            Object objM22440d = m22440d(i13);
            if (objM22440d != this) {
                sb2.append(objM22440d);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        return string;
    }
}
