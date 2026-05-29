package com.example.javasber.lw6.timus;

import java.io.*;
import java.util.*;

// Timus 2002. Game Account.
// Простой движок аккаунтов: register / login / logout с проверками.
// Формат: первая строка — N команд, далее N строк команд.
public class T2002 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        Map<String, String> users = new HashMap<>();
        Set<String> logged = new HashSet<>();
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            String op = st.nextToken();
            String login = st.nextToken();
            switch (op) {
                case "register" -> {
                    String pwd = st.nextToken();
                    if (users.containsKey(login)) out.append("fail: user already exists\n");
                    else { users.put(login, pwd); out.append("success: new user added\n"); }
                }
                case "login" -> {
                    String pwd = st.nextToken();
                    if (!users.containsKey(login)) out.append("fail: no such user\n");
                    else if (!users.get(login).equals(pwd)) out.append("fail: incorrect password\n");
                    else if (logged.contains(login)) out.append("fail: already logged in\n");
                    else { logged.add(login); out.append("success: user logged in\n"); }
                }
                case "logout" -> {
                    if (!users.containsKey(login)) out.append("fail: no such user\n");
                    else if (!logged.contains(login)) out.append("fail: already logged out\n");
                    else { logged.remove(login); out.append("success: user logged out\n"); }
                }
                default -> out.append("fail: unknown op\n");
            }
        }
        System.out.print(out);
    }
}
