package p278l5;

import android.util.SparseArray;
import androidx.picker.widget.SeslDatePicker;
import java.util.Calendar;
import p368p6.AbstractC8175a;

/* JADX INFO: renamed from: l5.e */
/* JADX INFO: loaded from: classes.dex */
public final class C6586e extends AbstractC8175a {

    /* JADX INFO: renamed from: c */
    public final SparseArray f28765c = new SparseArray();

    /* JADX INFO: renamed from: d */
    public Calendar f28766d = null;

    /* JADX INFO: renamed from: e */
    public Calendar f28767e = null;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ SeslDatePicker f28768f;

    public C6586e(SeslDatePicker seslDatePicker) {
        this.f28768f = seslDatePicker;
    }

    @Override // p368p6.AbstractC8175a
    /* JADX INFO: renamed from: c */
    public final int mo14649c() {
        SeslDatePicker seslDatePicker = this.f28768f;
        int maxYear = ((seslDatePicker.getMaxYear() - seslDatePicker.getMinYear()) * 12) + (seslDatePicker.getMaxMonth() - seslDatePicker.getMinMonth()) + 1;
        seslDatePicker.f2317F2 = maxYear;
        return maxYear;
    }
}
