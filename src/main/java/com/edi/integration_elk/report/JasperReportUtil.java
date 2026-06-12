package com.edi.integration_elk.report;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ResourceUtils;

import net.sf.jasperreports.engine.*;

import java.util.HashMap;
import java.sql.Connection;

import javax.sql.DataSource;
import java.sql.Connection;
import java.util.HashMap;

public class JasperReportUtil {

    private final Logger log = LoggerFactory.getLogger(JasperReportUtil.class);

    public byte[] generateReport(ReportNameEnum reportName, HashMap<String, Object> parameters, String fileType) throws Exception {
        String templatePath = "templates/reports/" + reportName.getReportName();
        String path = ResourceUtils.getFile("classpath:" + templatePath).getAbsolutePath();


        log.info("templatePath: {}", templatePath);
        log.info("path: {}", path);
        JasperReport jasperReport = JasperCompileManager.compileReport(path);

        Connection conn = DataSourceUtils.getConnection(dataSource);
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, conn);
        ReportTypeEnum reportType = ReportTypeEnum.getReportTypeByCode(fileType);

        DataSourceUtils.releaseConnection(conn, dataSource);

        return exportJasperReportBytes(jasperPrint, reportType);
    }


}
