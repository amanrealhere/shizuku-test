package p168g5;

import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.util.Log;
import androidx.media3.session.legacy.C0578a;
import androidx.media3.session.legacy.MediaBrowserCompat$MediaItem;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import p522w9.AbstractC11363w0;

/* JADX INFO: renamed from: g5.g */
/* JADX INFO: loaded from: classes.dex */
public final class HandlerC5060g extends Handler {

    /* JADX INFO: renamed from: a */
    public final WeakReference f23787a;

    /* JADX INFO: renamed from: b */
    public WeakReference f23788b;

    public HandlerC5060g(C5063j c5063j) {
        this.f23787a = new WeakReference(c5063j);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        WeakReference weakReference = this.f23788b;
        if (weakReference == null) {
            return;
        }
        Messenger messenger = (Messenger) weakReference.get();
        C5063j c5063j = (C5063j) this.f23787a.get();
        if (messenger == null || c5063j == null) {
            return;
        }
        Bundle data = message.getData();
        AbstractC5070q.m12531a(data);
        try {
            int i11 = message.what;
            if (i11 == 1) {
                AbstractC5070q.m12531a(data.getBundle("data_root_hints"));
                data.getString("data_media_item_id");
                return;
            }
            if (i11 != 2) {
                if (i11 != 3) {
                    Log.w("MediaBrowserCompat", "Unhandled message: " + message + "\n  Client version: 1\n  Service version: " + message.arg1);
                    return;
                }
                AbstractC5070q.m12531a(data.getBundle("data_options"));
                AbstractC5070q.m12531a(data.getBundle("data_notify_children_changed_options"));
                String string = data.getString("data_media_item_id");
                ArrayList parcelableArrayList = data.getParcelableArrayList("data_media_item_list");
                Parcelable.Creator<MediaBrowserCompat$MediaItem> creator = MediaBrowserCompat$MediaItem.CREATOR;
                if (parcelableArrayList != null) {
                    ArrayList arrayList = new ArrayList();
                    for (int i12 = 0; i12 < parcelableArrayList.size(); i12++) {
                        arrayList.add(AbstractC11363w0.m20609a((Parcelable) parcelableArrayList.get(i12), creator));
                    }
                }
                if (c5063j.f23798g != messenger) {
                    return;
                }
                if (string != null && c5063j.f23796e.get(string) != null) {
                    throw new ClassCastException();
                }
                if (C0578a.f2284b) {
                    Log.d("MediaBrowserCompat", "onLoadChildren for id that isn't subscribed id=" + string);
                }
            }
        } catch (BadParcelableException unused) {
            Log.e("MediaBrowserCompat", "Could not unparcel the data.");
        }
    }
}
