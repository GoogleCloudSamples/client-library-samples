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

package com.google.cloud.securesourcemanager.v1;

// [START securesourcemanager_v1_securesourcemanager_fetch_refs]
import com.google.cloud.securesourcemanager.v1.FetchRefsRequest;
import com.google.cloud.securesourcemanager.v1.Ref;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerClient;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerSettings;
import java.io.IOException;

public class FetchRefs {

  public static void main(String[] args) throws IOException {
    String locationId = "example-location-id";
    String repositoryId = "example-repository-id";
    String projectId = "example-project-id";
    fetchRefs(locationId, repositoryId, projectId);
  }

  /** Fetches git references from a Secure Source Manager repository. */
  public static void fetchRefs(String locationId, String repositoryId, String projectId)
      throws IOException {
    String repository =
        String.format(
            "projects/%s/locations/%s/repositories/%s", projectId, locationId, repositoryId);

    SecureSourceManagerSettings settings =
        SecureSourceManagerSettings.newHttpJsonBuilder().build();

    try (SecureSourceManagerClient client = SecureSourceManagerClient.create(settings)) {
      FetchRefsRequest request =
          FetchRefsRequest.newBuilder()
              .setRepository(repository)
              .setType(Ref.RefType.REF_TYPE_BRANCH)
              .build();

      int count = 0;
      for (Ref ref : client.fetchRefs(request).iterateAll()) {
        System.out.println(
            "Name: " + ref.getName() + ", Target: " + ref.getTarget() + ", Type: " + ref.getType());
        count++;
      }
      System.out.println("Fetched " + count + " references from repository: " + repository);
    }
  }
}
// [END securesourcemanager_v1_securesourcemanager_fetch_refs]