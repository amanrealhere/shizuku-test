package p570y0;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6419x;
import p024b1.C0974d;
import p578y9.AbstractC12578pd;

/* JADX INFO: renamed from: y0.e */
/* JADX INFO: loaded from: classes.dex */
public class C12192e extends AbstractC12191d {

    /* JADX INFO: renamed from: d */
    public final C0974d f46168d;

    /* JADX INFO: renamed from: e */
    public Object f46169e;

    /* JADX INFO: renamed from: f */
    public boolean f46170f;

    /* JADX INFO: renamed from: s */
    public int f46171s;

    public C12192e(C0974d c0974d, AbstractC12199l[] abstractC12199lArr) {
        super(c0974d.f4103b, abstractC12199lArr);
        this.f46168d = c0974d;
        this.f46171s = c0974d.f4105d;
    }

    /* JADX INFO: renamed from: c */
    public final void m21709c(int i11, C12198k c12198k, Object obj, int i12) {
        int i13 = i12 * 5;
        AbstractC12199l[] abstractC12199lArr = this.f46165a;
        if (i13 <= 30) {
            int iM22101d = 1 << AbstractC12578pd.m22101d(i11, i13);
            if (c12198k.m21718h(iM22101d)) {
                abstractC12199lArr[i12].m21734a(Integer.bitCount(c12198k.f46178a) * 2, c12198k.m21716f(iM22101d), c12198k.f46181d);
                this.f46166b = i12;
                return;
            }
            int iM21729t = c12198k.m21729t(iM22101d);
            C12198k c12198kM21728s = c12198k.m21728s(iM21729t);
            abstractC12199lArr[i12].m21734a(Integer.bitCount(c12198k.f46178a) * 2, iM21729t, c12198k.f46181d);
            m21709c(i11, c12198kM21728s, obj, i12 + 1);
            return;
        }
        AbstractC12199l abstractC12199l = abstractC12199lArr[i12];
        Object[] objArr = c12198k.f46181d;
        abstractC12199l.m21734a(objArr.length, 0, objArr);
        while (true) {
            AbstractC12199l abstractC12199l2 = abstractC12199lArr[i12];
            if (AbstractC6405j.m14274b(abstractC12199l2.f46182a[abstractC12199l2.f46184c], obj)) {
                this.f46166b = i12;
                return;
            } else {
                abstractC12199lArr[i12].f46184c += 2;
            }
        }
    }

    @Override // p570y0.AbstractC12191d, java.util.Iterator
    public final Object next() {
        if (this.f46168d.f4105d != this.f46171s) {
            throw new ConcurrentModificationException();
        }
        if (!this.f46167c) {
            throw new NoSuchElementException();
        }
        AbstractC12199l abstractC12199l = this.f46165a[this.f46166b];
        this.f46169e = abstractC12199l.f46182a[abstractC12199l.f46184c];
        this.f46170f = true;
        return super.next();
    }

    @Override // p570y0.AbstractC12191d, java.util.Iterator
    public final void remove() {
        if (!this.f46170f) {
            throw new IllegalStateException();
        }
        boolean z9 = this.f46167c;
        C0974d c0974d = this.f46168d;
        if (!z9) {
            AbstractC6419x.m14298c(c0974d).remove(this.f46169e);
        } else {
            if (!z9) {
                throw new NoSuchElementException();
            }
            AbstractC12199l abstractC12199l = this.f46165a[this.f46166b];
            Object obj = abstractC12199l.f46182a[abstractC12199l.f46184c];
            AbstractC6419x.m14298c(c0974d).remove(this.f46169e);
            m21709c(obj != null ? obj.hashCode() : 0, c0974d.f4103b, obj, 0);
        }
        this.f46169e = null;
        this.f46170f = false;
        this.f46171s = c0974d.f4105d;
    }
}
