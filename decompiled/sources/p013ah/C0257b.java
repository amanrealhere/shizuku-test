package p013ah;

import android.graphics.Rect;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper;
import com.samsung.android.app.smartcapture.solution.model.TableEntity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: ah.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0257b implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f757a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Rect f758b;

    public /* synthetic */ C0257b(int i11, Rect rect) {
        this.f757a = i11;
        this.f758b = rect;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f757a) {
            case 0:
                TableEntity it = (TableEntity) obj;
                AbstractC6405j.m14278f(it, "it");
                return it.m7910i(this.f758b);
            case 1:
                TableEntity it2 = (TableEntity) obj;
                AbstractC6405j.m14278f(it2, "it");
                return it2.m7909g(this.f758b);
            default:
                TextExtractionDrawHelper it3 = (TextExtractionDrawHelper) obj;
                AbstractC6405j.m14278f(it3, "it");
                it3.selectCharactersByRectByOverlap(this.f758b);
                return Unit.f28134a;
        }
    }
}
