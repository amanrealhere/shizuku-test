package com.samsung.android.app.smartcapture.solution.model;

import android.graphics.Rect;
import com.samsung.android.app.sdk.deepsky.textextraction.entity.EntityType;
import com.samsung.android.app.sdk.deepsky.textextraction.result.EntityData;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/NamedTextEntity;", "Lcom/samsung/android/app/smartcapture/solution/model/CategorizableScreenEntity;", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class NamedTextEntity implements CategorizableScreenEntity {

    /* JADX INFO: renamed from: a */
    public final Rect f16695a;

    /* JADX INFO: renamed from: b */
    public final float f16696b;

    /* JADX INFO: renamed from: c */
    public final EntityData.EntityInfo f16697c;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/model/NamedTextEntity$Companion;", "", "<init>", "()V", "ENTITY_TYPE_INSTAGRAM", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f16698a;

        static {
            int[] iArr = new int[EntityType.values().length];
            try {
                iArr[EntityType.PHONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EntityType.ADDRESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EntityType.EMAIL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EntityType.URL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EntityType.BANK_ACCOUNT_NUMBER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EntityType.UNIT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f16698a = iArr;
        }
    }

    static {
        new Companion(0);
    }

    public NamedTextEntity(Rect rect, float f11, EntityData.EntityInfo entityInfo) {
        this.f16695a = rect;
        this.f16696b = f11;
        this.f16697c = entityInfo;
    }

    @Override // com.samsung.android.app.smartcapture.solution.model.CategorizableScreenEntity
    /* JADX INFO: renamed from: b */
    public final String mo7868b() {
        EntityData.EntityInfo entityInfo = this.f16697c;
        if (AbstractC6405j.m14274b(entityInfo.getType(), "instagram_id")) {
            return "Instagram";
        }
        switch (WhenMappings.f16698a[EntityType.INSTANCE.toEntityType(entityInfo.getType()).ordinal()]) {
            case 1:
                return "phone number";
            case 2:
                return "address";
            case 3:
                return "email";
            case 4:
                return "Website";
            case 5:
                return "Transfer (Bank)";
            case 6:
                return "Unit";
            default:
                return "Others";
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NamedTextEntity)) {
            return false;
        }
        NamedTextEntity namedTextEntity = (NamedTextEntity) obj;
        return AbstractC6405j.m14274b(this.f16695a, namedTextEntity.f16695a) && Float.compare(this.f16696b, namedTextEntity.f16696b) == 0 && AbstractC6405j.m14274b(this.f16697c, namedTextEntity.f16697c);
    }

    @Override // com.samsung.android.app.smartcapture.solution.model.OnScreenEntity
    /* JADX INFO: renamed from: getRect, reason: from getter */
    public final Rect getF16677a() {
        return this.f16695a;
    }

    public final int hashCode() {
        return this.f16697c.hashCode() + AbstractC0073a.m149a(this.f16696b, this.f16695a.hashCode() * 31, 31);
    }

    public final String toString() {
        EntityData.EntityInfo entityInfo = this.f16697c;
        String type = entityInfo.getType();
        String actionId = entityInfo.getActionId();
        StringBuilder sb2 = new StringBuilder("NamedTextEntity(rect=");
        sb2.append(this.f16695a);
        sb2.append(", confidence=");
        sb2.append(this.f16696b);
        sb2.append(", entityInfo=(type=");
        return AbstractC0073a.m168t(sb2, type, ", actionId=", actionId, "))");
    }
}
