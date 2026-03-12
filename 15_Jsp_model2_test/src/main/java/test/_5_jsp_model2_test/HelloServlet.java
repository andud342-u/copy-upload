package test._5_jsp_model2_test;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;


//   Model2 방식 (MVC 패턴) 방식으로 구현
//
//값 뭉쳐 보내기
//
//        결과페이지
//
//회원 정보 확인 -
//      이름 : ㅇㅇ
//      나이 : ㅇㅇ
//      성별 : ㅇㅇ
//      관심사 : ㅇㅇ / ㅇㅇ / ㅇㅇ
@WebServlet(name = "helloServlet", value = "/hello-servlet")
public class HelloServlet extends HttpServlet {
    private String message;



    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        Model.calcAge(request);
        //모델에서 갔다가 왔을때 어디로 보내냐는 식이 아래식
        request.getRequestDispatcher("output.jsp").forward(request,response);

    }

    public void destroy() {

    }
}