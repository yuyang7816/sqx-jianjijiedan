package com.sqx.modules.bidding.controller;

import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@Api(value = "报价记录", tags = {"报价记录"})
@RequestMapping(value = "/app/HelpBidding/")
public class AppHelpBiddingController {
}
