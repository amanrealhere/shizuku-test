package p172g9;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.internal.AbstractC1716a;
import p259k9.C6338k;
import p419r9.AbstractBinderC8925b;
import p444s9.AbstractC9428a;

/* JADX INFO: renamed from: g9.u */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC5118u extends AbstractBinderC8925b {

    /* JADX INFO: renamed from: i */
    public AbstractC1716a f24039i;

    /* JADX INFO: renamed from: j */
    public final int f24040j;

    public BinderC5118u(AbstractC1716a abstractC1716a, int i11) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", 1);
        this.f24039i = abstractC1716a;
        this.f24040j = i11;
    }

    @Override // p419r9.AbstractBinderC8925b
    /* JADX INFO: renamed from: I */
    public final boolean mo11430I(int i11, Parcel parcel, Parcel parcel2) {
        if (i11 == 1) {
            int i12 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) AbstractC9428a.m18589a(parcel, Bundle.CREATOR);
            AbstractC9428a.m18590b(parcel);
            AbstractC5116s.m12596f(this.f24039i, "onPostInitComplete can be called only once per call to getRemoteService");
            AbstractC1716a abstractC1716a = this.f24039i;
            int i13 = this.f24040j;
            abstractC1716a.getClass();
            C5120w c5120w = new C5120w(abstractC1716a, i12, strongBinder, bundle);
            HandlerC5117t handlerC5117t = abstractC1716a.f6832e;
            handlerC5117t.sendMessage(handlerC5117t.obtainMessage(1, i13, -1, c5120w));
            this.f24039i = null;
        } else if (i11 == 2) {
            parcel.readInt();
            AbstractC9428a.m18590b(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i11 != 3) {
                return false;
            }
            int i14 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            C5122y c5122y = (C5122y) AbstractC9428a.m18589a(parcel, C5122y.CREATOR);
            AbstractC9428a.m18590b(parcel);
            AbstractC1716a abstractC1716a2 = this.f24039i;
            AbstractC5116s.m12596f(abstractC1716a2, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            AbstractC5116s.m12595e(c5122y);
            abstractC1716a2.f6848u = c5122y;
            if (abstractC1716a2 instanceof C6338k) {
                C5098c c5098c = c5122y.f24049d;
                C5105h c5105hM12580b = C5105h.m12580b();
                C5106i c5106i = c5098c == null ? null : c5098c.f23959a;
                synchronized (c5105hM12580b) {
                    try {
                        if (c5106i == null) {
                            c5106i = C5105h.f24003c;
                        } else {
                            C5106i c5106i2 = (C5106i) c5105hM12580b.f24004a;
                            if (c5106i2 == null || c5106i2.f24005a < c5106i.f24005a) {
                            }
                        }
                        c5105hM12580b.f24004a = c5106i;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            Bundle bundle2 = c5122y.f24046a;
            AbstractC5116s.m12596f(this.f24039i, "onPostInitComplete can be called only once per call to getRemoteService");
            AbstractC1716a abstractC1716a3 = this.f24039i;
            int i15 = this.f24040j;
            abstractC1716a3.getClass();
            C5120w c5120w2 = new C5120w(abstractC1716a3, i14, strongBinder2, bundle2);
            HandlerC5117t handlerC5117t2 = abstractC1716a3.f6832e;
            handlerC5117t2.sendMessage(handlerC5117t2.obtainMessage(1, i15, -1, c5120w2));
            this.f24039i = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
