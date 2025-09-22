package hansung.ac.miniproject1;

import androidx.appcompat.app.AppCompatActivity;

import android.app.TabActivity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TabHost;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.tabs.TabLayout;

import org.w3c.dom.Text;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.Locale;

public class MainActivity extends TabActivity {

    int title_num1, title_num2, title_num3, title_num4, title_num5;

    String[] record1, record2, record3, record4, record5, record6, record7, record8, record9, record10,
            record11, record12, record13, record14, record15, record16, record17, record18, record19, record20,
            record21, record22, record23, record24, record25, record26, record27, record28, record29, record30,
            record31, record32, record33, record34, record35, record36, record37, record38, record39, record40,
            record41, record42, record43, record44, record45, record46, record47, record48, record49, record50,
            record51, record52, record53, record54, record55, record56, record57, record58, record59, record60,
            record61, record62, record63, record64, record65, record66, record67, record68, record69, record70,
            record71, record72, record73, record74, record75, record76, record77, record78, record79, record80,
            record81, record82, record83, record84, record85, record86, record87, record88, record89, record90,
            record91, record92, record93, record94, record95, record96, record97, record98, record99, record100;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TabHost tabHost = getTabHost();

        TabHost.TabSpec tabSpecMain = tabHost.newTabSpec("MAIN").setIndicator("메인");
        tabSpecMain.setContent(R.id.tabMain);
        tabHost.addTab(tabSpecMain);

        TabHost.TabSpec tabSpecSearch = tabHost.newTabSpec("SEARCH").setIndicator("영화 검색");
        tabSpecSearch.setContent(R.id.tabSearch);
        tabHost.addTab(tabSpecSearch);

        TabHost.TabSpec tabSpecInfo = tabHost.newTabSpec("INFO").setIndicator("영화 상세보기");
        tabSpecInfo.setContent(R.id.tabInfo);
        tabHost.addTab(tabSpecInfo);

        tabHost.setCurrentTab(0);

