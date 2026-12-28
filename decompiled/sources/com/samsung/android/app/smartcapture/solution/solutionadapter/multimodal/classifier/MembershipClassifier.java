package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier;

import af.C0254l;
import ag.C0255a;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import androidx.room.C0624a0;
import au.C0784d;
import au.EnumC0781a;
import com.samsung.android.app.sdk.deepsky.textextraction.result.OcrData;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenMetaData;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.model.BarcodeEntity;
import com.samsung.android.app.smartcapture.solution.model.BarcodeType;
import com.samsung.android.app.smartcapture.solution.model.Classification;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.AppClassificationAllowList;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.ClassificationRule;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.LanguageCode;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.MembershipRule;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.SolutionConfig;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.MembershipClassifier;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.membership.MembershipExtractor;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.membership.MembershipExtractorDE;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.membership.MembershipExtractorEN;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.membership.MembershipExtractorES;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.membership.MembershipExtractorFR;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.membership.MembershipExtractorFactory;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.membership.MembershipExtractorIT;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.membership.MembershipExtractorJA;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.membership.MembershipExtractorKO;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.membership.MembershipExtractorPT;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.model.TextInfo;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.util.AppClassificationUtil;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.util.TextBlockUtil;
import com.samsung.android.app.smartcapture.solution.util.BitmapUtil;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.p071ai.AiServices;
import cu.C3562a;
import cu.C3563b;
import eu.C4299a;
import eu.C4300b;
import eu.C4301c;
import eu.C4303e;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7325h0;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p005a4.RunnableC0089a;
import p037bu.AbstractC1204b;
import p099dq.C4010a;
import p248ju.AbstractC6197f;
import p530wt.AbstractC11520f;
import p530wt.InterfaceC11517c;
import p534wx.AbstractC11564l;
import p545x9.AbstractC11726g0;
import p562xt.InterfaceC12092a;
import p566xx.C12163m;
import p566xx.EnumC12164n;
import p578y9.AbstractC12471je;
import p610zc.C13113q;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/MembershipClassifier;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/Classifier;", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class MembershipClassifier implements Classifier {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f17217c = 0;

    /* JADX INFO: renamed from: a */
    public final SolutionConfig f17218a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f17219b;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/MembershipClassifier$Companion;", "", "<init>", "()V", "TAG", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public MembershipClassifier(SolutionConfig configuration) {
        AbstractC6405j.m14278f(configuration, "configuration");
        this.f17218a = configuration;
        Logger.f13199a.getClass();
        this.f17219b = Logger.Companion.m6513b("MembershipClassifier");
    }

    /* JADX INFO: renamed from: c */
    public static OcrData m8125c(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof TextEntity) {
                arrayList.add(obj);
            }
        }
        TextEntity textEntity = (TextEntity) AbstractC7332o.m15722J(arrayList);
        if (textEntity != null) {
            return textEntity.f16755b;
        }
        return null;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.Classifier
    /* JADX INFO: renamed from: a */
    public final List mo8109a(Context context, Bitmap bitmap, List collectedOnScreenEntityList, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext) {
        Object obj;
        List list;
        final ScreenAiContext screenAiContext2 = screenAiContext;
        final Context context2 = context;
        AbstractC6405j.m14278f(context2, "context");
        final Bitmap bitmap2 = bitmap;
        AbstractC6405j.m14278f(bitmap2, "bitmap");
        AbstractC6405j.m14278f(collectedOnScreenEntityList, "collectedOnScreenEntityList");
        final Uri uri = screenAiContext2.f16479b;
        LoggerBase loggerBase = this.f17219b;
        C7339v c7339v = C7339v.f30921a;
        if (uri == null) {
            loggerBase.mo6510b("mediaUri required.", new Object[0]);
            return c7339v;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : collectedOnScreenEntityList) {
            if (obj2 instanceof BarcodeEntity) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                BarcodeEntity barcodeEntity = (BarcodeEntity) next;
                int iHeight = barcodeEntity.f16647a.height() * barcodeEntity.f16647a.width();
                while (true) {
                    Object next2 = it.next();
                    BarcodeEntity barcodeEntity2 = (BarcodeEntity) next2;
                    int iHeight2 = barcodeEntity2.f16647a.height() * barcodeEntity2.f16647a.width();
                    if (iHeight < iHeight2) {
                        next = next2;
                        iHeight = iHeight2;
                    }
                    if (!it.hasNext()) {
                        break;
                    }
                    context2 = context;
                    bitmap2 = bitmap;
                    screenAiContext2 = screenAiContext;
                }
            }
            obj = next;
        } else {
            obj = null;
        }
        final BarcodeEntity barcodeEntity3 = (BarcodeEntity) obj;
        if (barcodeEntity3 == null) {
            loggerBase.mo6511c("BarcodeEntity not found", new Object[0]);
            return c7339v;
        }
        OcrData ocrDataM8125c = m8125c(screenAiContext2.f16480c);
        if (ocrDataM8125c == null && (ocrDataM8125c = m8125c(collectedOnScreenEntityList)) == null) {
            loggerBase.mo6511c("TextEntity not found", new Object[0]);
            return c7339v;
        }
        AiServices.getBasicEntityExtractor(context2);
        TextBlockUtil.f17474a.getClass();
        ArrayList arrayListM8223a = TextBlockUtil.m8223a(ocrDataM8125c);
        String strM15727O = AbstractC7332o.m15727O(AbstractC7332o.m15754p0(ocrDataM8125c.getBlockList(), new Comparator() { // from class: com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.MembershipClassifier$classify$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(Object obj3, Object obj4) {
                return AbstractC11726g0.m21021b(Integer.valueOf(((OcrData.BlockInfo) obj3).getRect().top), Integer.valueOf(((OcrData.BlockInfo) obj4).getRect().top));
            }
        }), "\n", null, null, new C0255a(19), 30);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : collectedOnScreenEntityList) {
            if (obj3 instanceof TextEntity) {
                arrayList2.add(obj3);
            }
        }
        TextEntity textEntity = (TextEntity) AbstractC7332o.m15722J(arrayList2);
        if (textEntity == null || (list = textEntity.f16757d) == null) {
            list = c7339v;
        }
        final TextInfo textInfo = new TextInfo(strM15727O, arrayListM8223a, AbstractC7332o.m15712B(AbstractC7332o.m15744f0(list, AbstractC7333p.m15779i(Locale.ENGLISH.getLanguage()))));
        C4303e c4303e = new C4303e(new C4300b(new InterfaceC11517c(this, context2, barcodeEntity3, bitmap2, uri, screenAiContext2) { // from class: bl.b

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ MembershipClassifier f5020b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ Context f5021c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ BarcodeEntity f5022d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Bitmap f5023e;

            /* JADX INFO: renamed from: f */
            public final /* synthetic */ ScreenAiContext f5024f;

            {
                this.f5024f = screenAiContext2;
            }

            @Override // p530wt.InterfaceC11517c
            /* JADX INFO: renamed from: a */
            public final void mo2798a(C4299a c4299a) {
                MembershipClassifier membershipClassifier;
                Context context3 = this.f5021c;
                BarcodeEntity barcodeEntity4 = this.f5022d;
                Bitmap bitmap3 = this.f5023e;
                ScreenAiContext screenAiContext3 = this.f5024f;
                int i11 = MembershipClassifier.f17217c;
                TextInfo textInfo2 = this.f5019a;
                List list2 = textInfo2.f17470c;
                ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(list2, 10));
                Iterator it2 = list2.iterator();
                while (true) {
                    boolean zHasNext = it2.hasNext();
                    Iterator it3 = it2;
                    membershipClassifier = this.f5020b;
                    if (!zHasNext) {
                        break;
                    }
                    String str = (String) it3.next();
                    List supportedLanguages = membershipClassifier.f17218a.getScreenClassificationConfig().getLanguagePolicy().getSupportedLanguages();
                    String lowerCase = str.toLowerCase(Locale.ROOT);
                    AbstractC6405j.m14277e(lowerCase, "toLowerCase(...)");
                    if (!supportedLanguages.contains(lowerCase)) {
                        str = str.equals("ca") ? "pt" : "en";
                    }
                    arrayList3.add(str);
                    it2 = it3;
                }
                List listM15712B = AbstractC7332o.m15712B(arrayList3);
                membershipClassifier.f17219b.mo6511c("extractMembershipResult: languages " + listM15712B, new Object[0]);
                Iterator it4 = listM15712B.iterator();
                while (it4.hasNext()) {
                    try {
                        MultimodalEntity multimodalEntityM8126b = membershipClassifier.m8126b(context3, barcodeEntity4, bitmap3, textInfo2, (String) it4.next(), screenAiContext3);
                        if (multimodalEntityM8126b != null) {
                            c4299a.m11763b(multimodalEntityM8126b);
                            c4299a.m11762a();
                            return;
                        }
                    } catch (Exception e2) {
                        c4299a.m11764c(e2);
                        return;
                    }
                }
                c4299a.m11762a();
            }
        }), new C0254l(8, new C0624a0(6, this)), 0);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        C4303e c4303eM21985c = c4303e.m21985c();
        AbstractC11520f abstractC11520f = AbstractC6197f.f27539a;
        AbstractC1204b.m2909a(abstractC11520f, "scheduler is null");
        C3562a c3562a = new C3562a(1);
        try {
            C4301c c4301c = new C4301c(c3562a);
            try {
                C3563b c3563b = new C3563b(c4301c, 1);
                c4301c.mo10785b(c3563b);
                C0784d c0784d = (C0784d) c3563b.f19398b;
                InterfaceC12092a interfaceC12092aM20732b = abstractC11520f.m20732b(new RunnableC0089a(10, c3563b, c4303eM21985c));
                c0784d.getClass();
                EnumC0781a.m2310b(c0784d, interfaceC12092aM20732b);
                MultimodalEntity multimodalEntity = (MultimodalEntity) c3562a.m10784a();
                if (multimodalEntity != null) {
                    return AbstractC7333p.m15779i(multimodalEntity);
                }
                loggerBase.mo6511c("Membership not found", new Object[0]);
                return c7339v;
            } catch (NullPointerException e2) {
                throw e2;
            } catch (Throwable th2) {
                AbstractC12471je.m21986a(th2);
                NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
                nullPointerException.initCause(th2);
                throw nullPointerException;
            }
        } catch (NullPointerException e11) {
            throw e11;
        } catch (Throwable th3) {
            AbstractC12471je.m21986a(th3);
            NullPointerException nullPointerException2 = new NullPointerException("subscribeActual failed");
            nullPointerException2.initCause(th3);
            throw nullPointerException2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:107:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:108:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:111:0x01db  */
    /* JADX WARN: Code duplicated, block: B:114:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:116:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:117:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:119:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:123:0x0206  */
    /* JADX WARN: Code duplicated, block: B:126:0x0218  */
    /* JADX WARN: Code duplicated, block: B:128:0x021b  */
    /* JADX WARN: Code duplicated, block: B:129:0x022f  */
    /* JADX WARN: Code duplicated, block: B:131:0x0232  */
    /* JADX WARN: Code duplicated, block: B:133:0x0238 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:137:0x0265  */
    /* JADX WARN: Code duplicated, block: B:140:0x0277  */
    /* JADX WARN: Code duplicated, block: B:142:0x027a  */
    /* JADX WARN: Code duplicated, block: B:143:0x028e  */
    /* JADX WARN: Code duplicated, block: B:145:0x0291  */
    /* JADX WARN: Code duplicated, block: B:151:0x02be  */
    /* JADX WARN: Code duplicated, block: B:154:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:155:0x02db  */
    /* JADX WARN: Code duplicated, block: B:158:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:160:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:163:0x031d  */
    /* JADX WARN: Code duplicated, block: B:166:0x0327  */
    /* JADX WARN: Code duplicated, block: B:168:0x032d  */
    /* JADX WARN: Code duplicated, block: B:171:0x0337  */
    /* JADX WARN: Code duplicated, block: B:176:0x0372  */
    /* JADX WARN: Code duplicated, block: B:179:0x0382  */
    /* JADX WARN: Code duplicated, block: B:181:0x03b9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:92:0x0188  */
    /* JADX WARN: Instruction removed from duplicated block: B:179:0x0382, please report this as an issue */
    /* JADX INFO: renamed from: b */
    public final MultimodalEntity m8126b(Context context, BarcodeEntity barcodeEntity, Bitmap img, TextInfo textInfo, String language, ScreenAiContext screenAiContext) {
        MembershipExtractor membershipExtractorDE;
        ClassificationRule classificationRule;
        AppClassificationAllowList appAllowList;
        boolean z9;
        String text;
        String strMo8216a;
        float f11;
        MembershipRule membershipRule;
        float f12;
        Pattern patternCompile;
        Matcher matcher;
        C12163m c12163m;
        List listM20819l;
        float f13;
        C12163m c12163m2;
        List listM20819l2;
        Float fValueOf;
        Matcher matcher2;
        String strReplaceAll;
        Pair pair;
        Object obj;
        String str;
        String str2;
        BarcodeType barcodeType;
        String strName;
        Rect rect;
        String strFlattenToString;
        String negativeMembershipRegexPattern;
        String membershipKeywords;
        String parserPatternCode;
        List membership;
        ClassificationRule classificationRule2;
        ClassificationRule classificationRule3;
        ClassificationRule classificationRule4;
        ClassificationRule classificationRule5;
        ClassificationRule classificationRule6;
        ClassificationRule classificationRule7;
        ClassificationRule classificationRule8;
        LoggerBase loggerBase = this.f17219b;
        loggerBase.mo6511c(AbstractC2834b.m8492i("extractMembership by language ", language), new Object[0]);
        MembershipExtractorFactory membershipExtractorFactory = MembershipExtractorFactory.f17464a;
        SolutionConfig solutionConfig = this.f17218a;
        Map languageSpecificRule = solutionConfig.getScreenClassificationConfig().getClassificationRules().getLanguageSpecificRule();
        membershipExtractorFactory.getClass();
        AbstractC6405j.m14278f(language, "language");
        int iHashCode = language.hashCode();
        if (iHashCode == 3201) {
            if (language.equals("de")) {
                membershipExtractorDE = new MembershipExtractorDE((languageSpecificRule == null || (classificationRule = (ClassificationRule) languageSpecificRule.get(LanguageCode.DE.getLanguage())) == null) ? null : classificationRule.getMembership());
                appAllowList = solutionConfig.getScreenClassificationConfig().getClassificationRules().getAppAllowList();
                if (appAllowList != null) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                text = textInfo.f17469b;
                AbstractC6405j.m14278f(context, "context");
                AbstractC6405j.m14278f(text, "text");
                AbstractC6405j.m14278f(img, "img");
                strMo8216a = membershipExtractorDE.mo8216a(context, text);
                if (strMo8216a != null) {
                    Log.m6504d("MembershipExtractor", "$$$:: membership brand found  : ".concat(strMo8216a));
                    f11 = 1.5f;
                } else {
                    f11 = 0.0f;
                }
                membershipRule = membershipExtractorDE.f17460a;
                if (membershipRule != null) {
                    f12 = 1.5f;
                    patternCompile = null;
                } else {
                    f12 = 1.5f;
                    patternCompile = null;
                }
                if (patternCompile != null) {
                    matcher = patternCompile.matcher(text);
                } else {
                    matcher = null;
                }
                if (matcher != null) {
                    Log.m6504d("MembershipExtractor", "$$$:: membership code found");
                    f11 += f12;
                }
                if (membershipRule != null) {
                    c12163m = null;
                } else {
                    c12163m = null;
                }
                if (c12163m != null) {
                    listM20819l = AbstractC11564l.m20819l(AbstractC11564l.m20817j(C12163m.m21639c(c12163m, text), new C4010a(20)));
                } else {
                    listM20819l = null;
                }
                if (listM20819l == null) {
                }
                if (membershipRule != null) {
                    c12163m2 = null;
                } else {
                    c12163m2 = null;
                }
                if (c12163m2 != null) {
                    listM20819l2 = AbstractC11564l.m20819l(AbstractC11564l.m20817j(C12163m.m21639c(c12163m2, text), new C4010a(21)));
                } else {
                    listM20819l2 = null;
                }
                if (listM20819l2 != null) {
                    Log.m6504d("MembershipExtractor", "$$$:: negative keyword found : " + listM20819l2);
                    f11 *= f13;
                }
                Log.m6504d("MembershipExtractor", "Total score : " + f11);
                if (strMo8216a == null) {
                    strMo8216a = membershipExtractorDE.mo8217b();
                }
                fValueOf = Float.valueOf(f11);
                matcher2 = Pattern.compile("^[^a-zA-Z0-9À-ÖØ-ÿぁ-んァ-ヶー가-힣]+|[^a-zA-Z0-9À-ÖØ-ÿぁ-んァ-ヶー가-힣]+$").matcher(strMo8216a);
                if (matcher2 != null) {
                    strReplaceAll = matcher2.replaceAll("");
                } else {
                    strReplaceAll = null;
                }
                new MembershipExtractor.Membership(strReplaceAll, img, barcodeEntity);
                if (f11 > 0.8f) {
                    C13113q c13113q = new C13113q();
                    c13113q.m22593y("Classification", "Membership");
                    C13113q c13113q2 = new C13113q();
                    str = "N/A";
                    if (strReplaceAll == null) {
                        strReplaceAll = "N/A";
                    }
                    c13113q2.m22593y("membershipName", strReplaceAll);
                    BitmapUtil.f17630a.getClass();
                    new ByteArrayOutputStream();
                    c13113q2.m22593y("membershipImg", "N/A");
                    c13113q2.m22592x("isMembershipImg", false);
                    str2 = barcodeEntity.f16650d;
                    if (str2 == null) {
                        str2 = "N/A";
                    }
                    c13113q2.m22593y("QrCodeValue", str2);
                    barcodeType = barcodeEntity.f16651e;
                    if (barcodeType != null) {
                        strName = "N/A";
                    } else {
                        strName = "N/A";
                    }
                    c13113q2.m22593y("QrCodeType", strName);
                    rect = barcodeEntity.f16647a;
                    if (rect != null) {
                        str = strFlattenToString;
                    }
                    c13113q2.m22593y("RECT", str);
                    c13113q.m22590v("Membership", c13113q2);
                    C13113q c13113q3 = new C13113q();
                    c13113q3.m22593y("VALUE", barcodeEntity.f16650d);
                    c13113q3.m22593y("TYPE", barcodeEntity.f16651e.name());
                    c13113q3.m22593y("RECT", barcodeEntity.f16647a.flattenToString());
                    c13113q.m22590v("BARCODE", c13113q3);
                    pair = new Pair(c13113q, fValueOf);
                } else {
                    pair = new Pair(null, Float.valueOf(0.0f));
                }
                obj = pair.f28131a;
                if (((C13113q) obj) != null) {
                    return null;
                }
                Rect rect2 = barcodeEntity.f16647a;
                float fMin = Math.min(((Number) pair.f28132b).floatValue(), 1.0f);
                Classification classification = Classification.MEMBERSHIP;
                AbstractC6405j.m14275c(obj);
                MultimodalEntity multimodalEntity = new MultimodalEntity(rect2, fMin, classification, false, (C13113q) obj, null, 424);
                loggerBase.mo6511c("extractMembership returned " + multimodalEntity, new Object[0]);
                return multimodalEntity;
            }
            throw new IllegalArgumentException("Unsupported language : ".concat(language));
        }
        if (iHashCode == 3241) {
            if (language.equals("en")) {
                membershipExtractorDE = new MembershipExtractorEN((languageSpecificRule == null || (classificationRule2 = (ClassificationRule) languageSpecificRule.get(LanguageCode.EN.getLanguage())) == null) ? null : classificationRule2.getMembership());
                appAllowList = solutionConfig.getScreenClassificationConfig().getClassificationRules().getAppAllowList();
                if (appAllowList != null) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                text = textInfo.f17469b;
                AbstractC6405j.m14278f(context, "context");
                AbstractC6405j.m14278f(text, "text");
                AbstractC6405j.m14278f(img, "img");
                strMo8216a = membershipExtractorDE.mo8216a(context, text);
                if (strMo8216a != null) {
                    Log.m6504d("MembershipExtractor", "$$$:: membership brand found  : ".concat(strMo8216a));
                    f11 = 1.5f;
                } else {
                    f11 = 0.0f;
                }
                membershipRule = membershipExtractorDE.f17460a;
                if (membershipRule != null) {
                    f12 = 1.5f;
                    patternCompile = null;
                } else {
                    f12 = 1.5f;
                    patternCompile = null;
                }
                if (patternCompile != null) {
                    matcher = patternCompile.matcher(text);
                } else {
                    matcher = null;
                }
                if (matcher != null) {
                    Log.m6504d("MembershipExtractor", "$$$:: membership code found");
                    f11 += f12;
                }
                if (membershipRule != null) {
                    c12163m = null;
                } else {
                    c12163m = null;
                }
                if (c12163m != null) {
                    listM20819l = AbstractC11564l.m20819l(AbstractC11564l.m20817j(C12163m.m21639c(c12163m, text), new C4010a(20)));
                } else {
                    listM20819l = null;
                }
                if (listM20819l == null) {
                }
                if (membershipRule != null) {
                    c12163m2 = null;
                } else {
                    c12163m2 = null;
                }
                if (c12163m2 != null) {
                    listM20819l2 = AbstractC11564l.m20819l(AbstractC11564l.m20817j(C12163m.m21639c(c12163m2, text), new C4010a(21)));
                } else {
                    listM20819l2 = null;
                }
                if (listM20819l2 != null) {
                    Log.m6504d("MembershipExtractor", "$$$:: negative keyword found : " + listM20819l2);
                    f11 *= f13;
                }
                Log.m6504d("MembershipExtractor", "Total score : " + f11);
                if (strMo8216a == null) {
                    strMo8216a = membershipExtractorDE.mo8217b();
                }
                fValueOf = Float.valueOf(f11);
                matcher2 = Pattern.compile("^[^a-zA-Z0-9À-ÖØ-ÿぁ-んァ-ヶー가-힣]+|[^a-zA-Z0-9À-ÖØ-ÿぁ-んァ-ヶー가-힣]+$").matcher(strMo8216a);
                if (matcher2 != null) {
                    strReplaceAll = matcher2.replaceAll("");
                } else {
                    strReplaceAll = null;
                }
                new MembershipExtractor.Membership(strReplaceAll, img, barcodeEntity);
                if (f11 > 0.8f) {
                    C13113q c13113q4 = new C13113q();
                    c13113q4.m22593y("Classification", "Membership");
                    C13113q c13113q5 = new C13113q();
                    str = "N/A";
                    if (strReplaceAll == null) {
                        strReplaceAll = "N/A";
                    }
                    c13113q5.m22593y("membershipName", strReplaceAll);
                    BitmapUtil.f17630a.getClass();
                    new ByteArrayOutputStream();
                    c13113q5.m22593y("membershipImg", "N/A");
                    c13113q5.m22592x("isMembershipImg", false);
                    str2 = barcodeEntity.f16650d;
                    if (str2 == null) {
                        str2 = "N/A";
                    }
                    c13113q5.m22593y("QrCodeValue", str2);
                    barcodeType = barcodeEntity.f16651e;
                    if (barcodeType != null) {
                        strName = "N/A";
                    } else {
                        strName = "N/A";
                    }
                    c13113q5.m22593y("QrCodeType", strName);
                    rect = barcodeEntity.f16647a;
                    if (rect != null) {
                        str = strFlattenToString;
                    }
                    c13113q5.m22593y("RECT", str);
                    c13113q4.m22590v("Membership", c13113q5);
                    C13113q c13113q6 = new C13113q();
                    c13113q6.m22593y("VALUE", barcodeEntity.f16650d);
                    c13113q6.m22593y("TYPE", barcodeEntity.f16651e.name());
                    c13113q6.m22593y("RECT", barcodeEntity.f16647a.flattenToString());
                    c13113q4.m22590v("BARCODE", c13113q6);
                    pair = new Pair(c13113q4, fValueOf);
                } else {
                    pair = new Pair(null, Float.valueOf(0.0f));
                }
                obj = pair.f28131a;
                if (((C13113q) obj) != null) {
                    return null;
                }
                Rect rect3 = barcodeEntity.f16647a;
                float fMin2 = Math.min(((Number) pair.f28132b).floatValue(), 1.0f);
                Classification classification2 = Classification.MEMBERSHIP;
                AbstractC6405j.m14275c(obj);
                MultimodalEntity multimodalEntity2 = new MultimodalEntity(rect3, fMin2, classification2, false, (C13113q) obj, null, 424);
                loggerBase.mo6511c("extractMembership returned " + multimodalEntity2, new Object[0]);
                return multimodalEntity2;
            }
            throw new IllegalArgumentException("Unsupported language : ".concat(language));
        }
        if (iHashCode == 3246) {
            if (language.equals("es")) {
                membershipExtractorDE = new MembershipExtractorES((languageSpecificRule == null || (classificationRule3 = (ClassificationRule) languageSpecificRule.get(LanguageCode.ES.getLanguage())) == null) ? null : classificationRule3.getMembership());
                appAllowList = solutionConfig.getScreenClassificationConfig().getClassificationRules().getAppAllowList();
                if (appAllowList != null) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                text = textInfo.f17469b;
                AbstractC6405j.m14278f(context, "context");
                AbstractC6405j.m14278f(text, "text");
                AbstractC6405j.m14278f(img, "img");
                strMo8216a = membershipExtractorDE.mo8216a(context, text);
                if (strMo8216a != null) {
                    Log.m6504d("MembershipExtractor", "$$$:: membership brand found  : ".concat(strMo8216a));
                    f11 = 1.5f;
                } else {
                    f11 = 0.0f;
                }
                membershipRule = membershipExtractorDE.f17460a;
                if (membershipRule != null) {
                    f12 = 1.5f;
                    patternCompile = null;
                } else {
                    f12 = 1.5f;
                    patternCompile = null;
                }
                if (patternCompile != null) {
                    matcher = patternCompile.matcher(text);
                } else {
                    matcher = null;
                }
                if (matcher != null) {
                    Log.m6504d("MembershipExtractor", "$$$:: membership code found");
                    f11 += f12;
                }
                if (membershipRule != null) {
                    c12163m = null;
                } else {
                    c12163m = null;
                }
                if (c12163m != null) {
                    listM20819l = AbstractC11564l.m20819l(AbstractC11564l.m20817j(C12163m.m21639c(c12163m, text), new C4010a(20)));
                } else {
                    listM20819l = null;
                }
                if (listM20819l == null) {
                }
                if (membershipRule != null) {
                    c12163m2 = null;
                } else {
                    c12163m2 = null;
                }
                if (c12163m2 != null) {
                    listM20819l2 = AbstractC11564l.m20819l(AbstractC11564l.m20817j(C12163m.m21639c(c12163m2, text), new C4010a(21)));
                } else {
                    listM20819l2 = null;
                }
                if (listM20819l2 != null) {
                    Log.m6504d("MembershipExtractor", "$$$:: negative keyword found : " + listM20819l2);
                    f11 *= f13;
                }
                Log.m6504d("MembershipExtractor", "Total score : " + f11);
                if (strMo8216a == null) {
                    strMo8216a = membershipExtractorDE.mo8217b();
                }
                fValueOf = Float.valueOf(f11);
                matcher2 = Pattern.compile("^[^a-zA-Z0-9À-ÖØ-ÿぁ-んァ-ヶー가-힣]+|[^a-zA-Z0-9À-ÖØ-ÿぁ-んァ-ヶー가-힣]+$").matcher(strMo8216a);
                if (matcher2 != null) {
                    strReplaceAll = matcher2.replaceAll("");
                } else {
                    strReplaceAll = null;
                }
                new MembershipExtractor.Membership(strReplaceAll, img, barcodeEntity);
                if (f11 > 0.8f) {
                    C13113q c13113q7 = new C13113q();
                    c13113q7.m22593y("Classification", "Membership");
                    C13113q c13113q8 = new C13113q();
                    str = "N/A";
                    if (strReplaceAll == null) {
                        strReplaceAll = "N/A";
                    }
                    c13113q8.m22593y("membershipName", strReplaceAll);
                    BitmapUtil.f17630a.getClass();
                    new ByteArrayOutputStream();
                    c13113q8.m22593y("membershipImg", "N/A");
                    c13113q8.m22592x("isMembershipImg", false);
                    str2 = barcodeEntity.f16650d;
                    if (str2 == null) {
                        str2 = "N/A";
                    }
                    c13113q8.m22593y("QrCodeValue", str2);
                    barcodeType = barcodeEntity.f16651e;
                    if (barcodeType != null) {
                        strName = "N/A";
                    } else {
                        strName = "N/A";
                    }
                    c13113q8.m22593y("QrCodeType", strName);
                    rect = barcodeEntity.f16647a;
                    if (rect != null) {
                        str = strFlattenToString;
                    }
                    c13113q8.m22593y("RECT", str);
                    c13113q7.m22590v("Membership", c13113q8);
                    C13113q c13113q9 = new C13113q();
                    c13113q9.m22593y("VALUE", barcodeEntity.f16650d);
                    c13113q9.m22593y("TYPE", barcodeEntity.f16651e.name());
                    c13113q9.m22593y("RECT", barcodeEntity.f16647a.flattenToString());
                    c13113q7.m22590v("BARCODE", c13113q9);
                    pair = new Pair(c13113q7, fValueOf);
                } else {
                    pair = new Pair(null, Float.valueOf(0.0f));
                }
                obj = pair.f28131a;
                if (((C13113q) obj) != null) {
                    return null;
                }
                Rect rect4 = barcodeEntity.f16647a;
                float fMin3 = Math.min(((Number) pair.f28132b).floatValue(), 1.0f);
                Classification classification3 = Classification.MEMBERSHIP;
                AbstractC6405j.m14275c(obj);
                MultimodalEntity multimodalEntity3 = new MultimodalEntity(rect4, fMin3, classification3, false, (C13113q) obj, null, 424);
                loggerBase.mo6511c("extractMembership returned " + multimodalEntity3, new Object[0]);
                return multimodalEntity3;
            }
            throw new IllegalArgumentException("Unsupported language : ".concat(language));
        }
        if (iHashCode == 3276) {
            if (language.equals("fr")) {
                membershipExtractorDE = new MembershipExtractorFR((languageSpecificRule == null || (classificationRule4 = (ClassificationRule) languageSpecificRule.get(LanguageCode.FR.getLanguage())) == null) ? null : classificationRule4.getMembership());
                appAllowList = solutionConfig.getScreenClassificationConfig().getClassificationRules().getAppAllowList();
                if (appAllowList != null) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                text = textInfo.f17469b;
                AbstractC6405j.m14278f(context, "context");
                AbstractC6405j.m14278f(text, "text");
                AbstractC6405j.m14278f(img, "img");
                strMo8216a = membershipExtractorDE.mo8216a(context, text);
                if (strMo8216a != null) {
                    Log.m6504d("MembershipExtractor", "$$$:: membership brand found  : ".concat(strMo8216a));
                    f11 = 1.5f;
                } else {
                    f11 = 0.0f;
                }
                membershipRule = membershipExtractorDE.f17460a;
                if (membershipRule != null) {
                    f12 = 1.5f;
                    patternCompile = null;
                } else {
                    f12 = 1.5f;
                    patternCompile = null;
                }
                if (patternCompile != null) {
                    matcher = patternCompile.matcher(text);
                } else {
                    matcher = null;
                }
                if (matcher != null) {
                    Log.m6504d("MembershipExtractor", "$$$:: membership code found");
                    f11 += f12;
                }
                if (membershipRule != null) {
                    c12163m = null;
                } else {
                    c12163m = null;
                }
                if (c12163m != null) {
                    listM20819l = AbstractC11564l.m20819l(AbstractC11564l.m20817j(C12163m.m21639c(c12163m, text), new C4010a(20)));
                } else {
                    listM20819l = null;
                }
                if (listM20819l == null) {
                }
                if (membershipRule != null) {
                    c12163m2 = null;
                } else {
                    c12163m2 = null;
                }
                if (c12163m2 != null) {
                    listM20819l2 = AbstractC11564l.m20819l(AbstractC11564l.m20817j(C12163m.m21639c(c12163m2, text), new C4010a(21)));
                } else {
                    listM20819l2 = null;
                }
                if (listM20819l2 != null) {
                    Log.m6504d("MembershipExtractor", "$$$:: negative keyword found : " + listM20819l2);
                    f11 *= f13;
                }
                Log.m6504d("MembershipExtractor", "Total score : " + f11);
                if (strMo8216a == null) {
                    strMo8216a = membershipExtractorDE.mo8217b();
                }
                fValueOf = Float.valueOf(f11);
                matcher2 = Pattern.compile("^[^a-zA-Z0-9À-ÖØ-ÿぁ-んァ-ヶー가-힣]+|[^a-zA-Z0-9À-ÖØ-ÿぁ-んァ-ヶー가-힣]+$").matcher(strMo8216a);
                if (matcher2 != null) {
                    strReplaceAll = matcher2.replaceAll("");
                } else {
                    strReplaceAll = null;
                }
                new MembershipExtractor.Membership(strReplaceAll, img, barcodeEntity);
                if (f11 > 0.8f) {
                    C13113q c13113q10 = new C13113q();
                    c13113q10.m22593y("Classification", "Membership");
                    C13113q c13113q11 = new C13113q();
                    str = "N/A";
                    if (strReplaceAll == null) {
                        strReplaceAll = "N/A";
                    }
                    c13113q11.m22593y("membershipName", strReplaceAll);
                    BitmapUtil.f17630a.getClass();
                    new ByteArrayOutputStream();
                    c13113q11.m22593y("membershipImg", "N/A");
                    c13113q11.m22592x("isMembershipImg", false);
                    str2 = barcodeEntity.f16650d;
                    if (str2 == null) {
                        str2 = "N/A";
                    }
                    c13113q11.m22593y("QrCodeValue", str2);
                    barcodeType = barcodeEntity.f16651e;
                    if (barcodeType != null) {
                        strName = "N/A";
                    } else {
                        strName = "N/A";
                    }
                    c13113q11.m22593y("QrCodeType", strName);
                    rect = barcodeEntity.f16647a;
                    if (rect != null) {
                        str = strFlattenToString;
                    }
                    c13113q11.m22593y("RECT", str);
                    c13113q10.m22590v("Membership", c13113q11);
                    C13113q c13113q12 = new C13113q();
                    c13113q12.m22593y("VALUE", barcodeEntity.f16650d);
                    c13113q12.m22593y("TYPE", barcodeEntity.f16651e.name());
                    c13113q12.m22593y("RECT", barcodeEntity.f16647a.flattenToString());
                    c13113q10.m22590v("BARCODE", c13113q12);
                    pair = new Pair(c13113q10, fValueOf);
                } else {
                    pair = new Pair(null, Float.valueOf(0.0f));
                }
                obj = pair.f28131a;
                if (((C13113q) obj) != null) {
                    return null;
                }
                Rect rect5 = barcodeEntity.f16647a;
                float fMin4 = Math.min(((Number) pair.f28132b).floatValue(), 1.0f);
                Classification classification4 = Classification.MEMBERSHIP;
                AbstractC6405j.m14275c(obj);
                MultimodalEntity multimodalEntity4 = new MultimodalEntity(rect5, fMin4, classification4, false, (C13113q) obj, null, 424);
                loggerBase.mo6511c("extractMembership returned " + multimodalEntity4, new Object[0]);
                return multimodalEntity4;
            }
            throw new IllegalArgumentException("Unsupported language : ".concat(language));
        }
        if (iHashCode == 3371) {
            if (language.equals("it")) {
                membershipExtractorDE = new MembershipExtractorIT((languageSpecificRule == null || (classificationRule5 = (ClassificationRule) languageSpecificRule.get(LanguageCode.IT.getLanguage())) == null) ? null : classificationRule5.getMembership());
                appAllowList = solutionConfig.getScreenClassificationConfig().getClassificationRules().getAppAllowList();
                if (appAllowList != null) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                text = textInfo.f17469b;
                AbstractC6405j.m14278f(context, "context");
                AbstractC6405j.m14278f(text, "text");
                AbstractC6405j.m14278f(img, "img");
                strMo8216a = membershipExtractorDE.mo8216a(context, text);
                if (strMo8216a != null) {
                    Log.m6504d("MembershipExtractor", "$$$:: membership brand found  : ".concat(strMo8216a));
                    f11 = 1.5f;
                } else {
                    f11 = 0.0f;
                }
                membershipRule = membershipExtractorDE.f17460a;
                if (membershipRule != null) {
                    f12 = 1.5f;
                    patternCompile = null;
                } else {
                    f12 = 1.5f;
                    patternCompile = null;
                }
                if (patternCompile != null) {
                    matcher = patternCompile.matcher(text);
                } else {
                    matcher = null;
                }
                if (matcher != null) {
                    Log.m6504d("MembershipExtractor", "$$$:: membership code found");
                    f11 += f12;
                }
                if (membershipRule != null) {
                    c12163m = null;
                } else {
                    c12163m = null;
                }
                if (c12163m != null) {
                    listM20819l = AbstractC11564l.m20819l(AbstractC11564l.m20817j(C12163m.m21639c(c12163m, text), new C4010a(20)));
                } else {
                    listM20819l = null;
                }
                if (listM20819l == null) {
                }
                if (membershipRule != null) {
                    c12163m2 = null;
                } else {
                    c12163m2 = null;
                }
                if (c12163m2 != null) {
                    listM20819l2 = AbstractC11564l.m20819l(AbstractC11564l.m20817j(C12163m.m21639c(c12163m2, text), new C4010a(21)));
                } else {
                    listM20819l2 = null;
                }
                if (listM20819l2 != null) {
                    Log.m6504d("MembershipExtractor", "$$$:: negative keyword found : " + listM20819l2);
                    f11 *= f13;
                }
                Log.m6504d("MembershipExtractor", "Total score : " + f11);
                if (strMo8216a == null) {
                    strMo8216a = membershipExtractorDE.mo8217b();
                }
                fValueOf = Float.valueOf(f11);
                matcher2 = Pattern.compile("^[^a-zA-Z0-9À-ÖØ-ÿぁ-んァ-ヶー가-힣]+|[^a-zA-Z0-9À-ÖØ-ÿぁ-んァ-ヶー가-힣]+$").matcher(strMo8216a);
                if (matcher2 != null) {
                    strReplaceAll = matcher2.replaceAll("");
                } else {
                    strReplaceAll = null;
                }
                new MembershipExtractor.Membership(strReplaceAll, img, barcodeEntity);
                if (f11 > 0.8f) {
                    C13113q c13113q13 = new C13113q();
                    c13113q13.m22593y("Classification", "Membership");
                    C13113q c13113q14 = new C13113q();
                    str = "N/A";
                    if (strReplaceAll == null) {
                        strReplaceAll = "N/A";
                    }
                    c13113q14.m22593y("membershipName", strReplaceAll);
                    BitmapUtil.f17630a.getClass();
                    new ByteArrayOutputStream();
                    c13113q14.m22593y("membershipImg", "N/A");
                    c13113q14.m22592x("isMembershipImg", false);
                    str2 = barcodeEntity.f16650d;
                    if (str2 == null) {
                        str2 = "N/A";
                    }
                    c13113q14.m22593y("QrCodeValue", str2);
                    barcodeType = barcodeEntity.f16651e;
                    if (barcodeType != null) {
                        strName = "N/A";
                    } else {
                        strName = "N/A";
                    }
                    c13113q14.m22593y("QrCodeType", strName);
                    rect = barcodeEntity.f16647a;
                    if (rect != null) {
                        str = strFlattenToString;
                    }
                    c13113q14.m22593y("RECT", str);
                    c13113q13.m22590v("Membership", c13113q14);
                    C13113q c13113q15 = new C13113q();
                    c13113q15.m22593y("VALUE", barcodeEntity.f16650d);
                    c13113q15.m22593y("TYPE", barcodeEntity.f16651e.name());
                    c13113q15.m22593y("RECT", barcodeEntity.f16647a.flattenToString());
                    c13113q13.m22590v("BARCODE", c13113q15);
                    pair = new Pair(c13113q13, fValueOf);
                } else {
                    pair = new Pair(null, Float.valueOf(0.0f));
                }
                obj = pair.f28131a;
                if (((C13113q) obj) != null) {
                    return null;
                }
                Rect rect6 = barcodeEntity.f16647a;
                float fMin5 = Math.min(((Number) pair.f28132b).floatValue(), 1.0f);
                Classification classification5 = Classification.MEMBERSHIP;
                AbstractC6405j.m14275c(obj);
                MultimodalEntity multimodalEntity5 = new MultimodalEntity(rect6, fMin5, classification5, false, (C13113q) obj, null, 424);
                loggerBase.mo6511c("extractMembership returned " + multimodalEntity5, new Object[0]);
                return multimodalEntity5;
            }
            throw new IllegalArgumentException("Unsupported language : ".concat(language));
        }
        if (iHashCode == 3383) {
            if (language.equals("ja")) {
                membershipExtractorDE = new MembershipExtractorJA((languageSpecificRule == null || (classificationRule6 = (ClassificationRule) languageSpecificRule.get(LanguageCode.JA.getLanguage())) == null) ? null : classificationRule6.getMembership());
                appAllowList = solutionConfig.getScreenClassificationConfig().getClassificationRules().getAppAllowList();
                if (appAllowList != null) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                text = textInfo.f17469b;
                AbstractC6405j.m14278f(context, "context");
                AbstractC6405j.m14278f(text, "text");
                AbstractC6405j.m14278f(img, "img");
                strMo8216a = membershipExtractorDE.mo8216a(context, text);
                if (strMo8216a != null) {
                    Log.m6504d("MembershipExtractor", "$$$:: membership brand found  : ".concat(strMo8216a));
                    f11 = 1.5f;
                } else {
                    f11 = 0.0f;
                }
                membershipRule = membershipExtractorDE.f17460a;
                if (membershipRule != null) {
                    f12 = 1.5f;
                    patternCompile = null;
                } else {
                    f12 = 1.5f;
                    patternCompile = null;
                }
                if (patternCompile != null) {
                    matcher = patternCompile.matcher(text);
                } else {
                    matcher = null;
                }
                if (matcher != null) {
                    Log.m6504d("MembershipExtractor", "$$$:: membership code found");
                    f11 += f12;
                }
                if (membershipRule != null) {
                    c12163m = null;
                } else {
                    c12163m = null;
                }
                if (c12163m != null) {
                    listM20819l = AbstractC11564l.m20819l(AbstractC11564l.m20817j(C12163m.m21639c(c12163m, text), new C4010a(20)));
                } else {
                    listM20819l = null;
                }
                if (listM20819l == null) {
                }
                if (membershipRule != null) {
                    c12163m2 = null;
                } else {
                    c12163m2 = null;
                }
                if (c12163m2 != null) {
                    listM20819l2 = AbstractC11564l.m20819l(AbstractC11564l.m20817j(C12163m.m21639c(c12163m2, text), new C4010a(21)));
                } else {
                    listM20819l2 = null;
                }
                if (listM20819l2 != null) {
                    Log.m6504d("MembershipExtractor", "$$$:: negative keyword found : " + listM20819l2);
                    f11 *= f13;
                }
                Log.m6504d("MembershipExtractor", "Total score : " + f11);
                if (strMo8216a == null) {
                    strMo8216a = membershipExtractorDE.mo8217b();
                }
                fValueOf = Float.valueOf(f11);
                matcher2 = Pattern.compile("^[^a-zA-Z0-9À-ÖØ-ÿぁ-んァ-ヶー가-힣]+|[^a-zA-Z0-9À-ÖØ-ÿぁ-んァ-ヶー가-힣]+$").matcher(strMo8216a);
                if (matcher2 != null) {
                    strReplaceAll = matcher2.replaceAll("");
                } else {
                    strReplaceAll = null;
                }
                new MembershipExtractor.Membership(strReplaceAll, img, barcodeEntity);
                if (f11 > 0.8f) {
                    C13113q c13113q16 = new C13113q();
                    c13113q16.m22593y("Classification", "Membership");
                    C13113q c13113q17 = new C13113q();
                    str = "N/A";
                    if (strReplaceAll == null) {
                        strReplaceAll = "N/A";
                    }
                    c13113q17.m22593y("membershipName", strReplaceAll);
                    BitmapUtil.f17630a.getClass();
                    new ByteArrayOutputStream();
                    c13113q17.m22593y("membershipImg", "N/A");
                    c13113q17.m22592x("isMembershipImg", false);
                    str2 = barcodeEntity.f16650d;
                    if (str2 == null) {
                        str2 = "N/A";
                    }
                    c13113q17.m22593y("QrCodeValue", str2);
                    barcodeType = barcodeEntity.f16651e;
                    if (barcodeType != null) {
                        strName = "N/A";
                    } else {
                        strName = "N/A";
                    }
                    c13113q17.m22593y("QrCodeType", strName);
                    rect = barcodeEntity.f16647a;
                    if (rect != null) {
                        str = strFlattenToString;
                    }
                    c13113q17.m22593y("RECT", str);
                    c13113q16.m22590v("Membership", c13113q17);
                    C13113q c13113q18 = new C13113q();
                    c13113q18.m22593y("VALUE", barcodeEntity.f16650d);
                    c13113q18.m22593y("TYPE", barcodeEntity.f16651e.name());
                    c13113q18.m22593y("RECT", barcodeEntity.f16647a.flattenToString());
                    c13113q16.m22590v("BARCODE", c13113q18);
                    pair = new Pair(c13113q16, fValueOf);
                } else {
                    pair = new Pair(null, Float.valueOf(0.0f));
                }
                obj = pair.f28131a;
                if (((C13113q) obj) != null) {
                    return null;
                }
                Rect rect7 = barcodeEntity.f16647a;
                float fMin6 = Math.min(((Number) pair.f28132b).floatValue(), 1.0f);
                Classification classification6 = Classification.MEMBERSHIP;
                AbstractC6405j.m14275c(obj);
                MultimodalEntity multimodalEntity6 = new MultimodalEntity(rect7, fMin6, classification6, false, (C13113q) obj, null, 424);
                loggerBase.mo6511c("extractMembership returned " + multimodalEntity6, new Object[0]);
                return multimodalEntity6;
            }
            throw new IllegalArgumentException("Unsupported language : ".concat(language));
        }
        if (iHashCode == 3428) {
            if (language.equals("ko")) {
                membershipExtractorDE = new MembershipExtractorKO((languageSpecificRule == null || (classificationRule7 = (ClassificationRule) languageSpecificRule.get(LanguageCode.KO.getLanguage())) == null) ? null : classificationRule7.getMembership());
                appAllowList = solutionConfig.getScreenClassificationConfig().getClassificationRules().getAppAllowList();
                if (appAllowList != null) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                text = textInfo.f17469b;
                AbstractC6405j.m14278f(context, "context");
                AbstractC6405j.m14278f(text, "text");
                AbstractC6405j.m14278f(img, "img");
                strMo8216a = membershipExtractorDE.mo8216a(context, text);
                if (strMo8216a != null) {
                    Log.m6504d("MembershipExtractor", "$$$:: membership brand found  : ".concat(strMo8216a));
                    f11 = 1.5f;
                } else {
                    f11 = 0.0f;
                }
                membershipRule = membershipExtractorDE.f17460a;
                if (membershipRule != null) {
                    f12 = 1.5f;
                    patternCompile = null;
                } else {
                    f12 = 1.5f;
                    patternCompile = null;
                }
                if (patternCompile != null) {
                    matcher = patternCompile.matcher(text);
                } else {
                    matcher = null;
                }
                if (matcher != null) {
                    Log.m6504d("MembershipExtractor", "$$$:: membership code found");
                    f11 += f12;
                }
                if (membershipRule != null) {
                    c12163m = null;
                } else {
                    c12163m = null;
                }
                if (c12163m != null) {
                    listM20819l = AbstractC11564l.m20819l(AbstractC11564l.m20817j(C12163m.m21639c(c12163m, text), new C4010a(20)));
                } else {
                    listM20819l = null;
                }
                f13 = listM20819l == null ? 0.5f : 0.5f;
                if (membershipRule != null) {
                    c12163m2 = null;
                } else {
                    c12163m2 = null;
                }
                if (c12163m2 != null) {
                    listM20819l2 = AbstractC11564l.m20819l(AbstractC11564l.m20817j(C12163m.m21639c(c12163m2, text), new C4010a(21)));
                } else {
                    listM20819l2 = null;
                }
                if (listM20819l2 != null) {
                    Log.m6504d("MembershipExtractor", "$$$:: negative keyword found : " + listM20819l2);
                    f11 *= f13;
                }
                Log.m6504d("MembershipExtractor", "Total score : " + f11);
                if (strMo8216a == null) {
                    strMo8216a = membershipExtractorDE.mo8217b();
                }
                fValueOf = Float.valueOf(f11);
                matcher2 = Pattern.compile("^[^a-zA-Z0-9À-ÖØ-ÿぁ-んァ-ヶー가-힣]+|[^a-zA-Z0-9À-ÖØ-ÿぁ-んァ-ヶー가-힣]+$").matcher(strMo8216a);
                if (matcher2 != null) {
                    strReplaceAll = matcher2.replaceAll("");
                } else {
                    strReplaceAll = null;
                }
                new MembershipExtractor.Membership(strReplaceAll, img, barcodeEntity);
                if (f11 > 0.8f) {
                    C13113q c13113q19 = new C13113q();
                    c13113q19.m22593y("Classification", "Membership");
                    C13113q c13113q110 = new C13113q();
                    str = "N/A";
                    if (strReplaceAll == null) {
                        strReplaceAll = "N/A";
                    }
                    c13113q110.m22593y("membershipName", strReplaceAll);
                    BitmapUtil.f17630a.getClass();
                    new ByteArrayOutputStream();
                    c13113q110.m22593y("membershipImg", "N/A");
                    c13113q110.m22592x("isMembershipImg", false);
                    str2 = barcodeEntity.f16650d;
                    if (str2 == null) {
                        str2 = "N/A";
                    }
                    c13113q110.m22593y("QrCodeValue", str2);
                    barcodeType = barcodeEntity.f16651e;
                    if (barcodeType != null) {
                        strName = "N/A";
                    } else {
                        strName = "N/A";
                    }
                    c13113q110.m22593y("QrCodeType", strName);
                    rect = barcodeEntity.f16647a;
                    if (rect != null) {
                        str = strFlattenToString;
                    }
                    c13113q110.m22593y("RECT", str);
                    c13113q19.m22590v("Membership", c13113q110);
                    C13113q c13113q111 = new C13113q();
                    c13113q111.m22593y("VALUE", barcodeEntity.f16650d);
                    c13113q111.m22593y("TYPE", barcodeEntity.f16651e.name());
                    c13113q111.m22593y("RECT", barcodeEntity.f16647a.flattenToString());
                    c13113q19.m22590v("BARCODE", c13113q111);
                    pair = new Pair(c13113q19, fValueOf);
                } else {
                    pair = new Pair(null, Float.valueOf(0.0f));
                }
                obj = pair.f28131a;
                if (((C13113q) obj) != null) {
                    return null;
                }
                Rect rect8 = barcodeEntity.f16647a;
                float fMin7 = Math.min(((Number) pair.f28132b).floatValue(), 1.0f);
                Classification classification7 = Classification.MEMBERSHIP;
                AbstractC6405j.m14275c(obj);
                MultimodalEntity multimodalEntity7 = new MultimodalEntity(rect8, fMin7, classification7, false, (C13113q) obj, null, 424);
                loggerBase.mo6511c("extractMembership returned " + multimodalEntity7, new Object[0]);
                return multimodalEntity7;
            }
            throw new IllegalArgumentException("Unsupported language : ".concat(language));
        }
        if (iHashCode == 3588 && language.equals("pt")) {
            membershipExtractorDE = new MembershipExtractorPT((languageSpecificRule == null || (classificationRule8 = (ClassificationRule) languageSpecificRule.get(LanguageCode.PT.getLanguage())) == null) ? null : classificationRule8.getMembership());
            appAllowList = solutionConfig.getScreenClassificationConfig().getClassificationRules().getAppAllowList();
            if (appAllowList != null || (membership = appAllowList.getMembership()) == null) {
                z9 = false;
            } else {
                AppClassificationUtil appClassificationUtil = AppClassificationUtil.f17471a;
                ScreenMetaData screenMetaData = screenAiContext.f16481d;
                String str3 = screenMetaData != null ? screenMetaData.f16492a : null;
                String str4 = screenMetaData != null ? screenMetaData.f16493b : null;
                appClassificationUtil.getClass();
                if (AppClassificationUtil.m8222e(str3, str4, membership)) {
                    z9 = true;
                } else {
                    z9 = false;
                }
            }
            text = textInfo.f17469b;
            AbstractC6405j.m14278f(context, "context");
            AbstractC6405j.m14278f(text, "text");
            AbstractC6405j.m14278f(img, "img");
            strMo8216a = membershipExtractorDE.mo8216a(context, text);
            if (strMo8216a != null) {
                Log.m6504d("MembershipExtractor", "$$$:: membership brand found  : ".concat(strMo8216a));
                f11 = 1.5f;
            } else {
                f11 = 0.0f;
            }
            membershipRule = membershipExtractorDE.f17460a;
            if (membershipRule != null || (parserPatternCode = membershipRule.getParserPatternCode()) == null) {
                f12 = 1.5f;
                patternCompile = null;
            } else {
                f12 = 1.5f;
                patternCompile = Pattern.compile(parserPatternCode, 10);
            }
            if (patternCompile != null) {
                matcher = patternCompile.matcher(text);
            } else {
                matcher = null;
            }
            if (matcher != null && matcher.find()) {
                Log.m6504d("MembershipExtractor", "$$$:: membership code found");
                f11 += f12;
            }
            if (membershipRule != null || (membershipKeywords = membershipRule.getMembershipKeywords()) == null) {
                c12163m = null;
            } else {
                c12163m = new C12163m(membershipKeywords, AbstractC7325h0.m15659g(EnumC12164n.IGNORE_CASE));
            }
            if (c12163m != null) {
                listM20819l = AbstractC11564l.m20819l(AbstractC11564l.m20817j(C12163m.m21639c(c12163m, text), new C4010a(20)));
            } else {
                listM20819l = null;
            }
            if ((listM20819l == null && !listM20819l.isEmpty()) || z9) {
                f13 = 0.5f;
                Log.m6504d("MembershipExtractor", "$$$:: Allowlist " + z9);
                Log.m6504d("MembershipExtractor", "$$$:: membership keyword found : " + listM20819l);
                f11 += 0.5f;
            }
            if (membershipRule != null || (negativeMembershipRegexPattern = membershipRule.getNegativeMembershipRegexPattern()) == null) {
                c12163m2 = null;
            } else {
                c12163m2 = new C12163m(negativeMembershipRegexPattern, AbstractC7325h0.m15659g(EnumC12164n.IGNORE_CASE));
            }
            if (c12163m2 != null) {
                listM20819l2 = AbstractC11564l.m20819l(AbstractC11564l.m20817j(C12163m.m21639c(c12163m2, text), new C4010a(21)));
            } else {
                listM20819l2 = null;
            }
            if (listM20819l2 != null && !listM20819l2.isEmpty()) {
                Log.m6504d("MembershipExtractor", "$$$:: negative keyword found : " + listM20819l2);
                f11 *= f13;
            }
            Log.m6504d("MembershipExtractor", "Total score : " + f11);
            if (strMo8216a == null) {
                strMo8216a = membershipExtractorDE.mo8217b();
            }
            fValueOf = Float.valueOf(f11);
            matcher2 = Pattern.compile("^[^a-zA-Z0-9À-ÖØ-ÿぁ-んァ-ヶー가-힣]+|[^a-zA-Z0-9À-ÖØ-ÿぁ-んァ-ヶー가-힣]+$").matcher(strMo8216a);
            if (matcher2 != null) {
                strReplaceAll = matcher2.replaceAll("");
            } else {
                strReplaceAll = null;
            }
            new MembershipExtractor.Membership(strReplaceAll, img, barcodeEntity);
            if (f11 > 0.8f) {
                C13113q c13113q112 = new C13113q();
                c13113q112.m22593y("Classification", "Membership");
                C13113q c13113q113 = new C13113q();
                str = "N/A";
                if (strReplaceAll == null) {
                    strReplaceAll = "N/A";
                }
                c13113q113.m22593y("membershipName", strReplaceAll);
                BitmapUtil.f17630a.getClass();
                new ByteArrayOutputStream();
                c13113q113.m22593y("membershipImg", "N/A");
                c13113q113.m22592x("isMembershipImg", false);
                str2 = barcodeEntity.f16650d;
                if (str2 == null) {
                    str2 = "N/A";
                }
                c13113q113.m22593y("QrCodeValue", str2);
                barcodeType = barcodeEntity.f16651e;
                if (barcodeType != null || (strName = barcodeType.name()) == null) {
                    strName = "N/A";
                }
                c13113q113.m22593y("QrCodeType", strName);
                rect = barcodeEntity.f16647a;
                if (rect != null && (strFlattenToString = rect.flattenToString()) != null) {
                    str = strFlattenToString;
                }
                c13113q113.m22593y("RECT", str);
                c13113q112.m22590v("Membership", c13113q113);
                C13113q c13113q114 = new C13113q();
                c13113q114.m22593y("VALUE", barcodeEntity.f16650d);
                c13113q114.m22593y("TYPE", barcodeEntity.f16651e.name());
                c13113q114.m22593y("RECT", barcodeEntity.f16647a.flattenToString());
                c13113q112.m22590v("BARCODE", c13113q114);
                pair = new Pair(c13113q112, fValueOf);
            } else {
                pair = new Pair(null, Float.valueOf(0.0f));
            }
            obj = pair.f28131a;
            if (((C13113q) obj) != null) {
                return null;
            }
            Rect rect9 = barcodeEntity.f16647a;
            float fMin8 = Math.min(((Number) pair.f28132b).floatValue(), 1.0f);
            Classification classification8 = Classification.MEMBERSHIP;
            AbstractC6405j.m14275c(obj);
            MultimodalEntity multimodalEntity8 = new MultimodalEntity(rect9, fMin8, classification8, false, (C13113q) obj, null, 424);
            loggerBase.mo6511c("extractMembership returned " + multimodalEntity8, new Object[0]);
            return multimodalEntity8;
        }
        throw new IllegalArgumentException("Unsupported language : ".concat(language));
    }
}
