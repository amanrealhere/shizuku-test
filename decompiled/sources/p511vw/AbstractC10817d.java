package p511vw;

import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.Stack;
import p334o2.C7783n;

/* JADX INFO: renamed from: vw.d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC10817d implements Iterable {

    /* JADX INFO: renamed from: a */
    public static final C10846w f43128a = new C10846w(new byte[0]);

    /* JADX INFO: renamed from: e */
    public static AbstractC10817d m20155e(int i11, Iterator it) {
        if (i11 == 1) {
            return (AbstractC10817d) it.next();
        }
        int i12 = i11 >>> 1;
        return m20155e(i12, it).m20157f(m20155e(i11 - i12, it));
    }

    /* JADX INFO: renamed from: q */
    public static C10815c m20156q() {
        return new C10815c();
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC10817d m20157f(AbstractC10817d abstractC10817d) {
        int size = size();
        int size2 = abstractC10817d.size();
        if (((long) size) + ((long) size2) >= 2147483647L) {
            StringBuilder sb2 = new StringBuilder(53);
            sb2.append("ByteString would be too long: ");
            sb2.append(size);
            sb2.append("+");
            sb2.append(size2);
            throw new IllegalArgumentException(sb2.toString());
        }
        int[] iArr = C10849z.f43173H;
        C10849z c10849z = this instanceof C10849z ? (C10849z) this : null;
        if (abstractC10817d.size() == 0) {
            return this;
        }
        if (size() == 0) {
            return abstractC10817d;
        }
        int size3 = abstractC10817d.size() + size();
        if (size3 < 128) {
            int size4 = size();
            int size5 = abstractC10817d.size();
            byte[] bArr = new byte[size4 + size5];
            m20158h(bArr, 0, 0, size4);
            abstractC10817d.m20158h(bArr, 0, size4, size5);
            return new C10846w(bArr);
        }
        if (c10849z != null) {
            AbstractC10817d abstractC10817d2 = c10849z.f43176d;
            if (abstractC10817d.size() + abstractC10817d2.size() < 128) {
                int size6 = abstractC10817d2.size();
                int size7 = abstractC10817d.size();
                byte[] bArr2 = new byte[size6 + size7];
                abstractC10817d2.m20158h(bArr2, 0, 0, size6);
                abstractC10817d.m20158h(bArr2, 0, size6, size7);
                return new C10849z(c10849z.f43175c, new C10846w(bArr2));
            }
        }
        if (c10849z != null) {
            AbstractC10817d abstractC10817d3 = c10849z.f43176d;
            AbstractC10817d abstractC10817d4 = c10849z.f43175c;
            if (abstractC10817d4.mo20160k() > abstractC10817d3.mo20160k() && c10849z.f43178f > abstractC10817d.mo20160k()) {
                return new C10849z(abstractC10817d4, new C10849z(abstractC10817d3, abstractC10817d));
            }
        }
        if (size3 >= C10849z.f43173H[Math.max(mo20160k(), abstractC10817d.mo20160k()) + 1]) {
            return new C10849z(this, abstractC10817d);
        }
        C7783n c7783n = new C7783n(19);
        c7783n.m16478o(this);
        c7783n.m16478o(abstractC10817d);
        Stack stack = (Stack) c7783n.f32546a;
        AbstractC10817d c10849z2 = (AbstractC10817d) stack.pop();
        while (!stack.isEmpty()) {
            c10849z2 = new C10849z((AbstractC10817d) stack.pop(), c10849z2);
        }
        return c10849z2;
    }

    /* JADX INFO: renamed from: h */
    public final void m20158h(byte[] bArr, int i11, int i12, int i13) {
        if (i11 < 0) {
            StringBuilder sb2 = new StringBuilder(30);
            sb2.append("Source offset < 0: ");
            sb2.append(i11);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        if (i12 < 0) {
            StringBuilder sb3 = new StringBuilder(30);
            sb3.append("Target offset < 0: ");
            sb3.append(i12);
            throw new IndexOutOfBoundsException(sb3.toString());
        }
        if (i13 < 0) {
            StringBuilder sb4 = new StringBuilder(23);
            sb4.append("Length < 0: ");
            sb4.append(i13);
            throw new IndexOutOfBoundsException(sb4.toString());
        }
        int i14 = i11 + i13;
        if (i14 > size()) {
            StringBuilder sb5 = new StringBuilder(34);
            sb5.append("Source end offset < 0: ");
            sb5.append(i14);
            throw new IndexOutOfBoundsException(sb5.toString());
        }
        int i15 = i12 + i13;
        if (i15 <= bArr.length) {
            if (i13 > 0) {
                mo20159j(bArr, i11, i12, i13);
            }
        } else {
            StringBuilder sb6 = new StringBuilder(34);
            sb6.append("Target end offset < 0: ");
            sb6.append(i15);
            throw new IndexOutOfBoundsException(sb6.toString());
        }
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo20159j(byte[] bArr, int i11, int i12, int i13);

    /* JADX INFO: renamed from: k */
    public abstract int mo20160k();

    /* JADX INFO: renamed from: l */
    public abstract boolean mo20161l();

    /* JADX INFO: renamed from: m */
    public abstract boolean mo20162m();

    /* JADX INFO: renamed from: r */
    public abstract int mo20163r(int i11, int i12, int i13);

    /* JADX INFO: renamed from: s */
    public abstract int mo20164s(int i11, int i12, int i13);

    public abstract int size();

    /* JADX INFO: renamed from: t */
    public abstract int mo20165t();

    public final String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }

    /* JADX INFO: renamed from: v */
    public abstract String mo20166v();

    /* JADX INFO: renamed from: w */
    public final String m20167w() {
        try {
            return mo20166v();
        } catch (UnsupportedEncodingException e2) {
            throw new RuntimeException("UTF-8 not supported?", e2);
        }
    }

    /* JADX INFO: renamed from: x */
    public abstract void mo20168x(OutputStream outputStream, int i11, int i12);
}
