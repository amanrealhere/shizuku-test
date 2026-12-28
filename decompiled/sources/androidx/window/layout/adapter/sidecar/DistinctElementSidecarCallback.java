package androidx.window.layout.adapter.sidecar;

import android.os.IBinder;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarInterface;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import java.util.WeakHashMap;
import kotlin.jvm.internal.AbstractC6405j;
import p542x6.AbstractC11618b;
import p542x6.C11623g;

/* JADX INFO: loaded from: classes.dex */
public class DistinctElementSidecarCallback implements SidecarInterface.SidecarCallback {

    /* JADX INFO: renamed from: b */
    public SidecarDeviceState f3416b;

    /* JADX INFO: renamed from: d */
    public final C11623g f3418d;

    /* JADX INFO: renamed from: e */
    public final SidecarInterface.SidecarCallback f3419e;

    /* JADX INFO: renamed from: a */
    public final Object f3415a = new Object();

    /* JADX INFO: renamed from: c */
    public final WeakHashMap f3417c = new WeakHashMap();

    public DistinctElementSidecarCallback(C11623g c11623g, SidecarInterface.SidecarCallback sidecarCallback) {
        this.f3418d = c11623g;
        this.f3419e = sidecarCallback;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001f, code lost:
    
        if (p542x6.AbstractC11618b.m20913b(r2) == p542x6.AbstractC11618b.m20913b(r4)) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDeviceStateChanged(SidecarDeviceState sidecarDeviceState) {
        if (sidecarDeviceState == null) {
            return;
        }
        synchronized (this.f3415a) {
            try {
                C11623g c11623g = this.f3418d;
                SidecarDeviceState sidecarDeviceState2 = this.f3416b;
                c11623g.getClass();
                if (!AbstractC6405j.m14274b(sidecarDeviceState2, sidecarDeviceState)) {
                    if (sidecarDeviceState2 == null) {
                    }
                    this.f3416b = sidecarDeviceState;
                    this.f3419e.onDeviceStateChanged(sidecarDeviceState);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void onWindowLayoutChanged(IBinder iBinder, SidecarWindowLayoutInfo sidecarWindowLayoutInfo) {
        boolean zM20921b;
        synchronized (this.f3415a) {
            try {
                SidecarWindowLayoutInfo sidecarWindowLayoutInfo2 = (SidecarWindowLayoutInfo) this.f3417c.get(iBinder);
                this.f3418d.getClass();
                if (AbstractC6405j.m14274b(sidecarWindowLayoutInfo2, sidecarWindowLayoutInfo)) {
                    zM20921b = true;
                } else {
                    zM20921b = (sidecarWindowLayoutInfo2 == null || sidecarWindowLayoutInfo == null) ? false : C11623g.m20921b(AbstractC11618b.m20914c(sidecarWindowLayoutInfo2), AbstractC11618b.m20914c(sidecarWindowLayoutInfo));
                }
                if (zM20921b) {
                    return;
                }
                this.f3417c.put(iBinder, sidecarWindowLayoutInfo);
                this.f3419e.onWindowLayoutChanged(iBinder, sidecarWindowLayoutInfo);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
