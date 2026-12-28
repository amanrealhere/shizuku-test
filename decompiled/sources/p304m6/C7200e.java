package p304m6;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import p491v.C10549k2;
import p491v.C10619y2;

/* JADX INFO: renamed from: m6.e */
/* JADX INFO: loaded from: classes.dex */
public final class C7200e extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f30562a;

    /* JADX INFO: renamed from: b */
    public final Object f30563b;

    public /* synthetic */ C7200e(Drawable drawable, int i11) {
        this.f30562a = i11;
        this.f30563b = drawable;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public boolean canApplyTheme() {
        switch (this.f30562a) {
            case 0:
                return ((Drawable.ConstantState) this.f30563b).canApplyTheme();
            default:
                return super.canApplyTheme();
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        switch (this.f30562a) {
            case 0:
                return ((Drawable.ConstantState) this.f30563b).getChangingConfigurations();
            case 1:
                return 0;
            default:
                return 0;
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources) {
        switch (this.f30562a) {
            case 0:
                C7201f c7201f = new C7201f(null, 0);
                Drawable drawableNewDrawable = ((Drawable.ConstantState) this.f30563b).newDrawable(resources);
                c7201f.f30569a = drawableNewDrawable;
                drawableNewDrawable.setCallback(c7201f.f30568f);
                return c7201f;
            default:
                return super.newDrawable(resources);
        }
    }

    public C7200e(Drawable.ConstantState constantState) {
        this.f30562a = 0;
        this.f30563b = constantState;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources, Resources.Theme theme) {
        switch (this.f30562a) {
            case 0:
                C7201f c7201f = new C7201f(null, 0);
                Drawable drawableNewDrawable = ((Drawable.ConstantState) this.f30563b).newDrawable(resources, theme);
                c7201f.f30569a = drawableNewDrawable;
                drawableNewDrawable.setCallback(c7201f.f30568f);
                return c7201f;
            default:
                return super.newDrawable(resources, theme);
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        switch (this.f30562a) {
            case 0:
                C7201f c7201f = new C7201f(null, 0);
                Drawable drawableNewDrawable = ((Drawable.ConstantState) this.f30563b).newDrawable();
                c7201f.f30569a = drawableNewDrawable;
                drawableNewDrawable.setCallback(c7201f.f30568f);
                return c7201f;
            case 1:
                return (C10549k2) this.f30563b;
            default:
                return (C10619y2) this.f30563b;
        }
    }
}
