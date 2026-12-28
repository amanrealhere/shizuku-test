package p430rr;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.InvalidMarkException;
import java.util.ArrayDeque;
import java.util.Iterator;

/* JADX INFO: renamed from: rr.d0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8994d0 extends AbstractC8993d {

    /* JADX INFO: renamed from: a */
    public final ArrayDeque f37362a;

    /* JADX INFO: renamed from: b */
    public ArrayDeque f37363b;

    /* JADX INFO: renamed from: c */
    public int f37364c;

    /* JADX INFO: renamed from: d */
    public boolean f37365d;

    /* JADX INFO: renamed from: e */
    public int f37366e;

    /* JADX INFO: renamed from: f */
    public static final C9035j f37360f = new C9035j(1);

    /* JADX INFO: renamed from: s */
    public static final C9035j f37361s = new C9035j(2);

    /* JADX INFO: renamed from: H */
    public static final C9035j f37358H = new C9035j(3);

    /* JADX INFO: renamed from: L */
    public static final C9035j f37359L = new C9035j(4);

    public C8994d0() {
        this.f37366e = 0;
        this.f37362a = new ArrayDeque();
    }

    /* JADX INFO: renamed from: D */
    public final void m18295D(int i11) throws IOException {
        ArrayDeque arrayDeque;
        if (this.f37365d) {
            return;
        }
        AbstractC8993d[] abstractC8993dArr = new AbstractC8993d[i11];
        int i12 = i11 - 1;
        int iMo18293s = 0;
        while (true) {
            arrayDeque = this.f37362a;
            if (i12 < 0) {
                break;
            }
            AbstractC8993d abstractC8993d = (AbstractC8993d) arrayDeque.pollLast();
            abstractC8993dArr[i12] = abstractC8993d;
            iMo18293s += abstractC8993d.mo18293s();
            i12--;
        }
        byte[] bArr = new byte[iMo18293s];
        int i13 = 0;
        for (int i14 = 0; i14 < i11; i14++) {
            AbstractC8993d abstractC8993d2 = abstractC8993dArr[i14];
            int iMo18293s2 = abstractC8993d2.mo18293s();
            abstractC8993d2.mo18290j(i13, iMo18293s2, bArr);
            i13 += iMo18293s2;
            abstractC8993d2.close();
        }
        C8998d4 c8998d4 = AbstractC9005e4.f37387a;
        arrayDeque.add(new C8998d4(0, iMo18293s, bArr));
    }

    /* JADX INFO: renamed from: F */
    public final int m18296F(InterfaceC8987c0 interfaceC8987c0, int i11, Object obj, int i12) throws IOException {
        m18286a(i11);
        ArrayDeque arrayDeque = this.f37362a;
        if (!arrayDeque.isEmpty() && ((AbstractC8993d) arrayDeque.peek()).mo18293s() == 0) {
            m18299y();
        }
        while (i11 > 0 && !arrayDeque.isEmpty()) {
            AbstractC8993d abstractC8993d = (AbstractC8993d) arrayDeque.peek();
            int iMin = Math.min(i11, abstractC8993d.mo18293s());
            i12 = interfaceC8987c0.mo18283b(abstractC8993d, iMin, obj, i12);
            i11 -= iMin;
            this.f37364c -= iMin;
            if (((AbstractC8993d) arrayDeque.peek()).mo18293s() == 0) {
                m18299y();
            }
        }
        if (i11 <= 0) {
            return i12;
        }
        throw new AssertionError("Failed executing read operation");
    }

    /* JADX INFO: renamed from: J */
    public final int m18297J(C9035j c9035j, int i11, Object obj, int i12) {
        try {
            return m18296F(c9035j, i11, obj, i12);
        } catch (IOException e2) {
            throw new AssertionError(e2);
        }
    }

    @Override // p430rr.AbstractC8993d, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        while (true) {
            ArrayDeque arrayDeque = this.f37362a;
            if (arrayDeque.isEmpty()) {
                break;
            } else {
                ((AbstractC8993d) arrayDeque.remove()).close();
            }
        }
        if (this.f37363b != null) {
            while (!this.f37363b.isEmpty()) {
                ((AbstractC8993d) this.f37363b.remove()).close();
            }
        }
        this.f37366e = 0;
    }

    @Override // p430rr.AbstractC8993d
    /* JADX INFO: renamed from: d */
    public final void mo18287d() throws IOException {
        ArrayDeque arrayDeque = this.f37363b;
        ArrayDeque arrayDeque2 = this.f37362a;
        if (arrayDeque == null) {
            this.f37363b = new ArrayDeque(Math.min(arrayDeque2.size(), 16));
        }
        while (!this.f37363b.isEmpty()) {
            ((AbstractC8993d) this.f37363b.remove()).close();
        }
        this.f37365d = true;
        AbstractC8993d abstractC8993d = (AbstractC8993d) arrayDeque2.peek();
        if (abstractC8993d != null) {
            abstractC8993d.mo18287d();
        }
    }

    @Override // p430rr.AbstractC8993d
    /* JADX INFO: renamed from: e */
    public final boolean mo18288e() {
        Iterator it = this.f37362a.iterator();
        while (it.hasNext()) {
            if (!((AbstractC8993d) it.next()).mo18288e()) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [rr.d] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [rr.d] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [rr.d0] */
    /* JADX WARN: Type inference failed for: r1v3, types: [rr.d0] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    @Override // p430rr.AbstractC8993d
    /* JADX INFO: renamed from: h */
    public final AbstractC8993d mo18289h(int i11) throws IOException {
        AbstractC8993d abstractC8993dMo18289h;
        int i12;
        AbstractC8993d abstractC8993dMo18289h2;
        ?? r1;
        ?? r5;
        if (i11 <= 0) {
            return AbstractC9005e4.f37387a;
        }
        m18286a(i11);
        this.f37364c -= i11;
        ?? r11 = 0;
        ?? c8994d0 = 0;
        while (true) {
            ArrayDeque arrayDeque = this.f37362a;
            AbstractC8993d abstractC8993d = (AbstractC8993d) arrayDeque.peek();
            int iMo18293s = abstractC8993d.mo18293s();
            if (iMo18293s > i11) {
                abstractC8993dMo18289h2 = abstractC8993d.mo18289h(i11);
                i12 = 0;
            } else {
                if (this.f37365d) {
                    abstractC8993dMo18289h = abstractC8993d.mo18289h(iMo18293s);
                    m18299y();
                } else {
                    abstractC8993dMo18289h = (AbstractC8993d) arrayDeque.poll();
                    if (this.f37366e > arrayDeque.size()) {
                        this.f37366e = arrayDeque.size();
                    }
                }
                AbstractC8993d abstractC8993d2 = abstractC8993dMo18289h;
                i12 = i11 - iMo18293s;
                abstractC8993dMo18289h2 = abstractC8993d2;
            }
            if (r11 == 0) {
                r5 = abstractC8993dMo18289h2;
                r1 = c8994d0;
            } else {
                if (c8994d0 == 0) {
                    c8994d0 = new C8994d0(i12 != 0 ? Math.min(arrayDeque.size() + 2, 16) : 2);
                    c8994d0.m18298x(r11);
                    r11 = c8994d0;
                }
                c8994d0.m18298x(abstractC8993dMo18289h2);
                r5 = r11;
                r1 = c8994d0;
            }
            if (i12 <= 0) {
                return r5;
            }
            i11 = i12;
            r11 = r5;
            c8994d0 = r1;
        }
    }

    @Override // p430rr.AbstractC8993d
    /* JADX INFO: renamed from: j */
    public final void mo18290j(int i11, int i12, byte[] bArr) {
        m18297J(f37358H, i12, bArr, i11);
    }

    @Override // p430rr.AbstractC8993d
    /* JADX INFO: renamed from: l */
    public final void mo18291l(OutputStream outputStream, int i11) throws IOException {
        m18296F(f37359L, i11, outputStream, 0);
    }

    @Override // p430rr.AbstractC8993d
    /* JADX INFO: renamed from: r */
    public final int mo18292r() {
        return m18297J(f37360f, 1, null, 0);
    }

    @Override // p430rr.AbstractC8993d
    public final void reset() {
        if (!this.f37365d) {
            throw new InvalidMarkException();
        }
        ArrayDeque arrayDeque = this.f37362a;
        AbstractC8993d abstractC8993d = (AbstractC8993d) arrayDeque.peek();
        if (abstractC8993d != null) {
            int iMo18293s = abstractC8993d.mo18293s();
            abstractC8993d.reset();
            this.f37364c = (abstractC8993d.mo18293s() - iMo18293s) + this.f37364c;
        }
        while (true) {
            AbstractC8993d abstractC8993d2 = (AbstractC8993d) this.f37363b.pollLast();
            if (abstractC8993d2 == null) {
                return;
            }
            abstractC8993d2.reset();
            arrayDeque.addFirst(abstractC8993d2);
            this.f37364c = abstractC8993d2.mo18293s() + this.f37364c;
        }
    }

    @Override // p430rr.AbstractC8993d
    /* JADX INFO: renamed from: s */
    public final int mo18293s() {
        return this.f37364c;
    }

    @Override // p430rr.AbstractC8993d
    /* JADX INFO: renamed from: t */
    public final void mo18294t(int i11) {
        m18297J(f37361s, i11, null, 0);
    }

    /* JADX INFO: renamed from: x */
    public final void m18298x(AbstractC8993d abstractC8993d) throws IOException {
        boolean z9 = this.f37365d;
        ArrayDeque arrayDeque = this.f37362a;
        boolean z11 = z9 && arrayDeque.isEmpty();
        int iMo18293s = abstractC8993d.mo18293s();
        if (iMo18293s >= 1024) {
            int i11 = this.f37366e;
            if (i11 > 1) {
                m18295D(i11);
            }
            this.f37366e = 0;
            arrayDeque.add(abstractC8993d);
            this.f37364c += iMo18293s;
        } else {
            arrayDeque.add(abstractC8993d);
            this.f37364c += iMo18293s;
            int i12 = this.f37366e + 1;
            this.f37366e = i12;
            if (i12 >= 1000) {
                m18295D(i12);
                this.f37366e = 0;
            }
        }
        if (z11) {
            ((AbstractC8993d) arrayDeque.peek()).mo18287d();
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m18299y() throws IOException {
        boolean z9 = this.f37365d;
        ArrayDeque arrayDeque = this.f37362a;
        if (z9) {
            this.f37363b.add((AbstractC8993d) arrayDeque.remove());
            AbstractC8993d abstractC8993d = (AbstractC8993d) arrayDeque.peek();
            if (abstractC8993d != null) {
                abstractC8993d.mo18287d();
            }
        } else {
            ((AbstractC8993d) arrayDeque.remove()).close();
        }
        if (this.f37366e > arrayDeque.size()) {
            this.f37366e = arrayDeque.size();
        }
    }

    public C8994d0(int i11) {
        this.f37366e = 0;
        this.f37362a = new ArrayDeque(i11);
    }
}
