package com.samsung.android.app.smartcapture.baseutil.samsungaccount;

import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.TranslationTokenInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"com/samsung/android/app/smartcapture/baseutil/samsungaccount/SamsungAccountCommonActivity$getTranslateListener$1", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/TextExtractionDrawHelper$TranslateCapsuleClickListener;", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SamsungAccountCommonActivity$getTranslateListener$1 implements TextExtractionDrawHelper.TranslateCapsuleClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ SamsungAccountCommonActivity f13358a;

    public SamsungAccountCommonActivity$getTranslateListener$1(SamsungAccountCommonActivity samsungAccountCommonActivity) {
        this.f13358a = samsungAccountCommonActivity;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.selectionui.TextExtractionDrawHelper.TranslateCapsuleClickListener
    public final void onClick(boolean z9) {
        SamsungAccountCommonActivity samsungAccountCommonActivity = this.f13358a;
        if (!z9) {
            int i11 = SamsungAccountCommonActivity.f13346D2;
            samsungAccountCommonActivity.getClass();
        } else {
            TextExtractionDrawHelper textExtractionDrawHelper = samsungAccountCommonActivity.f13351t2;
            AbstractC6405j.m14275c(textExtractionDrawHelper);
            textExtractionDrawHelper.startImageTranslation(new TranslationTokenInfo(samsungAccountCommonActivity.f13354w2, "", "", "", ""), new SamsungAccountCommonActivity$translateClick$1());
        }
    }
}
