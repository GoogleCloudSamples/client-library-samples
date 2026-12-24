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

package com.google.cloud.cloudbuild.v1;

// [START cloudbuild_v1_cloudbuild_defaultserviceaccount_get]
import com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient;
import com.google.cloudbuild.v1.DefaultServiceAccount;
import java.io.IOException;

public class GetDefaultServiceAccount {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    getDefaultServiceAccount(projectId, locationId);
  }

  public static void getDefaultServiceAccount(String projectId, String locationId)
      throws IOException {
    String name =
        String.format("projects/%s/locations/%s/defaultServiceAccount", projectId, locationId);

    // Initialize the client once; it can be reused for multiple requests.
    try (CloudBuildClient client = CloudBuildClient.create()) {
      DefaultServiceAccount response = client.getDefaultServiceAccount(name);

      System.out.println("Default service account name: " + response.getName());
      System.out.println("Service account email: " + response.getServiceAccountEmail());
    }
  }
}
// [END cloudbuild_v1_cloudbuild_defaultserviceaccount_get]