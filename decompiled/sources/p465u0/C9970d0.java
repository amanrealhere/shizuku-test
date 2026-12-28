package p465u0;

import androidx.datastore.preferences.protobuf.C0371k;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.Arrays;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p004a3.C0076d;
import p008a7.C0138j0;
import p450t0.C9629d;
import p450t0.C9674r1;
import p578y9.AbstractC12440i0;

/* JADX INFO: renamed from: u0.d0 */
/* JADX INFO: loaded from: classes.dex */
public final class C9970d0 extends AbstractC12440i0 {

    /* JADX INFO: renamed from: b */
    public int f40839b;

    /* JADX INFO: renamed from: d */
    public int f40841d;

    /* JADX INFO: renamed from: f */
    public int f40843f;

    /* JADX INFO: renamed from: g */
    public int f40844g;

    /* JADX INFO: renamed from: h */
    public int f40845h;

    /* JADX INFO: renamed from: a */
    public AbstractC9968c0[] f40838a = new AbstractC9968c0[16];

    /* JADX INFO: renamed from: c */
    public int[] f40840c = new int[16];

    /* JADX INFO: renamed from: e */
    public Object[] f40842e = new Object[16];

    /* JADX INFO: renamed from: a */
    public static final int m19257a(C9970d0 c9970d0, int i11) {
        c9970d0.getClass();
        if (i11 == 0) {
            return 0;
        }
        return (-1) >>> (32 - i11);
    }

    /* JADX INFO: renamed from: b */
    public final void m19258b() {
        this.f40839b = 0;
        this.f40841d = 0;
        AbstractC7329l.m15700q(0, this.f40843f, null, this.f40842e);
        this.f40843f = 0;
    }

    /* JADX INFO: renamed from: c */
    public final void m19259c(C0076d c0076d, C9674r1 c9674r1, C0138j0 c0138j0) {
        int i11;
        if (m19261e()) {
            C0371k c0371k = new C0371k(this);
            C9970d0 c9970d0 = (C9970d0) c0371k.f1678e;
            do {
                AbstractC9968c0 abstractC9968c0 = c9970d0.f40838a[c0371k.f1675b];
                AbstractC6405j.m14275c(abstractC9968c0);
                abstractC9968c0.mo19249a(c0371k, c0076d, c9674r1, c0138j0);
                int i12 = c0371k.f1675b;
                if (i12 >= c9970d0.f40839b) {
                    break;
                }
                AbstractC9968c0 abstractC9968c1 = c9970d0.f40838a[i12];
                AbstractC6405j.m14275c(abstractC9968c1);
                c0371k.f1676c += abstractC9968c1.f40835a;
                c0371k.f1677d += abstractC9968c1.f40836b;
                i11 = c0371k.f1675b + 1;
                c0371k.f1675b = i11;
            } while (i11 < c9970d0.f40839b);
        }
        m19258b();
    }

    /* JADX INFO: renamed from: d */
    public final boolean m19260d() {
        return this.f40839b == 0;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m19261e() {
        return this.f40839b != 0;
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC9968c0 m19262f() {
        AbstractC9968c0 abstractC9968c0 = this.f40838a[this.f40839b - 1];
        AbstractC6405j.m14275c(abstractC9968c0);
        return abstractC9968c0;
    }

    /* JADX INFO: renamed from: g */
    public final void m19263g(AbstractC9968c0 abstractC9968c0) {
        int i11 = abstractC9968c0.f40835a;
        int i12 = abstractC9968c0.f40836b;
        if (i11 == 0 && i12 == 0) {
            m19264h(abstractC9968c0);
            return;
        }
        C9629d.m18756N("Cannot push " + abstractC9968c0 + " without arguments because it expects " + i11 + " ints and " + i12 + " objects.");
        throw null;
    }

    /* JADX INFO: renamed from: h */
    public final void m19264h(AbstractC9968c0 abstractC9968c0) {
        this.f40844g = 0;
        this.f40845h = 0;
        int i11 = this.f40839b;
        AbstractC9968c0[] abstractC9968c0Arr = this.f40838a;
        int length = abstractC9968c0Arr.length;
        int i12 = SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
        if (i11 == length) {
            Object[] objArrCopyOf = Arrays.copyOf(abstractC9968c0Arr, i11 + (i11 > 1024 ? 1024 : i11));
            AbstractC6405j.m14277e(objArrCopyOf, "copyOf(this, newSize)");
            this.f40838a = (AbstractC9968c0[]) objArrCopyOf;
        }
        int i13 = this.f40841d;
        int i14 = abstractC9968c0.f40835a;
        int i15 = abstractC9968c0.f40836b;
        int i16 = i13 + i14;
        int[] iArr = this.f40840c;
        int length2 = iArr.length;
        if (i16 > length2) {
            int i17 = length2 + (length2 > 1024 ? 1024 : length2);
            if (i17 >= i16) {
                i16 = i17;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i16);
            AbstractC6405j.m14277e(iArrCopyOf, "copyOf(this, newSize)");
            this.f40840c = iArrCopyOf;
        }
        int i18 = this.f40843f + i15;
        Object[] objArr = this.f40842e;
        int length3 = objArr.length;
        if (i18 > length3) {
            if (length3 <= 1024) {
                i12 = length3;
            }
            int i19 = length3 + i12;
            if (i19 >= i18) {
                i18 = i19;
            }
            Object[] objArrCopyOf2 = Arrays.copyOf(objArr, i18);
            AbstractC6405j.m14277e(objArrCopyOf2, "copyOf(this, newSize)");
            this.f40842e = objArrCopyOf2;
        }
        AbstractC9968c0[] abstractC9968c0Arr2 = this.f40838a;
        int i21 = this.f40839b;
        this.f40839b = i21 + 1;
        abstractC9968c0Arr2[i21] = abstractC9968c0;
        this.f40841d += abstractC9968c0.f40835a;
        this.f40843f += i15;
    }
}
