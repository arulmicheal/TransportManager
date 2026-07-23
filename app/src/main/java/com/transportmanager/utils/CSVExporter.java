package com.transportmanager.utils;

import com.transportmanager.models.Member;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class CSVExporter {
    public static boolean exportMembersToCSV(List<Member> members, File file) {
        try (FileWriter writer = new FileWriter(file)) {
            writer.append("ID,Name,Phone,Address,Joining Date\n");
            for (Member member : members) {
                writer.append(String.valueOf(member.getId())).append(",")
                      .append(member.getName()).append(",")
                      .append(member.getPhone()).append(",")
                      .append(member.getAddress()).append(",")
                      .append(member.getJoiningDate()).append("\n");
            }
            writer.flush();
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }
}
