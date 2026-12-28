package com.samsung.android.sdk.scs.p071ai.asr;

import android.content.SharedPreferences;
import java.util.Arrays;
import java.util.Locale;
import java.util.function.Function;
import java.util.stream.Stream;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.asr.g */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2944g implements Function {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18296a;

    public /* synthetic */ C2944g(int i11) {
        this.f18296a = i11;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f18296a) {
            case 0:
                return Arrays.stream((DictationType[]) obj);
            case 1:
                return RecognitionConfig.Builder.lambda$addDictationType$0((Stream) obj);
            case 2:
                return RecognitionConfig.Builder.lambda$removeDictationType$1((Stream) obj);
            case 3:
                return ((Locale) obj).toLanguageTag();
            case 4:
                return ((SharedPreferences) obj).edit();
            default:
                return Boolean.valueOf(((SharedPreferences.Editor) obj).commit());
        }
    }
}
