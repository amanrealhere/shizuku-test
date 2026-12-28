package p375pj;

import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.screenrecorder.recorder.FileNameMaker;
import com.samsung.android.app.smartcapture.screenrecorder.util.Log;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: pj.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC8230a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f34740a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ FileNameMaker f34741b;

    public /* synthetic */ RunnableC8230a(FileNameMaker fileNameMaker, int i11) {
        this.f34740a = i11;
        this.f34741b = fileNameMaker;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f34740a) {
            case 0:
                FileNameMaker fileNameMaker = this.f34741b;
                fileNameMaker.f14214e.scheduleAtFixedRate(fileNameMaker.f14216g, 0L, 10000L, TimeUnit.MILLISECONDS);
                break;
            default:
                FileNameMaker fileNameMaker2 = this.f34741b;
                String strM6280E = DeviceUtils.m6280E(fileNameMaker2.f14210a);
                Log.m7175a("FileNameMaker", "checkTopMostApplicationName : " + strM6280E);
                HashMap map = fileNameMaker2.f14213d;
                Integer num = (Integer) map.get(strM6280E);
                if (num == null) {
                    num = 0;
                }
                int iIntValue = num.intValue() + 1;
                map.put(strM6280E, Integer.valueOf(iIntValue));
                if (iIntValue >= fileNameMaker2.f14212c) {
                    fileNameMaker2.f14211b = strM6280E;
                    fileNameMaker2.f14212c = iIntValue;
                }
                break;
        }
    }
}
