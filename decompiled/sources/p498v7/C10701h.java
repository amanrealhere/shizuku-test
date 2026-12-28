package p498v7;

import com.airbnb.lottie.LottieAnimationView;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: v7.h */
/* JADX INFO: loaded from: classes.dex */
public final class C10701h implements InterfaceC10720y {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42695a;

    /* JADX INFO: renamed from: b */
    public final WeakReference f42696b;

    public C10701h(LottieAnimationView lottieAnimationView, int i11) {
        this.f42695a = i11;
        switch (i11) {
            case 1:
                this.f42696b = new WeakReference(lottieAnimationView);
                break;
            default:
                this.f42696b = new WeakReference(lottieAnimationView);
                break;
        }
    }

    @Override // p498v7.InterfaceC10720y
    public final void onResult(Object obj) {
        switch (this.f42695a) {
            case 0:
                Throwable th2 = (Throwable) obj;
                LottieAnimationView lottieAnimationView = (LottieAnimationView) this.f42696b.get();
                if (lottieAnimationView != null) {
                    int i11 = lottieAnimationView.f6762d;
                    if (i11 != 0) {
                        lottieAnimationView.setImageResource(i11);
                    }
                    InterfaceC10720y interfaceC10720y = lottieAnimationView.f6761c;
                    if (interfaceC10720y == null) {
                        interfaceC10720y = LottieAnimationView.f6753i2;
                    }
                    interfaceC10720y.onResult(th2);
                    break;
                }
                break;
            default:
                C10703i c10703i = (C10703i) obj;
                LottieAnimationView lottieAnimationView2 = (LottieAnimationView) this.f42696b.get();
                if (lottieAnimationView2 != null) {
                    lottieAnimationView2.setComposition(c10703i);
                    break;
                }
                break;
        }
    }
}
