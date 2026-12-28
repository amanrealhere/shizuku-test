package com.samsung.android.app.smartcapture.baseutil.reflections;

import android.content.Context;
import android.graphics.Rect;
import android.os.IBinder;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.content.smartclip.SemSmartClipDataRepository;
import java.lang.reflect.Method;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
public class SpenGestureManagerServiceReflection extends AbstractBaseReflection {
    @Override // com.samsung.android.app.smartcapture.baseutil.reflections.AbstractBaseReflection
    /* JADX INFO: renamed from: b */
    public final String mo6567b() {
        return "com.samsung.android.content.smartclip.SpenGestureManager";
    }

    /* JADX INFO: renamed from: h */
    public final SemSmartClipDataRepository m6596h(Context context, Rect rect, IBinder iBinder, int i11) {
        String str;
        Class cls;
        SemSmartClipDataRepository semSmartClipDataRepository = null;
        try {
            str = (String) Context.class.getField("SEM_SPEN_GESTURE_SERVICE").get(null);
        } catch (Exception e2) {
            AbstractC6317a.m14175s(e2, "getSmartClipDataByScreenRect : Failed to get service name. e=", "SpenGestureManagerServiceReflection");
            str = "spengestureservice";
        }
        Object systemService = context.getSystemService(str);
        if (systemService != null && (cls = this.f13328a) != null) {
            for (Method method : cls.getDeclaredMethods()) {
                if (method.getName().equals("getSmartClipDataByScreenRect") && method.getParameterCount() > 3) {
                    semSmartClipDataRepository = (SemSmartClipDataRepository) m6570f(systemService, "getSmartClipDataByScreenRect", method.getParameterTypes(), rect, iBinder, Integer.valueOf(i11), 1);
                    break;
                }
            }
        }
        Log.m6501a("SpenGestureManagerServiceReflection", "getSmartClipDataByScreenRect, semSmartClipDataRepository : " + semSmartClipDataRepository);
        return semSmartClipDataRepository;
    }
}
