package lk;

import com.samsung.android.app.smartcapture.smartselect.preview.textextraction.ShapePreviewTextExtractionDelegate;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import p021ay.AbstractC0878d0;

/* JADX INFO: renamed from: lk.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6746a implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f29356a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ShapePreviewTextExtractionDelegate f29357b;

    public /* synthetic */ C6746a(ShapePreviewTextExtractionDelegate shapePreviewTextExtractionDelegate, int i11) {
        this.f29356a = i11;
        this.f29357b = shapePreviewTextExtractionDelegate;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i11 = this.f29356a;
        Unit unit = Unit.f28134a;
        ShapePreviewTextExtractionDelegate shapePreviewTextExtractionDelegate = this.f29357b;
        switch (i11) {
            case 0:
                int i12 = ShapePreviewTextExtractionDelegate.f16116f;
                shapePreviewTextExtractionDelegate.m7744c();
                break;
            default:
                AbstractC0878d0.m2368j(shapePreviewTextExtractionDelegate.f16118b, null);
                break;
        }
        return unit;
    }
}
