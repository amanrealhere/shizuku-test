package com.samsung.android.livetranslation.text;

/* JADX INFO: renamed from: com.samsung.android.livetranslation.text.d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2797d implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17881a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f17882b;

    public /* synthetic */ RunnableC2797d(int i11, Object obj) {
        this.f17881a = i11;
        this.f17882b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f17881a;
        Object obj = this.f17882b;
        switch (i11) {
            case 0:
                ((LiveTranslation.LiveTranslationTaskManagerListenerImpl) obj).lambda$onSTRFinish$1();
                break;
            default:
                LiveTranslation.lambda$_captureRequestCallback$0((LiveTranslation.RenderingScreen) obj);
                break;
        }
    }
}
