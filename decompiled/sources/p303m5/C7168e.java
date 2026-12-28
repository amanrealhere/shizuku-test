package p303m5;

import android.R;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import androidx.preference.EditTextPreference;
import p012ab.RunnableC0209u;

/* JADX INFO: renamed from: m5.e */
/* JADX INFO: loaded from: classes.dex */
public class C7168e extends AbstractDialogInterfaceOnClickListenerC7188s {

    /* JADX INFO: renamed from: L */
    public EditText f30466L;

    /* JADX INFO: renamed from: M */
    public CharSequence f30467M;

    /* JADX INFO: renamed from: Q */
    public final RunnableC0209u f30468Q = new RunnableC0209u(25, this);

    /* JADX INFO: renamed from: X */
    public long f30469X = -1;

    @Override // p303m5.AbstractDialogInterfaceOnClickListenerC7188s
    /* JADX INFO: renamed from: h */
    public final void mo15506h(View view) {
        super.mo15506h(view);
        EditText editText = (EditText) view.findViewById(R.id.edit);
        this.f30466L = editText;
        if (editText == null) {
            throw new IllegalStateException("Dialog view must contain an EditText with id @android:id/edit");
        }
        editText.requestFocus();
        this.f30466L.setText(this.f30467M);
        EditText editText2 = this.f30466L;
        editText2.setSelection(editText2.getText().length());
        ((EditTextPreference) m15511g()).getClass();
    }

    @Override // p303m5.AbstractDialogInterfaceOnClickListenerC7188s
    /* JADX INFO: renamed from: i */
    public final void mo15507i(boolean z9) {
        if (z9) {
            String string = this.f30466L.getText().toString();
            EditTextPreference editTextPreference = (EditTextPreference) m15511g();
            editTextPreference.m1642a(string);
            editTextPreference.m1626G(string);
        }
    }

    @Override // p303m5.AbstractDialogInterfaceOnClickListenerC7188s, androidx.fragment.app.DialogInterfaceOnCancelListenerC0499u, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            this.f30467M = ((EditTextPreference) m15511g()).f2532W2;
        } else {
            this.f30467M = bundle.getCharSequence("EditTextPreferenceDialogFragment.text");
        }
    }

    @Override // p303m5.AbstractDialogInterfaceOnClickListenerC7188s, androidx.fragment.app.DialogInterfaceOnCancelListenerC0499u, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putCharSequence("EditTextPreferenceDialogFragment.text", this.f30467M);
    }
}
