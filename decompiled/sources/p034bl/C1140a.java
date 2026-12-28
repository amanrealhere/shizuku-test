package p034bl;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Trace;
import androidx.lifecycle.C0533f0;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.file.MediaUtils;
import com.samsung.android.app.smartcapture.baseutil.image.BitmapEncoder;
import com.samsung.android.app.smartcapture.baseutil.image.ImageFileManager;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.scrollcapture.util.GlobalScreenshotFileManager;
import com.samsung.android.app.smartcapture.screenshot.CaptureTextExtractionActivity;
import com.samsung.android.app.smartcapture.screenshot.MainUiViewForStandAlone;
import com.samsung.android.app.smartcapture.screenshot.textextraction.CaptureTextExtractionData;
import com.samsung.android.app.smartcapture.screenshot.textextraction.CaptureTextExtractionDataHolder;
import com.samsung.android.app.smartcapture.screenshot.toolbar.ScrollCaptureUtil;
import com.samsung.android.app.smartcapture.solution.model.BarcodeEntity;
import com.samsung.android.app.smartcapture.solution.model.Classification;
import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import com.samsung.android.app.smartcapture.solution.provisioning.configuration.data.SolutionConfig;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.CouponClassifier;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.CouponExtractor;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.coupon.CouponExtractorFactory;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.model.Block;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.model.TextInfo;
import eu.C4299a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p258k6.AbstractC6327a;
import p522w9.AbstractC11001cd;
import p530wt.InterfaceC11517c;
import p602z2.C12972h;
import p602z2.InterfaceC12973i;
import p606z6.C13042j;

