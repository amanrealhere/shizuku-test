package p164g1;

import android.util.Log;
import android.view.View;
import android.view.autofill.AutofillManager;

/* JADX INFO: renamed from: g1.e */
/* JADX INFO: loaded from: classes.dex */
public final class C5014e extends AutofillManager.AutofillCallback {

    /* JADX INFO: renamed from: a */
    public static final C5014e f23651a = new C5014e();

    /* JADX INFO: renamed from: a */
    public final void m12437a(C5010a c5010a) {
        c5010a.f23648c.registerCallback(this);
    }

    /* JADX INFO: renamed from: b */
    public final void m12438b(C5010a c5010a) {
        c5010a.f23648c.unregisterCallback(this);
    }

    @Override // android.view.autofill.AutofillManager.AutofillCallback
    public final void onAutofillEvent(View view, int i11, int i12) {
        String str;
        super.onAutofillEvent(view, i11, i12);
        if (i12 == 1) {
            str = "Autofill popup was shown.";
        } else if (i12 != 2) {
            str = i12 != 3 ? "Unknown status event." : "Autofill popup isn't shown because autofill is not available.\n\nDid you set up autofill?\n1. Go to Settings > System > Languages&input > Advanced > Autofill Service\n2. Pick a service\n\nDid you add an account?\n1. Go to Settings > System > Languages&input > Advanced\n2. Click on the settings icon next to the Autofill Service\n3. Add your account";
        } else {
            str = "Autofill popup was hidden.";
        }
        Log.d("Autofill Status", str);
    }
}
