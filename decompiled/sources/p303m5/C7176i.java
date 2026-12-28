package p303m5;

import android.os.Bundle;
import androidx.preference.ListPreference;
import p005a4.C0099k;
import p228j.C5936f;

/* JADX INFO: renamed from: m5.i */
/* JADX INFO: loaded from: classes.dex */
public class C7176i extends AbstractDialogInterfaceOnClickListenerC7188s {

    /* JADX INFO: renamed from: L */
    public int f30495L;

    /* JADX INFO: renamed from: M */
    public CharSequence[] f30496M;

    /* JADX INFO: renamed from: Q */
    public CharSequence[] f30497Q;

    @Override // p303m5.AbstractDialogInterfaceOnClickListenerC7188s
    /* JADX INFO: renamed from: i */
    public final void mo15507i(boolean z9) {
        int i11;
        if (!z9 || (i11 = this.f30495L) < 0) {
            return;
        }
        String string = this.f30497Q[i11].toString();
        ListPreference listPreference = (ListPreference) m15511g();
        listPreference.m1642a(string);
        listPreference.m1633I(string);
    }

    @Override // p303m5.AbstractDialogInterfaceOnClickListenerC7188s
    /* JADX INFO: renamed from: j */
    public final void mo15509j(C0099k c0099k) {
        CharSequence[] charSequenceArr = this.f30496M;
        int i11 = this.f30495L;
        DialogInterfaceOnClickListenerC7174h dialogInterfaceOnClickListenerC7174h = new DialogInterfaceOnClickListenerC7174h(this);
        C5936f c5936f = (C5936f) c0099k.f268c;
        c5936f.f26606m = charSequenceArr;
        c5936f.f26608o = dialogInterfaceOnClickListenerC7174h;
        c5936f.f26613t = i11;
        c5936f.f26612s = true;
        c5936f.f26600g = null;
        c5936f.f26601h = null;
    }

    @Override // p303m5.AbstractDialogInterfaceOnClickListenerC7188s, androidx.fragment.app.DialogInterfaceOnCancelListenerC0499u, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.f30495L = bundle.getInt("ListPreferenceDialogFragment.index", 0);
            this.f30496M = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entries");
            this.f30497Q = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entryValues");
            return;
        }
        ListPreference listPreference = (ListPreference) m15511g();
        if (listPreference.f2533W2 == null || listPreference.f2534X2 == null) {
            throw new IllegalStateException("ListPreference requires an entries array and an entryValues array.");
        }
        this.f30495L = listPreference.m1631G(listPreference.f2535Y2);
        this.f30496M = listPreference.f2533W2;
        this.f30497Q = listPreference.f2534X2;
    }

    @Override // p303m5.AbstractDialogInterfaceOnClickListenerC7188s, androidx.fragment.app.DialogInterfaceOnCancelListenerC0499u, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("ListPreferenceDialogFragment.index", this.f30495L);
        bundle.putCharSequenceArray("ListPreferenceDialogFragment.entries", this.f30496M);
        bundle.putCharSequenceArray("ListPreferenceDialogFragment.entryValues", this.f30497Q);
    }
}
