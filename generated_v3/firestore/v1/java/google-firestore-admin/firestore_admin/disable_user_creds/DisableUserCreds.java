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

// [START firestore_v1_firestoreadmin_disable_user_creds]
import com.google.cloud.firestore.v1.FirestoreAdminClient;
import java.io.IOException;

public class DisableUserCreds {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String databaseId = "example-database-id";
    String userCredsId = "example-user-creds-id";
    disableUserCreds(projectId, databaseId, userCredsId);
  }

  public static void disableUserCreds(String projectId, String databaseId, String userCredsId)
      throws IOException {
    try (FirestoreAdminClient client = FirestoreAdminClient.create()) {
      String name =
          String.format(
              "projects/%s/databases/%s/userCreds/%s", projectId, databaseId, userCredsId);

      client.disableUserCreds(name);
      System.out.println("Disabled user credentials: " + name);
    }
  }
}
// [END firestore_v1_firestoreadmin_disable_user_creds]