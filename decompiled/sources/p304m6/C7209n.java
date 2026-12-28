package p304m6;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: m6.n */
/* JADX INFO: loaded from: classes.dex */
public final class C7209n extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a */
    public int f30611a;

    /* JADX INFO: renamed from: b */
    public C7208m f30612b;

    /* JADX INFO: renamed from: c */
    public ColorStateList f30613c;

    /* JADX INFO: renamed from: d */
    public PorterDuff.Mode f30614d;

    /* JADX INFO: renamed from: e */
    public boolean f30615e;

    /* JADX INFO: renamed from: f */
    public Bitmap f30616f;

    /* JADX INFO: renamed from: g */
    public ColorStateList f30617g;

    /* JADX INFO: renamed from: h */
    public PorterDuff.Mode f30618h;

    /* JADX INFO: renamed from: i */
    public int f30619i;

    /* JADX INFO: renamed from: j */
    public boolean f30620j;

    /* JADX INFO: renamed from: k */
    public boolean f30621k;

    /* JADX INFO: renamed from: l */
    public Paint f30622l;

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return this.f30611a;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return new C7211p(this);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        return new C7211p(this);
    }
}
