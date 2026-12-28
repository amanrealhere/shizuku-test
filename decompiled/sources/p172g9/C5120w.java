package p172g9;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.AbstractC1716a;
import p088d9.C3971a;
import p116e9.InterfaceC4215g;
import p116e9.InterfaceC4216h;

/* JADX INFO: renamed from: g9.w */
/* JADX INFO: loaded from: classes.dex */
public final class C5120w extends AbstractC5113p {

    /* JADX INFO: renamed from: g */
    public final IBinder f24043g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ AbstractC1716a f24044h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5120w(AbstractC1716a abstractC1716a, int i11, IBinder iBinder, Bundle bundle) {
        super(abstractC1716a, i11, bundle);
        this.f24044h = abstractC1716a;
        this.f24043g = iBinder;
    }

    @Override // p172g9.AbstractC5113p
    /* JADX INFO: renamed from: a */
    public final void mo12587a(C3971a c3971a) {
        C5105h c5105h = this.f24044h.f6842o;
        if (c5105h != null) {
            ((InterfaceC4216h) c5105h.f24004a).mo11685m(c3971a);
        }
        System.currentTimeMillis();
    }

    @Override // p172g9.AbstractC5113p
    /* JADX INFO: renamed from: b */
    public final boolean mo12588b() {
        IBinder iBinder = this.f24043g;
        try {
            AbstractC5116s.m12595e(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            AbstractC1716a abstractC1716a = this.f24044h;
            if (!abstractC1716a.mo2719r().equals(interfaceDescriptor)) {
                Log.w("GmsClient", "service descriptor mismatch: " + abstractC1716a.mo2719r() + " vs. " + interfaceDescriptor);
                return false;
            }
            IInterface iInterfaceMo2717n = abstractC1716a.mo2717n(iBinder);
            if (iInterfaceMo2717n == null || !(AbstractC1716a.m3593u(abstractC1716a, 2, 4, iInterfaceMo2717n) || AbstractC1716a.m3593u(abstractC1716a, 3, 4, iInterfaceMo2717n))) {
                return false;
            }
            abstractC1716a.f6846s = null;
            C5105h c5105h = abstractC1716a.f6841n;
            if (c5105h == null) {
                return true;
            }
            ((InterfaceC4215g) c5105h.f24004a).mo11684x();
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }
}
