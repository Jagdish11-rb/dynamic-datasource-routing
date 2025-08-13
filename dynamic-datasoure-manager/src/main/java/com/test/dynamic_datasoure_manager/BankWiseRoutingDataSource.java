package com.test.dynamic_datasoure_manager;

import org.springframework.jdbc.datasource.lookup.AbstractRoutingDataSource;

public class BankWiseRoutingDataSource extends AbstractRoutingDataSource {
    @Override
    protected Object determineCurrentLookupKey() {
        return BankContext.getBankCode();
    }
}
