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

package com.google.cloud.firestore.v1;

// [START firestore_v1_firestoreadmin_databases_list]
import com.google.cloud.firestore.v1.FirestoreAdminClient;
import com.google.firestore.admin.v1.Database;
import com.google.firestore.admin.v1.ListDatabasesRequest;
import com.google.firestore.admin.v1.ListDatabasesResponse;

public class ListDatabases {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    listDatabases(projectId);
  }

  public static void listDatabases(String projectId) throws Exception {
    String parent = String.format("projects/%s", projectId);
    try (FirestoreAdminClient client = FirestoreAdminClient.create()) {
      ListDatabasesRequest request =
          ListDatabasesRequest.newBuilder().setParent(parent).build();
      ListDatabasesResponse response = client.listDatabases(request);
      for (Database database : response.getDatabasesList()) {
        System.out.println("Database: " + database.getName());
      }
    }
  }
}
// [END firestore_v1_firestoreadmin_databases_list]