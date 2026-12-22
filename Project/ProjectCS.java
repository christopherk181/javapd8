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
      bld+= "Apple";
    }
    elseif(ch == 66){
      bld+= "Books";
    }
    elseif(ch ==67){
      bld+= "Cake";
    }
    elseif(ch == 68){
      bld+= "Door";
    }
    elseif(ch ==69){
      bld+= "Engine";
    }
    elseif(ch == 70){
      bld+= "Fiber";
    }
    elseif(ch ==71){
      bld+= "Gas";
    }
    elseif(ch == 72){
      bld+= "Hazard";
    }
    elseif(ch ==73){
      bld+= "Ice";
    }
    elseif(ch == 74){
      bld+= "Jewelry";
    }
    elseif(ch ==75){
      bld+= "Knight";
    }
    elseif(ch ==76){
      bld+= "Lamp";
    }
    elseif(ch ==77){
      bld+= "Monitor";
    }
    elseif(ch ==78){
      bld+= "Nut";
    }
    elseif(ch ==79){
      bld+= "Orange";
    }
    elseif(ch ==80){
      bld+= "Payment";
    }
    elseif(ch ==81){
      bld+= "Queen";
    }
    elseif(ch ==82){
      bld+= "Raise";
    }
    elseif(ch ==83){
      bld+= "Same";
    }
    elseif(ch ==84){
      bld+= "Train";
    }
    elseif(ch ==85){
      bld+= "Umbrella";
    }
    elseif(ch ==86){
      bld+= "Van";
    }
    elseif(ch ==87){
      bld+= "Wash";
    }
    elseif(ch ==88){
      bld+= "Xylophone";
    }
    elseif(ch ==89){
      bld+= "Yoyo";
    }
    elseif(ch ==90){
      bld+= "Zombie";
    }
    if(ch == 97){
      bld+= "apple";
    }
    elseif(ch == 98){
      bld+= "books";
    }
    elseif(ch ==99){
      bld+= "cake";
    }
    elseif(ch == 100){
      bld+= "door";
    }
    elseif(ch ==101){
      bld+= "engine";
    }
    elseif(ch == 102){
      bld+= "fiber";
    }
    elseif(ch ==103){
      bld+= "gas";
    }
    elseif(ch == 104){
      bld+= "hazard";
    }
    elseif(ch ==105){
      bld+= "ice";
    }
    elseif(ch == 106){
      bld+= "jewelry";
    }
    elseif(ch ==107){
      bld+= "knight";
    }
    elseif(ch ==108){
      bld+= "lamp";
    }
    elseif(ch ==109){
      bld+= "monitor";
    }
    elseif(ch ==110){
      bld+= "nut";
    }
    elseif(ch ==111){
      bld+= "orange";
    }
    elseif(ch ==112){
      bld+= "payment";
    }
    elseif(ch ==113){
      bld+= "queen";
    }
    
    elseif(ch ==114){
      bld+= "raise";
    }
    elseif(ch ==115){
      bld+= "same";
    }
    elseif(ch ==116){
      bld+= "train";
    }
    elseif(ch ==117){
      bld+= "umbrella";
    }
    elseif(ch ==118){
      bld+= "van";
    }
    elseif(ch ==119){
      bld+= "wash";
    }
    elseif(ch ==120){
      bld+= "xylophone";
    }
    elseif(ch ==121){
      bld+= "yoyo";
    }
    elseif(ch ==122){
      bld+= "zombie";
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
    bld+= (int)ascii2;
  }
  elseif(ascii2 > 122){
  ascii2 -= 56
  bld+= (int)ascii2;
}

 
  return build;
}
String Binaryencryption(String s, char[] sub, char[] sub2){
  
    String bld="";
    char ch = txt.charAt();
    String ascii=(char)ch;

    
     if(ch == 65){
      bld+= "01000001 ";
    }
    elseif(ch == 66){
      bld+= "01000010 ";
    }
    elseif(ch ==67){
      bld+= "01000011 ";
    }
    elseif(ch == 68){
      bld+= "01000100 ";
    }
    elseif(ch ==69){
      bld+= "01000101 ";
    }
    elseif(ch == 70){
      bld+= "01000110 ";
    }
    elseif(ch ==71){
      bld+= "01000111 ";
    }
    elseif(ch == 72){
      bld+= "01001000 ";
    }
    elseif(ch ==73){
      bld+= "01001001 ";
    }
    elseif(ch == 74){
      bld+= "01001010 ";
    }
    elseif(ch ==75){
      bld+= "01001011 ";
    }
    elseif(ch ==76){
      bld+= "01001100 ";
    }
    elseif(ch ==77){
      bld+= "01001101 ";
    }
    elseif(ch ==78){
      bld+= "01001110 ";
    }
    elseif(ch ==79){
      bld+= "01001111 ";
    }
    elseif(ch ==80){
      bld+= "01010000 ";
    }
    elseif(ch ==81){
      bld+= "01010001 ";
    }
    elseif(ch ==82){
      bld+= "01010010 ";
    }
    elseif(ch ==83){
      bld+= "01010011 ";
    }
    elseif(ch ==84){
      bld+= "01010100 ";
    }
    elseif(ch ==85){
      bld+= "01010101 ";
    }
    elseif(ch ==86){
      bld+= "01010110 ";
    }
    elseif(ch ==87){
      bld+= "01010111 ";
    }
    elseif(ch ==88){
      bld+= "01011000 ";
    }
    elseif(ch ==89){
      bld+= "01011001  ";
    }
    elseif(ch ==90){
      bld+= "01011010  ";
    }
    if(ch == 97){
      bld+= "01100001 ";
    }
    elseif(ch == 98){
      bld+= "01100010 ";
    }
    elseif(ch ==99){
      bld+= "01100011 ";
    }
    elseif(ch == 100){
      bld+= "01100100 ";
    }
    elseif(ch ==101){
      bld+= "01100101 ";
    }
    elseif(ch == 102){
      bld+= "01100110 ";
    }
    elseif(ch ==103){
      bld+= "01100111 ";
    }
    elseif(ch == 104){
      bld+= "01101000 ";
    }
    elseif(ch ==105){
      bld+= "01101001 ";
    }
    elseif(ch == 106){
      bld+= "01101010 ";
    }
    elseif(ch ==107){
      bld+= "01101011 ";
    }
    elseif(ch ==108){
      bld+= "01101100 ";
    }
    elseif(ch ==109){
      bld+= "01101101 ";
    }
    elseif(ch ==110){
      bld+= "01101110 ";
    }
    elseif(ch ==111){
      bld+= "01101111 ";
    }
    elseif(ch ==112){
      bld+= "01110000 ";
    }
    elseif(ch ==113){
      bld+= "01110001 ";
    }
    elseif(ch ==114){
      bld+= "01110010 ";
    }
    elseif(ch ==115){
      bld+= "01110011 ";
    }
    elseif(ch ==116){
      bld+= "01110100 ";
    }
    elseif(ch ==117){
      bld+= "01110101 ";
    }
    elseif(ch ==118){
      bld+= "01110110 ";
    }
    elseif(ch ==119){
      bld+= "01110111 ";
    }
    elseif(ch ==120){
      bld+= "01111000 ";
    }
    elseif(ch ==121){
      bld+= "01111001 ";
    }
    elseif(ch ==122){
      bld+= "01111010";
    }
    bld+=(int)ascii;
    return bld;
}
//ps cryptography is ceaser cipher because I will forget and cristopher might forget
//cipher for book cipher
//a = apple b = books c = cake d = door e= engine f = fiber g= gas h= hazard i = ice j= jewelry k= knight l= lamp m= monitor n=nut o=orange p=payment q=queen r=raise s=same t=train u=umbrella v=van w=wash x=xylophone y=yoyo z=zombie 
//A = Apple B = Books C = Cake D = Door E = Engine F = Fiber G = Gas H = Hazard I = Ice J = Jewelry K = Knight L = Lamp M = Monitor N = Nut O = Orange P = Payment Q = Queen R = Raise S = Same T = Train U = Umbrella V = Van W = Wash X = Xylophone Y = Yoyo Z = Zombie