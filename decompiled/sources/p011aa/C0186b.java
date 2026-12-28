package p011aa;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import ba.C1085a;
import p004a3.AbstractC0073a;
import p116e9.InterfaceC4211c;
import p116e9.InterfaceC4215g;
import p116e9.InterfaceC4216h;
import p143f9.C4682o;
import p172g9.C5108k;
import p215i9.C5666c;
import p259k9.C6338k;
import p504vm.C10762a;

/* JADX INFO: renamed from: aa.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0186b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f558a;

    /* JADX INFO: renamed from: a */
    public InterfaceC4211c m456a(Context context, Looper looper, C10762a c10762a, Object obj, InterfaceC4215g interfaceC4215g, InterfaceC4216h interfaceC4216h) {
        switch (this.f558a) {
            case 0:
                c10762a.getClass();
                Integer num = (Integer) c10762a.f42939s;
                Bundle bundle = new Bundle();
                bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", null);
                if (num != null) {
                    bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", num.intValue());
                }
                bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
                bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
                bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
                bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
                bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
                bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
                return new C1085a(context, looper, c10762a, bundle, interfaceC4215g, interfaceC4216h);
            case 1:
                throw AbstractC0073a.m154f(obj);
            default:
                C4682o c4682o = (C4682o) interfaceC4215g;
                C4682o c4682o2 = (C4682o) interfaceC4216h;
                switch (this.f558a) {
                    case 2:
                        return new C5666c(context, looper, c10762a, (C5108k) obj, c4682o, c4682o2);
                    case 3:
                        return new C6338k(context, looper, 308, c10762a, c4682o, c4682o2);
                    default:
                        throw new UnsupportedOperationException("buildClient must be implemented");
                }
        }
    }
}
