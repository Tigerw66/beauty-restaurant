package com.beauty.service.impl;

import com.beauty.dto.GoodsSalesDTO;
import com.beauty.entity.Orders;
import com.beauty.mapper.OrderMapper;
import com.beauty.service.ReportService;
import com.beauty.service.WorkSpaceService;
import com.beauty.vo.*;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Slf4j
public class ReportServiceImple implements ReportService {

    @Autowired
    private OrderMapper orderService;
    @Autowired
    private OrderMapper orderMapper;
    @Autowired
    private WorkSpaceService workspaceService;

    /**
     * 营业额统计
     *
     * @param begin
     * @param end
     * @return
     */
    @Override
    public TurnoverReportVO getTurnoverStatistics(LocalDate begin, LocalDate end) {
        //1.获得日期数组
        List<LocalDate> dateList = new ArrayList<>();
        dateList.add(begin);
        while (!begin.equals(end)) {
            begin = begin.plusDays(1);
            dateList.add(begin);
        }

        //2.获得营业额数组
        List<Double> turnoverList = new ArrayList<>();
        for (LocalDate date : dateList) {
            //查询每天的具体时间范围
            LocalDateTime beginTime = LocalDateTime.of(date, LocalTime.MIN);
            LocalDateTime endTime = LocalDateTime.of(date, LocalTime.MAX);

            //创建查询参数组
            Map<String, Object> map = new HashMap<>();
            map.put("status", Orders.COMPLETED);
            map.put("begin", beginTime);
            map.put("end", endTime);
            //查询
            Double turnover = orderService.sumByMap(map);
            turnover = turnover == null ? 0.0 : turnover;
            turnoverList.add(turnover);
        }
        return TurnoverReportVO.builder()
                .dateList(StringUtils.join(dateList, ","))
                .turnoverList(StringUtils.join(turnoverList, ","))
                .build();

    }

    /**
     * 用户统计
     *
     * @param begin
     * @param end
     * @return
     */

    @Override
    public UserReportVO getUserStatistics(LocalDate begin, LocalDate end) {
        //1.获得日期数组
        List<LocalDate> dateList = new ArrayList<>();
        dateList.add(begin);
        while (!begin.equals(end)) {
            begin = begin.plusDays(1);
            dateList.add(begin);
        }
        //2.获得用户数组
        List<Integer> newUserList = new ArrayList<>();
        List<Integer> totalUserList = new ArrayList<>();
        for (LocalDate date : dateList) {
            LocalDateTime beginTime = LocalDateTime.of(date, LocalTime.MIN);
            LocalDateTime endTime = LocalDateTime.of(date, LocalTime.MAX);
            //创建查询参数组
            Map<String, Object> map = new HashMap<>();
            //查询总用户数
            map.put("end", endTime);
            Integer newUser = orderMapper.countByMap(map);

            //查询新用户数
            map.put("begin", beginTime);
            Integer totalUser = orderMapper.countByMap(map);

            newUserList.add(newUser);
            totalUserList.add(totalUser);

        }
        return UserReportVO.builder()
                .dateList(StringUtils.join(dateList, ","))
                .newUserList(StringUtils.join(newUserList, ","))
                .totalUserList(StringUtils.join(totalUserList, ","))
                .build();
    }

    /**
     * 给定时间范围内的订单统计
     *
     * @param begin
     * @param end
     * @return
     */
    @Override
    public OrderReportVO getOrdersStatistics(LocalDate begin, LocalDate end) {
        //1.获得日期数组
        List<LocalDate> dateList = new ArrayList<>();
        dateList.add(begin);
        while (!begin.equals(end)) {
            begin = begin.plusDays(1);
            dateList.add(begin);
        }
        //2.获得订单数组
        List<Integer> orderCountList = new ArrayList<>();
        List<Integer> validOrderCountList = new ArrayList<>();
        for (LocalDate date : dateList) {
            LocalDateTime beginTime = LocalDateTime.of(date, LocalTime.MIN);
            LocalDateTime endTime = LocalDateTime.of(date, LocalTime.MAX);
            //查询订单总数
            Integer orderCount = getOrderCount(beginTime, endTime, null);
            //查询有效订单数
            Integer validOrderCount = getOrderCount(beginTime, endTime, Orders.COMPLETED);
            //添加到集合中
            orderCountList.add(orderCount);
            validOrderCountList.add(validOrderCount);
        }
        //3.订单总数
        Integer totalOrderCount = orderCountList.stream().reduce(Integer::sum).get();
        //4.有效订单数
        Integer validOrderCount = validOrderCountList.stream().reduce(Integer::sum).get();
        //5.订单完成率
        Double orderCompletionRate = 0.0;
        if (totalOrderCount != 0) {
            orderCompletionRate = validOrderCount.doubleValue() / totalOrderCount;
        }
        return OrderReportVO.builder()
                .dateList(StringUtils.join(dateList, ","))
                .orderCountList(StringUtils.join(orderCountList, ","))
                .validOrderCountList(StringUtils.join(validOrderCountList, ","))
                .totalOrderCount(totalOrderCount)
                .validOrderCount(validOrderCount)
                .orderCompletionRate(orderCompletionRate)
                .build();

    }
        /**
     * 指定时间段内销量排名TOP10
     *
     * @param begin
     * @param end
     * @return
     */
    @Override
    public SalesTop10ReportVO getSalesTop10Statistics(LocalDate begin, LocalDate end) {
        //1.查询时间格式转换
        LocalDateTime beginTime = LocalDateTime.of(begin, LocalTime.MIN);
        LocalDateTime endTime = LocalDateTime.of(end, LocalTime.MAX);

        //查询
        List<GoodsSalesDTO> goodsSalesDTOList  = orderMapper.getSalesTop10(beginTime, endTime);
        String nameList = StringUtils.join(goodsSalesDTOList.stream().map(GoodsSalesDTO::getName).collect(Collectors.toList()), ",");
        String numberList = StringUtils.join(goodsSalesDTOList.stream().map(GoodsSalesDTO::getNumber).collect(Collectors.toList()), ",");

        //String nameList = StringUtils.join(goodsSalesDTOList.stream().map(GoodsSalesDTO::getName).collect(Collectors.toList()),",");
        //String numberList = StringUtils.join(goodsSalesDTOList.stream().map(GoodsSalesDTO::getNumber).collect(Collectors.toList()),",");

        return SalesTop10ReportVO.builder()
                .nameList(nameList)
                .numberList(numberList)
                .build();
    }
    /**
     * 根据条件统计订单数量
     * @param begin
     * @param end
     * @param status
     * @return
     */

