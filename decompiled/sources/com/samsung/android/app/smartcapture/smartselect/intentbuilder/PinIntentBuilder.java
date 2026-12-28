package com.samsung.android.app.smartcapture.smartselect.intentbuilder;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.reflections.MultiWindowManagerReflection;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper;
import com.samsung.android.app.smartcapture.smartselect.SmartClipMainService;
import com.samsung.android.app.smartcapture.smartselect.util.SmartClipUtils;
import com.samsung.android.app.smartcapture.smartselect.util.SmartSelectToastManager;

/* JADX INFO: loaded from: classes.dex */
public class PinIntentBuilder extends IntentBuilder {

    /* JADX INFO: renamed from: i */
    public Context f15848i;

    @Override // com.samsung.android.app.smartcapture.smartselect.intentbuilder.IntentBuilder
    /* JADX INFO: renamed from: b */
    public final void mo7658b(Context context, SmartClipMainService smartClipMainService) {
        Log.m6501a("PinIntentBuilder", "startService");
        Log.m6501a("PinIntentBuilder", "build");
        Bundle bundle = new Bundle();
        bundle.putParcelable("cropRect", this.f15836a);
        bundle.putParcelable("repository", this.f15838c);
        bundle.putParcelable("webData", this.f15843h);
        Intent intent = new Intent();
        Context context2 = this.f15848i;
        intent.setClassName(context2.getPackageName(), "com.samsung.android.app.smartcapture.pinscreen.pin.PinUiService");
        intent.putExtras(bundle);
        intent.putExtra("savedFilePath", this.f15839d);
        intent.putExtra("cropPointList", this.f15840e);
        intent.putExtra("topApplication", this.f15841f);
        intent.putExtra("resizeScaleRate", SmartClipUtils.m7747b(context2, this.f15836a));
        intent.putExtra("isMultiWindow", new MultiWindowManagerReflection().m6590t() || MultiWindowManagerReflection.m6580s());
        int iM6330o = DeviceUtils.m6330o(context2);
        Log.m6501a("PinIntentBuilder", "focusedUserId : " + iM6330o);
        SepWrapper.Context.m6648b(context2, intent, SepWrapper.UserHandle.m6673b(iM6330o));
        SmartSelectToastManager smartSelectToastManager = smartClipMainService.f15736w2;
        if (smartSelectToastManager != null) {
            smartSelectToastManager.m7752a();
        }
        if (smartClipMainService.m7625r()) {
            smartClipMainService.m7628u();
        }
    }
}
