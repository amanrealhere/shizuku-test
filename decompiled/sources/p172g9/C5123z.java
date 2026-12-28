package p172g9;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import java.util.Arrays;

/* JADX INFO: renamed from: g9.z */
/* JADX INFO: loaded from: classes.dex */
public final class C5123z {

    /* JADX INFO: renamed from: d */
    public static final Uri f24050d = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").build();

    /* JADX INFO: renamed from: a */
    public final String f24051a;

    /* JADX INFO: renamed from: b */
    public final String f24052b;

    /* JADX INFO: renamed from: c */
    public final boolean f24053c;

    public C5123z(String str, boolean z9) {
        AbstractC5116s.m12593c(str);
        this.f24051a = str;
        AbstractC5116s.m12593c("com.google.android.gms");
        this.f24052b = "com.google.android.gms";
        this.f24053c = z9;
    }

    /* JADX INFO: renamed from: a */
    public final Intent m12599a(Context context) {
        Bundle bundleCall;
        Intent intent = null;
        String str = this.f24051a;
        if (str == null) {
            return new Intent().setComponent(null);
        }
        if (this.f24053c) {
            Bundle bundle = new Bundle();
            bundle.putString("serviceActionBundleKey", str);
            try {
                bundleCall = context.getContentResolver().call(f24050d, "serviceIntentCall", (String) null, bundle);
            } catch (IllegalArgumentException e2) {
                Log.w("ConnectionStatusConfig", "Dynamic intent resolution failed: ".concat(e2.toString()));
                bundleCall = null;
            }
            intent = bundleCall != null ? (Intent) bundleCall.getParcelable("serviceResponseIntentKey") : null;
            if (intent == null) {
                Log.w("ConnectionStatusConfig", "Dynamic lookup for intent failed for action: ".concat(String.valueOf(str)));
            }
        }
        return intent == null ? new Intent(str).setPackage(this.f24052b) : intent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5123z)) {
            return false;
        }
        C5123z c5123z = (C5123z) obj;
        return AbstractC5116s.m12598h(this.f24051a, c5123z.f24051a) && AbstractC5116s.m12598h(this.f24052b, c5123z.f24052b) && AbstractC5116s.m12598h(null, null) && this.f24053c == c5123z.f24053c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f24051a, this.f24052b, null, 4225, Boolean.valueOf(this.f24053c)});
    }

    public final String toString() {
        String str = this.f24051a;
        if (str != null) {
            return str;
        }
        AbstractC5116s.m12595e(null);
        throw null;
    }
}
