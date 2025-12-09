package com.miempresa.demo_maven;

public class PruebaJson {

	public static void main(String[] args) {
		Gson gson = new Gson();
		String json = gson.toJson("Hola mundo");
		System.out.println(json);
	}

}
