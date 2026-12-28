package p348on;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.C2157e;
import com.samsung.android.lvmmanager.p065ai.direct.C2824b;
import id.C5673a;
import java.util.Locale;
import java.util.function.Predicate;
import java.util.function.Supplier;
import md.AbstractC7255j;
import mn.AbstractC7286a;
import p004a3.AbstractC0073a;
import p027b4.C0998f;
import p172g9.AbstractC5116s;
import p257k3.AbstractC6317a;
import p306m8.C7238b;
import p324nn.AbstractC7563a;
import p324nn.C7567e;
import p334o2.C7783n;
import p371p9.BinderC8210b;
import p390q9.C8550a;
import p390q9.C8553d;
import p477ud.C10373a;
import p482un.C10388e;
import p522w9.AbstractC11178m1;
import p525wd.C11445e;
import p525wd.InterfaceC11447g;
import p578y9.AbstractBinderC12599qg;
import p578y9.AbstractC12636t;
import p578y9.C12491kg;
import p578y9.C12563og;
import p578y9.C12581pg;
import p578y9.C12689vg;
import p578y9.C12707wg;
import p578y9.EnumC12666ub;
import p578y9.EnumC12684vb;
import p578y9.InterfaceC12617rg;
import p611zd.AbstractC13124b;
import p611zd.InterfaceC13125c;
import q00.AbstractC8471a;
import tn.InterfaceC9813d;

