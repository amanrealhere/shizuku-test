package p491v;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.appcompat.widget.AppCompatSpinner;
import p005a4.C0099k;
import p228j.C5936f;
import p228j.DialogInterfaceC5952n;

/* JADX INFO: renamed from: v.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class DialogInterfaceOnClickListenerC10532h0 implements InterfaceC10557m0, DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    public DialogInterfaceC5952n f42063a;

    /* JADX INFO: renamed from: b */
    public C10537i0 f42064b;

    /* JADX INFO: renamed from: c */
    public CharSequence f42065c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AppCompatSpinner f42066d;

    public DialogInterfaceOnClickListenerC10532h0(AppCompatSpinner appCompatSpinner) {
        this.f42066d = appCompatSpinner;
    }

    @Override // p491v.InterfaceC10557m0
    /* JADX INFO: renamed from: a */
    public final int mo19810a() {
        return 0;
    }

    @Override // p491v.InterfaceC10557m0
    /* JADX INFO: renamed from: b */
    public final void mo19811b(int i11) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // p491v.InterfaceC10557m0
    /* JADX INFO: renamed from: c */
    public final CharSequence mo19812c() {
        return this.f42065c;
    }

    @Override // p491v.InterfaceC10557m0
    public final void dismiss() {
        DialogInterfaceC5952n dialogInterfaceC5952n = this.f42063a;
        if (dialogInterfaceC5952n != null) {
            dialogInterfaceC5952n.dismiss();
            this.f42063a = null;
        }
    }

    @Override // p491v.InterfaceC10557m0
    /* JADX INFO: renamed from: e */
    public final Drawable mo19813e() {
        return null;
    }

    @Override // p491v.InterfaceC10557m0
    /* JADX INFO: renamed from: f */
    public final void mo19814f(CharSequence charSequence) {
        this.f42065c = charSequence;
    }

    @Override // p491v.InterfaceC10557m0
    /* JADX INFO: renamed from: g */
    public final void mo19815g(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override // p491v.InterfaceC10557m0
    /* JADX INFO: renamed from: h */
    public final void mo19816h(int i11) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // p491v.InterfaceC10557m0
    public final boolean isShowing() {
        DialogInterfaceC5952n dialogInterfaceC5952n = this.f42063a;
        if (dialogInterfaceC5952n != null) {
            return dialogInterfaceC5952n.isShowing();
        }
        return false;
    }

    @Override // p491v.InterfaceC10557m0
    /* JADX INFO: renamed from: j */
    public final void mo19817j(int i11) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override // p491v.InterfaceC10557m0
    /* JADX INFO: renamed from: k */
    public final void mo19818k(int i11, int i12) {
        if (this.f42064b == null) {
            return;
        }
        AppCompatSpinner appCompatSpinner = this.f42066d;
        C0099k c0099k = new C0099k(appCompatSpinner.getPopupContext());
        C5936f c5936f = (C5936f) c0099k.f268c;
        CharSequence charSequence = this.f42065c;
        if (charSequence != null) {
            c5936f.f26597d = charSequence;
        }
        C10537i0 c10537i0 = this.f42064b;
        int selectedItemPosition = appCompatSpinner.getSelectedItemPosition();
        c5936f.f26607n = c10537i0;
        c5936f.f26608o = this;
        c5936f.f26613t = selectedItemPosition;
        c5936f.f26612s = true;
        DialogInterfaceC5952n dialogInterfaceC5952nM322s = c0099k.m322s();
        this.f42063a = dialogInterfaceC5952nM322s;
        AlertController$RecycleListView alertController$RecycleListView = dialogInterfaceC5952nM322s.f26732a.f26690f;
        alertController$RecycleListView.setTextDirection(i11);
        alertController$RecycleListView.setTextAlignment(i12);
        this.f42063a.show();
    }

    @Override // p491v.InterfaceC10557m0
    /* JADX INFO: renamed from: l */
    public final int mo19819l() {
        return 0;
    }

    @Override // p491v.InterfaceC10557m0
    /* JADX INFO: renamed from: n */
    public final void mo19820n(ListAdapter listAdapter) {
        this.f42064b = (C10537i0) listAdapter;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i11) {
        AppCompatSpinner appCompatSpinner = this.f42066d;
        appCompatSpinner.setSelection(i11);
        if (appCompatSpinner.getOnItemClickListener() != null) {
            appCompatSpinner.performItemClick(null, i11, this.f42064b.getItemId(i11));
        }
        dismiss();
    }
}
