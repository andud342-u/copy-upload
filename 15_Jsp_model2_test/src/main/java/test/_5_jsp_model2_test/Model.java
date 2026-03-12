package test._5_jsp_model2_test;

import javax.servlet.http.HttpServletRequest;

public class Model {
    public static void calcAge(HttpServletRequest request) {

//1.값받기
     String age = request.getParameter("age");
     String name = request.getParameter("name");
     String gender = request.getParameter("gender");
     String[] hobby = request.getParameterValues("hobby");


     String hobby2 = "";
        for (String s : hobby) {
            System.out.println(s); // "그냥 하나씩 다 꺼내와!" (훨씬 직관적임)
            hobby2 += s + "/";//+=는 **"기존에 있던 거에 더해서 다시 저장해라"**라는 뜻입니다
        }

     //결과에서 필요한거
        //한번에 뭉쳐서 보내자
        Bean info = new Bean(age,name,gender,hobby2);

        request.setAttribute("information",info);



    }
}