    private Integer getOrderCount(LocalDateTime begin, LocalDateTime end, Integer status) {
        Map<String, Object> map = new HashMap<>();
        map.put("begin", begin);
        map.put("end", end);
        map.put("status", status);
        return orderMapper.countByMap(map);

    }
    /**
     * 导出运营数据报表
     * @param response
     */
    @Override
    public void exportBusinessData(HttpServletResponse response) {
        LocalDate begin = LocalDate.now().minusDays(30);
        LocalDate end = LocalDate.now().minusDays(1);
        BusinessDataVO businessDataVO = workspaceService.getBusinessData(
                LocalDateTime.of(begin, LocalTime.MIN),
                LocalDateTime.of(end, LocalTime.MAX));
        
        InputStream in = this.getClass().getClassLoader().getResourceAsStream("templates/test-wang.xlsx");

        try {
            //设置响应头信息，解决乱码和不能自动下载问题
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            //response.setContentType("application/vnd.openxmlformats-officedocument.presentationml.presentation");
            response.setCharacterEncoding("utf-8");
            response.setHeader("Content-Disposition", "attachment; filename=test-wang.xlsx");

            //创建Excel
            XSSFWorkbook excel = new XSSFWorkbook(in);
            //获取sheet
            XSSFSheet sheet = excel.getSheet("Sheet1");
            //导入数据 --写入时间范围
            sheet.getRow(1).getCell(1).setCellValue(begin + "至" + end);
            //第4行写入数据
            sheet.getRow(3).getCell(2).setCellValue(businessDataVO.getTurnover() != null ? businessDataVO.getTurnover() : 0.0);
            sheet.getRow(3).getCell(4).setCellValue(businessDataVO.getOrderCompletionRate() != null ? businessDataVO.getOrderCompletionRate() : 0.0);
            sheet.getRow(3).getCell(6).setCellValue(businessDataVO.getNewUsers() != null ? businessDataVO.getNewUsers() : 0);
            //第5行写入数据
            sheet.getRow(4).getCell(2).setCellValue(businessDataVO.getValidOrderCount() != null ? businessDataVO.getValidOrderCount() : 0);
            sheet.getRow(4).getCell(4).setCellValue(businessDataVO.getUnitPrice() != null ? businessDataVO.getUnitPrice() : 0.0);

            //详表导入数据
            for (int i = 0; i < 30; i++) {
                LocalDate date = LocalDate.now().minusDays(i);
                BusinessDataVO businessData = workspaceService.getBusinessData(LocalDateTime.of(date, LocalTime.MIN), LocalDateTime.of(date, LocalTime.MAX));
                //获取行填写数据
                sheet.getRow(7 + i).getCell(1).setCellValue(date.toString());
                sheet.getRow(7 + i).getCell(2).setCellValue(businessData.getTurnover() != null ? businessData.getTurnover() : 0.0);
                sheet.getRow(7 + i).getCell(3).setCellValue(businessData.getValidOrderCount() != null ? businessData.getValidOrderCount() : 0);
                sheet.getRow(7 + i).getCell(4).setCellValue(businessData.getOrderCompletionRate() != null ? businessData.getOrderCompletionRate() : 0.0);
                sheet.getRow(7 + i).getCell(5).setCellValue(businessData.getUnitPrice() != null ? businessData.getUnitPrice() : 0.0);
                sheet.getRow(7 + i).getCell(6).setCellValue(businessData.getNewUsers() != null ? businessData.getNewUsers() : 0);
            }
            
            //通过输出流将Excel文件下载到客户端浏览器
            ServletOutputStream out = response.getOutputStream();
            excel.write(out);
            
            // 确保所有数据都被写出
            out.flush();
            out.close();
            excel.close();
            in.close();
        } catch (Exception e) {
            log.error("导出Excel报表失败: {}", e.getMessage());
            throw new RuntimeException("导出Excel报表失败", e);
        }
    }
}