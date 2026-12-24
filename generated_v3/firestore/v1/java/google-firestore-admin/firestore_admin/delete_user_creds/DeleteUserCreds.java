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

// [START firestore_v1_firestoreadmin_usercreds_delete]
import java.io.IOException;

public class DeleteUserCreds {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String databaseId = "example-database-id";
    String userCredsId = "example-user-creds-id";
    deleteUserCreds(projectId, databaseId, userCredsId);
  }

  /** Deletes user credentials from a Firestore database. */
  public static void deleteUserCreds(String projectId, String databaseId, String userCredsId)
      throws IOException {
    String name =
        String.format("projects/%s/databases/%s/userCreds/%s", projectId, databaseId, userCredsId);
    try (FirestoreAdminClient client = FirestoreAdminClient.create()) {
      client.deleteUserCreds(name);
      System.out.println("Deleted user credentials: " + name);
    }
  }
}
// [END firestore_v1_firestoreadmin_usercreds_delete]