package p141f7;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.AbstractC6405j;
import p081d2.AbstractC3726b;
import p606z6.C13066y;

/* JADX INFO: renamed from: f7.d */
/* JADX INFO: loaded from: classes.dex */
public final class C4626d extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f22780a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f22781b;

    public /* synthetic */ C4626d(int i11, Object obj) {
        this.f22780a = i11;
        this.f22781b = obj;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        switch (this.f22780a) {
            case 0:
                AbstractC6405j.m14278f(context, "context");
                AbstractC6405j.m14278f(intent, "intent");
                C4623a c4623a = (C4623a) this.f22781b;
                switch (c4623a.f22777g) {
                    case 0:
                        String action = intent.getAction();
                        if (action != null) {
                            C13066y.m22547e().m22549a(AbstractC4624b.f22778a, "Received ".concat(action));
                            switch (action.hashCode()) {
                                case -1886648615:
                                    if (action.equals("android.intent.action.ACTION_POWER_DISCONNECTED")) {
                                        c4623a.m12089h(Boolean.FALSE);
                                        break;
                                    }
                                    break;
                                case -54942926:
                                    if (action.equals("android.os.action.DISCHARGING")) {
                                        c4623a.m12089h(Boolean.FALSE);
                                        break;
                                    }
                                    break;
                                case 948344062:
                                    if (action.equals("android.os.action.CHARGING")) {
                                        c4623a.m12089h(Boolean.TRUE);
                                        break;
                                    }
                                    break;
                                case 1019184907:
                                    if (action.equals("android.intent.action.ACTION_POWER_CONNECTED")) {
                                        c4623a.m12089h(Boolean.TRUE);
                                        break;
                                    }
                                    break;
                            }
                        }
                        break;
                    case 1:
                        if (intent.getAction() != null) {
                            C13066y.m22547e().m22549a(AbstractC4625c.f22779a, "Received " + intent.getAction());
                            String action2 = intent.getAction();
                            if (action2 != null) {
                                int iHashCode = action2.hashCode();
                                if (iHashCode != -1980154005) {
                                    if (iHashCode == 490310653 && action2.equals("android.intent.action.BATTERY_LOW")) {
                                        c4623a.m12089h(Boolean.FALSE);
                                    }
                                    break;
                                } else if (action2.equals("android.intent.action.BATTERY_OKAY")) {
                                    c4623a.m12089h(Boolean.TRUE);
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        if (intent.getAction() != null) {
                            C13066y.m22547e().m22549a(AbstractC4633k.f22793a, "Received " + intent.getAction());
                            String action3 = intent.getAction();
                            if (action3 != null) {
                                int iHashCode2 = action3.hashCode();
                                if (iHashCode2 != -1181163412) {
                                    if (iHashCode2 == -730838620 && action3.equals("android.intent.action.DEVICE_STORAGE_OK")) {
                                        c4623a.m12089h(Boolean.TRUE);
                                    }
                                    break;
                                } else if (action3.equals("android.intent.action.DEVICE_STORAGE_LOW")) {
                                    c4623a.m12089h(Boolean.FALSE);
                                    break;
                                }
                            }
                        }
                        break;
                }
                break;
            default:
                ((AbstractC3726b) this.f22781b).mo11028s();
                break;
        }
    }
}
