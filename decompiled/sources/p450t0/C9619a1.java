package p450t0;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.AbstractC6405j;
import p080d1.AbstractC3690a0;
import p080d1.AbstractC3692b0;
import p080d1.AbstractC3702h;
import p080d1.AbstractC3709o;
import p080d1.InterfaceC3710p;

/* JADX INFO: renamed from: t0.a1 */
/* JADX INFO: loaded from: classes.dex */
public final class C9619a1 extends AbstractC3690a0 implements Parcelable, InterfaceC3710p {
    public static final Parcelable.Creator<C9619a1> CREATOR = new C9697z0();

    /* JADX INFO: renamed from: b */
    public final InterfaceC9689w1 f39745b;

    /* JADX INFO: renamed from: c */
    public C9686v1 f39746c;

    public C9619a1(Object obj, InterfaceC9689w1 interfaceC9689w1) {
        this.f39745b = interfaceC9689w1;
        C9686v1 c9686v1 = new C9686v1(obj);
        if (AbstractC3709o.f19854a.m15563p() != null) {
            C9686v1 c9686v2 = new C9686v1(obj);
            c9686v2.f19796a = 1;
            c9686v1.f19797b = c9686v2;
        }
        this.f39746c = c9686v1;
    }

    @Override // p080d1.InterfaceC3710p
    /* JADX INFO: renamed from: a */
    public final InterfaceC9689w1 mo10983a() {
        return this.f39745b;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // p080d1.InterfaceC3720z
    /* JADX INFO: renamed from: e */
    public final AbstractC3692b0 mo10984e() {
        return this.f39746c;
    }

    @Override // p080d1.InterfaceC3720z
    /* JADX INFO: renamed from: f */
    public final AbstractC3692b0 mo11005f(AbstractC3692b0 abstractC3692b0, AbstractC3692b0 abstractC3692b1, AbstractC3692b0 abstractC3692b2) {
        if (this.f39745b.mo18883a(((C9686v1) abstractC3692b1).f40006c, ((C9686v1) abstractC3692b2).f40006c)) {
            return abstractC3692b1;
        }
        return null;
    }

    @Override // p450t0.InterfaceC9698z1
    public final Object getValue() {
        return ((C9686v1) AbstractC3709o.m10979t(this.f39746c, this)).f40006c;
    }

    @Override // p080d1.InterfaceC3720z
    /* JADX INFO: renamed from: h */
    public final void mo10985h(AbstractC3692b0 abstractC3692b0) {
        AbstractC6405j.m14276d(abstractC3692b0, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        this.f39746c = (C9686v1) abstractC3692b0;
    }

    @Override // p450t0.InterfaceC9679t0
    public final void setValue(Object obj) {
        AbstractC3702h abstractC3702hM10970k;
        C9686v1 c9686v1 = (C9686v1) AbstractC3709o.m10968i(this.f39746c);
        if (this.f39745b.mo18883a(c9686v1.f40006c, obj)) {
            return;
        }
        C9686v1 c9686v2 = this.f39746c;
        synchronized (AbstractC3709o.f19855b) {
            abstractC3702hM10970k = AbstractC3709o.m10970k();
            ((C9686v1) AbstractC3709o.m10974o(c9686v2, this, abstractC3702hM10970k, c9686v1)).f40006c = obj;
        }
        AbstractC3709o.m10973n(abstractC3702hM10970k, this);
    }

    public final String toString() {
        return "MutableState(value=" + ((C9686v1) AbstractC3709o.m10968i(this.f39746c)).f40006c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int i12;
        parcel.writeValue(getValue());
        C9664o0 c9664o0 = C9664o0.f39921c;
        InterfaceC9689w1 interfaceC9689w1 = this.f39745b;
        if (AbstractC6405j.m14274b(interfaceC9689w1, c9664o0)) {
            i12 = 0;
        } else if (AbstractC6405j.m14274b(interfaceC9689w1, C9664o0.f39924f)) {
            i12 = 1;
        } else {
            if (!AbstractC6405j.m14274b(interfaceC9689w1, C9664o0.f39922d)) {
                throw new IllegalStateException("Only known types of MutableState's SnapshotMutationPolicy are supported");
            }
            i12 = 2;
        }
        parcel.writeInt(i12);
    }
}
