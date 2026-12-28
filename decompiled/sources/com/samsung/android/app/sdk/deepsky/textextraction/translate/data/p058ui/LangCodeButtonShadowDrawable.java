package com.samsung.android.app.sdk.deepsky.textextraction.translate.data.p058ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import com.samsung.android.app.sdk.deepsky.textextraction.R$color;
import com.samsung.android.app.sdk.deepsky.textextraction.R$dimen;
import com.samsung.android.sdk.bixby2.action.ActionHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0000\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J5\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0014\u001a\u00020\u00122\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\u00122\b\b\u0001\u0010\u0016\u001a\u00020\u0012H\u0002¢\u0006\u0002\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/translate/data/ui/LangCodeButtonShadowDrawable;", "Landroid/graphics/drawable/DrawableWrapper;", "context", "Landroid/content/Context;", ActionHandler.ACTION_BACKGROUND, "Landroid/graphics/drawable/Drawable;", "<init>", "(Landroid/content/Context;Landroid/graphics/drawable/Drawable;)V", "ambientShadowPaint", "Landroid/graphics/Paint;", "keyShadowPaint", "shadowRect", "Landroid/graphics/RectF;", "draw", "", "canvas", "Landroid/graphics/Canvas;", "getOpacity", "", "createShadowPaint", "blurRes", "offsetYRes", "colorRes", "(Landroid/content/Context;ILjava/lang/Integer;I)Landroid/graphics/Paint;", "toShadowLayerRadius", "", "figmaBlurPx", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class LangCodeButtonShadowDrawable extends DrawableWrapper {
    private final Paint ambientShadowPaint;
    private final Paint keyShadowPaint;
    private final RectF shadowRect;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LangCodeButtonShadowDrawable(Context context, Drawable background) {
        super(background);
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(background, "background");
        this.ambientShadowPaint = createShadowPaint(context, R$dimen.lang_code_button_ambient_shadow_blur, null, R$color.lang_code_button_ambient_shadow_color);
        this.keyShadowPaint = createShadowPaint(context, R$dimen.lang_code_button_key_shadow_blur, Integer.valueOf(R$dimen.lang_code_button_key_shadow_offset_y), R$color.lang_code_button_key_shadow_color);
        this.shadowRect = new RectF();
    }

    private final Paint createShadowPaint(Context context, int blurRes, Integer offsetYRes, int colorRes) {
        Resources resources = context.getResources();
        float dimension = offsetYRes != null ? resources.getDimension(offsetYRes.intValue()) : 0.0f;
        Paint paint = new Paint(1);
        paint.setColor(0);
        paint.setShadowLayer(toShadowLayerRadius(resources.getDimension(blurRes)), 0.0f, dimension, context.getColor(colorRes));
        return paint;
    }

    private final float toShadowLayerRadius(float figmaBlurPx) {
        float f11 = ((figmaBlurPx / 2.0f) - 0.5f) / 0.57735f;
        if (f11 < 0.1f) {
            return 0.1f;
        }
        return f11;
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        AbstractC6405j.m14278f(canvas, "canvas");
        this.shadowRect.set(getBounds());
        float fMin = Math.min(this.shadowRect.width(), this.shadowRect.height()) / 2.0f;
        canvas.drawRoundRect(this.shadowRect, fMin, fMin, this.ambientShadowPaint);
        canvas.drawRoundRect(this.shadowRect, fMin, fMin, this.keyShadowPaint);
        super.draw(canvas);
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }
}
