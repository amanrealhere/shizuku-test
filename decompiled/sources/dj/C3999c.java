package dj;

import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper;
import com.samsung.android.app.smartcapture.aiassist.controller.selectiontype.NextObjectSelectionTypeFactory;
import com.samsung.android.app.smartcapture.aiassist.controller.selectiontype.TapObjectSelectionTypeFactory;
import com.samsung.android.app.smartcapture.solution.model.NamedTextEntity;
import com.samsung.android.app.smartcapture.solution.model.OnScreenEntity;
import com.samsung.android.app.smartcapture.solution.model.TableCell;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.CouponExtractorKO;
import com.samsung.android.vexfwk.sdk.imagetagger.C3247b;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;

/* JADX INFO: renamed from: dj.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3999c implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20766a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ArrayList f20767b;

    public /* synthetic */ C3999c(int i11, ArrayList arrayList) {
        this.f20766a = i11;
        this.f20767b = arrayList;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i11 = this.f20766a;
        Unit unit = Unit.f28134a;
        boolean z9 = true;
        ArrayList<TableCell> arrayList = this.f20767b;
        switch (i11) {
            case 0:
                TextExtractionDrawHelper it = (TextExtractionDrawHelper) obj;
                AbstractC6405j.m14278f(it, "it");
                it.selectWordsByPoints(arrayList);
                return unit;
            case 1:
                TextExtractionDrawHelper it2 = (TextExtractionDrawHelper) obj;
                AbstractC6405j.m14278f(it2, "it");
                it2.setBarcodeList(arrayList);
                return unit;
            case 2:
                int iIntValue = ((Integer) obj).intValue();
                int i12 = CouponExtractorKO.f17345f;
                return AbstractC7332o.m15727O(this.f20767b, " ", null, null, new C3247b(iIntValue, 5), 30);
            case 3:
                OnScreenEntity target = (OnScreenEntity) obj;
                float f11 = NextObjectSelectionTypeFactory.f11753o;
                AbstractC6405j.m14278f(target, "target");
                if (!(target instanceof NamedTextEntity) || arrayList.size() <= 1 || arrayList.isEmpty()) {
                    z9 = false;
                } else {
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        if (!(((OnScreenEntity) it3.next()) instanceof NamedTextEntity)) {
                        }
                    }
                    z9 = false;
                }
                return Boolean.valueOf(z9);
            case 4:
                OnScreenEntity target2 = (OnScreenEntity) obj;
                int i13 = TapObjectSelectionTypeFactory.f11758o;
                AbstractC6405j.m14278f(target2, "target");
                if (!(target2 instanceof NamedTextEntity) || arrayList.size() <= 1 || arrayList.isEmpty()) {
                    z9 = false;
                } else {
                    Iterator it4 = arrayList.iterator();
                    while (it4.hasNext()) {
                        if (!(((OnScreenEntity) it4.next()) instanceof NamedTextEntity)) {
                        }
                    }
                    z9 = false;
                }
                return Boolean.valueOf(z9);
            case 5:
                int iIntValue2 = ((Integer) obj).intValue();
                if (arrayList.isEmpty()) {
                    z9 = false;
                } else {
                    for (TableCell tableCell : arrayList) {
                        int i14 = tableCell.f16732b;
                        if (iIntValue2 >= tableCell.f16736f + i14 || i14 > iIntValue2) {
                        }
                    }
                    z9 = false;
                }
                return Boolean.valueOf(z9);
            default:
                int iIntValue3 = ((Integer) obj).intValue();
                if (arrayList.isEmpty()) {
                    z9 = false;
                } else {
                    for (TableCell tableCell2 : arrayList) {
                        int i15 = tableCell2.f16733c;
                        if (iIntValue3 >= tableCell2.f16737g + i15 || i15 > iIntValue3) {
                        }
                    }
                    z9 = false;
                }
                return Boolean.valueOf(z9);
        }
    }
}
