package com.api.jiraApi.files;

public class Payload {
    public static String createIssue(){
        return "{\n" +
                "    \"fields\": {\n" +
                "       \"project\": {\n" +
                "          \"key\": \"SCRUM\"\n" +
                "       },\n" +
                "       \"summary\": \"HyperLinks are not working through Automation\",\n" +
                "       \"description\": {\n" +
                "          \"type\": \"doc\",\n" +
                "          \"version\": 1,\n" +
                "          \"content\": [\n" +
                "             {\n" +
                "                \"type\": \"paragraph\",\n" +
                "                \"content\": [\n" +
                "                   {\n" +
                "                      \"text\": \"Creating an issue using project keys and issue type names via REST API using Automation\",\n" +
                "                      \"type\": \"text\"\n" +
                "                   }\n" +
                "                ]\n" +
                "             }\n" +
                "          ]\n" +
                "       },\n" +
                "       \"issuetype\": {\n" +
                "          \"name\": \"Bug\"\n" +
                "       }\n" +
                "   }\n" +
                "}\n";
    }
}
