package p342oc;

import p373pc.C8218c;

/* JADX INFO: renamed from: oc.d */
/* JADX INFO: loaded from: classes.dex */
public final class C7856d extends AbstractC7864l {

    /* JADX INFO: renamed from: b */
    public static final C7856d f32725b = new C7856d(0);

    /* JADX INFO: renamed from: c */
    public static final C7856d f32726c = new C7856d(1);

    @Override // p392qc.InterfaceC8568i
    /* JADX INFO: renamed from: a */
    public final String mo13896a() {
        return this.f32734a == 0 ? "false" : "true";
    }

    @Override // p342oc.AbstractC7853a
    /* JADX INFO: renamed from: e */
    public final String mo16606e() {
        return "boolean";
    }

    @Override // p373pc.InterfaceC8219d
    public final C8218c getType() {
        return C8218c.f34711s;
    }

    public final String toString() {
        return this.f32734a == 0 ? "boolean{false}" : "boolean{true}";
    }
}
