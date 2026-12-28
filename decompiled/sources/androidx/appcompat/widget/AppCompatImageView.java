package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.appcompat.graphics.drawable.SeslRecoilDrawable;
import p036bq.C1194e;
import p491v.AbstractC10518e1;
import p491v.AbstractC10570o3;
import p491v.AbstractC10575p3;
import p491v.C10576q;
import p491v.C10621z;
import p522w9.AbstractC11227oc;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatImageView extends ImageView {
    private boolean isNeedToSkipRefreshDrawable;
    private final C10576q mBackgroundTintHelper;
    private boolean mHasLevel;
    private final C10621z mImageHelper;

    public AppCompatImageView(Context context) {
        this(context, null);
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C10576q c10576q = this.mBackgroundTintHelper;
        if (c10576q != null) {
            c10576q.m19859a();
        }
        C10621z c10621z = this.mImageHelper;
        if (c10621z != null) {
            c10621z.m19924a();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C10576q c10576q = this.mBackgroundTintHelper;
        if (c10576q != null) {
            return c10576q.m19860b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C10576q c10576q = this.mBackgroundTintHelper;
        if (c10576q != null) {
            return c10576q.m19861c();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        C1194e c1194e;
        C10621z c10621z = this.mImageHelper;
        if (c10621z == null || (c1194e = c10621z.f42426b) == null) {
            return null;
        }
        return (ColorStateList) c1194e.f5080c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        C1194e c1194e;
        C10621z c10621z = this.mImageHelper;
        if (c10621z == null || (c1194e = c10621z.f42426b) == null) {
            return null;
        }
        return (PorterDuff.Mode) c1194e.f5081d;
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return !(this.mImageHelper.f42425a.getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getBackground() instanceof SeslRecoilDrawable) {
            this.isNeedToSkipRefreshDrawable = true;
        }
    }

    @Override // android.view.View
    public void refreshDrawableState() {
        super.refreshDrawableState();
        if (!this.isNeedToSkipRefreshDrawable || getStateListAnimator() == null) {
            return;
        }
        getStateListAnimator().jumpToCurrentState();
        this.isNeedToSkipRefreshDrawable = false;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C10576q c10576q = this.mBackgroundTintHelper;
        if (c10576q != null) {
            c10576q.m19863e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i11) {
        super.setBackgroundResource(i11);
        C10576q c10576q = this.mBackgroundTintHelper;
        if (c10576q != null) {
            c10576q.m19864f(i11);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        C10621z c10621z = this.mImageHelper;
        if (c10621z != null) {
            c10621z.m19924a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        C10621z c10621z = this.mImageHelper;
        if (c10621z != null && drawable != null && !this.mHasLevel) {
            c10621z.f42427c = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        C10621z c10621z2 = this.mImageHelper;
        if (c10621z2 != null) {
            c10621z2.m19924a();
            if (this.mHasLevel) {
                return;
            }
            C10621z c10621z3 = this.mImageHelper;
            ImageView imageView = c10621z3.f42425a;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(c10621z3.f42427c);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i11) {
        super.setImageLevel(i11);
        this.mHasLevel = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i11) {
        C10621z c10621z = this.mImageHelper;
        if (c10621z != null) {
            ImageView imageView = c10621z.f42425a;
            if (i11 != 0) {
                Drawable drawableM20516a = AbstractC11227oc.m20516a(imageView.getContext(), i11);
                if (drawableM20516a != null) {
                    Rect rect = AbstractC10518e1.f42044a;
                }
                imageView.setImageDrawable(drawableM20516a);
            } else {
                imageView.setImageDrawable(null);
            }
            c10621z.m19924a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        C10621z c10621z = this.mImageHelper;
        if (c10621z != null) {
            c10621z.m19924a();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C10576q c10576q = this.mBackgroundTintHelper;
        if (c10576q != null) {
            c10576q.m19866h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C10576q c10576q = this.mBackgroundTintHelper;
        if (c10576q != null) {
            c10576q.m19867i(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        C10621z c10621z = this.mImageHelper;
        if (c10621z != null) {
            if (c10621z.f42426b == null) {
                c10621z.f42426b = new C1194e();
            }
            C1194e c1194e = c10621z.f42426b;
            c1194e.f5080c = colorStateList;
            c1194e.f5079b = true;
            c10621z.m19924a();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        C10621z c10621z = this.mImageHelper;
        if (c10621z != null) {
            if (c10621z.f42426b == null) {
                c10621z.f42426b = new C1194e();
            }
            C1194e c1194e = c10621z.f42426b;
            c1194e.f5081d = mode;
            c1194e.f5078a = true;
            c10621z.m19924a();
        }
    }

    public AppCompatImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatImageView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        AbstractC10575p3.m19858a(context);
        this.mHasLevel = false;
        AbstractC10570o3.m19855a(getContext(), this);
        C10576q c10576q = new C10576q(this);
        this.mBackgroundTintHelper = c10576q;
        c10576q.m19862d(attributeSet, i11);
        C10621z c10621z = new C10621z(this);
        this.mImageHelper = c10621z;
        c10621z.m19925b(attributeSet, i11);
    }
}
