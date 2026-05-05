package com.example.a2410511096_uts;

import android.os.Parcel;
import android.os.Parcelable;

public class OfferItem implements Parcelable {

    private String sellerName;
    private double offerPrice;
    private String condition;
    private String phoneNumber;

    public OfferItem(String sellerName, double offerPrice, String condition, String phoneNumber) {
        this.sellerName = sellerName;
        this.offerPrice = offerPrice;
        this.condition = condition;
        this.phoneNumber = phoneNumber;
    }

    protected OfferItem(Parcel in) {
        sellerName = in.readString();
        offerPrice = in.readDouble();
        condition = in.readString();
        phoneNumber = in.readString();
    }

    public static final Creator<OfferItem> CREATOR = new Creator<OfferItem>() {
        @Override
        public OfferItem createFromParcel(Parcel in) {
            return new OfferItem(in);
        }

        @Override
        public OfferItem[] newArray(int size) {
            return new OfferItem[size];
        }
    };

    public String getSellerName() {
        return sellerName;
    }

    public double getOfferPrice() {
        return offerPrice;
    }

    public String getCondition() {
        return condition;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(sellerName);
        parcel.writeDouble(offerPrice);
        parcel.writeString(condition);
        parcel.writeString(phoneNumber);
    }
}