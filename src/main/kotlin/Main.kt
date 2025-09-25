import com.gh.mygreen.xlsmapper.XlsMapper
import com.gh.mygreen.xlsmapper.annotation.XlsColumn
import com.gh.mygreen.xlsmapper.annotation.XlsHorizontalRecords
import com.gh.mygreen.xlsmapper.annotation.XlsRecordOption
import com.gh.mygreen.xlsmapper.annotation.XlsSheet
import java.io.FileOutputStream
import java.io.InputStream

@XlsSheet(name = "Sheet1")
data class UserSheet(

//    @XlsHorizontalRecords(tableLabel = "ID") // 先頭列のラベルで表を検出
    @XlsHorizontalRecords(headerRow = 0, headerColumn = 0)
//    @XlsHorizontalRecords(headerAddress = "A1")
    @XlsRecordOption(overOperation = XlsRecordOption.OverOperation.Insert)
    var users: List<UserRecord>? = null
)

data class UserRecord(
    @XlsColumn(columnName = "ID")
    var id: Int = 0,

    @XlsColumn(columnName = "Class")
    var className: String? = null,

    @XlsColumn(columnName = "Name")
    var name: String? = null
)

object Main {
    val mapper = XlsMapper()

    @JvmStatic
    fun main(vararg args: String) {
        val users = read()
        append(users)
    }

    fun read(): List<UserRecord> {
        val inputStream = getSimpleXlsxInputStream("simple.xlsx")

        // 読み込み
        return inputStream.use { input ->
            val sheet = mapper.load(input, UserSheet::class.java)
            println(sheet.users)
            sheet.users!!
        }
    }

    private fun getSimpleXlsxInputStream(filename: String): InputStream {
        val inputStream = this.javaClass.classLoader.getResourceAsStream(filename)
        return inputStream
    }

    fun append(users: List<UserRecord>) {
        // 書き込み
        val inputStream = getSimpleXlsxInputStream("initial.xlsx")
        inputStream.use { input ->
            FileOutputStream("simple_out.xlsx").use { out ->
                val outSheet = UserSheet(
                    users = users + listOf(
                        UserRecord(3, "C", "Tanaka"),
                        UserRecord(4, "D", "Suzuki")
                    )
                )
                mapper.save(input, out, outSheet)
            }
        }
    }
}
