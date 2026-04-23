class TextStats{
	int vowel = 0;
    int cons = 0;
	void countVC(String str){
		str = str.toLowerCase();
		
		 int vowel =0;
		 int cons = 0;
		
		for (int i=0; i< str.length(); i++){
			char ch = str.charAt(i);
			if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
				vowel++;
			}
			else 
				cons++;
		}
	}
}
class WordJudge extends TextStats{
	void CheckWord(String str){
		countVC(str);
		if(Math.abs(vowel - cons) <= 1){
			System.out.println("Balanced word");
		}
		else
			System.out.println("Not Balanced");
	}
}
public class Main2{
	public static void main (String args[]){
		WordJudge o = new WordJudge();
		o.CheckWord("Apple");
		o.CheckWord("Sky");
	}
}
	