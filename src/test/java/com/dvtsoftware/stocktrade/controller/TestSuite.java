package com.dvtsoftware.stocktrade.controller;

import com.dvtsoftware.stocktrade.service.TradeServiceTest;
import org.junit.runner.RunWith;
import org.junit.runners.Suite;

@RunWith(Suite.class)
@Suite.SuiteClasses({
        TradeServiceTest.class,
        TradesControllerTest.class,
        StocksControllerTest.class,
        ResourcesControllerTest.class,
        NoResourcesStocksControllerTest.class,
        NoResourcesTradesControllerTest.class
})
public class TestSuite {
}
