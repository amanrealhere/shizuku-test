package com.samsung.android.sdk.scs.p071ai.text.category;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.samsung.android.lvmmanager.p065ai.direct.C2824b;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import com.samsung.android.sdk.scs.base.feature.Feature;
import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sdk.scs.p071ai.text.TextConstants;
import com.samsung.android.sdk.scs.p071ai.text.TextServiceExecutor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import p008a7.CallableC0125d;
import p474u9.AbstractC10177l0;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
public class DocumentCategoryClassifier {
    private static final Set<String> SUPPORTED_COUNTRY = (Set) Stream.of((Object[]) new String[]{"US", "GB", "CA", "KR"}).collect(Collectors.collectingAndThen(Collectors.toSet(), new C2824b(6)));
    private static final String TAG = "ScsApi@DocumentCategoryClassifier";
    private final boolean isDocumentCategoryClassifierSupported;
    private TextServiceExecutor mServiceExecutor;

    public static class ClassifyOptions {
        String country;
        String language;
        String requestType;

        public ClassifyOptions(RequestType requestType) {
            this.requestType = requestType.name();
        }

        public String getCountry() {
            return this.country;
        }

        public String getLanguage() {
            return this.language;
        }

        public String getRequestType() {
            return this.requestType;
        }

        public ClassifyOptions setCountry(String str) {
            this.country = str;
            return this;
        }

        public ClassifyOptions setLanguage(String str) {
            this.language = str;
            return this;
        }
    }

    public enum RequestType {
        MESSAGE,
        NOTIFICATION
    }

    public DocumentCategoryClassifier(Context context) {
        this.isDocumentCategoryClassifierSupported = Feature.checkFeature(context, "FEATURE_TEXT_GET_DOCUMENT_CATEGORY") == 0;
        initConnection(context);
    }

