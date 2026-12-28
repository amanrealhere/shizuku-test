package p491v;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageButton;
import android.widget.ImageView;
import androidx.appcompat.graphics.drawable.SeslRecoilDrawable;
import p036bq.C1194e;
import p522w9.AbstractC11227oc;

/* JADX INFO: renamed from: v.y */
/* JADX INFO: loaded from: classes.dex */
public class C10616y extends ImageButton {

    /* JADX INFO: renamed from: a */
    public final C10576q f42369a;

    /* JADX INFO: renamed from: b */
    public final C10621z f42370b;

    /* JADX INFO: renamed from: c */
    public boolean f42371c;

    /* JADX INFO: renamed from: d */
    public boolean f42372d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10616y(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        AbstractC10575p3.m19858a(context);
        this.f42371c = false;
        AbstractC10570o3.m19855a(getContext(), this);
        C10576q c10576q = new C10576q(this);
        this.f42369a = c10576q;
        c10576q.m19862d(attributeSet, i11);
        C10621z c10621z = new C10621z(this);
        this.f42370b = c10621z;
        c10621z.m19925b(attributeSet, i11);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C10576q c10576q = this.f42369a;
        if (c10576q != null) {
            c10576q.m19859a();
        }
        C10621z c10621z = this.f42370b;
        if (c10621z != null) {
            c10621z.m19924a();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C10576q c10576q = this.f42369a;
        if (c10576q != null) {
            return c10576q.m19860b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C10576q c10576q = this.f42369a;
        if (c10576q != null) {
            return c10576q.m19861c();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        C1194e c1194e;
        C10621z c10621z = this.f42370b;
        if (c10621z == null || (c1194e = c10621z.f42426b) == null) {
            return null;
        }
        return (ColorStateList) c1194e.f5080c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        C1194e c1194e;
        C10621z c10621z = this.f42370b;
        if (c10621z == null || (c1194e = c10621z.f42426b) == null) {
            return null;
        }
        return (PorterDuff.Mode) c1194e.f5081d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(this.f42370b.f42425a.getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getBackground() instanceof SeslRecoilDrawable) {
            this.f42372d = true;
        }
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
        super.refreshDrawableState();
        if (!this.f42372d || getStateListAnimator() == null) {
            return;
        }
        getStateListAnimator().jumpToCurrentState();
        this.f42372d = false;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C10576q c10576q = this.f42369a;
        if (c10576q != null) {
            c10576q.m19863e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i11) {
        super.setBackgroundResource(i11);
        C10576q c10576q = this.f42369a;
        if (c10576q != null) {
            c10576q.m19864f(i11);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        C10621z c10621z = this.f42370b;
        if (c10621z != null) {
            c10621z.m19924a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        C10621z c10621z = this.f42370b;
        if (c10621z != null && drawable != null && !this.f42371c) {
            c10621z.f42427c = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (c10621z != null) {
            c10621z.m19924a();
            if (this.f42371c) {
                return;
            }
            ImageView imageView = c10621z.f42425a;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(c10621z.f42427c);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i11) {
        super.setImageLevel(i11);
        this.f42371c = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i11) {
        C10621z c10621z = this.f42370b;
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

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        C10621z c10621z = this.f42370b;
        if (c10621z != null) {
            c10621z.m19924a();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C10576q c10576q = this.f42369a;
        if (c10576q != null) {
            c10576q.m19866h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C10576q c10576q = this.f42369a;
        if (c10576q != null) {
            c10576q.m19867i(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        C10621z c10621z = this.f42370b;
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
        C10621z c10621z = this.f42370b;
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
}
