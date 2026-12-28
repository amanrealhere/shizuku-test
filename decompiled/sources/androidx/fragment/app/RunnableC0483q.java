package androidx.fragment.app;

/* JADX INFO: renamed from: androidx.fragment.app.q */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0483q implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2043a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2044b;

    public /* synthetic */ RunnableC0483q(int i11, Object obj) {
        this.f2043a = i11;
        this.f2044b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2043a) {
            case 0:
                DialogInterfaceOnCancelListenerC0499u dialogInterfaceOnCancelListenerC0499u = (DialogInterfaceOnCancelListenerC0499u) this.f2044b;
                dialogInterfaceOnCancelListenerC0499u.mOnDismissListener.onDismiss(dialogInterfaceOnCancelListenerC0499u.mDialog);
                break;
            case 1:
                ((Fragment) this.f2044b).startPostponedEnterTransition();
                break;
            default:
                ((AbstractC0441f1) this.f2044b).m1331z(true);
                break;
        }
    }
}
