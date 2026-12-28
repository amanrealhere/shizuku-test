package com.samsung.android.app.smartcapture.aiassist.controller.util;

import android.content.Context;
import android.graphics.Bitmap;
import ck.C1706a;
import com.samsung.android.app.smartcapture.aiassist.repository.RepositoryInjector;
import com.samsung.android.app.smartcapture.aiassist.repository.image.ImageFileRepositoryImpl;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m14256d2 = {"<anonymous>", "Ljava/io/File;", "it", ""}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.util.BixbyUtils$launchBixbyWithParams$1", m18691f = "BixbyUtils.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class BixbyUtils$launchBixbyWithParams$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Context f11902e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Bitmap f11903f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BixbyUtils$launchBixbyWithParams$1(Context context, Bitmap bitmap, Continuation continuation) {
        super(2, continuation);
        this.f11902e = context;
        this.f11903f = bitmap;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new BixbyUtils$launchBixbyWithParams$1(this.f11902e, this.f11903f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BixbyUtils$launchBixbyWithParams$1) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        Context context = this.f11902e;
        File[] fileArrListFiles = context.getCacheDir().listFiles(new C1706a(3));
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                file.delete();
            }
        }
        ImageFileRepositoryImpl imageFileRepositoryImplM6012a = RepositoryInjector.m6012a(context);
        File file2 = new File(context.getCacheDir(), AbstractC10177l0.m19438d(System.currentTimeMillis(), "bixby_image_", ".png"));
        String absolutePath = file2.getAbsolutePath();
        AbstractC6405j.m14277e(absolutePath, "getAbsolutePath(...)");
        imageFileRepositoryImplM6012a.m6016d(this.f11903f, absolutePath);
        return file2;
    }
}
