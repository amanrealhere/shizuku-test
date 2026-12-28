package p538x0;

import java.util.NoSuchElementException;
import kotlin.jvm.internal.AbstractC6405j;
import p578y9.AbstractC12613rc;

/* JADX INFO: renamed from: x0.i */
/* JADX INFO: loaded from: classes.dex */
public final class C11590i extends AbstractC11582a {

    /* JADX INFO: renamed from: c */
    public int f44842c;

    /* JADX INFO: renamed from: d */
    public Object[] f44843d;

    /* JADX INFO: renamed from: e */
    public boolean f44844e;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public C11590i(Object[] objArr, int i11, int i12, int i13) {
        super(i11, i12);
        this.f44842c = i13;
        Object[] objArr2 = new Object[i13];
        this.f44843d = objArr2;
        ?? r5 = i11 == i12 ? 1 : 0;
        this.f44844e = r5;
        objArr2[0] = objArr;
        m20901b(i11 - r5, 1);
    }

    /* JADX INFO: renamed from: a */
    public final Object m20900a() {
        int i11 = this.f44818a & 31;
        Object obj = this.f44843d[this.f44842c - 1];
        AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type kotlin.Array<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator>");
        return ((Object[]) obj)[i11];
    }

    /* JADX INFO: renamed from: b */
    public final void m20901b(int i11, int i12) {
        int i13 = (this.f44842c - i12) * 5;
        while (i12 < this.f44842c) {
            Object[] objArr = this.f44843d;
            Object obj = objArr[i12 - 1];
            AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr[i12] = ((Object[]) obj)[AbstractC12613rc.m22142a(i11, i13)];
            i13 -= 5;
            i12++;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m20902c(int i11) {
        int i12 = 0;
        while (AbstractC12613rc.m22142a(this.f44818a, i12) == i11) {
            i12 += 5;
        }
        if (i12 > 0) {
            m20901b(this.f44818a, ((this.f44842c - 1) - (i12 / 5)) + 1);
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objM20900a = m20900a();
        int i11 = this.f44818a + 1;
        this.f44818a = i11;
        if (i11 == this.f44819b) {
            this.f44844e = true;
            return objM20900a;
        }
        m20902c(0);
        return objM20900a;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        this.f44818a--;
        if (this.f44844e) {
            this.f44844e = false;
            return m20900a();
        }
        m20902c(31);
        return m20900a();
    }
}
