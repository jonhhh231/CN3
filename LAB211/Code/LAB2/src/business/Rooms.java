/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package business;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.HashMap;
import model.Room;

/**
 *
 * @author dat
 */
public class Rooms extends HashMap<String, Room> 
implements Workable<Room>{

    private final String pathFile;

    /**
     * khai báo đường dẫn file để đọc dữ liệu của Rooms
     */
    public Rooms() {
        this.pathFile = "./Active_Room_List.txt";
    }

    /**
     * hàm chuyển đoạn văn bản được đọc từ file vào object
     * hàm này sẽ loại bỏ những chuỗi văn bản nào không chứa đủ thông tin cần thiết cho 1 Room
     * @param tam đoạn văn bản cần được chuyển thành object
     * @return 
     */
    public Room dataToObject(String tam){
        String [] temp= tam.split(";");
        Room room;
        if(temp.length<6){
            return null;
        } else {
             room = new Room(temp[0], temp[1], temp[2], Double.parseDouble(temp[3].replaceAll("\\s+","")),Integer.parseInt(temp[4].replaceAll("\\s+","")),temp[5]);
        }
        return room;
    }
    
    /**
     * hàm đọc văn bản từ file đưa đoạn văn bản vào object và đếm xem có bao nhiêu trường hợp thành công và thất bại
     * sau đó xuất ra màng hình số lượng thành công và thất bại của mỗi loại
     */
    public void readFromFile(){
        File file = new File(pathFile);
        int countTrue=0;
        int countFalse=0;
        if(!file.exists()){
            System.out.println("File \"Active_Room_List.txt\" is not exist!");
            return ;
        }
        try(FileReader fr = new FileReader(pathFile); BufferedReader br = new BufferedReader(fr);){
            String line="";
            this.clear(); // xóa dữ liệu trong hashset nếu có tổn tại
            while((line=br.readLine())!=null){
//                addNew(dataToObject(line));
                if(addNew(dataToObject(line))){
                    countTrue++;
                } else {
                    countFalse++;
                }
            }
        }catch(Exception e){
            System.out.println("Cannot read file");
            e.printStackTrace();
        }
        System.out.println("\n"+countTrue+" rooms successfully added");
        System.out.println(countFalse+" entries false\n");
    }
    
    /**
     * hàm dùng để thêm room mới vào danh sách 
     * nếu room duplicate, roomrate hoặc roomcapacity không thỏa điều kiện thì return false và không thêm
     * thêm room vào hashmap nếu thỏa các điểu kiện trên
     * @param room
     * @return 
     */
    public boolean addNew (Room room){
        if(room==null){
            return false;
        }
        if(searchByID(room.getRoomID())!=null || room.getRoomRate()<0 || room.getRoomCapacity()<0){
            return false;
        }else {
            this.put(room.getRoomID(), room);
            return true;
        }
    }
    
    /**
     * hàm xuất ra màng hình tất cả room chứa trong hashmap
     */
    public void showAll(){
        for (Room value : this.values()) {
            System.out.println(value);
        }
        
    }
    
    /**
     * hàm search room bằng ID 
     * @param ID ID room cần tìm
     * @return null nếu không tìm thấy ngược lại room nếu tìm thấy
     */
    @Override
    public Room searchByID(String ID){
        if(this.containsKey(ID.toUpperCase())){
            return this.get(ID.toUpperCase());
        } else {
            return null;
        }
    }
}
