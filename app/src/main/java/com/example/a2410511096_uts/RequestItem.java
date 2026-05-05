package com.example.a2410511096_uts;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

public class RequestItem implements Parcelable {

    private String itemName;
    private String category;
    private double budget;
    private String description;
    private ArrayList<OfferItem> offerList;
    private int requestId;

    public RequestItem(String itemName, String category, double budget, String description) {
        this.itemName = itemName;
        this.category = category;
        this.budget = budget;
        this.description = description;
        this.offerList = new ArrayList<>();
        this.requestId = GlobalData.requestList.size() + 1;
    }

    protected RequestItem(Parcel in) {
        itemName = in.readString();
        category = in.readString();
        budget = in.readDouble();
        description = in.readString();
        offerList = in.createTypedArrayList(OfferItem.CREATOR);
        requestId = in.readInt();
    }

    public static final Creator<RequestItem> CREATOR = new Creator<RequestItem>() {
        @Override
        public RequestItem createFromParcel(Parcel in) {
            return new RequestItem(in);
        }

        @Override
        public RequestItem[] newArray(int size) {
            return new RequestItem[size];
        }
    };

    public String getItemName() {
        return itemName;
    }

    public double getBudget() {
        return budget;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(itemName);
        parcel.writeString(category);
        parcel.writeDouble(budget);
        parcel.writeString(description);
        parcel.writeTypedList(offerList);
        parcel.writeInt(requestId);
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public ArrayList<OfferItem> getOfferList() {
        return offerList;
    }

    public void addOffer(OfferItem offer) {
        offerList.add(offer);
    }

    public int getRequestId() {
        return requestId;
    }
}