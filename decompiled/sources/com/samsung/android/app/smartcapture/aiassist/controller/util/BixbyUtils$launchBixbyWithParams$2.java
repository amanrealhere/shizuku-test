package com.samsung.android.app.smartcapture.aiassist.controller.util;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.content.FileProvider;
import com.samsung.android.app.bixby2.Constants;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import p008a7.C0153r;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m14256d2 = {"<anonymous>", "", "tempFile", "Ljava/io/File;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.util.BixbyUtils$launchBixbyWithParams$2", m18691f = "BixbyUtils.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class BixbyUtils$launchBixbyWithParams$2 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C0153r f11904H;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f11905e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Context f11906f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Uri f11907s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BixbyUtils$launchBixbyWithParams$2(Context context, Uri uri, C0153r c0153r, Continuation continuation) {
        super(2, continuation);
        this.f11906f = context;
        this.f11907s = uri;
        this.f11904H = c0153r;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        BixbyUtils$launchBixbyWithParams$2 bixbyUtils$launchBixbyWithParams$2 = new BixbyUtils$launchBixbyWithParams$2(this.f11906f, this.f11907s, this.f11904H, continuation);
        bixbyUtils$launchBixbyWithParams$2.f11905e = obj;
        return bixbyUtils$launchBixbyWithParams$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BixbyUtils$launchBixbyWithParams$2) create((File) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        Context context = this.f11906f;
        File file = (File) this.f11905e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        try {
            Uri uriM814d = FileProvider.m814d(context, file, context.getApplicationContext().getPackageName() + ".fileprovider");
            BixbyUtils.f11899a.getClass();
            context.grantUriPermission(BixbyUtils.f11901c, uriM814d, 1);
            Bundle bundle = new Bundle();
            bundle.putStringArray("contentUris", new String[]{uriM814d.toString()});
            bundle.putString("launchType", "none");
            Bundle bundleCall = context.getContentResolver().call(this.f11907s, "askBixbyMultiModal", (String) null, bundle);
            String string = bundleCall != null ? bundleCall.getString("result") : null;
            String string2 = bundleCall != null ? bundleCall.getString("resultMessage") : null;
            LoggerBase loggerBase = BixbyUtils.f11900b;
            loggerBase.mo6511c("Result: " + string, new Object[0]);
            loggerBase.mo6511c("Result Message: " + string2, new Object[0]);
            if (AbstractC6405j.m14274b(string, Constants.BixbyResponse.RESULT_SUCCESS)) {
                this.f11904H.invoke();
            }
            return Unit.f28134a;
        } catch (Exception e2) {
            BixbyUtils.f11899a.getClass();
            BixbyUtils.f11900b.mo6511c(AbstractC2834b.m8492i("Error launching Bixby app: ", e2.getMessage()), new Object[0]);
            return Boolean.valueOf(file.delete());
        }
    }
}
