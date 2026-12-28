package p396qj;

import com.samsung.android.app.smartcapture.screenrecorder.recorder.core.MP4Recorder;

/* JADX INFO: renamed from: qj.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC8592a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36256a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MP4Recorder f36257b;

    public /* synthetic */ RunnableC8592a(MP4Recorder mP4Recorder, int i11) {
        this.f36256a = i11;
        this.f36257b = mP4Recorder;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f36256a) {
            case 0:
                this.f36257b.m7151p(1101);
                return;
            default:
                MP4Recorder mP4Recorder = this.f36257b;
                synchronized (mP4Recorder) {
                    mP4Recorder.m7151p(mP4Recorder.f14351e);
                }
                return;
        }
    }
}
