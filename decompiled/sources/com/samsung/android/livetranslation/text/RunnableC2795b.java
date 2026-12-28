package com.samsung.android.livetranslation.text;

/* JADX INFO: renamed from: com.samsung.android.livetranslation.text.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2795b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17874a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ LiveTranslation.LiveTranslationTaskManagerListenerImpl f17875b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ KeyFrame f17876c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f17877d;

    public /* synthetic */ RunnableC2795b(int i11, KeyFrame keyFrame, LiveTranslation.LiveTranslationTaskManagerListenerImpl liveTranslationTaskManagerListenerImpl) {
        this.f17874a = 0;
        this.f17875b = liveTranslationTaskManagerListenerImpl;
        this.f17877d = i11;
        this.f17876c = keyFrame;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17874a) {
            case 0:
                this.f17875b.lambda$onTRLFinish$3(this.f17877d, this.f17876c);
                break;
            case 1:
                this.f17875b.lambda$onTRLFinish$4(this.f17876c, this.f17877d);
                break;
            case 2:
                this.f17875b.lambda$onSTRFinish$0(this.f17876c, this.f17877d);
                break;
            default:
                this.f17875b.lambda$onSTRFinish$2(this.f17876c, this.f17877d);
                break;
        }
    }

    public /* synthetic */ RunnableC2795b(LiveTranslation.LiveTranslationTaskManagerListenerImpl liveTranslationTaskManagerListenerImpl, KeyFrame keyFrame, int i11, int i12) {
        this.f17874a = i12;
        this.f17875b = liveTranslationTaskManagerListenerImpl;
        this.f17876c = keyFrame;
        this.f17877d = i11;
    }
}
