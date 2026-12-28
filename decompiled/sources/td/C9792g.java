package td;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import id.C5673a;
import java.util.ArrayList;
import java.util.Iterator;
import md.AbstractC7255j;
import p172g9.AbstractC5116s;
import p20.C8114d;
import p371p9.BinderC8210b;
import p390q9.C8550a;
import p390q9.C8553d;
import p390q9.InterfaceC8552c;
import p393qd.C8570b;
import p423rd.C8949a;
import p477ud.C10373a;
import p522w9.AbstractBinderC11270qh;
import p522w9.AbstractC10988c0;
import p522w9.AbstractC11178m1;
import p522w9.AbstractC11290s;
import p522w9.C10950a0;
import p522w9.C11045f0;
import p522w9.C11213nh;
import p522w9.C11232oh;
import p522w9.C11251ph;
import p522w9.C11379wg;
import p522w9.EnumC11076gc;
import p522w9.InterfaceC11289rh;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: td.g */
/* JADX INFO: loaded from: classes.dex */
public final class C9792g implements InterfaceC9791f {

    /* JADX INFO: renamed from: H */
    public static final C11045f0 f40192H;

    /* JADX INFO: renamed from: a */
    public boolean f40193a;

    /* JADX INFO: renamed from: b */
    public boolean f40194b;

    /* JADX INFO: renamed from: c */
    public boolean f40195c;

    /* JADX INFO: renamed from: d */
    public final Context f40196d;

    /* JADX INFO: renamed from: e */
    public final C8570b f40197e;

    /* JADX INFO: renamed from: f */
    public final C11379wg f40198f;

    /* JADX INFO: renamed from: s */
    public C11232oh f40199s;

    static {
        C10950a0 c10950a0 = AbstractC10988c0.f43761b;
        Object[] objArr = {"com.google.android.gms.vision.barcode", "com.google.android.gms.tflite_dynamite"};
        for (int i11 = 0; i11 < 2; i11++) {
            if (objArr[i11] == null) {
                throw new NullPointerException(AbstractC8471a.m17545f(i11, "at index "));
            }
        }
        f40192H = new C11045f0(2, objArr);
    }

    public C9792g(Context context, C8570b c8570b, C11379wg c11379wg) {
        this.f40196d = context;
        this.f40197e = c8570b;
        this.f40198f = c11379wg;
    }

    /* JADX INFO: renamed from: a */
    public final C11232oh m19032a(InterfaceC8552c interfaceC8552c, String str, String str2) {
        InterfaceC11289rh c11251ph;
        Context context = this.f40196d;
        IBinder iBinderM17648b = C8553d.m17642c(context, interfaceC8552c, str).m17648b(str2);
        int i11 = AbstractBinderC11270qh.f44134i;
        C11232oh c11232oh = null;
        if (iBinderM17648b == null) {
            c11251ph = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinderM17648b.queryLocalInterface("com.google.mlkit.vision.barcode.aidls.IBarcodeScannerCreator");
            c11251ph = iInterfaceQueryLocalInterface instanceof InterfaceC11289rh ? (InterfaceC11289rh) iInterfaceQueryLocalInterface : new C11251ph(iBinderM17648b, "com.google.mlkit.vision.barcode.aidls.IBarcodeScannerCreator", 2);
        }
        BinderC8210b binderC8210b = new BinderC8210b(context);
        this.f40197e.getClass();
        C11251ph c11251ph2 = (C11251ph) c11251ph;
        Parcel parcelM18192x = c11251ph2.m18192x();
        int i12 = AbstractC11290s.f44149a;
        parcelM18192x.writeStrongBinder(binderC8210b);
        parcelM18192x.writeInt(1);
        int iM20482f = AbstractC11178m1.m20482f(parcelM18192x, 20293);
        AbstractC11178m1.m20484h(parcelM18192x, 1, 4);
        parcelM18192x.writeInt(0);
        AbstractC11178m1.m20484h(parcelM18192x, 2, 4);
        parcelM18192x.writeInt(1);
        AbstractC11178m1.m20483g(parcelM18192x, iM20482f);
        Parcel parcelM18188H = c11251ph2.m18188H(parcelM18192x, 1);
        IBinder strongBinder = parcelM18188H.readStrongBinder();
        if (strongBinder != null) {
            IInterface iInterfaceQueryLocalInterface2 = strongBinder.queryLocalInterface("com.google.mlkit.vision.barcode.aidls.IBarcodeScanner");
            c11232oh = iInterfaceQueryLocalInterface2 instanceof C11232oh ? (C11232oh) iInterfaceQueryLocalInterface2 : new C11232oh(strongBinder, "com.google.mlkit.vision.barcode.aidls.IBarcodeScanner", 2);
        }
        parcelM18188H.recycle();
        return c11232oh;
    }

