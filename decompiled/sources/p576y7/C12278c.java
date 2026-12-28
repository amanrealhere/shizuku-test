package p576y7;

import java.util.List;
import p214i8.C5662a;

/* JADX INFO: renamed from: y7.c */
/* JADX INFO: loaded from: classes.dex */
public final class C12278c implements InterfaceC12277b {

    /* JADX INFO: renamed from: a */
    public final List f46535a;

    /* JADX INFO: renamed from: c */
    public C5662a f46537c = null;

    /* JADX INFO: renamed from: d */
    public float f46538d = -1.0f;

    /* JADX INFO: renamed from: b */
    public C5662a f46536b = m21808c(0.0f);

    public C12278c(List list) {
        this.f46535a = list;
    }

    @Override // p576y7.InterfaceC12277b
    /* JADX INFO: renamed from: a */
    public final boolean mo11420a(float f11) {
        C5662a c5662a = this.f46537c;
        C5662a c5662a2 = this.f46536b;
        if (c5662a == c5662a2 && this.f46538d == f11) {
            return true;
        }
        this.f46537c = c5662a2;
        this.f46538d = f11;
        return false;
    }

    @Override // p576y7.InterfaceC12277b
    /* JADX INFO: renamed from: b */
    public final C5662a mo11421b() {
        return this.f46536b;
    }

    /* JADX INFO: renamed from: c */
    public final C5662a m21808c(float f11) {
        List list = this.f46535a;
        C5662a c5662a = (C5662a) list.get(list.size() - 1);
        if (f11 >= c5662a.m13187b()) {
            return c5662a;
        }
        for (int size = list.size() - 2; size >= 1; size--) {
            C5662a c5662a2 = (C5662a) list.get(size);
            if (this.f46536b != c5662a2 && f11 >= c5662a2.m13187b() && f11 < c5662a2.m13186a()) {
                return c5662a2;
            }
        }
        return (C5662a) list.get(0);
    }

    @Override // p576y7.InterfaceC12277b
    /* JADX INFO: renamed from: d */
    public final boolean mo11423d(float f11) {
        C5662a c5662a = this.f46536b;
        if (f11 >= c5662a.m13187b() && f11 < c5662a.m13186a()) {
            return !this.f46536b.m13188c();
        }
        this.f46536b = m21808c(f11);
        return true;
    }

    @Override // p576y7.InterfaceC12277b
    /* JADX INFO: renamed from: f */
    public final float mo11424f() {
        List list = this.f46535a;
        return ((C5662a) list.get(list.size() - 1)).m13186a();
    }

    @Override // p576y7.InterfaceC12277b
    /* JADX INFO: renamed from: g */
    public final float mo11425g() {
        return ((C5662a) this.f46535a.get(0)).m13187b();
    }

    @Override // p576y7.InterfaceC12277b
    public final boolean isEmpty() {
        return false;
    }
}
