package com.google.protobuf;

import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: renamed from: com.google.protobuf.g7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1833g7 {

    /* JADX INFO: renamed from: a */
    public static final C1868j6 f7594a;

    /* JADX INFO: renamed from: b */
    public static final C1757a4 f7595b;

    /* JADX INFO: renamed from: c */
    public static final C1856i6 f7596c;

    static {
        AbstractC1823f9.m4037a(EnumC1811e9.PUBLIC, AbstractC1833g7.class.getName());
        C1868j6 c1868j6 = new C1868j6(C1821f7.f7577s, EnumC2022w4.IMMUTABLE);
        f7594a = c1868j6;
        C1890l4 c1890l4M4261n = C1890l4.m4261n(new String[]{"\n#google/protobuf/java_features.proto\u0012\u0002pb\u001a google/protobuf/descriptor.proto\"\u0099\u0005\n\fJavaFeatures\u0012\u008e\u0002\n\u0012legacy_closed_enum\u0018\u0001 \u0001(\bBß\u0001\u0088\u0001\u0001\u0098\u0001\u0004\u0098\u0001\u0001¢\u0001\t\u0012\u0004true\u0018\u0084\u0007¢\u0001\n\u0012\u0005false\u0018ç\u0007²\u0001¹\u0001\bè\u0007\u0010è\u0007\u001a°\u0001The legacy closed enum treatment in Java is deprecated and is scheduled to be removed in edition 2025.  Mark enum type on the enum definitions themselves rather than on fields.R\u0010legacyClosedEnum\u0012¯\u0002\n\u000futf8_validation\u0018\u0002 \u0001(\u000e2\u001f.pb.JavaFeatures.Utf8ValidationBä\u0001\u0088\u0001\u0001\u0098\u0001\u0004\u0098\u0001\u0001¢\u0001\f\u0012\u0007DEFAULT\u0018\u0084\u0007²\u0001È\u0001\bè\u0007\u0010é\u0007\u001a¿\u0001The Java-specific utf8 validation feature is deprecated and is scheduled to be removed in edition 2025.  Utf8 validation behavior should use the global cross-language utf8_validation feature.R\u000eutf8Validation\"F\n\u000eUtf8Validation\u0012\u001b\n\u0017UTF8_VALIDATION_UNKNOWN\u0010\u0000\u0012\u000b\n\u0007DEFAULT\u0010\u0001\u0012\n\n\u0006VERIFY\u0010\u0002:B\n\u0004java\u0012\u001b.google.protobuf.FeatureSet\u0018é\u0007 \u0001(\u000b2\u0010.pb.JavaFeaturesR\u0004javaB(\n\u0013com.google.protobufB\u0011JavaFeaturesProto"}, new C1890l4[]{AbstractC2045y3.f8297i0});
        C1757a4 c1757a4 = (C1757a4) c1890l4M4261n.m4263m().get(0);
        f7595b = c1757a4;
        f7596c = new C1856i6(c1757a4, new String[]{"LegacyClosedEnum", "Utf8Validation"});
        C1878k4 c1878k4 = (C1878k4) Collections.unmodifiableList(Arrays.asList(c1890l4M4261n.f7793s)).get(0);
        if (c1868j6.f7670a != null) {
            throw new IllegalStateException("Already initialized.");
        }
        c1868j6.f7670a = new C1772b6(c1878k4);
        c1890l4M4261n.m4264o();
    }
}
