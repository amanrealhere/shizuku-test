package p118eb;

import android.R;
import android.content.res.ColorStateList;
import p491v.C10511d0;
import p545x9.AbstractC11845q;

/* JADX INFO: renamed from: eb.a */
/* JADX INFO: loaded from: classes.dex */
public final class C4221a extends C10511d0 {

    /* JADX INFO: renamed from: s */
    public static final int[][] f21344s = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: e */
    public ColorStateList f21345e;

    /* JADX INFO: renamed from: f */
    public boolean f21346f;

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f21345e == null) {
            int iM21166a = AbstractC11845q.m21166a(this, com.samsung.android.app.smartcapture.R.attr.colorControlActivated);
            int iM21166a2 = AbstractC11845q.m21166a(this, com.samsung.android.app.smartcapture.R.attr.colorOnSurface);
            int iM21166a3 = AbstractC11845q.m21166a(this, com.samsung.android.app.smartcapture.R.attr.colorSurface);
            this.f21345e = new ColorStateList(f21344s, new int[]{AbstractC11845q.m21168c(1.0f, iM21166a3, iM21166a), AbstractC11845q.m21168c(0.54f, iM21166a3, iM21166a2), AbstractC11845q.m21168c(0.38f, iM21166a3, iM21166a2), AbstractC11845q.m21168c(0.38f, iM21166a3, iM21166a2)});
        }
        return this.f21345e;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f21346f && getButtonTintList() == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z9) {
        this.f21346f = z9;
        if (z9) {
            setButtonTintList(getMaterialThemeColorsTintList());
        } else {
            setButtonTintList(null);
        }
    }
}
