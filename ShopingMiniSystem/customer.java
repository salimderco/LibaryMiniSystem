public class customer extends User {
private String name ;
private String adress ;
private String email ;
private int phnum ;
public customer (String username ,String password ,String name ,String adress ,String eamil ,int phnum ){
super(username ,password );
this.name =name ;
this.adress =adress ;
this.email=email ;
this.phnum=phnum ;}
@Override 
public String getUsername(){
return username ;}
@Override
public String getPassword(){
return password ;}
public void setname (String name ){
this.name =name ;
}
public void setadress (String adress ){
this.adress =adress ;
}
public void setemail (String email ){
this.email=email ;
}
public void setphnum (int phnum ){
this.phnum=phnum ;
}
public String getname (){
return name ;
}
public String getadress (){
return adress ;
}
public String getemail (){
return email ;
}
public int getphnum (){
return phnum ;
}
}