package p228j;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: renamed from: j.d */
/* JADX INFO: loaded from: classes.dex */
public final class C5932d implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5942i f26572a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5936f f26573b;

    public C5932d(C5936f c5936f, C5942i c5942i) {
        this.f26573b = c5936f;
        this.f26572a = c5942i;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i11, long j11) {
        C5936f c5936f = this.f26573b;
        DialogInterface.OnClickListener onClickListener = c5936f.f26608o;
        C5942i c5942i = this.f26572a;
        onClickListener.onClick(c5942i.f26686b, i11);
        if (c5936f.f26612s) {
            return;
        }
        c5942i.f26686b.dismiss();
    }
}
