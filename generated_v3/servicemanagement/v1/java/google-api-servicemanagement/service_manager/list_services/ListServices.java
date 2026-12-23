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

package com.google.cloud.servicemanagement.v1;

// [START servicemanagement_v1_servicemanager_services_list]
import com.google.api.servicemanagement.v1.ListServicesRequest;
import com.google.api.servicemanagement.v1.ManagedService;
import com.google.cloud.api.servicemanagement.v1.ServiceManagerClient;
import java.io.IOException;

public class ListServices {

  public static void main(String[] args) throws IOException {
    // Set the project ID before running the sample.
    String producerProjectId = "example-project-id";
    listServices(producerProjectId);
  }

  // Lists services managed by Service Management for the specified project.
  public static void listServices(String producerProjectId) throws IOException {
    try (ServiceManagerClient client = ServiceManagerClient.create()) {
      ListServicesRequest request =
          ListServicesRequest.newBuilder()
              .setProducerProjectId(producerProjectId)
              .build();

      for (ManagedService service : client.listServices(request).iterateAll()) {
        System.out.println("Service name: " + service.getServiceName());
        System.out.println("Producer project ID: " + service.getProducerProjectId());
      }
    }
  }
}
// [END servicemanagement_v1_servicemanager_services_list]