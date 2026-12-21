class Main {
  public static void main(String[] args) {
    (new Main()).init();
  }
  void print(Object o){ System.out.println(o);}
  void printt(Object o){ System.out.print(o);}

  void init(){

    // This example we are substituting vowels
    // with unicode characters
    char[] sub = new char[5];
    sub[0] = 'a';
    sub[1] = 'e';
    sub[2] = 'i';
    sub[3] = 'o';
    sub[4] = 'u';

    char[] sub2 = new char[5];
    sub2[0] = '\u2663';  // Club
    sub2[1] = '\u2660';  // Heart
    sub2[2] = '\u2665';  // Spade
    sub2[3] = '\u2666';  // Diamond
    sub2[4] = '\u2836';  // Bralle symbol

    print(indexOf('e',sub));
    print(indexOf('\u2836',sub2));
    
    String file = Input.readFile("Original.txt");
    String encodedMsg = subEncryption(file,sub,sub2);
    Input.writeFile("Encode.txt",encodedMsg);

    String decodedMsg = subEncryption(encodedMsg, sub2, sub);
    Input.writeFile("Decode.txt", decodedMsg);
    
    
  }

String subEncryption(String s, char[] sub, char[] sub2){
    String bld="";
    char ch ='\0';
    int index=0;
    for(int x=0; x<=s.length()-1; x++){
      ch=s.charAt(x);
      index=indexOf(ch,sub);
      if(index!=-1){
        bld+=sub2[index];
      }
      else{
        bld+=ch;
      }
    }
    return bld;
  }
  
  int indexOf(char ch, char[] arry){
    for(int x=0; x<=arry.length-1; x++){
      if(arry[x]==ch){
        return x;
      }
    }
    return -1;
  }
  int randInt(int lower, int upper){
    int range = upper - lower;
    return (int)(Math.random()*range+lower);
  }

  String Bookencryption(String s, char[] sub, char[] sub2){
  
    String bld="";
    char ch = txt.charAt();
    String ascii=(char)ch;

    
     if(ch == 65){
      return "Apple";
    }
    elseif(ch == 66){
      return "Books";
    }
    elseif(ch ==67){
      return "Cake";
    }
    elseif(ch == 68){
      return "Door";
    }
    elseif(ch ==69){
      return "Engine";
    }
    elseif(ch == 70){
      return "Fiber";
    }
    elseif(ch ==71){
      return "Gas";
    }
    elseif(ch == 72){
      return "Hazard";
    }
    elseif(ch ==73){
      return "Ice";
    }
    elseif(ch == 74){
      return "Jewelry";
    }
    elseif(ch ==75){
      return "Knight";
    }
    elseif(ch ==76){
      return "Lamp";
    }
    elseif(ch ==77){
      return "Monitor";
    }
    elseif(ch ==78){
      return "Nut";
    }
    elseif(ch ==79){
      return "Orange";
    }
    elseif(ch ==80){
      return "Payment";
    }
    elseif(ch ==81){
      return "Queen";
    }
    elseif(ch ==82){
      return "Raise";
    }
    elseif(ch ==83){
      return "Same";
    }
    elseif(ch ==84){
      return "Train";
    }
    elseif(ch ==85){
      return "Umbrella";
    }
    elseif(ch ==86){
      return "Van";
    }
    elseif(ch ==87){
      return "Wash";
    }
    elseif(ch ==88){
      return "Xylophone";
    }
    elseif(ch ==89){
      return "Yoyo";
    }
    elseif(ch ==90){
      return "Zombie";
    }
    if(ch == 97){
      return "apple";
    }
    elseif(ch == 98){
      return "books";
    }
    elseif(ch ==99){
      return "cake";
    }
    elseif(ch == 100){
      return "door";
    }
    elseif(ch ==101){
      return "engine";
    }
    elseif(ch == 102){
      return "fiber";
    }
    elseif(ch ==103){
      return "gas";
    }
    elseif(ch == 104){
      return "hazard";
    }
    elseif(ch ==105){
      return "ice";
    }
    elseif(ch == 106){
      return "jewelry";
    }
    elseif(ch ==107){
      return "knight";
    }
    elseif(ch ==108){
      return "lamp";
    }
    elseif(ch ==109){
      return "monitor";
    }
    elseif(ch ==110){
      return "nut";
    }
    elseif(ch ==111){
      return "orange";
    }
    elseif(ch ==112){
      return "payment";
    }
    elseif(ch ==113){
      return "queen";
    }
    
    elseif(ch ==114){
      return "raise";
    }
    elseif(ch ==115){
      return "same";
    }
    elseif(ch ==116){
      return "train";
    }
    elseif(ch ==117){
      return "umbrella";
    }
    elseif(ch ==118){
      return "van";
    }
    elseif(ch ==119){
      return "wash";
    }
    elseif(ch ==120){
      return "xylophone";
    }
    elseif(ch ==121){
      return "yoyo";
    }
    elseif(ch ==122){
      return "zombie";
    }
    bld+=(int)ascii;
  }
 
 return bld;
}
int ceaser_cipher(String txt){
  String bld = "";
  char ch = txt.charAt();
  String ascii = (char)ch;
  int ascii2 = ascii+=2;
  if(ascii2 > 90){
    ascii2 += 6
  }
  elseif(ascii2 > 122){
  ascii2 -= 56
}
}
String Binaryencryption(String s, char[] sub, char[] sub2){
  
    String bld="";
    char ch = txt.charAt();
    String ascii=(char)ch;

    
     if(ch == 65){
      return "01000001 ";
    }
    elseif(ch == 66){
      return "01000010 ";
    }
    elseif(ch ==67){
      return "01000011 ";
    }
    elseif(ch == 68){
      return "01000100 ";
    }
    elseif(ch ==69){
      return "01000101 ";
    }
    elseif(ch == 70){
      return "01000110 ";
    }
    elseif(ch ==71){
      return "01000111 ";
    }
    elseif(ch == 72){
      return "01001000 ";
    }
    elseif(ch ==73){
      return "01001001 ";
    }
    elseif(ch == 74){
      return "01001010 ";
    }
    elseif(ch ==75){
      return "01001011 ";
    }
    elseif(ch ==76){
      return "01001100 ";
    }
    elseif(ch ==77){
      return "01001101 ";
    }
    elseif(ch ==78){
      return "01001110 ";
    }
    elseif(ch ==79){
      return "01001111 ";
    }
    elseif(ch ==80){
      return "01010000 ";
    }
    elseif(ch ==81){
      return "01010001 ";
    }
    elseif(ch ==82){
      return "01010010 ";
    }
    elseif(ch ==83){
      return "01010011 ";
    }
    elseif(ch ==84){
      return "01010100 ";
    }
    elseif(ch ==85){
      return "01010101 ";
    }
    elseif(ch ==86){
      return "01010110 ";
    }
    elseif(ch ==87){
      return "01010111 ";
    }
    elseif(ch ==88){
      return "01011000 ";
    }
    elseif(ch ==89){
      return "01011001  ";
    }
    elseif(ch ==90){
      return "01011010  ";
    }
    if(ch == 97){
      return "01100001 ";
    }
    elseif(ch == 98){
      return "01100010 ";
    }
    elseif(ch ==99){
      return "01100011 ";
    }
    elseif(ch == 100){
      return "01100100 ";
    }
    elseif(ch ==101){
      return "01100101 ";
    }
    elseif(ch == 102){
      return "01100110 ";
    }
    elseif(ch ==103){
      return "01100111 ";
    }
    elseif(ch == 104){
      return "01101000 ";
    }
    elseif(ch ==105){
      return "01101001 ";
    }
    elseif(ch == 106){
      return "01101010 ";
    }
    elseif(ch ==107){
      return "01101011 ";
    }
    elseif(ch ==108){
      return "01101100 ";
    }
    elseif(ch ==109){
      return "01101101 ";
    }
    elseif(ch ==110){
      return "01101110 ";
    }
    elseif(ch ==111){
      return "01101111 ";
    }
    elseif(ch ==112){
      return "01110000 ";
    }
    elseif(ch ==113){
      return "01110001 ";
    }
    
    elseif(ch ==114){
      return "01110010 ";
    }
    elseif(ch ==115){
      return "01110011 ";
    }
    elseif(ch ==116){
      return "01110100 ";
    }
    elseif(ch ==117){
      return "01110101 ";
    }
    elseif(ch ==118){
      return "01110110 ";
    }
    elseif(ch ==119){
      return "01110111 ";
    }
    elseif(ch ==120){
      return "01111000 ";
    }
    elseif(ch ==121){
      return "01111001 ";
    }
    elseif(ch ==122){
      return "01111010";
    }
    bld+=(int)ascii;
    return bld;
}
//ps cryptography is ceaser cipher because I will forget and cristopher might forget
//cipher for book cipher
//a = apple b = books c = cake d = door e= engine f = fiber g= gas h= hazard i = ice j= jewelry k= knight l= lamp m= monitor n=nut o=orange p=payment q=queen r=raise s=same t=train u=umbrella v=van w=wash x=xylophone y=yoyo z=zombie 
//A = Apple B = Books C = Cake D = Door E = Engine F = Fiber G = Gas H = Hazard I = Ice J = Jewelry K = Knight L = Lamp M = Monitor N = Nut O = Orange P = Payment Q = Queen R = Raise S = Same T = Train U = Umbrella V = Van W = Wash X = Xylophone Y = Yoyo Z = Zombie