package p081d2;

import android.view.ViewConfiguration;

/* JADX INFO: renamed from: d2.x0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3813x0 implements InterfaceC3820z1 {

    /* JADX INFO: renamed from: a */
    public final ViewConfiguration f20295a;

    public C3813x0(ViewConfiguration viewConfiguration) {
        this.f20295a = viewConfiguration;
    }

    @Override // p081d2.InterfaceC3820z1
    /* JADX INFO: renamed from: b */
    public final float mo11168b() {
        return this.f20295a.getScaledMaximumFlingVelocity();
    }

    @Override // p081d2.InterfaceC3820z1
    /* JADX INFO: renamed from: c */
    public final float mo3080c() {
        return this.f20295a.getScaledTouchSlop();
    }
}
