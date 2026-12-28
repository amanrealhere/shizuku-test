package p228j;

import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.os.PowerManager;
import android.util.Log;
import com.samsung.android.lvmmanager.p065ai.direct.SCSConfiguration;
import java.util.Calendar;
import p004a3.C0076d;
import p081d2.AbstractC3726b;
import p522w9.AbstractC10963ad;

/* JADX INFO: renamed from: j.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class C5931c0 extends AbstractC3726b {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f26569d = 1;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ LayoutInflaterFactory2C5937f0 f26570e;

    /* JADX INFO: renamed from: f */
    public final Object f26571f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5931c0(LayoutInflaterFactory2C5937f0 layoutInflaterFactory2C5937f0, C0076d c0076d) {
        super(layoutInflaterFactory2C5937f0);
        this.f26570e = layoutInflaterFactory2C5937f0;
        this.f26571f = c0076d;
    }

    @Override // p081d2.AbstractC3726b
    /* JADX INFO: renamed from: f */
    public final IntentFilter mo11015f() {
        switch (this.f26569d) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                return intentFilter;
            default:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.TIME_SET");
                intentFilter2.addAction("android.intent.action.TIMEZONE_CHANGED");
                intentFilter2.addAction("android.intent.action.TIME_TICK");
                return intentFilter2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0046  */
    @Override // p081d2.AbstractC3726b
    /* JADX INFO: renamed from: k */
    public final int mo11020k() {
        Location location;
        boolean z9;
        long j11;
        Location lastKnownLocation;
        switch (this.f26569d) {
            case 0:
                return AbstractC5968y.m13673a((PowerManager) this.f26571f) ? 2 : 1;
            default:
                C0076d c0076d = (C0076d) this.f26571f;
                C5955o0 c5955o0 = (C5955o0) c0076d.f180d;
                LocationManager locationManager = (LocationManager) c0076d.f179c;
                if (c5955o0.f26744b <= System.currentTimeMillis()) {
                    Context context = (Context) c0076d.f178b;
                    Location lastKnownLocation2 = null;
                    if (AbstractC10963ad.m20328a(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                        if (locationManager == null) {
                            lastKnownLocation = null;
                        } else {
                            try {
                                if (locationManager.isProviderEnabled("network")) {
                                    lastKnownLocation = locationManager.getLastKnownLocation("network");
                                } else {
                                    lastKnownLocation = null;
                                }
                            } catch (Exception e2) {
                                Log.d("TwilightManager", "Failed to get last known location", e2);
                            }
                        }
                        location = lastKnownLocation;
                    } else {
                        location = null;
                    }
                    if (AbstractC10963ad.m20328a(context, "android.permission.ACCESS_FINE_LOCATION") == 0 && locationManager != null) {
                        try {
                            if (locationManager.isProviderEnabled("gps")) {
                                lastKnownLocation2 = locationManager.getLastKnownLocation("gps");
                            }
                        } catch (Exception e11) {
                            Log.d("TwilightManager", "Failed to get last known location", e11);
                        }
                    }
                    if (lastKnownLocation2 == null || location == null ? lastKnownLocation2 != null : lastKnownLocation2.getTime() > location.getTime()) {
                        location = lastKnownLocation2;
                    }
                    z9 = false;
                    if (location != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (C5953n0.f26738d == null) {
                            C5953n0.f26738d = new C5953n0();
                        }
                        C5953n0 c5953n0 = C5953n0.f26738d;
                        c5953n0.m13643a(location.getLatitude(), location.getLongitude(), jCurrentTimeMillis - SCSConfiguration.LVM_SCS_ENDPOINT_READ_EXPIRED_TIME_MS);
                        c5953n0.m13643a(location.getLatitude(), location.getLongitude(), jCurrentTimeMillis);
                        z9 = c5953n0.f26741c == 1;
                        long j12 = c5953n0.f26740b;
                        long j13 = c5953n0.f26739a;
                        c5953n0.m13643a(location.getLatitude(), location.getLongitude(), jCurrentTimeMillis + SCSConfiguration.LVM_SCS_ENDPOINT_READ_EXPIRED_TIME_MS);
                        long j14 = c5953n0.f26740b;
                        if (j12 == -1 || j13 == -1) {
                            j11 = jCurrentTimeMillis + 43200000;
                        } else {
                            if (jCurrentTimeMillis > j13) {
                                j12 = j14;
                            } else if (jCurrentTimeMillis > j12) {
                                j12 = j13;
                            }
                            j11 = j12 + 60000;
                        }
                        c5955o0.f26743a = z9;
                        c5955o0.f26744b = j11;
                    } else {
                        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                        int i11 = Calendar.getInstance().get(11);
                        if (i11 < 6 || i11 >= 22) {
                            z9 = true;
                        }
                    }
                    break;
                } else {
                    z9 = c5955o0.f26743a;
                }
                return z9 ? 2 : 1;
        }
    }

    @Override // p081d2.AbstractC3726b
    /* JADX INFO: renamed from: s */
    public final void mo11028s() {
        switch (this.f26569d) {
            case 0:
                this.f26570e.m13599o(true);
                break;
            default:
                this.f26570e.m13599o(true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5931c0(LayoutInflaterFactory2C5937f0 layoutInflaterFactory2C5937f0, Context context) {
        super(layoutInflaterFactory2C5937f0);
        this.f26570e = layoutInflaterFactory2C5937f0;
        this.f26571f = (PowerManager) context.getApplicationContext().getSystemService("power");
    }
}
