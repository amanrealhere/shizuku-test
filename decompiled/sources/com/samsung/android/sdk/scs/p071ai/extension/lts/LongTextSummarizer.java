package com.samsung.android.sdk.scs.p071ai.extension.lts;

import android.content.Context;
import android.util.Log;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.scs.p069ai.sdkcommon.suggestion.SuggestionConst;
import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sdk.scs.p071ai.AiServices;
import com.samsung.android.sdk.scs.p071ai.language.AppInfo;
import com.samsung.android.sdk.scs.p071ai.language.Result;
import com.samsung.android.sdk.scs.p071ai.language.SummarizeLevel;
import com.samsung.android.sdk.scs.p071ai.language.SummarizeSubTask;
import com.samsung.android.sdk.scs.p071ai.language.Summarizer;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p008a7.RunnableC0127e;
import p015ak.RunnableC0272g;

/* JADX INFO: loaded from: classes2.dex */
public class LongTextSummarizer implements ILongTextSummarizer {
    private static final int SEPARATE_N = 4;
    private final int[] DEPTH_LEVEL;
    private final String TAG;
    private final AppInfo.Builder appinfoBuilder;
    private OnCompleteListener<LtsResult> clientCallback;
    CompressionSummary compressionSummary;
    Context context;
    private int depthLevel;
    private boolean isCanceled;
    AtomicBoolean isProcessing;
    private Iterator<String> iterator;
    LtsResult ltsResult;
    private int mMaxTokenCount;
    private final Summarizer mSummarizer;
    Boolean needToaddContent;
    AtomicBoolean run;
    List<String> separatedTextList;
    Thread thread;

