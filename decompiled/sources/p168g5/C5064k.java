package p168g5;

import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.PlaybackState;
import android.os.Bundle;
import androidx.media3.session.legacy.MediaMetadataCompat;
import androidx.media3.session.legacy.MediaSessionCompat$QueueItem;
import androidx.media3.session.legacy.PlaybackStateCompat;
import java.lang.ref.WeakReference;
import java.util.List;
import p139f5.C4579f0;

/* JADX INFO: renamed from: g5.k */
/* JADX INFO: loaded from: classes.dex */
public final class C5064k extends MediaController.Callback {

    /* JADX INFO: renamed from: a */
    public final WeakReference f23800a;

    public C5064k(C4579f0 c4579f0) {
        this.f23800a = new WeakReference(c4579f0);
    }

    @Override // android.media.session.MediaController.Callback
    public final void onAudioInfoChanged(MediaController.PlaybackInfo playbackInfo) {
        C4579f0 c4579f0 = (C4579f0) this.f23800a.get();
        if (c4579f0 == null || playbackInfo == null) {
            return;
        }
        c4579f0.m12011a(new C5068o(playbackInfo.getPlaybackType(), new C5055b(new C5054a(playbackInfo.getAudioAttributes(), 0)), playbackInfo.getVolumeControl(), playbackInfo.getMaxVolume(), playbackInfo.getCurrentVolume()));
    }

    @Override // android.media.session.MediaController.Callback
    public final void onExtrasChanged(Bundle bundle) {
        AbstractC5070q.m12531a(bundle);
        C4579f0 c4579f0 = (C4579f0) this.f23800a.get();
        if (c4579f0 != null) {
            c4579f0.m12013c(bundle);
        }
    }

    @Override // android.media.session.MediaController.Callback
    public final void onMetadataChanged(MediaMetadata mediaMetadata) {
        C4579f0 c4579f0 = (C4579f0) this.f23800a.get();
        if (c4579f0 != null) {
            c4579f0.m12014d(MediaMetadataCompat.m1539a(mediaMetadata));
        }
    }

    @Override // android.media.session.MediaController.Callback
    public final void onPlaybackStateChanged(PlaybackState playbackState) {
        C4579f0 c4579f0 = (C4579f0) this.f23800a.get();
        if (c4579f0 == null || c4579f0.f22554c != null) {
            return;
        }
        c4579f0.m12015e(PlaybackStateCompat.m1543a(playbackState));
    }

    @Override // android.media.session.MediaController.Callback
    public final void onQueueChanged(List list) {
        C4579f0 c4579f0 = (C4579f0) this.f23800a.get();
        if (c4579f0 != null) {
            c4579f0.m12016f(MediaSessionCompat$QueueItem.m1541a(list));
        }
    }

    @Override // android.media.session.MediaController.Callback
    public final void onQueueTitleChanged(CharSequence charSequence) {
        C4579f0 c4579f0 = (C4579f0) this.f23800a.get();
        if (c4579f0 != null) {
            c4579f0.m12017g(charSequence);
        }
    }

    @Override // android.media.session.MediaController.Callback
    public final void onSessionDestroyed() {
        C4579f0 c4579f0 = (C4579f0) this.f23800a.get();
        if (c4579f0 != null) {
            c4579f0.f22556e.f22764o.m12056b();
        }
    }

    @Override // android.media.session.MediaController.Callback
    public final void onSessionEvent(String str, Bundle bundle) {
        AbstractC5070q.m12531a(bundle);
        C4579f0 c4579f0 = (C4579f0) this.f23800a.get();
        if (c4579f0 != null) {
            c4579f0.m12018h(str, bundle);
        }
    }
}