    private void initConnection(Context context) {
        Log.m9289d(TAG, "initConnection");
        this.mServiceExecutor = new TextServiceExecutor(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$classifySynchronously$2(String str, ClassifyOptions classifyOptions) throws Exception {
        ArrayList arrayList = new ArrayList();
        ArrayList<String> arrayList2 = new ArrayList<>();
        arrayList2.add(str);
        String language = classifyOptions.getLanguage() != null ? classifyOptions.getLanguage() : Locale.getDefault().getLanguage();
        Bundle bundleCall = null;
        try {
            ContentResolver textContentResolver = this.mServiceExecutor.getTextContentResolver();
            Bundle bundle = new Bundle();
            bundle.putString("language", language);
            bundle.putString(TextConst.KEY_PARAM_REQUEST_TYPE, classifyOptions.getRequestType());
            bundle.putString(TextConst.KEY_PARAM_COUNTRY, classifyOptions.getCountry());
            bundle.putStringArrayList(TextConst.KEY_PARAM_STRING, arrayList2);
            bundleCall = textContentResolver.call(Uri.parse(TextConst.URI_STRING), TextConst.METHOD_GET_CATEGORY_CLASSIFY, (String) null, bundle);
        } catch (Exception e2) {
            Log.m9292e(TAG, "Exception :: classifySynchronously ", e2);
        }
        if (bundleCall == null) {
            Log.m9291e(TAG, "DocumentCategoryClassifier.classify(). ContentResolver result is null!!");
            return arrayList;
        }
        int i11 = bundleCall.getInt("resultCode");
        if (i11 != 1) {
            AbstractC2834b.m8506w(i11, "unexpected resultCode!!! resultCode: ", TAG);
            return arrayList;
        }
        long[] longArray = bundleCall.getLongArray(TextConst.KEY_DOCUMENT_CATEGORY_ID_ARRAY);
        ArrayList<String> stringArrayList = bundleCall.getStringArrayList(TextConst.KEY_DOCUMENT_CATEGORY_NAME_LIST);
        double[] doubleArray = bundleCall.getDoubleArray(TextConst.KEY_DOCUMENT_CATEGORY_SCORE_ARRAY);
        if (longArray == null || stringArrayList == null || doubleArray == null) {
            Log.m9291e(TAG, "null!! categoryIdArray: " + Arrays.toString(longArray) + ", categoryNameList: " + stringArrayList + ", categoryScoreArray: " + Arrays.toString(doubleArray));
            return arrayList;
        }
        int length = longArray.length;
        if (length != stringArrayList.size() || length != doubleArray.length) {
            StringBuilder sbM19444j = AbstractC10177l0.m19444j(length, "unexpected size!!! : ", " vs ");
            sbM19444j.append(stringArrayList.size());
            sbM19444j.append(" vs ");
            sbM19444j.append(doubleArray.length);
            Log.m9291e(TAG, sbM19444j.toString());
            return arrayList;
        }
        for (int i12 = 0; i12 < length; i12++) {
            DocumentCategory documentCategory = new DocumentCategory();
            documentCategory.setId(Long.valueOf(longArray[i12]));
            documentCategory.setName(stringArrayList.get(i12));
            documentCategory.setScore(doubleArray[i12]);
            arrayList.add(documentCategory);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Map lambda$getCategoryInfo$1(RequestType requestType, String str) throws Exception {
        HashMap map = new HashMap();
        try {
            ContentResolver textContentResolver = this.mServiceExecutor.getTextContentResolver();
            Bundle bundle = new Bundle();
            bundle.putString(TextConst.KEY_PARAM_REQUEST_TYPE, requestType.name());
            bundle.putString("language", str);
            Bundle bundleCall = textContentResolver.call(Uri.parse(TextConst.URI_STRING), TextConst.METHOD_GET_CATEGORY_INFO, (String) null, bundle);
            if (bundleCall == null) {
                Log.m9291e(TAG, "DocumentCategoryClassifier.getCategoryInfo(). ContentResolver result is null!!");
                return null;
            }
            int i11 = bundleCall.getInt("resultCode");
            if (i11 != 1) {
                Log.m9291e(TAG, "unexpected resultCode!!! resultCode: " + i11);
                return null;
            }
            long[] longArray = bundleCall.getLongArray(TextConst.KEY_DOCUMENT_CATEGORY_ID_ARRAY);
            ArrayList<String> stringArrayList = bundleCall.getStringArrayList(TextConst.KEY_DOCUMENT_CATEGORY_NAME_LIST);
            if (longArray != null && stringArrayList != null) {
                int length = longArray.length;
                if (length == stringArrayList.size()) {
                    for (int i12 = 0; i12 < length; i12++) {
                        map.put(stringArrayList.get(i12), Long.valueOf(longArray[i12]));
                    }
                    return map;
                }
                Log.m9291e(TAG, "unexpected size!!! : " + length + " vs " + stringArrayList.size());
                return null;
            }
            Log.m9291e(TAG, "null!! categoryIdArray: " + Arrays.toString(longArray) + ", categoryNameList: " + stringArrayList);
            return null;
        } catch (Exception e2) {
            Log.m9292e(TAG, "Exception :: getCategoryInfo", e2);
            return map;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$isSupported$0(RequestType requestType, String str, String str2) throws Exception {
        try {
            ContentResolver textContentResolver = this.mServiceExecutor.getTextContentResolver();
            Bundle bundle = new Bundle();
            bundle.putString(TextConst.KEY_PARAM_REQUEST_TYPE, requestType.name());
            bundle.putString("language", str);
            bundle.putString(TextConst.KEY_PARAM_COUNTRY, str2);
            Bundle bundleCall = textContentResolver.call(Uri.parse(TextConst.URI_STRING), TextConst.METHOD_GET_CATEGORY_SUPPORTED, (String) null, bundle);
            if (bundleCall == null) {
                Log.m9291e(TAG, "DocumentCategory.isSupported(). ContentResolver result is null!!");
                return Boolean.FALSE;
            }
            if (bundleCall.isEmpty()) {
                Log.m9291e(TAG, "DocumentCategory.isSupported(). result is empty!! App version is lower than Sdk so just check in static Array");
                return (requestType != RequestType.MESSAGE || str2 == null) ? Boolean.FALSE : Boolean.valueOf(SUPPORTED_COUNTRY.contains(str2.toUpperCase()));
            }
            int i11 = bundleCall.getInt("resultCode");
            if (i11 == 1) {
                return Boolean.valueOf(bundleCall.getBoolean(TextConst.KEY_TEXT_SUPPORTED_BOOLEAN));
            }
            Log.m9291e(TAG, "unexpected resultCode!!! resultCode: " + i11);
            return Boolean.FALSE;
        } catch (Exception e2) {
            Log.m9292e(TAG, "Exception :: isSupported", e2);
            return Boolean.FALSE;
        }
    }

    public Task<List<DocumentCategory>> classify(String str, ClassifyOptions classifyOptions) {
        Log.m9289d(TAG, "DocumentCategory classify for singleDocument");
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add(str);
        return classify(arrayList, classifyOptions);
    }

    public List<DocumentCategory> classifySynchronously(String str, ClassifyOptions classifyOptions) {
        List<DocumentCategory> list = Collections.EMPTY_LIST;
        Log.m9289d(TAG, "DocumentCategory classify synchronously for singleDocument");
        if (!this.isDocumentCategoryClassifierSupported) {
            Log.m9291e(TAG, "Feature.FEATURE_TEXT_GET_DOCUMENT_CATEGORY not supported!");
            return list;
        }
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Future futureSubmit = executorServiceNewSingleThreadExecutor.submit(new CallableC0125d(1, this, classifyOptions, str));
        try {
            return (List) futureSubmit.get(3000L, TimeUnit.MILLISECONDS);
        } catch (TimeoutException e2) {
            futureSubmit.cancel(true);
            Log.m9291e(TAG, "Timeout in classifySynchronously : " + e2.getMessage());
            List list2 = Collections.EMPTY_LIST;
            return list;
        } catch (Exception e11) {
            Log.m9291e(TAG, "Exception occurred in classifySynchronously : " + e11.getMessage());
            List list3 = Collections.EMPTY_LIST;
            return list;
        } finally {
            executorServiceNewSingleThreadExecutor.shutdownNow();
        }
    }

    public Map<String, Long> getCategoryInfo(RequestType requestType, String str) {
        Log.m9289d(TAG, "DocumentCategory getCategoryInfo - language : " + str);
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Future futureSubmit = executorServiceNewSingleThreadExecutor.submit(new CallableC0125d(this, requestType, str, 2));
        try {
            return (Map) futureSubmit.get(3000L, TimeUnit.MILLISECONDS);
        } catch (TimeoutException e2) {
            futureSubmit.cancel(true);
            Log.m9291e(TAG, "Timeout getCategoryInfo : " + e2.getMessage());
            return null;
        } catch (Exception e11) {
            Log.m9291e(TAG, "Exception occurred in getCategoryInfo : " + e11.getMessage());
            return null;
        } finally {
            executorServiceNewSingleThreadExecutor.shutdownNow();
        }
    }

    public Task<List<DocumentSimilarity>> isSimilar(String str, ArrayList<String> arrayList, ClassifyOptions classifyOptions) {
        Log.m9289d(TAG, "DocumentCategory isSimilar for multiple target");
        SimilarityRunnable similarityRunnable = new SimilarityRunnable(this.mServiceExecutor);
        int length = str.length();
        Integer numValueOf = Integer.valueOf(TextConstants.MAX_INPUT_LENGTH);
        if (length > 100000) {
            Log.m9293i(TAG, String.format("DocumentCategory isSimilar source input length(%d) exceed MAX_VAL(%d), so cut to %d", Integer.valueOf(length), numValueOf, numValueOf));
            str = str.substring(length - TextConstants.MAX_INPUT_LENGTH, length);
        }
        ArrayList<String> arrayList2 = new ArrayList<>();
        for (String strSubstring : arrayList) {
            int length2 = strSubstring.length();
            if (length2 > 100000) {
                Log.m9293i(TAG, String.format("DocumentCategory isSimilar target input length(%d) exceed MAX_VAL(%d), so cut to %d", Integer.valueOf(length2), numValueOf, numValueOf));
                strSubstring = strSubstring.substring(length2 - TextConstants.MAX_INPUT_LENGTH, length2);
            }
            arrayList2.add(strSubstring);
        }
        similarityRunnable.setSourceText(str);
        similarityRunnable.setTargetTextList(arrayList2);
        similarityRunnable.setOptions(classifyOptions);
        this.mServiceExecutor.execute(similarityRunnable);
        return similarityRunnable.getTask();
    }

    public boolean isSupported(final RequestType requestType, final String str, final String str2) {
        Boolean bool;
        StringBuilder sbM17555p = AbstractC8471a.m17555p("DocumentCategory isSupported - requestType : ", requestType.name(), ", language : ", str, ", country : ");
        sbM17555p.append(str2);
        Log.m9289d(TAG, sbM17555p.toString());
        if (!this.isDocumentCategoryClassifierSupported && requestType == RequestType.MESSAGE) {
            return false;
        }
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Future futureSubmit = executorServiceNewSingleThreadExecutor.submit(new Callable() { // from class: com.samsung.android.sdk.scs.ai.text.category.a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f18435a.lambda$isSupported$0(requestType, str, str2);
            }
        });
        try {
            try {
                bool = (Boolean) futureSubmit.get(3000L, TimeUnit.MILLISECONDS);
            } catch (TimeoutException e2) {
                futureSubmit.cancel(true);
                Log.m9291e(TAG, "Timeout in isSupported : " + e2.getMessage());
                bool = Boolean.FALSE;
            } catch (Exception e11) {
                Log.m9291e(TAG, "Exception occurred in isSupported : " + e11.getMessage());
                bool = Boolean.FALSE;
            }
            return bool.booleanValue();
        } finally {
            executorServiceNewSingleThreadExecutor.shutdownNow();
        }
    }

    public Task<List<DocumentCategory>> classify(ArrayList<String> arrayList, ClassifyOptions classifyOptions) {
        Integer numValueOf = Integer.valueOf(TextConstants.MAX_INPUT_LENGTH);
        Log.m9289d(TAG, "DocumentCategory classify for multiDocuments");
        CategoryClassifyRunnable categoryClassifyRunnable = new CategoryClassifyRunnable(this.mServiceExecutor);
        ArrayList<String> arrayList2 = new ArrayList<>();
        for (String strSubstring : arrayList) {
            if (strSubstring != null) {
                int length = strSubstring.length();
                if (length > 100000) {
                    Log.m9293i(TAG, String.format("DocumentCategory classify input length(%d) exceed MAX_VAL(%d), so cut to %d", Integer.valueOf(length), numValueOf, numValueOf));
                    strSubstring = strSubstring.substring(length - TextConstants.MAX_INPUT_LENGTH, length);
                }
                arrayList2.add(strSubstring);
            }
        }
        categoryClassifyRunnable.setTextList(arrayList2);
        categoryClassifyRunnable.setOptions(classifyOptions);
        this.mServiceExecutor.execute(categoryClassifyRunnable);
        return categoryClassifyRunnable.getTask();
    }
}
