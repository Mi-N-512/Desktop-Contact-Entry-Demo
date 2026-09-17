/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package entryproj;

/**
 *
 * @author Contributor
 */
public class EmailEntry extends Entry
//cry when no constutor
{
    private String email;

    public EmailEntry(String n, String c, String e) {
        super(n, c);
        email=e;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return super.toString() + addSpaces(getCellno(),15) + email; 
    }
    
    
}
