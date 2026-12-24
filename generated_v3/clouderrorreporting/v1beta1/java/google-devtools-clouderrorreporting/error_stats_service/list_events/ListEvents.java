// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package com.google.cloud.clouderrorreporting.v1beta1;

// [START clouderrorreporting_v1beta1_errorstatsservice_events_list]
import com.google.devtools.clouderrorreporting.v1beta1.ErrorEvent;
import com.google.devtools.clouderrorreporting.v1beta1.ErrorStatsServiceClient;
import com.google.devtools.clouderrorreporting.v1beta1.ListEventsRequest;
import com.google.devtools.clouderrorreporting.v1beta1.ProjectName;
import java.io.IOException;

public class ListEvents {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String groupId = "example-group-id";
    listEvents(projectId, groupId);
  }

  public static void listEvents(String projectId, String groupId) throws IOException {
    try (ErrorStatsServiceClient client = ErrorStatsServiceClient.create()) {
      String projectName = ProjectName.of(projectId).toString();

      ListEventsRequest request =
          ListEventsRequest.newBuilder()
              .setProjectName(projectName)
              .setGroupId(groupId)
              .build();

      for (ErrorEvent event : client.listEvents(request).iterateAll()) {
        System.out.println("Event message: " + event.getMessage());
        System.out.println("Event time: " + event.getEventTime());
      }
    }
  }
}
// [END clouderrorreporting_v1beta1_errorstatsservice_events_list]