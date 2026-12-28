package ch;

import com.airbnb.lottie.LottieAnimationView;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.layout.CapsuleLayoutManager;
import com.samsung.android.app.smartcapture.aiassist.view.capsule.TextButtonLayout;

/* JADX INFO: renamed from: ch.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1702a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6730a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ CapsuleLayoutManager f6731b;

    public /* synthetic */ RunnableC1702a(CapsuleLayoutManager capsuleLayoutManager, int i11) {
        this.f6730a = i11;
        this.f6731b = capsuleLayoutManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f6730a;
        CapsuleLayoutManager capsuleLayoutManager = this.f6731b;
        switch (i11) {
            case 0:
                TextButtonLayout textButtonLayout = capsuleLayoutManager.f11074j;
                LottieAnimationView lottieAnimationView = textButtonLayout.animationView;
                lottieAnimationView.setVisibility(8);
                textButtonLayout.f12819b.setVisibility(0);
                lottieAnimationView.m3555a();
                textButtonLayout.invalidate();
                break;
            default:
                TextButtonLayout textButtonLayout2 = capsuleLayoutManager.f11074j;
                LottieAnimationView lottieAnimationView2 = textButtonLayout2.animationView;
                lottieAnimationView2.setVisibility(0);
                textButtonLayout2.f12819b.setVisibility(8);
                lottieAnimationView2.m3558d();
                textButtonLayout2.invalidate();
                break;
        }
    }
}
