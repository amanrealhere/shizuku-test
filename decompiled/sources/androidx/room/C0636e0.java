package androidx.room;

import androidx.sqlite.SQLiteConnection;
import com.samsung.android.app.smartcapture.baseutil.developermenu.ConfigurationRepository;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.vexfwk.sdk.docscan.C3233d;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p195hi.C5422b;

/* JADX INFO: renamed from: androidx.room.e0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0636e0 implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3145a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Function0 f3146b;

    public /* synthetic */ C0636e0(int i11, Function0 function0) {
        this.f3145a = i11;
        this.f3146b = function0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object it) {
        switch (this.f3145a) {
            case 0:
                AbstractC6405j.m14278f((SQLiteConnection) it, "it");
                return this.f3146b.invoke();
            case 1:
                Map it2 = (Map) it;
                AbstractC6405j.m14278f(it2, "it");
                for (Map.Entry entry : it2.entrySet()) {
                    if (((Boolean) entry.getValue()).booleanValue()) {
                        final Configuration.RuneDefined runeDefined = (Configuration.RuneDefined) entry.getKey();
                        ConfigurationRepository configurationRepository = ConfigurationRepository.f12930a;
                        final int i11 = 15;
                        Function1 function1 = new Function1() { // from class: qg.h
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                switch (i11) {
                                    case 0:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder, "builder");
                                        builder.m6915J(runeDefined);
                                        return builder;
                                    case 1:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder2 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder2, "builder");
                                        builder2.m6918M(runeDefined);
                                        return builder2;
                                    case 2:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder3 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder3, "builder");
                                        builder3.m6924S(runeDefined);
                                        return builder3;
                                    case 3:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder4 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder4, "builder");
                                        builder4.m6931Z(runeDefined);
                                        return builder4;
                                    case 4:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder5 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder5, "builder");
                                        builder5.m6916K(runeDefined);
                                        return builder5;
                                    case 5:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder6 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder6, "builder");
                                        builder6.m6910E(runeDefined);
                                        return builder6;
                                    case 6:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder7 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder7, "builder");
                                        builder7.m6930Y(runeDefined);
                                        return builder7;
                                    case 7:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder8 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder8, "builder");
                                        builder8.m6920O(runeDefined);
                                        return builder8;
                                    case 8:
                                        Configuration.AiSelectConfiguration.Builder builder9 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder9, "builder");
                                        builder9.m6820H(runeDefined);
                                        return builder9;
                                    case 9:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder10 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder10, "builder");
                                        builder10.m6927V(runeDefined);
                                        return builder10;
                                    case 10:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder11 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder11, "builder");
                                        builder11.m6911F(runeDefined);
                                        return builder11;
                                    case 11:
                                        Configuration.AiSelectConfiguration.Builder builder12 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder12, "builder");
                                        builder12.m6819G(runeDefined);
                                        return builder12;
                                    case 12:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder13 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder13, "builder");
                                        builder13.m6913H(runeDefined);
                                        return builder13;
                                    case 13:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder14 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder14, "builder");
                                        builder14.m6912G(runeDefined);
                                        return builder14;
                                    case 14:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder15 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder15, "builder");
                                        builder15.m6914I(runeDefined);
                                        return builder15;
                                    case 15:
                                        Configuration.AiSelectConfiguration.Builder builder16 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder16, "builder");
                                        builder16.m6832T(runeDefined);
                                        return builder16;
                                    default:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder17 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder17, "builder");
                                        builder17.m6923R(runeDefined);
                                        return builder17;
                                }
                            }
                        };
                        configurationRepository.getClass();
                        ConfigurationRepository.m6267f(function1);
                        this.f3146b.invoke();
                        return Unit.f28134a;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            case 2:
                boolean zBooleanValue = ((Boolean) it).booleanValue();
                ConfigurationRepository configurationRepository2 = ConfigurationRepository.f12930a;
                C3233d c3233d = new C3233d(21, zBooleanValue);
                configurationRepository2.getClass();
                ConfigurationRepository.m6269h(c3233d);
                this.f3146b.invoke();
                return Unit.f28134a;
            case 3:
                Map it3 = (Map) it;
                AbstractC6405j.m14278f(it3, "it");
                for (Map.Entry entry2 : it3.entrySet()) {
                    if (((Boolean) entry2.getValue()).booleanValue()) {
                        final Configuration.RuneDefined runeDefined2 = (Configuration.RuneDefined) entry2.getKey();
                        ConfigurationRepository configurationRepository3 = ConfigurationRepository.f12930a;
                        final int i12 = 5;
                        Function1 function2 = new Function1() { // from class: qg.h
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                switch (i12) {
                                    case 0:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder, "builder");
                                        builder.m6915J(runeDefined2);
                                        return builder;
                                    case 1:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder2 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder2, "builder");
                                        builder2.m6918M(runeDefined2);
                                        return builder2;
                                    case 2:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder3 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder3, "builder");
                                        builder3.m6924S(runeDefined2);
                                        return builder3;
                                    case 3:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder4 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder4, "builder");
                                        builder4.m6931Z(runeDefined2);
                                        return builder4;
                                    case 4:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder5 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder5, "builder");
                                        builder5.m6916K(runeDefined2);
                                        return builder5;
                                    case 5:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder6 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder6, "builder");
                                        builder6.m6910E(runeDefined2);
                                        return builder6;
                                    case 6:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder7 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder7, "builder");
                                        builder7.m6930Y(runeDefined2);
                                        return builder7;
                                    case 7:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder8 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder8, "builder");
                                        builder8.m6920O(runeDefined2);
                                        return builder8;
                                    case 8:
                                        Configuration.AiSelectConfiguration.Builder builder9 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder9, "builder");
                                        builder9.m6820H(runeDefined2);
                                        return builder9;
                                    case 9:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder10 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder10, "builder");
                                        builder10.m6927V(runeDefined2);
                                        return builder10;
                                    case 10:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder11 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder11, "builder");
                                        builder11.m6911F(runeDefined2);
                                        return builder11;
                                    case 11:
                                        Configuration.AiSelectConfiguration.Builder builder12 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder12, "builder");
                                        builder12.m6819G(runeDefined2);
                                        return builder12;
                                    case 12:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder13 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder13, "builder");
                                        builder13.m6913H(runeDefined2);
                                        return builder13;
                                    case 13:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder14 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder14, "builder");
                                        builder14.m6912G(runeDefined2);
                                        return builder14;
                                    case 14:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder15 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder15, "builder");
                                        builder15.m6914I(runeDefined2);
                                        return builder15;
                                    case 15:
                                        Configuration.AiSelectConfiguration.Builder builder16 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder16, "builder");
                                        builder16.m6832T(runeDefined2);
                                        return builder16;
                                    default:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder17 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder17, "builder");
                                        builder17.m6923R(runeDefined2);
                                        return builder17;
                                }
                            }
                        };
                        configurationRepository3.getClass();
                        ConfigurationRepository.m6269h(function2);
                        this.f3146b.invoke();
                        return Unit.f28134a;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            case 4:
                Map it4 = (Map) it;
                AbstractC6405j.m14278f(it4, "it");
                for (Map.Entry entry3 : it4.entrySet()) {
                    if (((Boolean) entry3.getValue()).booleanValue()) {
                        final Configuration.RuneDefined runeDefined3 = (Configuration.RuneDefined) entry3.getKey();
                        ConfigurationRepository configurationRepository4 = ConfigurationRepository.f12930a;
                        final int i13 = 16;
                        Function1 function3 = new Function1() { // from class: qg.h
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                switch (i13) {
                                    case 0:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder, "builder");
                                        builder.m6915J(runeDefined3);
                                        return builder;
                                    case 1:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder2 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder2, "builder");
                                        builder2.m6918M(runeDefined3);
                                        return builder2;
                                    case 2:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder3 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder3, "builder");
                                        builder3.m6924S(runeDefined3);
                                        return builder3;
                                    case 3:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder4 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder4, "builder");
                                        builder4.m6931Z(runeDefined3);
                                        return builder4;
                                    case 4:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder5 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder5, "builder");
                                        builder5.m6916K(runeDefined3);
                                        return builder5;
                                    case 5:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder6 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder6, "builder");
                                        builder6.m6910E(runeDefined3);
                                        return builder6;
                                    case 6:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder7 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder7, "builder");
                                        builder7.m6930Y(runeDefined3);
                                        return builder7;
                                    case 7:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder8 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder8, "builder");
                                        builder8.m6920O(runeDefined3);
                                        return builder8;
                                    case 8:
                                        Configuration.AiSelectConfiguration.Builder builder9 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder9, "builder");
                                        builder9.m6820H(runeDefined3);
                                        return builder9;
                                    case 9:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder10 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder10, "builder");
                                        builder10.m6927V(runeDefined3);
                                        return builder10;
                                    case 10:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder11 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder11, "builder");
                                        builder11.m6911F(runeDefined3);
                                        return builder11;
                                    case 11:
                                        Configuration.AiSelectConfiguration.Builder builder12 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder12, "builder");
                                        builder12.m6819G(runeDefined3);
                                        return builder12;
                                    case 12:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder13 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder13, "builder");
                                        builder13.m6913H(runeDefined3);
                                        return builder13;
                                    case 13:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder14 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder14, "builder");
                                        builder14.m6912G(runeDefined3);
                                        return builder14;
                                    case 14:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder15 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder15, "builder");
                                        builder15.m6914I(runeDefined3);
                                        return builder15;
                                    case 15:
                                        Configuration.AiSelectConfiguration.Builder builder16 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder16, "builder");
                                        builder16.m6832T(runeDefined3);
                                        return builder16;
                                    default:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder17 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder17, "builder");
                                        builder17.m6923R(runeDefined3);
                                        return builder17;
                                }
                            }
                        };
                        configurationRepository4.getClass();
                        ConfigurationRepository.m6269h(function3);
                        this.f3146b.invoke();
                        return Unit.f28134a;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            case 5:
                Map it5 = (Map) it;
                AbstractC6405j.m14278f(it5, "it");
                for (Map.Entry entry4 : it5.entrySet()) {
                    if (((Boolean) entry4.getValue()).booleanValue()) {
                        final Configuration.RuneDefined runeDefined4 = (Configuration.RuneDefined) entry4.getKey();
                        ConfigurationRepository configurationRepository5 = ConfigurationRepository.f12930a;
                        final int i14 = 12;
                        Function1 function4 = new Function1() { // from class: qg.h
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                switch (i14) {
                                    case 0:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder, "builder");
                                        builder.m6915J(runeDefined4);
                                        return builder;
                                    case 1:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder2 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder2, "builder");
                                        builder2.m6918M(runeDefined4);
                                        return builder2;
                                    case 2:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder3 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder3, "builder");
                                        builder3.m6924S(runeDefined4);
                                        return builder3;
                                    case 3:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder4 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder4, "builder");
                                        builder4.m6931Z(runeDefined4);
                                        return builder4;
                                    case 4:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder5 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder5, "builder");
                                        builder5.m6916K(runeDefined4);
                                        return builder5;
                                    case 5:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder6 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder6, "builder");
                                        builder6.m6910E(runeDefined4);
                                        return builder6;
                                    case 6:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder7 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder7, "builder");
                                        builder7.m6930Y(runeDefined4);
                                        return builder7;
                                    case 7:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder8 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder8, "builder");
                                        builder8.m6920O(runeDefined4);
                                        return builder8;
                                    case 8:
                                        Configuration.AiSelectConfiguration.Builder builder9 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder9, "builder");
                                        builder9.m6820H(runeDefined4);
                                        return builder9;
                                    case 9:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder10 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder10, "builder");
                                        builder10.m6927V(runeDefined4);
                                        return builder10;
                                    case 10:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder11 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder11, "builder");
                                        builder11.m6911F(runeDefined4);
                                        return builder11;
                                    case 11:
                                        Configuration.AiSelectConfiguration.Builder builder12 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder12, "builder");
                                        builder12.m6819G(runeDefined4);
                                        return builder12;
                                    case 12:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder13 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder13, "builder");
                                        builder13.m6913H(runeDefined4);
                                        return builder13;
                                    case 13:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder14 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder14, "builder");
                                        builder14.m6912G(runeDefined4);
                                        return builder14;
                                    case 14:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder15 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder15, "builder");
                                        builder15.m6914I(runeDefined4);
                                        return builder15;
                                    case 15:
                                        Configuration.AiSelectConfiguration.Builder builder16 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder16, "builder");
                                        builder16.m6832T(runeDefined4);
                                        return builder16;
                                    default:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder17 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder17, "builder");
                                        builder17.m6923R(runeDefined4);
                                        return builder17;
                                }
                            }
                        };
                        configurationRepository5.getClass();
                        ConfigurationRepository.m6269h(function4);
                        this.f3146b.invoke();
                        return Unit.f28134a;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            case 6:
                Map it6 = (Map) it;
                AbstractC6405j.m14278f(it6, "it");
                for (Map.Entry entry5 : it6.entrySet()) {
                    if (((Boolean) entry5.getValue()).booleanValue()) {
                        final Configuration.RuneDefined runeDefined5 = (Configuration.RuneDefined) entry5.getKey();
                        ConfigurationRepository configurationRepository6 = ConfigurationRepository.f12930a;
                        final int i15 = 14;
                        Function1 function5 = new Function1() { // from class: qg.h
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                switch (i15) {
                                    case 0:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder, "builder");
                                        builder.m6915J(runeDefined5);
                                        return builder;
                                    case 1:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder2 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder2, "builder");
                                        builder2.m6918M(runeDefined5);
                                        return builder2;
                                    case 2:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder3 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder3, "builder");
                                        builder3.m6924S(runeDefined5);
                                        return builder3;
                                    case 3:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder4 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder4, "builder");
                                        builder4.m6931Z(runeDefined5);
                                        return builder4;
                                    case 4:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder5 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder5, "builder");
                                        builder5.m6916K(runeDefined5);
                                        return builder5;
                                    case 5:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder6 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder6, "builder");
                                        builder6.m6910E(runeDefined5);
                                        return builder6;
                                    case 6:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder7 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder7, "builder");
                                        builder7.m6930Y(runeDefined5);
                                        return builder7;
                                    case 7:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder8 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder8, "builder");
                                        builder8.m6920O(runeDefined5);
                                        return builder8;
                                    case 8:
                                        Configuration.AiSelectConfiguration.Builder builder9 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder9, "builder");
                                        builder9.m6820H(runeDefined5);
                                        return builder9;
                                    case 9:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder10 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder10, "builder");
                                        builder10.m6927V(runeDefined5);
                                        return builder10;
                                    case 10:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder11 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder11, "builder");
                                        builder11.m6911F(runeDefined5);
                                        return builder11;
                                    case 11:
                                        Configuration.AiSelectConfiguration.Builder builder12 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder12, "builder");
                                        builder12.m6819G(runeDefined5);
                                        return builder12;
                                    case 12:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder13 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder13, "builder");
                                        builder13.m6913H(runeDefined5);
                                        return builder13;
                                    case 13:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder14 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder14, "builder");
                                        builder14.m6912G(runeDefined5);
                                        return builder14;
                                    case 14:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder15 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder15, "builder");
                                        builder15.m6914I(runeDefined5);
                                        return builder15;
                                    case 15:
                                        Configuration.AiSelectConfiguration.Builder builder16 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder16, "builder");
                                        builder16.m6832T(runeDefined5);
                                        return builder16;
                                    default:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder17 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder17, "builder");
                                        builder17.m6923R(runeDefined5);
                                        return builder17;
                                }
                            }
                        };
                        configurationRepository6.getClass();
                        ConfigurationRepository.m6269h(function5);
                        this.f3146b.invoke();
                        return Unit.f28134a;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            case 7:
                Map it7 = (Map) it;
                AbstractC6405j.m14278f(it7, "it");
                for (Map.Entry entry6 : it7.entrySet()) {
                    if (((Boolean) entry6.getValue()).booleanValue()) {
                        final Configuration.RuneDefined runeDefined6 = (Configuration.RuneDefined) entry6.getKey();
                        ConfigurationRepository configurationRepository7 = ConfigurationRepository.f12930a;
                        final int i16 = 10;
                        Function1 function6 = new Function1() { // from class: qg.h
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                switch (i16) {
                                    case 0:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder, "builder");
                                        builder.m6915J(runeDefined6);
                                        return builder;
                                    case 1:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder2 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder2, "builder");
                                        builder2.m6918M(runeDefined6);
                                        return builder2;
                                    case 2:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder3 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder3, "builder");
                                        builder3.m6924S(runeDefined6);
                                        return builder3;
                                    case 3:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder4 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder4, "builder");
                                        builder4.m6931Z(runeDefined6);
                                        return builder4;
                                    case 4:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder5 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder5, "builder");
                                        builder5.m6916K(runeDefined6);
                                        return builder5;
                                    case 5:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder6 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder6, "builder");
                                        builder6.m6910E(runeDefined6);
                                        return builder6;
                                    case 6:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder7 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder7, "builder");
                                        builder7.m6930Y(runeDefined6);
                                        return builder7;
                                    case 7:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder8 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder8, "builder");
                                        builder8.m6920O(runeDefined6);
                                        return builder8;
                                    case 8:
                                        Configuration.AiSelectConfiguration.Builder builder9 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder9, "builder");
                                        builder9.m6820H(runeDefined6);
                                        return builder9;
                                    case 9:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder10 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder10, "builder");
                                        builder10.m6927V(runeDefined6);
                                        return builder10;
                                    case 10:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder11 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder11, "builder");
                                        builder11.m6911F(runeDefined6);
                                        return builder11;
                                    case 11:
                                        Configuration.AiSelectConfiguration.Builder builder12 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder12, "builder");
                                        builder12.m6819G(runeDefined6);
                                        return builder12;
                                    case 12:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder13 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder13, "builder");
                                        builder13.m6913H(runeDefined6);
                                        return builder13;
                                    case 13:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder14 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder14, "builder");
                                        builder14.m6912G(runeDefined6);
                                        return builder14;
                                    case 14:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder15 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder15, "builder");
                                        builder15.m6914I(runeDefined6);
                                        return builder15;
                                    case 15:
                                        Configuration.AiSelectConfiguration.Builder builder16 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder16, "builder");
                                        builder16.m6832T(runeDefined6);
                                        return builder16;
                                    default:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder17 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder17, "builder");
                                        builder17.m6923R(runeDefined6);
                                        return builder17;
                                }
                            }
                        };
                        configurationRepository7.getClass();
                        ConfigurationRepository.m6269h(function6);
                        this.f3146b.invoke();
                        return Unit.f28134a;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            case 8:
                Map it8 = (Map) it;
                AbstractC6405j.m14278f(it8, "it");
                for (Map.Entry entry7 : it8.entrySet()) {
                    if (((Boolean) entry7.getValue()).booleanValue()) {
                        final Configuration.RuneDefined runeDefined7 = (Configuration.RuneDefined) entry7.getKey();
                        ConfigurationRepository configurationRepository8 = ConfigurationRepository.f12930a;
                        final int i17 = 13;
                        Function1 function7 = new Function1() { // from class: qg.h
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                switch (i17) {
                                    case 0:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder, "builder");
                                        builder.m6915J(runeDefined7);
                                        return builder;
                                    case 1:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder2 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder2, "builder");
                                        builder2.m6918M(runeDefined7);
                                        return builder2;
                                    case 2:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder3 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder3, "builder");
                                        builder3.m6924S(runeDefined7);
                                        return builder3;
                                    case 3:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder4 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder4, "builder");
                                        builder4.m6931Z(runeDefined7);
                                        return builder4;
                                    case 4:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder5 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder5, "builder");
                                        builder5.m6916K(runeDefined7);
                                        return builder5;
                                    case 5:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder6 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder6, "builder");
                                        builder6.m6910E(runeDefined7);
                                        return builder6;
                                    case 6:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder7 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder7, "builder");
                                        builder7.m6930Y(runeDefined7);
                                        return builder7;
                                    case 7:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder8 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder8, "builder");
                                        builder8.m6920O(runeDefined7);
                                        return builder8;
                                    case 8:
                                        Configuration.AiSelectConfiguration.Builder builder9 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder9, "builder");
                                        builder9.m6820H(runeDefined7);
                                        return builder9;
                                    case 9:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder10 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder10, "builder");
                                        builder10.m6927V(runeDefined7);
                                        return builder10;
                                    case 10:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder11 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder11, "builder");
                                        builder11.m6911F(runeDefined7);
                                        return builder11;
                                    case 11:
                                        Configuration.AiSelectConfiguration.Builder builder12 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder12, "builder");
                                        builder12.m6819G(runeDefined7);
                                        return builder12;
                                    case 12:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder13 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder13, "builder");
                                        builder13.m6913H(runeDefined7);
                                        return builder13;
                                    case 13:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder14 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder14, "builder");
                                        builder14.m6912G(runeDefined7);
                                        return builder14;
                                    case 14:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder15 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder15, "builder");
                                        builder15.m6914I(runeDefined7);
                                        return builder15;
                                    case 15:
                                        Configuration.AiSelectConfiguration.Builder builder16 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder16, "builder");
                                        builder16.m6832T(runeDefined7);
                                        return builder16;
                                    default:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder17 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder17, "builder");
                                        builder17.m6923R(runeDefined7);
                                        return builder17;
                                }
                            }
                        };
                        configurationRepository8.getClass();
                        ConfigurationRepository.m6269h(function7);
                        this.f3146b.invoke();
                        return Unit.f28134a;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            case 9:
                Map it9 = (Map) it;
                AbstractC6405j.m14278f(it9, "it");
                for (Map.Entry entry8 : it9.entrySet()) {
                    if (((Boolean) entry8.getValue()).booleanValue()) {
                        Configuration.MultimodalInferenceSolution multimodalInferenceSolution = (Configuration.MultimodalInferenceSolution) entry8.getKey();
                        ConfigurationRepository configurationRepository9 = ConfigurationRepository.f12930a;
                        C5422b c5422b = new C5422b(20, multimodalInferenceSolution);
                        configurationRepository9.getClass();
                        ConfigurationRepository.m6269h(c5422b);
                        this.f3146b.invoke();
                        return Unit.f28134a;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            case 10:
                Map it10 = (Map) it;
                AbstractC6405j.m14278f(it10, "it");
                for (Map.Entry entry9 : it10.entrySet()) {
                    if (((Boolean) entry9.getValue()).booleanValue()) {
                        final Configuration.RuneDefined runeDefined8 = (Configuration.RuneDefined) entry9.getKey();
                        ConfigurationRepository configurationRepository10 = ConfigurationRepository.f12930a;
                        final int i18 = 4;
                        Function1 function8 = new Function1() { // from class: qg.h
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                switch (i18) {
                                    case 0:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder, "builder");
                                        builder.m6915J(runeDefined8);
                                        return builder;
                                    case 1:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder2 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder2, "builder");
                                        builder2.m6918M(runeDefined8);
                                        return builder2;
                                    case 2:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder3 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder3, "builder");
                                        builder3.m6924S(runeDefined8);
                                        return builder3;
                                    case 3:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder4 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder4, "builder");
                                        builder4.m6931Z(runeDefined8);
                                        return builder4;
                                    case 4:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder5 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder5, "builder");
                                        builder5.m6916K(runeDefined8);
                                        return builder5;
                                    case 5:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder6 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder6, "builder");
                                        builder6.m6910E(runeDefined8);
                                        return builder6;
                                    case 6:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder7 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder7, "builder");
                                        builder7.m6930Y(runeDefined8);
                                        return builder7;
                                    case 7:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder8 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder8, "builder");
                                        builder8.m6920O(runeDefined8);
                                        return builder8;
                                    case 8:
                                        Configuration.AiSelectConfiguration.Builder builder9 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder9, "builder");
                                        builder9.m6820H(runeDefined8);
                                        return builder9;
                                    case 9:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder10 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder10, "builder");
                                        builder10.m6927V(runeDefined8);
                                        return builder10;
                                    case 10:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder11 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder11, "builder");
                                        builder11.m6911F(runeDefined8);
                                        return builder11;
                                    case 11:
                                        Configuration.AiSelectConfiguration.Builder builder12 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder12, "builder");
                                        builder12.m6819G(runeDefined8);
                                        return builder12;
                                    case 12:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder13 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder13, "builder");
                                        builder13.m6913H(runeDefined8);
                                        return builder13;
                                    case 13:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder14 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder14, "builder");
                                        builder14.m6912G(runeDefined8);
                                        return builder14;
                                    case 14:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder15 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder15, "builder");
                                        builder15.m6914I(runeDefined8);
                                        return builder15;
                                    case 15:
                                        Configuration.AiSelectConfiguration.Builder builder16 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder16, "builder");
                                        builder16.m6832T(runeDefined8);
                                        return builder16;
                                    default:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder17 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder17, "builder");
                                        builder17.m6923R(runeDefined8);
                                        return builder17;
                                }
                            }
                        };
                        configurationRepository10.getClass();
                        ConfigurationRepository.m6269h(function8);
                        this.f3146b.invoke();
                        return Unit.f28134a;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            case 11:
                boolean zBooleanValue2 = ((Boolean) it).booleanValue();
                ConfigurationRepository configurationRepository11 = ConfigurationRepository.f12930a;
                C3233d c3233d2 = new C3233d(17, zBooleanValue2);
                configurationRepository11.getClass();
                ConfigurationRepository.m6269h(c3233d2);
                this.f3146b.invoke();
                return Unit.f28134a;
            case 12:
                Map it11 = (Map) it;
                AbstractC6405j.m14278f(it11, "it");
                for (Map.Entry entry10 : it11.entrySet()) {
                    if (((Boolean) entry10.getValue()).booleanValue()) {
                        final Configuration.RuneDefined runeDefined9 = (Configuration.RuneDefined) entry10.getKey();
                        ConfigurationRepository configurationRepository12 = ConfigurationRepository.f12930a;
                        final int i19 = 8;
                        Function1 function9 = new Function1() { // from class: qg.h
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                switch (i19) {
                                    case 0:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder, "builder");
                                        builder.m6915J(runeDefined9);
                                        return builder;
                                    case 1:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder2 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder2, "builder");
                                        builder2.m6918M(runeDefined9);
                                        return builder2;
                                    case 2:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder3 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder3, "builder");
                                        builder3.m6924S(runeDefined9);
                                        return builder3;
                                    case 3:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder4 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder4, "builder");
                                        builder4.m6931Z(runeDefined9);
                                        return builder4;
                                    case 4:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder5 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder5, "builder");
                                        builder5.m6916K(runeDefined9);
                                        return builder5;
                                    case 5:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder6 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder6, "builder");
                                        builder6.m6910E(runeDefined9);
                                        return builder6;
                                    case 6:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder7 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder7, "builder");
                                        builder7.m6930Y(runeDefined9);
                                        return builder7;
                                    case 7:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder8 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder8, "builder");
                                        builder8.m6920O(runeDefined9);
                                        return builder8;
                                    case 8:
                                        Configuration.AiSelectConfiguration.Builder builder9 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder9, "builder");
                                        builder9.m6820H(runeDefined9);
                                        return builder9;
                                    case 9:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder10 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder10, "builder");
                                        builder10.m6927V(runeDefined9);
                                        return builder10;
                                    case 10:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder11 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder11, "builder");
                                        builder11.m6911F(runeDefined9);
                                        return builder11;
                                    case 11:
                                        Configuration.AiSelectConfiguration.Builder builder12 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder12, "builder");
                                        builder12.m6819G(runeDefined9);
                                        return builder12;
                                    case 12:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder13 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder13, "builder");
                                        builder13.m6913H(runeDefined9);
                                        return builder13;
                                    case 13:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder14 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder14, "builder");
                                        builder14.m6912G(runeDefined9);
                                        return builder14;
                                    case 14:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder15 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder15, "builder");
                                        builder15.m6914I(runeDefined9);
                                        return builder15;
                                    case 15:
                                        Configuration.AiSelectConfiguration.Builder builder16 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder16, "builder");
                                        builder16.m6832T(runeDefined9);
                                        return builder16;
                                    default:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder17 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder17, "builder");
                                        builder17.m6923R(runeDefined9);
                                        return builder17;
                                }
                            }
                        };
                        configurationRepository12.getClass();
                        ConfigurationRepository.m6267f(function9);
                        this.f3146b.invoke();
                        return Unit.f28134a;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            case 13:
                Map it12 = (Map) it;
                AbstractC6405j.m14278f(it12, "it");
                for (Map.Entry entry11 : it12.entrySet()) {
                    if (((Boolean) entry11.getValue()).booleanValue()) {
                        final Configuration.RuneDefined runeDefined10 = (Configuration.RuneDefined) entry11.getKey();
                        ConfigurationRepository configurationRepository13 = ConfigurationRepository.f12930a;
                        final int i21 = 7;
                        Function1 function10 = new Function1() { // from class: qg.h
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                switch (i21) {
                                    case 0:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder, "builder");
                                        builder.m6915J(runeDefined10);
                                        return builder;
                                    case 1:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder2 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder2, "builder");
                                        builder2.m6918M(runeDefined10);
                                        return builder2;
                                    case 2:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder3 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder3, "builder");
                                        builder3.m6924S(runeDefined10);
                                        return builder3;
                                    case 3:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder4 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder4, "builder");
                                        builder4.m6931Z(runeDefined10);
                                        return builder4;
                                    case 4:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder5 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder5, "builder");
                                        builder5.m6916K(runeDefined10);
                                        return builder5;
                                    case 5:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder6 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder6, "builder");
                                        builder6.m6910E(runeDefined10);
                                        return builder6;
                                    case 6:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder7 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder7, "builder");
                                        builder7.m6930Y(runeDefined10);
                                        return builder7;
                                    case 7:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder8 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder8, "builder");
                                        builder8.m6920O(runeDefined10);
                                        return builder8;
                                    case 8:
                                        Configuration.AiSelectConfiguration.Builder builder9 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder9, "builder");
                                        builder9.m6820H(runeDefined10);
                                        return builder9;
                                    case 9:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder10 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder10, "builder");
                                        builder10.m6927V(runeDefined10);
                                        return builder10;
                                    case 10:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder11 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder11, "builder");
                                        builder11.m6911F(runeDefined10);
                                        return builder11;
                                    case 11:
                                        Configuration.AiSelectConfiguration.Builder builder12 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder12, "builder");
                                        builder12.m6819G(runeDefined10);
                                        return builder12;
                                    case 12:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder13 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder13, "builder");
                                        builder13.m6913H(runeDefined10);
                                        return builder13;
                                    case 13:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder14 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder14, "builder");
                                        builder14.m6912G(runeDefined10);
                                        return builder14;
                                    case 14:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder15 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder15, "builder");
                                        builder15.m6914I(runeDefined10);
                                        return builder15;
                                    case 15:
                                        Configuration.AiSelectConfiguration.Builder builder16 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder16, "builder");
                                        builder16.m6832T(runeDefined10);
                                        return builder16;
                                    default:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder17 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder17, "builder");
                                        builder17.m6923R(runeDefined10);
                                        return builder17;
                                }
                            }
                        };
                        configurationRepository13.getClass();
                        ConfigurationRepository.m6269h(function10);
                        this.f3146b.invoke();
                        return Unit.f28134a;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            case 14:
                Map it13 = (Map) it;
                AbstractC6405j.m14278f(it13, "it");
                for (Map.Entry entry12 : it13.entrySet()) {
                    if (((Boolean) entry12.getValue()).booleanValue()) {
                        final Configuration.RuneDefined runeDefined11 = (Configuration.RuneDefined) entry12.getKey();
                        ConfigurationRepository configurationRepository14 = ConfigurationRepository.f12930a;
                        final int i22 = 11;
                        Function1 function11 = new Function1() { // from class: qg.h
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                switch (i22) {
                                    case 0:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder, "builder");
                                        builder.m6915J(runeDefined11);
                                        return builder;
                                    case 1:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder2 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder2, "builder");
                                        builder2.m6918M(runeDefined11);
                                        return builder2;
                                    case 2:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder3 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder3, "builder");
                                        builder3.m6924S(runeDefined11);
                                        return builder3;
                                    case 3:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder4 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder4, "builder");
                                        builder4.m6931Z(runeDefined11);
                                        return builder4;
                                    case 4:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder5 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder5, "builder");
                                        builder5.m6916K(runeDefined11);
                                        return builder5;
                                    case 5:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder6 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder6, "builder");
                                        builder6.m6910E(runeDefined11);
                                        return builder6;
                                    case 6:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder7 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder7, "builder");
                                        builder7.m6930Y(runeDefined11);
                                        return builder7;
                                    case 7:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder8 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder8, "builder");
                                        builder8.m6920O(runeDefined11);
                                        return builder8;
                                    case 8:
                                        Configuration.AiSelectConfiguration.Builder builder9 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder9, "builder");
                                        builder9.m6820H(runeDefined11);
                                        return builder9;
                                    case 9:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder10 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder10, "builder");
                                        builder10.m6927V(runeDefined11);
                                        return builder10;
                                    case 10:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder11 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder11, "builder");
                                        builder11.m6911F(runeDefined11);
                                        return builder11;
                                    case 11:
                                        Configuration.AiSelectConfiguration.Builder builder12 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder12, "builder");
                                        builder12.m6819G(runeDefined11);
                                        return builder12;
                                    case 12:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder13 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder13, "builder");
                                        builder13.m6913H(runeDefined11);
                                        return builder13;
                                    case 13:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder14 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder14, "builder");
                                        builder14.m6912G(runeDefined11);
                                        return builder14;
                                    case 14:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder15 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder15, "builder");
                                        builder15.m6914I(runeDefined11);
                                        return builder15;
                                    case 15:
                                        Configuration.AiSelectConfiguration.Builder builder16 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder16, "builder");
                                        builder16.m6832T(runeDefined11);
                                        return builder16;
                                    default:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder17 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder17, "builder");
                                        builder17.m6923R(runeDefined11);
                                        return builder17;
                                }
                            }
                        };
                        configurationRepository14.getClass();
                        ConfigurationRepository.m6267f(function11);
                        this.f3146b.invoke();
                        return Unit.f28134a;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            case 15:
                Map it14 = (Map) it;
                AbstractC6405j.m14278f(it14, "it");
                for (Map.Entry entry13 : it14.entrySet()) {
                    if (((Boolean) entry13.getValue()).booleanValue()) {
                        final Configuration.RuneDefined runeDefined12 = (Configuration.RuneDefined) entry13.getKey();
                        ConfigurationRepository configurationRepository15 = ConfigurationRepository.f12930a;
                        final int i23 = 2;
                        Function1 function12 = new Function1() { // from class: qg.h
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                switch (i23) {
                                    case 0:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder, "builder");
                                        builder.m6915J(runeDefined12);
                                        return builder;
                                    case 1:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder2 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder2, "builder");
                                        builder2.m6918M(runeDefined12);
                                        return builder2;
                                    case 2:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder3 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder3, "builder");
                                        builder3.m6924S(runeDefined12);
                                        return builder3;
                                    case 3:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder4 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder4, "builder");
                                        builder4.m6931Z(runeDefined12);
                                        return builder4;
                                    case 4:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder5 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder5, "builder");
                                        builder5.m6916K(runeDefined12);
                                        return builder5;
                                    case 5:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder6 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder6, "builder");
                                        builder6.m6910E(runeDefined12);
                                        return builder6;
                                    case 6:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder7 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder7, "builder");
                                        builder7.m6930Y(runeDefined12);
                                        return builder7;
                                    case 7:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder8 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder8, "builder");
                                        builder8.m6920O(runeDefined12);
                                        return builder8;
                                    case 8:
                                        Configuration.AiSelectConfiguration.Builder builder9 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder9, "builder");
                                        builder9.m6820H(runeDefined12);
                                        return builder9;
                                    case 9:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder10 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder10, "builder");
                                        builder10.m6927V(runeDefined12);
                                        return builder10;
                                    case 10:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder11 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder11, "builder");
                                        builder11.m6911F(runeDefined12);
                                        return builder11;
                                    case 11:
                                        Configuration.AiSelectConfiguration.Builder builder12 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder12, "builder");
                                        builder12.m6819G(runeDefined12);
                                        return builder12;
                                    case 12:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder13 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder13, "builder");
                                        builder13.m6913H(runeDefined12);
                                        return builder13;
                                    case 13:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder14 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder14, "builder");
                                        builder14.m6912G(runeDefined12);
                                        return builder14;
                                    case 14:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder15 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder15, "builder");
                                        builder15.m6914I(runeDefined12);
                                        return builder15;
                                    case 15:
                                        Configuration.AiSelectConfiguration.Builder builder16 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder16, "builder");
                                        builder16.m6832T(runeDefined12);
                                        return builder16;
                                    default:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder17 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder17, "builder");
                                        builder17.m6923R(runeDefined12);
                                        return builder17;
                                }
                            }
                        };
                        configurationRepository15.getClass();
                        ConfigurationRepository.m6269h(function12);
                        this.f3146b.invoke();
                        return Unit.f28134a;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            case 16:
                Map it15 = (Map) it;
                AbstractC6405j.m14278f(it15, "it");
                for (Map.Entry entry14 : it15.entrySet()) {
                    if (((Boolean) entry14.getValue()).booleanValue()) {
                        final Configuration.RuneDefined runeDefined13 = (Configuration.RuneDefined) entry14.getKey();
                        ConfigurationRepository configurationRepository16 = ConfigurationRepository.f12930a;
                        final int i24 = 3;
                        Function1 function13 = new Function1() { // from class: qg.h
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                switch (i24) {
                                    case 0:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder, "builder");
                                        builder.m6915J(runeDefined13);
                                        return builder;
                                    case 1:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder2 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder2, "builder");
                                        builder2.m6918M(runeDefined13);
                                        return builder2;
                                    case 2:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder3 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder3, "builder");
                                        builder3.m6924S(runeDefined13);
                                        return builder3;
                                    case 3:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder4 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder4, "builder");
                                        builder4.m6931Z(runeDefined13);
                                        return builder4;
                                    case 4:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder5 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder5, "builder");
                                        builder5.m6916K(runeDefined13);
                                        return builder5;
                                    case 5:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder6 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder6, "builder");
                                        builder6.m6910E(runeDefined13);
                                        return builder6;
                                    case 6:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder7 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder7, "builder");
                                        builder7.m6930Y(runeDefined13);
                                        return builder7;
                                    case 7:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder8 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder8, "builder");
                                        builder8.m6920O(runeDefined13);
                                        return builder8;
                                    case 8:
                                        Configuration.AiSelectConfiguration.Builder builder9 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder9, "builder");
                                        builder9.m6820H(runeDefined13);
                                        return builder9;
                                    case 9:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder10 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder10, "builder");
                                        builder10.m6927V(runeDefined13);
                                        return builder10;
                                    case 10:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder11 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder11, "builder");
                                        builder11.m6911F(runeDefined13);
                                        return builder11;
                                    case 11:
                                        Configuration.AiSelectConfiguration.Builder builder12 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder12, "builder");
                                        builder12.m6819G(runeDefined13);
                                        return builder12;
                                    case 12:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder13 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder13, "builder");
                                        builder13.m6913H(runeDefined13);
                                        return builder13;
                                    case 13:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder14 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder14, "builder");
                                        builder14.m6912G(runeDefined13);
                                        return builder14;
                                    case 14:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder15 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder15, "builder");
                                        builder15.m6914I(runeDefined13);
                                        return builder15;
                                    case 15:
                                        Configuration.AiSelectConfiguration.Builder builder16 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder16, "builder");
                                        builder16.m6832T(runeDefined13);
                                        return builder16;
                                    default:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder17 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder17, "builder");
                                        builder17.m6923R(runeDefined13);
                                        return builder17;
                                }
                            }
                        };
                        configurationRepository16.getClass();
                        ConfigurationRepository.m6269h(function13);
                        this.f3146b.invoke();
                        return Unit.f28134a;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            case 17:
                Map it16 = (Map) it;
                AbstractC6405j.m14278f(it16, "it");
                for (Map.Entry entry15 : it16.entrySet()) {
                    if (((Boolean) entry15.getValue()).booleanValue()) {
                        final Configuration.RuneDefined runeDefined14 = (Configuration.RuneDefined) entry15.getKey();
                        ConfigurationRepository configurationRepository17 = ConfigurationRepository.f12930a;
                        final int i25 = 6;
                        Function1 function14 = new Function1() { // from class: qg.h
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                switch (i25) {
                                    case 0:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder, "builder");
                                        builder.m6915J(runeDefined14);
                                        return builder;
                                    case 1:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder2 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder2, "builder");
                                        builder2.m6918M(runeDefined14);
                                        return builder2;
                                    case 2:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder3 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder3, "builder");
                                        builder3.m6924S(runeDefined14);
                                        return builder3;
                                    case 3:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder4 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder4, "builder");
                                        builder4.m6931Z(runeDefined14);
                                        return builder4;
                                    case 4:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder5 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder5, "builder");
                                        builder5.m6916K(runeDefined14);
                                        return builder5;
                                    case 5:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder6 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder6, "builder");
                                        builder6.m6910E(runeDefined14);
                                        return builder6;
                                    case 6:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder7 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder7, "builder");
                                        builder7.m6930Y(runeDefined14);
                                        return builder7;
                                    case 7:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder8 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder8, "builder");
                                        builder8.m6920O(runeDefined14);
                                        return builder8;
                                    case 8:
                                        Configuration.AiSelectConfiguration.Builder builder9 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder9, "builder");
                                        builder9.m6820H(runeDefined14);
                                        return builder9;
                                    case 9:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder10 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder10, "builder");
                                        builder10.m6927V(runeDefined14);
                                        return builder10;
                                    case 10:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder11 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder11, "builder");
                                        builder11.m6911F(runeDefined14);
                                        return builder11;
                                    case 11:
                                        Configuration.AiSelectConfiguration.Builder builder12 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder12, "builder");
                                        builder12.m6819G(runeDefined14);
                                        return builder12;
                                    case 12:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder13 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder13, "builder");
                                        builder13.m6913H(runeDefined14);
                                        return builder13;
                                    case 13:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder14 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder14, "builder");
                                        builder14.m6912G(runeDefined14);
                                        return builder14;
                                    case 14:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder15 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder15, "builder");
                                        builder15.m6914I(runeDefined14);
                                        return builder15;
                                    case 15:
                                        Configuration.AiSelectConfiguration.Builder builder16 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder16, "builder");
                                        builder16.m6832T(runeDefined14);
                                        return builder16;
                                    default:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder17 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder17, "builder");
                                        builder17.m6923R(runeDefined14);
                                        return builder17;
                                }
                            }
                        };
                        configurationRepository17.getClass();
                        ConfigurationRepository.m6269h(function14);
                        this.f3146b.invoke();
                        return Unit.f28134a;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            case 18:
                Map it17 = (Map) it;
                AbstractC6405j.m14278f(it17, "it");
                for (Map.Entry entry16 : it17.entrySet()) {
                    if (((Boolean) entry16.getValue()).booleanValue()) {
                        final Configuration.RuneDefined runeDefined15 = (Configuration.RuneDefined) entry16.getKey();
                        ConfigurationRepository configurationRepository18 = ConfigurationRepository.f12930a;
                        final int i26 = 9;
                        Function1 function15 = new Function1() { // from class: qg.h
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                switch (i26) {
                                    case 0:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder, "builder");
                                        builder.m6915J(runeDefined15);
                                        return builder;
                                    case 1:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder2 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder2, "builder");
                                        builder2.m6918M(runeDefined15);
                                        return builder2;
                                    case 2:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder3 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder3, "builder");
                                        builder3.m6924S(runeDefined15);
                                        return builder3;
                                    case 3:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder4 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder4, "builder");
                                        builder4.m6931Z(runeDefined15);
                                        return builder4;
                                    case 4:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder5 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder5, "builder");
                                        builder5.m6916K(runeDefined15);
                                        return builder5;
                                    case 5:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder6 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder6, "builder");
                                        builder6.m6910E(runeDefined15);
                                        return builder6;
                                    case 6:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder7 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder7, "builder");
                                        builder7.m6930Y(runeDefined15);
                                        return builder7;
                                    case 7:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder8 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder8, "builder");
                                        builder8.m6920O(runeDefined15);
                                        return builder8;
                                    case 8:
                                        Configuration.AiSelectConfiguration.Builder builder9 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder9, "builder");
                                        builder9.m6820H(runeDefined15);
                                        return builder9;
                                    case 9:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder10 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder10, "builder");
                                        builder10.m6927V(runeDefined15);
                                        return builder10;
                                    case 10:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder11 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder11, "builder");
                                        builder11.m6911F(runeDefined15);
                                        return builder11;
                                    case 11:
                                        Configuration.AiSelectConfiguration.Builder builder12 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder12, "builder");
                                        builder12.m6819G(runeDefined15);
                                        return builder12;
                                    case 12:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder13 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder13, "builder");
                                        builder13.m6913H(runeDefined15);
                                        return builder13;
                                    case 13:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder14 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder14, "builder");
                                        builder14.m6912G(runeDefined15);
                                        return builder14;
                                    case 14:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder15 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder15, "builder");
                                        builder15.m6914I(runeDefined15);
                                        return builder15;
                                    case 15:
                                        Configuration.AiSelectConfiguration.Builder builder16 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder16, "builder");
                                        builder16.m6832T(runeDefined15);
                                        return builder16;
                                    default:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder17 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder17, "builder");
                                        builder17.m6923R(runeDefined15);
                                        return builder17;
                                }
                            }
                        };
                        configurationRepository18.getClass();
                        ConfigurationRepository.m6269h(function15);
                        this.f3146b.invoke();
                        return Unit.f28134a;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            case 19:
                Map it18 = (Map) it;
                AbstractC6405j.m14278f(it18, "it");
                for (Map.Entry entry17 : it18.entrySet()) {
                    if (((Boolean) entry17.getValue()).booleanValue()) {
                        final Configuration.RuneDefined runeDefined16 = (Configuration.RuneDefined) entry17.getKey();
                        ConfigurationRepository configurationRepository19 = ConfigurationRepository.f12930a;
                        final int i27 = 0;
                        Function1 function16 = new Function1() { // from class: qg.h
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                switch (i27) {
                                    case 0:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder, "builder");
                                        builder.m6915J(runeDefined16);
                                        return builder;
                                    case 1:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder2 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder2, "builder");
                                        builder2.m6918M(runeDefined16);
                                        return builder2;
                                    case 2:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder3 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder3, "builder");
                                        builder3.m6924S(runeDefined16);
                                        return builder3;
                                    case 3:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder4 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder4, "builder");
                                        builder4.m6931Z(runeDefined16);
                                        return builder4;
                                    case 4:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder5 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder5, "builder");
                                        builder5.m6916K(runeDefined16);
                                        return builder5;
                                    case 5:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder6 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder6, "builder");
                                        builder6.m6910E(runeDefined16);
                                        return builder6;
                                    case 6:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder7 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder7, "builder");
                                        builder7.m6930Y(runeDefined16);
                                        return builder7;
                                    case 7:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder8 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder8, "builder");
                                        builder8.m6920O(runeDefined16);
                                        return builder8;
                                    case 8:
                                        Configuration.AiSelectConfiguration.Builder builder9 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder9, "builder");
                                        builder9.m6820H(runeDefined16);
                                        return builder9;
                                    case 9:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder10 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder10, "builder");
                                        builder10.m6927V(runeDefined16);
                                        return builder10;
                                    case 10:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder11 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder11, "builder");
                                        builder11.m6911F(runeDefined16);
                                        return builder11;
                                    case 11:
                                        Configuration.AiSelectConfiguration.Builder builder12 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder12, "builder");
                                        builder12.m6819G(runeDefined16);
                                        return builder12;
                                    case 12:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder13 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder13, "builder");
                                        builder13.m6913H(runeDefined16);
                                        return builder13;
                                    case 13:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder14 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder14, "builder");
                                        builder14.m6912G(runeDefined16);
                                        return builder14;
                                    case 14:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder15 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder15, "builder");
                                        builder15.m6914I(runeDefined16);
                                        return builder15;
                                    case 15:
                                        Configuration.AiSelectConfiguration.Builder builder16 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder16, "builder");
                                        builder16.m6832T(runeDefined16);
                                        return builder16;
                                    default:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder17 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder17, "builder");
                                        builder17.m6923R(runeDefined16);
                                        return builder17;
                                }
                            }
                        };
                        configurationRepository19.getClass();
                        ConfigurationRepository.m6269h(function16);
                        this.f3146b.invoke();
                        return Unit.f28134a;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            case 20:
                Map it19 = (Map) it;
                AbstractC6405j.m14278f(it19, "it");
                for (Map.Entry entry18 : it19.entrySet()) {
                    if (((Boolean) entry18.getValue()).booleanValue()) {
                        final Configuration.RuneDefined runeDefined17 = (Configuration.RuneDefined) entry18.getKey();
                        ConfigurationRepository configurationRepository20 = ConfigurationRepository.f12930a;
                        final int i28 = 1;
                        Function1 function17 = new Function1() { // from class: qg.h
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                switch (i28) {
                                    case 0:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder, "builder");
                                        builder.m6915J(runeDefined17);
                                        return builder;
                                    case 1:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder2 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder2, "builder");
                                        builder2.m6918M(runeDefined17);
                                        return builder2;
                                    case 2:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder3 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder3, "builder");
                                        builder3.m6924S(runeDefined17);
                                        return builder3;
                                    case 3:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder4 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder4, "builder");
                                        builder4.m6931Z(runeDefined17);
                                        return builder4;
                                    case 4:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder5 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder5, "builder");
                                        builder5.m6916K(runeDefined17);
                                        return builder5;
                                    case 5:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder6 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder6, "builder");
                                        builder6.m6910E(runeDefined17);
                                        return builder6;
                                    case 6:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder7 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder7, "builder");
                                        builder7.m6930Y(runeDefined17);
                                        return builder7;
                                    case 7:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder8 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder8, "builder");
                                        builder8.m6920O(runeDefined17);
                                        return builder8;
                                    case 8:
                                        Configuration.AiSelectConfiguration.Builder builder9 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder9, "builder");
                                        builder9.m6820H(runeDefined17);
                                        return builder9;
                                    case 9:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder10 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder10, "builder");
                                        builder10.m6927V(runeDefined17);
                                        return builder10;
                                    case 10:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder11 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder11, "builder");
                                        builder11.m6911F(runeDefined17);
                                        return builder11;
                                    case 11:
                                        Configuration.AiSelectConfiguration.Builder builder12 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder12, "builder");
                                        builder12.m6819G(runeDefined17);
                                        return builder12;
                                    case 12:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder13 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder13, "builder");
                                        builder13.m6913H(runeDefined17);
                                        return builder13;
                                    case 13:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder14 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder14, "builder");
                                        builder14.m6912G(runeDefined17);
                                        return builder14;
                                    case 14:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder15 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder15, "builder");
                                        builder15.m6914I(runeDefined17);
                                        return builder15;
                                    case 15:
                                        Configuration.AiSelectConfiguration.Builder builder16 = (Configuration.AiSelectConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder16, "builder");
                                        builder16.m6832T(runeDefined17);
                                        return builder16;
                                    default:
                                        Configuration.ScreenAiEngineConfiguration.Builder builder17 = (Configuration.ScreenAiEngineConfiguration.Builder) obj;
                                        AbstractC6405j.m14278f(builder17, "builder");
                                        builder17.m6923R(runeDefined17);
                                        return builder17;
                                }
                            }
                        };
                        configurationRepository20.getClass();
                        ConfigurationRepository.m6269h(function17);
                        this.f3146b.invoke();
                        return Unit.f28134a;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            default:
                AbstractC6405j.m14278f(it, "it");
                return this.f3146b.invoke();
        }
    }
}
