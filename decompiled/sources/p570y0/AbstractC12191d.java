package p570y0;

import bv.InterfaceC1205a;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: y0.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12191d implements Iterator, InterfaceC1205a {

    /* JADX INFO: renamed from: a */
    public final AbstractC12199l[] f46165a;

    /* JADX INFO: renamed from: b */
    public int f46166b;

    /* JADX INFO: renamed from: c */
    public boolean f46167c = true;

    public AbstractC12191d(C12198k c12198k, AbstractC12199l[] abstractC12199lArr) {
        this.f46165a = abstractC12199lArr;
        abstractC12199lArr[0].m21734a(Integer.bitCount(c12198k.f46178a) * 2, 0, c12198k.f46181d);
        this.f46166b = 0;
        m21707a();
    }

    /* JADX INFO: renamed from: a */
    public final void m21707a() {
        int i11 = this.f46166b;
        AbstractC12199l[] abstractC12199lArr = this.f46165a;
        AbstractC12199l abstractC12199l = abstractC12199lArr[i11];
        if (abstractC12199l.f46184c < abstractC12199l.f46183b) {
            return;
        }
        while (-1 < i11) {
            int iM21708b = m21708b(i11);
            if (iM21708b == -1) {
                AbstractC12199l abstractC12199l2 = abstractC12199lArr[i11];
                int i12 = abstractC12199l2.f46184c;
                Object[] objArr = abstractC12199l2.f46182a;
                if (i12 < objArr.length) {
                    int length = objArr.length;
                    abstractC12199l2.f46184c = i12 + 1;
                    iM21708b = m21708b(i11);
                }
            }
            if (iM21708b != -1) {
                this.f46166b = iM21708b;
                return;
            }
            if (i11 > 0) {
                AbstractC12199l abstractC12199l3 = abstractC12199lArr[i11 - 1];
                int i13 = abstractC12199l3.f46184c;
                int length2 = abstractC12199l3.f46182a.length;
                abstractC12199l3.f46184c = i13 + 1;
            }
            abstractC12199lArr[i11].m21734a(0, 0, C12198k.f46177e.f46181d);
            i11--;
        }
        this.f46167c = false;
    }

    /* JADX INFO: renamed from: b */
    public final int m21708b(int i11) {
        AbstractC12199l[] abstractC12199lArr = this.f46165a;
        AbstractC12199l abstractC12199l = abstractC12199lArr[i11];
        int i12 = abstractC12199l.f46184c;
        if (i12 < abstractC12199l.f46183b) {
            return i11;
        }
        Object[] objArr = abstractC12199l.f46182a;
        if (i12 >= objArr.length) {
            return -1;
        }
        int length = objArr.length;
        Object obj = objArr[i12];
        AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator>");
        C12198k c12198k = (C12198k) obj;
        if (i11 == 6) {
            AbstractC12199l abstractC12199l2 = abstractC12199lArr[i11 + 1];
            Object[] objArr2 = c12198k.f46181d;
            abstractC12199l2.m21734a(objArr2.length, 0, objArr2);
        } else {
            abstractC12199lArr[i11 + 1].m21734a(Integer.bitCount(c12198k.f46178a) * 2, 0, c12198k.f46181d);
        }
        return m21708b(i11 + 1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f46167c;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.f46167c) {
            throw new NoSuchElementException();
        }
        Object next = this.f46165a[this.f46166b].next();
        m21707a();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
