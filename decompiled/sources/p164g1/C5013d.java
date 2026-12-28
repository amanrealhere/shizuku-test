package p164g1;

import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;

/* JADX INFO: renamed from: g1.d */
/* JADX INFO: loaded from: classes.dex */
public final class C5013d {

    /* JADX INFO: renamed from: a */
    public static final C5013d f23650a = new C5013d();

    /* JADX INFO: renamed from: a */
    public final AutofillId m12428a(ViewStructure viewStructure) {
        return viewStructure.getAutofillId();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m12429b(AutofillValue autofillValue) {
        return autofillValue.isDate();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m12430c(AutofillValue autofillValue) {
        return autofillValue.isList();
    }

    /* JADX INFO: renamed from: d */
    public final boolean m12431d(AutofillValue autofillValue) {
        return autofillValue.isText();
    }

    /* JADX INFO: renamed from: e */
    public final boolean m12432e(AutofillValue autofillValue) {
        return autofillValue.isToggle();
    }

    /* JADX INFO: renamed from: f */
    public final void m12433f(ViewStructure viewStructure, String[] strArr) {
        viewStructure.setAutofillHints(strArr);
    }

    /* JADX INFO: renamed from: g */
    public final void m12434g(ViewStructure viewStructure, AutofillId autofillId, int i11) {
        viewStructure.setAutofillId(autofillId, i11);
    }

    /* JADX INFO: renamed from: h */
    public final void m12435h(ViewStructure viewStructure, int i11) {
        viewStructure.setAutofillType(i11);
    }

    /* JADX INFO: renamed from: i */
    public final CharSequence m12436i(AutofillValue autofillValue) {
        return autofillValue.getTextValue();
    }
}
