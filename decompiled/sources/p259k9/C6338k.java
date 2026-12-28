package p259k9;

import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.common.internal.AbstractC1716a;
import p088d9.C3973c;
import p419r9.AbstractC8927d;

/* JADX INFO: renamed from: k9.k */
/* JADX INFO: loaded from: classes.dex */
public final class C6338k extends AbstractC1716a {
    @Override // p116e9.InterfaceC4211c
    /* JADX INFO: renamed from: i */
    public final int mo2715i() {
        return 17895000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC1716a
    /* JADX INFO: renamed from: n */
    public final IInterface mo2717n(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.moduleinstall.internal.IModuleInstallService");
        return iInterfaceQueryLocalInterface instanceof C6334g ? (C6334g) iInterfaceQueryLocalInterface : new C6334g(iBinder, "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService", 0);
    }

    @Override // com.google.android.gms.common.internal.AbstractC1716a
    /* JADX INFO: renamed from: o */
    public final C3973c[] mo3605o() {
        return AbstractC8927d.f37132d;
    }

    @Override // com.google.android.gms.common.internal.AbstractC1716a
    /* JADX INFO: renamed from: r */
    public final String mo2719r() {
        return "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC1716a
    /* JADX INFO: renamed from: s */
    public final String mo2720s() {
        return "com.google.android.gms.chimera.container.moduleinstall.ModuleInstallService.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC1716a
    /* JADX INFO: renamed from: t */
    public final boolean mo3607t() {
        return true;
    }
}
