package p143f9;

import android.accounts.Account;
import android.content.Context;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import ba.AbstractBinderC1087c;
import ba.C1085a;
import ba.C1088d;
import ba.C1090f;
import ba.C1091g;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import p005a4.RunnableC0089a;
import p011aa.AbstractC0187c;
import p011aa.C0186b;
import p049c9.C1602a;
import p084d5.C3929c;
import p088d9.C3971a;
import p116e9.InterfaceC4215g;
import p116e9.InterfaceC4216h;
import p172g9.AbstractC5116s;
import p172g9.C5111n;
import p419r9.AbstractC8926c;
import p419r9.HandlerC8928e;
import p504vm.C10762a;

/* JADX INFO: renamed from: f9.y */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC4692y extends AbstractBinderC1087c implements InterfaceC4215g, InterfaceC4216h {

    /* JADX INFO: renamed from: p */
    public static final C0186b f22933p = AbstractC0187c.f559a;

    /* JADX INFO: renamed from: i */
    public final Context f22934i;

    /* JADX INFO: renamed from: j */
    public final Handler f22935j;

    /* JADX INFO: renamed from: k */
    public final C0186b f22936k;

    /* JADX INFO: renamed from: l */
    public final Set f22937l;

    /* JADX INFO: renamed from: m */
    public final C10762a f22938m;

    /* JADX INFO: renamed from: n */
    public C1085a f22939n;

    /* JADX INFO: renamed from: o */
    public C3929c f22940o;

    public BinderC4692y(Context context, HandlerC8928e handlerC8928e, C10762a c10762a) {
        super("com.google.android.gms.signin.internal.ISignInCallbacks", 0);
        this.f22934i = context;
        this.f22935j = handlerC8928e;
        this.f22938m = c10762a;
        this.f22937l = (Set) c10762a.f42936d;
        this.f22936k = f22933p;
    }

    @Override // p116e9.InterfaceC4216h
    /* JADX INFO: renamed from: m */
    public final void mo11685m(C3971a c3971a) {
        this.f22940o.m11365g(c3971a);
    }

    @Override // p116e9.InterfaceC4215g
    /* JADX INFO: renamed from: w */
    public final void mo11683w(int i11) {
        C3929c c3929c = this.f22940o;
        C4682o c4682o = (C4682o) ((C4671d) c3929c.f20524f).f22881j.get((C4669b) c3929c.f20521c);
        if (c4682o != null) {
            if (c4682o.f22908o) {
                c4682o.m12175o(new C3971a(17));
            } else {
                c4682o.mo11683w(i11);
            }
        }
    }

    @Override // p116e9.InterfaceC4215g
    /* JADX INFO: renamed from: x */
    public final void mo11684x() {
        GoogleSignInAccount googleSignInAccountM3591a;
        C1085a c1085a = this.f22939n;
        c1085a.getClass();
        try {
            c1085a.f4855z.getClass();
            Account account = new Account("<<default account>>", "com.google");
            if ("<<default account>>".equals(account.name)) {
                Context context = c1085a.f6830c;
                ReentrantLock reentrantLock = C1602a.f6529c;
                AbstractC5116s.m12595e(context);
                ReentrantLock reentrantLock2 = C1602a.f6529c;
                reentrantLock2.lock();
                try {
                    if (C1602a.f6530d == null) {
                        C1602a.f6530d = new C1602a(context.getApplicationContext());
                    }
                    C1602a c1602a = C1602a.f6530d;
                    reentrantLock2.unlock();
                    String strM3452a = c1602a.m3452a("defaultGoogleSignInAccount");
                    if (!TextUtils.isEmpty(strM3452a)) {
                        String strM3452a2 = c1602a.m3452a("googleSignInAccount:" + strM3452a);
                        if (strM3452a2 != null) {
                            try {
                                googleSignInAccountM3591a = GoogleSignInAccount.m3591a(strM3452a2);
                            } catch (JSONException unused) {
                                googleSignInAccountM3591a = null;
                            }
                        }
                    }
                    googleSignInAccountM3591a = null;
                } catch (Throwable th2) {
                    reentrantLock2.unlock();
                    throw th2;
                }
            } else {
                googleSignInAccountM3591a = null;
            }
            Integer num = c1085a.f4853B;
            AbstractC5116s.m12595e(num);
            C5111n c5111n = new C5111n(2, account, num.intValue(), googleSignInAccountM3591a);
            C1088d c1088d = (C1088d) c1085a.m3606q();
            C1090f c1090f = new C1090f(1, c5111n);
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInterfaceToken(c1088d.f37126i);
            AbstractC8926c.m18195c(parcelObtain, c1090f);
            AbstractC8926c.m18196d(parcelObtain, this);
            c1088d.m18190m(parcelObtain, 12);
        } catch (RemoteException e2) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                this.f22935j.post(new RunnableC0089a(13, this, new C1091g(1, new C3971a(8, null), null), false));
            } catch (RemoteException unused2) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e2);
            }
        }
    }
}