    @Override // td.InterfaceC9791f
    /* JADX INFO: renamed from: c */
    public final ArrayList mo12450c(C10373a c10373a) throws C5673a {
        BinderC8210b binderC8210b;
        if (this.f40199s == null) {
            mo12453h();
        }
        C11232oh c11232oh = this.f40199s;
        AbstractC5116s.m12595e(c11232oh);
        if (!this.f40193a) {
            try {
                c11232oh.m18189I(c11232oh.m18192x(), 1);
                this.f40193a = true;
            } catch (RemoteException e2) {
                throw new C5673a(13, e2, "Failed to init barcode scanner.");
            }
        }
        int i11 = c10373a.f41545b;
        int i12 = c10373a.f41547d;
        if (i12 == 35) {
            AbstractC5116s.m12595e(null);
            throw null;
        }
        int i13 = c10373a.f41546c;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int i14 = c10373a.f41547d;
        if (i14 != -1) {
            if (i14 != 17) {
                if (i14 == 35) {
                    binderC8210b = new BinderC8210b(null);
                } else if (i14 != 842094169) {
                    throw new C5673a(AbstractC8471a.m17545f(c10373a.f41547d, "Unsupported image format: "), 3);
                }
            }
            AbstractC5116s.m12595e(null);
            throw null;
        }
        Bitmap bitmap = c10373a.f41544a;
        AbstractC5116s.m12595e(bitmap);
        binderC8210b = new BinderC8210b(bitmap);
        try {
            Parcel parcelM18192x = c11232oh.m18192x();
            int i15 = AbstractC11290s.f44149a;
            parcelM18192x.writeStrongBinder(binderC8210b);
            parcelM18192x.writeInt(1);
            int iM20482f = AbstractC11178m1.m20482f(parcelM18192x, 20293);
            AbstractC11178m1.m20484h(parcelM18192x, 1, 4);
            parcelM18192x.writeInt(i12);
            AbstractC11178m1.m20484h(parcelM18192x, 2, 4);
            parcelM18192x.writeInt(i11);
            AbstractC11178m1.m20484h(parcelM18192x, 3, 4);
            parcelM18192x.writeInt(i13);
            AbstractC11178m1.m20484h(parcelM18192x, 4, 4);
            parcelM18192x.writeInt(0);
            AbstractC11178m1.m20484h(parcelM18192x, 5, 8);
            parcelM18192x.writeLong(jElapsedRealtime);
            AbstractC11178m1.m20483g(parcelM18192x, iM20482f);
            Parcel parcelM18188H = c11232oh.m18188H(parcelM18192x, 3);
            ArrayList arrayListCreateTypedArrayList = parcelM18188H.createTypedArrayList(C11213nh.CREATOR);
            parcelM18188H.recycle();
            ArrayList arrayList = new ArrayList();
            Iterator it = arrayListCreateTypedArrayList.iterator();
            while (it.hasNext()) {
                arrayList.add(new C8949a(new C8114d(11, (C11213nh) it.next())));
            }
            return arrayList;
        } catch (RemoteException e11) {
            throw new C5673a(13, e11, "Failed to run barcode scanner.");
        }
    }

    @Override // td.InterfaceC9791f
    /* JADX INFO: renamed from: g */
    public final void mo12452g() {
        C11232oh c11232oh = this.f40199s;
        if (c11232oh != null) {
            try {
                c11232oh.m18189I(c11232oh.m18192x(), 2);
            } catch (RemoteException e2) {
                Log.e("DecoupledBarcodeScanner", "Failed to release barcode scanner.", e2);
            }
            this.f40199s = null;
            this.f40193a = false;
        }
    }

    @Override // td.InterfaceC9791f
    /* JADX INFO: renamed from: h */
    public final boolean mo12453h() throws C5673a {
        if (this.f40199s != null) {
            return this.f40194b;
        }
        Context context = this.f40196d;
        int iM17641a = C8553d.m17641a(context, "com.google.mlkit.dynamite.barcode");
        C11379wg c11379wg = this.f40198f;
        if (iM17641a > 0) {
            this.f40194b = true;
            try {
                this.f40199s = m19032a(C8553d.f36154c, "com.google.mlkit.dynamite.barcode", "com.google.mlkit.vision.barcode.bundled.internal.ThickBarcodeScannerCreator");
            } catch (RemoteException e2) {
                throw new C5673a(13, e2, "Failed to create thick barcode scanner.");
            } catch (C8550a e11) {
                throw new C5673a(13, e11, "Failed to load the bundled barcode module.");
            }
        } else {
            this.f40194b = false;
            if (!AbstractC7255j.m15608a(context, f40192H)) {
                if (!this.f40195c) {
                    Object[] objArr = {"barcode", "tflite_dynamite"};
                    for (int i11 = 0; i11 < 2; i11++) {
                        if (objArr[i11] == null) {
                            throw new NullPointerException(AbstractC8471a.m17545f(i11, "at index "));
                        }
                    }
                    AbstractC7255j.m15609b(context, new C11045f0(2, objArr));
                    this.f40195c = true;
                }
                AbstractC9786a.m19029b(c11379wg, EnumC11076gc.OPTIONAL_MODULE_NOT_AVAILABLE);
                throw new C5673a("Waiting for the barcode module to be downloaded. Please wait.", 14);
            }
            try {
                this.f40199s = m19032a(C8553d.f36153b, "com.google.android.gms.vision.barcode", "com.google.android.gms.vision.barcode.mlkit.BarcodeScannerCreator");
            } catch (RemoteException | C8550a e12) {
                AbstractC9786a.m19029b(c11379wg, EnumC11076gc.OPTIONAL_MODULE_INIT_ERROR);
                throw new C5673a(13, e12, "Failed to create thin barcode scanner.");
            }
        }
        AbstractC9786a.m19029b(c11379wg, EnumC11076gc.NO_ERROR);
        return this.f40194b;
    }
}
