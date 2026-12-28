package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier;

import ag.C0255a;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.model.BarcodeEntity;
import com.samsung.android.app.smartcapture.solution.model.Classification;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.BoardingPassRule;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.ClassificationRule;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.LanguageCode;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.SolutionConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7325h0;
import p004a3.AbstractC0073a;
import p534wx.AbstractC11564l;
import p566xx.AbstractC12165o;
import p566xx.C12163m;
import p566xx.EnumC12164n;
import p610zc.C13113q;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/BoardingpassClassifier;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/Classifier;", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class BoardingpassClassifier implements Classifier {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f17167c = 0;

    /* JADX INFO: renamed from: a */
    public final SolutionConfig f17168a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f17169b;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/BoardingpassClassifier$Companion;", "", "<init>", "()V", "TAG", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public BoardingpassClassifier(SolutionConfig configuration) {
        AbstractC6405j.m14278f(configuration, "configuration");
        this.f17168a = configuration;
        Logger.f13199a.getClass();
        this.f17169b = Logger.Companion.m6513b("BoardingpassClassifier");
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.Classifier
    /* JADX INFO: renamed from: a */
    public final List mo8109a(Context context, Bitmap bitmap, List collectedOnScreenEntityList, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext) {
        BoardingPassRule boardingPass;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(collectedOnScreenEntityList, "collectedOnScreenEntityList");
        ArrayList<BarcodeEntity> arrayList = new ArrayList();
        for (Object obj : collectedOnScreenEntityList) {
            if (obj instanceof BarcodeEntity) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (BarcodeEntity barcodeEntity : arrayList) {
            String str = barcodeEntity.f16650d;
            ClassificationRule classificationRule = (ClassificationRule) this.f17168a.getScreenClassificationConfig().getClassificationRules().getLanguageSpecificRule().get(LanguageCode.EN.getLanguage());
            MultimodalEntity multimodalEntity = null;
            String boardingPassPattern = (classificationRule == null || (boardingPass = classificationRule.getBoardingPass()) == null) ? null : boardingPass.getBoardingPassPattern();
            String strSubstring = str.substring(AbstractC12165o.m21646A(str, ":", 0, false, 6) + 1);
            AbstractC6405j.m14277e(strSubstring, "substring(...)");
            LoggerBase loggerBase = this.f17169b;
            loggerBase.m6514d(AbstractC0073a.m162n("isBoardingPass check ", (String) AbstractC12165o.m21661P(str, new String[]{":"}, 6).get(0), ": ", strSubstring), new Object[0]);
            C12163m c12163m = boardingPassPattern != null ? new C12163m(boardingPassPattern, AbstractC7325h0.m15659g(EnumC12164n.IGNORE_CASE)) : null;
            List listM20819l = c12163m != null ? AbstractC11564l.m20819l(AbstractC11564l.m20817j(C12163m.m21639c(c12163m, strSubstring), new C0255a(11))) : null;
            if (listM20819l == null || listM20819l.isEmpty()) {
                loggerBase.mo6511c("Not valid Boarding Pass", new Object[0]);
                loggerBase.mo6511c("BoardingPass not found", new Object[0]);
            } else {
                loggerBase.mo6511c(AbstractC8471a.m17546g(listM20819l.size(), "Barcode/QR found and value matched for Boarding Pass: ", " matches"), new Object[0]);
                Rect rect = barcodeEntity.f16647a;
                Classification classification = Classification.BOARDING_PASS;
                C13113q c13113q = new C13113q();
                c13113q.m22593y("Classification", "Boardingpass");
                C13113q c13113q2 = new C13113q();
                c13113q2.m22593y("QrCodeValue", barcodeEntity.f16650d);
                c13113q2.m22593y("QrCodeType", barcodeEntity.f16651e.name());
                c13113q.m22590v("Boardingpass", c13113q2);
                C13113q c13113q3 = new C13113q();
                c13113q3.m22593y("VALUE", barcodeEntity.f16650d);
                c13113q3.m22593y("TYPE", barcodeEntity.f16651e.name());
                c13113q3.m22593y("RECT", barcodeEntity.f16647a.flattenToString());
                c13113q.m22590v("BARCODE", c13113q3);
                multimodalEntity = new MultimodalEntity(rect, 0.0f, classification, false, c13113q, null, 426);
            }
            if (multimodalEntity != null) {
                arrayList2.add(multimodalEntity);
            }
        }
        return arrayList2;
    }
}
