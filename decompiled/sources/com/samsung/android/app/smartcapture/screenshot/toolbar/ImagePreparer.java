package com.samsung.android.app.smartcapture.screenshot.toolbar;

import android.content.Context;
import android.graphics.Bitmap;
import com.samsung.android.app.C2115b;
import com.samsung.android.app.smartcapture.baseutil.content.SmartClipDataExtractor;
import com.samsung.android.app.smartcapture.baseutil.image.FileSaveTask;
import com.samsung.android.app.smartcapture.baseutil.image.ImageFileManager;
import p004a3.AbstractC0073a;
import p265kk.C6365a;

/* JADX INFO: loaded from: classes.dex */
public class ImagePreparer {

    /* JADX INFO: renamed from: a */
    public ImageFileManager f15204a;

    /* JADX INFO: renamed from: b */
    public String f15205b;

    /* JADX INFO: renamed from: c */
    public Context f15206c;

    /* JADX INFO: renamed from: d */
    public C6365a f15207d;

    /* JADX INFO: renamed from: a */
    public final void m7446a(Bitmap bitmap, ImageFileManager.PrepareListener prepareListener, SmartClipDataExtractor.WebData webData) {
        ImageFileManager imageFileManager = this.f15204a;
        Context context = this.f15206c;
        String str = this.f15205b;
        if (bitmap != null) {
            AbstractC0073a.m148D("prepareImageFile : preparing. ", str, "ImagePreparer");
            this.f15207d.get();
            imageFileManager.f13143a.add(0, new FileSaveTask(ScrollCaptureUtil.m7447a(context, str), bitmap, webData));
        }
        imageFileManager.m6463a(context, new C2115b(18, this, prepareListener));
    }
}
