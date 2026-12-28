package p303m5;

import android.view.View;
import android.widget.AdapterView;
import androidx.preference.DropDownPreference;

/* JADX INFO: renamed from: m5.c */
/* JADX INFO: loaded from: classes.dex */
public final class C7164c implements AdapterView.OnItemSelectedListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ DropDownPreference f30453a;

    public C7164c(DropDownPreference dropDownPreference) {
        this.f30453a = dropDownPreference;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i11, long j11) {
        if (i11 >= 0) {
            DropDownPreference dropDownPreference = this.f30453a;
            String string = dropDownPreference.f2534X2[i11].toString();
            if (string.equals(dropDownPreference.f2535Y2)) {
                return;
            }
            dropDownPreference.m1642a(string);
            dropDownPreference.m1633I(string);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
