package tj;

import com.samsung.android.app.smartcapture.screenshot.CaptureTextExtractionActivity;
import com.samsung.android.app.smartcapture.screenshot.MainUiViewForStandAlone;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import java.util.List;
import java.util.function.Predicate;

/* JADX INFO: renamed from: tj.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9797b implements Predicate {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40207a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ List f40208b;

    public /* synthetic */ C9797b(int i11, List list) {
        this.f40207a = i11;
        this.f40208b = list;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i11 = this.f40207a;
        List list = this.f40208b;
        MultimodalEntity multimodalEntity = (MultimodalEntity) obj;
        switch (i11) {
            case 0:
                int i12 = CaptureTextExtractionActivity.f14650R2;
                break;
            case 1:
                int i13 = MainUiViewForStandAlone.f14724b3;
                break;
            default:
                int i14 = MainUiViewForStandAlone.f14724b3;
                break;
        }
        return list.contains(multimodalEntity.f16688c);
    }
}
