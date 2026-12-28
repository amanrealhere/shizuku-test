package cd;

import bd.C1116l;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import p193hd.C5412a;
import p193hd.C5415d;
import p193hd.EnumC5413b;
import p610zc.C13109m;
import p610zc.C13112p;
import p610zc.C13113q;
import p610zc.C13115s;
import p610zc.EnumC13122z;

/* JADX INFO: renamed from: cd.u */
/* JADX INFO: loaded from: classes.dex */
public final class C1684u extends C5412a {

    /* JADX INFO: renamed from: l2 */
    public static final C1680s f6701l2 = new C1680s();

    /* JADX INFO: renamed from: m2 */
    public static final Object f6702m2 = new Object();

    /* JADX INFO: renamed from: h2 */
    public Object[] f6703h2;

    /* JADX INFO: renamed from: i2 */
    public int f6704i2;

    /* JADX INFO: renamed from: j2 */
    public String[] f6705j2;

    /* JADX INFO: renamed from: k2 */
    public int[] f6706k2;

    @Override // p193hd.C5412a
    /* JADX INFO: renamed from: J */
    public final boolean mo3500J() {
        m3513r0(EnumC5413b.BOOLEAN);
        boolean zMo3820h = ((C13115s) m3519w0()).mo3820h();
        int i11 = this.f6704i2;
        if (i11 > 0) {
            int[] iArr = this.f6706k2;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
        }
        return zMo3820h;
    }

    @Override // p193hd.C5412a
    /* JADX INFO: renamed from: L */
    public final double mo3501L() throws C5415d {
        EnumC5413b enumC5413bMo3509g0 = mo3509g0();
        EnumC5413b enumC5413b = EnumC5413b.NUMBER;
        if (enumC5413bMo3509g0 != enumC5413b && enumC5413bMo3509g0 != EnumC5413b.STRING) {
            throw new IllegalStateException("Expected " + enumC5413b + " but was " + enumC5413bMo3509g0 + m3516t0());
        }
        double dMo3821j = ((C13115s) m3518v0()).mo3821j();
        if (this.f25086b != EnumC13122z.LENIENT && (Double.isNaN(dMo3821j) || Double.isInfinite(dMo3821j))) {
            throw new C5415d("JSON forbids NaN and infinities: " + dMo3821j);
        }
        m3519w0();
        int i11 = this.f6704i2;
        if (i11 > 0) {
            int[] iArr = this.f6706k2;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
        }
        return dMo3821j;
    }

    @Override // p193hd.C5412a
    /* JADX INFO: renamed from: M */
    public final int mo3502M() {
        EnumC5413b enumC5413bMo3509g0 = mo3509g0();
        EnumC5413b enumC5413b = EnumC5413b.NUMBER;
        if (enumC5413bMo3509g0 != enumC5413b && enumC5413bMo3509g0 != EnumC5413b.STRING) {
            throw new IllegalStateException("Expected " + enumC5413b + " but was " + enumC5413bMo3509g0 + m3516t0());
        }
        int iMo3823l = ((C13115s) m3518v0()).mo3823l();
        m3519w0();
        int i11 = this.f6704i2;
        if (i11 > 0) {
            int[] iArr = this.f6706k2;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
        }
        return iMo3823l;
    }

    @Override // p193hd.C5412a
    /* JADX INFO: renamed from: P */
    public final long mo3503P() {
        EnumC5413b enumC5413bMo3509g0 = mo3509g0();
        EnumC5413b enumC5413b = EnumC5413b.NUMBER;
        if (enumC5413bMo3509g0 != enumC5413b && enumC5413bMo3509g0 != EnumC5413b.STRING) {
            throw new IllegalStateException("Expected " + enumC5413b + " but was " + enumC5413bMo3509g0 + m3516t0());
        }
        long jMo3827s = ((C13115s) m3518v0()).mo3827s();
        m3519w0();
        int i11 = this.f6704i2;
        if (i11 > 0) {
            int[] iArr = this.f6706k2;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
        }
        return jMo3827s;
    }

    @Override // p193hd.C5412a
    /* JADX INFO: renamed from: T */
    public final String mo3504T() {
        return m3517u0(false);
    }

    @Override // p193hd.C5412a
    /* JADX INFO: renamed from: W */
    public final void mo3505W() {
        m3513r0(EnumC5413b.NULL);
        m3519w0();
        int i11 = this.f6704i2;
        if (i11 > 0) {
            int[] iArr = this.f6706k2;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
        }
    }

