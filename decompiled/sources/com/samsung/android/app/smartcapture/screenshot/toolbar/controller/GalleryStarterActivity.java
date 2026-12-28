package com.samsung.android.app.smartcapture.screenshot.toolbar.controller;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.file.MediaUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.screenshot.MainUiViewForStandAlone;
import com.samsung.android.app.smartcapture.screenshot.ToastManager;
import p228j.AbstractActivityC5956p;

/* JADX INFO: loaded from: classes.dex */
public class GalleryStarterActivity extends AbstractActivityC5956p {

    /* JADX INFO: renamed from: s2 */
    public final ToastManager f15229s2 = new ToastManager(this);

    @Override // androidx.fragment.app.AbstractActivityC0464l0, p039c.AbstractActivityC1250l, android.app.Activity
    public final void onActivityResult(int i11, int i12, Intent intent) {
        Log.m6504d("GalleryStarterActivity", "onActivityResult() requestCode = " + i11 + ", resultCode = " + i12);
        super.onActivityResult(i11, i12, intent);
        if (i11 != 0) {
            return;
        }
        finish();
    }

    @Override // android.app.Activity
    public final void onEnterAnimationComplete() {
        Bundle extras;
        super.onEnterAnimationComplete();
        Log.m6504d("GalleryStarterActivity", "onEnterAnimationComplete");
        try {
            Intent intent = getIntent();
            if (intent == null || (extras = intent.getExtras()) == null) {
                return;
            }
            String string = extras.getString("filePathName");
            Bundle bundle = extras.getBundle("activityOptions");
            Uri uriM6432b = MediaUtils.m6432b(this, string);
            Intent intent2 = new Intent("android.intent.action.VIEW");
            intent2.setDataAndType(uriM6432b, MediaUtils.m6431a(string));
            intent2.putExtra("AbsolutePath", string);
            intent2.addFlags(524289);
            if (DeviceUtils.m6337r0()) {
                MainUiViewForStandAlone.setLaunchOverFocusedTask(intent2);
            }
            startActivityForResult(intent2, 0, bundle);
        } catch (ActivityNotFoundException unused) {
            Log.m6502b("GalleryStarterActivity", "ActivityNotFoundException occurred / toast shown");
            this.f15229s2.m7352a(getResources().getDimensionPixelSize(R.dimen.toast_margin_bottom), getString(R.string.install_an_image_viewer_to_see_this_screenshot));
            finish();
        }
    }

    @Override // androidx.fragment.app.AbstractActivityC0464l0, android.app.Activity
    public final void onResume() {
        super.onResume();
        Log.m6504d("GalleryStarterActivity", "onResume");
    }
}
