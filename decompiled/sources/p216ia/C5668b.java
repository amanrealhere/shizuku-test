package p216ia;

import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: renamed from: ia.b */
/* JADX INFO: loaded from: classes.dex */
public final class C5668b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25792a;

    /* JADX INFO: renamed from: a */
    public final ViewPropertyAnimator m13190a(View view, int i11) {
        switch (this.f25792a) {
            case 0:
                return view.animate().translationY(i11);
            case 1:
                return view.animate().translationX(-i11);
            default:
                return view.animate().translationX(i11);
        }
    }
}
