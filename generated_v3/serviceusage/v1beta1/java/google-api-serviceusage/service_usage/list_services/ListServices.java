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

package com.google.api.serviceusage.v1beta1;

// [START serviceusage_v1beta1_serviceusage_services_list]
import com.google.api.gax.rpc.ApiException;
import com.google.api.serviceusage.v1beta1.ListServicesRequest;
import com.google.api.serviceusage.v1beta1.Service;
import com.google.api.serviceusage.v1beta1.ServiceUsageClient;

public class ListServices {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    listServices(projectId);
  }

  public static void listServices(String projectId) throws Exception {
    // Initialize the client in a try-with-resources statement to handle automatic resource cleanup.
    try (ServiceUsageClient client = ServiceUsageClient.create()) {
      String parent = "projects/" + projectId;

      ListServicesRequest request =
          ListServicesRequest.newBuilder()
              .setParent(parent)
              .setFilter("state:ENABLED")
              .build();

      // Retrieve and print all enabled services associated with the project.
      for (Service service : client.listServices(request).iterateAll()) {
        System.out.println("Service: " + service.getName());
        System.out.println("State: " + service.getState());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListServices request failed for project " + projectId + ": " + e.getMessage());
    }
  }
}
// [END serviceusage_v1beta1_serviceusage_services_list]