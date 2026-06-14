package com.beauty.controller.admin;

import com.beauty.result.Result;
import com.beauty.service.ReportService;
import com.beauty.vo.OrderReportVO;
import com.beauty.vo.SalesTop10ReportVO;
import com.beauty.vo.TurnoverReportVO;
import com.beauty.vo.UserReportVO;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.time.LocalDate;

@RestController
@Slf4j
@RequestMapping("admin/report")
public class ReportController {

    @Autowired
    private ReportService reportService;

    /**
     * 营业额统计
     * @param begin
     * @param end
     * @return
     */
    @GetMapping("/turnoverStatistics")
    public Result<TurnoverReportVO> turnoverStatistics(
            @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate begin,
            @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate end)
    {
        log.info("开始查询营业额报表:{},{}", begin, end);

        return Result.success(reportService.getTurnoverStatistics(begin, end));
    }

    /**
     * 用户统计
     * @param begin
     * @param end
     * @return
     */
    @GetMapping("/userStatistics")
    public Result<UserReportVO> userStatistics(
            @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate begin,
            @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate end)
    {
        log.info("开始查询用户报表:{},{}", begin, end);

        return Result.success(reportService.getUserStatistics(begin, end));
    }

    /**
     * 订单统计
     * @param begin
     * @param end
     * @return
     */
    @GetMapping("/ordersStatistics")
    public Result<OrderReportVO> ordersStatistics(
            @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate begin,
            @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate end)
    {
        log.info("开始查询订单报表:{},{}", begin, end);
        return Result.success(reportService.getOrdersStatistics(begin, end));


    }
    /**
     * 指定时间段内销量排名TOP10
     * @param begin
     * @param end
     * @return
     */
    @GetMapping("/salesTop10Statistics")
    public Result<SalesTop10ReportVO> salesTop10Statistics(
            @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate begin,
            @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate end)
    {
        log.info("开始查询销量排名:{},{}", begin, end);
        return Result.success(reportService.getSalesTop10Statistics(begin, end));
    }

    /**
     * 导出运营数据报表
     * @param response
     */
    @GetMapping("/export")
    public void export(HttpServletResponse response) throws IOException {
        try {
            reportService.exportBusinessData(response);
        } catch (Exception e) {
            log.error("导出运营数据报表失败: {}", e.getMessage());
            
            // 设置响应状态码为500，表示服务器内部错误
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            
            // 返回错误信息给前端
            response.setContentType("application/json;charset=utf-8");
            response.getWriter().write("{\"error\":\"导出报表失败: " + e.getMessage() + "\"}");
            response.getWriter().flush();
        }
    }
}