package p399qn;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: renamed from: qn.f */
/* JADX INFO: loaded from: classes2.dex */
@Retention(RetentionPolicy.RUNTIME)
public @interface InterfaceC8600f {
    boolean accountRequired() default true;

    EnumC8599e domain() default EnumC8599e.play;

    boolean drsSupported() default false;

    String name();

    boolean platformConfigurationRequired() default false;

    String version();
}
