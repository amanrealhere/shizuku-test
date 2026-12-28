package p347oj;

import android.os.SystemClock;
import com.samsung.android.app.smartcapture.screenrecorder.profile.CameraAvailabilityMonitor;
import com.samsung.android.app.smartcapture.screenrecorder.util.Log;

/* JADX INFO: renamed from: oj.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC7882a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f32767a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ CameraAvailabilityMonitor f32768b;

    public /* synthetic */ RunnableC7882a(CameraAvailabilityMonitor cameraAvailabilityMonitor, int i11) {
        this.f32767a = i11;
        this.f32768b = cameraAvailabilityMonitor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f32767a) {
            case 0:
                CameraAvailabilityMonitor cameraAvailabilityMonitor = this.f32768b;
                cameraAvailabilityMonitor.getClass();
                long jUptimeMillis = SystemClock.uptimeMillis();
                cameraAvailabilityMonitor.f14089b.registerAvailabilityCallback(cameraAvailabilityMonitor.f14095h, cameraAvailabilityMonitor.f14092e);
                Log.m7178d("CameraAvailabilityMonitor", "registerCameraAvailabilityMonitor took " + (SystemClock.uptimeMillis() - jUptimeMillis) + "ms");
                break;
            default:
                CameraAvailabilityMonitor cameraAvailabilityMonitor2 = this.f32768b;
                cameraAvailabilityMonitor2.f14089b.unregisterAvailabilityCallback(cameraAvailabilityMonitor2.f14095h);
                break;
        }
    }
}
