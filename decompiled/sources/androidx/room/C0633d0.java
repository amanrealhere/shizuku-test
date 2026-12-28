package androidx.room;

import com.samsung.android.app.smartcapture.baseutil.image.C2paEmbedder;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: androidx.room.d0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0633d0 implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3139a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Runnable f3140b;

    public /* synthetic */ C0633d0(int i11, Runnable runnable) {
        this.f3139a = i11;
        this.f3140b = runnable;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i11 = this.f3139a;
        Runnable runnable = this.f3140b;
        switch (i11) {
            case 0:
                runnable.run();
                return Unit.f28134a;
            default:
                if (runnable != null) {
                    return Boolean.valueOf(C2paEmbedder.f13123d.post(runnable));
                }
                C2paEmbedder c2paEmbedder = C2paEmbedder.f13120a;
                return null;
        }
    }
}
