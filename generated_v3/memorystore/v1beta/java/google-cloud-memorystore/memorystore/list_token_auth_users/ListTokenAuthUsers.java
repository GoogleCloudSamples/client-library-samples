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

package com.google.cloud.memorystore.v1beta;

// [START memorystore_v1beta_memorystore_tokenauthusers_list]
import com.google.cloud.memorystore.v1beta.ListTokenAuthUsersRequest;
import com.google.cloud.memorystore.v1beta.MemorystoreClient;
import com.google.cloud.memorystore.v1beta.TokenAuthUser;
import java.io.IOException;

public class ListTokenAuthUsers {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String instanceId = "example-instance-id";
    listTokenAuthUsers(projectId, locationId, instanceId);
  }

  /** Lists token auth users for a Memorystore instance. */
  public static void listTokenAuthUsers(String projectId, String locationId, String instanceId)
      throws IOException {
    try (MemorystoreClient client = MemorystoreClient.create()) {
      String parent =
          String.format("projects/%s/locations/%s/instances/%s", projectId, locationId, instanceId);
      ListTokenAuthUsersRequest request =
          ListTokenAuthUsersRequest.newBuilder().setParent(parent).build();
      for (TokenAuthUser user : client.listTokenAuthUsers(request).iterateAll()) {
        System.out.println("Name: " + user.getName());
        System.out.println("State: " + user.getState());
      }
    }
  }
}
// [END memorystore_v1beta_memorystore_tokenauthusers_list]