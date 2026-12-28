package p015ak;

import com.samsung.android.app.smartcapture.baseutil.view.RevealImageView;
import com.samsung.android.app.smartcapture.screenwriter.ScreenWriterActivity;

/* JADX INFO: renamed from: ak.d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0269d implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f792a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ScreenWriterActivity f793b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f794c;

    public /* synthetic */ RunnableC0269d(ScreenWriterActivity screenWriterActivity, int i11, int i12) {
        this.f792a = i12;
        this.f793b = screenWriterActivity;
        this.f794c = i11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RevealImageView revealImageView;
        int i11 = this.f792a;
        int i12 = this.f794c;
        ScreenWriterActivity screenWriterActivity = this.f793b;
        switch (i11) {
            case 0:
                boolean z9 = ScreenWriterActivity.f15264M3;
                screenWriterActivity.m7492n(i12);
                break;
            case 1:
                screenWriterActivity.f15272C2 = null;
                if (i12 == screenWriterActivity.f15270B2 && (revealImageView = screenWriterActivity.f15315a3) != null) {
                    screenWriterActivity.f15268A2 = 2;
                    revealImageView.m6743c(0, 500, new RunnableC0269d(screenWriterActivity, i12, 3), false, false, true);
                    break;
                }
                break;
            case 2:
                screenWriterActivity.f15315a3.setVisibility(8);
                if (i12 == screenWriterActivity.f15270B2) {
                    screenWriterActivity.f15268A2 = 0;
                }
                break;
            default:
                boolean z11 = ScreenWriterActivity.f15264M3;
                screenWriterActivity.m7492n(i12);
                break;
        }
    }
}
