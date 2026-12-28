package p139f5;

import android.media.session.MediaSession;
import androidx.media3.session.legacy.C0578a;
import androidx.media3.session.legacy.MediaSessionCompat$Token;
import p008a7.RunnableC0129f;
import p081d2.AbstractC3726b;
import p084d5.AbstractC3927a;
import p168g5.C5063j;

/* JADX INFO: renamed from: f5.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4577e0 extends AbstractC3726b {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C4614x f22551d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4577e0(C4614x c4614x) {
        super(2);
        this.f22551d = c4614x;
    }

    @Override // p081d2.AbstractC3726b
    /* JADX INFO: renamed from: t */
    public final void mo11029t() {
        C4614x c4614x = this.f22551d;
        C0578a c0578a = c4614x.f22757h;
        if (c0578a != null) {
            C5063j c5063j = c0578a.f2285a;
            if (c5063j.f23799h == null) {
                MediaSession.Token sessionToken = c5063j.f23793b.getSessionToken();
                AbstractC3927a.m11354e(sessionToken != null);
                if (sessionToken == null) {
                    throw new IllegalArgumentException("token is not a valid MediaSession.Token object");
                }
                c5063j.f23799h = new MediaSessionCompat$Token(sessionToken, null);
            }
            MediaSessionCompat$Token mediaSessionCompat$Token = c5063j.f23799h;
            C4604s c4604s = c4614x.f22764o;
            c4604s.m12057c(new RunnableC0129f(14, c4614x, mediaSessionCompat$Token));
            c4604s.f22676d.post(new RunnableC4575d0(c4614x, 0));
        }
    }

    @Override // p081d2.AbstractC3726b
    /* JADX INFO: renamed from: u */
    public final void mo11030u() {
        this.f22551d.f22764o.m12056b();
    }

    @Override // p081d2.AbstractC3726b
    /* JADX INFO: renamed from: v */
    public final void mo11031v() {
        this.f22551d.f22764o.m12056b();
    }
}
