package com.samsung.android.app.smartcapture.smartselect.preview;

import android.graphics.Bitmap;
import android.os.AsyncTask;
import android.os.Handler;
import com.samsung.android.app.sdk.deepsky.objectcapture.utils.ServiceManagerUtil;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.ocr.MOCR;
import com.samsung.android.ocr.MOCRResult;
import java.util.HashMap;
import java.util.Locale;
import p265kk.C6370f;

/* JADX INFO: loaded from: classes.dex */
public class OcrTextExtractor {

    /* JADX INFO: renamed from: a */
    public final int f15894a;

    /* JADX INFO: renamed from: b */
    public C6370f f15895b = null;

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.smartselect.preview.OcrTextExtractor$1 */
    public class C25731 extends HashMap<String, Integer> {
    }

    public class ExtractAsyncTask extends AsyncTask {
        public ExtractAsyncTask() {
        }

        @Override // android.os.AsyncTask
        public final Object doInBackground(Object[] objArr) {
            Bitmap bitmap = (Bitmap) objArr[0];
            MOCR mocr = MOCR.getInstance();
            String text = null;
            if (mocr == null) {
                Log.m6502b("OcrTextExtractor", "MOCR is null!!");
                return null;
            }
            try {
                if (mocr.initialize(OcrTextExtractor.this.f15894a) == 0) {
                    MOCRResult.Page page = new MOCRResult.Page();
                    if (mocr.process_ARGB_bmp(bitmap, page) == 0) {
                        text = page.getText();
                    }
                }
                return text;
            } finally {
                mocr.deinitialize();
            }
        }

        @Override // android.os.AsyncTask
        public final void onCancelled() {
            super.onCancelled();
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(Object obj) {
            String str = (String) obj;
            ShapePreviewActivity shapePreviewActivity = OcrTextExtractor.this.f15895b.f28086a;
            Handler handler = shapePreviewActivity.f16046V3;
            if (str == null || str.length() == 0) {
                Log.m6504d("ShapePreviewActivity", "Extracted text is null or text size is zero");
                handler.sendMessage(handler.obtainMessage(ServiceManagerUtil.MSG_INSERT_CLIPPED_IMAGE_TO_DB));
            } else {
                Log.m6501a("ShapePreviewActivity", "Extracted text length : " + str.length());
                shapePreviewActivity.f16029E3 = str;
                shapePreviewActivity.f16063u3.f15977Q = str;
                handler.sendMessage(handler.obtainMessage(1001));
            }
            super.onPostExecute(obj);
        }

        @Override // android.os.AsyncTask
        public final void onPreExecute() {
            super.onPreExecute();
        }
    }

    public OcrTextExtractor() {
        C25731 c25731 = new C25731();
        c25731.put("en", 1);
        c25731.put("fr", 11);
        c25731.put("de", 13);
        c25731.put("it", 18);
        c25731.put("es", 26);
        c25731.put("ko", 40);
        c25731.put("zh", 60);
        c25731.put("ja", 70);
        c25731.put("pt", 24);
        c25731.put("tr", 30);
        c25731.put("ca", 4);
        c25731.put("hr", 5);
        c25731.put("cs", 6);
        c25731.put("da", 7);
        c25731.put("no", 22);
        c25731.put("nl", 8);
        c25731.put("et", 9);
        c25731.put("fi", 10);
        c25731.put("hu", 14);
        c25731.put("in", 16);
        c25731.put("lv", 19);
        c25731.put("lt", 20);
        c25731.put("pl", 23);
        c25731.put("ro", 25);
        c25731.put("sk", 27);
        c25731.put("sl", 28);
        c25731.put("sv", 29);
        c25731.put("eu", 3);
        c25731.put("gl", 12);
        c25731.put("is", 15);
        c25731.put("ga", 17);
        c25731.put("ms", 21);
        c25731.put("ru", 53);
        c25731.put("bg", 51);
        c25731.put("uk", 55);
        c25731.put("sr", 54);
        c25731.put("uz", 31);
        c25731.put("sq", 2);
        c25731.put("mk", 52);
        c25731.put("ar", 80);
        String language = Locale.getDefault().getLanguage();
        Log.m6504d("OcrTextExtractor", "init language : " + language);
        Integer num = (Integer) c25731.get(language);
        this.f15894a = num != null ? num.intValue() : 1;
    }
}
