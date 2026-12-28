package p315n4;

import android.view.View;
import p522w9.AbstractC11042eg;

/* JADX INFO: renamed from: n4.d */
/* JADX INFO: loaded from: classes.dex */
public final class C7473d extends AbstractC11042eg {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f31278a;

    @Override // p522w9.AbstractC11042eg
    /* JADX INFO: renamed from: a */
    public final float mo7268a(Object obj) {
        switch (this.f31278a) {
            case 0:
                return ((View) obj).getAlpha();
            case 1:
                return ((View) obj).getTranslationX();
            case 2:
                return ((View) obj).getTranslationY();
            case 3:
                return ((View) obj).getScaleX();
            case 4:
                return ((View) obj).getScaleY();
            case 5:
                return ((View) obj).getRotation();
            case 6:
                return ((View) obj).getRotationX();
            default:
                return ((View) obj).getRotationY();
        }
    }

    @Override // p522w9.AbstractC11042eg
    /* JADX INFO: renamed from: b */
    public final void mo7269b(Object obj, float f11) {
        switch (this.f31278a) {
            case 0:
                ((View) obj).setAlpha(f11);
                break;
            case 1:
                ((View) obj).setTranslationX(f11);
                break;
            case 2:
                ((View) obj).setTranslationY(f11);
                break;
            case 3:
                ((View) obj).setScaleX(f11);
                break;
            case 4:
                ((View) obj).setScaleY(f11);
                break;
            case 5:
                ((View) obj).setRotation(f11);
                break;
            case 6:
                ((View) obj).setRotationX(f11);
                break;
            default:
                ((View) obj).setRotationY(f11);
                break;
        }
    }
}
