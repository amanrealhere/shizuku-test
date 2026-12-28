package com.samsung.android.app.smartcapture.baseutil.image;

import android.content.Context;
import android.graphics.Bitmap;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class ImageFileManager {

    /* JADX INFO: renamed from: a */
    public final ArrayList f13143a = new ArrayList();

    public interface PrepareListener {
        /* JADX INFO: renamed from: g */
        void mo388g(BitmapEncoder.Result result, String str, Bitmap bitmap);
    }

    /* JADX INFO: renamed from: a */
    public final void m6463a(Context context, PrepareListener prepareListener) {
        ArrayList arrayList = this.f13143a;
        FileSaveTask fileSaveTask = arrayList.isEmpty() ? null : (FileSaveTask) arrayList.get(0);
        if (fileSaveTask == null) {
            Log.m6502b("ImageFileManager", "prepareImageFile : No enqueued saving task!");
            return;
        }
        Log.m6501a("ImageFileManager", "prepareImageFile : TaskCnt=" + arrayList.size() + ", File=" + fileSaveTask.getF13128a());
        fileSaveTask.mo6461d(context, prepareListener);
    }
}
