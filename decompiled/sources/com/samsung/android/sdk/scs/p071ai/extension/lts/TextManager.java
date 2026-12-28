package com.samsung.android.sdk.scs.p071ai.extension.lts;

import android.content.Context;
import android.util.Log;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class TextManager {
    private static final int DEFAULT_CHUNK_SIZE = 2950;
    private static final String INPUT_FILE_NAME = "summarization_30min.txt";
    private static final String TAG = "TextManager";
    private static final TextChunkContext mTextChunkContext = new TextChunkContext();

    private TextManager() {
    }

    public static void getChunkSenteneList(Context context, List<String> list) {
        list.addAll(mTextChunkContext.chunkTextWithDefaultSize(readInputTextFile(context, INPUT_FILE_NAME)));
    }

    private static String readInputTextFile(Context context, String str) {
        StringBuilder sb2 = new StringBuilder();
        try {
            InputStream inputStreamOpen = context.getAssets().open(str);
            try {
                InputStreamReader inputStreamReader = new InputStreamReader(inputStreamOpen, StandardCharsets.UTF_8);
                try {
                    BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            sb2.append(line);
                            sb2.append(" ");
                        } catch (Throwable th2) {
                            try {
                                bufferedReader.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                        try {
                            inputStreamReader.close();
                        } catch (Throwable th4) {
                            th.addSuppressed(th4);
                        }
                        throw th;
                    }
                    bufferedReader.close();
                    inputStreamReader.close();
                    if (inputStreamOpen != null) {
                        inputStreamOpen.close();
                    }
                } catch (Throwable th5) {
                    inputStreamReader.close();
                    throw th5;
                }
            } catch (Throwable th6) {
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (Throwable th7) {
                        th6.addSuppressed(th7);
                    }
                }
                throw th6;
            }
        } catch (Exception e2) {
            Log.e(TAG, "Error reading input file: " + str, e2);
        }
        return sb2.toString().trim();
    }

    public static void getChunkSenteneList(String str, List<String> list, int i11, int i12) {
        list.addAll(mTextChunkContext.chunkText(str, i11, i12));
    }

    public static void getChunkSenteneList(String str, List<String> list) {
        list.addAll(mTextChunkContext.chunkTextWithDefaultSize(str));
    }
}
