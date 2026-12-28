package p303m5;

import android.os.Bundle;
import androidx.preference.MultiSelectListPreference;
import java.util.ArrayList;
import java.util.HashSet;
import p005a4.C0099k;
import p228j.C5936f;

/* JADX INFO: renamed from: m5.l */
/* JADX INFO: loaded from: classes.dex */
public class C7181l extends AbstractDialogInterfaceOnClickListenerC7188s {

    /* JADX INFO: renamed from: L */
    public final HashSet f30503L = new HashSet();

    /* JADX INFO: renamed from: M */
    public boolean f30504M;

    /* JADX INFO: renamed from: Q */
    public CharSequence[] f30505Q;

    /* JADX INFO: renamed from: X */
    public CharSequence[] f30506X;

    @Override // p303m5.AbstractDialogInterfaceOnClickListenerC7188s
    /* JADX INFO: renamed from: i */
    public final void mo15507i(boolean z9) {
        if (z9 && this.f30504M) {
            MultiSelectListPreference multiSelectListPreference = (MultiSelectListPreference) m15511g();
            HashSet hashSet = this.f30503L;
            multiSelectListPreference.m1642a(hashSet);
            multiSelectListPreference.m1635G(hashSet);
        }
        this.f30504M = false;
    }

    @Override // p303m5.AbstractDialogInterfaceOnClickListenerC7188s
    /* JADX INFO: renamed from: j */
    public final void mo15509j(C0099k c0099k) {
        int length = this.f30506X.length;
        boolean[] zArr = new boolean[length];
        for (int i11 = 0; i11 < length; i11++) {
            zArr[i11] = this.f30503L.contains(this.f30506X[i11].toString());
        }
        CharSequence[] charSequenceArr = this.f30505Q;
        DialogInterfaceOnMultiChoiceClickListenerC7180k dialogInterfaceOnMultiChoiceClickListenerC7180k = new DialogInterfaceOnMultiChoiceClickListenerC7180k(this);
        C5936f c5936f = (C5936f) c0099k.f268c;
        c5936f.f26606m = charSequenceArr;
        c5936f.f26614u = dialogInterfaceOnMultiChoiceClickListenerC7180k;
        c5936f.f26610q = zArr;
        c5936f.f26611r = true;
    }

    @Override // p303m5.AbstractDialogInterfaceOnClickListenerC7188s, androidx.fragment.app.DialogInterfaceOnCancelListenerC0499u, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        HashSet hashSet = this.f30503L;
        if (bundle != null) {
            hashSet.clear();
            hashSet.addAll(bundle.getStringArrayList("MultiSelectListPreferenceDialogFragmentCompat.values"));
            this.f30504M = bundle.getBoolean("MultiSelectListPreferenceDialogFragmentCompat.changed", false);
            this.f30505Q = bundle.getCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entries");
            this.f30506X = bundle.getCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entryValues");
            return;
        }
        MultiSelectListPreference multiSelectListPreference = (MultiSelectListPreference) m15511g();
        CharSequence[] charSequenceArr = multiSelectListPreference.f2538W2;
        CharSequence[] charSequenceArr2 = multiSelectListPreference.f2539X2;
        if (charSequenceArr == null || charSequenceArr2 == null) {
            throw new IllegalStateException("MultiSelectListPreference requires an entries array and an entryValues array.");
        }
        hashSet.clear();
        hashSet.addAll(multiSelectListPreference.f2540Y2);
        this.f30504M = false;
        this.f30505Q = multiSelectListPreference.f2538W2;
        this.f30506X = charSequenceArr2;
    }

    @Override // p303m5.AbstractDialogInterfaceOnClickListenerC7188s, androidx.fragment.app.DialogInterfaceOnCancelListenerC0499u, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putStringArrayList("MultiSelectListPreferenceDialogFragmentCompat.values", new ArrayList<>(this.f30503L));
        bundle.putBoolean("MultiSelectListPreferenceDialogFragmentCompat.changed", this.f30504M);
        bundle.putCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entries", this.f30505Q);
        bundle.putCharSequenceArray("MultiSelectListPreferenceDialogFragmentCompat.entryValues", this.f30506X);
    }
}
