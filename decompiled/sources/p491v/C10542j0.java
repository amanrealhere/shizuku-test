package p491v;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.AppCompatSpinner;

/* JADX INFO: renamed from: v.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class C10542j0 implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C10547k0 f42085a;

    public C10542j0(C10547k0 c10547k0) {
        this.f42085a = c10547k0;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i11, long j11) {
        C10547k0 c10547k0 = this.f42085a;
        AppCompatSpinner appCompatSpinner = c10547k0.f42097z2;
        appCompatSpinner.setSelection(i11);
        if (appCompatSpinner.getOnItemClickListener() != null) {
            appCompatSpinner.performItemClick(view, i11, c10547k0.f42095x2.getItemId(i11));
        }
        c10547k0.dismiss();
    }
}
