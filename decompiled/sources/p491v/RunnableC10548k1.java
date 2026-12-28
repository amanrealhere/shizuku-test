package p491v;

import android.graphics.drawable.Animatable;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.SearchView$SearchAutoComplete;
import androidx.appcompat.widget.SeslProgressBar;
import androidx.appcompat.widget.Toolbar;

/* JADX INFO: renamed from: v.k1 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC10548k1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42098a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f42099b;

    public /* synthetic */ RunnableC10548k1(int i11, Object obj) {
        this.f42098a = i11;
        this.f42099b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f42098a) {
            case 0:
                C10553l1 c10553l1 = (C10553l1) this.f42099b;
                c10553l1.f42160o2 = null;
                c10553l1.drawableStateChanged();
                break;
            case 1:
                SearchView$SearchAutoComplete searchView$SearchAutoComplete = (SearchView$SearchAutoComplete) this.f42099b;
                if (!searchView$SearchAutoComplete.f1029s && searchView$SearchAutoComplete.f1027e) {
                    ((InputMethodManager) searchView$SearchAutoComplete.getContext().getSystemService("input_method")).showSoftInput(searchView$SearchAutoComplete, 0);
                    searchView$SearchAutoComplete.f1027e = false;
                    break;
                }
                break;
            case 2:
                SeslProgressBar seslProgressBar = (SeslProgressBar) ((C10624z2) this.f42099b).f42431a.get();
                if (seslProgressBar != null && seslProgressBar.f1039C2 && seslProgressBar.f1085p2 && seslProgressBar.isShown() && seslProgressBar.getWindowVisibility() == 0 && seslProgressBar.isAttachedToWindow() && (seslProgressBar.f1045H2 instanceof Animatable)) {
                    seslProgressBar.f1057Q2 = true;
                    seslProgressBar.invalidate();
                }
                break;
            default:
                ((Toolbar) this.f42099b).m731z();
                break;
        }
    }
}
