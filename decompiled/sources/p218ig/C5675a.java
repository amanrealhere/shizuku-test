package p218ig;

import aq.C0731e;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.textselection.TextSelectionHelper;
import com.samsung.android.app.smartcapture.aiassist.contextual.ContextualLayoutManager;
import java.util.Comparator;
import kotlin.jvm.functions.Function1;
import p021ay.C0934w;
import p545x9.AbstractC11726g0;

/* JADX INFO: renamed from: ig.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5675a implements Comparator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25811a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f25812b;

    public /* synthetic */ C5675a(int i11, Object obj) {
        this.f25811a = i11;
        this.f25812b = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i11 = this.f25811a;
        Object obj3 = this.f25812b;
        switch (i11) {
            case 0:
                return TextSelectionHelper.findNearestLineInBlockLineByLine$lambda$50((C0731e) obj3, obj, obj2);
            case 1:
                for (Function1 function1 : (Function1[]) obj3) {
                    int iM21021b = AbstractC11726g0.m21021b((Comparable) function1.invoke(obj), (Comparable) function1.invoke(obj2));
                    if (iM21021b != 0) {
                        return iM21021b;
                    }
                }
                return 0;
            default:
                int i12 = ContextualLayoutManager.f10255e;
                return ((Number) ((C0934w) obj3).invoke(obj, obj2)).intValue();
        }
    }
}
