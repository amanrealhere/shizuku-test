package com.samsung.android.sdk.ocr;

import android.os.Looper;
import android.util.Log;
import com.google.protobuf.EnumC1814f0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class SafeCloser {
    private static final String TAG = "SafeCloser";
    private static final int THREAD_SLEEP_TIME_INTERVAL = 10;
    private final int[] API_CALL_COUNTS;
    private int mInstanceID;

    public SafeCloser(int i11) {
        this.mInstanceID = 0;
        int[] iArr = new int[RecognizerApi.values().length];
        this.API_CALL_COUNTS = iArr;
        this.mInstanceID = i11;
        Arrays.fill(iArr, 0);
    }

    private int getAllApiCallingCount() {
        return Arrays.stream(this.API_CALL_COUNTS).sum();
    }

    private void waitingSeveralTimes(int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            Log.i(TAG, "waitUntilOtherThreadIsDone() : waiting check [" + i12 + "]th");
            try {
                Thread.sleep(10L);
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
            while (getAllApiCallingCount() > 0) {
                try {
                    Thread.sleep(10L);
                } catch (InterruptedException e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    public synchronized void decreaseCallingCountOf(RecognizerApi recognizerApi) {
        int index = recognizerApi.toIndex();
        Log.i(TAG, "decreaseCallingCountOf : [" + this.mInstanceID + "] apiName = " + recognizerApi.toName() + ", apiIndex = " + index);
        StringBuilder sb2 = new StringBuilder("decreaseCallingCountOf : [");
        sb2.append(this.mInstanceID);
        sb2.append("] currCount = ");
        sb2.append(this.API_CALL_COUNTS[index]);
        Log.d(TAG, sb2.toString());
        int[] iArr = this.API_CALL_COUNTS;
        iArr[index] = Math.max(iArr[index] - 1, 0);
        Log.d(TAG, "decreaseCallingCountOf : [" + this.mInstanceID + "] nextCount = " + this.API_CALL_COUNTS[index]);
    }

    public synchronized void increaseCallingCountOf(RecognizerApi recognizerApi) {
        int index = recognizerApi.toIndex();
        Log.i(TAG, "increaseCallingCountOf : [" + this.mInstanceID + "] apiName = " + recognizerApi.toName() + ", apiIndex = " + index);
        StringBuilder sb2 = new StringBuilder("increaseCallingCountOf : [");
        sb2.append(this.mInstanceID);
        sb2.append("] currCount = ");
        sb2.append(this.API_CALL_COUNTS[index]);
        Log.d(TAG, sb2.toString());
        int[] iArr = this.API_CALL_COUNTS;
        iArr[index] = Math.min(iArr[index] + 1, EnumC1814f0.EDITION_MAX_VALUE);
        Log.d(TAG, "increaseCallingCountOf : [" + this.mInstanceID + "] nextCount = " + this.API_CALL_COUNTS[index]);
    }

    public void waitUntilOtherThreadIsDone() {
        int allApiCallingCount = getAllApiCallingCount();
        Log.i(TAG, "waitUntilOtherThreadIsDone() : [" + this.mInstanceID + "] workingApiCount = " + allApiCallingCount);
        if (allApiCallingCount > 0) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                Log.i(TAG, "waitUntilOtherThreadIsDone() : This is main thread, so cannot wait!");
                return;
            }
            Log.i(TAG, "waitUntilOtherThreadIsDone() : This is worker thread, so wait until ocr process will be done.");
            waitingSeveralTimes(2);
            Log.i(TAG, "waitUntilOtherThreadIsDone() : workingApiCount is 0, so resume this thread.");
        }
    }
}
