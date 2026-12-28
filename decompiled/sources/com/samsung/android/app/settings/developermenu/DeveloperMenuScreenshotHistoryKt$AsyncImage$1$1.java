package com.samsung.android.app.settings.developermenu;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import java.io.InputStream;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p450t0.InterfaceC9679t0;
import p522w9.AbstractC11267qe;
import p578y9.AbstractC12417gd;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.settings.developermenu.DeveloperMenuScreenshotHistoryKt$AsyncImage$1$1", m18691f = "DeveloperMenuScreenshotHistory.kt", m18692l = {217}, m18693m = "invokeSuspend", m18694v = 1)
final class DeveloperMenuScreenshotHistoryKt$AsyncImage$1$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ InterfaceC9679t0 f10075H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ Context f10076L;

    /* JADX INFO: renamed from: e */
    public InterfaceC9679t0 f10077e;

    /* JADX INFO: renamed from: f */
    public int f10078f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ long f10079s;

    /* JADX INFO: renamed from: com.samsung.android.app.settings.developermenu.DeveloperMenuScreenshotHistoryKt$AsyncImage$1$1$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.settings.developermenu.DeveloperMenuScreenshotHistoryKt$AsyncImage$1$1$1", m18691f = "DeveloperMenuScreenshotHistory.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
    final class C22271 extends AbstractC9534h implements Function2 {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Context f10080e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ long f10081f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22271(Context context, long j11, Continuation continuation) {
            super(2, continuation);
            this.f10080e = context;
            this.f10081f = j11;
        }

        @Override // su.AbstractC9527a
        public final Continuation create(Object obj, Continuation continuation) {
            return new C22271(this.f10080e, this.f10081f, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C22271) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            Bitmap bitmapDecodeStream;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            AbstractC11267qe.m20542b(obj);
            Context context = this.f10080e;
            try {
                Uri uri = Uri.parse("content://media/external/images/media/" + this.f10081f);
                BitmapFactory.Options options = new BitmapFactory.Options();
                int i11 = 1;
                options.inJustDecodeBounds = true;
                InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                if (inputStreamOpenInputStream != null) {
                    try {
                        BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                        int i12 = options.outHeight;
                        int i13 = options.outWidth;
                        if (i12 > 200 || i13 > 200) {
                            int i14 = i12 / 2;
                            int i15 = i13 / 2;
                            while (i14 / i11 >= 200 && i15 / i11 >= 200) {
                                i11 *= 2;
                            }
                        }
                        options.inSampleSize = i11;
                        options.inJustDecodeBounds = false;
                        options.inPreferredConfig = Bitmap.Config.RGB_565;
                        InputStream inputStreamOpenInputStream2 = context.getContentResolver().openInputStream(uri);
                        if (inputStreamOpenInputStream2 != null) {
                            try {
                                bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream2, null, options);
                                inputStreamOpenInputStream2.close();
                            } catch (Throwable th2) {
                                try {
                                    throw th2;
                                } catch (Throwable th3) {
                                    AbstractC12417gd.m21935a(inputStreamOpenInputStream2, th2);
                                    throw th3;
                                }
                            }
                        } else {
                            bitmapDecodeStream = null;
                        }
                        inputStreamOpenInputStream.close();
                        return bitmapDecodeStream;
                    } catch (Throwable th4) {
                        try {
                            throw th4;
                        } catch (Throwable th5) {
                            AbstractC12417gd.m21935a(inputStreamOpenInputStream, th4);
                            throw th5;
                        }
                    }
                }
            } catch (Exception unused) {
            }
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeveloperMenuScreenshotHistoryKt$AsyncImage$1$1(long j11, InterfaceC9679t0 interfaceC9679t0, Context context, Continuation continuation) {
        super(2, continuation);
        this.f10079s = j11;
        this.f10075H = interfaceC9679t0;
        this.f10076L = context;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new DeveloperMenuScreenshotHistoryKt$AsyncImage$1$1(this.f10079s, this.f10075H, this.f10076L, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeveloperMenuScreenshotHistoryKt$AsyncImage$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws Throwable {
        InterfaceC9679t0 interfaceC9679t0;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f10078f;
        Bitmap bitmap = null;
        long j11 = this.f10079s;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            ImageCache.f10090a.getClass();
            Bitmap bitmap2 = (Bitmap) ImageCache.f10091b.get(Long.valueOf(j11));
            InterfaceC9679t0 interfaceC9679t1 = this.f10075H;
            if (bitmap2 != null) {
                interfaceC9679t1.setValue(bitmap2);
            } else {
                C6237f c6237f = AbstractC0899k0.f3948a;
                ExecutorC6236e executorC6236e = ExecutorC6236e.f27668c;
                C22271 c22271 = new C22271(this.f10076L, j11, null);
                this.f10077e = interfaceC9679t1;
                this.f10078f = 1;
                obj = AbstractC0878d0.m2355M(executorC6236e, c22271, this);
                if (obj == enumC9174a) {
                    return enumC9174a;
                }
                interfaceC9679t0 = interfaceC9679t1;
            }
            return Unit.f28134a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        interfaceC9679t0 = this.f10077e;
        AbstractC11267qe.m20542b(obj);
        Bitmap bitmap3 = (Bitmap) obj;
        if (bitmap3 != null) {
            ImageCache.f10090a.getClass();
            Map cache = ImageCache.f10091b;
            AbstractC6405j.m14277e(cache, "cache");
            cache.put(Long.valueOf(j11), bitmap3);
            bitmap = bitmap3;
        }
        interfaceC9679t0.setValue(bitmap);
        return Unit.f28134a;
    }
}
