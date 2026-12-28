package com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.command;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.core.content.FileProvider;
import com.samsung.android.app.sdk.deepsky.objectcapture.utils.ServiceManagerUtil;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, m14256d2 = {"<anonymous>", "Lkotlin/Result;", "", "file", "Ljava/io/File;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.command.GenerativeEditCapsuleCommand$invoke$2", m18691f = "GenerativeEditCapsuleCommand.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class GenerativeEditCapsuleCommand$invoke$2 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f11016e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ GenerativeEditCapsuleCommand f11017f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenerativeEditCapsuleCommand$invoke$2(GenerativeEditCapsuleCommand generativeEditCapsuleCommand, Continuation continuation) {
        super(2, continuation);
        this.f11017f = generativeEditCapsuleCommand;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        GenerativeEditCapsuleCommand$invoke$2 generativeEditCapsuleCommand$invoke$2 = new GenerativeEditCapsuleCommand$invoke$2(this.f11017f, continuation);
        generativeEditCapsuleCommand$invoke$2.f11016e = obj;
        return generativeEditCapsuleCommand$invoke$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GenerativeEditCapsuleCommand$invoke$2) create((File) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        Object objM20541a;
        File file = (File) this.f11016e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        GenerativeEditCapsuleCommand generativeEditCapsuleCommand = this.f11017f;
        Uri uriM814d = FileProvider.m814d(generativeEditCapsuleCommand.m5750c(), file, generativeEditCapsuleCommand.m5750c().getPackageName() + ".fileprovider");
        Context contextM5750c = generativeEditCapsuleCommand.m5750c();
        String str = generativeEditCapsuleCommand.f11013l;
        contextM5750c.grantUriPermission(str, uriM814d, 1);
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(str, generativeEditCapsuleCommand.f11014m));
        intent.setFlags(268468224);
        intent.putExtra(ServiceManagerUtil.PHOTO_EDIT_EXTRA_FILE_PATH_KEY, uriM814d);
        intent.putExtra(ServiceManagerUtil.PHOTO_EDIT_EXTRA_SERVICE_KEY, "spe_genedit");
        try {
            generativeEditCapsuleCommand.m5750c().startActivity(intent);
            objM20541a = (Unit) generativeEditCapsuleCommand.m5748a().invoke(Boolean.FALSE);
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            generativeEditCapsuleCommand.f11012k.mo6510b(generativeEditCapsuleCommand.f11011j, AbstractC2834b.m8492i("failed to start activity: ", thM14262a.getMessage()));
        }
        return new Result(objM20541a);
    }
}
