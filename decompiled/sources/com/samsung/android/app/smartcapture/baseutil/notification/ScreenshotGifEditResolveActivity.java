package com.samsung.android.app.smartcapture.baseutil.notification;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class ScreenshotGifEditResolveActivity extends ScreenshotEditResolveActivity {
    @Override // com.samsung.android.app.smartcapture.baseutil.notification.ScreenshotEditResolveActivity, com.samsung.android.app.smartcapture.baseutil.notification.BaseActivity
    /* JADX INFO: renamed from: a */
    public final void mo6541a() {
        super.mo6541a();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(1);
        arrayList.add(this.f13274b);
        Intent intent = new Intent("com.sec.android.mimage.photoretouching.motionphoto");
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("selectedItems", arrayList);
        intent.putExtras(bundle);
        intent.putExtra("selectedCount", arrayList.size());
        startActivity(intent);
        finish();
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.notification.ScreenshotEditResolveActivity, com.samsung.android.app.smartcapture.baseutil.notification.BaseActivity
    /* JADX INFO: renamed from: c */
    public final String mo6543c() {
        return "ScreenshotGifEditResolveActivity";
    }
}
