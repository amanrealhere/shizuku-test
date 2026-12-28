package p491v;

import android.R;
import android.util.FloatProperty;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.SeslProgressBar;
import kotlin.jvm.internal.AbstractC6405j;
import p546xa.AbstractC12005u0;

/* JADX INFO: renamed from: v.v2 */
/* JADX INFO: loaded from: classes.dex */
public final class C10604v2 extends FloatProperty {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42352a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C10604v2(String str, int i11) {
        super(str);
        this.f42352a = i11;
    }

    @Override // android.util.Property
    public final Float get(Object obj) {
        switch (this.f42352a) {
            case 0:
                return Float.valueOf(((SeslProgressBar) obj).f1061U2);
            case 1:
                View view = (View) obj;
                AbstractC6405j.m14278f(view, "view");
                return Float.valueOf(view.getAlpha());
            case 2:
                View view2 = (View) obj;
                AbstractC6405j.m14278f(view2, "view");
                return Float.valueOf(view2.getAlpha());
            case 3:
                View view3 = (View) obj;
                AbstractC6405j.m14278f(view3, "view");
                return Float.valueOf(view3.getAlpha());
            default:
                View view4 = (View) obj;
                AbstractC6405j.m14278f(view4, "view");
                return Float.valueOf(view4.getAlpha());
        }
    }

    @Override // android.util.FloatProperty
    public final void setValue(Object obj, float f11) {
        switch (this.f42352a) {
            case 0:
                SeslProgressBar seslProgressBar = (SeslProgressBar) obj;
                DecelerateInterpolator decelerateInterpolator = SeslProgressBar.f1036d3;
                seslProgressBar.m685r(f11, R.id.progress);
                seslProgressBar.f1061U2 = f11;
                break;
            case 1:
                View view = (View) obj;
                AbstractC6405j.m14278f(view, "view");
                view.setAlpha(f11);
                break;
            case 2:
                View view2 = (View) obj;
                AbstractC6405j.m14278f(view2, "view");
                view2.setAlpha(f11);
                break;
            case 3:
                View view3 = (View) obj;
                AbstractC6405j.m14278f(view3, "view");
                view3.setAlpha(f11);
                break;
            default:
                View view4 = (View) obj;
                AbstractC6405j.m14278f(view4, "view");
                view4.setAlpha(f11);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10604v2(AbstractC12005u0 abstractC12005u0) {
        super("FloatingLayoutAlphaAnim");
        this.f42352a = 4;
    }
}
