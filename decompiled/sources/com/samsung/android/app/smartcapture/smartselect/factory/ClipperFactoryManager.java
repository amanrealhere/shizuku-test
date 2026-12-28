package com.samsung.android.app.smartcapture.smartselect.factory;

import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.smartselect.util.SmartClipUtils;

/* JADX INFO: loaded from: classes.dex */
public class ClipperFactoryManager {

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.smartselect.factory.ClipperFactoryManager$1 */
    public static /* synthetic */ class C25651 {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f15822a;

        static {
            int[] iArr = new int[SmartClipUtils.SelectMode.values().length];
            f15822a = iArr;
            try {
                iArr[SmartClipUtils.SelectMode.RECTANGLE_MODE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15822a[SmartClipUtils.SelectMode.OVAL_MODE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15822a[SmartClipUtils.SelectMode.LASSO_MODE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15822a[SmartClipUtils.SelectMode.AGIF_MODE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f15822a[SmartClipUtils.SelectMode.PIN_MODE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static ClipperFactory m7652a(SmartClipUtils.SelectMode selectMode, SmartClipUtils.SmartSelectLaunchMode smartSelectLaunchMode) {
        Log.m6504d("ClipperFactoryManager", "getFactory selectMode is " + selectMode + ", launchMode is " + smartSelectLaunchMode);
        int i11 = C25651.f15822a[selectMode.ordinal()];
        if (i11 == 1) {
            return smartSelectLaunchMode == SmartClipUtils.SmartSelectLaunchMode.MODE_SPEN ? new RectangleSelectableClipperFactory() : new RectangleResizableClipperFactory();
        }
        if (i11 == 2) {
            return smartSelectLaunchMode == SmartClipUtils.SmartSelectLaunchMode.MODE_SPEN ? new OvalSelectableClipperFactory() : new OvalResizableClipperFactory();
        }
        if (i11 == 3) {
            return new LassoClipperFactory();
        }
        if (i11 == 4) {
            return new GifClipperFactory();
        }
        if (i11 != 5) {
            return null;
        }
        return new PinClipperFactory();
    }
}
