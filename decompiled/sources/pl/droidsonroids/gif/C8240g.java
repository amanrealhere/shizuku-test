package pl.droidsonroids.gif;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;
import p228j.HandlerC5938g;

/* JADX INFO: renamed from: pl.droidsonroids.gif.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C8240g extends AbstractRunnableC8241h {
    @Override // pl.droidsonroids.gif.AbstractRunnableC8241h
    /* JADX INFO: renamed from: a */
    public final void mo17345a() {
        C8236c c8236c = this.f34774a;
        long jM17339m = c8236c.f34771s.m17339m(c8236c.f34767f);
        if (jM17339m >= 0) {
            this.f34774a.f34764c = SystemClock.uptimeMillis() + jM17339m;
            if (this.f34774a.isVisible() && this.f34774a.f34763b) {
                C8236c c8236c2 = this.f34774a;
                if (!c8236c2.f34759X) {
                    c8236c2.f34762a.remove(this);
                    C8236c c8236c3 = this.f34774a;
                    c8236c3.f34768h2 = c8236c3.f34762a.schedule(this, jM17339m, TimeUnit.MILLISECONDS);
                }
            }
            if (!this.f34774a.f34754H.isEmpty() && this.f34774a.f34771s.m17327a() == this.f34774a.f34771s.m17335i() - 1) {
                C8236c c8236c4 = this.f34774a;
                HandlerC5938g handlerC5938g = c8236c4.f34760Y;
                GifInfoHandle gifInfoHandle = c8236c4.f34771s;
                int iM17328b = gifInfoHandle.m17328b();
                if (iM17328b != 0 && iM17328b >= gifInfoHandle.m17333g()) {
                    iM17328b--;
                }
                handlerC5938g.sendEmptyMessageAtTime(iM17328b, this.f34774a.f34764c);
            }
        } else {
            C8236c c8236c5 = this.f34774a;
            c8236c5.f34764c = Long.MIN_VALUE;
            c8236c5.f34763b = false;
        }
        if (!this.f34774a.isVisible() || this.f34774a.f34760Y.hasMessages(-1)) {
            return;
        }
        this.f34774a.f34760Y.sendEmptyMessageAtTime(-1, 0L);
    }
}
