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

// [START firestore_v1_firestoreadmin_fields_list]
import com.google.cloud.firestore.v1.FirestoreAdminClient;
import com.google.firestore.admin.v1.Field;
import com.google.firestore.admin.v1.ListFieldsRequest;
import java.io.IOException;

public class ListFields {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String databaseId = "(default)";
    String collectionId = "example-collection-id";
    listFields(projectId, databaseId, collectionId);
  }

  public static void listFields(String projectId, String databaseId, String collectionId)
      throws IOException {
    try (FirestoreAdminClient client = FirestoreAdminClient.create()) {
      // Construct the parent collection group resource path.
      String parent =
          String.format(
              "projects/%s/databases/%s/collectionGroups/%s",
              projectId, databaseId, collectionId);
      // ListFields requires a filter to list overridden field configurations.
      String filter = "indexConfig.usesAncestorConfig:false";

      ListFieldsRequest request =
          ListFieldsRequest.newBuilder()
              .setParent(parent)
              .setFilter(filter)
              .build();

      for (Field field : client.listFields(request).iterateAll()) {
        System.out.println("Field: " + field.getName());
      }
    }
  }
}
// [END firestore_v1_firestoreadmin_fields_list]