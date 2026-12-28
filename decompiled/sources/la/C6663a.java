package la;

import android.view.View;
import p522w9.AbstractC11042eg;
import ua.C10334f;

/* JADX INFO: renamed from: la.a */
/* JADX INFO: loaded from: classes.dex */
public final class C6663a extends AbstractC11042eg {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f29061a;

    public /* synthetic */ C6663a(C10334f c10334f, int i11) {
        this.f29061a = i11;
    }

    @Override // p522w9.AbstractC11042eg
    /* JADX INFO: renamed from: a */
    public final float mo7268a(Object obj) {
        switch (this.f29061a) {
            case 0:
                return ((C6666d) obj).getDisplayedWidthIncrease();
            case 1:
                return ((View) obj).getScaleX() * 1000.0f;
            default:
                return ((View) obj).getScaleY() * 1000.0f;
        }
    }

    @Override // p522w9.AbstractC11042eg
    /* JADX INFO: renamed from: b */
    public final void mo7269b(Object obj, float f11) {
        switch (this.f29061a) {
            case 0:
                ((C6666d) obj).setDisplayedWidthIncrease(f11);
                break;
            case 1:
                ((View) obj).setScaleX(f11 / 1000.0f);
                break;
            default:
                ((View) obj).setScaleY(f11 / 1000.0f);
                break;
        }
    }
}
