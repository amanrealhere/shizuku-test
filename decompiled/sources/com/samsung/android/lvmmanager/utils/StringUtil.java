package com.samsung.android.lvmmanager.utils;

import com.google.protobuf.ByteString;

/* JADX INFO: loaded from: classes.dex */
public class StringUtil {
    public static boolean isNullOrEmpty(String input) {
        return input == null || input.isEmpty() || input.trim().isEmpty();
    }

    public static boolean isNullOrEmpty(ByteString input) {
        return input == null || input.size() == 0;
    }
}
