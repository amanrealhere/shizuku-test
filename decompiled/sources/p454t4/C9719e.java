package p454t4;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: t4.e */
/* JADX INFO: loaded from: classes.dex */
public final class C9719e extends AbstractC9721g {

    /* JADX INFO: renamed from: b */
    public final ViewGroup f40102b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9719e(Fragment fragment, ViewGroup viewGroup, int i11) {
        super(fragment, "Attempting to use <fragment> tag to add fragment " + fragment + " to container " + viewGroup);
        switch (i11) {
            case 1:
                AbstractC6405j.m14278f(fragment, "fragment");
                super(fragment, "Attempting to add fragment " + fragment + " to container " + viewGroup + " which is not a FragmentContainerView");
                this.f40102b = viewGroup;
                break;
            default:
                this.f40102b = viewGroup;
                break;
        }
    }
}
