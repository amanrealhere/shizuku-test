package ac;

import java.util.Iterator;
import java.util.ListIterator;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: ac.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0219e extends AbstractC0220f {

    /* JADX INFO: renamed from: c */
    public final transient int f668c;

    /* JADX INFO: renamed from: d */
    public final transient int f669d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractC0220f f670e;

    public C0219e(AbstractC0220f abstractC0220f, int i11, int i12) {
        this.f670e = abstractC0220f;
        this.f668c = i11;
        this.f669d = i12;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        AbstractC12580pf.m22111h(i11, this.f669d);
        return this.f670e.get(i11 + this.f668c);
    }

    @Override // ac.AbstractC0217c
    /* JADX INFO: renamed from: h */
    public final Object[] mo508h() {
        return this.f670e.mo508h();
    }

    @Override // ac.AbstractC0220f, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // ac.AbstractC0217c
    /* JADX INFO: renamed from: j */
    public final int mo509j() {
        return this.f670e.mo510k() + this.f668c + this.f669d;
    }

    @Override // ac.AbstractC0217c
    /* JADX INFO: renamed from: k */
    public final int mo510k() {
        return this.f670e.mo510k() + this.f668c;
    }

    @Override // ac.AbstractC0217c
    /* JADX INFO: renamed from: l */
    public final boolean mo511l() {
        return true;
    }

    @Override // ac.AbstractC0220f, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f669d;
    }

    @Override // ac.AbstractC0220f, java.util.List
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public final AbstractC0220f subList(int i11, int i12) {
        AbstractC12580pf.m22114k(i11, i12, this.f669d);
        int i13 = this.f668c;
        return this.f670e.subList(i11 + i13, i12 + i13);
    }

    @Override // ac.AbstractC0220f, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i11) {
        return listIterator(i11);
    }
}
