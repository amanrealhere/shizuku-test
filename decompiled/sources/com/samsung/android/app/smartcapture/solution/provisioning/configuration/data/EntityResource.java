package com.samsung.android.app.smartcapture.solution.provisioning.configuration.data;

import ad.InterfaceC0241b;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/EntityResource;", "Landroid/os/Parcelable;", "Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/EntityExtraction;", "a", "Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/EntityExtraction;", "getEntityExtraction", "()Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/EntityExtraction;", "entityExtraction", "Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/EntityValidation;", "b", "Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/EntityValidation;", "getEntityValidation", "()Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/EntityValidation;", "entityValidation", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class EntityResource implements Parcelable {
    public static final Parcelable.Creator<EntityResource> CREATOR = new Creator();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @InterfaceC0241b("entityExtraction")
    private final EntityExtraction entityExtraction;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @InterfaceC0241b("entityValidation")
    private final EntityValidation entityValidation;

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Creator implements Parcelable.Creator<EntityResource> {
        @Override // android.os.Parcelable.Creator
        public final EntityResource createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            return new EntityResource(parcel.readInt() == 0 ? null : EntityExtraction.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? EntityValidation.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final EntityResource[] newArray(int i11) {
            return new EntityResource[i11];
        }
    }

    public EntityResource(EntityExtraction entityExtraction, EntityValidation entityValidation) {
        this.entityExtraction = entityExtraction;
        this.entityValidation = entityValidation;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EntityResource)) {
            return false;
        }
        EntityResource entityResource = (EntityResource) obj;
        return AbstractC6405j.m14274b(this.entityExtraction, entityResource.entityExtraction) && AbstractC6405j.m14274b(this.entityValidation, entityResource.entityValidation);
    }

    public final int hashCode() {
        EntityExtraction entityExtraction = this.entityExtraction;
        int iHashCode = (entityExtraction == null ? 0 : entityExtraction.hashCode()) * 31;
        EntityValidation entityValidation = this.entityValidation;
        return iHashCode + (entityValidation != null ? entityValidation.hashCode() : 0);
    }

    public final String toString() {
        return "EntityResource(entityExtraction=" + this.entityExtraction + ", entityValidation=" + this.entityValidation + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i11) {
        AbstractC6405j.m14278f(dest, "dest");
        EntityExtraction entityExtraction = this.entityExtraction;
        if (entityExtraction == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            entityExtraction.writeToParcel(dest, i11);
        }
        EntityValidation entityValidation = this.entityValidation;
        if (entityValidation == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            entityValidation.writeToParcel(dest, i11);
        }
    }
}
