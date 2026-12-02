package com.sqx.modules.evaluate.controller;


import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.evaluate.entity.SysEvaluate;
import com.sqx.modules.evaluate.service.SysEvaluateService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author wuchang
 * @since 2022-11-10
 */
@RestController
@Api(value = "评分", tags = {"用户端-评分"})
@RequestMapping("/admin/evaluate/")
public class AdminSysEvaluateController {
    @Autowired
    private SysEvaluateService evaluateService;

    @ApiOperation("获取用户评价列表")
    @GetMapping("getUserEvaluate")
    public Result getUserEvaluateList(Integer page, Integer limit, SysEvaluate evaluate) {
        return Result.success().put("data", evaluateService.getUserEvaluateList(page, limit, evaluate));
    }

    @ApiOperation("删除评论")
    @GetMapping("deleteEvaluate")
    public Result deleteEvaluate(Long evaluateId) {
        evaluateService.removeById(evaluateId);
        return Result.success();
    }

    @ApiOperation("审核评论")
    @GetMapping("examine")
    public Result examine(Long evaluateId, Integer status, String remarks) {
        return evaluateService.examine(evaluateId, status, remarks);
    }
}

