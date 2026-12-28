package sj;

import com.samsung.android.app.smartcapture.screenrecorder.view.FloatingButtonView;

/* JADX INFO: renamed from: sj.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC9454a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f38874a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ FloatingButtonView f38875b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f38876c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f38877d;

    public /* synthetic */ RunnableC9454a(FloatingButtonView floatingButtonView, int i11, int i12, int i13) {
        this.f38874a = i13;
        this.f38875b = floatingButtonView;
        this.f38876c = i11;
        this.f38877d = i12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f38874a) {
            case 0:
                FloatingButtonView.m7223G(this.f38875b.f14548f, this.f38876c, this.f38877d, false);
                break;
            default:
                FloatingButtonView.m7223G(this.f38875b.f14548f, this.f38876c, this.f38877d, false);
                break;
        }
    }
}