    public LongTextSummarizer(Context context, Summarizer summarizer) {
        this.TAG = "LongTextSummarizer";
        this.isProcessing = new AtomicBoolean(false);
        this.run = new AtomicBoolean(false);
        this.DEPTH_LEVEL = new int[]{1, 2, 3};
        this.depthLevel = 1;
        this.needToaddContent = Boolean.FALSE;
        this.appinfoBuilder = new AppInfo.Builder();
        this.mMaxTokenCount = SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
        this.isCanceled = false;
        this.mSummarizer = summarizer;
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: callback, reason: merged with bridge method [inline-methods] */
    public void lambda$summarize$4(Task<Result> task, CompletableFuture<Integer> completableFuture) {
        int i11;
        int i12;
        if (!this.isProcessing.get()) {
            Log.d("LongTextSummarizer", "processing is stopped. do not call callback method.");
            return;
        }
        if (!task.isSuccessful()) {
            Exception exception = task.getException();
            if (exception != null) {
                handleCallback(new LtsResult(getErrorMessage(exception), false), true);
                Log.e("LongTextSummarizer", "failed: " + exception.getMessage());
            } else {
                handleCallback(new LtsResult("Unknown error occurred.", false), true);
                Log.e("LongTextSummarizer", "failed: Unknown error occurred.");
            }
            completableFuture.complete(-1);
            return;
        }
        String content = task.getResult().getContent();
        int iAddSentence = this.compressionSummary.addSentence(content);
        if (!this.needToaddContent.booleanValue()) {
            int i13 = this.depthLevel;
            if (i13 == 0 || i13 == 1) {
                if (this.compressionSummary.getDividedNQueue().element().size() <= 1 && this.compressionSummary.getDividedNQueue().element().element().intValue() == 1) {
                    this.needToaddContent = Boolean.TRUE;
                }
            } else if (i13 != 2) {
                if (this.compressionSummary.getDividedNQueue().element().size() <= 4) {
                    this.needToaddContent = Boolean.TRUE;
                }
            } else if (this.compressionSummary.getDividedNQueue().element().size() <= 1) {
                this.needToaddContent = Boolean.TRUE;
            }
        }
        if (this.needToaddContent.booleanValue()) {
            this.ltsResult.setContent(content);
        }
        this.ltsResult.increaseRepeatCount();
        handleCallback(this.ltsResult, false);
        if (!this.iterator.hasNext()) {
            int i14 = this.depthLevel;
            int[] iArr = this.DEPTH_LEVEL;
            int i15 = iArr[0];
            if ((i14 == i15 && iAddSentence == i15) || ((i14 == (i11 = iArr[1]) && iAddSentence <= i11) || (i14 == (i12 = iArr[2]) && iAddSentence <= i12))) {
                completableFuture.complete(0);
                Log.i("LongTextSummarizer", "summary : " + this.compressionSummary.getSummary());
                handleCallback(null, false);
                return;
            }
            this.iterator = this.compressionSummary.getChunkedSummarySentenceList().iterator();
        }
        completableFuture.complete(1);
    }

    private static String getErrorMessage(Exception exc) {
        return (exc == null || exc.getMessage() == null) ? "unknown error" : exc.getMessage();
    }

    private void handleCallback(LtsResult ltsResult, boolean z9) {
        if (z9) {
            if (this.isCanceled) {
                this.isCanceled = false;
                ltsResult.setContent("Client Error Cancel");
            }
            this.clientCallback.onError(ltsResult);
            this.isProcessing.set(false);
            return;
        }
        if (ltsResult != null) {
            this.clientCallback.onNext(ltsResult);
        } else {
            this.clientCallback.onComplete();
            this.isProcessing.set(false);
        }
    }

    private void initialize(Context context, String str) {
        this.context = context;
        this.separatedTextList = new ArrayList();
        this.compressionSummary = new CompressionSummary(4);
        TextManager.getChunkSenteneList(str, this.separatedTextList);
        this.iterator = this.separatedTextList.iterator();
        this.compressionSummary.divideAndCeil(this.separatedTextList.size());
        if (this.depthLevel > this.compressionSummary.getDividedCount().size()) {
            this.depthLevel = this.compressionSummary.getDividedCount().size();
        }
        this.compressionSummary.balanceGroup();
        int iIntValue = 0;
        for (int i11 = 0; i11 < this.compressionSummary.getDividedCount().size() - this.depthLevel; i11++) {
            iIntValue += this.compressionSummary.getDividedCount().get(i11).intValue();
        }
        this.ltsResult = new LtsResult(iIntValue, "", true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$process$2(String str, AtomicReference atomicReference) {
        long j11;
        CompletableFuture completableFuture = new CompletableFuture();
        AppInfo appInfoBuild = new AppInfo.Builder().setRequestType(AppInfo.RequestType.ONDEVICE).build();
        this.mSummarizer.getTokenCount(appInfoBuild, str, SummarizeLevel.BRIEFLY, SummarizeSubTask.ARTICLE, new HashMap()).addOnCompleteListener(new C2985b(this, completableFuture, 0));
        boolean z9 = true;
        try {
            AtomicReference atomicReference2 = atomicReference;
            atomicReference2.set((Integer) completableFuture.get(120L, TimeUnit.SECONDS));
            if (((Integer) atomicReference2.get()).intValue() > 4096) {
                this.ltsResult.setContent("Token Max Exceeded Error");
                this.ltsResult.setTokenCount(((Integer) atomicReference2.get()).intValue());
                handleCallback(this.ltsResult, true);
                return;
            }
            if (((Integer) atomicReference2.get()).intValue() <= 0) {
                handleCallback(new LtsResult("Token Calculation Error", false), true);
                return;
            }
            if (((Integer) atomicReference2.get()).intValue() > 0) {
                int iCeil = (int) Math.ceil(((double) (((Integer) atomicReference2.get()).intValue() - 100)) / ((double) (this.mMaxTokenCount - 100)));
                int i11 = 3;
                boolean z11 = true;
                while (true) {
                    int i12 = i11 - 1;
                    if (i11 == 0 || !z11) {
                        break;
                    }
                    double d11 = iCeil;
                    int iCeil2 = (int) Math.ceil(((double) str.length()) / d11);
                    int iCeil3 = (int) Math.ceil(((double) ((Integer) atomicReference2.get()).intValue()) / d11);
                    Log.i("LongTextSummarizer", "text size :" + str.length() + " needToSeparatedCount " + iCeil + " before maxSeparatedTextSize : " + iCeil2);
                    int i13 = this.mMaxTokenCount;
                    int i14 = i13 - iCeil3;
                    boolean z12 = z9;
                    double d12 = ((double) i14) / ((double) i13);
                    int i15 = (int) ((((double) iCeil2) * d12) / (1.0d - d12));
                    StringBuilder sbM8502s = AbstractC2834b.m8502s("estimatedAverageTokenCount : ", " marginTokenCount : ", " marginTokenRate : ", iCeil3, i14);
                    sbM8502s.append(d12);
                    sbM8502s.append(" marginTextLength : ");
                    sbM8502s.append(i15);
                    Log.i("LongTextSummarizer", sbM8502s.toString());
                    iCeil++;
                    this.separatedTextList = new ArrayList();
                    this.compressionSummary = new CompressionSummary(4);
                    TextManager.getChunkSenteneList(str, this.separatedTextList, iCeil2, i15);
                    Iterator<String> it = this.separatedTextList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            j11 = 120;
                            z11 = false;
                            break;
                        }
                        String next = it.next();
                        CompletableFuture completableFuture2 = new CompletableFuture();
                        this.mSummarizer.getTokenCount(appInfoBuild, next, SummarizeLevel.BRIEFLY, SummarizeSubTask.ARTICLE, new HashMap()).addOnCompleteListener(new C2985b(this, completableFuture2, 1));
                        try {
                            j11 = 120;
                            Integer num = (Integer) completableFuture2.get(120L, TimeUnit.SECONDS);
                            if (this.mMaxTokenCount < num.intValue() || num.intValue() <= 0) {
                                z11 = z12;
                                break;
                            }
                        } catch (Exception e2) {
                            handleCallback(new LtsResult("Token Calculation Error", false), z12);
                            Log.e("LongTextSummarizer", "Summarize Exception : " + e2.getMessage());
                            return;
                        }
                    }
                    atomicReference2 = atomicReference;
                    i11 = i12;
                    z9 = true;
                }
                if (z11) {
                    return;
                }
                this.compressionSummary.divideAndCeil(this.separatedTextList.size());
                if (this.depthLevel > this.compressionSummary.getDividedCount().size()) {
                    this.depthLevel = this.compressionSummary.getDividedCount().size();
                }
                this.compressionSummary.balanceGroup();
                int iIntValue = 0;
                for (int i16 = 0; i16 < this.compressionSummary.getDividedCount().size() - this.depthLevel; i16++) {
                    iIntValue += this.compressionSummary.getDividedCount().get(i16).intValue();
                }
                LtsResult ltsResult = new LtsResult(iIntValue, "", true);
                this.ltsResult = ltsResult;
                ltsResult.setTokenCount(((Integer) atomicReference.get()).intValue());
                this.iterator = this.separatedTextList.iterator();
                process();
            }
        } catch (Exception e11) {
            handleCallback(new LtsResult("Token Calculation Error", false), true);
            Log.e("LongTextSummarizer", "Summarize Exception : " + e11.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$request$3() {
        while (this.run.get() && this.iterator.hasNext()) {
            summarize();
        }
        this.isProcessing.set(false);
        this.run.set(false);
    }

    private Boolean postProcess() {
        if (this.isProcessing.compareAndSet(false, true) && this.depthLevel != this.DEPTH_LEVEL[0]) {
            this.iterator = this.compressionSummary.getChunkedSummarySentenceList().iterator();
            this.depthLevel = this.DEPTH_LEVEL[0];
            request();
            return Boolean.TRUE;
        }
        Log.e("LongTextSummarizer", "isProcessing : " + this.isProcessing.get() + " depthLevel : " + this.depthLevel);
        return Boolean.FALSE;
    }

    private void release() {
        Log.i("LongTextSummarizer", "release");
        this.isProcessing.set(false);
        this.run.set(false);
        Thread thread = this.thread;
        if (thread == null || !thread.isAlive()) {
            return;
        }
        this.thread.interrupt();
    }

    private void request() {
        this.thread = new Thread(new RunnableC0272g(9, this));
        this.run.set(true);
        this.thread.start();
    }

    private Boolean summarize() {
        Log.i("LongTextSummarizer", "summarize");
        AppInfo appInfoBuild = this.appinfoBuilder.setStreamingMode(true).setRequestType(AppInfo.RequestType.ONDEVICE).build();
        CompletableFuture completableFuture = new CompletableFuture();
        this.mSummarizer.summarize(appInfoBuild, this.iterator.next(), SummarizeLevel.BRIEFLY, SummarizeSubTask.ARTICLE, new HashMap()).addOnCompleteListener(new C2985b(this, completableFuture, 2));
        try {
            completableFuture.get(120L, TimeUnit.SECONDS);
        } catch (Exception e2) {
            handleCallback(new LtsResult(getErrorMessage(e2), false), true);
            Log.e("LongTextSummarizer", "Summarize Exception : " + e2.getMessage());
            release();
        }
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: tokenCallback, reason: merged with bridge method [inline-methods] */
    public void lambda$process$0(Task<Result> task, CompletableFuture<Integer> completableFuture) {
        if (!task.isSuccessful() || task.getResult() == null) {
            completableFuture.complete(-1);
            Exception exception = task.getException();
            LtsResult ltsResult = new LtsResult(getErrorMessage(exception), false);
            ltsResult.setTask(task);
            handleCallback(ltsResult, true);
            Log.e("LongTextSummarizer", "failed: " + exception.getMessage());
            return;
        }
        String content = task.getResult().getContent();
        Log.d("LongTextSummarizer", "content: " + content);
        Map<String, String> token = TokenParser.getToken(content);
        try {
            int i11 = Integer.parseInt(token.get(SuggestionConst.KEY_PARAM_COUNT));
            int i12 = Integer.parseInt(token.get("countMax"));
            if (i12 <= 0) {
                i12 = SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
            }
            this.mMaxTokenCount = i12;
            Log.i("LongTextSummarizer", "tokenCount : " + i11 + " maxCount : " + this.mMaxTokenCount);
            completableFuture.complete(Integer.valueOf(i11));
        } catch (Exception unused) {
            handleCallback(new LtsResult("Token Calculation Error", false), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: tokenSeparateTextCallback, reason: merged with bridge method [inline-methods] */
    public void lambda$process$1(Task<Result> task, CompletableFuture<Integer> completableFuture) {
        if (!task.isSuccessful() || task.getResult() == null) {
            completableFuture.complete(-1);
            LtsResult ltsResult = new LtsResult(getErrorMessage(task.getException()), false);
            ltsResult.setTask(task);
            handleCallback(ltsResult, true);
            return;
        }
        String content = task.getResult().getContent();
        Log.d("LongTextSummarizer", "content: " + content);
        try {
            int i11 = Integer.parseInt(TokenParser.getToken(content).get(SuggestionConst.KEY_PARAM_COUNT));
            Log.i("LongTextSummarizer", "tokenCount : " + i11);
            completableFuture.complete(Integer.valueOf(i11));
        } catch (Exception unused) {
            completableFuture.complete(-1);
        }
    }

    @Override // com.samsung.android.sdk.scs.p071ai.extension.lts.ILongTextSummarizer
    public void addOnCompleteListener(OnCompleteListener<LtsResult> onCompleteListener) {
        this.clientCallback = onCompleteListener;
    }

    @Override // com.samsung.android.sdk.scs.p071ai.extension.lts.ILongTextSummarizer
    public boolean process(String str) {
        if (!this.isProcessing.compareAndSet(false, true)) {
            Log.e("LongTextSummarizer", "Do not use this object more than once. Please recreate the instance.");
            return false;
        }
        this.isCanceled = false;
        AtomicReference atomicReference = new AtomicReference(0);
        this.ltsResult = new LtsResult(0, "", false);
        this.needToaddContent = Boolean.FALSE;
        new Thread(new RunnableC0127e(this, str, atomicReference, 6)).start();
        return true;
    }

    @Override // com.samsung.android.sdk.scs.p071ai.extension.lts.ILongTextSummarizer
    public void stop() {
        if (this.isProcessing.get()) {
            this.isCanceled = true;
        }
        release();
    }

    private Boolean process() {
        if (!this.iterator.hasNext()) {
            Log.e("LongTextSummarizer", "separatedTextList size :" + this.separatedTextList.size());
            return Boolean.FALSE;
        }
        request();
        return Boolean.TRUE;
    }

    private LongTextSummarizer(Context context, String str) {
        this.TAG = "LongTextSummarizer";
        this.isProcessing = new AtomicBoolean(false);
        this.run = new AtomicBoolean(false);
        this.DEPTH_LEVEL = new int[]{1, 2, 3};
        this.depthLevel = 1;
        this.needToaddContent = Boolean.FALSE;
        this.appinfoBuilder = new AppInfo.Builder();
        this.mMaxTokenCount = SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
        this.isCanceled = false;
        this.mSummarizer = AiServices.getSummarizer(context);
        initialize(context, str);
    }

    private LongTextSummarizer(Context context, String str, int i11) {
        this.TAG = "LongTextSummarizer";
        this.isProcessing = new AtomicBoolean(false);
        this.run = new AtomicBoolean(false);
        int[] iArr = {1, 2, 3};
        this.DEPTH_LEVEL = iArr;
        this.depthLevel = 1;
        this.needToaddContent = Boolean.FALSE;
        this.appinfoBuilder = new AppInfo.Builder();
        this.mMaxTokenCount = SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
        this.isCanceled = false;
        this.mSummarizer = AiServices.getSummarizer(context);
        if (i11 == 0 || i11 == 1) {
            this.depthLevel = iArr[0];
        } else if (i11 != 2) {
            this.depthLevel = iArr[1];
        } else {
            this.depthLevel = iArr[1];
        }
        initialize(context, str);
    }
}
