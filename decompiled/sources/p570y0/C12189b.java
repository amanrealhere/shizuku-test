package p570y0;

import bv.InterfaceC1208d;
import java.util.NoSuchElementException;
import p024b1.C0974d;
import p490ux.C10483f;

/* JADX INFO: renamed from: y0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C12189b extends C12188a implements InterfaceC1208d {

    /* JADX INFO: renamed from: d */
    public final C10483f f46160d;

    /* JADX INFO: renamed from: e */
    public Object f46161e;

    public C12189b(C10483f c10483f, Object obj, Object obj2) {
        super(0, obj, obj2);
        this.f46160d = c10483f;
        this.f46161e = obj2;
    }

    @Override // p570y0.C12188a, java.util.Map.Entry
    public final Object getValue() {
        return this.f46161e;
    }

    @Override // p570y0.C12188a, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.f46161e;
        this.f46161e = obj;
        C12192e c12192e = (C12192e) this.f46160d.f41936b;
        C0974d c0974d = c12192e.f46168d;
        Object obj3 = this.f46158b;
        if (!c0974d.containsKey(obj3)) {
            return obj2;
        }
        boolean z9 = c12192e.f46167c;
        if (!z9) {
            c0974d.put(obj3, obj);
        } else {
            if (!z9) {
                throw new NoSuchElementException();
            }
            AbstractC12199l abstractC12199l = c12192e.f46165a[c12192e.f46166b];
            Object obj4 = abstractC12199l.f46182a[abstractC12199l.f46184c];
            c0974d.put(obj3, obj);
            c12192e.m21709c(obj4 != null ? obj4.hashCode() : 0, c0974d.f4103b, obj4, 0);
        }
        c12192e.f46171s = c0974d.f4105d;
        return obj2;
    }
}
