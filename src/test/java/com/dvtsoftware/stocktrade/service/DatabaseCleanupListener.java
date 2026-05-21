package com.dvtsoftware.stocktrade.service;

import com.dvtsoftware.stocktrade.repository.TradeRepository;
import org.springframework.test.context.TestContext;
import org.springframework.test.context.support.AbstractTestExecutionListener;

public class DatabaseCleanupListener extends AbstractTestExecutionListener {

    @Override
    public void beforeTestClass(TestContext testContext) {
        if (testContext.getTestClass().getSimpleName().equals("StocksControllerTest")) {
            return;
        }
        TradeRepository repository = testContext.getApplicationContext().getBean(TradeRepository.class);
        repository.deleteAll();
    }
}
