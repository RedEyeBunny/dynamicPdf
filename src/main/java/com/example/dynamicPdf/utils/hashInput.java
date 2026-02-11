package com.example.dynamicPdf.utils;

import com.example.dynamicPdf.dtos.itemsDto;
import com.example.dynamicPdf.dtos.invoiceDto;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class hashInput {
    public static String generateHash(invoiceDto input) {

        String combineList = "";
        String combineInput = "";
        if (input.getItems().size() == 1) {
            itemsDto itemList = input.getItems().get(0);
            combineList = itemList.getItem() + itemList.getQuantity() + itemList.getQuantity() + itemList.getAmount();
        } else {
            for (int i = 0; i < input.getItems().size(); i++) {
                itemsDto itemList = input.getItems().get(i);
                combineList = itemList.getItem() + itemList.getQuantity() + itemList.getQuantity() + itemList.getAmount();
            }


            String cleanInput = combineInput.replaceAll("[,\\s]", "");
            log.info("Clean Input: " + cleanInput);


        }
        combineInput = input.getSeller() + input.getSellerGstin() + input.getSellerAddress() + input.getBuyer()
                + input.getBuyerGstin() + input.getBuyerAddress() + combineList;

        return Integer.toHexString(combineInput.hashCode());
    }
}