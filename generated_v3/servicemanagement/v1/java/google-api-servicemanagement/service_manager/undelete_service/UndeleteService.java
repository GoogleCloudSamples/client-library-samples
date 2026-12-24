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

// [START servicemanagement_v1_servicemanager_undelete_service]
import com.google.api.gax.longrunning.OperationFuture;
import com.google.api.servicemanagement.v1.OperationMetadata;
import com.google.api.servicemanagement.v1.UndeleteServiceResponse;
import com.google.cloud.api.servicemanagement.v1.ServiceManagerClient;
import java.util.concurrent.TimeUnit;

public class UndeleteService {

  public static void main(String[] args) throws Exception {
    String serviceName = "example-service-name";
    undeleteService(serviceName);
  }

  public static void undeleteService(String serviceName) throws Exception {
    try (ServiceManagerClient client = ServiceManagerClient.create()) {
      // Wait for the long-running undelete operation to complete.
      OperationFuture<UndeleteServiceResponse, OperationMetadata> future =
          client.undeleteServiceAsync(serviceName);
      UndeleteServiceResponse response = future.get(5, TimeUnit.MINUTES);
      System.out.printf("Undeleted service: %s%n", response.getService().getServiceName());
    }
  }
}
// [END servicemanagement_v1_servicemanager_undelete_service]