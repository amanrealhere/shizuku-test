package dj;

import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.smartcapture.baseutil.textextraction.OcrDataUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.AbstractC7337t;

/* JADX INFO: renamed from: dj.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3997a implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ double f20763a;

    public /* synthetic */ C3997a(double d11) {
        this.f20763a = d11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        OcrData.BlockInfo it = (OcrData.BlockInfo) obj;
        OcrDataUtils ocrDataUtils = OcrDataUtils.f13439a;
        AbstractC6405j.m14278f(it, "it");
        OcrDataUtils.f13439a.getClass();
        List<OcrData.LineInfo> lineList = it.getLineList();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it2 = lineList.iterator();
        while (it2.hasNext()) {
            AbstractC7337t.m15788r(arrayList, ((OcrData.LineInfo) it2.next()).getWordList());
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            AbstractC7337t.m15788r(arrayList2, ((OcrData.WordInfo) it3.next()).getCharList());
        }
        ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(arrayList2, 10));
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            arrayList3.add(Integer.valueOf(((OcrData.CharInfo) it4.next()).getRect().height()));
        }
        return Boolean.valueOf(AbstractC7332o.m15769z(arrayList3) < this.f20763a);
    }
}
