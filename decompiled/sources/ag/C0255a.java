package ag;

import com.samsung.android.app.sdk.deepsky.textextraction.entity.OcrEntityExtractor;
import com.samsung.android.app.sdk.deepsky.textextraction.onboarding.OnboardingPreferences;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.smartcapture.baseutil.textextraction.OcrDataUtils;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.ClassificationSolutionAdapter;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.BoardingpassClassifier;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.CouponClassifier;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.EventClassifier;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.MediaClassifier;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.MembershipClassifier;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.PlaceClassifier;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.ReservationClassifier;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.ShoppingClassifier;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.AbstractC6422a;
import mu.AbstractC7325h0;
import mu.AbstractC7332o;
import nu.C7660j;
import p113e6.InterfaceC4197a;
import p405qu.InterfaceC8701e;
import p566xx.C12161k;
import p566xx.InterfaceC12160j;

/* JADX INFO: renamed from: ag.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0255a implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f755a;

    public /* synthetic */ C0255a(int i11) {
        this.f755a = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i11 = this.f755a;
        Unit unit = Unit.f28134a;
        switch (i11) {
            case 0:
                return OcrEntityExtractor.toCharacterSequence$lambda$16((OcrEntityExtractor.Character) obj);
            case 1:
                return OcrEntityExtractor.toCharacterSequence$lambda$10((OcrEntityExtractor.Character) obj);
            case 2:
                MultimodalEntity it = (MultimodalEntity) obj;
                int i12 = ClassificationSolutionAdapter.f17067d;
                AbstractC6405j.m14278f(it, "it");
                return it.f16688c + ":" + it.f16687b;
            case 3:
                MultimodalEntity multimodalEntity = (MultimodalEntity) obj;
                return multimodalEntity.f16688c + ":" + multimodalEntity.f16687b;
            case 4:
                MultimodalEntity multimodalEntity2 = (MultimodalEntity) obj;
                return multimodalEntity2.f16688c + ":" + multimodalEntity2.f16687b;
            case 5:
                AbstractC6405j.m14278f((List) obj, "it");
                return unit;
            case 6:
                InterfaceC4197a it2 = (InterfaceC4197a) obj;
                AbstractC6405j.m14278f(it2, "it");
                return Boolean.valueOf(it2.step());
            case 7:
                InterfaceC4197a statement = (InterfaceC4197a) obj;
                AbstractC6405j.m14278f(statement, "statement");
                C7660j c7660j = new C7660j();
                while (statement.step()) {
                    c7660j.add(Integer.valueOf((int) statement.getLong(0)));
                }
                return AbstractC7325h0.m15653a(c7660j);
            case 8:
                AbstractC6405j.m14278f((byte[]) obj, "it");
                return unit;
            case 9:
                InterfaceC8701e interfaceC8701e = (InterfaceC8701e) obj;
                if (interfaceC8701e instanceof AbstractC6422a) {
                    return (AbstractC6422a) interfaceC8701e;
                }
                return null;
            case 10:
                return OnboardingPreferences.Companion.hashAccountId$lambda$0(((Byte) obj).byteValue());
            case 11:
                InterfaceC12160j it3 = (InterfaceC12160j) obj;
                int i13 = BoardingpassClassifier.f17167c;
                AbstractC6405j.m14278f(it3, "it");
                return ((C12161k) it3).m21637c();
            case 12:
                OcrData.BlockInfo it4 = (OcrData.BlockInfo) obj;
                List list = CouponClassifier.f17202d;
                AbstractC6405j.m14278f(it4, "it");
                OcrDataUtils.f13439a.getClass();
                return AbstractC7332o.m15727O(OcrDataUtils.m6709c(it4), "\n", null, null, new C0255a(13), 30);
            case 13:
                OcrDataUtils.Sentence it5 = (OcrDataUtils.Sentence) obj;
                List list2 = CouponClassifier.f17202d;
                AbstractC6405j.m14278f(it5, "it");
                return it5.f13440a;
            case 14:
                OcrDataUtils.Sentence it6 = (OcrDataUtils.Sentence) obj;
                int i14 = EventClassifier.f17208c;
                AbstractC6405j.m14278f(it6, "it");
                return it6.f13440a;
            case 15:
                OcrDataUtils.Sentence it7 = (OcrDataUtils.Sentence) obj;
                int i15 = EventClassifier.f17208c;
                AbstractC6405j.m14278f(it7, "it");
                return it7.f13440a;
            case 16:
                OcrDataUtils.Sentence it8 = (OcrDataUtils.Sentence) obj;
                int i16 = EventClassifier.f17208c;
                AbstractC6405j.m14278f(it8, "it");
                return it8.f13440a;
            case 17:
                OcrDataUtils.Sentence it9 = (OcrDataUtils.Sentence) obj;
                int i17 = EventClassifier.f17208c;
                AbstractC6405j.m14278f(it9, "it");
                return it9.f13440a;
            case 18:
                OcrData.WordInfo it10 = (OcrData.WordInfo) obj;
                List list3 = MediaClassifier.f17213b;
                AbstractC6405j.m14278f(it10, "it");
                return it10.toString();
            case 19:
                OcrData.BlockInfo it11 = (OcrData.BlockInfo) obj;
                int i18 = MembershipClassifier.f17217c;
                AbstractC6405j.m14278f(it11, "it");
                OcrDataUtils.f13439a.getClass();
                return AbstractC7332o.m15727O(OcrDataUtils.m6709c(it11), "\n", null, null, new C0255a(20), 30);
            case 20:
                OcrDataUtils.Sentence it12 = (OcrDataUtils.Sentence) obj;
                int i19 = MembershipClassifier.f17217c;
                AbstractC6405j.m14278f(it12, "it");
                return it12.f13440a;
            case 21:
                OcrDataUtils.Sentence it13 = (OcrDataUtils.Sentence) obj;
                int i21 = PlaceClassifier.f17231c;
                AbstractC6405j.m14278f(it13, "it");
                return it13.f13440a;
            case 22:
                OcrDataUtils.Sentence it14 = (OcrDataUtils.Sentence) obj;
                int i22 = ReservationClassifier.f17234c;
                AbstractC6405j.m14278f(it14, "it");
                return it14.f13440a;
            case 23:
                OcrDataUtils.Sentence it15 = (OcrDataUtils.Sentence) obj;
                int i23 = ReservationClassifier.f17234c;
                AbstractC6405j.m14278f(it15, "it");
                return it15.f13440a;
            case 24:
                OcrDataUtils.Sentence it16 = (OcrDataUtils.Sentence) obj;
                int i24 = ReservationClassifier.f17234c;
                AbstractC6405j.m14278f(it16, "it");
                return it16.f13440a;
            case 25:
                OcrDataUtils.Sentence it17 = (OcrDataUtils.Sentence) obj;
                int i25 = ReservationClassifier.f17234c;
                AbstractC6405j.m14278f(it17, "it");
                return it17.f13440a;
            case 26:
                OcrDataUtils.Sentence it18 = (OcrDataUtils.Sentence) obj;
                int i26 = ShoppingClassifier.f17237c;
                AbstractC6405j.m14278f(it18, "it");
                return it18.f13440a;
            case 27:
                return OcrData.joinToStringWithSeparator$lambda$9$lambda$8$lambda$7$lambda$6((OcrData.CharInfo) obj);
            case 28:
                return OcrData.toBlockStringList$lambda$5$lambda$4$lambda$3$lambda$2((OcrData.CharInfo) obj);
            default:
                return OcrData.BlockInfo.toString$lambda$1((OcrData.LineInfo) obj);
        }
    }
}
