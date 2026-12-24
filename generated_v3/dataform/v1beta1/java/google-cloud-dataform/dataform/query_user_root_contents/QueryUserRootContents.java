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

package com.google.cloud.dataform.v1beta1;

// [START dataform_v1beta1_dataform_query_user_root_contents]
import com.google.cloud.dataform.v1beta1.DataformClient;

public class QueryUserRootContents {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    queryUserRootContents(projectId, locationId);
  }

  public static void queryUserRootContents(String projectId, String locationId) throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (DataformClient client = DataformClient.create()) {
      String location = String.format("projects/%s/locations/%s", projectId, locationId);

      for (var entry : client.queryUserRootContents(location).iterateAll()) {
        System.out.println("Entry: " + entry);
      }
      System.out.println("Queried user root contents successfully.");
    }
  }
}
// [END dataform_v1beta1_dataform_query_user_root_contents]