package p228j;

import android.R;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;

/* JADX INFO: renamed from: j.c */
/* JADX INFO: loaded from: classes.dex */
public final class C5930c extends ArrayAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AlertController$RecycleListView f26567a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5936f f26568b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5930c(C5936f c5936f, ContextThemeWrapper contextThemeWrapper, int i11, CharSequence[] charSequenceArr, AlertController$RecycleListView alertController$RecycleListView) {
        super(contextThemeWrapper, i11, R.id.text1, charSequenceArr);
        this.f26568b = c5936f;
        this.f26567a = alertController$RecycleListView;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i11, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i11, view, viewGroup);
        boolean[] zArr = this.f26568b.f26610q;
        if (zArr != null && zArr[i11]) {
            this.f26567a.setItemChecked(i11, true);
        }
        return view2;
    }
}
