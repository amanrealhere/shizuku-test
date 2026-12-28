package com.samsung.android.app.sdk.deepsky.contract.suggestion.view.widget;

/* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.contract.suggestion.view.widget.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2138a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9896a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ SwipeDismissFrameLayout f9897b;

    public /* synthetic */ RunnableC2138a(SwipeDismissFrameLayout swipeDismissFrameLayout, int i11) {
        this.f9896a = i11;
        this.f9897b = swipeDismissFrameLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f9896a;
        SwipeDismissFrameLayout swipeDismissFrameLayout = this.f9897b;
        switch (i11) {
            case 0:
                SwipeDismissFrameLayout.MyOnDismissedListener.onDismissed$lambda$0(swipeDismissFrameLayout);
                break;
            default:
                SwipeDismissFrameLayout.MyOnSwipeProgressChangedListener.onSwipeCanceled$lambda$0(swipeDismissFrameLayout);
                break;
        }
    }
}
