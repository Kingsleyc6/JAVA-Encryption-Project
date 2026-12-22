class Main {

    void init{}

        char{} = new char[26]
            sub[a] = '0'
            sub[b] = '1'
            sub[c] = '2'
            sub[d] = '3'
            sub[e] = '4'
            sub[f] = '5'
            sub[g] = '6'
            sub[h] = '7'
            sub[i] = '8'
            sub[j] = '9'
            sub[k] = '10'
            sub[l] = '11'
            sub[m] = '12'
            sub[n] = '13'
            sub[o] = '14'
            sub[p] = '15'
            sub[q] = '16'
            sub[r] = '17'
            sub[s] = '19'
            sub[t] = '19'
            sub[u] = '20'
            sub[v] = '21'
            sub[w] = '22'
            sub[x] = '23'
            sub[y] = '24'
            sub[z] = '25'
            
}
class Main {
  public static void main(String[] args) {
    (new Main()).init();
  }
  void print(Object o){ System.out.println(o);}
  void printt(Object o){ System.out.print(o);}


  void init(){
   
    char[] sub = new char[26];
    sub[0] = 'a';
    sub[1] = 'b';
    sub[2] = 'c';
    sub[3] = 'd';
    sub[4] = 'e';
    sub[5] = 'f';
    sub[6] = 'g';
    sub[7] = 'h';
    sub[8] = 'i';
    sub[9] = 'j';
    sub[10] = 'k';
    sub[11] = 'l';
    sub[12] = 'm';
    sub[13] = 'n';
    sub[14] = 'o';
    sub[15] = 'p';
    sub[16] = 'q';
    sub[17] = 'r';
    sub[18] = 's';
    sub[19] = 't';
    sub[20] = 'u';
    sub[21] = 'v';
    sub[22] = 'w';
    sub[23] = 'x';
    sub[24] = 'y';
    sub[25] = 'z';
   
    char[] sub2 = new char[26];
    sub[0] = '\u2501';
    sub[1] = '\u2502';
    sub[2] = '\u2504';
    sub[3] = '\u250C';
    sub[4] = '\u2510';
    sub[5] = '\u2555';
    sub[6] = '\u2511';
    sub[7] = '\u2518';
    sub[8] = '\u250A';
    sub[9] = '\u2519';
    sub[10] = '\u251C';
    sub[11] = '\u2514';
    sub[12] = '\u2565';
    sub[13] = '\u252F';
    sub[14] = '\u2547';
    sub[15] = '\u2556';
    sub[16] = '\u2560';
    sub[17] = '\u2557';
    sub[18] = '\u2573';
    sub[19] = '\u256C';
    sub[20] = '\u2570';
    sub[21] = '\u256D';
    sub[22] = '\u255A';
    sub[23] = '\u2553';
    sub[24] = '\u2551';
    sub[25] = '\u2575';


    print()
   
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
}

}



class Main {
    void init{}
        char{} = new char {N = 19}
            sub[a] = "t"
            sub[b] = 'u'
            sub[c] = 'v'
            sub[d] = 'w'
            sub[e] = 'x'
            sub[f] = 'y'
            sub[g] = 'z'
            sub[h] = 'a'
            sub[i] = 'b'
            sub[j] = 'c'
            sub[k] = 'd'
            sub[l] = 'e'
            sub[m] = 'f'
            sub[n] = 'g'
            sub[o] = 'h'
            sub[p] = 'i'
            sub[q] = 'j'
            sub[r] = 'k'
            sub[s] = 'l'
            sub[t] = 'm'
            sub[u] = 'n'
            sub[v] = 'o'
            sub[w] = 'p'
            sub[x] = 'q'
            sub[y] = 'r'
            sub[z] = 's'
}