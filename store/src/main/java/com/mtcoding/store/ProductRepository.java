package com.mtcoding.store;

import java.sql.Connection;
import java.sql.ParameterMetaData;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ProductRepository {
    // 데이터 삭제
    public int delete(int id){
        Connection conti = DbConnection.getConnection();

        String sql = "delete from product_tb where id=?";
        try {
            PreparedStatement prest = conti.prepareStatement(sql);
            prest.setInt(1,id);


            int result = prest.executeUpdate();

            return result;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    //product 테이블 데이터 입력
        public int insert(int id, String name, int price, int qty){
        Connection conti = DbConnection.getConnection();

        String sql = "insert into product_tb(id, name, price, qty) values (?,?,?,?)";
        try {
            PreparedStatement prest = conti.prepareStatement(sql);
            prest.setInt(1,id);
            prest.setString(2,name);
            prest.setInt(3,price);
            prest.setInt(4,qty);

            int result = prest.executeUpdate();

            return result;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }
}
