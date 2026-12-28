package p522w9;

import java.util.AbstractMap;
import java.util.Objects;
import p578y9.AbstractC12576pb;

/* JADX INFO: renamed from: w9.g0 */
/* JADX INFO: loaded from: classes.dex */
public final class C11064g0 extends AbstractC10988c0 {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C11083h0 f43856c;

    public C11064g0(C11083h0 c11083h0) {
        this.f43856c = c11083h0;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i11) {
        C11083h0 c11083h0 = this.f43856c;
        AbstractC12576pb.m22089a(i11, c11083h0.f43885e);
        Object[] objArr = c11083h0.f43884d;
        int i12 = i11 + i11;
        Object obj = objArr[i12];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i12 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f43856c.f43885e;
    }
}
