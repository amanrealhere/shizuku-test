package p545x9;

import java.util.AbstractMap;
import p578y9.AbstractC12721xc;

/* JADX INFO: renamed from: x9.va */
/* JADX INFO: loaded from: classes.dex */
public final class C11916va extends AbstractC11880sa {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C11928wa f45476c;

    public C11916va(C11928wa c11928wa) {
        this.f45476c = c11928wa;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i11) {
        C11928wa c11928wa = this.f45476c;
        AbstractC12721xc.m22237a(i11, c11928wa.f45484e);
        Object[] objArr = c11928wa.f45483d;
        int i12 = i11 + i11;
        Object obj = objArr[i12];
        obj.getClass();
        Object obj2 = objArr[i12 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f45476c.f45484e;
    }
}
