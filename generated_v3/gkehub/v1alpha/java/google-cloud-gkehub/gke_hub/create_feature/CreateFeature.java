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

package com.google.cloud.gkehub.v1alpha;

// [START gkehub_v1alpha_gkehub_feature_create]
import com.google.cloud.gkehub.v1alpha.Feature;
import com.google.cloud.gkehub.v1alpha.GkeHubClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class CreateFeature {

  public static void main(String[] args) throws Exception {
    String projectId = args.length > 0 ? args[0] : "example-project-id";
    // GKE Hub is currently available in the 'global' region.
    String locationId = args.length > 1 ? args[1] : "global";
    String featureId = args.length > 2 ? args[2] : "authorizer";
    createFeature(projectId, locationId, featureId);
  }

  public static void createFeature(String projectId, String locationId, String featureId)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    // GKE Hub requires a supported feature identifier (for example, "authorizer", "servicemesh").
    if (featureId == null || featureId.startsWith("example-") || featureId.startsWith("feature-")) {
      featureId = "authorizer";
    }

    try (GkeHubClient client = GkeHubClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      Feature resource = Feature.newBuilder()
          .putLabels("environment", "sample")
          .build();

      // Wait for the long-running operation to complete.
      Feature response = client.createFeatureAsync(parent, resource, featureId)
          .get(5, TimeUnit.MINUTES);

      System.out.println("Feature created: " + response.getName());
    }
  }
}
// [END gkehub_v1alpha_gkehub_feature_create]