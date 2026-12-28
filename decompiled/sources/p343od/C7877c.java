package p343od;

import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.SystemClock;
import androidx.fragment.app.C0468m0;
import c20.AbstractC1500l;
import id.C5673a;
import java.util.concurrent.atomic.AtomicReference;
import md.AbstractC7255j;
import p088d9.C3975e;
import p371p9.BinderC8210b;
import p374pd.C8221a;
import p374pd.C8223c;
import p390q9.C8550a;
import p390q9.C8553d;
import p419r9.AbstractBinderC8925b;
import p474u9.C10186l9;
import p474u9.EnumC10183l6;
import p578y9.AbstractC12744z0;

/* JADX INFO: renamed from: od.c */
/* JADX INFO: loaded from: classes.dex */
public final class C7877c extends AbstractC1500l {

    /* JADX INFO: renamed from: e */
    public C8223c f32754e;

    /* JADX INFO: renamed from: f */
    public final Context f32755f;

    /* JADX INFO: renamed from: g */
    public final C8221a f32756g;

    public C7877c(Context context, C8221a c8221a) {
        this.f32755f = context;
        this.f32756g = c8221a;
        c8221a.getClass();
    }

    @Override // c20.AbstractC1500l
    /* JADX INFO: renamed from: d */
    public final void mo3344d() throws C5673a {
        if (!Thread.currentThread().equals(((AtomicReference) ((C0468m0) this.f6032b).f1983e).get())) {
            throw new IllegalStateException();
        }
        if (this.f32754e == null) {
            this.f32756g.getClass();
            Context context = this.f32755f;
            C8223c c8223c = new C8223c(context);
            this.f32754e = c8223c;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            C3975e.f20693b.getClass();
            if (C3975e.m11411a(context) < 211800000) {
                c8223c.m17326a(jElapsedRealtime, EnumC10183l6.OPTIONAL_MODULE_NOT_AVAILABLE);
                throw new C5673a("Language identification module is not supported on current google play service version, please upgrade", 14);
            }
            if (!AbstractC7255j.m15608a(context, C8223c.f34726c)) {
                if (!c8223c.f34728b) {
                    Object[] objArr = {"langid", "nlclassifier", "tflite_dynamite"};
                    AbstractC12744z0.m22252a(3, objArr);
                    AbstractC7255j.m15609b(context, new C10186l9(3, objArr));
                    c8223c.f34728b = true;
                }
                c8223c.m17326a(jElapsedRealtime, EnumC10183l6.OPTIONAL_MODULE_NOT_AVAILABLE);
                throw new C5673a("Waiting for the langid optional module to be downloaded. Please wait.", 14);
            }
            try {
                IBinder iBinderM17648b = C8553d.m17642c(context, C8553d.f36153b, "com.google.android.gms.mlkit.langid").m17648b("com.google.android.gms.mlkit.langid.LanguageIdentifierCreator");
                int i11 = AbstractBinderC8925b.f37127h;
                if (iBinderM17648b != null) {
                    iBinderM17648b.queryLocalInterface("com.google.mlkit.nl.languageid.aidls.ILanguageIdentifierCreator");
                }
                new BinderC8210b(context);
                throw null;
            } catch (RemoteException e2) {
                c8223c.m17326a(jElapsedRealtime, EnumC10183l6.OPTIONAL_MODULE_CREATE_ERROR);
                throw new C5673a(13, e2, "Failed to create thin language identifier.");
            } catch (C8550a e11) {
                c8223c.m17326a(jElapsedRealtime, EnumC10183l6.OPTIONAL_MODULE_NOT_AVAILABLE);
                throw new C5673a(14, e11, "Waiting for the langid optional module to be downloaded. Please wait.");
            }
        }
    }

    @Override // c20.AbstractC1500l
    /* JADX INFO: renamed from: e */
    public final void mo3345e() {
        if (!Thread.currentThread().equals(((AtomicReference) ((C0468m0) this.f6032b).f1983e).get())) {
            throw new IllegalStateException();
        }
        if (this.f32754e != null) {
            this.f32754e = null;
        }
    }
}
