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

// [START firestore_v1_firestoreadmin_field_get]
import com.google.cloud.firestore.v1.FirestoreAdminClient;
import com.google.firestore.admin.v1.Field;
import com.google.firestore.admin.v1.FieldName;
import com.google.firestore.admin.v1.GetFieldRequest;

public class GetField {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String databaseId = "(default)";
    String collectionGroupId = "example-collection-group-id";
    String fieldId = "example-field-id";
    getField(projectId, databaseId, collectionGroupId, fieldId);
  }

  public static void getField(
      String projectId, String databaseId, String collectionGroupId, String fieldId)
      throws Exception {
    // Initialize client that will be closed when the try-with-resources block exits.
    try (FirestoreAdminClient client = FirestoreAdminClient.create()) {
      String name =
          FieldName.of(projectId, databaseId, collectionGroupId, fieldId).toString();
      GetFieldRequest request = GetFieldRequest.newBuilder().setName(name).build();

      Field field = client.getField(request);

      System.out.println("Retrieved field: " + field.getName());
      System.out.println("Index configuration: " + field.getIndexConfig());
    }
  }
}
// [END firestore_v1_firestoreadmin_field_get]