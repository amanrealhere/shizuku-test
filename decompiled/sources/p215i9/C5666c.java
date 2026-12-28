package p215i9;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.internal.AbstractC1716a;
import p088d9.C3973c;
import p143f9.C4682o;
import p172g9.C5108k;
import p419r9.AbstractC8927d;
import p504vm.C10762a;

/* JADX INFO: renamed from: i9.c */
/* JADX INFO: loaded from: classes.dex */
public final class C5666c extends AbstractC1716a {

    /* JADX INFO: renamed from: y */
    public final C5108k f25788y;

    public C5666c(Context context, Looper looper, C10762a c10762a, C5108k c5108k, C4682o c4682o, C4682o c4682o2) {
        super(context, looper, 270, c10762a, c4682o, c4682o2);
        this.f25788y = c5108k;
    }

    @Override // p116e9.InterfaceC4211c
    /* JADX INFO: renamed from: i */
    public final int mo2715i() {
        return 203400000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC1716a
    /* JADX INFO: renamed from: n */
    public final IInterface mo2717n(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return iInterfaceQueryLocalInterface instanceof C5664a ? (C5664a) iInterfaceQueryLocalInterface : new C5664a(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", 0);
    }

    @Override // com.google.android.gms.common.internal.AbstractC1716a
    /* JADX INFO: renamed from: o */
    public final C3973c[] mo3605o() {
        return AbstractC8927d.f37130b;
    }

    @Override // com.google.android.gms.common.internal.AbstractC1716a
    /* JADX INFO: renamed from: p */
    public final Bundle mo2718p() {
        C5108k c5108k = this.f25788y;
        c5108k.getClass();
        Bundle bundle = new Bundle();
        String str = c5108k.f24013b;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.AbstractC1716a
    /* JADX INFO: renamed from: r */
    public final String mo2719r() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC1716a
    /* JADX INFO: renamed from: s */
    public final String mo2720s() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC1716a
    /* JADX INFO: renamed from: t */
    public final boolean mo3607t() {
        return true;
    }
}
