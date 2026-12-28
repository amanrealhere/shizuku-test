package p261kb;

import android.database.DataSetObserver;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import p491v.C10618y1;

/* JADX INFO: renamed from: kb.g */
/* JADX INFO: loaded from: classes.dex */
public final class C6347g extends DataSetObserver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f27980a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f27981b;

    public /* synthetic */ C6347g(int i11, Object obj) {
        this.f27980a = i11;
        this.f27981b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        switch (this.f27980a) {
            case 0:
                ((TabLayout) this.f27981b).m3761x();
                break;
            case 1:
                ((ViewPager) this.f27981b).m2104e();
                break;
            default:
                C10618y1 c10618y1 = (C10618y1) this.f27981b;
                if (c10618y1.f42406r2.isShowing()) {
                    c10618y1.show();
                }
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        switch (this.f27980a) {
            case 0:
                ((TabLayout) this.f27981b).m3761x();
                break;
            case 1:
                ((ViewPager) this.f27981b).m2104e();
                break;
            default:
                ((C10618y1) this.f27981b).dismiss();
                break;
        }
    }
}
