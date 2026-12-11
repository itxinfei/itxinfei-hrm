package com.itxinfei.hrm;

import com.itxinfei.hrm.common.poi.ExcelImportUtil;
import com.itxinfei.hrm.domain.atte.vo.AtteUploadVo;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.List;

public class PoiTest {

    public static void main(String[] args) throws FileNotFoundException {
        ExcelImportUtil<AtteUploadVo> util = new ExcelImportUtil<>(AtteUploadVo.class);
        FileInputStream stream = new FileInputStream(new File("E:\\demo.xlsx"));
        List<AtteUploadVo> list = util.readExcel(stream, 1, 0);
        for (AtteUploadVo atteUploadVo : list) {
            System.out.println(atteUploadVo);
        }
    }
}
