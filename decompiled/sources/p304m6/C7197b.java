package p304m6;

import android.content.res.ColorStateList;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;
import na.C7517a;
import na.C7519c;

/* JADX INFO: renamed from: m6.b */
/* JADX INFO: loaded from: classes.dex */
public final class C7197b extends Animatable2.AnimationCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C7517a f30556a;

    public C7197b(C7517a c7517a) {
        this.f30556a = c7517a;
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationEnd(Drawable drawable) {
        ColorStateList colorStateList = this.f30556a.f31384b.f31399j2;
        if (colorStateList != null) {
            drawable.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationStart(Drawable drawable) {
        C7519c c7519c = this.f30556a.f31384b;
        ColorStateList colorStateList = c7519c.f31399j2;
        if (colorStateList != null) {
            drawable.setTint(colorStateList.getColorForState(c7519c.f31403n2, colorStateList.getDefaultColor()));
        }
    }
}
