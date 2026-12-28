package com.samsung.android.app.smartcapture.smartselect.preview;

import android.graphics.Bitmap;
import android.os.AsyncTask;
import android.os.Handler;
import android.text.Html;
import android.text.TextUtils;
import com.samsung.android.app.smartcapture.baseutil.image.ImageUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Assert;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.smartselect.preview.OcrTextExtractor.ExtractAsyncTask;
import com.samsung.android.content.smartclip.SemSmartClipDataRepository;
import com.samsung.android.content.smartclip.SemSmartClipMetaTag;
import com.samsung.android.content.smartclip.SemSmartClipMetaTagArray;
import com.samsung.android.sdk.ocr.OCRType;
import com.samsung.android.sdk.ocr.Recognizer;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import p265kk.C6370f;
import p265kk.RunnableC6368d;
import p474u9.AbstractC10177l0;
import p578y9.AbstractC12417gd;

/* JADX INFO: loaded from: classes.dex */
class SaveRawImageFileAsyncTask extends AsyncTask {

    /* JADX INFO: renamed from: a */
    public long f15998a;

    /* JADX INFO: renamed from: b */
    public SemSmartClipDataRepository f15999b;

    /* JADX INFO: renamed from: c */
    public C6370f f16000c;

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        Log.m6501a("SaveRawImageFileAsyncTask", "doInBackground");
        this.f15998a = System.currentTimeMillis();
        Bitmap bitmap = (Bitmap) objArr[0];
        String str = (String) objArr[1];
        Assert.m6494b(null, bitmap != null);
        Assert.m6494b(null, str != null);
        String str2 = ImageUtils.f13145b;
        Assert.m6494b(null, bitmap != null);
        if (bitmap == null) {
            Log.m6502b(str2, "encodeImageToRawFile : bitmap is null!");
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Log.m6501a(str2, "encodeImageToRawFile");
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        ImageUtils.f13144a.getClass();
        byte[] bArrM6476m = ImageUtils.m6476m(width);
        byte[] bArrM6476m2 = ImageUtils.m6476m(height);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(width * height * 4);
        bitmap.copyPixelsToBuffer(byteBufferAllocate);
        try {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(new File(str));
                try {
                    fileOutputStream.write(bArrM6476m);
                    fileOutputStream.write(bArrM6476m2);
                    fileOutputStream.write(byteBufferAllocate.array());
                    Log.m6501a(str2, "encodeImageToRawFile : Path :" + str + ", Width :" + width + ", Height :" + height);
                    fileOutputStream.close();
                    Log.m6501a(str2, "encodeImageToRawFile : Encoding finished. elapsed = " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
                    return str;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        AbstractC12417gd.m21935a(fileOutputStream, th2);
                        throw th3;
                    }
                }
            } catch (IOException e2) {
                Log.m6503c(str2, "fileOut", e2);
                return null;
            } catch (SecurityException e11) {
                Log.m6503c(str2, "fileOut", e11);
                return null;
            }
        } catch (NullPointerException e12) {
            Log.m6503c(str2, "File", e12);
        }
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        String strReplaceFirst;
        Log.m6501a("SaveRawImageFileAsyncTask", "onPostExecute : elapsed = " + (System.currentTimeMillis() - this.f15998a));
        SemSmartClipDataRepository semSmartClipDataRepository = this.f15999b;
        SemSmartClipMetaTagArray metaTag = semSmartClipDataRepository.getMetaTag("plain_text");
        SemSmartClipMetaTagArray metaTag2 = semSmartClipDataRepository.getMetaTag("html");
        String value = !metaTag.isEmpty() ? ((SemSmartClipMetaTag) metaTag.get(0)).getValue() : "";
        if (metaTag2.isEmpty()) {
            strReplaceFirst = "";
        } else {
            StringBuilder sb2 = new StringBuilder();
            for (int i11 = 0; i11 < metaTag2.size(); i11++) {
                sb2.append(((SemSmartClipMetaTag) metaTag2.get(i11)).getValue());
            }
            String string = sb2.toString();
            strReplaceFirst = string != null ? Html.fromHtml(string.replaceAll("(?i)<[^/bpd][^>]*>|<p[a-z][^>]*>|<br[a-z][^>]*>|<d[^i][^v][^>]*>|<div[a-z][^>]*>|</[^bpd]+>|</p[a-z]+>|</br[a-z]+>|</d[^i][^v]+>|</div[a-z]+>", " ")).toString().replaceAll("(\\u00A0)", " ").replaceFirst("(^(\\n\\n)|^(\\n))", "") : null;
            if (strReplaceFirst != null) {
                if (strReplaceFirst.length() < 5000) {
                    value = AbstractC10177l0.m19441g(value, strReplaceFirst);
                } else {
                    Log.m6502b("SaveRawImageFileAsyncTask", "getTextToAnalysis : Html text is too long! Len=" + strReplaceFirst.length() + " -> Skipping html text..");
                    strReplaceFirst = "";
                }
            }
        }
        if (TextUtils.getTrimmedLength(strReplaceFirst) <= 0) {
            Log.m6501a("SaveRawImageFileAsyncTask", "getTextToAnalysis : There is no text on HTML tag. Checking HTML_TEXT tag..");
            SemSmartClipMetaTagArray metaTag3 = semSmartClipDataRepository.getMetaTag("html_text");
            StringBuilder sb3 = new StringBuilder();
            for (int i12 = 0; i12 < metaTag3.size(); i12++) {
                sb3.append(((SemSmartClipMetaTag) metaTag3.get(i12)).getValue());
            }
            String string2 = sb3.toString();
            if (string2.length() < 5000) {
                value = AbstractC10177l0.m19441g(value, string2);
            } else {
                Log.m6502b("SaveRawImageFileAsyncTask", "getTextToAnalysis : HTML_TEXT is too long! Len=" + string2.length() + " -> Skipping HTML_TEXT..");
            }
        }
        if (TextUtils.getTrimmedLength(value) <= 0) {
            value = "";
        }
        String str = (String) obj;
        super.onPostExecute(obj);
        ShapePreviewActivity shapePreviewActivity = this.f16000c.f28086a;
        int i13 = ShapePreviewActivity.f16024W3;
        if (str == null || str.isEmpty()) {
            return;
        }
        shapePreviewActivity.f16029E3 = value;
        if (value == null || value.isEmpty()) {
            if (Recognizer.isSupported(shapePreviewActivity.f15934a, OCRType.OCR_ALL)) {
                Log.m6501a("ShapePreviewActivity", "extractTextFromImage()");
                OcrTextExtractor ocrTextExtractor = new OcrTextExtractor();
                ocrTextExtractor.f15895b = new C6370f(shapePreviewActivity);
                ocrTextExtractor.new ExtractAsyncTask().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, shapePreviewActivity.f16026B3);
            } else {
                Log.m6504d("ShapePreviewActivity", "Floating feature for MOCR is not declared. Disable text parsing button.");
                shapePreviewActivity.m7722K();
            }
            shapePreviewActivity.f16029E3 = "";
        } else {
            new Handler().postDelayed(new RunnableC6368d(shapePreviewActivity, 1), 1000L);
        }
        shapePreviewActivity.f16063u3.f15977Q = shapePreviewActivity.f16029E3;
        Log.m6504d("ShapePreviewActivity", "SaveRawImageFileAsyncTask onPostExecute : length of text to analysis : " + shapePreviewActivity.f16029E3.length());
    }
}
