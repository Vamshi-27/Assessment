package com.jdbcex;

public class MainClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StudentDAO d=new StudentDAO();

        d.add(1,"Vamshi","vamshi@gmail.com");
        d.get(1);
        d.getAll();
        d.update(1,"newvamshi@gmail.com");
        d.delete(1);
	}

}