    @Override // p193hd.C5412a
    /* JADX INFO: renamed from: a */
    public final void mo3506a() {
        m3513r0(EnumC5413b.BEGIN_ARRAY);
        m3521x0(((C13109m) m3518v0()).f48316a.iterator());
        this.f6706k2[this.f6704i2 - 1] = 0;
    }

    @Override // p193hd.C5412a
    /* JADX INFO: renamed from: a0 */
    public final String mo3507a0() {
        EnumC5413b enumC5413bMo3509g0 = mo3509g0();
        EnumC5413b enumC5413b = EnumC5413b.STRING;
        if (enumC5413bMo3509g0 != enumC5413b && enumC5413bMo3509g0 != EnumC5413b.NUMBER) {
            throw new IllegalStateException("Expected " + enumC5413b + " but was " + enumC5413bMo3509g0 + m3516t0());
        }
        String strMo3828t = ((C13115s) m3519w0()).mo3828t();
        int i11 = this.f6704i2;
        if (i11 > 0) {
            int[] iArr = this.f6706k2;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
        }
        return strMo3828t;
    }

    @Override // p193hd.C5412a, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f6703h2 = new Object[]{f6702m2};
        this.f6704i2 = 1;
    }

    @Override // p193hd.C5412a
    /* JADX INFO: renamed from: d */
    public final void mo3508d() {
        m3513r0(EnumC5413b.BEGIN_OBJECT);
        m3521x0(((C1116l) ((C13113q) m3518v0()).f48318a.entrySet()).iterator());
    }

    @Override // p193hd.C5412a
    /* JADX INFO: renamed from: g0 */
    public final EnumC5413b mo3509g0() {
        if (this.f6704i2 == 0) {
            return EnumC5413b.END_DOCUMENT;
        }
        Object objM3518v0 = m3518v0();
        if (objM3518v0 instanceof Iterator) {
            boolean z9 = this.f6703h2[this.f6704i2 - 2] instanceof C13113q;
            Iterator it = (Iterator) objM3518v0;
            if (!it.hasNext()) {
                return z9 ? EnumC5413b.END_OBJECT : EnumC5413b.END_ARRAY;
            }
            if (z9) {
                return EnumC5413b.NAME;
            }
            m3521x0(it.next());
            return mo3509g0();
        }
        if (objM3518v0 instanceof C13113q) {
            return EnumC5413b.BEGIN_OBJECT;
        }
        if (objM3518v0 instanceof C13109m) {
            return EnumC5413b.BEGIN_ARRAY;
        }
        if (objM3518v0 instanceof C13115s) {
            Serializable serializable = ((C13115s) objM3518v0).f48319a;
            if (serializable instanceof String) {
                return EnumC5413b.STRING;
            }
            if (serializable instanceof Boolean) {
                return EnumC5413b.BOOLEAN;
            }
            if (serializable instanceof Number) {
                return EnumC5413b.NUMBER;
            }
            throw new AssertionError();
        }
        if (objM3518v0 instanceof C13112p) {
            return EnumC5413b.NULL;
        }
        if (objM3518v0 == f6702m2) {
            throw new IllegalStateException("JsonReader is closed");
        }
        throw new C5415d("Custom JsonElement subclass " + objM3518v0.getClass().getName() + " is not supported");
    }

    @Override // p193hd.C5412a
    /* JADX INFO: renamed from: j */
    public final void mo3510j() {
        m3513r0(EnumC5413b.END_ARRAY);
        m3519w0();
        m3519w0();
        int i11 = this.f6704i2;
        if (i11 > 0) {
            int[] iArr = this.f6706k2;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
        }
    }

    @Override // p193hd.C5412a
    /* JADX INFO: renamed from: l */
    public final void mo3511l() {
        m3513r0(EnumC5413b.END_OBJECT);
        this.f6705j2[this.f6704i2 - 1] = null;
        m3519w0();
        m3519w0();
        int i11 = this.f6704i2;
        if (i11 > 0) {
            int[] iArr = this.f6706k2;
            int i12 = i11 - 1;
            iArr[i12] = iArr[i12] + 1;
        }
    }

    @Override // p193hd.C5412a
    /* JADX INFO: renamed from: n0 */
    public final void mo3512n0() {
        int i11 = AbstractC1682t.f6700a[mo3509g0().ordinal()];
        if (i11 == 1) {
            m3517u0(true);
            return;
        }
        if (i11 == 2) {
            mo3510j();
            return;
        }
        if (i11 == 3) {
            mo3511l();
            return;
        }
        if (i11 != 4) {
            m3519w0();
            int i12 = this.f6704i2;
            if (i12 > 0) {
                int[] iArr = this.f6706k2;
                int i13 = i12 - 1;
                iArr[i13] = iArr[i13] + 1;
            }
        }
    }

    /* JADX INFO: renamed from: r0 */
    public final void m3513r0(EnumC5413b enumC5413b) {
        if (mo3509g0() == enumC5413b) {
            return;
        }
        throw new IllegalStateException("Expected " + enumC5413b + " but was " + mo3509g0() + m3516t0());
    }

    @Override // p193hd.C5412a
    /* JADX INFO: renamed from: s */
    public final String mo3514s() {
        return m3515s0(false);
    }

    /* JADX INFO: renamed from: s0 */
    public final String m3515s0(boolean z9) {
        StringBuilder sb2 = new StringBuilder("$");
        int i11 = 0;
        while (true) {
            int i12 = this.f6704i2;
            if (i11 >= i12) {
                return sb2.toString();
            }
            Object[] objArr = this.f6703h2;
            Object obj = objArr[i11];
            if (obj instanceof C13109m) {
                i11++;
                if (i11 < i12 && (objArr[i11] instanceof Iterator)) {
                    int i13 = this.f6706k2[i11];
                    if (z9 && i13 > 0 && (i11 == i12 - 1 || i11 == i12 - 2)) {
                        i13--;
                    }
                    sb2.append('[');
                    sb2.append(i13);
                    sb2.append(']');
                }
            } else if ((obj instanceof C13113q) && (i11 = i11 + 1) < i12 && (objArr[i11] instanceof Iterator)) {
                sb2.append('.');
                String str = this.f6705j2[i11];
                if (str != null) {
                    sb2.append(str);
                }
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: t0 */
    public final String m3516t0() {
        return " at path " + m3515s0(false);
    }

    @Override // p193hd.C5412a
    public final String toString() {
        return C1684u.class.getSimpleName() + m3516t0();
    }

    /* JADX INFO: renamed from: u0 */
    public final String m3517u0(boolean z9) {
        m3513r0(EnumC5413b.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) m3518v0()).next();
        String str = (String) entry.getKey();
        this.f6705j2[this.f6704i2 - 1] = z9 ? "<skipped>" : str;
        m3521x0(entry.getValue());
        return str;
    }

    /* JADX INFO: renamed from: v0 */
    public final Object m3518v0() {
        return this.f6703h2[this.f6704i2 - 1];
    }

    /* JADX INFO: renamed from: w0 */
    public final Object m3519w0() {
        Object[] objArr = this.f6703h2;
        int i11 = this.f6704i2 - 1;
        this.f6704i2 = i11;
        Object obj = objArr[i11];
        objArr[i11] = null;
        return obj;
    }

    @Override // p193hd.C5412a
    /* JADX INFO: renamed from: x */
    public final String mo3520x() {
        return m3515s0(true);
    }

    /* JADX INFO: renamed from: x0 */
    public final void m3521x0(Object obj) {
        int i11 = this.f6704i2;
        Object[] objArr = this.f6703h2;
        if (i11 == objArr.length) {
            int i12 = i11 * 2;
            this.f6703h2 = Arrays.copyOf(objArr, i12);
            this.f6706k2 = Arrays.copyOf(this.f6706k2, i12);
            this.f6705j2 = (String[]) Arrays.copyOf(this.f6705j2, i12);
        }
        Object[] objArr2 = this.f6703h2;
        int i13 = this.f6704i2;
        this.f6704i2 = i13 + 1;
        objArr2[i13] = obj;
    }

    @Override // p193hd.C5412a
    /* JADX INFO: renamed from: y */
    public final boolean mo3522y() {
        EnumC5413b enumC5413bMo3509g0 = mo3509g0();
        return (enumC5413bMo3509g0 == EnumC5413b.END_OBJECT || enumC5413bMo3509g0 == EnumC5413b.END_ARRAY || enumC5413bMo3509g0 == EnumC5413b.END_DOCUMENT) ? false : true;
    }
}
