package com.samsung.android.app.sdk.deepsky.textextraction.entity;

import com.samsung.android.lib.episode.EternalContract;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import com.samsung.android.sdk.globalpostprocmgr.IGPPDBInterface;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7333p;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0013"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/entity/EntityType;", "", "typeId", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getTypeId", "()Ljava/lang/String;", "UNKNOWN", "EMAIL", "PHONE", TextConst.ENTITY_TYPE_URL, "DATE_TIME", "ADDRESS", TextConst.DATE_TIME_UNIT_DATE, "FLIGHT_NUMBER", TextConst.ENTITY_TYPE_UNIT, "BANK_ACCOUNT_NUMBER", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public enum EntityType {
    UNKNOWN(""),
    EMAIL("email"),
    PHONE(EternalContract.DEVICE_TYPE_PHONE),
    URL("url"),
    DATE_TIME(IGPPDBInterface.IRequestQueue.FIELD_REQUEST_DATETIME),
    ADDRESS("address"),
    DATE("date"),
    FLIGHT_NUMBER("flight"),
    UNIT("unit"),
    BANK_ACCOUNT_NUMBER("bank_account_number");

    private final String typeId;
    private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/entity/EntityType$Companion;", "", "<init>", "()V", "toEntityType", "Lcom/samsung/android/app/sdk/deepsky/textextraction/entity/EntityType;", "typeId", "", "listOfEntityType", "", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List<EntityType> listOfEntityType() {
            return AbstractC7333p.m15780j(EntityType.ADDRESS, EntityType.EMAIL, EntityType.FLIGHT_NUMBER, EntityType.PHONE, EntityType.URL, EntityType.DATE_TIME, EntityType.DATE, EntityType.BANK_ACCOUNT_NUMBER, EntityType.UNIT);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0021, code lost:
        
            if (r1.equals(com.samsung.android.lib.episode.EternalContract.DEVICE_TYPE_PHONE) == false) goto L50;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x007e, code lost:
        
            if (r1.equals("phone_e164") == false) goto L50;
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x0085, code lost:
        
            return com.samsung.android.app.sdk.deepsky.textextraction.entity.EntityType.PHONE;
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final EntityType toEntityType(String typeId) {
            AbstractC6405j.m14278f(typeId, "typeId");
            switch (typeId.hashCode()) {
                case -1824434085:
                    break;
                case -1422091778:
                    if (typeId.equals("bank_account_number")) {
                        return EntityType.BANK_ACCOUNT_NUMBER;
                    }
                    return EntityType.UNKNOWN;
                case -1271823248:
                    if (typeId.equals("flight")) {
                        return EntityType.FLIGHT_NUMBER;
                    }
                    return EntityType.UNKNOWN;
                case -1147692044:
                    if (typeId.equals("address")) {
                        return EntityType.ADDRESS;
                    }
                    return EntityType.UNKNOWN;
                case 116079:
                    if (typeId.equals("url")) {
                        return EntityType.URL;
                    }
                    return EntityType.UNKNOWN;
                case 3076014:
                    if (typeId.equals("date")) {
                        return EntityType.DATE;
                    }
                    return EntityType.UNKNOWN;
                case 3594628:
                    if (typeId.equals("unit")) {
                        return EntityType.UNIT;
                    }
                    return EntityType.UNKNOWN;
                case 96619420:
                    if (typeId.equals("email")) {
                        return EntityType.EMAIL;
                    }
                    return EntityType.UNKNOWN;
                case 106642798:
                    break;
                case 1793702779:
                    if (typeId.equals(IGPPDBInterface.IRequestQueue.FIELD_REQUEST_DATETIME)) {
                        return EntityType.DATE_TIME;
                    }
                    return EntityType.UNKNOWN;
                default:
                    return EntityType.UNKNOWN;
            }
        }

        private Companion() {
        }
    }

    EntityType(String str) {
        this.typeId = str;
    }

    public final String getTypeId() {
        return this.typeId;
    }
}
