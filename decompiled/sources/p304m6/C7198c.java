package p304m6;

import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: m6.c */
/* JADX INFO: loaded from: classes.dex */
public final class C7198c implements Drawable.Callback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C7201f f30557a;

    public C7198c(C7201f c7201f) {
        this.f30557a = c7201f;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        this.f30557a.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j11) {
        this.f30557a.scheduleSelf(runnable, j11);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        this.f30557a.unscheduleSelf(runnable);
    }
}
