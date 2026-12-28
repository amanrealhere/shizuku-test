package com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.command;

import android.graphics.Bitmap;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import p522w9.AbstractC11267qe;
import p578y9.AbstractC12417gd;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m14256d2 = {"<anonymous>", "Ljava/io/File;", "it", ""}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.command.GenerativeEditCapsuleCommand$invoke$1", m18691f = "GenerativeEditCapsuleCommand.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class GenerativeEditCapsuleCommand$invoke$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ GenerativeEditCapsuleCommand f11015e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenerativeEditCapsuleCommand$invoke$1(GenerativeEditCapsuleCommand generativeEditCapsuleCommand, Continuation continuation) {
        super(2, continuation);
        this.f11015e = generativeEditCapsuleCommand;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new GenerativeEditCapsuleCommand$invoke$1(this.f11015e, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GenerativeEditCapsuleCommand$invoke$1) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws IOException {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        GenerativeEditCapsuleCommand generativeEditCapsuleCommand = this.f11015e;
        File file = new File(generativeEditCapsuleCommand.m5750c().getFilesDir(), "TEMP_IMAGE_FOR_GEN_EDITOR.jpeg");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            generativeEditCapsuleCommand.f11010i.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.close();
            return file;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12417gd.m21935a(fileOutputStream, th2);
                throw th3;
            }
        }
    }
}
