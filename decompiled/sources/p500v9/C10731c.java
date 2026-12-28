package p500v9;

import p578y9.AbstractC12539na;

/* JADX INFO: renamed from: v9.c */
/* JADX INFO: loaded from: classes.dex */
public final class C10731c extends AbstractC10740l {

    /* JADX INFO: renamed from: c */
    public final transient Object[] f42857c;

    /* JADX INFO: renamed from: d */
    public final transient int f42858d;

    /* JADX INFO: renamed from: e */
    public final transient int f42859e = 1;

    public C10731c(int i11, Object[] objArr) {
        this.f42857c = objArr;
        this.f42858d = i11;
    }

    @Override // java.util.List
    public final Object get(int i11) {
        AbstractC12539na.m22057a(i11, this.f42859e);
        Object obj = this.f42857c[i11 + i11 + this.f42858d];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f42859e;
    }
}
