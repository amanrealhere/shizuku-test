package p302m4;

import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import p563xu.AbstractC12102j;

/* JADX INFO: renamed from: m4.d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C7152d implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f30436a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Function0 f30437b;

    public /* synthetic */ C7152d(int i11, Function0 function0) {
        this.f30436a = i11;
        this.f30437b = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i11 = this.f30436a;
        Function0 function0 = this.f30437b;
        switch (i11) {
            case 0:
                File file = (File) function0.invoke();
                if (AbstractC12102j.m21533c(file).equals("preferences_pb")) {
                    File absoluteFile = file.getAbsoluteFile();
                    AbstractC6405j.m14277e(absoluteFile, "getAbsoluteFile(...)");
                    return absoluteFile;
                }
                throw new IllegalStateException(("File extension for file: " + file + " does not match required extension for Preferences file: preferences_pb").toString());
            case 1:
                function0.invoke();
                return Unit.f28134a;
            case 2:
                function0.invoke();
                return Unit.f28134a;
            case 3:
                function0.invoke();
                return Unit.f28134a;
            case 4:
                function0.invoke();
                return Unit.f28134a;
            default:
                function0.invoke();
                return Unit.f28134a;
        }
    }
}
