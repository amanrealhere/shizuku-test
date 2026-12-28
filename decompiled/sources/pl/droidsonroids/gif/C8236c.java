package pl.droidsonroids.gif;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.system.Os;
import android.widget.MediaController;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.FileDescriptor;
import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p004a3.AbstractC0073a;
import p228j.HandlerC5938g;

/* JADX INFO: renamed from: pl.droidsonroids.gif.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C8236c extends Drawable implements Animatable, MediaController.MediaPlayerControl {

    /* JADX INFO: renamed from: H */
    public final ConcurrentLinkedQueue f34754H;

    /* JADX INFO: renamed from: L */
    public ColorStateList f34755L;

    /* JADX INFO: renamed from: M */
    public PorterDuffColorFilter f34756M;

    /* JADX INFO: renamed from: Q */
    public PorterDuff.Mode f34757Q;

    /* JADX INFO: renamed from: V1 */
    public final Rect f34758V1;

    /* JADX INFO: renamed from: X */
    public final boolean f34759X;

    /* JADX INFO: renamed from: Y */
    public final HandlerC5938g f34760Y;

    /* JADX INFO: renamed from: Z */
    public final C8240g f34761Z;

    /* JADX INFO: renamed from: a */
    public final ScheduledThreadPoolExecutor f34762a;

    /* JADX INFO: renamed from: b */
    public volatile boolean f34763b;

    /* JADX INFO: renamed from: c */
    public long f34764c;

    /* JADX INFO: renamed from: d */
    public final Rect f34765d;

    /* JADX INFO: renamed from: e */
    public final Paint f34766e;

    /* JADX INFO: renamed from: f */
    public final Bitmap f34767f;

    /* JADX INFO: renamed from: h2 */
    public ScheduledFuture f34768h2;

    /* JADX INFO: renamed from: i2 */
    public final int f34769i2;

    /* JADX INFO: renamed from: j2 */
    public final int f34770j2;

    /* JADX INFO: renamed from: s */
    public final GifInfoHandle f34771s;

    public C8236c(FileDescriptor fileDescriptor) throws GifIOException {
        GifInfoHandle gifInfoHandle = new GifInfoHandle();
        try {
            try {
                int iCreateTempNativeFileDescriptor = GifInfoHandle.createTempNativeFileDescriptor();
                Os.dup2(fileDescriptor, iCreateTempNativeFileDescriptor);
                Os.close(fileDescriptor);
                gifInfoHandle.f34750a = GifInfoHandle.openNativeFileDescriptor(iCreateTempNativeFileDescriptor, 0L);
                this.f34763b = true;
                this.f34764c = Long.MIN_VALUE;
                this.f34765d = new Rect();
                this.f34766e = new Paint(6);
                this.f34754H = new ConcurrentLinkedQueue();
                C8240g c8240g = new C8240g(this);
                this.f34761Z = c8240g;
                this.f34759X = true;
                int i11 = C8239f.f34773a;
                this.f34762a = AbstractC8238e.f34772a;
                this.f34771s = gifInfoHandle;
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(gifInfoHandle.m17336j(), gifInfoHandle.m17332f(), Bitmap.Config.ARGB_8888);
                this.f34767f = bitmapCreateBitmap;
                bitmapCreateBitmap.setHasAlpha(true ^ gifInfoHandle.m17337k());
                this.f34758V1 = new Rect(0, 0, gifInfoHandle.m17336j(), gifInfoHandle.m17332f());
                this.f34760Y = new HandlerC5938g(this);
                c8240g.mo17345a();
                this.f34769i2 = gifInfoHandle.m17336j();
                this.f34770j2 = gifInfoHandle.m17332f();
            } catch (Throwable th2) {
                Os.close(fileDescriptor);
                throw th2;
            }
        } catch (Exception e2) {
            throw new GifIOException(EnumC8237d.OPEN_FAILED.errorCode, e2.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m17346a(int i11) {
        return this.f34771s.m17331e(i11);
    }

    /* JADX INFO: renamed from: b */
    public final int m17347b() {
        return this.f34771s.m17335i();
    }

    /* JADX INFO: renamed from: c */
    public final void m17348c() {
        this.f34763b = false;
        this.f34760Y.removeMessages(-1);
        this.f34771s.m17338l();
        this.f34767f.recycle();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final boolean canPause() {
        return true;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final boolean canSeekBackward() {
        return this.f34771s.m17335i() > 1;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final boolean canSeekForward() {
        return this.f34771s.m17335i() > 1;
    }

    /* JADX INFO: renamed from: d */
    public final Bitmap m17349d(int i11) {
        Bitmap bitmapCopy;
        if (i11 < 0) {
            throw new IndexOutOfBoundsException("Frame index is not positive");
        }
        synchronized (this.f34771s) {
            this.f34771s.m17343q(i11, this.f34767f);
            Bitmap bitmap = this.f34767f;
            bitmapCopy = bitmap.copy(bitmap.getConfig(), bitmap.isMutable());
            bitmapCopy.setHasAlpha(bitmap.hasAlpha());
        }
        this.f34760Y.sendEmptyMessageAtTime(-1, 0L);
        return bitmapCopy;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z9;
        PorterDuffColorFilter porterDuffColorFilter = this.f34756M;
        Paint paint = this.f34766e;
        if (porterDuffColorFilter == null || paint.getColorFilter() != null) {
            z9 = false;
        } else {
            paint.setColorFilter(this.f34756M);
            z9 = true;
        }
        canvas.drawBitmap(this.f34767f, this.f34758V1, this.f34765d, paint);
        if (z9) {
            paint.setColorFilter(null);
        }
    }

    /* JADX INFO: renamed from: e */
    public final PorterDuffColorFilter m17350e(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f34766e.getAlpha();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final int getAudioSessionId() {
        return 0;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final int getBufferPercentage() {
        return 100;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.f34766e.getColorFilter();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final int getCurrentPosition() {
        return this.f34771s.m17329c();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final int getDuration() {
        return this.f34771s.m17330d();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f34770j2;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f34769i2;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return (!this.f34771s.m17337k() || this.f34766e.getAlpha() < 255) ? -2 : -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        super.invalidateSelf();
        if (this.f34759X && this.f34763b) {
            long j11 = this.f34764c;
            if (j11 != Long.MIN_VALUE) {
                long jMax = Math.max(0L, j11 - SystemClock.uptimeMillis());
                this.f34764c = Long.MIN_VALUE;
                this.f34762a.remove(this.f34761Z);
                this.f34768h2 = this.f34762a.schedule(this.f34761Z, jMax, TimeUnit.MILLISECONDS);
            }
        }
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final boolean isPlaying() {
        return this.f34763b;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f34763b;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.f34755L;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.f34765d.set(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f34755L;
        if (colorStateList == null || (mode = this.f34757Q) == null) {
            return false;
        }
        this.f34756M = m17350e(colorStateList, mode);
        return true;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final void pause() {
        stop();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public final void seekTo(int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("Position is not positive");
        }
        this.f34762a.execute(new C8235b(this, this, i11));
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i11) {
        this.f34766e.setAlpha(i11);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f34766e.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setDither(boolean z9) {
        this.f34766e.setDither(z9);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setFilterBitmap(boolean z9) {
        this.f34766e.setFilterBitmap(z9);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        this.f34755L = colorStateList;
        this.f34756M = m17350e(colorStateList, this.f34757Q);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        this.f34757Q = mode;
        this.f34756M = m17350e(this.f34755L, mode);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z9, boolean z11) {
        boolean visible = super.setVisible(z9, z11);
        if (!this.f34759X) {
            if (z9) {
                if (z11) {
                    this.f34762a.execute(new C8234a(this, this));
                }
                if (visible) {
                    start();
                    return visible;
                }
            } else if (visible) {
                stop();
            }
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable, android.widget.MediaController.MediaPlayerControl
    public final void start() {
        synchronized (this) {
            try {
                if (this.f34763b) {
                    return;
                }
                this.f34763b = true;
                long jM17341o = this.f34771s.m17341o();
                if (this.f34759X) {
                    this.f34764c = 0L;
                    this.f34760Y.sendEmptyMessageAtTime(-1, 0L);
                    return;
                }
                ScheduledFuture scheduledFuture = this.f34768h2;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                this.f34760Y.removeMessages(-1);
                this.f34768h2 = this.f34762a.schedule(this.f34761Z, Math.max(jM17341o, 0L), TimeUnit.MILLISECONDS);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        synchronized (this) {
            try {
                if (this.f34763b) {
                    this.f34763b = false;
                    ScheduledFuture scheduledFuture = this.f34768h2;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    this.f34760Y.removeMessages(-1);
                    this.f34771s.m17342p();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final String toString() {
        Locale locale = Locale.ENGLISH;
        GifInfoHandle gifInfoHandle = this.f34771s;
        return AbstractC0073a.m156h(gifInfoHandle.m17335i(), gifInfoHandle.m17334h(), ", error: ", AbstractC2834b.m8502s("GIF: size: ", "x", ", frames: ", gifInfoHandle.m17336j(), gifInfoHandle.m17332f()));
    }
}
