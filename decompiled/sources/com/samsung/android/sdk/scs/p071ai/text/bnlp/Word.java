package com.samsung.android.sdk.scs.p071ai.text.bnlp;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class Word extends AbstractRawTextHolder {
    protected List<Token> tokenList;

    public Word() {
    }

    public void addToken(Token token) {
        if (this.tokenList == null) {
            this.tokenList = new ArrayList();
        }
        this.tokenList.add(token);
    }

    public List<Token> getTokenList() {
        return this.tokenList;
    }

    public int indexOf(Token token) {
        List<Token> list = this.tokenList;
        if (list == null) {
            return -1;
        }
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            Token token2 = this.tokenList.get(i11);
            if (token2.getPosition() == token.getPosition() && token2.getRawText().equals(token.getRawText())) {
                return i11;
            }
        }
        return -1;
    }

    public void setTokenList(List<Token> list) {
        this.tokenList = list;
    }

    public String toString() {
        return this.rawText;
    }

    public Word(String str) {
        super(str);
    }

    public Word(String str, int i11) {
        super(str, i11);
    }

    public Word(String str, int i11, List<Token> list) {
        super(str, i11);
        this.tokenList = list;
    }
}
