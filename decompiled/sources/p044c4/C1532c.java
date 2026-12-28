package p044c4;

import p004a3.C0078f;

/* JADX INFO: renamed from: c4.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1532c extends C0078f {

    /* JADX INFO: renamed from: c */
    public final Object f6233c;

    public C1532c(int i11) {
        super(i11);
        this.f6233c = new Object();
    }

    @Override // p004a3.C0078f
    /* JADX INFO: renamed from: a */
    public final Object mo252a() {
        Object objMo252a;
        synchronized (this.f6233c) {
            objMo252a = super.mo252a();
        }
        return objMo252a;
    }

    @Override // p004a3.C0078f
    /* JADX INFO: renamed from: c */
    public final boolean mo254c(Object obj) {
        boolean zMo254c;
        synchronized (this.f6233c) {
            zMo254c = super.mo254c(obj);
        }
        return zMo254c;
    }
}
