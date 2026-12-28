package p303m5;

import android.content.res.Configuration;
import android.view.ViewTreeObserver;
import androidx.preference.Preference;
import androidx.preference.SwitchPreferenceCompat;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: m5.t */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC7189t implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC7191v f30516a;

    public ViewTreeObserverOnPreDrawListenerC7189t(AbstractC7191v abstractC7191v) {
        this.f30516a = abstractC7191v;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        AbstractC7191v abstractC7191v = this.f30516a;
        RecyclerView recyclerView = abstractC7191v.f30531c;
        if (recyclerView != null) {
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            Configuration configuration = abstractC7191v.getResources().getConfiguration();
            int i11 = configuration.screenWidthDp;
            int i12 = ((i11 > 320 || configuration.fontScale < 1.1f) && (i11 >= 411 || configuration.fontScale < 1.3f)) ? 2 : 1;
            if (adapter instanceof C7195z) {
                C7195z c7195z = (C7195z) adapter;
                if (i12 != abstractC7191v.f30525V1 || (i12 == 1 && (abstractC7191v.f30528Z != i11 || c7195z.getListWidth() == 0))) {
                    abstractC7191v.f30525V1 = i12;
                    for (int i13 = 0; i13 < c7195z.getItemCount(); i13++) {
                        Preference item = c7195z.getItem(i13);
                        if (item != null && c7195z.isSwitchLayout(item) && (item instanceof SwitchPreferenceCompat)) {
                            adapter.notifyItemChanged(i13);
                        }
                    }
                }
            }
            abstractC7191v.f30528Z = configuration.screenWidthDp;
            abstractC7191v.f30531c.getViewTreeObserver().removeOnPreDrawListener(this);
            abstractC7191v.f30527Y = null;
        }
        return false;
    }
}
