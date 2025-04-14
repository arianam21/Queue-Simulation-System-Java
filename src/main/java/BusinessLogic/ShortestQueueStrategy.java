package BusinessLogic;

import Model.Server;
import Model.Task;

import java.util.List;

public class ShortestQueueStrategy implements Strategy {
    public void addTask(List<Server> servers, Task task)
    {
        if(servers.isEmpty())
            return;
        Server chosenServer = servers.get(0);
        int minSize= chosenServer.getTaskCount();
        for(Server server : servers)
        {
            if(server.getTaskCount() < minSize)
            {
                minSize = server.getTaskCount();
                chosenServer = server;
            }
        }
        chosenServer.addTask(task);
    }
}
