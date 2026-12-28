package com.samsung.android.app.smartcapture.aiassist.controller.livescroll;

import android.app.ActivityManager;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.SurfaceControl;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.lvmmanager.utils.Utils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p474u9.AbstractC10177l0;
import p566xx.AbstractC12172v;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/livescroll/RecorderOverlayLayers;", "", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class RecorderOverlayLayers {

    /* JADX INFO: renamed from: a */
    public static final RecorderOverlayLayers f11463a = new RecorderOverlayLayers();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f11464b;

    static {
        Logger.f13199a.getClass();
        f11464b = Logger.Companion.m6513b("RecorderOverlayLayers");
    }

    private RecorderOverlayLayers() {
    }

    /* JADX INFO: renamed from: a */
    public static SurfaceControl[] m5856a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        ActivityManager activityManager = (ActivityManager) context.getSystemService(ActivityManager.class);
        if (activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null && !runningAppProcesses.isEmpty()) {
            Iterator<T> it = runningAppProcesses.iterator();
            while (it.hasNext()) {
                String processName = ((ActivityManager.RunningAppProcessInfo) it.next()).processName;
                AbstractC6405j.m14277e(processName, "processName");
                if (AbstractC12172v.m21686g(processName, ":screenrecorder", false)) {
                    try {
                        Bundle bundleCall = context.getContentResolver().call(Uri.parse(Utils.URI_CONTENT_PREFIX + context.getPackageName() + ".recorderoverlay"), "getOverlayLayers", (String) null, (Bundle) null);
                        if (bundleCall != null) {
                            bundleCall.setClassLoader(SurfaceControl.class.getClassLoader());
                        }
                        SurfaceControl[] surfaceControlArr = bundleCall != null ? (SurfaceControl[]) bundleCall.getParcelableArray("overlayLayers", SurfaceControl.class) : null;
                        if (surfaceControlArr == null) {
                            surfaceControlArr = new SurfaceControl[0];
                        }
                        ArrayList arrayListM15704u = AbstractC7329l.m15704u(surfaceControlArr);
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : arrayListM15704u) {
                            if (((SurfaceControl) obj).isValid()) {
                                arrayList.add(obj);
                            }
                        }
                        return (SurfaceControl[]) arrayList.toArray(new SurfaceControl[0]);
                    } catch (Exception e2) {
                        f11464b.mo6510b(AbstractC10177l0.m19440f(e2, "could not ask the recorder for its windows : "), new Object[0]);
                        return new SurfaceControl[0];
                    }
                }
            }
        }
        return new SurfaceControl[0];
    }
}
