package p345oh;

import com.samsung.android.app.smartcapture.aiassist.controller.screenentity.TextEntityHandler;
import com.samsung.android.app.smartcapture.aiassist.databinding.AiSelectMainLayoutBinding;
import kotlin.jvm.internal.AbstractC6405j;
import p526wg.C11450b;

/* JADX INFO: renamed from: oh.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC7880a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f32763a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ TextEntityHandler f32764b;

    public /* synthetic */ RunnableC7880a(TextEntityHandler textEntityHandler, int i11) {
        this.f32763a = i11;
        this.f32764b = textEntityHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f32763a;
        TextEntityHandler textEntityHandler = this.f32764b;
        switch (i11) {
            case 0:
                C11450b c11450b = textEntityHandler.f11586k;
                if (c11450b != null) {
                    c11450b.invoke(Boolean.FALSE);
                    return;
                } else {
                    AbstractC6405j.m14283k("closingServiceCallback");
                    throw null;
                }
            default:
                AiSelectMainLayoutBinding aiSelectMainLayoutBinding = textEntityHandler.f11581f;
                if (aiSelectMainLayoutBinding != null) {
                    aiSelectMainLayoutBinding.f11951r2.m6159f();
                    return;
                } else {
                    AbstractC6405j.m14283k("binding");
                    throw null;
                }
        }
    }
}
