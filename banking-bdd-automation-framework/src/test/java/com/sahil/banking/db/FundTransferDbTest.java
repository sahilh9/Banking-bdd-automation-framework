package com.sahil.banking.db;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class FundTransferDbTest {

    @BeforeClass
    public void setUp() {
        DatabaseHelper.initSchema();
    }

    @Test(description = "JDBC assertion verifies fund transfer database record")
    public void shouldVerifyTransferRecordInDatabase() throws Exception {
        int count = DatabaseHelper.countTransfersForAccount("ACC-1001");
        Assert.assertEquals(count, 1, "Expected one transfer record for source account");

        double amount = DatabaseHelper.getLatestTransferAmount("ACC-1001");
        Assert.assertEquals(amount, 250.00, 0.01, "Transfer amount mismatch in database");
    }
}
