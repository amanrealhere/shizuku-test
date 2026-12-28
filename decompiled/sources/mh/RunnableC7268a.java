package mh;

import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.LiveScrollWindow;

/* JADX INFO: renamed from: mh.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC7268a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f30757a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7276i f30758b;

    public /* synthetic */ RunnableC7268a(C7276i c7276i, int i11) {
        this.f30757a = i11;
        this.f30758b = c7276i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f30757a;
        C7276i c7276i = this.f30758b;
        switch (i11) {
            case 0:
                int i12 = LiveScrollWindow.f11408V;
                c7276i.invoke();
                break;
            default:
                int i13 = LiveScrollWindow.f11408V;
                c7276i.invoke();
                break;
        }
    }
}
