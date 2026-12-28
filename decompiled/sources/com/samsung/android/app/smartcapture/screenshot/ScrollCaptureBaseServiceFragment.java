package com.samsung.android.app.smartcapture.screenshot;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.view.WindowInsets;
import android.view.WindowManager;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.screenshot.fragment.ServiceFragment;
import com.samsung.android.app.smartcapture.screenshot.scroll.ScrollCaptureComposer;
import com.samsung.android.app.smartcapture.screenshot.scroll.ScrollCaptureManager;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;

/* JADX INFO: loaded from: classes.dex */
public abstract class ScrollCaptureBaseServiceFragment extends ServiceFragment {

    /* JADX INFO: renamed from: i */
    public final ScrollCaptureManager f14823i;

    public ScrollCaptureBaseServiceFragment(Context context, Intent intent) {
        super(context, intent);
        this.f14823i = new ScrollCaptureManager(context);
    }

    @Override // com.samsung.android.app.smartcapture.screenshot.fragment.ServiceFragment
    /* JADX INFO: renamed from: b */
    public final WindowManager.LayoutParams mo7343b() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(DeviceUtils.m6286K("SEM_TYPE_SCROLL_CAPTURE"), R.string.db_wal_sync_mode, -3);
        layoutParams.softInputMode = 32;
        layoutParams.setTitle(getClass().getName());
        layoutParams.setFitInsetsIgnoringVisibility(true);
        layoutParams.setFitInsetsTypes(WindowInsets.Type.navigationBars());
        layoutParams.type = DeviceUtils.m6286K("SEM_TYPE_SCROLL_CAPTURE");
        layoutParams.flags |= 132128;
        layoutParams.semAddExtensionFlags(SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH);
        layoutParams.width = -1;
        layoutParams.height = -1;
        layoutParams.gravity = 8388691;
        layoutParams.format = -3;
        layoutParams.screenOrientation = this instanceof ServiceFragmentForStandAlone ? -1 : 14;
        layoutParams.setTitle("ScreenshotUiService");
        return layoutParams;
    }

    @Override // com.samsung.android.app.smartcapture.screenshot.fragment.ServiceFragment
    /* JADX INFO: renamed from: d */
    public void mo7344d() {
        Log.m6504d("ScrollCaptureBaseServiceFragment", "onDestroy");
        if (mo7345i() != null) {
            mo7345i().mo7310q();
        }
        ScrollCaptureManager scrollCaptureManager = this.f14823i;
        if (scrollCaptureManager != null) {
            synchronized (scrollCaptureManager) {
                scrollCaptureManager.f14954a.m6514d("release", new Object[0]);
                ScrollCaptureComposer scrollCaptureComposer = scrollCaptureManager.f14956c;
                if (scrollCaptureComposer.f14927f != null) {
                    scrollCaptureComposer.f14927f = null;
                }
                Bitmap bitmap = scrollCaptureComposer.f14926e;
                if (bitmap != null) {
                    bitmap.recycle();
                    scrollCaptureComposer.f14926e = null;
                }
                scrollCaptureManager.f14966m = null;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public abstract ScrollCaptureAbstractMainUiView mo7345i();

    /* JADX INFO: renamed from: j */
    public abstract void mo7346j();
}
