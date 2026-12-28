package p304m6;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.core.widget.C0333t;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p276l3.AbstractC6550b;
import p276l3.AbstractC6559k;
import p522w9.AbstractC11023dg;
import p600z.C12935e;

/* JADX INFO: renamed from: m6.f */
/* JADX INFO: loaded from: classes.dex */
public final class C7201f extends AbstractC7202g implements Animatable {

    /* JADX INFO: renamed from: c */
    public final Context f30565c;

    /* JADX INFO: renamed from: d */
    public C0333t f30566d = null;

    /* JADX INFO: renamed from: e */
    public ArrayList f30567e = null;

    /* JADX INFO: renamed from: f */
    public final C7198c f30568f = new C7198c(this);

    /* JADX INFO: renamed from: b */
    public final C7199d f30564b = new C7199d();

    public C7201f(Context context, int i11) {
        this.f30565c = context;
    }

    @Override // p304m6.AbstractC7202g, android.graphics.drawable.Drawable
    public final void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f30569a;
        if (drawable != null) {
            drawable.applyTheme(theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f30569a;
        if (drawable != null) {
            return drawable.canApplyTheme();
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable = this.f30569a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        C7199d c7199d = this.f30564b;
        c7199d.f30558a.draw(canvas);
        if (c7199d.f30559b.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f30569a;
        return drawable != null ? drawable.getAlpha() : this.f30564b.f30558a.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f30569a;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        int changingConfigurations = super.getChangingConfigurations();
        this.f30564b.getClass();
        return changingConfigurations;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f30569a;
        return drawable != null ? drawable.getColorFilter() : this.f30564b.f30558a.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f30569a != null) {
            return new C7200e(this.f30569a.getConstantState());
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f30569a;
        return drawable != null ? drawable.getIntrinsicHeight() : this.f30564b.f30558a.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f30569a;
        return drawable != null ? drawable.getIntrinsicWidth() : this.f30564b.f30558a.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f30569a;
        return drawable != null ? drawable.getOpacity() : this.f30564b.f30558a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        C7199d c7199d;
        Drawable drawable = this.f30569a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            c7199d = this.f30564b;
            if (eventType == 1 || (xmlPullParser.getDepth() < depth && eventType == 3)) {
                break;
            }
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    TypedArray typedArrayM14604g = AbstractC6550b.m14604g(resources, theme, attributeSet, AbstractC7196a.f30554e);
                    int resourceId = typedArrayM14604g.getResourceId(0, 0);
                    if (resourceId != 0) {
                        C7211p c7211p = new C7211p();
                        ThreadLocal threadLocal = AbstractC6559k.f28705a;
                        c7211p.f30569a = resources.getDrawable(resourceId, theme);
                        new C7210o(c7211p.f30569a.getConstantState());
                        c7211p.f30631f = false;
                        c7211p.setCallback(this.f30568f);
                        C7211p c7211p2 = c7199d.f30558a;
                        if (c7211p2 != null) {
                            c7211p2.setCallback(null);
                        }
                        c7199d.f30558a = c7211p;
                    }
                    typedArrayM14604g.recycle();
                } else if ("target".equals(name)) {
                    TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, AbstractC7196a.f30555f);
                    String string = typedArrayObtainAttributes.getString(0);
                    int resourceId2 = typedArrayObtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f30565c;
                        if (context == null) {
                            typedArrayObtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                        Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, resourceId2);
                        animatorLoadAnimator.setTarget(c7199d.f30558a.f30627b.f30612b.f30610o.get(string));
                        if (c7199d.f30560c == null) {
                            c7199d.f30560c = new ArrayList();
                            c7199d.f30561d = new C12935e(0);
                        }
                        c7199d.f30560c.add(animatorLoadAnimator);
                        c7199d.f30561d.put(animatorLoadAnimator, string);
                    }
                    typedArrayObtainAttributes.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        if (c7199d.f30559b == null) {
            c7199d.f30559b = new AnimatorSet();
        }
        c7199d.f30559b.playTogether(c7199d.f30560c);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f30569a;
        return drawable != null ? drawable.isAutoMirrored() : this.f30564b.f30558a.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        Drawable drawable = this.f30569a;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.f30564b.f30559b.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.f30569a;
        return drawable != null ? drawable.isStateful() : this.f30564b.f30558a.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f30569a;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f30569a;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f30564b.f30558a.setBounds(rect);
        }
    }

    @Override // p304m6.AbstractC7202g, android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i11) {
        Drawable drawable = this.f30569a;
        return drawable != null ? drawable.setLevel(i11) : this.f30564b.f30558a.setLevel(i11);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f30569a;
        return drawable != null ? drawable.setState(iArr) : this.f30564b.f30558a.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i11) {
        Drawable drawable = this.f30569a;
        if (drawable != null) {
            drawable.setAlpha(i11);
        } else {
            this.f30564b.f30558a.setAlpha(i11);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z9) {
        Drawable drawable = this.f30569a;
        if (drawable != null) {
            drawable.setAutoMirrored(z9);
        } else {
            this.f30564b.f30558a.setAutoMirrored(z9);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f30569a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f30564b.f30558a.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i11) {
        Drawable drawable = this.f30569a;
        if (drawable != null) {
            AbstractC11023dg.m20364a(drawable, i11);
        } else {
            this.f30564b.f30558a.setTint(i11);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f30569a;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
        } else {
            this.f30564b.f30558a.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f30569a;
        if (drawable != null) {
            drawable.setTintMode(mode);
        } else {
            this.f30564b.f30558a.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z9, boolean z11) {
        Drawable drawable = this.f30569a;
        if (drawable != null) {
            return drawable.setVisible(z9, z11);
        }
        this.f30564b.f30558a.setVisible(z9, z11);
        return super.setVisible(z9, z11);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Drawable drawable = this.f30569a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
            return;
        }
        C7199d c7199d = this.f30564b;
        if (c7199d.f30559b.isStarted()) {
            return;
        }
        c7199d.f30559b.start();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        Drawable drawable = this.f30569a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f30564b.f30559b.end();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        inflate(resources, xmlPullParser, attributeSet, null);
    }
}
