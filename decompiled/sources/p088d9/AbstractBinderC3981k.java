package p088d9;

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import p172g9.InterfaceC5114q;
import p371p9.BinderC8210b;
import p419r9.AbstractBinderC8925b;
import p444s9.AbstractC9428a;

/* JADX INFO: renamed from: d9.k */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC3981k extends AbstractBinderC8925b implements InterfaceC5114q {

    /* JADX INFO: renamed from: i */
    public final int f20710i;

    public AbstractBinderC3981k(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", 1);
        if (bArr.length != 25) {
            throw new IllegalArgumentException();
        }
        this.f20710i = Arrays.hashCode(bArr);
    }

    /* JADX INFO: renamed from: J */
    public static byte[] m11429J(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e2) {
            throw new AssertionError(e2);
        }
    }

    @Override // p419r9.AbstractBinderC8925b
    /* JADX INFO: renamed from: I */
    public final boolean mo11430I(int i11, Parcel parcel, Parcel parcel2) {
        if (i11 == 1) {
            BinderC8210b binderC8210b = new BinderC8210b(mo11428K());
            parcel2.writeNoException();
            AbstractC9428a.m18591c(parcel2, binderC8210b);
            return true;
        }
        if (i11 != 2) {
            return false;
        }
        parcel2.writeNoException();
        parcel2.writeInt(this.f20710i);
        return true;
    }

    /* JADX INFO: renamed from: K */
    public abstract byte[] mo11428K();

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof InterfaceC5114q)) {
            try {
                InterfaceC5114q interfaceC5114q = (InterfaceC5114q) obj;
                if (((AbstractBinderC3981k) interfaceC5114q).f20710i == this.f20710i) {
                    return Arrays.equals(mo11428K(), (byte[]) BinderC8210b.m17309K(new BinderC8210b(((AbstractBinderC3981k) interfaceC5114q).mo11428K())));
                }
            } catch (RemoteException e2) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f20710i;
    }
}
