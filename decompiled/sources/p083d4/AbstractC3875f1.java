package p083d4;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: renamed from: d4.f1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3875f1 extends AbstractC3872e1 {
    public AbstractC3875f1(C3896m1 c3896m1, WindowInsets windowInsets) {
        super(c3896m1, windowInsets);
    }

    @Override // p083d4.C3890k1
    /* JADX INFO: renamed from: a */
    public C3896m1 mo11268a() {
        return C3896m1.m11308f(null, this.f20436c.consumeDisplayCutout());
    }

    @Override // p083d4.C3890k1
    /* JADX INFO: renamed from: e */
    public C3870e mo11269e() {
        DisplayCutout displayCutout = this.f20436c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new C3870e(displayCutout);
    }

    @Override // p083d4.C3890k1
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC3875f1)) {
            return false;
        }
        AbstractC3875f1 abstractC3875f1 = (AbstractC3875f1) obj;
        return Objects.equals(this.f20436c, abstractC3875f1.f20436c) && Objects.equals(null, null) && AbstractC3869d1.m11252q(this.f20438e, abstractC3875f1.f20438e);
    }

    @Override // p083d4.C3890k1
    public int hashCode() {
        return this.f20436c.hashCode();
    }
}
