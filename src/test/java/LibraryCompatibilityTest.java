import static org.junit.Assert.*;
import org.junit.Test;
import org.jsoup.Jsoup;
import java.nio.file.Files;
import java.nio.file.Path;

public class LibraryCompatibilityTest {
    @Test public void existingParserAndWriterAcceptSyntheticInput() throws Exception {
        var html = Jsoup.parse("<div class='row'><div>sample</div><div>(noun) synthetic definition</div></div>");
        Path output = Files.createTempFile("synthetic-dictionary-", ".json");
        try {
            DawgSpeakParser.writeJSON(html.select(DawgSpeakParser.WORDSELECTOR), output.toString());
            var records = new org.json.JSONArray(Files.readString(output));
            assertEquals(1, records.length());
            assertEquals("sample", records.getJSONObject(0).getString("word"));
            assertEquals("synthetic definition", records.getJSONObject(0).getString("definition"));
        } finally { Files.deleteIfExists(output); }
    }
    @Test public void maintainedDriverLoadsWithoutConnecting() throws Exception {
        assertTrue(java.sql.Driver.class.isAssignableFrom(Class.forName("com.mysql.cj.jdbc.Driver")));
    }
}
