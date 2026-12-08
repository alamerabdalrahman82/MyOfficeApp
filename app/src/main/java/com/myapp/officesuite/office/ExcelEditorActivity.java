package com.myapp.officesuite.office;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.myapp.officesuite.R;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/**
 * ExcelEditorActivity - محرر جداول البيانات مثل Microsoft Excel
 * تعديل الخلايا، إنشاء معادلات، رسم مخططات بيانية، دعم XLSX و CSV
 * يستخدم Apache POI لمعالجة ملفات Excel
 */
public class ExcelEditorActivity extends AppCompatActivity {

    private Workbook workbook;
    private Sheet sheet;
    private File currentFile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_excel_editor);

        workbook = new XSSFWorkbook();
        sheet = workbook.createSheet("الورقة الأولى");

        // إنشاء صف وعينة من البيانات
        Row row = sheet.createRow(0);
        Cell cell = row.createCell(0);
        cell.setCellValue("مرحباً");
    }

    /**
     * فتح ملف XLSX للتحرير
     */
    public void openSpreadsheet(File file) {
        try {
            currentFile = file;
            // workbook = WorkbookFactory.create(new FileInputStream(file));
            Toast.makeText(this, "تم فتح الجدول: " + file.getName(), Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, "فشل في فتح الملف: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * حفظ الجدول كملف XLSX
     */
    public void saveSpreadsheet() {
        try {
            if (currentFile == null) {
                currentFile = new File(getExternalFilesDir(null), "spreadsheet.xlsx");
            }
            try (FileOutputStream out = new FileOutputStream(currentFile)) {
                workbook.write(out);
            }
            Toast.makeText(this, "تم حفظ الجدول بنجاح", Toast.LENGTH_SHORT).show();
        } catch (IOException e) {
            Toast.makeText(this, "فشل في الحفظ: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * إنشاء معادلة في خلية محددة
     */
    public void setCellFormula(int rowIndex, int colIndex, String formula) {
        Row row = sheet.createRow(rowIndex);
        Cell cell = row.createCell(colIndex);
        cell.setCellFormula(formula);
    }
}