package p288lj;

import android.media.MediaScannerConnection;
import android.net.Uri;
import com.samsung.android.app.smartcapture.baseutil.file.MediaSaveUtil;
import com.samsung.android.app.smartcapture.screenrecorder.util.Log;

/* JADX INFO: renamed from: lj.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6742c implements MediaScannerConnection.OnScanCompletedListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f29349a;

    @Override // android.media.MediaScannerConnection.OnScanCompletedListener
    public final void onScanCompleted(String str, Uri uri) {
        switch (this.f29349a) {
            case 0:
                Log.m7178d("ScreenRecorderController", "File size updated in Media DB after adding SEF data");
                break;
            default:
                String str2 = MediaSaveUtil.f13104a;
                com.samsung.android.app.smartcapture.baseutil.log.Log.m6501a("MediaSaveUtil", "scanning is successful, path = " + str + " , uri = " + uri);
                break;
        }
    }
}
