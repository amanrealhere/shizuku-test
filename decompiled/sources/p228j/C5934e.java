package p228j;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.app.AlertController$RecycleListView;

/* JADX INFO: renamed from: j.e */
/* JADX INFO: loaded from: classes.dex */
public final class C5934e implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AlertController$RecycleListView f26575a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5942i f26576b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5936f f26577c;

    public C5934e(C5936f c5936f, AlertController$RecycleListView alertController$RecycleListView, C5942i c5942i) {
        this.f26577c = c5936f;
        this.f26575a = alertController$RecycleListView;
        this.f26576b = c5942i;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i11, long j11) {
        C5936f c5936f = this.f26577c;
        boolean[] zArr = c5936f.f26610q;
        AlertController$RecycleListView alertController$RecycleListView = this.f26575a;
        if (zArr != null) {
            zArr[i11] = alertController$RecycleListView.isItemChecked(i11);
        }
        c5936f.f26614u.onClick(this.f26576b.f26686b, i11, alertController$RecycleListView.isItemChecked(i11));
    }
}
