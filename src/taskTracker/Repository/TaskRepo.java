package taskTracker.Repository;

import taskTracker.model.Task;

import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class TaskRepo {
    //add task
    Connection conn;
    public TaskRepo(Connection conn){
        this.conn = conn;
    }
    public void insertTask(Task t){
        try {
            PreparedStatement st = conn.prepareStatement("INSERT INTO task(name,description,status,created_at,updated_at) VALUES (?,?,?,?,?)");
            st.setString(1,t.getName());
            st.setString(2,t.getDescription());
            st.setString(3,t.getStatus());
            st.setString(4,t.getCreatedAt());
            st.setString(5, t.getUpdatedAt());
            st.executeUpdate();
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }

    public Task selectTaskById(int taskId) throws SQLException {
        String sql = "SELECT id,name,description,status,created_at,updated_at FROM task WHERE id = ?";
        Task t = null;
        try {
            PreparedStatement st = conn.prepareStatement(sql);
            st.setInt(1,taskId);
            ResultSet rs = st.executeQuery();
            if(rs.next()){
                int id = rs.getInt("id");
                String desc = rs.getString("description");
                String name = rs.getString("name");
                String status = rs.getString("status");
                String created_at= rs.getString("created_at");
                String updated_at = rs.getString("updated_at");
                 t = new Task(desc,name,id,status,created_at,updated_at);
                t.setId(id);
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return t;
    }

    public int removeTask(int taskId){
        String sql = "DELETE FROM task WHERE id = ?";
        int rowsDeleted = 0;
        try {
            PreparedStatement st = conn.prepareStatement(sql);
            st.setInt(1,taskId);
             rowsDeleted = st.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
         return rowsDeleted;
    }

    public ArrayList<Task> selectAllTasks(){
        ArrayList<Task> tasks = new ArrayList<>();
        String sql = "SELECT * FROM task";
        try {
            PreparedStatement st = conn.prepareStatement(sql);
            ResultSet rs = st.executeQuery();
            while(rs.next()){
                int id = rs.getInt("id");
                String desc = rs.getString("description");
                String name = rs.getString("name");
                String status = rs.getString("status");
                String created_at= rs.getString("created_at");
                String updated_at = rs.getString("updated_at");
                Task t = new Task(desc,name,id,status,created_at,updated_at);
                t.setId(id);
                tasks.add((t));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return tasks;
    }

    public void updateTask(int id,Task newTask) throws SQLException {
        Task task = selectTaskById(id);
        if(task!=null){
            try{
                String sql = "UPDATE task SET name = ?,description = ?,updated_at=? WHERE id = ?";
                PreparedStatement st = conn.prepareStatement(sql);
                st.setInt(4,id);
                st.setString(1,newTask.getName());
                st.setString(2,newTask.getDescription());
                st.setString(3,newTask.getUpdatedAt());
                int rowsUpdated = st.executeUpdate();
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }


        }
    }
}
