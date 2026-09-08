package com.core2web.controller;

import com.core2web.dao.DealerBankDetailsDao;
import com.core2web.model.DealerBankDetails;

public class DealerBankDetailsController {

    private final DealerBankDetailsDao bankDetailsDao =
            new DealerBankDetailsDao();

    public boolean saveBankDetails(
            String dealerId,
            DealerBankDetails details) {

        return bankDetailsDao.saveBankDetails(
                dealerId,
                details
        );
    }

    public DealerBankDetails getBankDetails(
            String dealerId) {

        return bankDetailsDao.getBankDetails(
                dealerId
        );
    }
}