package ba;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.internal.AbstractC1716a;
import p116e9.InterfaceC4211c;
import p116e9.InterfaceC4215g;
import p116e9.InterfaceC4216h;
import p504vm.C10762a;

/* JADX INFO: renamed from: ba.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1085a extends AbstractC1716a implements InterfaceC4211c {

    /* JADX INFO: renamed from: A */
    public final Bundle f4852A;

    /* JADX INFO: renamed from: B */
    public final Integer f4853B;

    /* JADX INFO: renamed from: y */
    public final boolean f4854y;

    /* JADX INFO: renamed from: z */
    public final C10762a f4855z;

    public C1085a(Context context, Looper looper, C10762a c10762a, Bundle bundle, InterfaceC4215g interfaceC4215g, InterfaceC4216h interfaceC4216h) {
        super(context, looper, 44, c10762a, interfaceC4215g, interfaceC4216h);
        this.f4854y = true;
        this.f4855z = c10762a;
        this.f4852A = bundle;
        this.f4853B = (Integer) c10762a.f42939s;
    }

    @Override // p116e9.InterfaceC4211c
    /* JADX INFO: renamed from: i */
    public final int mo2715i() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC1716a, p116e9.InterfaceC4211c
    /* JADX INFO: renamed from: m */
    public final boolean mo2716m() {
        return this.f4854y;
    }

    @Override // com.google.android.gms.common.internal.AbstractC1716a
    /* JADX INFO: renamed from: n */
    public final IInterface mo2717n(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof C1088d ? (C1088d) iInterfaceQueryLocalInterface : new C1088d(iBinder, "com.google.android.gms.signin.internal.ISignInService", 0);
    }

    @Override // com.google.android.gms.common.internal.AbstractC1716a
    /* JADX INFO: renamed from: p */
    public final Bundle mo2718p() {
        C10762a c10762a = this.f4855z;
        boolean zEquals = this.f6830c.getPackageName().equals((String) c10762a.f42934b);
        Bundle bundle = this.f4852A;
        if (!zEquals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) c10762a.f42934b);
        }
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.AbstractC1716a
    /* JADX INFO: renamed from: r */
    public final String mo2719r() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC1716a
    /* JADX INFO: renamed from: s */
    public final String mo2720s() {
        return "com.google.android.gms.signin.service.START";
    }
}
