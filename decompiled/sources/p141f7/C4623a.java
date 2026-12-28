package p141f7;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import aq.C0726b0;
import com.samsung.android.sdk.globalpostprocmgr.IGPPDBInterface;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import p606z6.C13066y;

/* JADX INFO: renamed from: f7.a */
/* JADX INFO: loaded from: classes.dex */
public final class C4623a extends AbstractC4628f {

    /* JADX INFO: renamed from: f */
    public final C4626d f22776f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f22777g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4623a(Context context, C0726b0 c0726b0, int i11) {
        super(context, c0726b0);
        this.f22777g = i11;
        this.f22776f = new C4626d(0, this);
    }

    @Override // p141f7.AbstractC4628f
    /* JADX INFO: renamed from: e */
    public final Object mo12079e() {
        switch (this.f22777g) {
            case 0:
                Intent intentRegisterReceiver = ((Context) this.f22784b).registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                if (intentRegisterReceiver == null) {
                    C13066y.m22547e().m22551c(AbstractC4624b.f22778a, "getInitialState - null intent received");
                    return Boolean.FALSE;
                }
                int intExtra = intentRegisterReceiver.getIntExtra(IGPPDBInterface.IRequestQueue.FIELD_REQUEST_STATUS, -1);
                return Boolean.valueOf(intExtra == 2 || intExtra == 5);
            case 1:
                Intent intentRegisterReceiver2 = ((Context) this.f22784b).registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                if (intentRegisterReceiver2 == null) {
                    C13066y.m22547e().m22551c(AbstractC4625c.f22779a, "getInitialState - null intent received");
                    return Boolean.FALSE;
                }
                int intExtra2 = intentRegisterReceiver2.getIntExtra(IGPPDBInterface.IRequestQueue.FIELD_REQUEST_STATUS, -1);
                float intExtra3 = intentRegisterReceiver2.getIntExtra("level", -1) / intentRegisterReceiver2.getIntExtra(WiggleAnimationConfig.KEY_SCALE, -1);
                boolean z9 = true;
                if (intExtra2 != 1 && intExtra3 <= 0.15f) {
                    z9 = false;
                }
                return Boolean.valueOf(z9);
            default:
                Intent intentRegisterReceiver3 = ((Context) this.f22784b).registerReceiver(null, m12082k());
                boolean z11 = true;
                if (intentRegisterReceiver3 != null && intentRegisterReceiver3.getAction() != null) {
                    String action = intentRegisterReceiver3.getAction();
                    if (action == null) {
                        z11 = false;
                    } else {
                        int iHashCode = action.hashCode();
                        if (iHashCode == -1181163412) {
                            action.equals("android.intent.action.DEVICE_STORAGE_LOW");
                        } else if (iHashCode != -730838620 || !action.equals("android.intent.action.DEVICE_STORAGE_OK")) {
                        }
                        z11 = false;
                    }
                }
                return Boolean.valueOf(z11);
        }
    }

    @Override // p141f7.AbstractC4628f
    /* JADX INFO: renamed from: i */
    public final void mo12080i() {
        C13066y.m22547e().m22549a(AbstractC4627e.f22782a, getClass().getSimpleName().concat(": registering receiver"));
        ((Context) this.f22784b).registerReceiver(this.f22776f, m12082k());
    }

    @Override // p141f7.AbstractC4628f
    /* JADX INFO: renamed from: j */
    public final void mo12081j() {
        C13066y.m22547e().m22549a(AbstractC4627e.f22782a, getClass().getSimpleName().concat(": unregistering receiver"));
        ((Context) this.f22784b).unregisterReceiver(this.f22776f);
    }

    /* JADX INFO: renamed from: k */
    public final IntentFilter m12082k() {
        switch (this.f22777g) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.CHARGING");
                intentFilter.addAction("android.os.action.DISCHARGING");
                return intentFilter;
            case 1:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.BATTERY_OKAY");
                intentFilter2.addAction("android.intent.action.BATTERY_LOW");
                return intentFilter2;
            default:
                IntentFilter intentFilter3 = new IntentFilter();
                intentFilter3.addAction("android.intent.action.DEVICE_STORAGE_OK");
                intentFilter3.addAction("android.intent.action.DEVICE_STORAGE_LOW");
                return intentFilter3;
        }
    }
}
