package com.samsung.android.sdk.scs.p071ai.extension.lts;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/* JADX INFO: loaded from: classes2.dex */
class CompressionSummary {

    /* JADX INFO: renamed from: N */
    private int f18339N;
    private final String TAG;
    private List<String> chunkedSummarySentence;
    private List<Integer> dividedCount;
    private Queue<Integer> dividedCountQueue;
    private Queue<Queue<Integer>> dividedNQueue;
    private Queue<String> summarySentence;

    public CompressionSummary() {
        this.TAG = "CompressionSummary";
        this.dividedCount = new ArrayList();
        this.dividedCountQueue = new LinkedList();
        this.dividedNQueue = new LinkedList();
        this.summarySentence = new LinkedList();
        this.chunkedSummarySentence = new ArrayList();
        this.f18339N = 4;
    }

    public int addSentence(String str) {
        this.summarySentence.add(str);
        return this.summarySentence.size();
    }

    public Queue<Queue<Integer>> balanceGroup() {
        int i11;
        this.dividedNQueue.clear();
        for (int i12 = 0; i12 < this.dividedCount.size(); i12++) {
            LinkedList linkedList = new LinkedList();
            this.dividedNQueue.add(linkedList);
            int iIntValue = this.dividedCount.get(i12).intValue();
            int iCeil = this.f18339N;
            if (iIntValue > iCeil) {
                if (iCeil - (this.dividedCount.get(i12).intValue() % this.f18339N) > Math.ceil(((double) this.dividedCount.get(i12).intValue()) / ((double) this.f18339N))) {
                    iCeil = (int) Math.ceil(((double) this.dividedCount.get(i12).intValue()) / Math.ceil(((double) this.dividedCount.get(i12).intValue()) / ((double) this.f18339N)));
                }
                int iIntValue2 = this.dividedCount.get(i12).intValue();
                while (iIntValue2 >= 0) {
                    if (iIntValue2 > iCeil) {
                        int i13 = iIntValue2 % iCeil == 0 ? iCeil : iCeil - 1;
                        int i14 = i13;
                        i11 = iIntValue2 - i13;
                        iIntValue2 = i14;
                    } else {
                        i11 = -iIntValue2;
                    }
                    linkedList.add(Integer.valueOf(iIntValue2));
                    iIntValue2 = i11;
                }
            } else {
                Integer num = this.dividedCount.get(i12);
                num.intValue();
                linkedList.add(num);
            }
        }
        Log.i("CompressionSummary", "dividedNQueue " + this.dividedNQueue);
        return this.dividedNQueue;
    }

    public List<Integer> divideAndCeil(int i11) {
        this.dividedCount.clear();
        this.dividedCountQueue.clear();
        if (i11 <= 0) {
            return this.dividedCount;
        }
        this.dividedCount.add(Integer.valueOf(i11));
        int iCeil = i11;
        while (iCeil > 1) {
            iCeil = (int) Math.ceil(((double) iCeil) / ((double) this.f18339N));
            this.dividedCount.add(Integer.valueOf(iCeil));
        }
        if (i11 <= this.f18339N) {
            this.dividedCount.add(1);
        }
        Log.i("CompressionSummary", "dividedCount" + this.dividedCount);
        this.dividedCountQueue.addAll(this.dividedCount);
        return this.dividedCount;
    }

    public List<String> getChunkedSummarySentence() {
        return this.chunkedSummarySentence;
    }

    public List<String> getChunkedSummarySentenceList() {
        this.chunkedSummarySentence.clear();
        Queue<Integer> queuePoll = this.dividedNQueue.poll();
        Integer numPoll = this.dividedCountQueue.poll();
        if (numPoll.intValue() != this.summarySentence.size()) {
            Log.e("CompressionSummary", "size error Text size " + this.summarySentence.size() + " Q size " + numPoll);
        }
        if (queuePoll == null) {
            return new ArrayList();
        }
        int i11 = 0;
        while (!queuePoll.isEmpty()) {
            Integer numPoll2 = queuePoll.poll();
            this.chunkedSummarySentence.add("");
            for (int i12 = 0; i12 < numPoll2.intValue(); i12++) {
                this.chunkedSummarySentence.set(i11, this.chunkedSummarySentence.get(i11) + this.summarySentence.poll() + " ");
            }
            i11++;
        }
        this.summarySentence.clear();
        return this.chunkedSummarySentence;
    }

    public List<Integer> getDividedCount() {
        return this.dividedCount;
    }

    public Queue<Queue<Integer>> getDividedNQueue() {
        return this.dividedNQueue;
    }

    public int getSeparateN() {
        return this.f18339N;
    }

    public String getSummary() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<String> it = getSummarySentence().iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
        }
        return sb2.toString();
    }

    public Queue<String> getSummarySentence() {
        return new LinkedList(this.summarySentence);
    }

    public void setChunkedSummarySentence(List<String> list) {
        this.chunkedSummarySentence = list;
    }

    public void setDividedCount(List<Integer> list) {
        this.dividedCount = list;
        this.dividedCountQueue.addAll(list);
    }

    public void setDividedNQueue(Queue<Queue<Integer>> queue) {
        this.dividedNQueue = queue;
    }

    public CompressionSummary(int i11) {
        this.TAG = "CompressionSummary";
        this.dividedCount = new ArrayList();
        this.dividedCountQueue = new LinkedList();
        this.dividedNQueue = new LinkedList();
        this.summarySentence = new LinkedList();
        this.chunkedSummarySentence = new ArrayList();
        this.f18339N = i11;
    }
}
