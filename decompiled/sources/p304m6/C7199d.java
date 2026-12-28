package p304m6;

import android.animation.AnimatorSet;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import p600z.C12935e;

/* JADX INFO: renamed from: m6.d */
/* JADX INFO: loaded from: classes.dex */
public final class C7199d extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a */
    public C7211p f30558a;

    /* JADX INFO: renamed from: b */
    public AnimatorSet f30559b;

    /* JADX INFO: renamed from: c */
    public ArrayList f30560c;

    /* JADX INFO: renamed from: d */
    public C12935e f30561d;

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        throw new IllegalStateException("No constant state support for SDK < 24.");
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        throw new IllegalStateException("No constant state support for SDK < 24.");
    }
}
