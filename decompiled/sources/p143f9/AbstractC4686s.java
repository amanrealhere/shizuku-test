package p143f9;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import p088d9.C3973c;

/* JADX INFO: renamed from: f9.s */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4686s {

    /* JADX INFO: renamed from: a */
    public final int f22917a;

    public AbstractC4686s(int i11) {
        this.f22917a = i11;
    }

    /* JADX INFO: renamed from: g */
    public static Status m12177g(RemoteException remoteException) {
        return new Status(19, remoteException.getClass().getSimpleName() + ": " + remoteException.getLocalizedMessage(), null, null);
    }

    /* JADX INFO: renamed from: a */
    public abstract boolean mo12110a(C4682o c4682o);

    /* JADX INFO: renamed from: b */
    public abstract C3973c[] mo12111b(C4682o c4682o);

    /* JADX INFO: renamed from: c */
    public abstract void mo12112c(Status status);

    /* JADX INFO: renamed from: d */
    public abstract void mo12113d(Exception exc);

    /* JADX INFO: renamed from: e */
    public abstract void mo12114e(C4682o c4682o);

    /* JADX INFO: renamed from: f */
    public abstract void mo12115f(C4679l c4679l, boolean z9);
}
