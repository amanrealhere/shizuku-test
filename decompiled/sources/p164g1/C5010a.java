package p164g1;

import android.view.autofill.AutofillManager;
import p081d2.C3790r;

/* JADX INFO: renamed from: g1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C5010a implements InterfaceC5011b {

    /* JADX INFO: renamed from: a */
    public final C3790r f23646a;

    /* JADX INFO: renamed from: b */
    public final C5015f f23647b;

    /* JADX INFO: renamed from: c */
    public final AutofillManager f23648c;

    public C5010a(C3790r c3790r, C5015f c5015f) {
        this.f23646a = c3790r;
        this.f23647b = c5015f;
        AutofillManager autofillManager = (AutofillManager) c3790r.getContext().getSystemService(AutofillManager.class);
        if (autofillManager == null) {
            throw new IllegalStateException("Autofill service could not be located.");
        }
        this.f23648c = autofillManager;
        c3790r.setImportantForAutofill(1);
    }
}
