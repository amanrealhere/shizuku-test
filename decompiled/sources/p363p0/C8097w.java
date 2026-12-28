package p363p0;

import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;
import p299m1.C7064p;

/* JADX INFO: renamed from: p0.w */
/* JADX INFO: loaded from: classes.dex */
public final class C8097w extends RippleDrawable {

    /* JADX INFO: renamed from: a */
    public final boolean f34222a;

    /* JADX INFO: renamed from: b */
    public C7064p f34223b;

    /* JADX INFO: renamed from: c */
    public Integer f34224c;

    /* JADX INFO: renamed from: d */
    public boolean f34225d;

    public C8097w(boolean z9) {
        super(ColorStateList.valueOf(-16777216), null, z9 ? new ColorDrawable(-1) : null);
        this.f34222a = z9;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.Drawable
    public final Rect getDirtyBounds() {
        if (!this.f34222a) {
            this.f34225d = true;
        }
        Rect dirtyBounds = super.getDirtyBounds();
        this.f34225d = false;
        return dirtyBounds;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final boolean isProjected() {
        return this.f34225d;
    }
}
