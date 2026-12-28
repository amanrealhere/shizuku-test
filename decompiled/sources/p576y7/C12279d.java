package p576y7;

import java.util.List;
import p214i8.C5662a;

/* JADX INFO: renamed from: y7.d */
/* JADX INFO: loaded from: classes.dex */
public final class C12279d implements InterfaceC12277b {

    /* JADX INFO: renamed from: a */
    public final C5662a f46539a;

    /* JADX INFO: renamed from: b */
    public float f46540b = -1.0f;

    public C12279d(List list) {
        this.f46539a = (C5662a) list.get(0);
    }

    @Override // p576y7.InterfaceC12277b
    /* JADX INFO: renamed from: a */
    public final boolean mo11420a(float f11) {
        if (this.f46540b == f11) {
            return true;
        }
        this.f46540b = f11;
        return false;
    }

    @Override // p576y7.InterfaceC12277b
    /* JADX INFO: renamed from: b */
    public final C5662a mo11421b() {
        return this.f46539a;
    }

    @Override // p576y7.InterfaceC12277b
    /* JADX INFO: renamed from: d */
    public final boolean mo11423d(float f11) {
        return !this.f46539a.m13188c();
    }

    @Override // p576y7.InterfaceC12277b
    /* JADX INFO: renamed from: f */
    public final float mo11424f() {
        return this.f46539a.m13186a();
    }

    @Override // p576y7.InterfaceC12277b
    /* JADX INFO: renamed from: g */
    public final float mo11425g() {
        return this.f46539a.m13187b();
    }

    @Override // p576y7.InterfaceC12277b
    public final boolean isEmpty() {
        return false;
    }
}
