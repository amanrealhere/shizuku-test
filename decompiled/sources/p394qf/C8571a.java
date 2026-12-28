package p394qf;

import com.samsung.android.app.sdk.deepsky.classifier.TextClassifierExtraUtils;
import java.util.ArrayList;
import java.util.function.Function;

/* JADX INFO: renamed from: qf.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C8571a implements Function {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36197a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f36198b;

    public /* synthetic */ C8571a(int i11, int i12) {
        this.f36197a = i12;
        this.f36198b = i11;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i11 = this.f36197a;
        int i12 = this.f36198b;
        switch (i11) {
            case 0:
                return TextClassifierExtraUtils.lambda$getEntityIndex$5(i12, (int[]) obj);
            default:
                return TextClassifierExtraUtils.lambda$getEntityExtras$8(i12, (ArrayList) obj);
        }
    }
}
