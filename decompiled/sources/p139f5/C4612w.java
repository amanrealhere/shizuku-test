package p139f5;

import ac.AbstractC0223i;
import ac.C0222h;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import androidx.media3.session.legacy.C0578a;
import com.google.common.util.concurrent.C1748w;
import java.util.ArrayList;
import p028b5.C1010c0;
import p081d2.AbstractC3726b;
import p084d5.AbstractC3927a;

/* JADX INFO: renamed from: f5.w */
/* JADX INFO: loaded from: classes.dex */
public final class C4612w extends AbstractC3726b {

    /* JADX INFO: renamed from: d */
    public final C1748w f22725d;

    /* JADX INFO: renamed from: e */
    public final C4593m0 f22726e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C4614x f22727f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4612w(C4614x c4614x, C1748w c1748w, C4593m0 c4593m0) {
        super(2);
        this.f22727f = c4614x;
        this.f22725d = c1748w;
        this.f22726e = c4593m0;
    }

    @Override // p081d2.AbstractC3726b
    /* JADX INFO: renamed from: t */
    public final void mo11029t() {
        ArrayList parcelableArrayList;
        C4569b c4569bM11997a;
        C1748w c1748w = this.f22725d;
        C4614x c4614x = this.f22727f;
        C0578a c0578a = (C0578a) c4614x.f22763n.get(this.f22726e);
        if (c0578a == null) {
            c1748w.set(C4596o.m12045b(-1));
            return;
        }
        Bundle extras = c0578a.f2285a.f23793b.getExtras();
        if (extras != null && (parcelableArrayList = extras.getParcelableArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ROOT_LIST")) != null) {
            C0222h c0222h = null;
            for (int i11 = 0; i11 < parcelableArrayList.size(); i11++) {
                Bundle bundle = (Bundle) parcelableArrayList.get(i11);
                AbstractC0223i abstractC0223i = AbstractC4594n.f22585a;
                String string = bundle.getString("androidx.media.utils.extras.KEY_CUSTOM_BROWSER_ACTION_ID");
                if (string == null) {
                    c4569bM11997a = null;
                } else {
                    String str = C4569b.f22484j;
                    C4566a c4566a = new C4566a(0, 0);
                    c4566a.m11999c(new C4607t0(Bundle.EMPTY, string));
                    String string2 = bundle.getString("androidx.media.utils.extras.KEY_CUSTOM_BROWSER_ACTION_LABEL");
                    if (string2 != null) {
                        c4566a.f22467f = string2;
                    }
                    String string3 = bundle.getString("androidx.media.utils.extras.KEY_CUSTOM_BROWSER_ACTION_ICON_URI");
                    if (string3 != null) {
                        try {
                            c4566a.m11998b(Uri.parse(string3));
                        } catch (Throwable th2) {
                            String strConcat = "error parsing icon URI of legacy browser action ".concat(string);
                            synchronized (AbstractC3927a.f20516a) {
                                Log.e("LegacyConversions", AbstractC3927a.m11350a(strConcat, th2));
                            }
                        }
                    }
                    Bundle bundle2 = bundle.getBundle("androidx.media.utils.extras.KEY_CUSTOM_BROWSER_ACTION_EXTRAS");
                    if (bundle2 != null) {
                        c4566a.f22468g = new Bundle(bundle2);
                    }
                    c4569bM11997a = c4566a.m11997a();
                }
                if (c4569bM11997a != null) {
                    if (c0222h == null) {
                        c0222h = new C0222h(4);
                        c0222h.m545t(c4614x.f22765p.entrySet());
                    }
                    C4607t0 c4607t0 = c4569bM11997a.f22493a;
                    c4607t0.getClass();
                    c0222h.m544s(c4607t0.f22690b, c4569bM11997a);
                }
            }
            if (c0222h != null) {
                c4614x.f22765p = c0222h.m534e(false);
            }
        }
        C1010c0 c1010c0M12073h = C4614x.m12073h(c0578a);
        Context context = c4614x.f22750a;
        AbstractC0223i abstractC0223i2 = AbstractC4594n.f22585a;
        if (extras != null) {
            try {
                extras.setClassLoader(context.getClassLoader());
                int i12 = extras.getInt("androidx.media.MediaBrowserCompat.Extras.KEY_ROOT_CHILDREN_SUPPORTED_FLAGS", -1);
                if (i12 >= 0) {
                    extras.remove("androidx.media.MediaBrowserCompat.Extras.KEY_ROOT_CHILDREN_SUPPORTED_FLAGS");
                    boolean z9 = true;
                    if (i12 != 1) {
                        z9 = false;
                    }
                    extras.putBoolean("androidx.media3.session.LibraryParams.Extras.KEY_ROOT_CHILDREN_BROWSABLE_ONLY", z9);
                }
                Bundle bundle3 = Bundle.EMPTY;
                new C4593m0(extras, extras.getBoolean("android.service.media.extra.RECENT"), extras.getBoolean("android.service.media.extra.OFFLINE"), extras.getBoolean("android.service.media.extra.SUGGESTED"));
            } catch (Exception unused) {
                Bundle bundle4 = Bundle.EMPTY;
                new C4593m0(extras, false, false, false);
            }
        }
        C4596o.m12046c(c1010c0M12073h);
        SystemClock.elapsedRealtime();
        c1748w.set(new C4596o(0, c1010c0M12073h));
    }

    @Override // p081d2.AbstractC3726b
    /* JADX INFO: renamed from: u */
    public final void mo11030u() {
        this.f22725d.set(C4596o.m12045b(-3));
        this.f22727f.release();
    }

    @Override // p081d2.AbstractC3726b
    /* JADX INFO: renamed from: v */
    public final void mo11031v() {
        mo11030u();
    }
}
