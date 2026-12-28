package p537x;

import java.util.HashMap;

/* JADX INFO: renamed from: x.a */
/* JADX INFO: loaded from: classes.dex */
public final class C11576a extends C11581f {

    /* JADX INFO: renamed from: e */
    public final HashMap f44803e = new HashMap();

    @Override // p537x.C11581f
    /* JADX INFO: renamed from: e */
    public final C11578c mo20849e(Object obj) {
        return (C11578c) this.f44803e.get(obj);
    }

    @Override // p537x.C11581f
    /* JADX INFO: renamed from: f */
    public final Object mo20850f(Object obj) {
        Object objMo20850f = super.mo20850f(obj);
        this.f44803e.remove(obj);
        return objMo20850f;
    }
}
