package com.samsung.android.sdk.scs.p071ai.asr;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.samsung.android.sivs.p073ai.sdkcommon.asr.BTCLocaleInfo;
import com.samsung.android.sivs.p073ai.sdkcommon.asr.LocaleInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.asr.f */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2943f implements Function {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18295a;

    public /* synthetic */ C2943f(int i11) {
        this.f18295a = i11;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f18295a) {
            case 0:
                return ExpiringData.lambda$new$0(obj);
            case 1:
                return Environment.lambda$getSupportedBTCLocaleInfosFromCP$24((Bundle) obj);
            case 2:
                return Environment.lambda$isBilingualAsrSupported$15((Bundle) obj);
            case 3:
                return Environment.lambda$getURI$19((Context) obj);
            case 4:
                return Integer.valueOf(((LocaleInfo) obj).getOrder());
            case 5:
                return Environment.lambda$getSupportedLocalesFromCP$21((ConnectionType) obj);
            case 6:
                return Environment.lambda$getSupportedLocalesFromCP$23((Bundle) obj);
            case 7:
                return ((ArrayList) obj).stream();
            case 8:
                return Locale.forLanguageTag((String) obj);
            case 9:
                return Environment.lambda$isLidValidPairSupported$17((Bundle) obj);
            case 10:
                return Environment.lambda$getSupportedBTCLocaleInfosFromCP$26((ArrayList) obj);
            case 11:
                return Environment.lambda$getAvailableLocalesForAudioToTranslation$14((Bundle) obj);
            case 12:
                return Environment.createLocaleInfo((Locale) obj);
            case 13:
                return Environment.lambda$getSupportedServerLists$28((Bundle) obj);
            case 14:
                return Environment.lambda$getSupportedServerLists$29((ArrayList) obj);
            case 15:
                return Environment.lambda$getSupportedLocaleInfos$7((Bundle) obj);
            case 16:
                return Environment.lambda$getSupportedLocaleInfos$8((List) obj);
            case 17:
                return Environment.lambda$isLidValidPair$18((Bundle) obj);
            case 18:
                return Environment.lambda$isExtModeCallSupported$16((Bundle) obj);
            case 19:
                return Environment.lambda$getDictationTermsOfServiceUrl$13((Bundle) obj);
            case 20:
                return Uri.parse((String) obj);
            case 21:
                return Environment.lambda$getConfigURI$20((Context) obj);
            case 22:
                return ((Context) obj).getContentResolver();
            case 23:
                return Environment.getSupportedLocalesFromCP((Context) obj);
            case 24:
                return Integer.valueOf(((BTCLocaleInfo) obj).getOrder());
            case 25:
                return Environment.lambda$static$0((List) obj);
            case 26:
                return Environment.lambda$static$1((List) obj);
            case 27:
                return Environment.lambda$static$2((List) obj);
            case 28:
                return Environment.lambda$static$3((String) obj);
            default:
                return ((Supplier) obj).get();
        }
    }
}
