package com.samsung.android.livetranslation.text;

/* JADX INFO: renamed from: com.samsung.android.livetranslation.text.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2796c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17878a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ LiveTranslation.LiveTranslationTaskManagerListenerImpl f17879b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f17880c;

    public /* synthetic */ RunnableC2796c(LiveTranslation.LiveTranslationTaskManagerListenerImpl liveTranslationTaskManagerListenerImpl, int i11, int i12) {
        this.f17878a = i12;
        this.f17879b = liveTranslationTaskManagerListenerImpl;
        this.f17880c = i11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17878a) {
            case 0:
                this.f17879b.lambda$onTRLFinish$6(this.f17880c);
                break;
            default:
                this.f17879b.lambda$onTRLFinish$5(this.f17880c);
                break;
        }
    }
}
