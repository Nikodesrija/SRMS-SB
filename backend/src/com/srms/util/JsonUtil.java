package com.srms.util;

import com.srms.model.Student;
import java.util.List;

public class JsonUtil {

    public static String convertToJson(List<Student> students){

        StringBuilder json=new StringBuilder();

        json.append("[");

        for(int i=0;i<students.size();i++){

            json.append(students.get(i).toString());

            if(i<students.size()-1){
                json.append(",");
            }
        }

        json.append("]");

        return json.toString();
    }

    // Generic toJson method for any list
    public static String toJson(List<?> list) {
        StringBuilder json = new StringBuilder();
        json.append("[");
        
        for (int i = 0; i < list.size(); i++) {
            json.append(list.get(i).toString());
            if (i < list.size() - 1) {
                json.append(",");
            }
        }
        
        json.append("]");
        return json.toString();
    }
}