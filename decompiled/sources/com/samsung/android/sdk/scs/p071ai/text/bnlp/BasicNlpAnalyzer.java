package com.samsung.android.sdk.scs.p071ai.text.bnlp;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.samsung.android.lvmmanager.p065ai.direct.C2824b;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import com.samsung.android.sdk.scs.base.feature.Feature;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sdk.scs.p071ai.text.TextConstants;
import com.samsung.android.sdk.scs.p071ai.text.TextServiceExecutor;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import p008a7.CallableC0148o0;

/* JADX INFO: loaded from: classes2.dex */
public class BasicNlpAnalyzer {
    private static final Set<String> SUPPORTED_LANGUAGE = (Set) Stream.of((Object[]) new String[]{"EN", "DE", "ES", "FR", "IT", "KO", "ZH"}).collect(Collectors.collectingAndThen(Collectors.toSet(), new C2824b(6)));
    private static final String TAG = "ScsApi@BasicNlpAnalyzer";
    private final boolean isBnlpSupported;
    private final boolean isBnlpTokenSupported;
    private TextServiceExecutor mServiceExecutor;

    public BasicNlpAnalyzer(Context context) {
        this.isBnlpSupported = Feature.checkFeature(context, "FEATURE_TEXT_GET_BNLP") == 0;
        this.isBnlpTokenSupported = Feature.checkFeature(context, "FEATURE_TEXT_GET_BNLP_TOKEN") == 0;
        Log.m9289d(TAG, "initConnection");
        this.mServiceExecutor = new TextServiceExecutor(context);
    }

