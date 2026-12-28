package com.samsung.android.sdk.scs.p071ai.text.bnlp;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class Sentence extends AbstractRawTextHolder {
    protected List<Word> wordList;

    public Sentence() {
    }

    public void addWord(Word word) {
        if (this.wordList == null) {
            this.wordList = new ArrayList();
        }
        this.wordList.add(word);
    }

    public List<Word> getWordList() {
        return this.wordList;
    }

    public int indexOf(Word word) {
        List<Word> list = this.wordList;
        if (list == null) {
            return -1;
        }
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            Word word2 = this.wordList.get(i11);
            if (word2.getPosition() == word.getPosition() && word2.getRawText().equals(word.getRawText())) {
                return i11;
            }
        }
        return -1;
    }

    public void setWordList(List<Word> list) {
        this.wordList = list;
    }

    public String toString() {
        return this.rawText;
    }

    public Sentence(String str) {
        super(str);
    }

    public Sentence(String str, int i11) {
        super(str, i11);
    }

    public Sentence(String str, int i11, List<Word> list) {
        super(str, i11);
        this.wordList = list;
    }
}