/* JADX INFO: renamed from: bl.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1140a implements InterfaceC11517c, ImageFileManager.PrepareListener, InterfaceC12973i {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f5014a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5015b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f5016c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f5017d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f5018e;

    public /* synthetic */ C1140a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.f5014a = obj;
        this.f5015b = obj2;
        this.f5016c = obj3;
        this.f5017d = obj4;
        this.f5018e = obj5;
    }

    @Override // p530wt.InterfaceC11517c
    /* JADX INFO: renamed from: a */
    public void mo2798a(C4299a c4299a) {
        Iterator it;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        TextInfo textInfo = (TextInfo) this.f5014a;
        CouponClassifier couponClassifier = (CouponClassifier) this.f5015b;
        LoggerBase loggerBase = couponClassifier.f17206b;
        SolutionConfig solutionConfig = couponClassifier.f17205a;
        Context context = (Context) this.f5016c;
        Uri uri = (Uri) this.f5017d;
        BarcodeEntity barcodeEntity = (BarcodeEntity) this.f5018e;
        List list = CouponClassifier.f17202d;
        List<String> list2 = textInfo.f17470c;
        int i11 = 10;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list2, 10));
        for (String str : list2) {
            List supportedLanguages = solutionConfig.getScreenClassificationConfig().getLanguagePolicy().getSupportedLanguages();
            String lowerCase = str.toLowerCase(Locale.ROOT);
            AbstractC6405j.m14277e(lowerCase, "toLowerCase(...)");
            if (!supportedLanguages.contains(lowerCase)) {
                str = str.equals("ca") ? "pt" : "en";
            }
            arrayList.add(str);
        }
        List listM15755q0 = AbstractC7332o.m15755q0(AbstractC7332o.m15712B(arrayList), 2);
        int i12 = 0;
        loggerBase.mo6511c("extractMembershipResult: languages " + listM15755q0, new Object[0]);
        Iterator it2 = listM15755q0.iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            try {
                List listM8115b = couponClassifier.m8115b(context, textInfo.f17469b, str2);
                CouponExtractorFactory couponExtractorFactory = CouponExtractorFactory.f17334a;
                Map languageSpecificRule = solutionConfig.getScreenClassificationConfig().getClassificationRules().getLanguageSpecificRule();
                couponExtractorFactory.getClass();
                CouponExtractor couponExtractorM8158a = CouponExtractorFactory.m8158a(str2, languageSpecificRule);
                String string = uri.toString();
                AbstractC6405j.m14277e(string, "toString(...)");
                CouponExtractor.Coupon couponM8151b = couponExtractorM8158a.m8151b(context, barcodeEntity, textInfo, string, listM8115b);
                if (couponM8151b != null) {
                    loggerBase.mo6511c("Coupon found", new Object[i12]);
                    if (barcodeEntity != null) {
                        c4299a.m11763b(new MultimodalEntity(barcodeEntity.f16647a, 0.8f, Classification.COUPON, false, couponExtractorM8158a.m8153f(couponM8151b), null, 424));
                        it = it2;
                    } else {
                        ArrayList arrayList2 = textInfo.f17468a;
                        ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(arrayList2, i11));
                        Iterator it3 = arrayList2.iterator();
                        while (it3.hasNext()) {
                            arrayList3.add(((Block) it3.next()).f17465a);
                        }
                        Iterator it4 = arrayList3.iterator();
                        Integer num = null;
                        if (it4.hasNext()) {
                            numValueOf = Integer.valueOf(((Rect) it4.next()).left);
                            while (it4.hasNext()) {
                                Integer numValueOf4 = Integer.valueOf(((Rect) it4.next()).left);
                                if (numValueOf.compareTo(numValueOf4) > 0) {
                                    numValueOf = numValueOf4;
                                }
                            }
                        } else {
                            numValueOf = null;
                        }
                        int iIntValue = numValueOf != null ? numValueOf.intValue() : i12;
                        Iterator it5 = arrayList3.iterator();
                        if (it5.hasNext()) {
                            numValueOf2 = Integer.valueOf(((Rect) it5.next()).top);
                            while (it5.hasNext()) {
                                Integer numValueOf5 = Integer.valueOf(((Rect) it5.next()).top);
                                if (numValueOf2.compareTo(numValueOf5) > 0) {
                                    numValueOf2 = numValueOf5;
                                }
                            }
                        } else {
                            numValueOf2 = null;
                        }
                        int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : 0;
                        Iterator it6 = arrayList3.iterator();
                        if (it6.hasNext()) {
                            numValueOf3 = Integer.valueOf(((Rect) it6.next()).right);
                            while (it6.hasNext()) {
                                Iterator it7 = it2;
                                Integer numValueOf6 = Integer.valueOf(((Rect) it6.next()).right);
                                if (numValueOf3.compareTo(numValueOf6) < 0) {
                                    numValueOf3 = numValueOf6;
                                }
                                it2 = it7;
                            }
                        } else {
                            numValueOf3 = null;
                        }
                        it = it2;
                        int iIntValue3 = numValueOf3 != null ? numValueOf3.intValue() : 0;
                        Iterator it8 = arrayList3.iterator();
                        if (it8.hasNext()) {
                            Integer numValueOf7 = Integer.valueOf(((Rect) it8.next()).bottom);
                            while (it8.hasNext()) {
                                Integer numValueOf8 = Integer.valueOf(((Rect) it8.next()).bottom);
                                if (numValueOf7.compareTo(numValueOf8) < 0) {
                                    numValueOf7 = numValueOf8;
                                }
                            }
                            num = numValueOf7;
                        }
                        c4299a.m11763b(new MultimodalEntity(new Rect(iIntValue, iIntValue2, iIntValue3, num != null ? num.intValue() : 0), couponM8151b.f17309h != null ? 1.0f : 0.5f, Classification.COUPON, false, couponExtractorM8158a.m8153f(couponM8151b), null, 424));
                    }
                } else {
                    it = it2;
                }
                it2 = it;
                i11 = 10;
                i12 = 0;
            } catch (Exception e2) {
                c4299a.m11764c(e2);
                return;
            }
        }
        c4299a.m11762a();
    }

    @Override // p602z2.InterfaceC12973i
    /* JADX INFO: renamed from: c */
    public Object mo2799c(final C12972h c12972h) {
        Executor executor = (Executor) this.f5014a;
        final C13042j c13042j = (C13042j) this.f5015b;
        final String str = (String) this.f5016c;
        final Function0 function0 = (Function0) this.f5017d;
        final C0533f0 c0533f0 = (C0533f0) this.f5018e;
        executor.execute(new Runnable() { // from class: z6.g0
            @Override // java.lang.Runnable
            public final void run() {
                String label = str;
                Function0 function1 = function0;
                C0533f0 c0533f1 = c0533f0;
                C12972h c12972h2 = c12972h;
                c13042j.getClass();
                boolean zM14184a = AbstractC6327a.m14184a();
                if (zM14184a) {
                    try {
                        AbstractC6405j.m14278f(label, "label");
                        Trace.beginSection(AbstractC11001cd.m20352a(label));
                    } catch (Throwable th2) {
                        if (zM14184a) {
                            Trace.endSection();
                        }
                        throw th2;
                    }
                }
                try {
                    function1.invoke();
                    C13033e0 c13033e0 = C13035f0.f48174b;
                    c0533f1.m1502e(c13033e0);
                    c12972h2.m22514a(c13033e0);
                } catch (Throwable th3) {
                    c0533f1.m1502e(new C13029c0(th3));
                    c12972h2.m22515b(th3);
                }
                if (zM14184a) {
                    Trace.endSection();
                }
            }
        });
        return Unit.f28134a;
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.image.ImageFileManager.PrepareListener
    /* JADX INFO: renamed from: g */
    public void mo388g(BitmapEncoder.Result result, String str, Bitmap bitmap) {
        MainUiViewForStandAlone mainUiViewForStandAlone = (MainUiViewForStandAlone) this.f5014a;
        TextData textData = (TextData) this.f5015b;
        List list = (List) this.f5016c;
        GlobalScreenshotFileManager.ScreenshotFileState screenshotFileState = (GlobalScreenshotFileManager.ScreenshotFileState) this.f5017d;
        Boolean bool = (Boolean) this.f5018e;
        int i11 = MainUiViewForStandAlone.f14724b3;
        List list2 = ((TextEntity) list.get(0)).f16757d;
        Context context = mainUiViewForStandAlone.f14789c;
        CaptureTextExtractionData captureTextExtractionData = new CaptureTextExtractionData(textData, list2, MediaUtils.m6432b(context, screenshotFileState.f13366b), bool.booleanValue() ? screenshotFileState.f13366b : null);
        CaptureTextExtractionDataHolder.f15101a.getClass();
        CaptureTextExtractionDataHolder.m7437b(captureTextExtractionData);
        mainUiViewForStandAlone.setProgressVisibilityForTextExtraction(false);
        DeviceUtils.m6306c(context);
        Intent intent = new Intent(context, (Class<?>) CaptureTextExtractionActivity.class);
        String strM6282G = DeviceUtils.m6282G(context);
        if (strM6282G == null || !strM6282G.equals(context.getPackageName())) {
            intent.setFlags(268468224);
        } else {
            intent.setFlags(335544320);
        }
        intent.putExtra("global_screenshot_param", mainUiViewForStandAlone.f14778B2);
        String str2 = mainUiViewForStandAlone.f14729L2;
        mainUiViewForStandAlone.m7334k();
        intent.putExtra("image_file_path", ScrollCaptureUtil.m7447a(context, str2));
        intent.putExtra("webdata", mainUiViewForStandAlone.f14783L);
        intent.putExtra("isPartialCapture", mainUiViewForStandAlone.m7336m());
        intent.putExtra("appPackageName", strM6282G);
        if (DeviceUtils.m6337r0()) {
            MainUiViewForStandAlone.setLaunchOverFocusedTask(intent);
        }
        context.startActivity(intent);
        mainUiViewForStandAlone.m7301D(bitmap, str);
        mainUiViewForStandAlone.m7330c(true);
    }
}
