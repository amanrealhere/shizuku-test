package p219ii;

import android.widget.LinearLayout;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.view.CapsuleScrollView;
import com.samsung.android.app.smartcapture.aiassist.view.PreInteractionView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: ii.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5678c implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25818a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ PreInteractionView f25819b;

    public /* synthetic */ C5678c(PreInteractionView preInteractionView, int i11) {
        this.f25818a = i11;
        this.f25819b = preInteractionView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i11 = this.f25818a;
        Unit unit = Unit.f28134a;
        PreInteractionView preInteractionView = this.f25819b;
        switch (i11) {
            case 0:
                Function0 function0 = preInteractionView.f12777t2;
                if (function0 != null) {
                    function0.invoke();
                }
                return unit;
            case 1:
                int i12 = PreInteractionView.f12752v2;
                return (LinearLayout) preInteractionView.findViewById(R.id.capsule_parent);
            case 2:
                return PreInteractionView.m6154b(preInteractionView);
            case 3:
                int i13 = PreInteractionView.f12752v2;
                return (CapsuleScrollView) preInteractionView.findViewById(R.id.contextual_action);
            default:
                PreInteractionView.m6155c(preInteractionView);
                return unit;
        }
    }
}
