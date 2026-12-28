package com.samsung.android.app.smartcapture.solution.solutionadapter.text;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.samsung.android.app.sdk.deepsky.textextraction.TextExtraction;
import com.samsung.android.app.sdk.deepsky.textextraction.TextExtractionProvider;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.ImageOverlayHelper;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import com.samsung.android.app.smartcapture.solution.model.TranslatableTextEntity;
import com.samsung.android.app.smartcapture.solution.model.TranslationConfig;
import com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/text/DeepskyTextTranslationChecker;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/SolutionAdapter;", "<init>", "()V", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class DeepskyTextTranslationChecker implements SolutionAdapter {

    /* JADX INFO: renamed from: a */
    public static final DeepskyTextTranslationChecker f17594a = new DeepskyTextTranslationChecker();

    private DeepskyTextTranslationChecker() {
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.SolutionAdapter
    /* JADX INFO: renamed from: b */
    public final List mo8047b(Context context, Bitmap bitmap, List collectedOnScreenEntityList, ScreenAiOption screenAiOption, ScreenAiContext screenAiContext) {
        ImageOverlayHelper imageOverlayHelper;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(collectedOnScreenEntityList, "collectedOnScreenEntityList");
        TranslationConfig translationConfig = screenAiContext.f16482e;
        if (translationConfig != null) {
            TextExtraction textExtraction = TextExtractionProvider.INSTANCE.with(context).getTextExtraction();
            boolean z9 = false;
            List listM15779i = null;
            if (textExtraction == null || (imageOverlayHelper = textExtraction.getImageOverlayHelper(context)) == null) {
                imageOverlayHelper = null;
            } else {
                imageOverlayHelper.setNeedToDownloadLangPack(true);
                imageOverlayHelper.setCheckImageMinimumSizeOnTranslation(false);
                ImageOverlayHelper.setTranslationThreshold$default(imageOverlayHelper, translationConfig.f16762a, translationConfig.f16763b, false, 4, null);
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectedOnScreenEntityList) {
                if (obj instanceof TextEntity) {
                    arrayList.add(obj);
                }
            }
            TextEntity textEntity = (TextEntity) AbstractC7332o.m15722J(arrayList);
            if (textEntity != null) {
                Rect rect = textEntity.f16754a;
                if (imageOverlayHelper != null && imageOverlayHelper.isAvailable(new TextData(textEntity.f16755b, null, 2, null), bitmap)) {
                    z9 = true;
                }
                listM15779i = AbstractC7333p.m15779i(new TranslatableTextEntity(rect, translationConfig, z9));
            }
            if (listM15779i != null) {
                return listM15779i;
            }
        }
        return C7339v.f30921a;
    }
}
