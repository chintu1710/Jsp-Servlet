package com.rays.controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/HelloServlet")
public class HelloServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) // call when HTTP's GET request
			throws ServletException, IOException {

		System.out.println("this is do get method");

	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) // call when HTTP's POST request
			throws ServletException, IOException {

		System.out.println("this is do post method");

	}

}
