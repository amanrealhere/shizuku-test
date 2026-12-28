package dj;

import android.graphics.RectF;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: dj.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3998b implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20764a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ RectF f20765b;

    public /* synthetic */ C3998b(RectF rectF, int i11) {
        this.f20764a = i11;
        this.f20765b = rectF;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TextExtractionDrawHelper it = (TextExtractionDrawHelper) obj;
        switch (this.f20764a) {
            case 0:
                AbstractC6405j.m14278f(it, "it");
                it.updateTextSelection(this.f20765b);
                break;
            default:
                AbstractC6405j.m14278f(it, "it");
                it.setBitmapRect(this.f20765b);
                break;
        }
        return Unit.f28134a;
    }
}
