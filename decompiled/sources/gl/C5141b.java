package gl;

import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.entropic.XorFilterHelper;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.function.Supplier;

/* JADX INFO: renamed from: gl.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5141b implements Supplier {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24084a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f24085b;

    public /* synthetic */ C5141b(String str, int i11) {
        this.f24084a = i11;
        this.f24085b = str;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        int i11 = this.f24084a;
        String str = this.f24085b;
        switch (i11) {
            case 0:
                XorFilterHelper xorFilterHelper = XorFilterHelper.f17456b;
                try {
                    return new FileInputStream(str);
                } catch (FileNotFoundException e2) {
                    throw new RuntimeException(e2);
                }
            default:
                return AbstractC2834b.m8492i("[check] : ", str);
        }
    }
}
