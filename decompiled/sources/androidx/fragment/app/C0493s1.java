package androidx.fragment.app;

import android.graphics.Rect;
import android.transition.Transition;

/* JADX INFO: renamed from: androidx.fragment.app.s1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0493s1 extends Transition.EpicenterCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2066a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Rect f2067b;

    public /* synthetic */ C0493s1(int i11, Rect rect) {
        this.f2066a = i11;
        this.f2067b = rect;
    }

    @Override // android.transition.Transition.EpicenterCallback
    public final Rect onGetEpicenter(Transition transition) {
        switch (this.f2066a) {
            case 0:
                return this.f2067b;
            default:
                Rect rect = this.f2067b;
                if (rect == null || rect.isEmpty()) {
                    return null;
                }
                return rect;
        }
    }
}
