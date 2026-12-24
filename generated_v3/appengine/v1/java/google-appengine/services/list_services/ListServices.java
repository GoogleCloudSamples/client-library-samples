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

package com.google.appengine.v1;

// [START appengine_v1_services_services_list]
import com.google.api.gax.rpc.ApiException;
import com.google.appengine.v1.ListServicesRequest;
import com.google.appengine.v1.Service;
import com.google.appengine.v1.ServicesClient;
import java.io.IOException;

public class ListServices {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    listServices(projectId);
  }

  public static void listServices(String projectId) throws IOException {
    try (ServicesClient client = ServicesClient.create()) {
      // The parent resource name follows the format 'apps/<project_id>'.
      String parent = "apps/" + projectId;
      ListServicesRequest request = ListServicesRequest.newBuilder().setParent(parent).build();

      for (Service service : client.listServices(request).iterateAll()) {
        System.out.println("Service ID: " + service.getId());
        System.out.println("Service Name: " + service.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListServices request failed for application in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END appengine_v1_services_services_list]