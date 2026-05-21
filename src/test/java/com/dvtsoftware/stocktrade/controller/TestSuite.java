package com.dvtsoftware.stocktrade.controller;

import com.dvtsoftware.stocktrade.service.TradeServiceTest;
import org.junit.runner.RunWith;
import org.junit.runners.Suite;

@RunWith(Suite.class)
@Suite.SuiteClasses({
        TradeServiceTest.class,
        NoResourcesStocksControllerTest.class,
        NoResourcesTradesControllerTest.class,
        ResourcesControllerTest.class,
        TradesControllerTest.class,
        StocksControllerTest.class
})
public class TestSuite {
}
