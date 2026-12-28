package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.entropic;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class Category {

    /* JADX INFO: renamed from: a */
    public static final HashMap f17442a = new HashMap();

    /* JADX INFO: renamed from: b */
    public static final String[] f17443b = {"place_types_de", "place_types_en", "place_types_es", "place_types_pl", "place_types_it", "place_types_fr", "place_types_pt", "poi_pl", "poi_de", "poi_fr", "poi_it", "poi_es", "poi_pt", "place_types", "poi_au", "poi_ca", "poi_in", "poi_nz", "poi_sg", "poi_us", "coupon_brand_names_pt", "coupon_brand_names_fr", "coupon_brand_names_es", "coupon_brand_names_de", "coupon_brand_names_en", "hygiene_essentials", "shopping_brand_names", "location_country", "location_city_provinces_ko", "location_state_and_popular_city", "location_city", "location_positives", "location_positives_ko", "iata", "icao", "airport", "brand_names", "brand_names_ko", "brand_names_ja", "product_names", "product_names_ko", "coupon_product_names_ko", "coupon_product_names_ja", "train_codes", "train_station", "book", "clothing", "electronics", "food_and_beverages", "furniture", "hair_caring_product", "jewelry", "kitchenware", "medical_equipment", "sportswear", "beauty_products", "accessories", "location_county", "membership_brand_names_fr", "membership_brand_names_pt", "membership_brand_names_de", "membership_brand_names_en", "membership_brand_names_it", "membership_brand_names_ko", "membership_brand_names_ja", "membership_brand_names_es", "france_city", "germany_city", "italy_city", "poland_city", "portugal_city", "spain_city"};

    static {
        int i11 = 0;
        while (true) {
            String[] strArr = f17443b;
            if (i11 >= strArr.length) {
                return;
            }
            f17442a.put(strArr[i11], Integer.valueOf(i11));
            i11++;
        }
    }
}
