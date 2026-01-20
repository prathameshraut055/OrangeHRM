package com.crm.fileutility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadFromExcel {

	public static String single(String path, String sheet, int row, int coloum) throws EncryptedDocumentException, IOException {
		
		FileInputStream fls = new FileInputStream(path);
		Workbook wb = WorkbookFactory.create(fls);
		Sheet sh = wb.getSheet(sheet);
		return sh.getRow(row).getCell(coloum).toString(); 
		
	}
}
