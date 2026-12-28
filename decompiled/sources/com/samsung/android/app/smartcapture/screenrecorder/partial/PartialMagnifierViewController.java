package com.samsung.android.app.smartcapture.screenrecorder.partial;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.magnifier.MagnifierViewController;
import com.samsung.android.app.smartcapture.baseutil.view.CaptureUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/screenrecorder/partial/PartialMagnifierViewController;", "Lcom/samsung/android/app/smartcapture/baseutil/magnifier/MagnifierViewController;", "screenrecorder_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class PartialMagnifierViewController extends MagnifierViewController {

    /* JADX INFO: renamed from: o */
    public final Context f14000o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PartialMagnifierViewController(Context context) {
        super(context);
        AbstractC6405j.m14278f(context, "context");
        this.f14000o = context;
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.magnifier.MagnifierViewController
    /* JADX INFO: renamed from: a */
    public final Bitmap mo6520a(Rect rect) {
        return CaptureUtils.m6717b(this.f14000o, rect, DeviceUtils.m6286K("TYPE_SCREENSHOT"));
    }
}
