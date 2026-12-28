package com.samsung.android.aidrawing.imagen.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import java.io.ByteArrayOutputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/utils/ImageDecoder;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ImageDecoder {

    /* JADX INFO: renamed from: a */
    public static final ImageDecoder f9331a = new ImageDecoder();

    private ImageDecoder() {
    }

    /* JADX INFO: renamed from: a */
    public static Bitmap m4985a(String base64String) {
        AbstractC6405j.m14278f(base64String, "base64String");
        byte[] bArrDecode = Base64.decode(base64String, 0);
        return BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
    }

    /* JADX INFO: renamed from: b */
    public static String m4986b(Bitmap bitmap) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
        AbstractC6405j.m14277e(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    /* JADX INFO: renamed from: c */
    public static String m4987c(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
        AbstractC6405j.m14277e(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }
}
