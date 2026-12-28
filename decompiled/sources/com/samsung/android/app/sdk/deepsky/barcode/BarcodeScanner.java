package com.samsung.android.app.sdk.deepsky.barcode;

import android.graphics.Bitmap;
import com.samsung.android.app.sdk.deepsky.barcode.result.Barcode;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u0006\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/barcode/BarcodeScanner;", "", "Landroid/graphics/Bitmap;", "bitmap", "", "Lcom/samsung/android/app/sdk/deepsky/barcode/result/Barcode;", "process", "(Landroid/graphics/Bitmap;)Ljava/util/List;", "", "maxCount", "(Landroid/graphics/Bitmap;I)Ljava/util/List;", "deepsky-sdk-barcode-9.5.3_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public interface BarcodeScanner {
    List<Barcode> process(Bitmap bitmap);

    List<Barcode> process(Bitmap bitmap, int maxCount);
}
