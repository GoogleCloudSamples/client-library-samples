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

// [START firestore_v1_firestoreadmin_index_get]
import com.google.cloud.firestore.v1.FirestoreAdminClient;
import com.google.firestore.admin.v1.Index;
import com.google.firestore.admin.v1.IndexName;
import java.io.IOException;

public class GetIndex {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String databaseId = "(default)";
    String collectionGroupId = "example-collection-group-id";
    String indexId = "example-index-id";
    getIndex(projectId, databaseId, collectionGroupId, indexId);
  }

  public static void getIndex(
      String projectId, String databaseId, String collectionGroupId, String indexId)
      throws IOException {
    String name = IndexName.of(projectId, databaseId, collectionGroupId, indexId).toString();

    try (FirestoreAdminClient client = FirestoreAdminClient.create()) {
      Index index = client.getIndex(name);

      System.out.println("Index name: " + index.getName());
      System.out.println("Query scope: " + index.getQueryScope());
      System.out.println("State: " + index.getState());
    }
  }
}
// [END firestore_v1_firestoreadmin_index_get]