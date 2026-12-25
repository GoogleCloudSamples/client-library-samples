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

package com.google.cloud.dlp.v2;

// [START dlp_v2_dlpservice_contentpolicies_list]
import com.google.cloud.dlp.v2.DlpServiceClient;
import com.google.privacy.dlp.v2.ContentPolicy;
import com.google.privacy.dlp.v2.ListContentPoliciesRequest;
import java.io.IOException;

public class ListContentPolicies {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    listContentPolicies(projectId, locationId);
  }

  public static void listContentPolicies(String projectId, String locationId) throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (DlpServiceClient client = DlpServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      ListContentPoliciesRequest request =
          ListContentPoliciesRequest.newBuilder()
              .setParent(parent)
              .build();

      int count = 0;
      for (ContentPolicy contentPolicy : client.listContentPolicies(request).iterateAll()) {
        count++;
        System.out.printf("Resource ID: %s%n", contentPolicy.getName());
        if (!contentPolicy.getDisplayName().isEmpty()) {
          System.out.printf("Display Name: %s%n", contentPolicy.getDisplayName());
        }
        if (contentPolicy.hasCreateTime()) {
          System.out.printf("Creation Date: %s%n", contentPolicy.getCreateTime().getSeconds());
        }
      }
      System.out.printf("Listed %d content policies.%n", count);
    }
  }
}
// [END dlp_v2_dlpservice_contentpolicies_list]