package com.samsung.android.app.sdk.deepsky.objectcapture.p056ui;

import android.content.Context;
import android.content.pm.Signature;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.RuntimeShader;
import android.net.Uri;
import android.os.Bundle;
import bh.ViewOnClickListenerC1132b;
import com.samsung.android.app.sdk.deepsky.textextraction.translate.TextTranslator;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.file.MediaUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.scrollcapture.util.GlobalScreenshotFileManager;
import com.samsung.android.app.smartcapture.baseutil.scrollcapture.util.SamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.app.smartcapture.screenshot.MainUiViewForStandAlone;
import com.samsung.android.app.smartcapture.screenshot.toolbar.controller.ScreenshotToolbarContainerController;
import com.samsung.android.app.smartcapture.solution.model.TextEntity;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.entropic.ENTITY_TYPE;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.entropic.EntropicEntityExtractor;
import com.samsung.android.lib.episode.EpisodeConstant;
import com.samsung.android.motionphoto.utils.p066ex.HeicXMPComposer;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.p064ia.support.IntelligentAnalyticsHelper;
import com.samsung.android.sdk.scs.p071ai.translation.NeuralTranslationResult;
import com.samsung.android.sdk.scs.p071ai.visual.MultiModalParam;
import com.samsung.android.sesl.visualeffect.lighteffects.guidinglight.GuidingLightRenderEffect;
import com.samsung.android.sesl.visualeffect.lighteffects.processinglight.ProcessingLightRenderEffect;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.RadialGradRenderEffect;
import com.samsung.android.sesl.visualeffect.lighteffects.transitionlight.TransitionLightConfig;
import com.samsung.android.sesl.visualeffect.lighteffects.transitionlight.TransitionLightRenderEffect;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.regex.Pattern;
import mn.C7288c;
import p008a7.RunnableC0127e;
import p014aj.C0263a;
import p324nn.AbstractC7563a;
import p324nn.C7569g;
import p334o2.C7783n;
import p464u.MenuC9947k;
import tm.C9809a;

/* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.objectcapture.ui.e */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2157e implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9913a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f9914b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f9915c;

    public /* synthetic */ C2157e(int i11, Object obj, Object obj2) {
        this.f9913a = i11;
        this.f9914b = obj;
        this.f9915c = obj2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ENTITY_TYPE entity_type;
        int i11 = this.f9913a;
        byte b9 = 3;
        int i12 = 17;
        int i13 = 14;
        int i14 = 16;
        int i15 = 1;
        Object obj2 = this.f9915c;
        Object obj3 = this.f9914b;
        switch (i11) {
            case 0:
                ObjectCaptureToolbar.doShow$lambda$2((ArrayList) obj3, (MenuC9947k) obj2, (ToolbarMenuItem) obj);
                break;
            case 1:
                IntelligentAnalyticsHelper.lambda$checkSignatures$3((MessageDigest) obj2, (ArrayList) obj3, (Signature) obj);
                break;
            case 2:
                MultiModalParam.PromptParamBuilder.lambda$param$0((Bundle) obj3, (Map) obj2, (String) obj);
                break;
            case 3:
                GuidingLightRenderEffect.setLightColor$lambda$21((GuidingLightRenderEffect) obj3, (Color) obj2, (RuntimeShader) obj);
                break;
            case 4:
                GuidingLightRenderEffect.setBorderWidth$lambda$11((GuidingLightRenderEffect) obj3, (Point) obj2, (RuntimeShader) obj);
                break;
            case 5:
                ProcessingLightRenderEffect.setLightPosition$lambda$11((ProcessingLightRenderEffect) obj3, (PointF) obj2, (RuntimeShader) obj);
                break;
            case 6:
                RadialGradRenderEffect.setLightMap$lambda$4((RadialGradRenderEffect) obj3, (Bitmap) obj2, (RuntimeShader) obj);
                break;
            case 7:
                TransitionLightRenderEffect.setScaleType$lambda$19((TransitionLightRenderEffect) obj3, (TransitionLightConfig.ScaleType) obj2, (RuntimeShader) obj);
                break;
            case 8:
                TransitionLightRenderEffect.setTransPosition$lambda$15((TransitionLightRenderEffect) obj3, (PointF) obj2, (RuntimeShader) obj);
                break;
            case 9:
                TransitionLightRenderEffect.setRevealMode$lambda$4((TransitionLightRenderEffect) obj3, (TransitionLightConfig.RevealMode) obj2, (RuntimeShader) obj);
                break;
            case 10:
                EnumMap enumMap = (EnumMap) obj3;
                String str = (String) obj2;
                String str2 = (String) obj;
                Pattern pattern = EntropicEntityExtractor.f17444a;
                str2.getClass();
                switch (str2.hashCode()) {
                    case -1797112907:
                        b9 = !str2.equals("location_city") ? (byte) -1 : (byte) 0;
                        break;
                    case -1704298038:
                        b9 = !str2.equals("jewelry") ? (byte) -1 : (byte) 1;
                        break;
                    case -1414603145:
                        b9 = !str2.equals("germany_city") ? (byte) -1 : (byte) 2;
                        break;
                    case -1203183216:
                        if (!str2.equals("location_positives")) {
                            b9 = -1;
                        }
                        break;
                    case -1202953703:
                        b9 = !str2.equals("membership_brand_names_de") ? (byte) -1 : (byte) 4;
                        break;
                    case -1202953663:
                        b9 = !str2.equals("membership_brand_names_en") ? (byte) -1 : (byte) 5;
                        break;
                    case -1202953658:
                        b9 = !str2.equals("membership_brand_names_es") ? (byte) -1 : (byte) 6;
                        break;
                    case -1202953628:
                        b9 = !str2.equals("membership_brand_names_fr") ? (byte) -1 : (byte) 7;
                        break;
                    case -1202953533:
                        b9 = !str2.equals("membership_brand_names_it") ? (byte) -1 : (byte) 8;
                        break;
                    case -1202953521:
                        b9 = !str2.equals("membership_brand_names_ja") ? (byte) -1 : (byte) 9;
                        break;
                    case -1202953476:
                        b9 = !str2.equals("membership_brand_names_ko") ? (byte) -1 : (byte) 10;
                        break;
                    case -1202953316:
                        b9 = !str2.equals("membership_brand_names_pt") ? (byte) -1 : (byte) 11;
                        break;
                    case -1150709289:
                        b9 = !str2.equals("coupon_product_names_ja") ? (byte) -1 : (byte) 12;
                        break;
                    case -1150709244:
                        b9 = !str2.equals("coupon_product_names_ko") ? (byte) -1 : (byte) 13;
                        break;
                    case -1040480613:
                        b9 = !str2.equals("hygiene_essentials") ? (byte) -1 : (byte) 14;
                        break;
                    case -1017666768:
                        b9 = !str2.equals("accessories") ? (byte) -1 : (byte) 15;
                        break;
                    case -991666997:
                        b9 = !str2.equals("airport") ? (byte) -1 : (byte) 16;
                        break;
                    case -982769079:
                        b9 = !str2.equals("poi_au") ? (byte) -1 : (byte) 17;
                        break;
                    case -982769037:
                        b9 = !str2.equals("poi_ca") ? (byte) -1 : (byte) 18;
                        break;
                    case -982769002:
                        b9 = !str2.equals("poi_de") ? (byte) -1 : (byte) 19;
                        break;
                    case -982768957:
                        b9 = !str2.equals("poi_es") ? (byte) -1 : (byte) 20;
                        break;
                    case -982768927:
                        b9 = !str2.equals("poi_fr") ? (byte) -1 : (byte) 21;
                        break;
                    case -982768838:
                        b9 = !str2.equals("poi_in") ? (byte) -1 : (byte) 22;
                        break;
                    case -982768832:
                        b9 = !str2.equals("poi_it") ? (byte) -1 : (byte) 23;
                        break;
                    case -982768671:
                        b9 = !str2.equals("poi_nz") ? (byte) -1 : (byte) 24;
                        break;
                    case -982768623:
                        b9 = !str2.equals("poi_pl") ? (byte) -1 : (byte) 25;
                        break;
                    case -982768615:
                        b9 = !str2.equals("poi_pt") ? (byte) -1 : (byte) 26;
                        break;
                    case -982768535:
                        b9 = !str2.equals("poi_sg") ? (byte) -1 : (byte) 27;
                        break;
                    case -982768461:
                        b9 = !str2.equals("poi_us") ? (byte) -1 : (byte) 28;
                        break;
                    case -850781940:
                        b9 = !str2.equals("location_country") ? (byte) -1 : (byte) 29;
                        break;
                    case -791299535:
                        b9 = !str2.equals("location_state_and_popular_city") ? (byte) -1 : (byte) 30;
                        break;
                    case -580429838:
                        b9 = !str2.equals("furniture") ? (byte) -1 : (byte) 31;
                        break;
                    case -495425657:
                        b9 = !str2.equals("italy_city") ? (byte) -1 : (byte) 32;
                        break;
                    case -443086572:
                        b9 = !str2.equals("location_county") ? (byte) -1 : (byte) 33;
                        break;
                    case -348683120:
                        b9 = !str2.equals("brand_names") ? (byte) -1 : (byte) 34;
                        break;
                    case -299560451:
                        b9 = !str2.equals("train_station") ? (byte) -1 : (byte) 35;
                        break;
                    case -210978464:
                        b9 = !str2.equals("medical_equipment") ? (byte) -1 : (byte) 36;
                        break;
                    case -118228959:
                        b9 = !str2.equals("kitchenware") ? (byte) -1 : (byte) 37;
                        break;
                    case -42833975:
                        b9 = !str2.equals("coupon_brand_names_de") ? (byte) -1 : (byte) 38;
                        break;
                    case -42833935:
                        b9 = !str2.equals("coupon_brand_names_en") ? (byte) -1 : (byte) 39;
                        break;
                    case -42833930:
                        b9 = !str2.equals("coupon_brand_names_es") ? (byte) -1 : (byte) 40;
                        break;
                    case -42833900:
                        b9 = !str2.equals("coupon_brand_names_fr") ? (byte) -1 : (byte) 41;
                        break;
                    case -42833805:
                        b9 = !str2.equals("coupon_brand_names_it") ? (byte) -1 : (byte) 42;
                        break;
                    case -42833588:
                        b9 = !str2.equals("coupon_brand_names_pt") ? (byte) -1 : (byte) 43;
                        break;
                    case 3029737:
                        b9 = !str2.equals("book") ? (byte) -1 : (byte) 44;
                        break;
                    case 3224965:
                        b9 = !str2.equals("iata") ? (byte) -1 : (byte) 45;
                        break;
                    case 3226312:
                        b9 = !str2.equals("icao") ? (byte) -1 : (byte) 46;
                        break;
                    case 9801598:
                        b9 = !str2.equals("sportswear") ? (byte) -1 : (byte) 47;
                        break;
                    case 105470668:
                        b9 = !str2.equals("portugal_city") ? (byte) -1 : (byte) 48;
                        break;
                    case 183531275:
                        b9 = !str2.equals("product_names_ko") ? (byte) -1 : (byte) 49;
                        break;
                    case 323920655:
                        b9 = !str2.equals("france_city") ? (byte) -1 : (byte) 50;
                        break;
                    case 507362759:
                        b9 = !str2.equals("beauty_products") ? (byte) -1 : (byte) 51;
                        break;
                    case 757901887:
                        b9 = !str2.equals("place_types_de") ? (byte) -1 : (byte) 52;
                        break;
                    case 757901927:
                        b9 = !str2.equals("place_types_en") ? (byte) -1 : (byte) 53;
                        break;
                    case 757901932:
                        b9 = !str2.equals("place_types_es") ? (byte) -1 : (byte) 54;
                        break;
                    case 757901962:
                        b9 = !str2.equals("place_types_fr") ? (byte) -1 : (byte) 55;
                        break;
                    case 757902057:
                        b9 = !str2.equals("place_types_it") ? (byte) -1 : (byte) 56;
                        break;
                    case 757902266:
                        b9 = !str2.equals("place_types_pl") ? (byte) -1 : (byte) 57;
                        break;
                    case 757902274:
                        b9 = !str2.equals("place_types_pt") ? (byte) -1 : (byte) 58;
                        break;
                    case 808806442:
                        b9 = !str2.equals("location_city_provinces_ko") ? (byte) -1 : (byte) 59;
                        break;
                    case 964001143:
                        b9 = !str2.equals("electronics") ? (byte) -1 : (byte) 60;
                        break;
                    case 974375739:
                        b9 = !str2.equals("hair_caring_product") ? (byte) -1 : (byte) 61;
                        break;
                    case 1093847944:
                        b9 = !str2.equals("clothing") ? (byte) -1 : (byte) 62;
                        break;
                    case 1380866040:
                        b9 = !str2.equals("product_names") ? (byte) -1 : (byte) 63;
                        break;
                    case 1452363083:
                        b9 = !str2.equals("food_and_beverages") ? (byte) -1 : (byte) 64;
                        break;
                    case 1678933024:
                        b9 = !str2.equals("poland_city") ? (byte) -1 : (byte) 65;
                        break;
                    case 1765959283:
                        b9 = !str2.equals("location_positives_ko") ? (byte) -1 : (byte) 66;
                        break;
                    case 1791825441:
                        b9 = !str2.equals("spain_city") ? (byte) -1 : (byte) 67;
                        break;
                    case 1817165615:
                        b9 = !str2.equals("train_codes") ? (byte) -1 : (byte) 68;
                        break;
                    case 1907155782:
                        b9 = !str2.equals("brand_names_ja") ? (byte) -1 : (byte) 69;
                        break;
                    case 1907155827:
                        b9 = !str2.equals("brand_names_ko") ? (byte) -1 : (byte) 70;
                        break;
                    case 1970599993:
                        b9 = !str2.equals("shopping_brand_names") ? (byte) -1 : (byte) 71;
                        break;
                    default:
                        b9 = -1;
                        break;
                }
                switch (b9) {
                    case 0:
                        entity_type = ENTITY_TYPE.LOCATION_CITY;
                        break;
                    case 1:
                        entity_type = ENTITY_TYPE.JEWELARY;
                        break;
                    case 2:
                        entity_type = ENTITY_TYPE.GERMANY_CITY;
                        break;
                    case 3:
                        entity_type = ENTITY_TYPE.LOCATION_POSITIVES;
                        break;
                    case 4:
                        entity_type = ENTITY_TYPE.MEMBERSHIP_BRAND_NAMES_DE;
                        break;
                    case 5:
                        entity_type = ENTITY_TYPE.MEMBERSHIP_BRAND_NAMES_EN;
                        break;
                    case 6:
                        entity_type = ENTITY_TYPE.MEMBERSHIP_BRAND_NAMES_ES;
                        break;
                    case 7:
                        entity_type = ENTITY_TYPE.MEMBERSHIP_BRAND_NAMES_FR;
                        break;
                    case 8:
                        entity_type = ENTITY_TYPE.MEMBERSHIP_BRAND_NAMES_IT;
                        break;
                    case 9:
                        entity_type = ENTITY_TYPE.MEMBERSHIP_BRAND_NAMES_JA;
                        break;
                    case 10:
                        entity_type = ENTITY_TYPE.MEMBERSHIP_BRAND_NAMES_KO;
                        break;
                    case 11:
                        entity_type = ENTITY_TYPE.MEMBERSHIP_BRAND_NAMES_PT;
                        break;
                    case 12:
                        entity_type = ENTITY_TYPE.COUPON_PRODUCT_NAMES_JA;
                        break;
                    case 13:
                        entity_type = ENTITY_TYPE.COUPON_PRODUCT_NAMES_KO;
                        break;
                    case 14:
                        entity_type = ENTITY_TYPE.HYGIENE_ESSENTIALS;
                        break;
                    case 15:
                        entity_type = ENTITY_TYPE.ACCESSORIES;
                        break;
                    case 16:
                        entity_type = ENTITY_TYPE.AIRPORT;
                        break;
                    case 17:
                        entity_type = ENTITY_TYPE.POI_AU;
                        break;
                    case 18:
                        entity_type = ENTITY_TYPE.POI_CA;
                        break;
                    case 19:
                        entity_type = ENTITY_TYPE.POI_DE;
                        break;
                    case 20:
                        entity_type = ENTITY_TYPE.POI_ES;
                        break;
                    case 21:
                        entity_type = ENTITY_TYPE.POI_FR;
                        break;
                    case 22:
                        entity_type = ENTITY_TYPE.POI_IN;
                        break;
                    case 23:
                        entity_type = ENTITY_TYPE.POI_IT;
                        break;
                    case 24:
                        entity_type = ENTITY_TYPE.POI_NZ;
                        break;
                    case 25:
                        entity_type = ENTITY_TYPE.POI_PL;
                        break;
                    case 26:
                        entity_type = ENTITY_TYPE.POI_PT;
                        break;
                    case 27:
                        entity_type = ENTITY_TYPE.POI_SG;
                        break;
                    case 28:
                        entity_type = ENTITY_TYPE.POI_US;
                        break;
                    case 29:
                        entity_type = ENTITY_TYPE.LOCATION_COUNTRY;
                        break;
                    case 30:
                        entity_type = ENTITY_TYPE.LOCATION_STATE_AND_POPULAR_CITY;
                        break;
                    case 31:
                        entity_type = ENTITY_TYPE.FURNITURE;
                        break;
                    case 32:
                        entity_type = ENTITY_TYPE.ITALY_CITY;
                        break;
                    case 33:
                        entity_type = ENTITY_TYPE.LOCATION_COUNTY_ADDRESS;
                        break;
                    case 34:
                        entity_type = ENTITY_TYPE.BRAND_NAMES;
                        break;
                    case 35:
                        entity_type = ENTITY_TYPE.TRAIN_STATION;
                        break;
                    case EpisodeConstant.B_VERSION_CODE /* 36 */:
                        entity_type = ENTITY_TYPE.MEDICAL_EQUIPMENT;
                        break;
                    case 37:
                        entity_type = ENTITY_TYPE.KITCHENWARE;
                        break;
                    case 38:
                        entity_type = ENTITY_TYPE.COUPON_BRAND_NAMES_DE;
                        break;
                    case 39:
                        entity_type = ENTITY_TYPE.COUPON_BRAND_NAMES_EN;
                        break;
                    case MOCRLang.KOREAN /* 40 */:
                        entity_type = ENTITY_TYPE.COUPON_BRAND_NAMES_ES;
                        break;
                    case Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER /* 41 */:
                        entity_type = ENTITY_TYPE.COUPON_BRAND_NAMES_FR;
                        break;
                    case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
                        entity_type = ENTITY_TYPE.COUPON_BRAND_NAMES_IT;
                        break;
                    case 43:
                        entity_type = ENTITY_TYPE.COUPON_BRAND_NAMES_PT;
                        break;
                    case 44:
                        entity_type = ENTITY_TYPE.BOOK;
                        break;
                    case 45:
                        entity_type = ENTITY_TYPE.IATA;
                        break;
                    case 46:
                        entity_type = ENTITY_TYPE.ICAO;
                        break;
                    case 47:
                        entity_type = ENTITY_TYPE.SPORTSWEAR;
                        break;
                    case 48:
                        entity_type = ENTITY_TYPE.PORTUGAL_CITY;
                        break;
                    case 49:
                        entity_type = ENTITY_TYPE.PRODUCT_NAMES_KO;
                        break;
                    case MOCRLang.CYRILLIC /* 50 */:
                        entity_type = ENTITY_TYPE.FRANCE_CITY;
                        break;
                    case 51:
                        entity_type = ENTITY_TYPE.BEAUTY_PRODUCTS;
                        break;
                    case 52:
                        entity_type = ENTITY_TYPE.PLACE_TYPES_DE;
                        break;
                    case MOCRLang.RUSSIAN /* 53 */:
                        entity_type = ENTITY_TYPE.PLACE_TYPES_EN;
                        break;
                    case MOCRLang.SERBIAN /* 54 */:
                        entity_type = ENTITY_TYPE.PLACE_TYPES_ES;
                        break;
                    case MOCRLang.UKRAINIAN /* 55 */:
                        entity_type = ENTITY_TYPE.PLACE_TYPES_FR;
                        break;
                    case 56:
                        entity_type = ENTITY_TYPE.PLACE_TYPES_IT;
                        break;
                    case 57:
                        entity_type = ENTITY_TYPE.PLACE_TYPES_PL;
                        break;
                    case 58:
                        entity_type = ENTITY_TYPE.PLACE_TYPES_PT;
                        break;
                    case 59:
                        entity_type = ENTITY_TYPE.LOCATION_CITY_PROVINCES_KO;
                        break;
                    case 60:
                        entity_type = ENTITY_TYPE.ELECTRONICS;
                        break;
                    case Configuration.ScreenAiEngineConfiguration.ENABLEOBJECTDETECTION_FIELD_NUMBER /* 61 */:
                        entity_type = ENTITY_TYPE.HAIR_CARING_PRODUCT;
                        break;
                    case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULE_FIELD_NUMBER /* 62 */:
                        entity_type = ENTITY_TYPE.CLOTHING;
                        break;
                    case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULEDISPLAYVIVINOINSTALLPOPUP_FIELD_NUMBER /* 63 */:
                        entity_type = ENTITY_TYPE.PRODUCT_NAMES;
                        break;
                    case 64:
                        entity_type = ENTITY_TYPE.FOOD_AND_BEVERAGES;
                        break;
                    case 65:
                        entity_type = ENTITY_TYPE.POLAND_CITY;
                        break;
                    case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDETECTION_FIELD_NUMBER /* 66 */:
                        entity_type = ENTITY_TYPE.LOCATION_POSITIVES_KO;
                        break;
                    case HeicXMPComposer.HEIC_SEF_XMP_PADDING /* 67 */:
                        entity_type = ENTITY_TYPE.SPAIN_CITY;
                        break;
                    case 68:
                        entity_type = ENTITY_TYPE.TRAIN_CODES;
                        break;
                    case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDEWARP_FIELD_NUMBER /* 69 */:
                        entity_type = ENTITY_TYPE.BRAND_NAMES_JA;
                        break;
                    case MOCRLang.JAPANESE /* 70 */:
                        entity_type = ENTITY_TYPE.BRAND_NAMES_KO;
                        break;
                    case 71:
                        entity_type = ENTITY_TYPE.SHOPPING_BRAND_NAMES;
                        break;
                    default:
                        entity_type = null;
                        break;
                }
                if (!enumMap.containsKey(entity_type)) {
                    enumMap.put(entity_type, new ArrayList());
                }
                List list = (List) enumMap.get(entity_type);
                Objects.requireNonNull(list);
                list.add(str);
                break;
            case 11:
                TextTranslator.translateText$lambda$4((StringBuilder) obj3, (CountDownLatch) obj2, (NeuralTranslationResult) obj);
                break;
            case 12:
                C7288c c7288c = (C7288c) obj3;
                c7288c.getClass();
                ((BiConsumer) ((Map.Entry) obj).getValue()).accept(c7288c, obj2);
                break;
            case 13:
                ((C9809a) obj3).f40245b = (C7569g) ((Function) ((Map.Entry) obj).getValue()).apply((Throwable) obj2);
                break;
            case 14:
                Uri uri = (Uri) obj2;
                String str3 = (String) obj;
                Uri uri2 = MediaUtils.f13108a;
                ((Context) obj3).grantUriPermission(str3, uri, 3);
                Log.m6501a("MediaUtils", "Granted URI permission for: " + str3 + " sharing: " + uri);
                break;
            case 15:
                MainUiViewForStandAlone mainUiViewForStandAlone = (MainUiViewForStandAlone) obj3;
                Uri uri3 = (Uri) obj2;
                List list2 = (List) obj;
                int i16 = MainUiViewForStandAlone.f14724b3;
                if (!list2.isEmpty()) {
                    HashMap map = DeviceUtils.f12964a;
                    if (Rune.f13046b && !mainUiViewForStandAlone.f14734Q2.f15113f) {
                        if (!mainUiViewForStandAlone.m7305H() || !Rune.f13053d0) {
                            Executors.newFixedThreadPool(4).execute(new RunnableC0127e(mainUiViewForStandAlone, list2, uri3, i12));
                        }
                        break;
                    }
                }
                break;
            case 16:
                MainUiViewForStandAlone mainUiViewForStandAlone2 = (MainUiViewForStandAlone) obj3;
                GlobalScreenshotFileManager.ScreenshotFileState screenshotFileState = (GlobalScreenshotFileManager.ScreenshotFileState) obj2;
                List list3 = (List) obj;
                int i17 = MainUiViewForStandAlone.f14724b3;
                if (!list3.isEmpty()) {
                    if (!mainUiViewForStandAlone2.f14738U2) {
                        ScreenshotToolbarContainerController screenshotToolbarContainerController = mainUiViewForStandAlone2.f14732O2;
                        screenshotToolbarContainerController.f15258v.findViewById(R.id.vision_text_button).setOnClickListener(new ViewOnClickListenerC1132b(i13, screenshotToolbarContainerController, new RunnableC0127e(mainUiViewForStandAlone2, list3, screenshotFileState, i14)));
                    } else {
                        mainUiViewForStandAlone2.f14738U2 = false;
                        HashMap map2 = SamsungAnalyticsUtils.f13370a;
                        SmartCaptureSamsungAnalyticsUtils.m6195a("340", "3410");
                        mainUiViewForStandAlone2.f14734Q2.m7439b(((TextEntity) list3.get(0)).f16755b, new C0263a(mainUiViewForStandAlone2, list3, screenshotFileState, i15));
                    }
                }
                break;
            default:
                C7783n c7783n = (C7783n) obj2;
                String str4 = (String) obj;
                Object obj4 = ((Bundle) obj3).get(str4);
                if ((obj4 instanceof String) && "NetworkPermissionFactory".equals(obj4)) {
                    try {
                        c7783n.f32546a = (Supplier) Class.forName(str4).newInstance();
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                        AbstractC7563a.m16099a(th2);
                    }
                    break;
                }
                break;
        }
    }

    public /* synthetic */ C2157e(MessageDigest messageDigest, ArrayList arrayList) {
        this.f9913a = 1;
        this.f9915c = messageDigest;
        this.f9914b = arrayList;
    }
}
