package lb;

import android.text.Editable;
import android.text.TextWatcher;

/* JADX INFO: renamed from: lb.j */
/* JADX INFO: loaded from: classes.dex */
public final class C6677j implements TextWatcher {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C6679l f29145a;

    public C6677j(C6679l c6679l) {
        this.f29145a = c6679l;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        this.f29145a.m14784a().mo14763a();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        this.f29145a.m14784a().mo14797b();
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
    }
}
