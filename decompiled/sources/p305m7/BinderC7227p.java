package p305m7;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import kotlin.jvm.internal.AbstractC6405j;
import p405qu.C8704h;
import p522w9.AbstractC11267qe;

/* JADX INFO: renamed from: m7.p */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC7227p extends Binder implements InterfaceC7218g {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C8704h f30672g;

    public BinderC7227p(C8704h c8704h) {
        this.f30672g = c8704h;
        attachInterface(this, InterfaceC7218g.f30639e);
    }

    /* JADX INFO: renamed from: m */
    public static InterfaceC7218g m15536m(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(InterfaceC7218g.f30639e);
        if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC7218g)) {
            return (InterfaceC7218g) iInterfaceQueryLocalInterface;
        }
        C7217f c7217f = new C7217f();
        c7217f.f30638g = iBinder;
        return c7217f;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i11, Parcel parcel, Parcel parcel2, int i12) {
        String str = InterfaceC7218g.f30639e;
        if (i11 >= 1 && i11 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i11 == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        if (i11 == 1) {
            mo15529z(parcel.createByteArray());
        } else {
            if (i11 != 2) {
                return super.onTransact(i11, parcel, parcel2, i12);
            }
            mo15528q(parcel.readString());
        }
        return true;
    }

    @Override // p305m7.InterfaceC7218g
    /* JADX INFO: renamed from: q */
    public final void mo15528q(String str) {
        this.f30672g.resumeWith(AbstractC11267qe.m20541a(new RuntimeException(str)));
    }

    @Override // p305m7.InterfaceC7218g
    /* JADX INFO: renamed from: z */
    public final void mo15529z(byte[] response) {
        AbstractC6405j.m14278f(response, "response");
        this.f30672g.resumeWith(response);
    }
}