/* JADX INFO: renamed from: on.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C7884b implements InterfaceC13125c {

    /* JADX INFO: renamed from: a */
    public boolean f32790a;

    /* JADX INFO: renamed from: b */
    public boolean f32791b;

    /* JADX INFO: renamed from: c */
    public final Object f32792c;

    /* JADX INFO: renamed from: d */
    public final Object f32793d;

    /* JADX INFO: renamed from: e */
    public final Object f32794e;

    /* JADX INFO: renamed from: f */
    public Object f32795f;

    public C7884b(Context context, InterfaceC11447g interfaceC11447g, C12491kg c12491kg) {
        this.f32792c = context;
        this.f32793d = interfaceC11447g;
        this.f32794e = c12491kg;
    }

    /* JADX INFO: renamed from: a */
    public static C12707wg m16621a(InterfaceC11447g interfaceC11447g) {
        int i11;
        String strMo563e = interfaceC11447g.mo563e();
        String strMo564f = interfaceC11447g.mo564f();
        switch (interfaceC11447g.mo562d()) {
            case 1:
                i11 = 2;
                break;
            case 2:
                i11 = 3;
                break;
            case 3:
                i11 = 4;
                break;
            case 4:
                i11 = 5;
                break;
            case 5:
                i11 = 6;
                break;
            case 6:
                i11 = 7;
                break;
            case 7:
                i11 = 8;
                break;
            case 8:
                i11 = 9;
                break;
            default:
                i11 = 1;
                break;
        }
        return new C12707wg(strMo563e, strMo564f, null, true, i11 - 1, interfaceC11447g.mo559a(), false);
    }

    @Override // p611zd.InterfaceC13125c
    /* JADX INFO: renamed from: c */
    public C11445e mo1365c(C10373a c10373a) throws C5673a {
        BinderC8210b binderC8210b;
        if (((C12563og) this.f32795f) == null) {
            mo1369g();
        }
        C12563og c12563og = (C12563og) this.f32795f;
        AbstractC5116s.m12595e(c12563og);
        if (!this.f32790a) {
            try {
                c12563og.m18189I(c12563og.m18192x(), 1);
                this.f32790a = true;
            } catch (RemoteException e2) {
                throw new C5673a(13, e2, "Failed to init text recognizer ".concat(((InterfaceC11447g) this.f32793d).mo560b()));
            }
        }
        int i11 = c10373a.f41547d;
        int i12 = c10373a.f41545b;
        int i13 = c10373a.f41546c;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int i14 = c10373a.f41547d;
        C12689vg c12689vgCreateFromParcel = null;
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
            Parcel parcelM18192x = c12563og.m18192x();
            int i15 = AbstractC12636t.f47053a;
            parcelM18192x.writeStrongBinder(binderC8210b);
            parcelM18192x.writeInt(1);
            int iM20482f = AbstractC11178m1.m20482f(parcelM18192x, 20293);
            AbstractC11178m1.m20484h(parcelM18192x, 1, 4);
            parcelM18192x.writeInt(i11);
            AbstractC11178m1.m20484h(parcelM18192x, 2, 4);
            parcelM18192x.writeInt(i12);
            AbstractC11178m1.m20484h(parcelM18192x, 3, 4);
            parcelM18192x.writeInt(i13);
            AbstractC11178m1.m20484h(parcelM18192x, 4, 4);
            parcelM18192x.writeInt(0);
            AbstractC11178m1.m20484h(parcelM18192x, 5, 8);
            parcelM18192x.writeLong(jElapsedRealtime);
            AbstractC11178m1.m20483g(parcelM18192x, iM20482f);
            Parcel parcelM18188H = c12563og.m18188H(parcelM18192x, 3);
            Parcelable.Creator<C12689vg> creator = C12689vg.CREATOR;
            if (parcelM18188H.readInt() != 0) {
                c12689vgCreateFromParcel = creator.createFromParcel(parcelM18188H);
            }
            parcelM18188H.recycle();
            return new C11445e(c12689vgCreateFromParcel);
        } catch (RemoteException e11) {
            throw new C5673a(13, e11, "Failed to run text recognizer ".concat(((InterfaceC11447g) this.f32793d).mo560b()));
        }
    }

    @Override // p611zd.InterfaceC13125c
    /* JADX INFO: renamed from: g */
    public void mo1369g() throws C5673a {
        C12563og c12563ogM22120K;
        C12491kg c12491kg = (C12491kg) this.f32794e;
        Context context = (Context) this.f32792c;
        InterfaceC11447g interfaceC11447g = (InterfaceC11447g) this.f32793d;
        if (((C12563og) this.f32795f) != null) {
            return;
        }
        try {
            InterfaceC12617rg c12581pg = null;
            if (interfaceC11447g.mo565g()) {
                Log.d("DecoupledTextDelegate", "Start loading thick OCR module.");
                IBinder iBinderM17648b = C8553d.m17642c(context, C8553d.f36154c, interfaceC11447g.mo567i()).m17648b("com.google.mlkit.vision.text.bundled.common.BundledTextRecognizerCreator");
                int i11 = AbstractBinderC12599qg.f46897i;
                if (iBinderM17648b != null) {
                    IInterface iInterfaceQueryLocalInterface = iBinderM17648b.queryLocalInterface("com.google.mlkit.vision.text.aidls.ITextRecognizerCreator");
                    c12581pg = iInterfaceQueryLocalInterface instanceof InterfaceC12617rg ? (InterfaceC12617rg) iInterfaceQueryLocalInterface : new C12581pg(iBinderM17648b, "com.google.mlkit.vision.text.aidls.ITextRecognizerCreator", 3);
                }
                c12563ogM22120K = ((C12581pg) c12581pg).m22120K(new BinderC8210b(context), m16621a(interfaceC11447g));
            } else {
                Log.d("DecoupledTextDelegate", "Start loading thin OCR module.");
                IBinder iBinderM17648b2 = C8553d.m17642c(context, C8553d.f36153b, interfaceC11447g.mo567i()).m17648b("com.google.android.gms.vision.text.mlkit.TextRecognizerCreator");
                int i12 = AbstractBinderC12599qg.f46897i;
                if (iBinderM17648b2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = iBinderM17648b2.queryLocalInterface("com.google.mlkit.vision.text.aidls.ITextRecognizerCreator");
                    c12581pg = iInterfaceQueryLocalInterface2 instanceof InterfaceC12617rg ? (InterfaceC12617rg) iInterfaceQueryLocalInterface2 : new C12581pg(iBinderM17648b2, "com.google.mlkit.vision.text.aidls.ITextRecognizerCreator", 3);
                }
                if (interfaceC11447g.mo562d() == 1) {
                    c12563ogM22120K = ((C12581pg) c12581pg).m22119J(new BinderC8210b(context));
                } else {
                    c12563ogM22120K = ((C12581pg) c12581pg).m22120K(new BinderC8210b(context), m16621a(interfaceC11447g));
                }
            }
            this.f32795f = c12563ogM22120K;
            c12491kg.m22002b(new C0998f(interfaceC11447g.mo565g(), EnumC12666ub.NO_ERROR), EnumC12684vb.ON_DEVICE_TEXT_LOAD);
        } catch (RemoteException e2) {
            c12491kg.m22002b(new C0998f(interfaceC11447g.mo565g(), EnumC12666ub.OPTIONAL_MODULE_INIT_ERROR), EnumC12684vb.ON_DEVICE_TEXT_LOAD);
            throw new C5673a(13, e2, "Failed to create text recognizer ".concat(interfaceC11447g.mo560b()));
        } catch (C8550a e11) {
            c12491kg.m22002b(new C0998f(interfaceC11447g.mo565g(), EnumC12666ub.OPTIONAL_MODULE_NOT_AVAILABLE), EnumC12684vb.ON_DEVICE_TEXT_LOAD);
            if (interfaceC11447g.mo565g()) {
                throw new C5673a(13, e11, AbstractC0073a.m162n("Failed to load text module ", interfaceC11447g.mo560b(), ". ", e11.getMessage()));
            }
            if (!this.f32791b) {
                AbstractC7255j.m15610c(context, AbstractC13124b.m22603d(interfaceC11447g));
                this.f32791b = true;
            }
            throw new C5673a("Waiting for the text optional module to be downloaded. Please wait.", 14);
        }
    }

    @Override // p611zd.InterfaceC13125c
    /* JADX INFO: renamed from: h */
    public void mo1370h() {
        C12563og c12563og = (C12563og) this.f32795f;
        if (c12563og != null) {
            try {
                c12563og.m18189I(c12563og.m18192x(), 2);
            } catch (RemoteException e2) {
                Log.e("DecoupledTextDelegate", "Failed to release text recognizer ".concat(((InterfaceC11447g) this.f32793d).mo560b()), e2);
            }
            this.f32795f = null;
        }
        this.f32790a = false;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00cf  */
    public C7884b(String str, String str2, boolean z9, boolean z11) {
        InterfaceC9813d c10388e;
        C7238b c7238b = AbstractC7883a.f32789a;
        this.f32792c = c7238b;
        String[] strArrSplit = str.split("\\.");
        String strM14170n = strArrSplit[strArrSplit.length - 1];
        strM14170n = "lite".equals(strM14170n) ? AbstractC6317a.m14170n(new StringBuilder(), strArrSplit[strArrSplit.length - 2], ".", strM14170n) : strM14170n;
        Locale locale = Locale.US;
        String str3 = Build.MODEL;
        String str4 = Build.DISPLAY;
        String packageName = AbstractC7286a.m15613a().getPackageName();
        String str5 = (String) ((C7567e) c7238b.f30699d).get();
        int i11 = Build.VERSION.SDK_INT;
        String str6 = Build.VERSION.RELEASE;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str3);
        sb2.append("; ");
        sb2.append(str4);
        sb2.append("; ");
        sb2.append(packageName);
        sb2.append("=");
        sb2.append(str5);
        sb2.append("; android sdk=");
        sb2.append(i11);
        AbstractC0073a.m146B(sb2, ", sw=", str6, "; ", strM14170n);
        this.f32793d = AbstractC6317a.m14170n(sb2, "=", str2, ";");
        Context contextM15613a = AbstractC7286a.m15613a();
        C7783n c7783n = new C7783n();
        c7783n.f32546a = new C7567e(3);
        try {
            Bundle bundle = contextM15613a.getPackageManager().getApplicationInfo(contextM15613a.getPackageName(), 128).metaData;
            bundle.keySet().forEach(new C2157e(17, bundle, c7783n));
        } catch (Throwable th2) {
            AbstractC7563a.m16099a(th2);
        }
        Predicate predicate = (Predicate) ((Supplier) c7783n.f32546a).get();
        C2824b c2824b = (C2824b) c7238b.f30698c;
        if (c2824b != null) {
            try {
                c10388e = (InterfaceC9813d) c2824b.apply(predicate);
            } catch (Throwable th3) {
                th3.printStackTrace();
                AbstractC7563a.m16099a(th3);
                c10388e = null;
            }
            c10388e = c10388e == null ? new C10388e(predicate) : c10388e;
        }
        this.f32795f = c10388e;
        this.f32790a = z9;
        this.f32791b = z11;
        this.f32794e = str2;
    }
}
