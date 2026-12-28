package com.samsung.android.app.sdk.deepsky.objectcapture.utils;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.Log;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p104dv.AbstractC4040a;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/utils/BitmapUtil;", "", "<init>", "()V", "TAG", "", "resizeBitmapByScale", "Landroid/graphics/Bitmap;", TextConst.KEY_PARAM_SOURCE, WiggleAnimationConfig.KEY_SCALE, "", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class BitmapUtil {
    public static final BitmapUtil INSTANCE = new BitmapUtil();
    private static final String TAG = "BitmapUtil";

    private BitmapUtil() {
    }

    public final Bitmap resizeBitmapByScale(Bitmap source, float scale) {
        AbstractC6405j.m14278f(source, "source");
        int iM11465b = AbstractC4040a.m11465b(source.getWidth() * scale);
        int iM11465b2 = AbstractC4040a.m11465b(source.getHeight() * scale);
        if (iM11465b <= 0 || iM11465b2 <= 0) {
            Log.w(TAG, AbstractC6317a.m14167k("resizeBitmapByScale failed {", "x", ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT, iM11465b, iM11465b2));
            return null;
        }
        if (iM11465b == source.getWidth() && iM11465b2 == source.getHeight()) {
            return source;
        }
        Bitmap.Config config = source.getConfig();
        AbstractC6405j.m14275c(config);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iM11465b, iM11465b2, config);
        AbstractC6405j.m14277e(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.scale(scale, scale);
        canvas.drawBitmap(source, 0.0f, 0.0f, new Paint(6));
        return bitmapCreateBitmap;
    }
}
