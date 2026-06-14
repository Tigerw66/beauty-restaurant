package com.beauty.service;

import com.beauty.vo.OrderReportVO;
import com.beauty.vo.SalesTop10ReportVO;
import com.beauty.vo.TurnoverReportVO;
import com.beauty.vo.UserReportVO;
import jakarta.servlet.http.HttpServletResponse;

import java.time.LocalDate;

public interface ReportService {
    /**
     * 营业额统计
     *
     * @param begin
     * @param end
     * @return
     */
    TurnoverReportVO getTurnoverStatistics(LocalDate begin, LocalDate end);

    /**
     * 用户统计
     *
     * @param begin
     * @param end
     * @return
     */
    UserReportVO getUserStatistics(LocalDate begin, LocalDate end);

    /**
     * 给定时间范围内的订单统计
     *
     * @param begin
     * @param end
     * @return
     */
    OrderReportVO getOrdersStatistics(LocalDate begin, LocalDate end);

    /**
     * 指定时间段内销量排名TOP10
     *
     * @param begin
     * @param end
     * @return
     */

    SalesTop10ReportVO getSalesTop10Statistics(LocalDate begin, LocalDate end);

    /**
     * 导出运营数据报表
     * @param @param response
     *
     * @return
     */
    void exportBusinessData(HttpServletResponse response);
}
