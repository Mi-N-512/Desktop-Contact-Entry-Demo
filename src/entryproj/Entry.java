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
public class Entry {
    private String name,cellno;

    public Entry(String n, String c) {
        name = n;
        cellno = c;
        
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        name = name;
    }

    public String getCellno() {
        return cellno;
    }

    public void setCellno(String cellno) {
        cellno = cellno;
    }

    @Override
    public String toString() {
        return name + addSpaces(name,14) + cellno;
    }
    
    protected String addSpaces(String s, int width){
        String temp = "";
        for (int i = 0; i < width - s.length(); i++) {
            temp = temp+ " ";
        }
        return temp;
    }
    //pg 55/54
}
