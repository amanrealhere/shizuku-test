package com.samsung.android.sesl.visualeffect.utils;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.view.animation.PathInterpolator;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import mu.AbstractC7313b0;
import mu.AbstractC7332o;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p104dv.AbstractC4040a;
import p203hy.AbstractC5528m;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11664aa;
import p545x9.AbstractC11726g0;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0015B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007J\u001a\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u0005H\u0002J\u001a\u0010\r\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0016\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fJ*\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00120\u0014¨\u0006\u0016"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/utils/DomainColorUtil;", "", "<init>", "()V", "calibrateByLightness", "", WiggleAnimationConfig.KEY_COLORINT, "interpolator", "Landroid/view/animation/PathInterpolator;", "downscaledBitmap", "Landroid/graphics/Bitmap;", "bitmap", "threshold", "convertColorPalette", "palette", "Lcom/samsung/android/sesl/visualeffect/utils/DomainColorUtil$ColorPalette;", "extract", "extractAsync", "", "onFinished", "Lkotlin/Function1;", "ColorPalette", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class DomainColorUtil {
    public static final DomainColorUtil INSTANCE = new DomainColorUtil();

    @Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\u000bj\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0003`\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/utils/DomainColorUtil$ColorPalette;", "", "divider", "", "<init>", "(Ljava/lang/String;II)V", "getDivider", "()I", "Palette64", "Palette512", "createCountMap", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public enum ColorPalette {
        Palette64((int) Math.ceil(63.75d)),
        Palette512((int) Math.ceil(31.875d));

        private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());
        private final int divider;

        ColorPalette(int i11) {
            this.divider = i11;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public final HashMap<String, Integer> createCountMap() {
            return new HashMap<>();
        }

        public final int getDivider() {
            return this.divider;
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.sesl.visualeffect.utils.DomainColorUtil$extractAsync$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.sesl.visualeffect.utils.DomainColorUtil$extractAsync$1", m18691f = "DomainColorUtil.kt", m18692l = {}, m18693m = "invokeSuspend")
    public static final class C31361 extends AbstractC9534h implements Function2 {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ Function1 $onFinished;
        final /* synthetic */ ColorPalette $palette;
        int label;

        /* JADX INFO: renamed from: com.samsung.android.sesl.visualeffect.utils.DomainColorUtil$extractAsync$1$1, reason: invalid class name */
        @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        @InterfaceC9530d(m18690c = "com.samsung.android.sesl.visualeffect.utils.DomainColorUtil$extractAsync$1$1", m18691f = "DomainColorUtil.kt", m18692l = {}, m18693m = "invokeSuspend")
        public static final class AnonymousClass1 extends AbstractC9534h implements Function2 {
            final /* synthetic */ int $color;
            final /* synthetic */ Function1 $onFinished;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(Function1 function1, int i11, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$onFinished = function1;
                this.$color = i11;
            }

            @Override // su.AbstractC9527a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$onFinished, this.$color, continuation);
            }

            @Override // su.AbstractC9527a
            public final Object invokeSuspend(Object obj) {
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                this.$onFinished.invoke(new Integer(this.$color));
                return Unit.f28134a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C31361(Bitmap bitmap, ColorPalette colorPalette, Function1 function1, Continuation<? super C31361> continuation) {
            super(2, continuation);
            this.$bitmap = bitmap;
            this.$palette = colorPalette;
            this.$onFinished = function1;
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C31361(this.$bitmap, this.$palette, this.$onFinished, continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            int iExtract = DomainColorUtil.INSTANCE.extract(this.$bitmap, this.$palette);
            C6237f c6237f = AbstractC0899k0.f3948a;
            AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC5528m.f25392a), null, null, new AnonymousClass1(this.$onFinished, iExtract, null), 3);
            return Unit.f28134a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C31361) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
        }
    }

    private DomainColorUtil() {
    }

    public static /* synthetic */ int calibrateByLightness$default(DomainColorUtil domainColorUtil, int i11, PathInterpolator pathInterpolator, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            pathInterpolator = new PathInterpolator(0.8f, 0.0f, 0.45f, 0.45f);
        }
        return domainColorUtil.calibrateByLightness(i11, pathInterpolator);
    }

    private final int convertColorPalette(int color, ColorPalette palette) {
        Color colorValueOf = Color.valueOf(color);
        int divider = palette.getDivider();
        float f11 = divider;
        int iM11465b = AbstractC4040a.m11465b((colorValueOf.alpha() * 255.0f) / f11) * divider;
        int i11 = ScoverState.TYPE_NFC_SMART_COVER;
        if (iM11465b > 255) {
            iM11465b = 255;
        }
        int iM11465b2 = AbstractC4040a.m11465b((colorValueOf.red() * 255.0f) / f11) * divider;
        if (iM11465b2 > 255) {
            iM11465b2 = 255;
        }
        int iM11465b3 = AbstractC4040a.m11465b((colorValueOf.green() * 255.0f) / f11) * divider;
        if (iM11465b3 > 255) {
            iM11465b3 = 255;
        }
        int iM11465b4 = AbstractC4040a.m11465b((colorValueOf.blue() * 255.0f) / f11) * divider;
        if (iM11465b4 <= 255) {
            i11 = iM11465b4;
        }
        return Color.argb(iM11465b, iM11465b2, iM11465b3, i11);
    }

    private final Bitmap downscaledBitmap(Bitmap bitmap, int threshold) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        while (width * height > threshold) {
            width /= 2;
            height /= 2;
        }
        if (width == bitmap.getWidth() && height == bitmap.getHeight()) {
            return bitmap;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, width, height, true);
        AbstractC6405j.m14277e(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
        return bitmapCreateScaledBitmap;
    }

    public static /* synthetic */ Bitmap downscaledBitmap$default(DomainColorUtil domainColorUtil, Bitmap bitmap, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 40000;
        }
        return domainColorUtil.downscaledBitmap(bitmap, i11);
    }

    public final int calibrateByLightness(int color, PathInterpolator interpolator) {
        AbstractC6405j.m14278f(interpolator, "interpolator");
        Color colorValueOf = Color.valueOf(color);
        float fAlpha = colorValueOf.alpha();
        float fRed = colorValueOf.red() * fAlpha;
        float fGreen = colorValueOf.green() * fAlpha;
        float fBlue = colorValueOf.blue() * fAlpha;
        float fSqrt = ((float) Math.sqrt((fBlue * fBlue) + ((fGreen * fGreen) + (fRed * fRed)))) / ((float) Math.sqrt(3.0d));
        float interpolation = interpolator.getInterpolation(fSqrt) / fSqrt;
        return Color.valueOf(colorValueOf.red() * interpolation, colorValueOf.green() * interpolation, colorValueOf.blue() * interpolation, fAlpha).toArgb();
    }

    public final int extract(Bitmap bitmap, ColorPalette palette) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(palette, "palette");
        Bitmap bitmapDownscaledBitmap$default = downscaledBitmap$default(this, bitmap, 0, 2, null);
        HashMap<String, Integer> mapCreateCountMap = palette.createCountMap();
        int width = bitmapDownscaledBitmap$default.getWidth();
        for (int i11 = 0; i11 < width; i11++) {
            int height = bitmapDownscaledBitmap$default.getHeight();
            for (int i12 = 0; i12 < height; i12++) {
                String hexString = ColorUtil.INSTANCE.toHexString(convertColorPalette(bitmapDownscaledBitmap$default.getPixel(i11, i12), palette));
                mapCreateCountMap.put(hexString, Integer.valueOf(mapCreateCountMap.getOrDefault(hexString, 0).intValue() + 1));
            }
        }
        return Color.parseColor((String) ((Map.Entry) AbstractC7313b0.m15645l(AbstractC7332o.m15754p0(AbstractC7313b0.m15643j(mapCreateCountMap), new Comparator() { // from class: com.samsung.android.sesl.visualeffect.utils.DomainColorUtil$extract$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t5, T t8) {
                return AbstractC11726g0.m21021b((Integer) ((Pair) t8).f28132b, (Integer) ((Pair) t5).f28132b);
            }
        })).entrySet().iterator().next()).getKey());
    }

    public final void extractAsync(Bitmap bitmap, ColorPalette palette, Function1 onFinished) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(palette, "palette");
        AbstractC6405j.m14278f(onFinished, "onFinished");
        C6237f c6237f = AbstractC0899k0.f3948a;
        AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(ExecutorC6236e.f27668c), null, null, new C31361(bitmap, palette, onFinished, null), 3);
    }
}
