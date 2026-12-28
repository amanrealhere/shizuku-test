package p450t0;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.AbstractC6405j;
import p080d1.AbstractC3690a0;
import p080d1.AbstractC3692b0;
import p080d1.AbstractC3702h;
import p080d1.AbstractC3709o;
import p080d1.InterfaceC3710p;

/* JADX INFO: renamed from: t0.w0 */
/* JADX INFO: loaded from: classes.dex */
public final class C9688w0 extends AbstractC3690a0 implements Parcelable, InterfaceC3710p, InterfaceC9679t0, InterfaceC9698z1 {
    public static final Parcelable.Creator<C9688w0> CREATOR = new C9685v0(0);

    /* JADX INFO: renamed from: b */
    public C9677s1 f40009b;

    public C9688w0(float f11) {
        C9677s1 c9677s1 = new C9677s1(f11);
        if (AbstractC3709o.f19854a.m15563p() != null) {
            C9677s1 c9677s2 = new C9677s1(f11);
            c9677s2.f19796a = 1;
            c9677s1.f19797b = c9677s2;
        }
        this.f40009b = c9677s1;
    }

    @Override // p080d1.InterfaceC3710p
    /* JADX INFO: renamed from: a */
    public final InterfaceC9689w1 mo10983a() {
        return C9664o0.f39924f;
    }

    /* JADX INFO: renamed from: d */
    public final float m18963d() {
        return ((C9677s1) AbstractC3709o.m10979t(this.f40009b, this)).f39997c;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // p080d1.InterfaceC3720z
    /* JADX INFO: renamed from: e */
    public final AbstractC3692b0 mo10984e() {
        return this.f40009b;
    }

    @Override // p080d1.InterfaceC3720z
    /* JADX INFO: renamed from: f */
    public final AbstractC3692b0 mo11005f(AbstractC3692b0 abstractC3692b0, AbstractC3692b0 abstractC3692b1, AbstractC3692b0 abstractC3692b2) {
        if (((C9677s1) abstractC3692b1).f39997c == ((C9677s1) abstractC3692b2).f39997c) {
            return abstractC3692b1;
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final void m18964g(float f11) {
        AbstractC3702h abstractC3702hM10970k;
        C9677s1 c9677s1 = (C9677s1) AbstractC3709o.m10968i(this.f40009b);
        if (c9677s1.f39997c == f11) {
            return;
        }
        C9677s1 c9677s2 = this.f40009b;
        synchronized (AbstractC3709o.f19855b) {
            abstractC3702hM10970k = AbstractC3709o.m10970k();
            ((C9677s1) AbstractC3709o.m10974o(c9677s2, this, abstractC3702hM10970k, c9677s1)).f39997c = f11;
        }
        AbstractC3709o.m10973n(abstractC3702hM10970k, this);
    }

    @Override // p450t0.InterfaceC9698z1
    public Object getValue() {
        return Float.valueOf(m18963d());
    }

    @Override // p080d1.InterfaceC3720z
    /* JADX INFO: renamed from: h */
    public final void mo10985h(AbstractC3692b0 abstractC3692b0) {
        AbstractC6405j.m14276d(abstractC3692b0, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        this.f40009b = (C9677s1) abstractC3692b0;
    }

    @Override // p450t0.InterfaceC9679t0
    public void setValue(Object obj) {
        m18964g(((Number) obj).floatValue());
    }

    public final String toString() {
        return "MutableFloatState(value=" + ((C9677s1) AbstractC3709o.m10968i(this.f40009b)).f39997c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeFloat(m18963d());
    }
}