    private List<Sentence> analyzeCore(String str, String str2, boolean z9) {
        ArrayList arrayList = new ArrayList();
        Bundle bundleRequestAnalyze = requestAnalyze(str, str2, z9, false, false);
        if (bundleRequestAnalyze == null) {
            Log.m9291e(TAG, "BasicNlpAnalyzer.analyze(). ContentResolver result is null!");
            return arrayList;
        }
        int i11 = bundleRequestAnalyze.getInt("resultCode");
        if (i11 != 1) {
            AbstractC2834b.m8506w(i11, "unexpected resultCode!!! resultCode: ", TAG);
            return arrayList;
        }
        ArrayList<String> stringArrayList = bundleRequestAnalyze.getStringArrayList(TextConst.KEY_SENTENCE_RAW_TEXT_LIST);
        ArrayList<Integer> integerArrayList = bundleRequestAnalyze.getIntegerArrayList(TextConst.KEY_SENTENCE_POSITION_LIST);
        ArrayList arrayList2 = (ArrayList) bundleRequestAnalyze.getSerializable(TextConst.KEY_WORD_RAW_TEXT_LIST);
        ArrayList arrayList3 = (ArrayList) bundleRequestAnalyze.getSerializable(TextConst.KEY_WORD_POSITION_LIST);
        ArrayList arrayList4 = (ArrayList) bundleRequestAnalyze.getSerializable(TextConst.KEY_TOKEN_RAW_TEXT_LIST);
        ArrayList arrayList5 = (ArrayList) bundleRequestAnalyze.getSerializable(TextConst.KEY_TOKEN_POSITION_LIST);
        ArrayList arrayList6 = (ArrayList) bundleRequestAnalyze.getSerializable(TextConst.KEY_TOKEN_POS_TAG_LIST);
        ArrayList arrayList7 = (ArrayList) bundleRequestAnalyze.getSerializable(TextConst.KEY_TOKEN_STEM_LIST);
        ArrayList arrayList8 = (ArrayList) bundleRequestAnalyze.getSerializable(TextConst.KEY_TOKEN_LEMMA_LIST);
        ArrayList arrayList9 = (ArrayList) bundleRequestAnalyze.getSerializable(TextConst.KEY_TOKEN_MP_TAGS_LIST);
        if (stringArrayList == null || integerArrayList == null || arrayList2 == null || arrayList3 == null || arrayList4 == null || arrayList5 == null || arrayList6 == null) {
            Log.m9291e(TAG, "null!! sentenceRawTextList: " + stringArrayList + ", sentencePositionList: " + integerArrayList + ", wordRawTextList: " + arrayList2 + ", wordPositionList: " + arrayList3 + ", tokenRawTextList: " + arrayList4 + ", tokenPositionList: " + arrayList5 + ", tokenPosTagList: " + arrayList6);
            return arrayList;
        }
        int size = integerArrayList.size();
        int i12 = 0;
        while (i12 < size) {
            ArrayList arrayList10 = (ArrayList) arrayList2.get(i12);
            ArrayList arrayList11 = (ArrayList) arrayList3.get(i12);
            ArrayList arrayList12 = (ArrayList) arrayList4.get(i12);
            int i13 = size;
            ArrayList arrayList13 = (ArrayList) arrayList5.get(i12);
            ArrayList arrayList14 = arrayList6;
            ArrayList arrayList15 = (ArrayList) arrayList6.get(i12);
            ArrayList arrayList16 = arrayList7;
            ArrayList arrayList17 = (ArrayList) arrayList7.get(i12);
            ArrayList arrayList18 = arrayList8;
            ArrayList arrayList19 = (ArrayList) arrayList8.get(i12);
            ArrayList arrayList20 = arrayList9;
            ArrayList arrayList21 = (ArrayList) arrayList9.get(i12);
            ArrayList arrayList22 = arrayList5;
            ArrayList arrayList23 = new ArrayList();
            ArrayList arrayList24 = arrayList4;
            int size2 = arrayList11.size();
            ArrayList arrayList25 = arrayList3;
            int i14 = 0;
            while (i14 < size2) {
                int i15 = size2;
                ArrayList arrayList26 = (ArrayList) arrayList12.get(i14);
                ArrayList arrayList27 = arrayList13;
                ArrayList arrayList28 = (ArrayList) arrayList13.get(i14);
                ArrayList arrayList29 = arrayList15;
                ArrayList arrayList30 = (ArrayList) arrayList15.get(i14);
                ArrayList arrayList31 = arrayList17;
                ArrayList arrayList32 = (ArrayList) arrayList17.get(i14);
                ArrayList arrayList33 = arrayList19;
                ArrayList arrayList34 = (ArrayList) arrayList19.get(i14);
                ArrayList arrayList35 = arrayList21;
                ArrayList arrayList36 = (ArrayList) arrayList21.get(i14);
                ArrayList arrayList37 = arrayList12;
                ArrayList arrayList38 = new ArrayList();
                ArrayList arrayList39 = arrayList2;
                int size3 = arrayList28.size();
                ArrayList arrayList40 = arrayList;
                for (int i16 = 0; i16 < size3; i16++) {
                    arrayList38.add(new Token((String) arrayList26.get(i16), ((Integer) arrayList28.get(i16)).intValue(), (String) arrayList30.get(i16), (String) arrayList32.get(i16), (String) arrayList34.get(i16), (String) arrayList36.get(i16)));
                }
                arrayList23.add(new Word((String) arrayList10.get(i14), ((Integer) arrayList11.get(i14)).intValue(), arrayList38));
                i14++;
                arrayList12 = arrayList37;
                size2 = i15;
                arrayList13 = arrayList27;
                arrayList15 = arrayList29;
                arrayList17 = arrayList31;
                arrayList19 = arrayList33;
                arrayList21 = arrayList35;
                arrayList2 = arrayList39;
                arrayList = arrayList40;
            }
            ArrayList arrayList41 = arrayList;
            arrayList41.add(new Sentence(stringArrayList.get(i12), integerArrayList.get(i12).intValue(), arrayList23));
            i12++;
            size = i13;
            arrayList6 = arrayList14;
            arrayList7 = arrayList16;
            arrayList = arrayList41;
            arrayList5 = arrayList22;
            arrayList8 = arrayList18;
            arrayList9 = arrayList20;
            arrayList4 = arrayList24;
            arrayList3 = arrayList25;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$isSupportedLanguage$0(String str) throws Exception {
        try {
            ContentResolver textContentResolver = this.mServiceExecutor.getTextContentResolver();
            Bundle bundle = new Bundle();
            bundle.putString("language", str);
            Bundle bundleCall = textContentResolver.call(Uri.parse(TextConst.URI_STRING), TextConst.METHOD_GET_BNLP_SUPPORTED, (String) null, bundle);
            if (bundleCall == null) {
                Log.m9291e(TAG, "BasicNlpAnalyzer.isSupported(). ContentResolver result is null!!");
                return Boolean.FALSE;
            }
            if (bundleCall.isEmpty()) {
                Log.m9291e(TAG, "BasicNlpAnalyzer.isSupported(). result is empty!! App version is lower than Sdk so just check in static Array");
                return Boolean.valueOf(SUPPORTED_LANGUAGE.contains(str.toUpperCase()));
            }
            int i11 = bundleCall.getInt("resultCode");
            if (i11 == 1) {
                return Boolean.valueOf(bundleCall.getBoolean(TextConst.KEY_TEXT_SUPPORTED_BOOLEAN));
            }
            Log.m9291e(TAG, "unexpected resultCode!!! resultCode: " + i11);
            return Boolean.FALSE;
        } catch (Exception e2) {
            Log.m9292e(TAG, "Exception :: isSupportedLanguage", e2);
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Bundle lambda$requestAnalyze$1(String str, String str2, boolean z9, boolean z11, boolean z12) throws Exception {
        Integer numValueOf = Integer.valueOf(TextConstants.MAX_INPUT_LENGTH);
        try {
            int length = str.length();
            if (length > 100000) {
                Log.m9293i(TAG, String.format("BasicNLP input length(%d) exceed MAX_VAL(%d), so cut to %d", Integer.valueOf(length), numValueOf, numValueOf));
                str = str.substring(0, TextConstants.MAX_INPUT_LENGTH);
            }
            ContentResolver textContentResolver = this.mServiceExecutor.getTextContentResolver();
            Bundle bundle = new Bundle();
            bundle.putString("language", str2);
            bundle.putString(TextConst.KEY_PARAM_STRING, str);
            bundle.putBoolean(TextConst.KEY_PARAM_KEEP_SYLLABLE, z9);
            bundle.putBoolean(TextConst.KEY_PARAM_LIGHT_MODEL, z11);
            Uri uri = Uri.parse(TextConst.URI_STRING);
            return z12 ? textContentResolver.call(uri, TextConst.METHOD_GET_BNLP_TOKEN, (String) null, bundle) : textContentResolver.call(uri, TextConst.METHOD_GET_BNLP, (String) null, bundle);
        } catch (Exception e2) {
            Log.m9292e(TAG, "Exception :: requestAnalyze", e2);
            return null;
        }
    }

    private Bundle requestAnalyze(final String str, final String str2, final boolean z9, final boolean z11, final boolean z12) {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Future futureSubmit = executorServiceNewSingleThreadExecutor.submit(new Callable() { // from class: com.samsung.android.sdk.scs.ai.text.bnlp.a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f18429a.lambda$requestAnalyze$1(str2, str, z9, z12, z11);
            }
        });
        try {
            return (Bundle) futureSubmit.get(3000L, TimeUnit.MILLISECONDS);
        } catch (TimeoutException e2) {
            futureSubmit.cancel(true);
            Log.m9291e(TAG, "Timeout in requestAnalyze : " + e2.getMessage());
            return null;
        } catch (Exception e11) {
            Log.m9291e(TAG, "Exception occurred in requestAnalyze : " + e11.getMessage());
            return null;
        } finally {
            executorServiceNewSingleThreadExecutor.shutdownNow();
        }
    }

    public List<Sentence> analyze(String str, String str2) {
        Log.m9289d(TAG, "BasicNLP analyze - language : " + str);
        if (this.isBnlpSupported) {
            return analyzeCore(str, str2, false);
        }
        Log.m9291e(TAG, "Feature.FEATURE_TEXT_GET_BNLP not supported!");
        return new ArrayList();
    }

    public List<Token> analyzeToken(String str, String str2) {
        return analyzeToken(str, str2, false);
    }

    public boolean isSupportedLanguage(String str) {
        Boolean bool;
        Log.m9289d(TAG, "BasicNlpAnalyzer isSupportedLanguage : " + str);
        if (!this.isBnlpSupported) {
            return false;
        }
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Future futureSubmit = executorServiceNewSingleThreadExecutor.submit(new CallableC0148o0(2, this, str));
        try {
            try {
                bool = (Boolean) futureSubmit.get(3000L, TimeUnit.MILLISECONDS);
            } catch (TimeoutException e2) {
                futureSubmit.cancel(true);
                Log.m9291e(TAG, "Timeout in isSupportedLanguage : " + e2.getMessage());
                bool = Boolean.FALSE;
            } catch (Exception e11) {
                Log.m9291e(TAG, "Exception occurred in isSupportedLanguage : " + e11.getMessage());
                bool = Boolean.FALSE;
            }
            return bool.booleanValue();
        } finally {
            executorServiceNewSingleThreadExecutor.shutdownNow();
        }
    }

    public List<Token> analyzeToken(String str, String str2, boolean z9) {
        return analyzeToken(str, str2, z9, false);
    }

    public List<Token> analyzeToken(String str, String str2, boolean z9, boolean z11) {
        Log.m9289d(TAG, "BasicNLP analyzeToken - language : " + str);
        ArrayList arrayList = new ArrayList();
        if (!this.isBnlpTokenSupported) {
            Log.m9291e(TAG, "Feature.FEATURE_TEXT_GET_BNLP_TOKEN not supported!");
            return arrayList;
        }
        Bundle bundleRequestAnalyze = requestAnalyze(str, str2, z9, true, z11);
        if (bundleRequestAnalyze == null) {
            Log.m9291e(TAG, "BasicNlpAnalyzer.analyzeToken(). ContentResolver result is null!");
            return arrayList;
        }
        int i11 = bundleRequestAnalyze.getInt("resultCode");
        if (i11 != 1) {
            AbstractC2834b.m8506w(i11, "unexpected resultCode!!! resultCode: ", TAG);
            return arrayList;
        }
        ArrayList<String> stringArrayList = bundleRequestAnalyze.getStringArrayList(TextConst.KEY_TOKEN_RAW_TEXT_LIST);
        ArrayList<Integer> integerArrayList = bundleRequestAnalyze.getIntegerArrayList(TextConst.KEY_TOKEN_POSITION_LIST);
        ArrayList<String> stringArrayList2 = bundleRequestAnalyze.getStringArrayList(TextConst.KEY_TOKEN_POS_TAG_LIST);
        ArrayList<String> stringArrayList3 = bundleRequestAnalyze.getStringArrayList(TextConst.KEY_TOKEN_STEM_LIST);
        ArrayList<String> stringArrayList4 = bundleRequestAnalyze.getStringArrayList(TextConst.KEY_TOKEN_LEMMA_LIST);
        ArrayList<String> stringArrayList5 = bundleRequestAnalyze.getStringArrayList(TextConst.KEY_TOKEN_MP_TAGS_LIST);
        if (stringArrayList != null && integerArrayList != null && stringArrayList2 != null && stringArrayList3 != null && stringArrayList4 != null && stringArrayList5 != null) {
            int size = integerArrayList.size();
            for (int i12 = 0; i12 < size; i12++) {
                arrayList.add(new Token(stringArrayList.get(i12), integerArrayList.get(i12).intValue(), stringArrayList2.get(i12), stringArrayList3.get(i12), stringArrayList4.get(i12), stringArrayList5.get(i12)));
            }
            return arrayList;
        }
        Log.m9291e(TAG, "null!! tokenRawTextList: " + stringArrayList + ", tokenPositionList: " + integerArrayList + ", tokenPosTagList: " + stringArrayList2 + ", tokenStemList: " + stringArrayList3 + ", tokenLemmaList: " + stringArrayList4 + ", tokenMpTagsList: " + stringArrayList5);
        return arrayList;
    }

    public List<Sentence> analyze(String str, String str2, boolean z9) {
        Log.m9289d(TAG, "BasicNLP analyze keepSyllable - language : " + str);
        if (!this.isBnlpTokenSupported) {
            Log.m9291e(TAG, "Feature.FEATURE_TEXT_GET_BNLP_TOKEN not supported!");
            return new ArrayList();
        }
        return analyzeCore(str, str2, z9);
    }
}
