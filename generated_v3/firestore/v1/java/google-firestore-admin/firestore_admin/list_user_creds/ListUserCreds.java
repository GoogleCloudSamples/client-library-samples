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

// [START firestore_v1_firestoreadmin_usercreds_list]
import com.google.firestore.admin.v1.ListUserCredsResponse;
import com.google.firestore.admin.v1.UserCreds;

public class ListUserCreds {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String databaseId = "(default)";
    listUserCreds(projectId, databaseId);
  }

  /** Lists all user credentials in a Firestore database. */
  public static void listUserCreds(String projectId, String databaseId) throws Exception {
    try (FirestoreAdminClient client = FirestoreAdminClient.create()) {
      String parent = String.format("projects/%s/databases/%s", projectId, databaseId);
      ListUserCredsResponse response = client.listUserCreds(parent);
      for (UserCreds userCreds : response.getUserCredsList()) {
        System.out.println("Create Time: " + userCreds.getCreateTime());
        System.out.println("Name: " + userCreds.getName());
        System.out.println("State: " + userCreds.getState());
      }
    }
  }
}
// [END firestore_v1_firestoreadmin_usercreds_list]