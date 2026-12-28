package p042c2;

import bv.InterfaceC1205a;
import java.util.ListIterator;
import kotlin.jvm.internal.AbstractC6405j;
import p135f1.AbstractC4518k;

/* JADX INFO: renamed from: c2.q */
/* JADX INFO: loaded from: classes.dex */
public final class C1459q implements ListIterator, InterfaceC1205a {

    /* JADX INFO: renamed from: a */
    public int f5868a;

    /* JADX INFO: renamed from: b */
    public final int f5869b;

    /* JADX INFO: renamed from: c */
    public final int f5870c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C1465s f5871d;

    public C1459q(C1465s c1465s, int i11, int i12) {
        this(c1465s, (i12 & 1) != 0 ? 0 : i11, 0, c1465s.f5907d);
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f5868a < this.f5870c;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f5868a > this.f5869b;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        Object[] objArr = this.f5871d.f5904a;
        int i11 = this.f5868a;
        this.f5868a = i11 + 1;
        Object obj = objArr[i11];
        AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
        return (AbstractC4518k) obj;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f5868a - this.f5869b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        Object[] objArr = this.f5871d.f5904a;
        int i11 = this.f5868a - 1;
        this.f5868a = i11;
        Object obj = objArr[i11];
        AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
        return (AbstractC4518k) obj;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return (this.f5868a - this.f5869b) - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public C1459q(C1465s c1465s, int i11, int i12, int i13) {
        this.f5871d = c1465s;
        this.f5868a = i11;
        this.f5869b = i12;
        this.f5870c = i13;
    }
}
