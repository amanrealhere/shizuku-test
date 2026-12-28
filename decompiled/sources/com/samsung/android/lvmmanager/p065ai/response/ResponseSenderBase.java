package com.samsung.android.lvmmanager.p065ai.response;

import com.google.protobuf.ByteString;
import com.samsung.android.lvmmanager.utils.LogFilter;
import com.samsung.android.lvmmanager.utils.StringUtil;
import com.samsung.android.lvmmanager.utils.Utils;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class ResponseSenderBase implements ResponseSender {
    private static final String TAG = "LVM_ResponseSenderBase";

    public ArrayList<String> convertAndRemoveFromByteStringToBase64(ArrayList<ByteString> resultArray) {
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator<ByteString> it = resultArray.iterator();
        while (it.hasNext()) {
            ByteString next = it.next();
            it.remove();
            arrayList.add(Utils.convertByteStringToBase64(next));
        }
        resultArray.clear();
        return arrayList;
    }

    public int getBase64ResultNoneNullCnt(ArrayList<String> resultArray) {
        int i11 = 0;
        for (int i12 = 0; i12 < resultArray.size(); i12++) {
            if (!StringUtil.isNullOrEmpty(resultArray.get(i12))) {
                i11++;
            }
        }
        LogFilter.m8460i(TAG, "@getResultNoneNullCnt, none null result count is " + i11);
        return i11;
    }

    public int getByteStringResultNoneNullCnt(ArrayList<ByteString> resultArray) {
        int i11 = 0;
        for (int i12 = 0; i12 < resultArray.size(); i12++) {
            if (!StringUtil.isNullOrEmpty(resultArray.get(i12))) {
                i11++;
            }
        }
        LogFilter.m8460i(TAG, "@getResultNoneNullCnt, none null result count is " + i11);
        return i11;
    }
}
