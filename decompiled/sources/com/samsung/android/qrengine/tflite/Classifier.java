package com.samsung.android.qrengine.tflite;

import android.graphics.Bitmap;
import android.graphics.RectF;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes2.dex */
public interface Classifier {

    public static class Recognition {
        private final Float confidence;
        private final String data;

        /* JADX INFO: renamed from: id */
        private final String f17914id;
        private RectF innerLocation;
        private RectF location;
        private final String title;
        private final String type;

        public Recognition(String str, String str2, Float f11, RectF rectF, String str3, String str4, RectF rectF2) {
            this.f17914id = str;
            this.title = str2;
            this.confidence = f11;
            this.location = rectF;
            this.type = str3;
            this.data = str4;
            this.innerLocation = rectF2;
        }

        public Float getConfidence() {
            return this.confidence;
        }

        public String getData() {
            return this.data;
        }

        public String getId() {
            return this.f17914id;
        }

        public RectF getInnerLocation() {
            return new RectF(this.innerLocation);
        }

        public RectF getLocation() {
            return new RectF(this.location);
        }

        public String getTitle() {
            return this.title;
        }

        public String getType() {
            return this.type;
        }

        public void setInnerLocation(RectF rectF) {
            this.innerLocation = rectF;
        }

        public void setLocation(RectF rectF) {
            this.location = rectF;
        }

        public String toString() {
            String strM167s = this.f17914id != null ? AbstractC0073a.m167s(new StringBuilder("["), this.f17914id, "] ") : "";
            if (this.title != null) {
                strM167s = AbstractC0073a.m167s(AbstractC0073a.m170v(strM167s), this.title, " ");
            }
            if (this.confidence != null) {
                StringBuilder sbM170v = AbstractC0073a.m170v(strM167s);
                sbM170v.append(String.format("(%.1f%%) ", Float.valueOf(this.confidence.floatValue() * 100.0f)));
                strM167s = sbM170v.toString();
            }
            if (this.location != null) {
                StringBuilder sbM170v2 = AbstractC0073a.m170v(strM167s);
                sbM170v2.append(this.location);
                sbM170v2.append(" ");
                strM167s = sbM170v2.toString();
            }
            if (this.type != null) {
                strM167s = AbstractC0073a.m167s(AbstractC0073a.m170v(strM167s), this.type, " ");
            }
            if (this.data != null) {
                strM167s = AbstractC0073a.m167s(AbstractC0073a.m170v(strM167s), this.data, " ");
            }
            if (this.innerLocation != null) {
                StringBuilder sbM170v3 = AbstractC0073a.m170v(strM167s);
                sbM170v3.append(this.innerLocation);
                sbM170v3.append(" ");
                strM167s = sbM170v3.toString();
            }
            return strM167s.trim();
        }
    }

    void close();

    void enableStatLogging(boolean z9);

    String getStatString();

    int recognizeImage(Bitmap bitmap, byte[] bArr, int i11, int i12, int[] iArr, RectF[] rectFArr);

    void setNumThreads(int i11);

    void setUseNNAPI(boolean z9);
}
