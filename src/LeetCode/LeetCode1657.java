package LeetCode;


import java.util.*;

public class LeetCode1657 {
    public static boolean closeStrings(String word1, String word2) {
        if(word1.length()!=word2.length()){
            return false;
        }
        char[] chars1 = word1.toCharArray();
        char[] chars2 = word2.toCharArray();

        Arrays.sort(chars1);
        Arrays.sort(chars2);
        if(Arrays.equals(chars1, chars2)){
            return true;
        }
        Map<Character,Integer> mapWord1 = new HashMap<>();
        Map<Character,Integer> mapWord2 = new HashMap<>();
        for(int i=0;i<word1.length();i++){
            mapWord1.put(word1.charAt(i),mapWord1.getOrDefault(word1.charAt(i),0)+1);
        }
        for(int i=0;i<word2.length();i++){
            mapWord2.put(word2.charAt(i),mapWord2.getOrDefault(word2.charAt(i),0)+1);
        }
        char[] word1Char = new char[mapWord1.size()];
        int i=0;
        for(char key:mapWord1.keySet()){
            word1Char[i] = key;
            i++;
        }

        char[] word2Char = new char[mapWord2.size()];
        int j=0;
        for(char key:mapWord2.keySet()){
            word2Char[j] = key;
            j++;
        }

        Arrays.sort(word1Char);
        Arrays.sort(word2Char);

        if(!Arrays.equals(word1Char,word2Char)){
            return false;
        }

        int[] word1Int = new int[mapWord1.size()];
        int k=0;
        for(int value:mapWord1.values()){
            word1Int[k] = value;
            k++;
        }

        int[] word2Int = new int[mapWord2.size()];
        int l=0;
        for(int value:mapWord2.values()){
            word2Int[l] = value;
            l++;
        }
        Arrays.sort(word1Int);
        Arrays.sort(word2Int);
        return Arrays.equals(word1Int, word2Int);
    }
    public static void main(String[] args) {
        String string1 = "sftcfcfcfffffcsfctttttcticscttcfsccctsfissstfctscfctittfcscccitsscfcfcffsfcccccccfcicstffcscfiffffsffifctfscftfifccficfttcttsccccfffcffcfctccftcsfccfcscciscffscffscccffitciftsfcffctsccscitcffsificticcsicssffftcttfficctitcsffsccffiititfstcfsstfcttcccsfftficsfscccfsitcffccctcssccificcsssfctcffsctcccccccsccticctticcstciftsfftccctffcsiccffifiicttcfftifsstscffccifciccsicfttciffftctcfftsccctistcfccifsccssffcfcftffiicfsstcfccfccccsfccifcftffccctssccsisctcciitciciiffcsisticctcccsscsstfcftctftttcisccsstccctciccifcffffccfcffcscccfffficitcftcfscfttttccssticsftfcctiscfscssscftccisiccctitticisfcfccstscfcfffisccftctfcftcciccffcfccffctsfscfscitffifiscccsittsictfscfcfcccsifsfcccsctffsccsicsftficscsfiiccsfcfcsiifcccccccicfiftscssicccfttstcccfcsicctcciicifcccfftcftittstsctcfsffsitcicscficfccttcsticitciccctsciccstsctftcctsscctsfscicfcitciffcfcctcccftsiccscftcfcicfstsisfcscftctcictfcscsffctttiictcttssftscticftfscfsffcfscictctcsfcifftfiiitcficccfscstcstttscsiccticfcficccfcicttfficfctcicfffcsfttstfiitttsifcctcfcssfficfffsitscfcccsctiftitsscticiiftscfisfccccccccfcffccfcttiffsscscccfistccicfccstcicccisfcfcitcccfcfttfstccctfccstsisfcfsctsfscccisftsfsftscctsfssfcctcftcffscfccctfcictfccicfiicfsfccfccccttsicccffccccfctticssfstcccctfftccscfctfftsscscstciftcstscccccsicscsstcfttsfctsccstffffcccccffctcffcsfiisiffcftsstccfcticsicccsscccfsitsiicffcfscficctfcccctcstttcctccficffcccccfsctsctcfttccffccctcfctfscfcissccscfctfcffcccfffsfsficcffcctsfcctsccfcffscccftfttfscfftciictcscftsftttccctcfftccffctccstccffficcftcfccsfcftsfctcfsitcfftitctcffcccsccctfcsctfitcftcfcsftfsfccssctfffcfttffftccccctfcfisfcffccifctcitisfccffsscfccctcsftsisfttcsfffcsisiccscsfftcscccfcfstfcccctficsttfscctftcistcfsicsccttisccffcstcitcscftcsstccccictfftfccsfisttsffssisfsttttscstfccffittfcicicicfscfcficcfscsiffscficcffcccfcsctcctfffscitcccfcctccfccccicsftttffcfsccccctcffttcfcssccftffccccccctiicctcccctctsfffccfcsccftcctfcsiffcttffcfifcfccctftcccsccctcstfcccstsitftcctfctccftfcctittcccfcscffcfsitttctsffsftccifffcccfistffititccfcccccsiscscffcfccfcsfssfttiicfcctsftscccttftfsctfiiststfccsccccfcscscsstcscfcsfccttccttccfcsccccfsfcfcstfccfttciccfcsccscsfctsftsfcscfctctcccssscccsfsccfccftficccffftfftttcscifttcccctisccfftifffscfitfscssccsffttctccctf";
        String string2 = "csctisctsccscciificsiccscfctsfcissfsisfitittcscccifcccsicffcscccccistcccssfsscccssisiitscccsfftstcccsssstfcftssscitcsscciccscfcccicfciticciisssccsccifcicctttiicfsscfffffcfsstfcfcfcccicssccfcccsttccccfscictiicssiscccccsscccfitfscccifffcsscccitccfisftisfccscffciscisscccicfccffcsscsfsficcctiictisiccsiscisscffsissciicfcccccccfiiiscscssfsscfcicititcssssssssicsiiccicticssccccssstfscccscscfsfscscificcsfsssficstccctciiicscicfcsctfsifcccccicsccfcitsssccsicssfsisificstcscccifsifictisscfcciiicfttffscffcfsffcststcicccicicfccfcffscciiissscfciifscsifsctccsfficfcsciiictciccisifcsssssiiiicccsciitffccssssfifftftsccfsictccsicsiccccciscccsifscccfsssiffcctfstfccffsctsiscciscscfftccicccfiffiififtstfsssisfsscctcsttcitsfssisscistscccccifscciciiicfssfscfistftcssccctsfsstctscciicfsicficssicsscsccctsisctfcficftcisffffsssiiitstscsscccsiciscctcsiicsiccscciscfcfsccftstscccsciccistcsctiicsfsctfscitccffcitsticiciicfscsfcctcsctsscccfciiiicsssscsicstiisscttitciiscfstffcciccsiffsctciissfistfcciciicccsffsssfctstffcifscccisffffscccisccfccfccccscccfccsicscscccifcftssssftscicicfccctscstccccicsitsfffstcscsccisifsftccifccftcssicsfisccficsccccccccccssciccsicccfcittccssicstfccssctcfccscscccccicifsitcsccfifsftcsiccsciccccsficscciiscfcscstcciicftstifisfcsicsitcftcsiiftiiffscsticicssctcfcifststccisfctcfsfccssfiicttictcfsffcitccsccccsfscctfcttcsscscctfctsitcisicstfcciiiciscicicffctccficsssiscccfsiscfitsicifcsccicistsffctscccccsscctsiccfiiftcciffscccfcfstfcfscicscccscfccsccscssccssftitsctfctttcitcictstcifscsssstcctcficctsccisstcsittcftctcicfcctitcisssissccscscstsstscccississssfcfccfcissficsffccfcsiffsscfcscsictfcsficiccccsfccfcfsctitcciiiifstisttcfisciscicstcifccfsiitsfcifsfcciiicttsctsticsscifcccsccscccsiccsiccffccscccisisssfsfscccfisccccfciscsffiffcicicccffiitcsscfcfcicccfccfcscccssiccciccfccscfcccsccccscficfffcccfsscsfstcscitiscictcsfcstfcccsfifcsicsicsscsccsfcsfsccicssfsfcciciscfccccscsfsssfccififcicfcttccsiiccicfifstftiffsciitictctciciicctitisiisffccfccsiticccicfcstfccsicccscccfticssttcccfcsccctfscicicisicsctfscfcfsstccsscificsisstscfcctfffsscsscficcsscsfssccficitfccsciiisictiiccftcccfcctfssccifssccctccscsfctccicfcissscctscccccfsiiiccsisticccsciscificsfsffticcscficsicsffcfttfscsfsficsicitssiffcsscfisitcctctttctc";
        System.out.println(closeStrings(string1,string2));
    }
}

