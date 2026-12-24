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

package com.google.cloud.sql.v1beta4;

// [START sqladmin_v1beta4_sqlinstancesservice_list]
import com.google.cloud.sql.v1beta4.DatabaseInstance;
import com.google.cloud.sql.v1beta4.InstancesListResponse;
import com.google.cloud.sql.v1beta4.SqlInstancesListRequest;
import com.google.cloud.sql.v1beta4.SqlInstancesServiceClient;
import com.google.cloud.sql.v1beta4.SqlInstancesServiceSettings;
import java.io.IOException;

public class List {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    list(projectId);
  }

  public static void list(String projectId) throws IOException {
    // Initialize the Cloud SQL Admin client with Application Default Credentials and HTTP/JSON transport.
    SqlInstancesServiceSettings settings =
        SqlInstancesServiceSettings.newHttpJsonBuilder().build();
    try (SqlInstancesServiceClient client = SqlInstancesServiceClient.create(settings)) {
      SqlInstancesListRequest request =
          SqlInstancesListRequest.newBuilder()
              .setProject(projectId)
              .build();

      InstancesListResponse response = client.list(request);
      for (DatabaseInstance instance : response.getItemsList()) {
        System.out.println("Instance name: " + instance.getName());
      }
    }
  }
}
// [END sqladmin_v1beta4_sqlinstancesservice_list]