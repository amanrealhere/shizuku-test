package com.samsung.android.app.smartcapture.solution.provisioning.configuration.data;

import ad.InterfaceC0241b;
import android.os.Parcel;
import android.os.Parcelable;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001a\u0010\f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0012\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0015\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\t\u001a\u0004\b\u0014\u0010\u000bR \u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010!\u001a\u00020\u001c8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010$\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010\t\u001a\u0004\b#\u0010\u000b¨\u0006%"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/SemanticClass;", "Landroid/os/Parcelable;", "Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/SemanticClassVector;", "a", "Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/SemanticClassVector;", "()Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/SemanticClassVector;", "class_embeddings", "", "b", "Ljava/lang/String;", "getEmbedding_type", "()Ljava/lang/String;", "embedding_type", "", "c", "I", "getEmbedding_dim", "()I", "embedding_dim", "d", "getNum_classes", "num_classes", "", "e", "Ljava/util/List;", "getCreated_classes", "()Ljava/util/List;", "created_classes", "Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/SemanticClassSampling;", "f", "Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/SemanticClassSampling;", "getSamples_per_class", "()Lcom/samsung/android/app/smartcapture/solution/provisioning/configuration/data/SemanticClassSampling;", "samples_per_class", "s", "getMax_samples_per_class", "max_samples_per_class", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class SemanticClass implements Parcelable {
    public static final Parcelable.Creator<SemanticClass> CREATOR = new Creator();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @InterfaceC0241b("class_embeddings")
    private final SemanticClassVector class_embeddings;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @InterfaceC0241b("embedding_type")
    private final String embedding_type;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @InterfaceC0241b("embedding_dim")
    private final int embedding_dim;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @InterfaceC0241b("num_classes")
    private final String num_classes;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @InterfaceC0241b("created_classes")
    private final List<String> created_classes;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @InterfaceC0241b("samples_per_class")
    private final SemanticClassSampling samples_per_class;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @InterfaceC0241b("max_samples_per_class")
    private final String max_samples_per_class;

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Creator implements Parcelable.Creator<SemanticClass> {
        @Override // android.os.Parcelable.Creator
        public final SemanticClass createFromParcel(Parcel parcel) {
            AbstractC6405j.m14278f(parcel, "parcel");
            return new SemanticClass(SemanticClassVector.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.createStringArrayList(), SemanticClassSampling.CREATOR.createFromParcel(parcel), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final SemanticClass[] newArray(int i11) {
            return new SemanticClass[i11];
        }
    }

    public SemanticClass(SemanticClassVector class_embeddings, String embedding_type, int i11, String num_classes, ArrayList created_classes, SemanticClassSampling samples_per_class, String max_samples_per_class) {
        AbstractC6405j.m14278f(class_embeddings, "class_embeddings");
        AbstractC6405j.m14278f(embedding_type, "embedding_type");
        AbstractC6405j.m14278f(num_classes, "num_classes");
        AbstractC6405j.m14278f(created_classes, "created_classes");
        AbstractC6405j.m14278f(samples_per_class, "samples_per_class");
        AbstractC6405j.m14278f(max_samples_per_class, "max_samples_per_class");
        this.class_embeddings = class_embeddings;
        this.embedding_type = embedding_type;
        this.embedding_dim = i11;
        this.num_classes = num_classes;
        this.created_classes = created_classes;
        this.samples_per_class = samples_per_class;
        this.max_samples_per_class = max_samples_per_class;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final SemanticClassVector getClass_embeddings() {
        return this.class_embeddings;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SemanticClass)) {
            return false;
        }
        SemanticClass semanticClass = (SemanticClass) obj;
        return AbstractC6405j.m14274b(this.class_embeddings, semanticClass.class_embeddings) && AbstractC6405j.m14274b(this.embedding_type, semanticClass.embedding_type) && this.embedding_dim == semanticClass.embedding_dim && AbstractC6405j.m14274b(this.num_classes, semanticClass.num_classes) && AbstractC6405j.m14274b(this.created_classes, semanticClass.created_classes) && AbstractC6405j.m14274b(this.samples_per_class, semanticClass.samples_per_class) && AbstractC6405j.m14274b(this.max_samples_per_class, semanticClass.max_samples_per_class);
    }

    public final int hashCode() {
        return this.max_samples_per_class.hashCode() + ((this.samples_per_class.hashCode() + AbstractC8471a.m17541b(AbstractC6317a.m14159c(AbstractC2834b.m8485b(this.embedding_dim, AbstractC6317a.m14159c(this.class_embeddings.hashCode() * 31, 31, this.embedding_type), 31), 31, this.num_classes), 31, this.created_classes)) * 31);
    }

    public final String toString() {
        SemanticClassVector semanticClassVector = this.class_embeddings;
        String str = this.embedding_type;
        int i11 = this.embedding_dim;
        String str2 = this.num_classes;
        List<String> list = this.created_classes;
        SemanticClassSampling semanticClassSampling = this.samples_per_class;
        String str3 = this.max_samples_per_class;
        StringBuilder sb2 = new StringBuilder("SemanticClass(class_embeddings=");
        sb2.append(semanticClassVector);
        sb2.append(", embedding_type=");
        sb2.append(str);
        sb2.append(", embedding_dim=");
        AbstractC8471a.m17561v(sb2, i11, ", num_classes=", str2, ", created_classes=");
        sb2.append(list);
        sb2.append(", samples_per_class=");
        sb2.append(semanticClassSampling);
        sb2.append(", max_samples_per_class=");
        return AbstractC0073a.m167s(sb2, str3, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i11) {
        AbstractC6405j.m14278f(dest, "dest");
        this.class_embeddings.writeToParcel(dest, i11);
        dest.writeString(this.embedding_type);
        dest.writeInt(this.embedding_dim);
        dest.writeString(this.num_classes);
        dest.writeStringList(this.created_classes);
        this.samples_per_class.writeToParcel(dest, i11);
        dest.writeString(this.max_samples_per_class);
    }
}