        try {
            InputStream inputS = getResources().openRawResource(R.raw.movies_metadata100);
            byte[] txt = new byte[inputS.available()];
            inputS.read(txt);
            String str = new String(txt);

            String[] rows = str.split("\n");

            record1 = rows[1].split(","); record2 = rows[2].split(","); record3 = rows[3].split(","); record4 = rows[4].split(",");
            record5 = rows[5].split(","); record6 = rows[6].split(","); record7 = rows[7].split(","); record8 = rows[8].split(",");
            record9 = rows[9].split(","); record10 = rows[10].split(","); record11 = rows[11].split(","); record12 = rows[12].split(",");
            record13 = rows[13].split(","); record14 = rows[14].split(","); record15 = rows[15].split(","); record16 = rows[16].split(",");
            record17 = rows[17].split(","); record18 = rows[18].split(","); record19 = rows[19].split(","); record20 = rows[20].split(",");
            record21 = rows[21].split(","); record22 = rows[22].split(","); record23 = rows[23].split(","); record24 = rows[24].split(",");
            record25 = rows[25].split(","); record26 = rows[26].split(","); record27 = rows[27].split(","); record28 = rows[28].split(",");
            record29 = rows[29].split(","); record30 = rows[30].split(","); record31 = rows[31].split(","); record32 = rows[32].split(",");
            record33 = rows[33].split(","); record34 = rows[34].split(","); record35 = rows[35].split(","); record36 = rows[36].split(",");
            record37 = rows[37].split(","); record38 = rows[38].split(","); record39 = rows[39].split(","); record40 = rows[40].split(",");
            record41 = rows[41].split(","); record42 = rows[42].split(","); record43 = rows[43].split(","); record44 = rows[44].split(",");
            record45 = rows[45].split(","); record46 = rows[46].split(","); record47 = rows[47].split(","); record48 = rows[48].split(",");
            record49 = rows[49].split(","); record50 = rows[50].split(","); record51 = rows[51].split(","); record52 = rows[52].split(",");
            record53 = rows[53].split(","); record54 = rows[54].split(","); record55 = rows[55].split(","); record56 = rows[56].split(",");
            record57 = rows[57].split(","); record58 = rows[58].split(","); record59 = rows[59].split(","); record60 = rows[60].split(",");
            record61 = rows[61].split(","); record62 = rows[62].split(","); record63 = rows[63].split(","); record64 = rows[64].split(",");
            record65 = rows[65].split(","); record66 = rows[66].split(","); record67 = rows[67].split(","); record68 = rows[68].split(",");
            record69 = rows[69].split(","); record70 = rows[70].split(","); record71 = rows[71].split(","); record72 = rows[72].split(",");
            record73 = rows[73].split(","); record74 = rows[74].split(","); record75 = rows[75].split(","); record76 = rows[76].split(",");
            record77 = rows[77].split(","); record78 = rows[78].split(","); record79 = rows[79].split(","); record80 = rows[80].split(",");
            record81 = rows[81].split(","); record82 = rows[82].split(","); record83 = rows[83].split(","); record84 = rows[84].split(",");
            record85 = rows[85].split(","); record86 = rows[86].split(","); record87 = rows[87].split(","); record88 = rows[88].split(",");
            record89 = rows[89].split(","); record90 = rows[90].split(","); record91 = rows[91].split(","); record92 = rows[92].split(",");
            record93 = rows[93].split(","); record94 = rows[94].split(","); record95 = rows[95].split(","); record96 = rows[96].split(",");
            record97 = rows[97].split(","); record98 = rows[98].split(","); record99 = rows[99].split(","); record100 = rows[100].split(",");

            String[] id = {record1[14], record2[15], record3[15], record4[13], record5[13], record6[10], record7[8], record8[13], record9[6], record10[13],
                    record11[15],  record12[15],  record13[11],  record14[13], record15[13],  record16[13],  record17[15], record18[8], record19[13], record20[8],
                    record21[13],  record22[10],  record23[15],  record24[10], record25[13],  record26[14],  record27[13], record28[13], record29[13], record30[10],
                    record31[13], record32[13], record33[13], record34[13], record35[12], record36[13], record37[13], record38[13], record39[10], record40[12],
                    record41[13], record42[13], record43[13], record44[12], record45[11], record46[10], record47[12], record48[15], record49[8], record50[9],
                    record51[13], record52[11], record53[14], record54[15], record55[15], record56[14], record57[13], record58[15], record59[8], record60[13],
                    record61[13], record62[11], record63[10], record64[13], record65[13], record66[10], record67[10], record68[12], record69[15], record70[13],
                    record71[12], record72[10], record73[13], record74[13], record75[12], record76[13], record77[17], record78[11], record79[15], record80[13],
                    record81[10], record82[15], record83[10], record84[13], record85[11], record86[13], record87[13], record88[13], record89[8], record90[11],
                    record91[13], record92[15], record93[13], record94[13], record95[13], record96[10], record97[13], record98[13], record99[11], record100[13]};

            String[] title = {record1[40], record2[47], record3[45], record4[37], record5[43], record6[40], record7[34], record8[41], record9[40], record10[38],
                    record11[44],  record12[42],  record13[38],  record14[40], record15[34],  record16[41],  record17[44], record18[37], record19[42], record20[31],
                    record21[38],  record22[35],  record23[38],  record24[52], record25[38],  record26[42],  record27[39], record28[51], record29[48], record30[43],
                    record31[36], record32[47], record33[39], record34[39], record35[32], record36[41], record37[38], record38[34], record39[39], record40[45],
                    record41[41], record42[33], record43[35], record44[48], record45[32], record46[37], record47[58], record48[44], record49[32], record50[38],
                    record51[41], record52[35], record53[36], record54[38], record55[48], record56[37] + "," + record56[38], record57[37], record58[41], record59[46], record60[40],
                    record61[35], record62[40], record63[39], record64[40], record65[40], record66[35], record67[56], record68[34], record69[48], record70[39],
                    record71[33], record72[39], record73[33], record74[41], record75[41], record76[38], record77[51], record78[39], record79[40], record80[39],
                    record81[49], record82[45], record83[32], record84[33], record85[45], record86[38], record87[37], record88[34], record89[42], record90[32],
                    record91[42], record92[39], record93[52], record94[60], record95[43], record96[44], record97[39], record98[47], record99[40], record100[40]};

            String[] popularity = {record1[21], record2[22], record3[22], record4[22], record5[22], record6[15], record7[14], record8[20], record9[13], record10[23],
                    record11[25],  record12[23],  record13[17],  record14[19], record15[19],  record16[22],  record17[23], record18[16], record19[21], record20[16],
                    record21[21],  record22[21],  record23[21],  record24[25], record25[23],  record26[21],  record27[20], record28[22], record29[21], record30[18],
                    record31[21], record32[24], record33[20], record34[20], record35[19], record36[23], record37[21], record38[18], record39[16], record40[30],
                    record41[24], record42[20], record43[20], record44[19], record45[17], record46[16], record47[20], record48[21], record49[15], record50[17],
                    record51[20], record52[22], record53[21], record54[21], record55[20], record56[22], record57[20], record58[20], record59[15], record60[21],
                    record61[22], record62[21], record63[16], record64[25], record65[19], record66[18], record67[19], record68[19], record69[21], record70[26],
                    record71[18], record72[20], record73[18], record74[20], record75[18], record76[21], record77[24], record78[16], record79[23], record80[22],
                    record81[22], record82[22], record83[15], record84[18], record85[16], record86[23], record87[20], record88[21], record89[13], record90[17],
                    record91[19], record92[21], record93[19], record94[23], record95[20], record96[17], record97[18], record98[21], record99[19], record100[21]};

            String[] vote_average = {record1[42], record2[49], record3[47], record4[39], record5[45], record6[42], record7[36], record8[43], record9[42], record10[40],
                    record11[46],  record12[44],  record13[40],  record14[42], record15[36],  record16[43],  record17[46], record18[39], record19[44], record20[33],
                    record21[40],  record22[37],  record23[40],  record24[54], record25[40],  record26[44],  record27[41], record28[53], record29[50], record30[45],
                    record31[38], record32[49], record33[41], record34[41], record35[34], record36[43], record37[40], record38[36], record39[41], record40[47],
                    record41[43], record42[35], record43[37], record44[50], record45[34], record46[39], record47[60], record48[46], record49[34], record50[40],
                    record51[43], record52[37], record53[38], record54[40], record55[50], record56[40], record57[39], record58[43], record59[48], record60[42],
                    record61[37], record62[42], record63[41], record64[42], record65[42], record66[37], record67[58], record68[36], record69[50], record70[41],
                    record71[35], record72[41], record73[35], record74[43], record75[43], record76[40], record77[53], record78[41], record79[42], record80[41],
                    record81[51], record82[47], record83[34], record84[35], record85[47], record86[40], record87[39], record88[36], record89[44], record90[34],
                    record91[44], record92[41], record93[54], record94[62], record95[45], record96[46], record97[41], record98[49], record99[42], record100[42]};

            String[] vote_count = {record1[43], record2[50], record3[48], record4[40], record5[46], record6[43], record7[37], record8[44], record9[43], record10[41],
                    record11[47],  record12[45],  record13[41],  record14[43], record15[37],  record16[44],  record17[47], record18[40], record19[45], record20[34],
                    record21[41],  record22[38],  record23[41],  record24[55], record25[41],  record26[45],  record27[42], record28[54], record29[51], record30[46],
                    record31[39], record32[50], record33[42], record34[42], record35[35], record36[44], record37[41], record38[37], record39[42], record40[48],
                    record41[44], record42[36], record43[38], record44[51], record45[35], record46[40], record47[61], record48[47], record49[35], record50[41],
                    record51[44], record52[38], record53[39], record54[41], record55[51], record56[41], record57[40], record58[44], record59[49], record60[43],
                    record61[38], record62[43], record63[42], record64[43], record65[43], record66[38], record67[59], record68[37], record69[51], record70[42],
                    record71[36], record72[42], record73[36], record74[44], record75[44], record76[41], record77[54], record78[42], record79[43], record80[42],
                    record81[52], record82[48], record83[35], record84[36], record85[48], record86[41], record87[40], record88[37], record89[45], record90[35],
                    record91[45], record92[42], record93[55], record94[63], record95[46], record96[47], record97[42], record98[50], record99[43], record100[43]};

            String[] imdb_id = {record1[15], record2[16], record3[16], record4[14], record5[14], record6[11], record7[9], record8[14], record9[7], record10[14],
                    record11[16], record12[16], record13[12], record14[14], record15[14], record16[14], record17[16], record18[9], record19[14], record20[9],
                    record21[14], record22[11], record23[16], record24[11], record25[14], record26[15], record27[14], record28[14], record29[14], record30[11],
                    record31[14], record32[14], record33[14], record34[14], record35[13], record36[14], record37[14], record38[14], record39[11], record40[13],
                    record41[14], record42[14], record43[14], record44[13], record45[12], record46[11], record47[13], record48[16], record49[9], record50[10],
                    record51[14], record52[12], record53[15], record54[16], record55[16], record56[15], record57[14], record58[16], record59[9], record60[14],
                    record61[14], record62[12], record63[11], record64[14], record65[14], record66[11], record67[11], record68[13], record69[16], record70[14],
                    record71[13], record72[11], record73[14], record74[14], record75[13], record76[14], record77[18], record78[12], record79[16], record80[14],
                    record81[11], record82[16], record83[11], record84[14], record85[12], record86[14], record87[14], record88[14], record89[9], record90[12],
                    record91[14], record92[16], record93[14], record94[14], record95[14], record96[11], record97[14], record98[14], record99[12], record100[14]};

            String[] runtime = {record1[35], record2[40], record3[38], record4[32], record5[38], record6[35], record7[24], record8[36], record9[35], record10[33],
                    record11[39], record12[37], record13[33], record14[29], record15[29], record16[36], record17[39], record18[28], record19[37], record20[26],
                    record21[33], record22[29], record23[33], record24[37], record25[33], record26[37], record27[34], record28[42], record29[37], record30[36],
                    record31[31], record32[42], record33[34], record34[30], record35[27], record36[31], record37[33], record38[28], record39[32], record40[40],
                    record41[36], record42[28], record43[30], record44[37], record45[27], record46[30], record47[50], record48[39], record49[27], record50[33],
                    record51[34], record52[30], record53[31], record54[33], record55[42], record56[32], record57[32], record58[36], record59[33], record60[35],
                    record61[30], record62[31], record63[34], record64[35], record65[35], record66[30], record67[41], record68[29], record69[41], record70[34],
                    record71[28], record72[34], record73[28], record74[34], record75[32], record76[33], record77[46], record78[32], record79[35], record80[34],
                    record81[44], record82[40], record83[27], record84[28], record85[36], record86[33], record87[32], record88[29], record89[35], record90[27],
                    record91[31], record92[31], record93[43], record94[47], record95[36], record96[33], record97[34], record98[41], record99[31], record100[33]};

            String[] revenu = {record1[34], record2[39], record3[37], record4[31], record5[37], record6[34], record7[23], record8[35], record9[34], record10[32],
                    record11[38], record12[36], record13[32], record14[28], record15[28], record16[35], record17[38], record18[27], record19[36], record20[25],
                    record21[32], record22[28], record23[32], record24[36], record25[32], record26[36], record27[33], record28[41], record29[36], record30[35],
                    record31[30], record32[41], record33[33], record34[29], record35[26], record36[30], record37[32], record38[27], record39[31], record40[39],
                    record41[35], record42[27], record43[29], record44[36], record45[26], record46[29], record47[49], record48[38], record49[26], record50[32],
                    record51[33], record52[29], record53[30], record54[32], record55[41], record56[31], record57[31], record58[35], record59[32], record60[34],
                    record61[29], record62[30], record63[33], record64[34], record65[34], record66[29], record67[40], record68[28], record69[40], record70[33],
                    record71[27], record72[33], record73[27], record74[33], record75[31], record76[32], record77[45], record78[31], record79[34], record80[33],
                    record81[43], record82[39], record83[26], record84[27], record85[35], record86[32], record87[31], record88[28], record89[34], record90[26],
                    record91[30], record92[30], record93[42], record94[46], record95[35], record96[32], record97[33], record98[40], record99[30], record100[32]};

            String[] release_date = {record1[33], record2[38], record3[36], record4[30], record5[36], record6[33], record7[22], record8[34], record9[33], record10[31],
                    record11[37], record12[35], record13[31], record14[27], record15[27], record16[34], record17[37], record18[26], record19[35], record20[24],
                    record21[31], record22[27], record23[31], record24[35], record25[31], record26[35], record27[32], record28[40], record29[35], record30[34],
                    record31[29], record32[40], record33[32], record34[28], record35[25], record36[29], record37[31], record38[26], record39[30], record40[38],
                    record41[34], record42[26], record43[28], record44[35], record45[25], record46[28], record47[48], record48[37], record49[25], record50[31],
                    record51[32], record52[28], record53[29], record54[31], record55[40], record56[30], record57[30], record58[34], record59[31], record60[33],
                    record61[28], record62[29], record63[32], record64[33], record65[33], record66[28], record67[39], record68[27], record69[39], record70[32],
                    record71[26], record72[32], record73[26], record74[32], record75[30], record76[31], record77[44], record78[30], record79[33], record80[32],
                    record81[42], record82[38], record83[25], record84[26], record85[34], record86[31], record87[30], record88[27], record89[33], record90[25],
                    record91[29], record92[29], record93[41], record94[45], record95[34], record96[31], record97[32], record98[39], record99[29], record100[31]};

            String[] status = {record1[38], record2[45], record3[43], record4[35], record5[41], record6[38], record7[31], record8[39], record9[38], record10[36],
                    record11[42], record12[40], record13[36], record14[38], record15[32], record16[39], record17[42], record18[35], record19[40], record20[29],
                    record21[36], record22[32], record23[36], record24[50], record25[36], record26[40], record27[37], record28[49], record29[46], record30[41],
                    record31[34], record32[45], record33[37], record34[37], record35[30], record36[38], record37[36], record38[31], record39[37], record40[43],
                    record41[39], record42[31], record43[33], record44[46], record45[30], record46[35], record47[55], record48[42], record49[30], record50[36],
                    record51[39], record52[33], record53[34], record54[36], record55[45], record56[35], record57[35], record58[39], record59[44], record60[38],
                    record61[33], record62[38], record63[37], record64[38], record65[38], record66[33], record67[54], record68[32], record69[46], record70[37],
                    record71[31], record72[37], record73[31], record74[39], record75[39], record76[36], record77[49], record78[37], record79[38], record80[37],
                    record81[47], record82[43], record83[30], record84[31], record85[43], record86[36], record87[35], record88[32], record89[40], record90[30],
                    record91[40], record92[36], record93[50], record94[58], record95[41], record96[42], record97[37], record98[44], record99[38], record100[38]};

            String[] budget = {record1[2], record2[5], record3[5], record4[5], record5[5], record6[2], record7[2], record8[5], record9[2], record10[5],
                    record11[5], record12[5], record13[5], record14[5], record15[5], record16[5], record17[5], record18[2], record19[5], record20[2],
                    record21[5], record22[2], record23[5], record24[2], record25[5], record26[2], record27[5], record28[5], record29[5], record30[2],
                    record31[5], record32[5], record33[5], record34[5], record35[2], record36[5], record37[5], record38[5], record39[2], record40[2],
                    record41[5], record42[5], record43[5], record44[2], record45[5], record46[2], record47[2], record48[5], record49[2], record50[5],
                    record51[5], record52[5], record53[2], record54[5], record55[5], record56[6], record57[5], record58[5], record59[2], record60[5],
                    record61[5], record62[5], record63[2], record64[5], record65[5], record66[2], record67[2], record68[2], record69[5], record70[5],
                    record71[2], record72[2], record73[5], record74[5], record75[2], record76[5], record77[5], record78[5], record79[5], record80[5],
                    record81[2], record82[5], record83[2], record84[5], record85[5], record86[5], record87[5], record88[5], record89[2], record90[5],
                    record91[5], record92[5], record93[5], record94[5], record95[5], record96[2], record97[5], record98[5], record99[5], record100[5]};

            String[] original_language = {record1[16], record2[17], record3[17], record4[15], record5[15], record6[12], record7[10], record8[15], record9[8], record10[15],
                    record11[17], record12[17], record13[13], record14[15], record15[15], record16[15], record17[17], record18[10], record19[15], record20[10],
                    record21[15], record22[12], record23[17], record24[12], record25[15], record26[16], record27[15], record28[15], record29[15], record30[12],
                    record31[15], record32[15], record33[15], record34[15], record35[14], record36[15], record37[15], record38[15], record39[12], record40[14],
                    record41[15], record42[15], record43[15], record44[14], record45[13], record46[12], record47[14], record48[17], record49[10], record50[11],
                    record51[15], record52[13], record53[16], record54[17], record55[17], record56[16], record57[15], record58[17], record59[10], record60[15],
                    record61[15], record62[13], record63[12], record64[15], record65[15], record66[12], record67[12], record68[14], record69[17], record70[15],
                    record71[14], record72[12], record73[15], record74[15], record75[14], record76[15], record77[19], record78[13], record79[17], record80[15],
                    record81[12], record82[17], record83[12], record84[15], record85[13], record86[15], record87[15], record88[15], record89[10], record90[13],
                    record91[15], record92[17], record93[15], record94[15], record95[15], record96[12], record97[15], record98[15], record99[13], record100[15]};

            Double[] user_rating = {0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0,
                    0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0,
                    0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0,
                    0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0,
                    0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0,
                    0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0,
                    0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0,
                    0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0,
                    0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0,
                    0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};

            String[] genres = {record1[3] + record1[4] + record1[5] + record1[6] + record1[7] + record1[8] + record1[9] + record1[10] + record1[11] + record1[12],
                    record2[6] + record2[7] + record2[8] + record2[9] + record2[10] + record2[11] + record2[12] + record2[13],
                    record3[6] + record3[7] + record3[8] + record3[9] + record3[10] + record3[11] + record3[12] + record3[13],
                    record4[6] + record4[7] + record4[8] + record4[9] + record4[10] + record4[11],
                    record5[6] + record5[7] + record5[8] + record5[9] + record5[10] + record5[11],
                    record6[3] + record6[4] + record6[5] + record6[6] + record6[7] + record6[8],
                    record7[3] + record7[4] + record7[5] + record7[6],
                    record8[6] + record8[7] + record8[8] + record8[9] + record8[10] + record8[11],
                    record9[3] + record9[4],
                    record10[6] + record10[7] + record10[8] + record10[9] + record10[10] + record10[11],
                    record11[6] + record11[7] + record11[8] + record11[9] + record11[10] + record11[11] + record11[12] + record11[13],
                    record12[6] + record12[7] + record12[8] + record12[9] + record12[10] + record12[11] + record12[12] + record12[13],
                    record13[6] + record13[7] + record13[8] + record13[9],
                    record14[6] + record14[7] + record14[8] + record14[9] + record14[10] + record14[11],
                    record15[6] + record15[7] + record15[8] + record15[9] + record15[10] + record15[11],
                    record16[6] + record16[7] + record16[8] + record16[9] + record16[10] + record16[11],
                    record17[6] + record17[7] + record17[8] + record17[9] + record17[10] + record17[11] + record17[12] + record17[13],
                    record18[3] + record18[4] + record18[5] + record18[6],
                    record19[6] + record19[7] + record19[8] + record19[9] + record19[10] + record19[11],
                    record20[3] + record20[4] + record20[5] + record20[6],
                    record21[6] + record21[7] + record21[8] + record21[9] + record21[10] + record21[11],
                    record22[3] + record22[4] + record22[5] + record22[6] + record22[7] + record22[8],
                    record23[6] + record23[7] + record23[8] + record23[9] + record23[10] + record23[11] + record23[12] + record23[13],
                    record24[3] + record24[4] + record24[5] + record24[6] + record24[7] + record24[8],
                    record25[6] + record25[7] + record25[8] + record25[9] + record25[10] + record25[11],
                    record26[3] + record26[4] + record26[5] + record26[6] + record26[7] + record26[8] + record26[9] + record26[10] + record26[11] + record26[12],
                    record27[6] + record27[7] + record27[8] + record27[9] + record27[10] + record27[11],
                    record28[6] + record28[7] + record28[8] + record28[9] + record28[10] + record28[11],
                    record29[6] + record29[7] + record29[8] + record29[9] + record29[10] + record29[11],
                    record30[3] + record30[4] + record30[5] + record30[6] + record30[7] + record30[8],
                    record31[6] + record31[7] + record31[8] + record31[9] + record31[10] + record31[11],
                    record32[6] + record32[7] + record32[8] + record32[9] + record32[10] + record32[11],
                    record33[6] + record33[7] + record33[8] + record33[9] + record33[10] + record33[11],
                    record34[6] + record34[7] + record34[8] + record34[9] + record34[10] + record34[11],
                    record35[3] + record35[4] + record35[5] + record35[6] + record35[7] + record35[8] + record35[9] + record35[10],
                    record36[6] + record36[7] + record36[8] + record36[9] + record36[10] + record36[11],
                    record37[6] + record37[7] + record37[8] + record37[9] + record37[10] + record37[11],
                    record38[6] + record38[7] + record38[8] + record38[9] + record38[10] + record38[11],
                    record39[3] + record39[4] + record39[5] + record39[6] + record39[7] + record39[8],
                    record40[3] + record40[4] + record40[5] + record40[6] + record40[7] + record40[8] + record40[9] + record40[10],
                    record41[6] + record41[7] + record41[8] + record41[9] + record41[10] + record41[11],
                    record42[6] + record42[7] + record42[8] + record42[9] + record42[10] + record42[11],
                    record43[6] + record43[7] + record43[8] + record43[9] + record43[10] + record43[11],
                    record44[3] + record44[4] + record44[5] + record44[6] + record44[7] + record44[8] + record44[9] + record44[10],
                    record45[6] + record45[7] + record45[8] + record45[9],
                    record46[3] + record46[4] + record46[5] + record46[6] + record46[7] + record46[8],
                    record47[3] + record47[4] + record47[5] + record47[6] + record47[7] + record47[8] + record47[9] + record47[10],
                    record48[6] + record48[7] + record48[8] + record48[9] + record48[10] + record48[11] + record48[12] + record48[13],
                    record49[3] + record49[4] + record49[5] + record49[6],
                    record50[6] + record50[7],
                    record51[6] + record51[7] + record51[8] + record51[9] + record51[10] + record51[11],
                    record52[6] + record52[7] + record52[8] + record52[9],
                    record53[3] + record53[4] + record53[5] + record53[6] + record53[7] + record53[8] + record53[9] + record53[10] + record53[11] + record53[12],
                    record54[6] + record54[7] + record54[8] + record54[9] + record54[10] + record54[11] + record54[12] + record54[13],
                    record55[6] + record55[7] + record55[8] + record55[9] + record55[10] + record55[11] + record55[12] + record55[13],
                    record56[7] + record56[8] + record56[9] + record56[10] + record56[11] + record56[12],
                    record57[6] + record57[7] + record57[8] + record57[9] + record57[10] + record57[11],
                    record58[6] + record58[7] + record58[8] + record58[9] + record58[10] + record58[11] + record58[12] + record58[13],
                    record59[3] + record59[4] + record59[5] + record59[6],
                    record60[6] + record60[7] + record60[8] + record60[9] + record60[10] + record60[11],
                    record61[6] + record61[7] + record61[8] + record61[9] + record61[10] + record61[11],
                    record62[6] + record62[7] + record62[8] + record62[9],
                    record63[3] + record63[4] + record63[5] + record63[6] + record63[7] + record63[8],
                    record64[6] + record64[7] + record64[8] + record64[9] + record64[10] + record64[11],
                    record65[6] + record65[7] + record65[8] + record65[9] + record65[10] + record65[11],
                    record66[3] + record66[4] + record66[5] + record66[6] + record66[7] + record66[8],
                    record67[3] + record67[4] + record67[5] + record67[6] + record67[7] + record67[8],
                    record68[3] + record68[4] + record68[5] + record68[6] + record68[7] + record68[8] + record68[9] + record68[10],
                    record69[6] + record69[7] + record69[8] + record69[9] + record69[10] + record69[11] + record69[12] + record69[13],
                    record70[6] + record70[7] + record70[8] + record70[9] + record70[10] + record70[11],
                    record71[3] + record71[4] + record71[5] + record71[6] + record71[7] + record71[8] + record71[9] + record71[10],
                    record72[3] + record72[4] + record72[5] + record72[6] + record72[7] + record72[8],
                    record73[6] + record73[7] + record73[8] + record73[9] + record73[10] + record73[11],
                    record74[6] + record74[7] + record74[8] + record74[9] + record74[10] + record74[11],
                    record75[3] + record75[4] + record75[5] + record75[6] + record75[7] + record75[8] + record75[9] + record75[10],
                    record76[6] + record76[7] + record76[8] + record76[9] + record76[10] + record76[11],
                    record77[6] + record77[7] + record77[8] + record77[9] + record77[10] + record77[11] + record77[12] + record77[13] + record77[14] + record77[15],
                    record78[6] + record78[7] + record78[8] + record78[9],
                    record79[6] + record79[7] + record79[8] + record79[9] + record79[10] + record79[11] + record79[12] + record79[13],
                    record80[6] + record80[7] + record80[8] + record80[9] + record80[10] + record80[11],
                    record81[3] + record81[4] + record81[5] + record81[6] + record81[7] + record81[8],
                    record82[6] + record82[7] + record82[8] + record82[9] + record82[10] + record82[11] + record82[12] + record82[13],
                    record83[3] + record83[4] + record83[5] + record83[6] + record83[7] + record83[8],
                    record84[6] + record84[7] + record84[8] + record84[9] + record84[10] + record84[11],
                    record85[6] + record85[7] + record85[8] + record85[9],
                    record86[6] + record86[7] + record86[8] + record86[9] + record86[10] + record86[11],
                    record87[6] + record87[7] + record87[8] + record87[9] + record87[10] + record87[11],
                    record88[6] + record88[7] + record88[8] + record88[9] + record88[10] + record88[11],
                    record89[3] + record89[4] + record89[5] + record89[6],
                    record90[6] + record90[7] + record90[8] + record90[9],
                    record91[6] + record91[7] + record91[8] + record91[9] + record91[10] + record91[11],
                    record92[6] + record92[7] + record92[8] + record92[9] + record92[10] + record92[11] + record92[12] + record92[13],
                    record93[6] + record93[7] + record93[8] + record93[9] + record93[10] + record93[11],
                    record94[6] + record94[7] + record94[8] + record94[9] + record94[10] + record94[11],
                    record95[6] + record95[7] + record95[8] + record95[9] + record95[10] + record95[11],
                    record96[3] + record96[4] + record96[5] + record96[6] + record96[7] + record96[8],
                    record97[6] + record97[7] + record97[8] + record97[9] + record97[10] + record97[11],
                    record98[6] + record98[7] + record98[8] + record98[9] + record98[10] + record98[11],
                    record99[6] + record99[7] + record99[8] + record99[9],
                    record100[6] + record100[7] + record100[8] + record100[9] + record100[10] + record100[11]};

            String[] overview = {record1[18] + record1[19] + record1[20],
                    record2[19] + "," + record2[20] + "," + record2[21],
                    record3[19] + "," + record3[20] + "," + record3[21],
                    record4[17] + "," + record4[18] + "," + record4[19] + "," + record4[20] +"," + record4[21],
                    record5[17] + "," + record5[18] +"," + record5[19] +"," + record5[20] + "," + record5[21],
                    record6[14],
                    record7[12] + "," + record7[13],
                    record8[17] + ","+ record8[18] + "," + record8[19],
                    record9[10] + "," + record9[11] + ","+ record9[12],
                    record10[17] + "," + record10[18] + "," + record10[19] + "," + record10[20] +","+ record10[21] + "," + record10[22],
                    record11[19] + "," + record11[20] + "," + record11[21] + "," + record11[22] + "," + record11[23] + "," + record11[24],
                    record12[19] + "," + record12[20] + "," + record12[21] + "," + record12[22],
                    record13[15] + "," + record13[16],
                    record14[17] + "," + record14[18],
                    record15[17] + "," + record15[18],
                    record16[16] + "," + record16[18] + "," + record16[19] + "," + record16[20] + "," + record16[21],
                    record17[19] + "," + record17[20] + "," + record17[21] + "," + record17[22],
                    record18[12] + "," + record18[13] + "," + record18[14] + "," + record18[15],
                    record19[17] + "," + record19[18] + "," + record19[19] + "," + record19[20],
                    record20[12] + "," + record20[13] + "," + record20[14] + "," + record20[15],
                    record21[17] + "," + record21[18] + "," + record21[21] + "," + record21[20],
                    record22[14] + "," + record22[15] + "," + record22[16] + "," + record22[17] + "," + record22[18] + "," + record22[19] + "," + record22[20],
                    record23[19] + "," + record23[20],
                    record24[14] + "," + record24[15] + "," + record24[16] + "," + record24[17] + "," + record24[18] + "," + record24[19] + "," + record24[20] + "," + record24[21] + "," + record24[22] + "," + record24[23] + "," + record24[24],
                    record25[17] + "," + record25[18] + "," + record25[19] + "," + record25[20] + "," + record25[21] + "," + record25[22],
                    record26[18] + "," + record26[19] + "," + record26[20],
                    record27[17] + "," + record27[18] + "," + record27[19],
                    record28[17] + "," + record28[18] + "," + record28[19] + "," + record28[20] + "," + record28[21],
                    record29[17] + "," + record29[18] + "," + record29[19] + "," + record29[20],
                    record30[14] + "," + record30[15] + "," + record30[16] + "," + record30[17],
                    record31[17] + "," + record31[18] + "," + record31[19] + "," + record31[20],
                    record32[17] + "," + record32[18] + "," + record32[19] + "," + record32[20] + "," + record32[21] + "," + record32[22] + "," + record32[23],
                    record33[17] + "," + record33[18] + "," + record33[19],
                    record34[17] + "," + record34[18] + "," + record34[19],
                    record35[16] + "," + record35[17] + "," + record35[18],
                    record36[17] + "," + record36[18] + "," + record36[19] + "," + record36[20] + "," + record36[21] + "," + record36[22],
                    record37[17] + "," + record37[18] + "," + record37[19] + "," + record37[20],
                    record38[17],
                    record39[14] + "," + record39[15],
                    record40[16] + "," + record40[17] + "," + record40[18] + "," + record40[19] + "," + record40[20] + "," + record40[21] + "," + record40[22] + "," + record40[23] + "," + record40[24] + "," + record40[25] + "," + record40[26] + "," + record40[27] + "," + record40[28] + "," + record40[29],
                    record41[17] + "," + record41[18] + "," + record41[19] + "," + record41[20] + "," + record41[21] + "," + record41[22] + "," + record41[23],
                    record42[17] + "," + record42[18] + "," + record42[19],
                    record43[17] + "," + record43[18] + "," + record43[19],
                    record44[16] + "," + record44[17] + "," + record44[18],
                    record45[15] + "," + record45[16],
                    record46[14] + "," + record46[15],
                    record47[16] + "," + record47[17] + "," + record47[18] + "," + record47[19],
                    record48[19] + "," + record48[20],
                    record49[12] + "," + record49[13] + "," + record49[14],
                    record50[13] + "," + record50[14] + "," + record50[15] + "," + record50[16],
                    record51[17] + "," + record51[18] + "," + record51[19],
                    record52[15] + "," + record52[16] + "," + record52[17] + "," + record52[18] + "," + record52[19] + "," + record52[20] + "," + record52[21],
                    record53[18] + "," + record53[19] + "," + record53[20],
                    record54[19] + "," + record54[20],
                    record55[19],
                    record56[19] + "," + record56[20] + "," + record56[21],
                    record57[17] + "," + record57[18] + "," + record57[19],
                    record58[19],
                    record59[12] + "," + record59[13] + "," + record59[14],
                    record60[17] + "," + record60[18] + "," + record60[19] + "," + record60[20],
                    record61[17] + "," + record61[18] + "," + record61[19] + "," + record61[20] + "," + record61[21],
                    record62[15] + "," + record62[16] + "," + record62[17] + "," + record62[18] + "," + record62[19] + "," + record62[20],
                    record63[14] + "," + record63[15],
                    record64[17] + "," + record64[18] + "," + record64[19] + "," + record64[20] + "," + record64[21] + "," + record64[22] + "," + record64[23] + "," + record64[24],
                    record65[17] + "," + record65[18],
                    record66[14] + "," + record66[15] + "," + record66[16] + "," + record66[17],
                    record67[14] + "," + record67[15] + "," + record67[16] + "," + record67[17] + "," + record67[18],
                    record68[16] + "," + record68[17] + "," + record68[18],
                    record69[19] + "," + record69[20],
                    record70[17] + "," + record70[18] + "," + record70[19] + "," + record70[20] + "," + record70[21] + "," + record70[22] + "," + record70[23] + "," + record70[24] + "," + record70[25],
                    record71[16] + "," + record71[17],
                    record72[14] + "," + record72[15] + "," + record72[16] + "," + record72[17] + "," + record72[18] + "," + record72[19],
                    record73[17],
                    record74[17] + "," + record74[18] + "," + record74[19],
                    record75[16] + "," + record75[17],
                    record76[17] + "," + record76[18] + "," + record76[19] + "," + record76[20],
                    record77[21] + "," + record77[22] + "," + record77[23],
                    record78[15],
                    record79[19] + "," + record79[20] + "," + record79[21] + "," + record79[22],
                    record80[17] + "," + record80[18] + "," + record80[19] + "," + record80[20] + "," + record80[21],
                    record81[14] + "," + record81[15] + "," + record81[16] + "," + record81[17] + "," + record81[18] + "," + record81[19] + "," + record81[20] + "," + record81[21],
                    record82[19] + "," + record82[20] + "," + record82[21],
                    record83[14],
                    record84[17],
                    record85[15],
                    record86[17] + "," + record86[18] + "," + record86[19] + "," + record86[20] + "," + record86[21] + "," + record86[22],
                    record87[17] + "," + record87[18] + "," + record87[19],
                    record88[17] + "," + record88[18] + "," + record88[19] + "," + record88[20],
                    record89[12],
                    record90[15] + "," + record90[16],
                    record91[17] + "," + record91[18],
                    record92[19] + "," + record92[20],
                    record93[17] + "," + record93[18],
                    record94[17] + "," + record94[18] + "," + record94[19] + "," + record94[20] + "," + record94[21] + "," + record94[22],
                    record95[17] + "," + record95[18] + "," + record95[19],
                    record96[14] + "," + record96[15] + "," + record96[16],
                    record97[17],
                    record98[17] + "," + record98[18] + "," + record98[19] + "," + record98[20],
                    record99[15] + "," + record99[16] + "," + record99[17] + "," + record99[18],
                    record100[17] + "," + record100[18] + "," + record100[19] + "," + record100[20]};

            for (int i = 0; i < 100; i++) {
                id[i] = id[i].trim();
                popularity[i] = popularity[i].trim();
                vote_average[i] = vote_average[i].trim();
                vote_count[i] = vote_count[i].trim();
            }

            Float[] f_popularity = new Float[100];
            Float[] f_vote_average = new Float[100];
            Float[] sort_popularity = new Float[100];
            Float[] sort_vote_average = new Float[100];

            for (int i = 0; i < 100; i++) {
                f_popularity[i] = Float.parseFloat(popularity[i]);
                f_vote_average[i] = Float.parseFloat(vote_average[i]);
                sort_popularity[i] = Float.parseFloat(popularity[i]);
                sort_vote_average[i] = Float.parseFloat(vote_average[i]);
            }

            Arrays.sort(sort_popularity, Collections.reverseOrder());
            Arrays.sort(sort_vote_average, Collections.reverseOrder());

            TextView textView1, textView2;
            Button btn1, btn2, btn3, btn4, btn5, btn6;

            textView1 = (TextView) findViewById(R.id.TextView1);
            textView2 = (TextView) findViewById(R.id.TextView2);
            btn1 = (Button) findViewById(R.id.btn1);
            btn2 = (Button) findViewById(R.id.btn2);
            btn3 = (Button) findViewById(R.id.btn3);
            btn4 = (Button) findViewById(R.id.btn4);
            btn5 = (Button) findViewById(R.id.btn5);
            btn6 = (Button) findViewById(R.id.btn6);

            textView1.append("인기순\n");
            for (int i = 0; i < 20; i++) {
                for (int j = 0; j < 100; j++) {
                    if (Float.compare(sort_popularity[i], f_popularity[j]) == 0)
                        textView1.append(title[j] + "   인기: " + popularity[j] + "\n\n");
                }
            }

            btn1.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    textView1.setText("");
                    textView1.append("인기순\n");
                    for (int i = 0; i < 20; i++) {
                        for (int j = 0; j < 100; j++) {
                            if (Float.compare(sort_popularity[i], f_popularity[j]) == 0)
                                textView1.append(title[j] + "   인기: " + popularity[j] +  "\n\n");
                        }
                    }
                }
            });

            btn2.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    textView1.setText("");
                    textView1.append("평점 개수순\n");
                    for (int i = 0; i < 20; i++)
                        textView1.append(title[i] + "   평점 개수:" + vote_count[i] + "\n\n");
                }
            });

            btn3.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    textView1.setText("");
                    textView1.append("평균 평점순\n");
                    String[] list1 = new String[30];
                    String[] list2 = new String[30];
                    int k = 0, l = 0;

                    for (int i = 0; i < 20; i = i + k) {
                        k = 0;
                        for (int j = 0; j < 100; j++) {
                            if (Float.compare(sort_vote_average[i], f_vote_average[j]) == 0) {
                                list1[l] = title[j];
                                list2[l] = vote_average[j];
                                l++;
                                k++;
                            }
                        }
                    }

                    for (int i = 0; i < 20; i++)
                        textView1.append(list1[i] + "   평균 평점: " + list2[i] + "\n\n");
                }
            });

            textView2.append("Action장르\n");
            int k = 0;
            for (int i = 0; i < 100; i++) {
                if(genres[i].contains("Action") && k < 20) {
                    textView2.append(title[i] + "   평점 개수: " + vote_count[i] + "\n\n");
                    k++;
                }
            }

            btn4.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    textView2.setText("");
                    textView2.append("Action장르\n");
                    int k = 0;
                    for (int i = 0; i < 100; i++) {
                        if(genres[i].contains("Action") && k < 20) {
                            textView2.append(title[i] + "   평점 개수: " + vote_count[i] + "\n\n");
                            k++;
                        }
                    }
                }
            });

            btn5.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    textView2.setText("");
                    textView2.append("Adventure장르\n");
                    int k = 0;
                    for (int i = 0; i < 100; i++) {
                        if(genres[i].contains("Adventure") && k < 20) {
                            textView2.append(title[i] + "   평점 개수: " + vote_count[i] + "\n\n");
                            k++;
                        }
                    }
                }
            });

            btn6.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    textView2.setText("");
                    textView2.append("Drama장르\n");
                    int k = 0;
                    for (int i = 0; i < 100; i++) {
                        if(genres[i].contains("Drama") && k < 20) {
                            textView2.append(title[i] + "   평점 개수: " + vote_count[i] + "\n\n");
                            k++;
                        }
                    }
                }
            });

            TextView textView3, textView4, textView5, textView6, textView7;
            ImageView imageView1, imageView2, imageView3, imageView4, imageView5;

            EditText s_movie = (EditText) findViewById(R.id.s_movie);
            Button search1 = (Button) findViewById(R.id.search1);
            textView3 = (TextView) findViewById(R.id.textView3);
            textView4 = (TextView) findViewById(R.id.textView4);
            textView5 = (TextView) findViewById(R.id.textView5);
            textView6 = (TextView) findViewById(R.id.textView6);
            textView7 = (TextView) findViewById(R.id.textView7);
            imageView1 = (ImageView) findViewById(R.id.img1);
            imageView2 = (ImageView) findViewById(R.id.img2);
            imageView3 = (ImageView) findViewById(R.id.img3);
            imageView4 = (ImageView) findViewById(R.id.img4);
            imageView5 = (ImageView) findViewById(R.id.img5);

            String[] sort_va_title = new String[100];
            String[] five_title = new String[5];
            int n = 0, m = 0;

            for (int i = 0; i < 100; i = i + n) {
                n = 0;
                for (int j = 0; j < 100; j++) {
                    if (Float.compare(sort_vote_average[i], f_vote_average[j]) == 0) {
                        sort_va_title[m] = title[j];
                        m++;
                        n++;
                    }
                }
            }

            search1.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String movie = s_movie.getText().toString();
                    int l = 0;

                    imageView1.setImageResource(0);
                    imageView2.setImageResource(0);
                    imageView3.setImageResource(0);
                    imageView4.setImageResource(0);
                    imageView5.setImageResource(0);
                    textView3.setText("");
                    textView4.setText("");
                    textView5.setText("");
                    textView6.setText("");
                    textView7.setText("");

                    for (int i = 0; i < 5; i++)
                        five_title[i] = null;
                    for (int i = 0; i < 100; i++) {
                        if (sort_va_title[i].toLowerCase().contains(movie.toLowerCase()) && l < 5) {
                            five_title[l] = sort_va_title[i];
                            l++;
                        }
                    }

                    if (five_title[0] != null) {
                        for (int j = 0; j < 100; j++) {
                            if (five_title[0].equals(title[j])) {
                                title_num1 = j;
                                imageView1.setImageResource(R.drawable.poster_sample);
                                textView3.append("제목: " + title[j] + "\n");
                                textView3.append("ID: " + id[j] + "\n");
                                textView3.append("vote_average: " + vote_average[j] + "\n");
                                textView3.append("overview: " + overview[j] + "\n");
                            }
                        }
                    }

                    if (five_title[1] != null) {
                        for (int j = 0; j < 100; j++) {
                            if (five_title[1].equals(title[j])) {
                                title_num2 = j;
                                imageView2.setImageResource(R.drawable.poster_sample);
                                textView4.append("제목: " + title[j] + "\n");
                                textView4.append("ID: " + id[j] + "\n");
                                textView4.append("vote_average: " + vote_average[j] + "\n");
                                textView4.append("overview: " + overview[j] + "\n");
                            }
                        }
                    }

                    if (five_title[2] != null) {
                        for (int j = 0; j < 100; j++) {
                            if (five_title[2].equals(title[j])) {
                                title_num3 = j;
                                imageView3.setImageResource(R.drawable.poster_sample);
                                textView5.append("제목: " + title[j] + "\n");
                                textView5.append("ID: " + id[j] + "\n");
                                textView5.append("vote_average: " + vote_average[j] + "\n");
                                textView5.append("overview: " + overview[j] + "\n");
                            }
                        }
                    }

                    if (five_title[3] != null) {
                        for (int j = 0; j < 100; j++) {
                            if (five_title[3].equals(title[j])) {
                                title_num4 = j;
                                imageView4.setImageResource(R.drawable.poster_sample);
                                textView6.append("제목: " + title[j] + "\n");
                                textView6.append("ID: " + id[j] + "\n");
                                textView6.append("vote_average: " + vote_average[j] + "\n");
                                textView6.append("overview: " + overview[j] + "\n");
                            }
                        }
                    }

                    if (five_title[4] != null) {
                        for (int j = 0; j < 100; j++) {
                            if (five_title[4].equals(title[j])) {
                                title_num5 = j;
                                imageView5.setImageResource(R.drawable.poster_sample);
                                textView7.append("제목: " + title[j] + "\n");
                                textView7.append("ID: " + id[j] + "\n");
                                textView7.append("vote_average: " + vote_average[j] + "\n");
                                textView7.append("overview: " + overview[j] + "\n");
                            }
                        }
                    }

                    if (five_title[0] == null)
                        textView3.append("일치하는 영화가 없습니다.\n");

                }
            });

            TextView info = (TextView) findViewById(R.id.info);

            info.append("title: " + title[19] + "\n");
            info.append("vote average: " + vote_average[19] + "\n");
            info.append("release date: " + release_date[19] + "\n");
            info.append("runtime: " + runtime[19] + "\n");
            info.append("status: " + status[19] + "\n");
            info.append("original language : " + original_language[19] + "\n");
            info.append("budget: " + budget[19] + "\n");
            info.append("revenu: " + revenu[19] + "\n\n");
            info.append("overview: " +overview[19] + "\n");

            final RatingBar rating1;
            Button btnInc, btnDec, btnResult, btnreview;

            rating1 = (RatingBar) findViewById(R.id.ratingBar1);
            btnInc = (Button) findViewById(R.id.btnInc);
            btnDec = (Button) findViewById(R.id.btnDec);
            btnResult = (Button) findViewById(R.id.btnResult);
            btnreview = (Button) findViewById(R.id.review);

            if (user_rating[19] != 0) {
                rating1.setRating(Float.parseFloat(String.valueOf(user_rating[19])));
            }
            else {
                rating1.setRating(5);
            }

            btnInc.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (rating1.getRating() == 10) {
                        Toast.makeText(getApplicationContext(), "10점이 최대입니다.", Toast.LENGTH_SHORT).show();
                    }
                    else {
                        rating1.setRating(rating1.getRating()+rating1.getStepSize());
                    }
                }
            });

            btnDec.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (rating1.getRating() == 0.5) {
                        Toast.makeText(getApplicationContext(), "0점은 줄 수 없습니다.", Toast.LENGTH_SHORT).show();
                    }
                    else {
                        rating1.setRating(rating1.getRating()-rating1.getStepSize());
                    }
                }
            });

            btnResult.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    user_rating[19] = Double.valueOf(rating1.getRating());
                    Toast.makeText(getApplicationContext(), "평점: " + rating1.getRating() + "점", Toast.LENGTH_SHORT).show();
                }
            });

            btnreview.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.imdb.com/title/" + imdb_id[19] + "/reviews/?ref_=tt_ql_2"));
                    startActivity(intent);
                }
            });

            imageView1.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    tabHost.setCurrentTab(2);

                    info.setText("");
                    info.append("title: " + title[title_num1] + "\n");
                    info.append("vote average: " + vote_average[title_num1] + "\n");
                    info.append("release date: " + release_date[title_num1] + "\n");
                    info.append("runtime: " + runtime[title_num1] + "\n");
                    info.append("status: " + status[title_num1] + "\n");
                    info.append("original language : " + original_language[title_num1] + "\n");
                    info.append("budget: " + budget[title_num1] + "\n");
                    info.append("revenu: " + revenu[title_num1] + "\n\n");
                    info.append("overview: " +overview[title_num1] + "\n");

                    if (user_rating[title_num1] != 0) {
                        rating1.setRating(Float.parseFloat(String.valueOf(user_rating[title_num1])));
                    }
                    else {
                        rating1.setRating(5);
                    }

                    btnResult.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            user_rating[title_num1] = Double.valueOf(rating1.getRating());
                            Toast.makeText(getApplicationContext(), "평점: " + rating1.getRating() + "점", Toast.LENGTH_SHORT).show();
                        }
                    });

                    btnreview.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.imdb.com/title/" + imdb_id[title_num1] + "/reviews/?ref_=tt_ql_2"));
                            startActivity(intent);
                        }
                    });
                }
            });

            imageView2.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    tabHost.setCurrentTab(2);

                    info.setText("");
                    info.append("title: " + title[title_num2] + "\n");
                    info.append("vote average: " + vote_average[title_num2] + "\n");
                    info.append("release date: " + release_date[title_num2] + "\n");
                    info.append("runtime: " + runtime[title_num2] + "\n");
                    info.append("status: " + status[title_num2] + "\n");
                    info.append("original language : " + original_language[title_num2] + "\n");
                    info.append("budget: " + budget[title_num2] + "\n");
                    info.append("revenu: " + revenu[title_num2] + "\n\n");
                    info.append("overview: " +overview[title_num2] + "\n");

                    if (user_rating[title_num2] != 0) {
                        rating1.setRating(Float.parseFloat(String.valueOf(user_rating[title_num2])));
                    }
                    else {
                        rating1.setRating(5);
                    }

                    btnResult.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            user_rating[title_num2] = Double.valueOf(rating1.getRating());
                            Toast.makeText(getApplicationContext(), "평점: " + rating1.getRating() + "점", Toast.LENGTH_SHORT).show();
                        }
                    });

                    btnreview.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.imdb.com/title/" + imdb_id[title_num2] + "/reviews/?ref_=tt_ql_2"));
                            startActivity(intent);
                        }
                    });
                }
            });

            imageView3.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    tabHost.setCurrentTab(2);

                    info.setText("");
                    info.append("title: " + title[title_num3] + "\n");
                    info.append("vote average: " + vote_average[title_num3] + "\n");
                    info.append("release date: " + release_date[title_num3] + "\n");
                    info.append("runtime: " + runtime[title_num3] + "\n");
                    info.append("status: " + status[title_num3] + "\n");
                    info.append("original language : " + original_language[title_num3] + "\n");
                    info.append("budget: " + budget[title_num3] + "\n");
                    info.append("revenu: " + revenu[title_num3] + "\n\n");
                    info.append("overview: " +overview[title_num3] + "\n");

                    if (user_rating[title_num3] != 0) {
                        rating1.setRating(Float.parseFloat(String.valueOf(user_rating[title_num3])));
                    }
                    else {
                        rating1.setRating(5);
                    }

                    btnResult.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            user_rating[title_num3] = Double.valueOf(rating1.getRating());
                            Toast.makeText(getApplicationContext(), "평점: " + rating1.getRating() + "점", Toast.LENGTH_SHORT).show();
                        }
                    });

                    btnreview.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.imdb.com/title/" + imdb_id[title_num3] + "/reviews/?ref_=tt_ql_2"));
                            startActivity(intent);
                        }
                    });
                }
            });

            imageView4.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    tabHost.setCurrentTab(2);

                    info.setText("");
                    info.append("title: " + title[title_num4] + "\n");
                    info.append("vote average: " + vote_average[title_num4] + "\n");
                    info.append("release date: " + release_date[title_num4] + "\n");
                    info.append("runtime: " + runtime[title_num4] + "\n");
                    info.append("status: " + status[title_num4] + "\n");
                    info.append("original language : " + original_language[title_num4] + "\n");
                    info.append("budget: " + budget[title_num4] + "\n");
                    info.append("revenu: " + revenu[title_num4] + "\n\n");
                    info.append("overview: " +overview[title_num4] + "\n");

                    if (user_rating[title_num4] != 0) {
                        rating1.setRating(Float.parseFloat(String.valueOf(user_rating[title_num4])));
                    }
                    else {
                        rating1.setRating(5);
                    }

                    btnResult.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            user_rating[title_num4] = Double.valueOf(rating1.getRating());
                            Toast.makeText(getApplicationContext(), "평점: " + rating1.getRating() + "점", Toast.LENGTH_SHORT).show();
                        }
                    });

                    btnreview.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.imdb.com/title/" + imdb_id[title_num4] + "/reviews/?ref_=tt_ql_2"));
                            startActivity(intent);
                        }
                    });
                }
            });

            imageView5.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    tabHost.setCurrentTab(2);

                    info.setText("");
                    info.append("title: " + title[title_num5] + "\n");
                    info.append("vote average: " + vote_average[title_num5] + "\n");
                    info.append("release date: " + release_date[title_num5] + "\n");
                    info.append("runtime: " + runtime[title_num5] + "\n");
                    info.append("status: " + status[title_num5] + "\n");
                    info.append("original language : " + original_language[title_num5] + "\n");
                    info.append("budget: " + budget[title_num5] + "\n");
                    info.append("revenu: " + revenu[title_num5] + "\n\n");
                    info.append("overview: " +overview[title_num5] + "\n");

                    if (user_rating[title_num5] != 0) {
                        rating1.setRating(Float.parseFloat(String.valueOf(user_rating[title_num5])));
                    }
                    else {
                        rating1.setRating(5);
                    }

                    btnResult.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            user_rating[title_num5] = Double.valueOf(rating1.getRating());
                            Toast.makeText(getApplicationContext(), "평점: " + rating1.getRating() + "점", Toast.LENGTH_SHORT).show();
                        }
                    });

                    btnreview.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.imdb.com/title/" + imdb_id[title_num5] + "/reviews/?ref_=tt_ql_2"));
                            startActivity(intent);
                        }
                    });
                }
            });

            inputS.close();

        } catch (IOException e) {}
    }
}

