package tj;

import com.samsung.android.app.smartcapture.baseutil.image.BitmapEncoder;
import com.samsung.android.app.smartcapture.baseutil.image.ImageFileManager;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.scrollcapture.util.GlobalScreenshotFileManager;
import com.samsung.android.app.smartcapture.screenshot.GlobalScreenshotTask;
import com.samsung.android.app.smartcapture.screenshot.MainUiViewForStandAlone;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: tj.e */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9800e implements GlobalScreenshotFileManager.StateChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40216a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f40217b;

    public /* synthetic */ C9800e(int i11, Object obj) {
        this.f40216a = i11;
        this.f40217b = obj;
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.scrollcapture.util.GlobalScreenshotFileManager.StateChangeListener
    /* JADX INFO: renamed from: a */
    public final void mo6615a(GlobalScreenshotFileManager.ScreenshotFileState screenshotFileState, GlobalScreenshotFileManager.ScreenshotFileState screenshotFileState2) {
        int i11 = this.f40216a;
        Object obj = this.f40217b;
        switch (i11) {
            case 0:
                GlobalScreenshotTask globalScreenshotTask = (GlobalScreenshotTask) obj;
                int i12 = GlobalScreenshotTask.f14698l;
                String str = globalScreenshotTask.f14701i;
                long j11 = screenshotFileState2.f13365a;
                long j12 = globalScreenshotTask.f14699g;
                StringBuilder sbM169u = AbstractC0073a.m169u(j11, "onGlobalScreenshotFileStateChanged : Changed TrId = ", " / Cur UI TrId = ");
                sbM169u.append(j12);
                Log.m6504d(str, sbM169u.toString());
                if (j12 == j11) {
                    boolean z9 = screenshotFileState.f13369e;
                    boolean z11 = screenshotFileState2.f13369e;
                    if (!z9 && z11) {
                        Log.m6501a(str, "onGlobalScreenshotFileStateChanged : Saving finished");
                        globalScreenshotTask.f13131d = 2;
                        ImageFileManager.PrepareListener prepareListener = globalScreenshotTask.f13132e;
                        if (prepareListener != null) {
                            prepareListener.mo388g(new BitmapEncoder.Result(), screenshotFileState2.f13366b, null);
                        }
                        break;
                    }
                }
                break;
            default:
                MainUiViewForStandAlone mainUiViewForStandAlone = (MainUiViewForStandAlone) obj;
                int i13 = MainUiViewForStandAlone.f14724b3;
                StringBuilder sb2 = new StringBuilder("mGlobalScreenshotFileStateChangeListener : State changed TrId = ");
                long j13 = screenshotFileState2.f13365a;
                sb2.append(j13);
                sb2.append(" / Cur UI TrId = ");
                sb2.append(mainUiViewForStandAlone.f14727J2);
                Log.m6504d("MainUiViewForStandAlone", sb2.toString());
                if (mainUiViewForStandAlone.f14727J2 == j13) {
                    boolean z12 = screenshotFileState.f13369e;
                    boolean z13 = screenshotFileState2.f13369e;
                    if (!z12 && z13) {
                        Log.m6504d("MainUiViewForStandAlone", "onGlobalScreenshotFileStateChanged : Saving finished");
                        mainUiViewForStandAlone.m7299B(screenshotFileState2);
                        break;
                    }
                }
                break;
        }
    }
}
