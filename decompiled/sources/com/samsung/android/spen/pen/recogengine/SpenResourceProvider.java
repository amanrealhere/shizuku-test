package com.samsung.android.spen.pen.recogengine;

import android.content.Context;
import com.samsung.android.sdk.routines.p070v3.data.parameter.type.ParameterTypeConst;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001:\u0002\u000b\fB\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/spen/pen/recogengine/SpenResourceProvider;", "", "coreImpl", "Lcom/samsung/android/spen/pen/recogengine/ICoreSpenResourceProvider;", "<init>", "(Lcom/samsung/android/spen/pen/recogengine/ICoreSpenResourceProvider;)V", "getDocumentData", "", "", "context", "Landroid/content/Context;", "EngineType", "ResourceType", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public class SpenResourceProvider {
    private final ICoreSpenResourceProvider coreImpl;

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/spen/pen/recogengine/SpenResourceProvider$EngineType;", "", "<init>", "(Ljava/lang/String;I)V", "TEXT", "DOCUMENT", "SHAPE", "MATH", "UNKNOWN", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public enum EngineType {
        TEXT,
        DOCUMENT,
        SHAPE,
        MATH,
        UNKNOWN;

        private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/spen/pen/recogengine/SpenResourceProvider$ResourceType;", "", "<init>", "(Ljava/lang/String;I)V", "FRAMEWORK", "ASSETS", ParameterTypeConst.TYPE_FILE, "UNKNOWN", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public enum ResourceType {
        FRAMEWORK,
        ASSETS,
        FILE,
        UNKNOWN;

        private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    public SpenResourceProvider(ICoreSpenResourceProvider coreImpl) {
        AbstractC6405j.m14278f(coreImpl, "coreImpl");
        this.coreImpl = coreImpl;
    }

    public List<byte[]> getDocumentData(Context context) {
        AbstractC6405j.m14278f(context, "context");
        return this.coreImpl.getDocumentData(context);
    }
}
