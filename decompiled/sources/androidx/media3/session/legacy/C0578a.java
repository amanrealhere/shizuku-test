package androidx.media3.session.legacy;

import ac.AbstractC0220f;
import ac.AbstractC0223i;
import ac.C0216b;
import ac.C0218d;
import ac.C0231q;
import android.content.ComponentName;
import android.content.Context;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import co.AbstractC1708a;
import com.google.common.util.concurrent.C1748w;
import java.util.ArrayList;
import java.util.Arrays;
import p022b.C0956c;
import p028b5.C1010c0;
import p081d2.AbstractC3726b;
import p139f5.AbstractC4594n;
import p139f5.C4596o;
import p168g5.AbstractC5070q;
import p168g5.C5063j;
import p168g5.HandlerC5060g;
import p168g5.RunnableC5062i;
import p522w9.AbstractC11363w0;
import tm.C9809a;

/* JADX INFO: renamed from: androidx.media3.session.legacy.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0578a {

    /* JADX INFO: renamed from: b */
    public static final boolean f2284b = Log.isLoggable("MediaBrowserCompat", 3);

    /* JADX INFO: renamed from: a */
    public final C5063j f2285a;

    public C0578a(Context context, ComponentName componentName, AbstractC3726b abstractC3726b, Bundle bundle) {
        this.f2285a = new C5063j(context, componentName, abstractC3726b, bundle);
    }

    /* JADX INFO: renamed from: a */
    public final void m1547a() {
        Messenger messenger;
        C5063j c5063j = this.f2285a;
        C9809a c9809a = c5063j.f23797f;
        if (c9809a != null && (messenger = c5063j.f23798g) != null) {
            try {
                c9809a.m19036C(7, null, messenger);
            } catch (RemoteException unused) {
                Log.i("MediaBrowserCompat", "Remote error unregistering client messenger.");
            }
        }
        c5063j.f23793b.disconnect();
    }

    /* JADX INFO: renamed from: b */
    public final void m1548b(final String str, final Bundle bundle, final C9809a c9809a) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("query cannot be empty");
        }
        C5063j c5063j = this.f2285a;
        final HandlerC5060g handlerC5060g = c5063j.f23795d;
        if (!c5063j.f23793b.isConnected()) {
            throw new IllegalStateException("search() called while not connected");
        }
        C9809a c9809a2 = c5063j.f23797f;
        if (c9809a2 == null) {
            Log.i("MediaBrowserCompat", "The connected service doesn't support search.");
            handlerC5060g.post(new RunnableC5062i(c9809a, str, bundle, 0));
            return;
        }
        C0956c c0956c = new C0956c(str, bundle, c9809a, handlerC5060g) { // from class: androidx.media3.session.legacy.MediaBrowserCompat$SearchResultReceiver

            /* JADX INFO: renamed from: c */
            public final C9809a f2243c;

            {
                super(handlerC5060g);
                this.f2243c = c9809a;
            }

            @Override // p022b.C0956c
            /* JADX INFO: renamed from: a */
            public final void mo595a(int i11, Bundle bundle2) {
                C1748w c1748w = (C1748w) this.f2243c.f40245b;
                if (bundle2 != null) {
                    AbstractC5070q.m12531a(bundle2);
                    try {
                        bundle2.isEmpty();
                    } catch (BadParcelableException unused) {
                        Log.e("MediaSessionCompat", "Could not unparcel the data.");
                        bundle2 = null;
                    }
                }
                if (i11 != 0 || bundle2 == null || !bundle2.containsKey("search_results")) {
                    c1748w.set(C4596o.m12045b(-1));
                    return;
                }
                Parcelable[] parcelableArray = bundle2.getParcelableArray("search_results");
                if (parcelableArray == null) {
                    c1748w.set(C4596o.m12045b(-1));
                    return;
                }
                ArrayList arrayList = new ArrayList(parcelableArray.length);
                for (Parcelable parcelable : parcelableArray) {
                    arrayList.add((MediaBrowserCompat$MediaItem) AbstractC11363w0.m20609a(parcelable, MediaBrowserCompat$MediaItem.CREATOR));
                }
                AbstractC0223i abstractC0223i = AbstractC4594n.f22585a;
                AbstractC1708a.m3538b(4, "initialCapacity");
                Object[] objArrCopyOf = new Object[4];
                int i12 = 0;
                int i13 = 0;
                while (i12 < arrayList.size()) {
                    MediaBrowserCompat$MediaItem mediaBrowserCompat$MediaItem = (MediaBrowserCompat$MediaItem) arrayList.get(i12);
                    MediaDescriptionCompat mediaDescriptionCompat = mediaBrowserCompat$MediaItem.f2242b;
                    int i14 = mediaBrowserCompat$MediaItem.f2241a;
                    C1010c0 c1010c0M12036f = AbstractC4594n.m12036f(mediaDescriptionCompat, (i14 & 1) != 0, (i14 & 2) != 0);
                    int i15 = i13 + 1;
                    int iM512d = C0218d.m512d(objArrCopyOf.length, i15);
                    if (iM512d > objArrCopyOf.length) {
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, iM512d);
                    }
                    objArrCopyOf[i13] = c1010c0M12036f;
                    i12++;
                    i13 = i15;
                }
                C0231q c0231qM520q = AbstractC0220f.m520q(i13, objArrCopyOf);
                String str2 = C4596o.f22591c;
                C0216b c0216bListIterator = c0231qM520q.listIterator(0);
                while (c0216bListIterator.hasNext()) {
                    C4596o.m12046c((C1010c0) c0216bListIterator.next());
                }
                SystemClock.elapsedRealtime();
                c1748w.set(new C4596o(0, AbstractC0220f.m522s(c0231qM520q)));
            }
        };
        try {
            Messenger messenger = c5063j.f23798g;
            messenger.getClass();
            Bundle bundle2 = new Bundle();
            bundle2.putString("data_search_query", str);
            bundle2.putBundle("data_search_extras", bundle);
            bundle2.putParcelable("data_result_receiver", c0956c);
            c9809a2.m19036C(8, bundle2, messenger);
        } catch (RemoteException e2) {
            Log.i("MediaBrowserCompat", "Remote error searching items with query: " + str, e2);
            handlerC5060g.post(new RunnableC5062i(c9809a, str, bundle, 1));
        }
    }
}
