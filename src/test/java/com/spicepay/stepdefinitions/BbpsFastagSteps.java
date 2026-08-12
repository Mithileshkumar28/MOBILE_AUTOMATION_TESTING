package com.spicepay.stepdefinitions;

import com.spicepay.pages.BbpsFastagPage;

public class BbpsFastagSteps {
    private final TestContext context;
    private final BbpsFastagPage bbpsFastagPage;

    public BbpsFastagSteps() {
        this.context = TestContext.getInstance();
        this.bbpsFastagPage = context.getBbpsFastagPage();

    }

    }
