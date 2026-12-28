package p303m5;

import android.R;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0499u;
import androidx.lifecycle.LifecycleOwner;
import androidx.preference.DialogPreference;
import p005a4.C0099k;
import p228j.C5936f;
import p228j.DialogInterfaceC5952n;

/* JADX INFO: renamed from: m5.s */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractDialogInterfaceOnClickListenerC7188s extends DialogInterfaceOnCancelListenerC0499u implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: H */
    public int f30508H;

    /* JADX INFO: renamed from: a */
    public DialogPreference f30509a;

    /* JADX INFO: renamed from: b */
    public CharSequence f30510b;

    /* JADX INFO: renamed from: c */
    public CharSequence f30511c;

    /* JADX INFO: renamed from: d */
    public CharSequence f30512d;

    /* JADX INFO: renamed from: e */
    public CharSequence f30513e;

    /* JADX INFO: renamed from: f */
    public int f30514f;

    /* JADX INFO: renamed from: s */
    public BitmapDrawable f30515s;

    /* JADX INFO: renamed from: g */
    public final DialogPreference m15511g() {
        if (this.f30509a == null) {
            this.f30509a = (DialogPreference) ((AbstractC7191v) ((InterfaceC7162b) getTargetFragment())).m15513f(requireArguments().getString("key"));
        }
        return this.f30509a;
    }

    /* JADX INFO: renamed from: h */
    public void mo15506h(View view) {
        int i11;
        View viewFindViewById = view.findViewById(R.id.message);
        if (viewFindViewById != null) {
            CharSequence charSequence = this.f30513e;
            if (TextUtils.isEmpty(charSequence)) {
                i11 = 8;
            } else {
                if (viewFindViewById instanceof TextView) {
                    ((TextView) viewFindViewById).setText(charSequence);
                }
                i11 = 0;
            }
            if (viewFindViewById.getVisibility() != i11) {
                viewFindViewById.setVisibility(i11);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public abstract void mo15507i(boolean z9);

    /* JADX INFO: renamed from: j */
    public void mo15509j(C0099k c0099k) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i11) {
        this.f30508H = i11;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0499u, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LifecycleOwner targetFragment = getTargetFragment();
        if (!(targetFragment instanceof InterfaceC7162b)) {
            throw new IllegalStateException("Target fragment must implement TargetFragment interface");
        }
        InterfaceC7162b interfaceC7162b = (InterfaceC7162b) targetFragment;
        String string = requireArguments().getString("key");
        if (bundle != null) {
            this.f30510b = bundle.getCharSequence("PreferenceDialogFragment.title");
            this.f30511c = bundle.getCharSequence("PreferenceDialogFragment.positiveText");
            this.f30512d = bundle.getCharSequence("PreferenceDialogFragment.negativeText");
            this.f30513e = bundle.getCharSequence("PreferenceDialogFragment.message");
            this.f30514f = bundle.getInt("PreferenceDialogFragment.layout", 0);
            Bitmap bitmap = (Bitmap) bundle.getParcelable("PreferenceDialogFragment.icon");
            if (bitmap != null) {
                this.f30515s = new BitmapDrawable(getResources(), bitmap);
                return;
            }
            return;
        }
        DialogPreference dialogPreference = (DialogPreference) ((AbstractC7191v) interfaceC7162b).m15513f(string);
        this.f30509a = dialogPreference;
        this.f30510b = dialogPreference.f2523Q2;
        this.f30511c = dialogPreference.f2526T2;
        this.f30512d = dialogPreference.f2527U2;
        this.f30513e = dialogPreference.f2524R2;
        this.f30514f = dialogPreference.f2528V2;
        Drawable drawable = dialogPreference.f2525S2;
        if (drawable == null || (drawable instanceof BitmapDrawable)) {
            this.f30515s = (BitmapDrawable) drawable;
            return;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        this.f30515s = new BitmapDrawable(getResources(), bitmapCreateBitmap);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0499u
    public final Dialog onCreateDialog(Bundle bundle) {
        this.f30508H = -2;
        C0099k c0099k = new C0099k(requireContext());
        CharSequence charSequence = this.f30510b;
        C5936f c5936f = (C5936f) c0099k.f268c;
        c5936f.f26597d = charSequence;
        c5936f.f26596c = this.f30515s;
        c5936f.f26600g = this.f30511c;
        c5936f.f26601h = this;
        c5936f.f26602i = this.f30512d;
        c5936f.f26603j = this;
        requireContext();
        int i11 = this.f30514f;
        View viewInflate = i11 != 0 ? getLayoutInflater().inflate(i11, (ViewGroup) null) : null;
        if (viewInflate != null) {
            mo15506h(viewInflate);
            c5936f.f26609p = viewInflate;
        } else {
            c5936f.f26599f = this.f30513e;
        }
        mo15509j(c0099k);
        DialogInterfaceC5952n dialogInterfaceC5952nM322s = c0099k.m322s();
        if (this instanceof C7168e) {
            AbstractC7187r.m15510a(dialogInterfaceC5952nM322s.getWindow());
        }
        return dialogInterfaceC5952nM322s;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0499u, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        mo15507i(this.f30508H == -1);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0499u, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putCharSequence("PreferenceDialogFragment.title", this.f30510b);
        bundle.putCharSequence("PreferenceDialogFragment.positiveText", this.f30511c);
        bundle.putCharSequence("PreferenceDialogFragment.negativeText", this.f30512d);
        bundle.putCharSequence("PreferenceDialogFragment.message", this.f30513e);
        bundle.putInt("PreferenceDialogFragment.layout", this.f30514f);
        BitmapDrawable bitmapDrawable = this.f30515s;
        if (bitmapDrawable != null) {
            bundle.putParcelable("PreferenceDialogFragment.icon", bitmapDrawable.getBitmap());
        }
    }
}
