package androidx.preference;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public final class PreferenceViewHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: A */
    public Integer f2600A;

    /* JADX INFO: renamed from: B */
    public int f2601B;

    /* JADX INFO: renamed from: C */
    public boolean f2602C;

    /* JADX INFO: renamed from: D */
    public boolean f2603D;

    /* JADX INFO: renamed from: v */
    public final Drawable f2604v;

    /* JADX INFO: renamed from: w */
    public final ColorStateList f2605w;

    /* JADX INFO: renamed from: x */
    public final SparseArray f2606x;

    /* JADX INFO: renamed from: y */
    public boolean f2607y;

    /* JADX INFO: renamed from: z */
    public boolean f2608z;

    public PreferenceViewHolder(View view) {
        super(view);
        SparseArray sparseArray = new SparseArray(4);
        this.f2606x = sparseArray;
        this.f2602C = false;
        this.f2603D = false;
        TextView textView = (TextView) view.findViewById(R.id.title);
        sparseArray.put(R.id.title, textView);
        sparseArray.put(R.id.summary, view.findViewById(R.id.summary));
        sparseArray.put(R.id.icon, view.findViewById(R.id.icon));
        sparseArray.put(com.samsung.android.app.smartcapture.R.id.icon_frame, view.findViewById(com.samsung.android.app.smartcapture.R.id.icon_frame));
        sparseArray.put(R.id.icon_frame, view.findViewById(R.id.icon_frame));
        this.f2604v = view.getBackground();
        if (textView != null) {
            this.f2605w = textView.getTextColors();
        }
    }

    /* JADX INFO: renamed from: q */
    public final View m1662q(int i11) {
        SparseArray sparseArray = this.f2606x;
        View view = (View) sparseArray.get(i11);
        if (view != null) {
            return view;
        }
        View viewFindViewById = this.f2861a.findViewById(i11);
        if (viewFindViewById != null) {
            sparseArray.put(i11, viewFindViewById);
        }
        return viewFindViewById;
    }
}
