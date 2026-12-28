package p500v9;

import java.util.AbstractMap;
import p578y9.AbstractC12539na;

/* JADX INFO: renamed from: v9.o */
/* JADX INFO: loaded from: classes.dex */
public final class C10743o extends AbstractC10740l {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C10729a f42877c;

    public C10743o(C10729a c10729a) {
        this.f42877c = c10729a;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i11) {
        C10729a c10729a = this.f42877c;
        AbstractC12539na.m22057a(i11, c10729a.f42854e);
        int i12 = i11 + i11;
        Object[] objArr = c10729a.f42853d;
        Object obj = objArr[i12];
        obj.getClass();
        Object obj2 = objArr[i12 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f42877c.f42854e;
    }
}
