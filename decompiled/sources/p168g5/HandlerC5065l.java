package p168g5;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import androidx.media3.session.legacy.MediaMetadataCompat;
import androidx.media3.session.legacy.PlaybackStateCompat;
import java.util.List;
import p139f5.C4579f0;
import p139f5.C4581g0;
import p139f5.C4614x;

/* JADX INFO: renamed from: g5.l */
/* JADX INFO: loaded from: classes.dex */
public final class HandlerC5065l extends Handler {

    /* JADX INFO: renamed from: a */
    public boolean f23801a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4579f0 f23802b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC5065l(C4579f0 c4579f0, Looper looper) {
        super(looper);
        this.f23802b = c4579f0;
        this.f23801a = false;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        boolean z9;
        C4579f0 c4579f0 = this.f23802b;
        C4614x c4614x = c4579f0.f22556e;
        if (this.f23801a) {
            switch (message.what) {
                case 1:
                    Bundle data = message.getData();
                    AbstractC5070q.m12531a(data);
                    c4579f0.m12018h((String) message.obj, data);
                    return;
                case 2:
                    c4579f0.m12015e((PlaybackStateCompat) message.obj);
                    return;
                case 3:
                    c4579f0.m12014d((MediaMetadataCompat) message.obj);
                    return;
                case 4:
                    c4579f0.m12011a((C5068o) message.obj);
                    return;
                case 5:
                    c4579f0.m12016f((List) message.obj);
                    return;
                case 6:
                    c4579f0.m12017g((CharSequence) message.obj);
                    return;
                case 7:
                    Bundle bundle = (Bundle) message.obj;
                    AbstractC5070q.m12531a(bundle);
                    c4579f0.m12013c(bundle);
                    return;
                case 8:
                    c4614x.f22764o.m12056b();
                    return;
                case 9:
                    int iIntValue = ((Integer) message.obj).intValue();
                    C4581g0 c4581g0 = c4614x.f22761l;
                    c4614x.f22761l = new C4581g0((C5068o) c4581g0.f22561c, (PlaybackStateCompat) c4581g0.f22562d, (MediaMetadataCompat) c4581g0.f22563e, (List) c4581g0.f22564f, (CharSequence) c4581g0.f22565s, iIntValue, c4581g0.f22560b, (Bundle) c4581g0.f22558H);
                    c4579f0.m12021k();
                    return;
                case 10:
                default:
                    return;
                case 11:
                    c4579f0.m12012b(((Boolean) message.obj).booleanValue());
                    return;
                case 12:
                    int iIntValue2 = ((Integer) message.obj).intValue();
                    C4581g0 c4581g1 = c4614x.f22761l;
                    c4614x.f22761l = new C4581g0((C5068o) c4581g1.f22561c, (PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, (List) c4581g1.f22564f, (CharSequence) c4581g1.f22565s, c4581g1.f22559a, iIntValue2, (Bundle) c4581g1.f22558H);
                    c4579f0.m12021k();
                    return;
                case 13:
                    if (!c4614x.f22759j) {
                        c4614x.m12075j();
                        return;
                    }
                    C4581g0 c4581g2 = c4614x.f22761l;
                    c4614x.f22761l = new C4581g0((C5068o) c4581g2.f22561c, C4614x.m12072g(c4614x.f22756g.m12131C()), (MediaMetadataCompat) c4581g2.f22563e, (List) c4581g2.f22564f, (CharSequence) c4581g2.f22565s, c4614x.f22756g.m12132D(), c4614x.f22756g.m12133E(), (Bundle) c4581g2.f22558H);
                    InterfaceC5059f interfaceC5059fM1542a = ((C5067n) c4614x.f22756g.f22897b).f2290e.m1542a();
                    if (interfaceC5059fM1542a != null) {
                        try {
                            C5057d c5057d = (C5057d) interfaceC5059fM1542a;
                            Parcel parcelObtain = Parcel.obtain();
                            Parcel parcelObtain2 = Parcel.obtain();
                            try {
                                parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                                if (!c5057d.f23785g.transact(45, parcelObtain, parcelObtain2, 0)) {
                                    int i11 = AbstractBinderC5058e.f23786g;
                                }
                                parcelObtain2.readException();
                                z9 = parcelObtain2.readInt() != 0;
                                parcelObtain2.recycle();
                                parcelObtain.recycle();
                            } catch (Throwable th2) {
                                parcelObtain2.recycle();
                                parcelObtain.recycle();
                                throw th2;
                            }
                        } catch (RemoteException e2) {
                            Log.e("MediaControllerCompat", "Dead object in isCaptioningEnabled.", e2);
                            z9 = false;
                        }
                    } else {
                        z9 = false;
                    }
                    c4579f0.m12012b(z9);
                    c4579f0.f22555d.removeMessages(1);
                    c4614x.m12074i(false, c4614x.f22761l);
                    return;
            }
        }
    }
}
