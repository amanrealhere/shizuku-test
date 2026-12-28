package p304m6;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;

/* JADX INFO: renamed from: m6.o */
/* JADX INFO: loaded from: classes.dex */
public final class C7210o extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a */
    public final Drawable.ConstantState f30623a;

    public C7210o(Drawable.ConstantState constantState) {
        this.f30623a = constantState;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        return this.f30623a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return this.f30623a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        C7211p c7211p = new C7211p();
        c7211p.f30569a = (VectorDrawable) this.f30623a.newDrawable();
        return c7211p;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        C7211p c7211p = new C7211p();
        c7211p.f30569a = (VectorDrawable) this.f30623a.newDrawable(resources);
        return c7211p;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        C7211p c7211p = new C7211p();
        c7211p.f30569a = (VectorDrawable) this.f30623a.newDrawable(resources, theme);
        return c7211p;
    }
}
