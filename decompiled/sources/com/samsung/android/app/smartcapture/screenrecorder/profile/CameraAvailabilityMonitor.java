package com.samsung.android.app.smartcapture.screenrecorder.profile;

import android.content.Context;
import android.hardware.camera2.CameraManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SemSystemProperties;
import android.telephony.TelephonyManager;
import android.view.ContextThemeWrapper;
import com.samsung.android.app.sdk.deepsky.objectcapture.utils.ServiceManagerUtil;
import com.samsung.android.app.smartcapture.screenrecorder.util.Log;
import com.samsung.android.lib.episode.EternalContract;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class CameraAvailabilityMonitor {

    /* JADX INFO: renamed from: i */
    public static volatile CameraAvailabilityMonitor f14087i;

    /* JADX INFO: renamed from: a */
    public final Context f14088a;

    /* JADX INFO: renamed from: b */
    public final CameraManager f14089b;

    /* JADX INFO: renamed from: c */
    public boolean f14090c;

    /* JADX INFO: renamed from: d */
    public final HashSet f14091d;

    /* JADX INFO: renamed from: e */
    public final Handler f14092e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f14093f = new ArrayList();

    /* JADX INFO: renamed from: g */
    public final Handler f14094g = new Handler(Looper.getMainLooper()) { // from class: com.samsung.android.app.smartcapture.screenrecorder.profile.CameraAvailabilityMonitor.1
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            CameraAvailabilityMonitor cameraAvailabilityMonitor = CameraAvailabilityMonitor.this;
            ArrayList arrayList = cameraAvailabilityMonitor.f14093f;
            int i11 = message.what;
            if (i11 == 1001) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((CameraAvailableListener) it.next()).mo7039a(true);
                    Log.m7175a("CameraAvailabilityMonitor", "callCameraAvailableListener");
                }
                cameraAvailabilityMonitor.f14090c = false;
                return;
            }
            if (i11 != 1002) {
                return;
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((CameraAvailableListener) it2.next()).mo7039a(false);
                Log.m7175a("CameraAvailabilityMonitor", "callCameraUnavailableListener");
            }
            cameraAvailabilityMonitor.f14090c = true;
        }
    };

    /* JADX INFO: renamed from: h */
    public final CameraManager.AvailabilityCallback f14095h = new CameraManager.AvailabilityCallback() { // from class: com.samsung.android.app.smartcapture.screenrecorder.profile.CameraAvailabilityMonitor.2
        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public final void onCameraAvailable(String str) {
            Log.m7175a("CameraAvailabilityMonitor", "onCameraAvailable : " + str);
            CameraAvailabilityMonitor cameraAvailabilityMonitor = CameraAvailabilityMonitor.this;
            HashSet hashSet = cameraAvailabilityMonitor.f14091d;
            hashSet.remove(str);
            if (hashSet.isEmpty()) {
                Handler handler = cameraAvailabilityMonitor.f14094g;
                if (handler.hasMessages(1001)) {
                    handler.removeMessages(1001);
                }
                Message message = new Message();
                message.what = 1001;
                handler.sendMessageDelayed(message, 100L);
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public final void onCameraUnavailable(String str) {
            Log.m7175a("CameraAvailabilityMonitor", "onCameraUnavailable : " + str);
            CameraAvailabilityMonitor cameraAvailabilityMonitor = CameraAvailabilityMonitor.this;
            cameraAvailabilityMonitor.f14091d.add(str);
            Handler handler = cameraAvailabilityMonitor.f14094g;
            if (handler.hasMessages(ServiceManagerUtil.MSG_INSERT_CLIPPED_IMAGE_TO_DB)) {
                handler.removeMessages(ServiceManagerUtil.MSG_INSERT_CLIPPED_IMAGE_TO_DB);
            }
            Message message = new Message();
            message.what = ServiceManagerUtil.MSG_INSERT_CLIPPED_IMAGE_TO_DB;
            handler.sendMessageDelayed(message, 200L);
        }
    };

    public interface CameraAvailableListener {
        /* JADX INFO: renamed from: a */
        void mo7039a(boolean z9);
    }

    public CameraAvailabilityMonitor(ContextThemeWrapper contextThemeWrapper) {
        Context applicationContext = contextThemeWrapper.getApplicationContext();
        this.f14088a = applicationContext;
        this.f14089b = (CameraManager) applicationContext.getSystemService("camera");
        this.f14091d = new HashSet();
        HandlerThread handlerThread = new HandlerThread("CameraAvailabilityMonitor");
        handlerThread.start();
        this.f14092e = new Handler(handlerThread.getLooper());
    }

    /* JADX INFO: renamed from: a */
    public final boolean m7069a() {
        Log.m7175a("CameraAvailabilityMonitor", "isCameraPreviewOn : mIsCameraPreviewOn is " + this.f14090c);
        boolean zEquals = SemSystemProperties.get("service.camera.sfs.running", "0").equals("1");
        boolean zEquals2 = SemSystemProperties.get("service.bioface.authenticating", "0").equals("1");
        TelephonyManager telephonyManager = (TelephonyManager) this.f14088a.getSystemService(EternalContract.DEVICE_TYPE_PHONE);
        return (!this.f14090c || zEquals || zEquals2 || (telephonyManager != null ? telephonyManager.semIsVideoCall() : false)) ? false : true;
    }
}
