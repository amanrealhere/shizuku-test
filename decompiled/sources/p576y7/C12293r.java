package p576y7;

import java.util.Collections;
import p143f9.C4679l;
import p214i8.C5662a;

/* JADX INFO: renamed from: y7.r */
/* JADX INFO: loaded from: classes.dex */
public final class C12293r extends AbstractC12280e {

    /* JADX INFO: renamed from: i */
    public final Object f46596i;

    public C12293r(C4679l c4679l, Object obj) {
        super(Collections.EMPTY_LIST);
        m21819k(c4679l);
        this.f46596i = obj;
    }

    @Override // p576y7.AbstractC12280e
    /* JADX INFO: renamed from: c */
    public final float mo21811c() {
        return 1.0f;
    }

    @Override // p576y7.AbstractC12280e
    /* JADX INFO: renamed from: f */
    public final Object mo21814f() {
        C4679l c4679l = this.f46545e;
        Object obj = this.f46596i;
        float f11 = this.f46544d;
        return c4679l.m12135G(0.0f, 0.0f, obj, obj, f11, f11, f11);
    }

    @Override // p576y7.AbstractC12280e
    /* JADX INFO: renamed from: g */
    public final Object mo21815g(C5662a c5662a, float f11) {
        return mo21814f();
    }

    @Override // p576y7.AbstractC12280e
    /* JADX INFO: renamed from: i */
    public final void mo21817i() {
        if (this.f46545e != null) {
            super.mo21817i();
        }
    }

    @Override // p576y7.AbstractC12280e
    /* JADX INFO: renamed from: j */
    public final void mo21818j(float f11) {
        this.f46544d = f11;
    }
}
